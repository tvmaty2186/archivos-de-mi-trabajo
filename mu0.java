package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import io.bidmachine.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class mu0 implements cha {
    public final int a;
    public final b b;
    public final yn2 c = new yn2();
    public b d;
    public cha e;
    public long f;

    public mu0(int i2, int i3, b bVar) {
        this.a = i3;
        this.b = bVar;
    }

    @Override // defpackage.cha
    public final void a(gl7 gl7Var, int i2, int i3) {
        cha chaVar = this.e;
        int i4 = jya.a;
        chaVar.a(gl7Var, i2, 0);
    }

    @Override // defpackage.cha
    public final int b(q12 q12Var, int i2, boolean z) {
        cha chaVar = this.e;
        int i3 = jya.a;
        return chaVar.b(q12Var, i2, z);
    }

    @Override // defpackage.cha
    public final void c(long j, int i2, int i3, int i4, aha ahaVar) {
        long j2 = this.f;
        if (j2 != C.TIME_UNSET && j >= j2) {
            this.e = this.c;
        }
        cha chaVar = this.e;
        int i5 = jya.a;
        chaVar.c(j, i2, i3, i4, ahaVar);
    }

    @Override // defpackage.cha
    public final void d(b bVar) {
        b bVar2 = this.b;
        if (bVar2 != null) {
            bVar = bVar.d(bVar2);
        }
        this.d = bVar;
        cha chaVar = this.e;
        int i2 = jya.a;
        chaVar.d(bVar);
    }
}
