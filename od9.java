package defpackage;

import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class od9 {
    public final String a;
    public final HallBookBean b;
    public final String c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ud9 f3791h;

    public od9(String str, HallBookBean hallBookBean, String str2, boolean z, boolean z2, int i2, int i3) {
        this.a = str;
        this.b = hallBookBean;
        this.c = str2;
        this.d = z;
        this.e = z2;
        this.f = i2;
        this.g = i3;
        Integer numValueOf = Integer.valueOf(hallBookBean.getBook_type());
        Long lValueOf = Long.valueOf(hallBookBean.getRead_count());
        Long lValueOf2 = Long.valueOf(hallBookBean.getScore());
        BookMarkInfo book_mark = hallBookBean.getBook_mark();
        this.f3791h = new ud9(str, str2, z, i2, i3, true, numValueOf, lValueOf, lValueOf2, book_mark != null ? BookMarkInfo.copy$default(book_mark, 0, null, null, null, 15, null) : null, xxa.a.m0());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof od9)) {
            return false;
        }
        od9 od9Var = (od9) obj;
        return this.a.equals(od9Var.a) && this.b.equals(od9Var.b) && Intrinsics.b(this.c, od9Var.c) && this.d == od9Var.d && this.e == od9Var.e && this.f == od9Var.f && this.g == od9Var.g;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        String str = this.c;
        return Integer.hashCode(this.g) + ij6.d(this.f, qub.a(qub.a((iHashCode + (str == null ? 0 : str.hashCode())) * 31, 31, this.d), 31, this.e), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SeriesSeasonCard(name=");
        sb.append(this.a);
        sb.append(", book=");
        sb.append(this.b);
        sb.append(", coverUrl=");
        dv9.y(sb, this.c, ", isUpcoming=", this.d, ", hasTrailer=");
        sb.append(this.e);
        sb.append(", readEpisode=");
        sb.append(this.f);
        sb.append(", totalEpisodes=");
        return js1.k(sb, ")", this.g);
    }
}
