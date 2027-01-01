package defpackage;

import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g08 extends r34 {
    public final BookDetailSeriesItem m;
    public final int n;
    public final int o;

    public g08(BookDetailSeriesItem bookDetailSeriesItem, int i2, int i3) {
        bookDetailSeriesItem.getClass();
        this.m = bookDetailSeriesItem;
        this.n = i2;
        this.o = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g08)) {
            return false;
        }
        g08 g08Var = (g08) obj;
        return Intrinsics.b(this.m, g08Var.m) && this.n == g08Var.n && this.o == g08Var.o;
    }

    public final int hashCode() {
        return Integer.hashCode(this.o) + ij6.d(this.n, this.m.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PlayingDetailRelatedBookModel(book=");
        sb.append(this.m);
        sb.append(", position=");
        sb.append(this.n);
        sb.append(", topMarginDp=");
        return js1.k(sb, ")", this.o);
    }
}
