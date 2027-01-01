package defpackage;

import com.newleaf.app.android.victor.interackPlayer.bean.InteractOptionInfo;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class n25 {
    public final String a;
    public final int b;
    public final int c;
    public final String d;
    public final InteractOptionInfo e;
    public final boolean f;
    public final int g;

    public n25(String str, int i2, int i3, String str2, InteractOptionInfo interactOptionInfo, boolean z, int i4) {
        this.a = str;
        this.b = i2;
        this.c = i3;
        this.d = str2;
        this.e = interactOptionInfo;
        this.f = z;
        this.g = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n25)) {
            return false;
        }
        n25 n25Var = (n25) obj;
        return this.a.equals(n25Var.a) && this.b == n25Var.b && this.c == n25Var.c && this.d.equals(n25Var.d) && this.e.equals(n25Var.e) && this.f == n25Var.f && this.g == n25Var.g;
    }

    public final int hashCode() {
        return Integer.hashCode(this.g) + qub.a((this.e.hashCode() + y02.d(ij6.d(this.c, ij6.d(this.b, this.a.hashCode() * 31, 31), 31), 31, this.d)) * 31, 31, this.f);
    }

    public final String toString() {
        StringBuilder sbL = v10.l(this.b, "Option(id=", this.a, ", coins=", ", coinsOrg=");
        y02.p(this.c, ", name=", this.d, ", data=", sbL);
        sbL.append(this.e);
        sbL.append(", isUnlock=");
        sbL.append(this.f);
        sbL.append(", unlockOptionCard=");
        return js1.k(sbL, ")", this.g);
    }
}
