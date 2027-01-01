package defpackage;

import android.media.MediaFormat;
import io.bidmachine.media3.common.b;
import io.bidmachine.media3.exoplayer.video.spherical.SphericalGLSurfaceView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class nf3 implements h4b, dz0, hy7 {
    public h4b a;
    public dz0 b;
    public h4b c;
    public dz0 d;

    @Override // defpackage.dz0
    public final void a(long j, float[] fArr) {
        dz0 dz0Var = this.d;
        if (dz0Var != null) {
            dz0Var.a(j, fArr);
        }
        dz0 dz0Var2 = this.b;
        if (dz0Var2 != null) {
            dz0Var2.a(j, fArr);
        }
    }

    @Override // defpackage.dz0
    public final void b() {
        dz0 dz0Var = this.d;
        if (dz0Var != null) {
            dz0Var.b();
        }
        dz0 dz0Var2 = this.b;
        if (dz0Var2 != null) {
            dz0Var2.b();
        }
    }

    @Override // defpackage.h4b
    public final void c(long j, long j2, b bVar, MediaFormat mediaFormat) {
        h4b h4bVar = this.c;
        if (h4bVar != null) {
            h4bVar.c(j, j2, bVar, mediaFormat);
        }
        h4b h4bVar2 = this.a;
        if (h4bVar2 != null) {
            h4bVar2.c(j, j2, bVar, mediaFormat);
        }
    }

    @Override // defpackage.hy7
    public final void handleMessage(int i2, Object obj) {
        if (i2 == 7) {
            this.a = (h4b) obj;
            return;
        }
        if (i2 == 8) {
            this.b = (dz0) obj;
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
