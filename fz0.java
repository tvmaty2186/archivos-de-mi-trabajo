package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import io.bidmachine.media3.common.b;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class fz0 extends tg0 {
    public final j42 r;
    public final gl7 s;
    public dz0 t;
    public long u;

    public fz0() {
        super(6);
        this.r = new j42(1);
        this.s = new gl7();
    }

    @Override // defpackage.tg0
    public final String g() {
        return "CameraMotionRenderer";
    }

    @Override // defpackage.tg0, defpackage.hy7
    public final void handleMessage(int i2, Object obj) {
        if (i2 == 8) {
            this.t = (dz0) obj;
        }
    }

    @Override // defpackage.tg0
    public final boolean i() {
        return h();
    }

    @Override // defpackage.tg0
    public final boolean k() {
        return true;
    }

    @Override // defpackage.tg0
    public final void l() {
        dz0 dz0Var = this.t;
        if (dz0Var != null) {
            dz0Var.b();
        }
    }

    @Override // defpackage.tg0
    public final void n(long j, boolean z) {
        this.u = Long.MIN_VALUE;
        dz0 dz0Var = this.t;
        if (dz0Var != null) {
            dz0Var.b();
        }
    }

    @Override // defpackage.tg0
    public final void u(long j, long j2) {
        float[] fArr;
        while (!h() && this.u < 100000 + j) {
            j42 j42Var = this.r;
            j42Var.g();
            j72 j72Var = this.c;
            j72Var.j();
            if (t(j72Var, j42Var, 0) != -4 || j42Var.e(4)) {
                return;
            }
            long j3 = j42Var.g;
            this.u = j3;
            boolean z = j3 < this.l;
            if (this.t != null && !z) {
                j42Var.j();
                ByteBuffer byteBuffer = j42Var.e;
                int i2 = jya.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] bArrArray = byteBuffer.array();
                    int iLimit = byteBuffer.limit();
                    gl7 gl7Var = this.s;
                    gl7Var.D(bArrArray, iLimit);
                    gl7Var.F(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i3 = 0; i3 < 3; i3++) {
                        fArr2[i3] = Float.intBitsToFloat(gl7Var.i());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.t.a(this.u - this.k, fArr);
                }
            }
        }
    }

    @Override // defpackage.tg0
    public final int x(b bVar) {
        return MimeTypes.APPLICATION_CAMERA_MOTION.equals(bVar.n) ? tg0.a(4, 0, 0, 0) : tg0.a(0, 0, 0, 0);
    }
}
