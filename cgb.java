package defpackage;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class cgb {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Function0 e;
    public final Function0 f;
    public final Function0 g;

    public cgb(String str, String str2, String str3, String str4, Function0 function0, Function0 function1, i7a i7aVar) {
        ij6.w(str, str2, str3, str4);
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = function0;
        this.f = function1;
        this.g = i7aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cgb)) {
            return false;
        }
        cgb cgbVar = (cgb) obj;
        return Intrinsics.b(this.a, cgbVar.a) && Intrinsics.b(this.b, cgbVar.b) && Intrinsics.b(this.c, cgbVar.c) && Intrinsics.b(this.d, cgbVar.d) && this.e.equals(cgbVar.e) && this.f.equals(cgbVar.f) && Intrinsics.b(this.g, cgbVar.g);
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + ((this.e.hashCode() + y02.d(y02.d(y02.d(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d)) * 31)) * 31;
        Function0 function0 = this.g;
        return iHashCode + (function0 == null ? 0 : function0.hashCode());
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("VipBenefitDialogInfo(title=", this.a, ", subtitle=", this.b, ", desc=");
        dv9.x(sbO, this.c, ", confirmBtnText=", this.d, ", onConfirmClick=");
        sbO.append(this.e);
        sbO.append(", onCloseClick=");
        sbO.append(this.f);
        sbO.append(", onDismiss=");
        sbO.append(this.g);
        sbO.append(")");
        return sbO.toString();
    }
}
