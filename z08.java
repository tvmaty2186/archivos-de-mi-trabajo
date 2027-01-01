package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.player.bean.BookDetailSeriesItem;
import com.newleaf.app.android.victor.view.RoundImageView;
import com.newleaf.app.android.victor.view.SLoadingIndicatorView2;
import com.newleaf.app.android.victor.view.roundview.RoundFrameLayout;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class z08 extends QuickMultiTypeViewHolder2 {
    public final Function0 a;
    public final u44 b;
    public final Function0 c;
    public final Function0 d;
    public final Lazy e;

    public z08(ds5 ds5Var, uz7 uz7Var, fe feVar, uz7 uz7Var2, uz7 uz7Var3) {
        super(ds5Var, 0, R.layout.item_playing_detail_series_book);
        this.a = uz7Var;
        this.b = feVar;
        this.c = uz7Var2;
        this.d = uz7Var3;
        this.e = a.b(new r97(26));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, BookDetailSeriesItem bookDetailSeriesItem) {
        String str;
        int iIntValue;
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        holder.getClass();
        bookDetailSeriesItem.getClass();
        super.onBindViewHolder(holder, bookDetailSeriesItem);
        zc5 zc5Var = (zc5) holder.getDataBinding();
        HallBookBean book_info = bookDetailSeriesItem.getBook_info();
        boolean zX = ji1.x();
        ConstraintLayout constraintLayout = zc5Var.q;
        View view = zc5Var.x;
        TextView textView = zc5Var.w;
        TextView textView2 = zc5Var.u;
        TextView textView3 = zc5Var.v;
        ViewParent parent = constraintLayout.getParent();
        RecyclerView recyclerView = parent instanceof RecyclerView ? (RecyclerView) parent : null;
        int iA = z69.a(300.0f);
        int i2 = z69.i() - z69.a(32.0f);
        if (recyclerView != null) {
            int width = recyclerView.getWidth();
            Integer numValueOf2 = Integer.valueOf(width);
            if (width <= 0) {
                numValueOf2 = null;
            }
            if (numValueOf2 != null) {
                i2 = numValueOf2.intValue();
            }
        }
        Integer numValueOf3 = Integer.valueOf(i2);
        if (i2 <= 0) {
            numValueOf3 = null;
        }
        if (numValueOf3 != null && (iIntValue = numValueOf3.intValue()) <= iA) {
            iA = iIntValue;
        }
        int iA2 = z69.a(96.0f);
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams == null || layoutParams.width != iA) {
            u8b.a(constraintLayout, Integer.valueOf(iA), Integer.valueOf(iA2));
        }
        textView3.setTextSize(2, 14.0f);
        textView2.setTextSize(2, 12.0f);
        textView.setTextSize(2, 12.0f);
        RoundFrameLayout roundFrameLayout = zc5Var.r;
        if (zX) {
            roundFrameLayout.a.e(0.0f, 4.0f, 0.0f, 4.0f);
        } else {
            roundFrameLayout.a.e(4.0f, 0.0f, 4.0f, 0.0f);
        }
        Set set = x94.a;
        String book_pic = book_info != null ? book_info.getBook_pic() : null;
        RoundImageView roundImageView = zc5Var.s;
        roundImageView.getClass();
        x94.g(book_pic, roundImageView, numValueOf, numValueOf, null, (Pair) this.e.getValue(), false, false, te6.F0(bookDetailSeriesItem) == 3, null, 7120);
        view.setBackgroundResource(zX ? R.drawable.bg_mask_mask_right_corner4 : R.drawable.bg_mask_mask_left_corner4);
        textView3.setText(te6.E0(bookDetailSeriesItem));
        HallBookBean book_info2 = bookDetailSeriesItem.getBook_info();
        String book_title = book_info2 != null ? book_info2.getBook_title() : null;
        Lazy lazy = qy9.a;
        if (book_title == null) {
            book_title = "";
        }
        textView2.setText(book_title);
        te6.P(textView, bookDetailSeriesItem);
        SLoadingIndicatorView2 sLoadingIndicatorView2 = zc5Var.t;
        sLoadingIndicatorView2.getClass();
        Function0 function0 = this.a;
        te6.O(view, sLoadingIndicatorView2, function0 != null ? (String) function0.invoke() : null, te6.B0(bookDetailSeriesItem));
        goa.n(new ft6(this, 14, bookDetailSeriesItem, holder), constraintLayout);
        int position = getPosition(holder);
        PvPage pvPage = PvPage.BookDetail;
        Function0 function1 = this.c;
        if (function1 != null && (str = (String) function1.invoke()) != null) {
            if (str.length() <= 0) {
                str = null;
            }
            if (str != null) {
                pvPage.setSceneName(str);
            }
        }
        ExecutorService executorService = od8.a;
        od8.b(pvPage, 0, null, getMLifecycleOwner(), new lh1(position, bookDetailSeriesItem, this, 11), 22);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        return super.onCreateViewHolder(layoutInflater, viewGroup);
    }
}
