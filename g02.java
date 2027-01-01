package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class g02 extends lda {
    public final long b;
    public final long c;
    public final long d;
    public final int e;
    public final long f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f2817h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a02 f2818i;
    public final ud6 j;
    public final ld6 k;

    public g02(long j, long j2, long j3, int i2, long j4, long j5, long j6, a02 a02Var, ud6 ud6Var, ld6 ld6Var) {
        bxb.m(a02Var.d == (ld6Var != null));
        this.b = j;
        this.c = j2;
        this.d = j3;
        this.e = i2;
        this.f = j4;
        this.g = j5;
        this.f2817h = j6;
        this.f2818i = a02Var;
        this.j = ud6Var;
        this.k = ld6Var;
    }

    @Override // defpackage.lda
    public final int b(Object obj) {
        int iIntValue;
        if ((obj instanceof Integer) && (iIntValue = ((Integer) obj).intValue() - this.e) >= 0 && iIntValue < h()) {
            return iIntValue;
        }
        return -1;
    }

    @Override // defpackage.lda
    public final gda f(int i2, gda gdaVar, boolean z) {
        bxb.i(i2, h());
        a02 a02Var = this.f2818i;
        String str = z ? a02Var.a(i2).a : null;
        Integer numValueOf = z ? Integer.valueOf(this.e + i2) : null;
        long jC = a02Var.c(i2);
        long jO = jya.O(a02Var.a(i2).b - a02Var.a(0).b) - this.f;
        gdaVar.getClass();
        gdaVar.h(str, numValueOf, 0, jC, jO, rd.c, false);
        return gdaVar;
    }

    @Override // defpackage.lda
    public final int h() {
        return this.f2818i.m.size();
    }

    @Override // defpackage.lda
    public final Object l(int i2) {
        bxb.i(i2, h());
        return Integer.valueOf(this.e + i2);
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00c7  */
    @Override // defpackage.lda
    public final ida m(int i2, ida idaVar, long j) {
        boolean z;
        long j2;
        long j3;
        boolean z2;
        long j4;
        k02 k02VarB;
        bxb.i(i2, 1);
        a02 a02Var = this.f2818i;
        boolean z3 = a02Var.d;
        long timeUs = this.f2817h;
        if (z3 && a02Var.e != C.TIME_UNSET && a02Var.b == C.TIME_UNSET) {
            long j5 = 0;
            if (j > 0) {
                timeUs += j;
                if (timeUs > this.g) {
                    z = true;
                    j3 = -9223372036854775807L;
                    j2 = -9223372036854775807L;
                }
                Object obj = ida.p;
                if (a02Var.d || a02Var.e == j2 || a02Var.b != j2) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                idaVar.b(this.j, a02Var, this.b, this.c, this.d, true, z2, this.k, j3, this.g, h() - 1, this.f);
                return idaVar;
            }
            long j6 = this.f + timeUs;
            long jC = a02Var.c(0);
            int i3 = 0;
            while (i3 < a02Var.m.size() - 1 && j6 >= jC) {
                j6 -= jC;
                i3++;
                jC = a02Var.c(i3);
            }
            bo7 bo7VarA = a02Var.a(i3);
            List list = bo7VarA.c;
            z = true;
            int size = list.size();
            j2 = -9223372036854775807L;
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    j4 = j5;
                    i4 = -1;
                    break;
                }
                j4 = j5;
                if (((mf) list.get(i4)).b == 2) {
                    break;
                }
                i4++;
                j5 = j4;
            }
            if (i4 != -1 && (k02VarB = ((ku8) ((mf) bo7VarA.c.get(i4)).c.get(0)).b()) != null && k02VarB.o(jC) != j4) {
                timeUs = (k02VarB.getTimeUs(k02VarB.k(j6, jC)) + timeUs) - j6;
            }
        } else {
            z = true;
            j2 = -9223372036854775807L;
        }
        j3 = timeUs;
        Object obj2 = ida.p;
        if (a02Var.d) {
            z2 = false;
        } else {
            z2 = false;
        }
        idaVar.b(this.j, a02Var, this.b, this.c, this.d, true, z2, this.k, j3, this.g, h() - 1, this.f);
        return idaVar;
    }

    @Override // defpackage.lda
    public final int o() {
        return 1;
    }
}
