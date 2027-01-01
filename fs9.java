package defpackage;

import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.view.Surface;
import android.view.TextureView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fs9 implements TextureView.SurfaceTextureListener {
    public Surface a;
    public final /* synthetic */ MediaPlayer b;

    public fs9(MediaPlayer mediaPlayer) {
        this.b = mediaPlayer;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        surfaceTexture.getClass();
        try {
            Surface surface = this.a;
            if (surface != null) {
                surface.release();
            }
            Surface surface2 = new Surface(surfaceTexture);
            this.a = surface2;
            this.b.setSurface(surface2);
        } catch (Exception e) {
            yz0.n(e, "setSurface error ", "SplashScreenManage");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        surfaceTexture.getClass();
        Surface surface = this.a;
        if (surface != null) {
            surface.release();
        }
        this.a = null;
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        surfaceTexture.getClass();
        try {
            Surface surface = this.a;
            if (surface != null) {
                surface.release();
            }
            Surface surface2 = new Surface(surfaceTexture);
            this.a = surface2;
            this.b.setSurface(surface2);
        } catch (Exception e) {
            yz0.n(e, "setSurface error ", "SplashScreenManage");
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        surfaceTexture.getClass();
    }
}
