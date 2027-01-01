package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pd9 {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public String e;
    public List f;
    public ArrayList g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3875h;

    public pd9(String str, int i2, int i3, int i4, String str2, List list, ArrayList arrayList, int i5) {
        list.getClass();
        this.a = str;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = str2;
        this.f = list;
        this.g = arrayList;
        this.f3875h = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pd9)) {
            return false;
        }
        pd9 pd9Var = (pd9) obj;
        return this.a.equals(pd9Var.a) && this.b == pd9Var.b && this.c == pd9Var.c && this.d == pd9Var.d && this.e.equals(pd9Var.e) && Intrinsics.b(this.f, pd9Var.f) && this.g.equals(pd9Var.g) && this.f3875h == pd9Var.f3875h;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f3875h) + ((this.g.hashCode() + dv9.a(y02.d(ij6.d(this.d, ij6.d(this.c, ij6.d(this.b, this.a.hashCode() * 31, 31), 31), 31), 31, this.e), 31, this.f)) * 31);
    }

    public final String toString() {
        String str = this.e;
        List list = this.f;
        ArrayList arrayList = this.g;
        StringBuilder sbL = v10.l(this.b, "SeriesSeasonShelfModel(componentId=", this.a, ", shelfId=", ", tabId=");
        dv9.r(this.c, this.d, ", hallId=", ", title=", sbL);
        js1.t(sbL, str, ", commonTags=", list, ", seasons=");
        sbL.append(arrayList);
        sbL.append(", position=");
        sbL.append(this.f3875h);
        sbL.append(")");
        return sbL.toString();
    }
}
