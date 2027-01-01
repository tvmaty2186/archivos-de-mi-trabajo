package defpackage;

import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ud9 {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final int e;
    public final boolean f;
    public final Integer g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Long f4285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Long f4286i;
    public final BookMarkInfo j;
    public final boolean k;

    public ud9(String str, String str2, boolean z, int i2, int i3, boolean z2, Integer num, Long l, Long l2, BookMarkInfo bookMarkInfo, boolean z3) {
        this.a = str;
        this.b = str2;
        this.c = z;
        this.d = i2;
        this.e = i3;
        this.f = z2;
        this.g = num;
        this.f4285h = l;
        this.f4286i = l2;
        this.j = bookMarkInfo;
        this.k = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ud9)) {
            return false;
        }
        ud9 ud9Var = (ud9) obj;
        return this.a.equals(ud9Var.a) && Intrinsics.b(this.b, ud9Var.b) && this.c == ud9Var.c && this.d == ud9Var.d && this.e == ud9Var.e && this.f == ud9Var.f && Intrinsics.b(this.g, ud9Var.g) && Intrinsics.b(this.f4285h, ud9Var.f4285h) && Intrinsics.b(this.f4286i, ud9Var.f4286i) && Intrinsics.b(this.j, ud9Var.j) && this.k == ud9Var.k;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        int iA = qub.a(ij6.d(this.e, ij6.d(this.d, qub.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.c), 31), 31), 31, this.f);
        Integer num = this.g;
        int iHashCode2 = (iA + (num == null ? 0 : num.hashCode())) * 31;
        Long l = this.f4285h;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.f4286i;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        BookMarkInfo bookMarkInfo = this.j;
        return Boolean.hashCode(this.k) + ((iHashCode4 + (bookMarkInfo != null ? bookMarkInfo.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = dv9.o("SeriesSeasonUiContent(name=", this.a, ", coverUrl=", this.b, ", isUpcoming=");
        sbO.append(this.c);
        sbO.append(", readEpisode=");
        sbO.append(this.d);
        sbO.append(", totalEpisodes=");
        sbO.append(this.e);
        sbO.append(", hasBook=");
        sbO.append(this.f);
        sbO.append(", bookType=");
        sbO.append(this.g);
        sbO.append(", readCount=");
        sbO.append(this.f4285h);
        sbO.append(", score=");
        sbO.append(this.f4286i);
        sbO.append(", bookMark=");
        sbO.append(this.j);
        sbO.append(", showScore=");
        return js1.l(sbO, this.k, ")");
    }
}
