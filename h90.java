package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class h90 extends ny5 {
    public final long a;
    public final Integer b;
    public final yj1 c;
    public final long d;
    public final byte[] e;
    public final String f;
    public final long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final iz6 f2919h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final sg3 f2920i;

    public h90(long j, Integer num, y60 y60Var, long j2, byte[] bArr, String str, long j3, k90 k90Var, y80 y80Var) {
        this.a = j;
        this.b = num;
        this.c = y60Var;
        this.d = j2;
        this.e = bArr;
        this.f = str;
        this.g = j3;
        this.f2919h = k90Var;
        this.f2920i = y80Var;
    }

    @Override // defpackage.ny5
    public final yj1 a() {
        return this.c;
    }

    @Override // defpackage.ny5
    public final Integer b() {
        return this.b;
    }

    @Override // defpackage.ny5
    public final long c() {
        return this.a;
    }

    @Override // defpackage.ny5
    public final long d() {
        return this.d;
    }

    @Override // defpackage.ny5
    public final sg3 e() {
        return this.f2920i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ny5) {
            ny5 ny5Var = (ny5) obj;
            h90 h90Var = (h90) ny5Var;
            if (this.a == h90Var.a) {
                Integer num = h90Var.b;
                Integer num2 = this.b;
                if (num2 != null ? num2.equals(num) : num == null) {
                    yj1 yj1Var = h90Var.c;
                    yj1 yj1Var2 = this.c;
                    if (yj1Var2 != null ? yj1Var2.equals(yj1Var) : yj1Var == null) {
                        if (this.d == h90Var.d) {
                            if (Arrays.equals(this.e, ny5Var instanceof h90 ? ((h90) ny5Var).e : h90Var.e)) {
                                String str = h90Var.f;
                                String str2 = this.f;
                                if (str2 != null ? str2.equals(str) : str == null) {
                                    if (this.g == h90Var.g) {
                                        iz6 iz6Var = h90Var.f2919h;
                                        iz6 iz6Var2 = this.f2919h;
                                        if (iz6Var2 != null ? iz6Var2.equals(iz6Var) : iz6Var == null) {
                                            sg3 sg3Var = h90Var.f2920i;
                                            sg3 sg3Var2 = this.f2920i;
                                            if (sg3Var2 != null ? sg3Var2.equals(sg3Var) : sg3Var == null) {
                                                return true;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.ny5
    public final iz6 f() {
        return this.f2919h;
    }

    @Override // defpackage.ny5
    public final byte[] g() {
        return this.e;
    }

    @Override // defpackage.ny5
    public final String h() {
        return this.f;
    }

    public final int hashCode() {
        long j = this.a;
        int i2 = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode = (i2 ^ (num == null ? 0 : num.hashCode())) * 1000003;
        yj1 yj1Var = this.c;
        int iHashCode2 = (iHashCode ^ (yj1Var == null ? 0 : yj1Var.hashCode())) * 1000003;
        long j2 = this.d;
        int iHashCode3 = (((iHashCode2 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.e)) * 1000003;
        String str = this.f;
        int iHashCode4 = (iHashCode3 ^ (str == null ? 0 : str.hashCode())) * 1000003;
        long j3 = this.g;
        int i3 = (iHashCode4 ^ ((int) (j3 ^ (j3 >>> 32)))) * 1000003;
        iz6 iz6Var = this.f2919h;
        int iHashCode5 = (i3 ^ (iz6Var == null ? 0 : iz6Var.hashCode())) * 1000003;
        sg3 sg3Var = this.f2920i;
        return iHashCode5 ^ (sg3Var != null ? sg3Var.hashCode() : 0);
    }

    @Override // defpackage.ny5
    public final long i() {
        return this.g;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.a + ", eventCode=" + this.b + ", complianceData=" + this.c + ", eventUptimeMs=" + this.d + ", sourceExtension=" + Arrays.toString(this.e) + ", sourceExtensionJsonProto3=" + this.f + ", timezoneOffsetSeconds=" + this.g + ", networkConnectionInfo=" + this.f2919h + ", experimentIds=" + this.f2920i + "}";
    }
}
