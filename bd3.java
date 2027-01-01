package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class bd3 implements w49 {
    public final b a;
    public long[] c;
    public boolean d;
    public dd3 e;
    public boolean f;
    public int g;
    public final b72 b = new b72(9);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f333h = C.TIME_UNSET;

    public bd3(dd3 dd3Var, b bVar, boolean z) {
        this.a = bVar;
        this.e = dd3Var;
        this.c = dd3Var.b;
        b(dd3Var, z);
    }

    @Override // defpackage.w49
    public final int a(j72 j72Var, j42 j42Var, int i2) {
        int i3 = this.g;
        boolean z = i3 == this.c.length;
        if (z && !this.d) {
            j42Var.b = 4;
            return -4;
        }
        if ((i2 & 2) != 0 || !this.f) {
            j72Var.c = this.a;
            this.f = true;
            return -5;
        }
        if (z) {
            return -3;
        }
        if ((i2 & 1) == 0) {
            this.g = i3 + 1;
        }
        if ((i2 & 4) == 0) {
            byte[] bArrZ = this.b.z(this.e.a[i3]);
            j42Var.i(bArrZ.length);
            j42Var.e.put(bArrZ);
        }
        j42Var.g = this.c[i3];
        j42Var.b = 1;
        return -4;
    }

    public final void b(dd3 dd3Var, boolean z) {
        int i2 = this.g;
        long j = C.TIME_UNSET;
        long j2 = i2 == 0 ? -9223372036854775807L : this.c[i2 - 1];
        this.d = z;
        this.e = dd3Var;
        long[] jArr = dd3Var.b;
        this.c = jArr;
        long j3 = this.f333h;
        if (j3 == C.TIME_UNSET) {
            if (j2 != C.TIME_UNSET) {
                this.g = jya.a(jArr, j2, false);
            }
        } else {
            int iA = jya.a(jArr, j3, true);
            this.g = iA;
            if (this.d && iA == this.c.length) {
                j = j3;
            }
            this.f333h = j;
        }
    }

    @Override // defpackage.w49
    public final boolean isReady() {
        return true;
    }

    @Override // defpackage.w49
    public final int skipData(long j) {
        int iMax = Math.max(this.g, jya.a(this.c, j, true));
        int i2 = iMax - this.g;
        this.g = iMax;
        return i2;
    }

    @Override // defpackage.w49
    public final void maybeThrowError() {
    }
}
