package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class co8 {
    public final int a;
    public final String b;
    public final long c;
    public final String d;

    public co8(int i2, long j, String str, String str2) {
        this.a = i2;
        this.b = str;
        this.c = j;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof co8)) {
            return false;
        }
        co8 co8Var = (co8) obj;
        return this.a == co8Var.a && this.b.equals(co8Var.b) && this.c == co8Var.c && Intrinsics.b(this.d, co8Var.d);
    }

    public final int hashCode() {
        int iC = y02.c(y02.d(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        String str = this.d;
        return iC + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbN = dv9.n(this.a, "PromotionUiInfo(iconRes=", ", text=", this.b, ", endTime=");
        qub.w(sbN, this.c, ", countDownText=", this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
