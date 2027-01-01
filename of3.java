package defpackage;

import android.media.MediaFormat;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class of3 implements i4b, ez0, iy7 {
    public i4b a;
    public ez0 b;
    public i4b c;
    public ez0 d;

    @Override // defpackage.ez0
    public final void a(long j, float[] fArr) {
        ez0 ez0Var = this.d;
        if (ez0Var != null) {
            ez0Var.a(j, fArr);
        }
        ez0 ez0Var2 = this.b;
        if (ez0Var2 != null) {
            ez0Var2.a(j, fArr);
        }
    }

    @Override // defpackage.ez0
    public final void b() {
        ez0 ez0Var = this.d;
        if (ez0Var != null) {
            ez0Var.b();
        }
        ez0 ez0Var2 = this.b;
        if (ez0Var2 != null) {
            ez0Var2.b();
        }
    }

    @Override // defpackage.i4b
    public final void c(long j, long j2, ox3 ox3Var, MediaFormat mediaFormat) {
        i4b i4bVar = this.c;
        if (i4bVar != null) {
            i4bVar.c(j, j2, ox3Var, mediaFormat);
        }
        i4b i4bVar2 = this.a;
        if (i4bVar2 != null) {
            i4bVar2.c(j, j2, ox3Var, mediaFormat);
        }
    }

    @Override // defpackage.iy7
    public final void handleMessage(int i2, Object obj) {
        if (i2 == 7) {
            this.a = (i4b) obj;
            return;
        }
        if (i2 == 8) {
            this.b = (ez0) obj;
            return;
        }
        if (i2 != 10000) {
            return;
        }
        SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
        if (sphericalGLSurfaceView == null) {
            this.c = null;
            this.d = null;
        } else {
            this.c = sphericalGLSurfaceView.getVideoFrameMetadataListener();
            this.d = sphericalGLSurfaceView.getCameraMotionListener();
        }
    }
}
