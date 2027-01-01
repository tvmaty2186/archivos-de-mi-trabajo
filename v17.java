package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class v17 {
    public String a;
    public String b;
    public String c;
    public String d;
    public boolean e;
    public Function0 f;
    public Function0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ue9 f4335h;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v17)) {
            return false;
        }
        v17 v17Var = (v17) obj;
        return Intrinsics.b(this.a, v17Var.a) && Intrinsics.b(this.b, v17Var.b) && Intrinsics.b(this.c, v17Var.c) && Intrinsics.b(this.d, v17Var.d) && this.e == v17Var.e && Intrinsics.b(this.f, v17Var.f) && Intrinsics.b(this.g, v17Var.g) && Intrinsics.b(this.f4335h, v17Var.f4335h);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(0) * 31;
        String str = this.a;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.b;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int iA = qub.a(qub.a(qub.a(ij6.d(0, (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31, 31), 31, true), 31, true), 31, this.e);
        Function0 function0 = this.f;
        int iHashCode5 = (iA + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0 function1 = this.g;
        int iHashCode6 = (iHashCode5 + (function1 == null ? 0 : function1.hashCode())) * 31;
        ue9 ue9Var = this.f4335h;
        return (iHashCode6 + (ue9Var != null ? ue9Var.hashCode() : 0)) * 31;
    }

    public final String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        String str4 = this.d;
        boolean z = this.e;
        Function0 function0 = this.f;
        Function0 function1 = this.g;
        ue9 ue9Var = this.f4335h;
        StringBuilder sbO = dv9.o("DialogConfig(iconRes=0, titleText=", str, ", contentText=", str2, ", leftButtonText=");
        dv9.x(sbO, str3, ", rightButtonText=", str4, ", rightButtonTextColor=0, showLeftBtn=true, showRightBtn=true, showCloseIcon=");
        sbO.append(z);
        sbO.append(", onLeftButtonClickAction=");
        sbO.append(function0);
        sbO.append(", onRightButtonClickAction=");
        sbO.append(function1);
        sbO.append(", onShowAction=");
        sbO.append(ue9Var);
        sbO.append(", onDismissAction=null)");
        return sbO.toString();
    }
}
