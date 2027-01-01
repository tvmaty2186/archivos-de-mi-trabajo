package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class gda {
    public Object a;
    public Object b;
    public int c;
    public long d;
    public long e;
    public boolean f;
    public rd g = rd.c;

    static {
        js1.p(0, 1, 2, 3, 4);
    }

    public final long a(int i2, int i3) {
        pd pdVarA = this.g.a(i2);
        return pdVarA.a != -1 ? pdVarA.f[i3] : C.TIME_UNSET;
    }

    public final int b(long j) {
        pd pdVarA;
        int i2;
        rd rdVar = this.g;
        long j2 = this.d;
        int i3 = rdVar.a;
        if (j != Long.MIN_VALUE && (j2 == C.TIME_UNSET || j < j2)) {
            int i4 = 0;
            while (i4 < i3) {
                rdVar.a(i4).getClass();
                rdVar.a(i4).getClass();
                if (0 > j && ((i2 = (pdVarA = rdVar.a(i4)).a) == -1 || pdVarA.a(-1) < i2)) {
                    break;
                }
                i4++;
            }
            if (i4 < i3) {
                return i4;
            }
        }
        return -1;
    }

    public final int c(long j) {
        rd rdVar = this.g;
        int i2 = rdVar.a;
        int i3 = i2 - 1;
        if (i3 == i2 - 1) {
            rdVar.a(i3).getClass();
        }
        while (i3 >= 0 && j != Long.MIN_VALUE) {
            rdVar.a(i3).getClass();
            if (j >= 0) {
                break;
            }
            i3--;
        }
        if (i3 >= 0) {
            pd pdVarA = rdVar.a(i3);
            int i4 = pdVarA.a;
            if (i4 != -1) {
                for (int i5 = 0; i5 < i4; i5++) {
                    int i6 = pdVarA.e[i5];
                    if (i6 != 0 && i6 != 1) {
                    }
                }
            }
            return i3;
        }
        return -1;
    }

    public final long d(int i2) {
        this.g.a(i2).getClass();
        return 0L;
    }

    public final int e(int i2) {
        return this.g.a(i2).a(-1);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !gda.class.equals(obj.getClass())) {
            return false;
        }
        gda gdaVar = (gda) obj;
        return Objects.equals(this.a, gdaVar.a) && Objects.equals(this.b, gdaVar.b) && this.c == gdaVar.c && this.d == gdaVar.d && this.e == gdaVar.e && this.f == gdaVar.f && Objects.equals(this.g, gdaVar.g);
    }

    public final boolean f(int i2) {
        rd rdVar = this.g;
        int i3 = rdVar.a;
        if (i2 != i3 - 1 || i2 != i3 - 1) {
            return false;
        }
        rdVar.a(i2).getClass();
        return false;
    }

    public final boolean g(int i2) {
        this.g.a(i2).getClass();
        return false;
    }

    public final void h(Object obj, Object obj2, int i2, long j, long j2, rd rdVar, boolean z) {
        this.a = obj;
        this.b = obj2;
        this.c = i2;
        this.d = j;
        this.e = j2;
        this.g = rdVar;
        this.f = z;
    }

    public final int hashCode() {
        Object obj = this.a;
        int iHashCode = (217 + (obj == null ? 0 : obj.hashCode())) * 31;
        Object obj2 = this.b;
        int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.c) * 31;
        long j = this.d;
        int i2 = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.e;
        return this.g.hashCode() + ((((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (this.f ? 1 : 0)) * 31);
    }
}
