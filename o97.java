package defpackage;

import android.widget.ImageView;
import android.widget.TextView;
import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class o97 extends QuickMultiTypeViewHolder2 {
    public final Function0 a;
    public final Function2 b;

    public o97(Function0 function0, Function2 function2) {
        super(null, 4, R.layout.item_novel_book_chapter_layout);
        this.a = function0;
        this.b = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, BookCatalog bookCatalog) {
        holder.getClass();
        bookCatalog.getClass();
        int position = getPosition(holder);
        sb5 sb5Var = (sb5) holder.getDataBinding();
        TextView textView = sb5Var.r;
        ImageView imageView = sb5Var.q;
        String chapterName = bookCatalog.getChapterName();
        if (chapterName == null) {
            chapterName = "";
        }
        textView.setText(chapterName);
        boolean zB = Intrinsics.b(bookCatalog.getChapterId(), (String) this.a.invoke());
        TextView textView2 = sb5Var.r;
        if (zB) {
            textView2.setTextColor(ji1.g(R.color.red_red_5));
        } else {
            textView2.setTextColor(bookCatalog.getReadStatus() == 1 ? ji1.g(R.color.texticon_tertiary) : ji1.g(R.color.texticon_primary));
        }
        if (bookCatalog.getLimitedStatus() == 3) {
            imageView.getClass();
            u8b.a(imageView, Integer.valueOf(goa.e(24.0f)), Integer.valueOf(goa.e(14.0f)));
            imageView.setImageResource(R.drawable.icon_novel_catalog_vip);
            imageView.setVisibility(0);
        } else if (bookCatalog.getLockStatus() == 1) {
            imageView.getClass();
            u8b.a(imageView, Integer.valueOf(goa.e(16.0f)), Integer.valueOf(goa.e(16.0f)));
            imageView.setImageResource(R.drawable.icon_novel_catalog_unlock);
            imageView.setVisibility(0);
        } else {
            imageView.getClass();
            imageView.setVisibility(8);
        }
        goa.n(new vb(this, position, bookCatalog, 9), sb5Var.d);
    }
}
