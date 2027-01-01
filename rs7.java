package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rs7 {
    public boolean a;
    public String b;
    public String c;
    public String d;
    public int e;
    public String f;
    public String g;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rs7)) {
            return false;
        }
        rs7 rs7Var = (rs7) obj;
        return this.a == rs7Var.a && Intrinsics.b(this.b, rs7Var.b) && this.c.equals(rs7Var.c) && Intrinsics.b(this.d, rs7Var.d) && this.e == rs7Var.e && this.f.equals(rs7Var.f) && this.g.equals(rs7Var.g);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        String str = this.b;
        return y02.d(y02.d(ij6.d(this.e, y02.d(y02.d((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c), 31, this.d), 31), 31, this.f), 31, this.g);
    }

    public final String toString() {
        boolean z = this.a;
        String str = this.b;
        String str2 = this.c;
        String str3 = this.d;
        int i2 = this.e;
        String str4 = this.f;
        String str5 = this.g;
        StringBuilder sb = new StringBuilder("PlayListCollectParams(isCollect=");
        sb.append(z);
        sb.append(", playListId=");
        sb.append(str);
        sb.append(", sceneName=");
        dv9.x(sb, str2, ", pageName=", str3, ", hallId=");
        y02.p(i2, ", subPageId=", str4, ", sonTabId=", sb);
        return dv9.l(sb, str5, ", result=null)");
    }
}
