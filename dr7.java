package defpackage;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class dr7 {
    public final String a;
    public final String b;
    public final String c;
    public final int d;
    public final ArrayList e;

    public dr7(String str, String str2, String str3, int i2, ArrayList arrayList) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = i2;
        this.e = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dr7)) {
            return false;
        }
        dr7 dr7Var = (dr7) obj;
        return Intrinsics.b(this.a, dr7Var.a) && Intrinsics.b(this.b, dr7Var.b) && Intrinsics.b(this.c, dr7Var.c) && this.d == dr7Var.d && this.e.equals(dr7Var.e);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        return this.e.hashCode() + ij6.d(this.d, (iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("PlantGrassImageUiContent(id=", this.a, ", pic=", this.b, ", fallbackPic=");
        yz0.l(this.d, this.c, ", viewStatus=", ", books=", sbO);
        sbO.append(this.e);
        sbO.append(")");
        return sbO.toString();
    }
}
