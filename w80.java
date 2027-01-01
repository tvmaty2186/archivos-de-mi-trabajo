package defpackage;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class w80 {
    public final String a;
    public final Integer b;
    public final q83 c;
    public final long d;
    public final long e;
    public final Map f;
    public final Integer g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4467h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f4468i;
    public final byte[] j;

    public w80(String str, Integer num, q83 q83Var, long j, long j2, HashMap map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.a = str;
        this.b = num;
        this.c = q83Var;
        this.d = j;
        this.e = j2;
        this.f = map;
        this.g = num2;
        this.f4467h = str2;
        this.f4468i = bArr;
        this.j = bArr2;
    }

    public final String a(String str) {
        String str2 = (String) this.f.get(str);
        return str2 == null ? "" : str2;
    }

    public final int b(String str) {
        String str2 = (String) this.f.get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    public final v80 c() {
        v80 v80Var = new v80();
        String str = this.a;
        if (str == null) {
            j2b.o("Null transportName");
            return null;
        }
        v80Var.a = str;
        v80Var.b = this.b;
        v80Var.g = this.g;
        v80Var.f4363h = this.f4467h;
        v80Var.f4364i = this.f4468i;
        v80Var.j = this.j;
        q83 q83Var = this.c;
        if (q83Var == null) {
            j2b.o("Null encodedPayload");
            return null;
        }
        v80Var.c = q83Var;
        v80Var.d = Long.valueOf(this.d);
        v80Var.e = Long.valueOf(this.e);
        v80Var.f = new HashMap(this.f);
        return v80Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof w80) {
            w80 w80Var = (w80) obj;
            if (this.a.equals(w80Var.a)) {
                Integer num = w80Var.b;
                Integer num2 = this.b;
                if (num2 != null ? num2.equals(num) : num == null) {
                    if (this.c.equals(w80Var.c) && this.d == w80Var.d && this.e == w80Var.e && this.f.equals(w80Var.f)) {
                        Integer num3 = w80Var.g;
                        Integer num4 = this.g;
                        if (num4 != null ? num4.equals(num3) : num3 == null) {
                            String str = w80Var.f4467h;
                            String str2 = this.f4467h;
                            if (str2 != null ? str2.equals(str) : str == null) {
                                boolean z = w80Var instanceof w80;
                                if (Arrays.equals(this.f4468i, z ? w80Var.f4468i : w80Var.f4468i)) {
                                    if (Arrays.equals(this.j, z ? w80Var.j : w80Var.j)) {
                                        return true;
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

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        Integer num = this.b;
        int iHashCode2 = (((iHashCode ^ (num == null ? 0 : num.hashCode())) * 1000003) ^ this.c.hashCode()) * 1000003;
        long j = this.d;
        int i2 = (iHashCode2 ^ ((int) (j ^ (j >>> 32)))) * 1000003;
        long j2 = this.e;
        int iHashCode3 = (((i2 ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ this.f.hashCode()) * 1000003;
        Integer num2 = this.g;
        int iHashCode4 = (iHashCode3 ^ (num2 == null ? 0 : num2.hashCode())) * 1000003;
        String str = this.f4467h;
        return Arrays.hashCode(this.j) ^ ((((iHashCode4 ^ (str != null ? str.hashCode() : 0)) * 1000003) ^ Arrays.hashCode(this.f4468i)) * 1000003);
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.a + ", code=" + this.b + ", encodedPayload=" + this.c + ", eventMillis=" + this.d + ", uptimeMillis=" + this.e + ", autoMetadata=" + this.f + ", productId=" + this.g + ", pseudonymousId=" + this.f4467h + ", experimentIdsClear=" + Arrays.toString(this.f4468i) + ", experimentIdsEncrypted=" + Arrays.toString(this.j) + "}";
    }
}
