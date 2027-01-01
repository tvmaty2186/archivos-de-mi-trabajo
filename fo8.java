package defpackage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class fo8 {
    public final String a;
    public final String b;
    public final int c;
    public final String d;
    public final boolean e;
    public final String f;

    public fo8(String str, String str2, String str3, int i2, boolean z, String str4) {
        this.a = str;
        this.b = str2;
        this.c = i2;
        this.d = str3;
        this.e = z;
        this.f = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fo8)) {
            return false;
        }
        fo8 fo8Var = (fo8) obj;
        return this.a.equals(fo8Var.a) && this.b.equals(fo8Var.b) && this.c == fo8Var.c && this.d.equals(fo8Var.d) && this.e == fo8Var.e && this.f.equals(fo8Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + qub.a(y02.d(ij6.d(this.c, y02.d(y02.d(-1219769354, 31, this.a), 31, this.b), 31), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("RechargeSuccessEvent(type=subscribe, bookId=", this.a, ", chapterId=", this.b, ", serialNumber=");
        y02.p(this.c, ", source=", this.d, ", shouldRefreshPlaybackContent=", sbO);
        sbO.append(this.e);
        sbO.append(", playerType=");
        sbO.append(this.f);
        sbO.append(")");
        return sbO.toString();
    }
}
