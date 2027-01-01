package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class h78 {
    public final String a;
    public final String b;
    public final ArrayList c;
    public final String d;
    public final String e;

    public h78(String str, String str2, ArrayList arrayList, String str3, String str4) {
        ij6.w(str, str2, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = arrayList;
        this.d = str3;
        this.e = str4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h78)) {
            return false;
        }
        h78 h78Var = (h78) obj;
        return Intrinsics.b(this.a, h78Var.a) && Intrinsics.b(this.b, h78Var.b) && this.c.equals(h78Var.c) && Intrinsics.b(this.d, h78Var.d) && Intrinsics.b(this.e, h78Var.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + y02.d((this.c.hashCode() + y02.d(this.a.hashCode() * 31, 31, this.b)) * 31, 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PrivacySheetParams(title=");
        sb.append(this.a);
        sb.append(", subtitle=");
        sb.append(this.b);
        sb.append(", actions=");
        sb.append(this.c);
        sb.append(", footerTitle=");
        sb.append(this.d);
        sb.append(", footerText=");
        return ij6.i(')', this.e, sb);
    }
}
