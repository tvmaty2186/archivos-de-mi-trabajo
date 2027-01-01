package defpackage;

import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.view.ObliqueLineTextView;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class lf1 extends QuickMultiTypeViewHolder2 {
    public final dd0 a;
    public final Function2 b;

    public lf1(dd0 dd0Var, Function2 function2) {
        super(null, 4, R.layout.item_comic_book_chapter_layout);
        this.a = dd0Var;
        this.b = function2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, BookCatalog bookCatalog) {
        holder.getClass();
        bookCatalog.getClass();
        int position = getPosition(holder);
        g75 g75Var = (g75) holder.getDataBinding();
        TextView textView = g75Var.r;
        ObliqueLineTextView obliqueLineTextView = g75Var.s;
        String chapterName = bookCatalog.getChapterName();
        if (chapterName == null) {
            chapterName = "";
        }
        textView.setText(chapterName);
        String chapterId = bookCatalog.getChapterId();
        dd0 dd0Var = this.a;
        boolean zB = Intrinsics.b(chapterId, dd0Var != null ? dd0Var.C() : null);
        TextView textView2 = g75Var.r;
        if (zB) {
            textView2.setTextColor(ji1.g(R.color.red_red_5));
        } else {
            textView2.setTextColor(bookCatalog.getReadStatus() == 1 ? ji1.g(R.color.texticon_tertiary) : ji1.g(R.color.texticon_primary));
        }
        int lockStatus = bookCatalog.getLockStatus();
        Group group = g75Var.q;
        if (lockStatus == 1) {
            group.getClass();
            group.setVisibility(0);
            g75Var.t.setText(String.valueOf(bookCatalog.getUnlockCoins()));
            if (bookCatalog.getOriginalUnlockCoins() <= 0 || bookCatalog.getOriginalUnlockCoins() <= bookCatalog.getUnlockCoins()) {
                obliqueLineTextView.getClass();
                obliqueLineTextView.setVisibility(8);
            } else {
                obliqueLineTextView.getClass();
                obliqueLineTextView.setVisibility(0);
                obliqueLineTextView.setText(String.valueOf(bookCatalog.getOriginalUnlockCoins()));
            }
        } else {
            group.getClass();
            group.setVisibility(8);
        }
        goa.n(new vb(this, position, bookCatalog, 2), g75Var.d);
    }
}
