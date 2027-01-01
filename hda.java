package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class hda implements ku0 {
    public Object a;
    public Object b;
    public int c;
    public long d;
    public long e;
    public boolean f;
    public sd g = sd.f;

    public final long a(int i2, int i3) {
        qd qdVarA = this.g.a(i2);
        return qdVarA.b != -1 ? qdVarA.f[i3] : C.TIME_UNSET;
    }

    public final int b(long j) {
        qd qdVarA;
        int i2;
        sd sdVar = this.g;
        long j2 = this.d;
        int i3 = sdVar.a;
        if (j != Long.MIN_VALUE && (j2 == C.TIME_UNSET || j < j2)) {
            int i4 = sdVar.d;
            while (i4 < i3 && ((sdVar.a(i4).a != Long.MIN_VALUE && sdVar.a(i4).a <= j) || ((i2 = (qdVarA = sdVar.a(i4)).b) != -1 && qdVarA.a(-1) >= i2))) {
                i4++;
            }
            if (i4 < i3) {
                return i4;
            }
        }
        return -1;
    }

    public final int c(long j) {
        sd sdVar = this.g;
        long j2 = this.d;
        int i2 = sdVar.a - 1;
        while (i2 >= 0 && j != Long.MIN_VALUE) {
            long j3 = sdVar.a(i2).a;
            if (j3 != Long.MIN_VALUE) {
                if (j >= j3) {
                    break;
                }
                i2--;
            } else {
                if (j2 != C.TIME_UNSET && j >= j2) {
                    break;
                }
                i2--;
            }
        }
        if (i2 >= 0) {
            qd qdVarA = sdVar.a(i2);
            int i3 = qdVarA.b;
            if (i3 != -1) {
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = qdVarA.e[i4];
                    if (i5 != 0 && i5 != 1) {
                    }
                }
            }
            return i2;
        }
        return -1;
    }

    public final long d(int i2) {
        return this.g.a(i2).a;
    }

    public final int e(int i2, int i3) {
        qd qdVarA = this.g.a(i2);
        if (qdVarA.b != -1) {
            return qdVarA.e[i3];
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && hda.class.equals(obj.getClass())) {
            hda hdaVar = (hda) obj;
            if (iya.a(this.a, hdaVar.a) && iya.a(this.b, hdaVar.b) && this.c == hdaVar.c && this.d == hdaVar.d && this.e == hdaVar.e && this.f == hdaVar.f && iya.a(this.g, hdaVar.g)) {
                return true;
            }
        }
        return false;
    }

    public final int f(int i2) {
        return this.g.a(i2).a(-1);
    }

    public final boolean g(int i2) {
        return this.g.a(i2).f3954h;
    }

    public final void h(Object obj, Object obj2, int i2, long j, long j2, sd sdVar, boolean z) {
        this.a = obj;
        this.b = obj2;
        this.c = i2;
        this.d = j;
        this.e = j2;
        this.g = sdVar;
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
