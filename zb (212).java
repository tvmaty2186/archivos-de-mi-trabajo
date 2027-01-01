package com.bykv.vk.openvk.ycx.ycx.zb.sya;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.MediaPlayer;
import android.media.PlaybackParams;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.io.FileDescriptor;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class zb extends com.bykv.vk.openvk.ycx.ycx.zb.sya.ycx {
    private com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx dj;
    private final Object lt;
    private Surface lud;
    private final ycx sya;
    private volatile boolean ul;
    private final MediaPlayer zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx implements MediaPlayer.OnBufferingUpdateListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnInfoListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnVideoSizeChangedListener {
        private final WeakReference<zb> ycx;

        public ycx(zb zbVar) {
            this.ycx = new WeakReference<>(zbVar);
        }

        @Override // android.media.MediaPlayer.OnBufferingUpdateListener
        public void onBufferingUpdate(MediaPlayer mediaPlayer, int i2) {
            try {
                zb zbVar = this.ycx.get();
                if (zbVar != null) {
                    zbVar.ycx(i2);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78abQNuHvIiU76WIgYoRhX7zSQEZBg1JRP2VieOa8kX+s/", "VOAPgAW6bNWJRNBonBWhPF4=", 433);
            }
        }

        @Override // android.media.MediaPlayer.OnCompletionListener
        public void onCompletion(MediaPlayer mediaPlayer) {
            try {
                zb zbVar = this.ycx.get();
                if (zbVar != null) {
                    zbVar.sya();
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78abQNuHvIiU76WIgYoRhX7zSQEZBg1JRP2VieOa8kX+s/", "VOAOmg6sZcKUQ9hT", 445);
            }
        }

        @Override // android.media.MediaPlayer.OnErrorListener
        public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
            try {
                zb zbVar = this.ycx.get();
                return zbVar != null && zbVar.ycx(i2, i3);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78abQNuHvIiU76WIgYoRhX7zSQEZBg1JRP2VieOa8kX+s/", "VOAIhxGzew==", 395);
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnInfoListener
        public boolean onInfo(MediaPlayer mediaPlayer, int i2, int i3) {
            try {
                zb zbVar = this.ycx.get();
                return zbVar != null && zbVar.zb(i2, i3);
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78abQNuHvIiU76WIgYoRhX7zSQEZBg1JRP2VieOa8kX+s/", "VOAEmwWz", 382);
                return false;
            }
        }

        @Override // android.media.MediaPlayer.OnPreparedListener
        public void onPrepared(MediaPlayer mediaPlayer) {
            try {
                zb zbVar = this.ycx.get();
                if (zbVar != null) {
                    zbVar.zb();
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78abQNuHvIiU76WIgYoRhX7zSQEZBg1JRP2VieOa8kX+s/", "VOAdhwasaNWFTg==", 457);
            }
        }

        @Override // android.media.MediaPlayer.OnSeekCompleteListener
        public void onSeekComplete(MediaPlayer mediaPlayer) {
            try {
                zb zbVar = this.ycx.get();
                if (zbVar != null) {
                    zbVar.dj();
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78abQNuHvIiU76WIgYoRhX7zSQEZBg1JRP2VieOa8kX+s/", "VOAekAa3SsiNWttYmBQ=", 421);
            }
        }

        @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
        public void onVideoSizeChanged(MediaPlayer mediaPlayer, int i2, int i3) {
            try {
                zb zbVar = this.ycx.get();
                if (zbVar != null) {
                    zbVar.ycx(i2, i3, 1, 1);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78abQNuHvIiU76WIgYoRhX7zSQEZBg1JRP2VieOa8kX+s/", "VOAbnAe5ZvSJUNJ+hBCuL17q", TTAdConstant.IMAGE_LIST_CODE);
            }
        }
    }

    public zb() {
        MediaPlayer mediaPlayer;
        Object obj = new Object();
        this.lt = obj;
        synchronized (obj) {
            mediaPlayer = new MediaPlayer();
            this.zb = mediaPlayer;
        }
        ycx(mediaPlayer);
        try {
            mediaPlayer.setAudioStreamType(3);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78", "B+cjnBfi", 67);
        }
        this.sya = new ycx(this);
        wie();
    }

    private void dy() {
        com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx ycxVar = this.dj;
        if (ycxVar != null) {
            try {
                ycxVar.close();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78", "SeshkAKvbOqFTt5cqBC0KWjhOIcAuQ==", 180);
            }
            this.dj = null;
        }
    }

    private void pmi() {
        try {
            Surface surface = this.lud;
            if (surface != null) {
                surface.release();
                this.lud = null;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78", "SeshkAKvbPSVWNFcjxQ=", 475);
        }
    }

    private void wie() {
        this.zb.setOnPreparedListener(this.sya);
        this.zb.setOnBufferingUpdateListener(this.sya);
        this.zb.setOnCompletionListener(this.sya);
        this.zb.setOnSeekCompleteListener(this.sya);
        this.zb.setOnVideoSizeChangedListener(this.sya);
        this.zb.setOnErrorListener(this.sya);
        this.zb.setOnInfoListener(this.sya);
    }

    private void ycx(MediaPlayer mediaPlayer) {
        if (Build.VERSION.SDK_INT >= 28) {
            return;
        }
        try {
            Class<?> cls = Class.forName("android.media.MediaTimeProvider");
            Class<?> cls2 = Class.forName("android.media.SubtitleController");
            Class<?> cls3 = Class.forName("android.media.SubtitleController$Anchor");
            Object objNewInstance = cls2.getConstructor(Context.class, cls, Class.forName("android.media.SubtitleController$Listener")).newInstance(com.bykv.vk.openvk.ycx.ycx.ycx.sya.ycx(), null, null);
            Field declaredField = cls2.getDeclaredField("mHandler");
            declaredField.setAccessible(true);
            try {
                declaredField.set(objNewInstance, new Handler());
                declaredField.setAccessible(false);
                mediaPlayer.getClass().getMethod("setSubtitleAnchor", cls2, cls3).invoke(mediaPlayer, objNewInstance, null);
            } catch (Throwable th) {
                try {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78", "SOs5pha+fc6URtJ+gx+0OlTiIZAR", 92);
                } finally {
                    declaredField.setAccessible(false);
                }
            }
        } catch (Throwable th2) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78", "SOs5pha+fc6URtJ+gx+0OlTiIZAR", 100);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public void dj(boolean z) throws Throwable {
        MediaPlayer mediaPlayer = this.zb;
        if (mediaPlayer == null) {
            return;
        }
        if (z) {
            mediaPlayer.setVolume(0.0f, 0.0f);
        } else {
            mediaPlayer.setVolume(1.0f, 1.0f);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public long ea() {
        try {
            return this.zb.getDuration();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78", "XOs5sRauaNOJRdk=", 254);
            return 0L;
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public void fby() throws Throwable {
        this.zb.pause();
    }

    public void finalize() throws Throwable {
        super.finalize();
        pmi();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public long jc() {
        try {
            return this.zb.getCurrentPosition();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78", "XOs5thaue8KOXudSnxi0IVTg", 244);
            return 0L;
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public void jw() {
        MediaPlayer mediaPlayer = this.zb;
        if (mediaPlayer != null) {
            mediaPlayer.prepareAsync();
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public void lt() throws Throwable {
        this.zb.start();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public PlaybackParams lud() throws IllegalStateException {
        return this.zb.getPlaybackParams();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public void ok() throws Throwable {
        synchronized (this.lt) {
            try {
                if (!this.ul) {
                    this.zb.release();
                    this.ul = true;
                    pmi();
                    dy();
                    ycx();
                    wie();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public void ry() throws Throwable {
        try {
            this.zb.reset();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78", "Ses+kBc=", 278);
        }
        dy();
        ycx();
        wie();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public void sya(boolean z) throws Throwable {
        this.zb.setLooping(z);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public int syc() {
        MediaPlayer mediaPlayer = this.zb;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoHeight();
        }
        return 0;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public void ul() throws Throwable {
        this.zb.stop();
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public int xkz() {
        MediaPlayer mediaPlayer = this.zb;
        if (mediaPlayer != null) {
            return mediaPlayer.getVideoWidth();
        }
        return 0;
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public void zb(boolean z) throws Throwable {
        this.zb.setScreenOnWhilePlaying(z);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public void ycx(SurfaceHolder surfaceHolder) throws Throwable {
        synchronized (this.lt) {
            try {
                if (!this.ul && surfaceHolder != null && surfaceHolder.getSurface() != null && this.ycx) {
                    this.zb.setDisplay(surfaceHolder);
                }
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlYtHOXNwTgwGlJk3lY5YMsXnIjk/ZScIHqSxe4WOYBrhgxs5c3lmJHrAkWvcohw==", "euAphwy1beqFTt5cvB2hMV78", "SOs5sQqvecuBUw==", 112);
            }
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    @TargetApi(14)
    public void ycx(Surface surface) {
        pmi();
        this.lud = surface;
        this.zb.setSurface(surface);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.zb zbVar) throws Throwable {
        this.zb.setPlaybackParams(this.zb.getPlaybackParams().setSpeed(zbVar.ycx()));
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public void ycx(String str) throws Throwable {
        Uri uri = Uri.parse(str);
        String scheme = uri.getScheme();
        if (!TextUtils.isEmpty(scheme) && scheme.equalsIgnoreCase("file")) {
            this.zb.setDataSource(uri.getPath());
        } else {
            this.zb.setDataSource(str);
        }
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public void ycx(FileDescriptor fileDescriptor) throws Throwable {
        this.zb.setDataSource(fileDescriptor);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public synchronized void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar) {
        this.dj = com.bykv.vk.openvk.ycx.ycx.zb.ycx.ycx.ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.ycx(), syaVar);
        com.bykv.vk.openvk.ycx.ycx.zb.ycx.zb.sya.ycx(syaVar);
        this.zb.setDataSource(this.dj);
    }

    @Override // com.bykv.vk.openvk.ycx.ycx.zb.sya.sya
    public void ycx(long j, int i2) throws Throwable {
        if (Build.VERSION.SDK_INT < 26) {
            this.zb.seekTo((int) j);
            return;
        }
        if (i2 == 0) {
            this.zb.seekTo((int) j, 0);
            return;
        }
        if (i2 == 1) {
            this.zb.seekTo((int) j, 1);
            return;
        }
        if (i2 != 2) {
            MediaPlayer mediaPlayer = this.zb;
            if (i2 != 3) {
                mediaPlayer.seekTo((int) j);
                return;
            } else {
                mediaPlayer.seekTo((int) j, 3);
                return;
            }
        }
        this.zb.seekTo((int) j, 2);
    }
}
