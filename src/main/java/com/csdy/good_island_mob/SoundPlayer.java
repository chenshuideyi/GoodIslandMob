package com.csdy.good_island_mob;

import javax.sound.sampled.*;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

//素材复用一下
public class SoundPlayer {

        private static final List<String> MUSIC_FILES = Arrays.asList(
            "Jazz_Me_Blues.wav",
            "people-people-performance-cheer1.wav"
    );

    private static final AtomicBoolean isPlaying = new AtomicBoolean(false);
    private static Clip currentClip = null;
    private static final String MUSIC_FOLDER = "assets/good_island_mob/csdy_like_music/";



    /**
     * 尝试播放音乐，如果当前未播放则开始播放。
     * 在新线程中异步执行。
     * @param sound  wav文件位置
     */
    public static void tryPlay(String sound, float volume) {
        if (!MUSIC_FILES.contains(sound)) return;

        if (isPlaying.compareAndSet(false, true)) {
            Thread soundThread = new Thread(() -> {
                playSoundInternal(sound, volume, () -> {
                    isPlaying.set(false);
                });
            }, "Playing_" + sound);
            soundThread.start();
        }
    }


    /**
     * 内部播放逻辑，接受一个完成时的回调。
     *
     * @param soundFileName 声音文件名
     * @param onComplete    播放完成或失败时执行的回调
     */
    private static void playSoundInternal(String soundFileName, Float volume,Runnable onComplete) {
        String resourcePath = MUSIC_FOLDER + soundFileName;
        Clip clip = null;

        try (InputStream audioSrc = SoundPlayer.class.getClassLoader().getResourceAsStream(resourcePath);
             BufferedInputStream bufferedIn = (audioSrc != null) ? new BufferedInputStream(audioSrc) : null) {

            if (bufferedIn == null) return;


            try (AudioInputStream audioStream = AudioSystem.getAudioInputStream(bufferedIn)) {
                clip = AudioSystem.getClip();
                currentClip = clip;
                final CountDownLatch syncLatch = new CountDownLatch(1);
                final Clip finalClip = clip;

                clip.addLineListener(event -> {
                    if (event.getType() == LineEvent.Type.STOP || event.getType() == LineEvent.Type.CLOSE) {

                        if (finalClip != null && finalClip.isOpen()) {
                            finalClip.close();
                            currentClip = null;
                        }
                        if (syncLatch.getCount() > 0) {
                            syncLatch.countDown();
                        }
                    }
                });

                clip.open(audioStream);

                if (clip.isControlSupported(FloatControl.Type.MASTER_GAIN)) {
                    FloatControl gainControl = (FloatControl) clip.getControl(FloatControl.Type.MASTER_GAIN);
                    gainControl.setValue(volume);
                }

                clip.start();
                clip.start();
                try {
                    syncLatch.await(); // 等待播放结束 (STOP 或 CLOSE 事件)
                } catch (InterruptedException e) {
                    if (clip != null && clip.isOpen()) {
                        clip.stop(); // 停止播放
                    }
                    Thread.currentThread().interrupt();
                }

            }

        } catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
            e.printStackTrace();
        } finally {

            if (onComplete != null) {
                onComplete.run();
            }

            if (clip != null && clip.isOpen()) {
                clip.close();
                currentClip = null;

            }
        }
    }
}
