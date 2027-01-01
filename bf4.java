package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class bf4 {
    public final List a;
    public final List b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List f340i;

    public bf4(List list, List list2, String str, String str2, String str3, String str4, String str5, ArrayList arrayList, List list3) {
        list3.getClass();
        this.a = list;
        this.b = list2;
        this.c = str;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = str5;
        this.f339h = arrayList;
        this.f340i = list3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bf4)) {
            return false;
        }
        bf4 bf4Var = (bf4) obj;
        return Intrinsics.b(this.a, bf4Var.a) && Intrinsics.b(this.b, bf4Var.b) && Intrinsics.b(this.c, bf4Var.c) && Intrinsics.b(this.d, bf4Var.d) && Intrinsics.b(this.e, bf4Var.e) && Intrinsics.b(this.f, bf4Var.f) && Intrinsics.b(this.g, bf4Var.g) && this.f339h.equals(bf4Var.f339h) && Intrinsics.b(this.f340i, bf4Var.f340i);
    }

    public final int hashCode() {
        List list = this.a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List list2 = this.b;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.d;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        return this.f340i.hashCode() + ((this.f339h.hashCode() + ((iHashCode6 + (str5 != null ? str5.hashCode() : 0)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HallBookSeriesUiContent(gradientList=");
        sb.append(this.a);
        sb.append(", listGradientList=");
        sb.append(this.b);
        sb.append(", bkColor=");
        dv9.x(sb, this.c, ", name=", this.d, ", title=");
        dv9.x(sb, this.e, ", sortName=", this.f, ", id=");
        sb.append(this.g);
        sb.append(", coverPics=");
        sb.append(this.f339h);
        sb.append(", itemContents=");
        return dv9.m(sb, this.f340i, ")");
    }
}
