package defpackage;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.RoundImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class mp0 extends c0 {
    public final RoundImageView c;
    public final BookMarkView d;
    public final ConstraintLayout e;
    public final AppCompatImageView f;
    public final AppCompatTextView g;

    public mp0(View view) {
        super(view);
        View viewFindViewById = view.findViewById(R.id.iv_book_poster);
        viewFindViewById.getClass();
        this.c = (RoundImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.bookMarkView);
        viewFindViewById2.getClass();
        this.d = (BookMarkView) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(R.id.item_container);
        viewFindViewById3.getClass();
        this.e = (ConstraintLayout) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(R.id.iv_book_cover);
        viewFindViewById4.getClass();
        this.f = (AppCompatImageView) viewFindViewById4;
        this.g = (AppCompatTextView) view.findViewById(R.id.tv_share);
    }

    public final void a(int i2, int i3) {
        BookMarkView bookMarkView = this.d;
        ViewGroup.LayoutParams layoutParams = bookMarkView.getLayoutParams();
        ConstraintLayout.LayoutParams layoutParams2 = layoutParams instanceof ConstraintLayout.LayoutParams ? (ConstraintLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = 0;
        layoutParams2.setMarginEnd(0);
        layoutParams2.setMarginStart(i2);
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = i3;
        bookMarkView.setLayoutParams(layoutParams2);
    }
}
