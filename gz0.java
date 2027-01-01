package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class gz0 extends ug0 {
    public final k42 m;
    public final hl7 n;
    public long o;
    public ez0 p;
    public long q;

    public gz0() {
        super(6);
        this.m = new k42(1);
        this.n = new hl7();
    }

    @Override // defpackage.ug0
    public final String e() {
        return "CameraMotionRenderer";
    }

    @Override // defpackage.ug0
    public final boolean g() {
        return f();
    }

    @Override // defpackage.ug0
    public final boolean h() {
        return true;
    }

    @Override // defpackage.ug0, defpackage.iy7
    public final void handleMessage(int i2, Object obj) {
        if (i2 == 8) {
            this.p = (ez0) obj;
        }
    }

    @Override // defpackage.ug0
    public final void i() {
        ez0 ez0Var = this.p;
        if (ez0Var != null) {
            ez0Var.b();
        }
    }

    @Override // defpackage.ug0
    public final void k(long j, boolean z) {
        this.q = Long.MIN_VALUE;
        ez0 ez0Var = this.p;
        if (ez0Var != null) {
            ez0Var.b();
        }
    }

    @Override // defpackage.ug0
    public final void o(ox3[] ox3VarArr, long j, long j2) {
        this.o = j2;
    }

    @Override // defpackage.ug0
    public final void q(long j, long j2) {
        float[] fArr;
        while (!f() && this.q < 100000 + j) {
            k42 k42Var = this.m;
            k42Var.g();
            b72 b72Var = this.b;
            b72Var.o();
            if (p(b72Var, k42Var, 0) != -4 || k42Var.e(4)) {
                return;
            }
            this.q = k42Var.f;
            if (this.p != null && !k42Var.e(Integer.MIN_VALUE)) {
                k42Var.j();
                ByteBuffer byteBuffer = k42Var.d;
                int i2 = iya.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] bArrArray = byteBuffer.array();
                    int iLimit = byteBuffer.limit();
                    hl7 hl7Var = this.n;
                    hl7Var.y(bArrArray, iLimit);
                    hl7Var.A(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i3 = 0; i3 < 3; i3++) {
                        fArr2[i3] = Float.intBitsToFloat(hl7Var.f());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.p.a(this.q - this.o, fArr);
                }
            }
        }
    }

    @Override // defpackage.ug0
    public final int u(ox3 ox3Var) {
        return MimeTypes.APPLICATION_CAMERA_MOTION.equals(ox3Var.l) ? ug0.b(4, 0, 0) : ug0.b(0, 0, 0);
    }
}
