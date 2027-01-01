package com.newleaf.app.android.victor.search;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.view.BookMarkView;
import com.newleaf.app.android.victor.view.RoundImageView;
import defpackage.abc;
import defpackage.f6c;
import defpackage.f89;
import defpackage.ft6;
import defpackage.goa;
import defpackage.j89;
import defpackage.js1;
import defpackage.lb0;
import defpackage.od8;
import defpackage.ou2;
import defpackage.qv7;
import defpackage.t97;
import defpackage.td5;
import defpackage.w89;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class h extends w89 {
    public final /* synthetic */ SearchActivity b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(SearchActivity searchActivity) {
        super(searchActivity, R.layout.item_search_book, null);
        this.b = searchActivity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.w89, com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, f89 f89Var) {
        Object obj;
        int iE;
        holder.getClass();
        f89Var.getClass();
        super.onBindViewHolder(holder, (Object) f89Var);
        RoundImageView roundImageView = ((td5) holder.getDataBinding()).q.t;
        HallBookBean hallBookBean = f89Var.c;
        int i2 = f89Var.a;
        String book_pic = hallBookBean.getBook_pic();
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        f6c.A(roundImageView, book_pic, numValueOf, numValueOf, null, new Pair(Integer.valueOf(goa.e(96.0f)), Integer.valueOf(goa.e(128.0f))), hallBookBean.needLoadImageForARGB8888(), Integer.valueOf(goa.e(96.0f)), 5552);
        ImageView imageView = ((td5) holder.getDataBinding()).q.s;
        imageView.getClass();
        imageView.setVisibility(0);
        lb0.X(imageView, hallBookBean.isCollect());
        SearchActivity searchActivity = this.b;
        goa.n(new ft6(f89Var, 18, searchActivity, imageView), imageView);
        View view = ((td5) holder.getDataBinding()).d;
        view.getClass();
        int i3 = SearchActivity.J;
        if (searchActivity.M(f89Var)) {
            iE = searchActivity.L(f89Var);
        } else {
            ObservableArrayList observableArrayList = ((SearchViewModel) searchActivity.D()).k;
            int size = observableArrayList.size();
            int i4 = 0;
            do {
                if (i4 >= size) {
                    obj = null;
                    break;
                } else {
                    obj = observableArrayList.get(i4);
                    i4++;
                }
            } while (!(obj instanceof j89));
            iE = obj == null ? goa.e(12.0f) : goa.e(3.0f);
            if (i2 != 1) {
                iE = goa.e(16.0f);
            }
        }
        int iE2 = goa.e(16.0f);
        int iE3 = goa.e(16.0f);
        if (view.getPaddingLeft() != iE2 || view.getPaddingTop() != iE || view.getPaddingRight() != iE3 || view.getPaddingBottom() != 0) {
            view.setPadding(iE2, iE, iE3, 0);
        }
        ((td5) holder.getDataBinding()).q.x(Integer.valueOf(i2 - 1));
        ExecutorService executorService = od8.a;
        od8.b(PvPage.Search, 0, null, getMLifecycleOwner(), new t97(19, hallBookBean, f89Var), 22);
        if (f89Var.e) {
            BookMarkView bookMarkView = ((td5) holder.getDataBinding()).q.q;
            bookMarkView.getClass();
            bookMarkView.setVisibility(8);
        } else {
            ou2.b(((td5) holder.getDataBinding()).q.q, hallBookBean.getBook_mark());
        }
        List<String> theme = hallBookBean.getTheme();
        String str = theme != null ? (String) CollectionsKt.R(0, theme) : null;
        TextView textView = ((td5) holder.getDataBinding()).q.A;
        textView.getClass();
        textView.setVisibility((str == null || str.length() == 0) ? 8 : 0);
        TextView textView2 = ((td5) holder.getDataBinding()).q.A;
        textView2.getClass();
        searchActivity.P(textView2, str);
        if (f89Var.d) {
            TextView textView3 = ((td5) holder.getDataBinding()).q.y;
            textView3.getClass();
            textView3.setVisibility(8);
            ImageView imageView2 = ((td5) holder.getDataBinding()).q.u;
            imageView2.getClass();
            imageView2.setVisibility(8);
            ConstraintLayout constraintLayout = ((td5) holder.getDataBinding()).q.r;
            constraintLayout.getClass();
            constraintLayout.setVisibility(0);
            TextView textView4 = ((td5) holder.getDataBinding()).q.x;
            textView4.getClass();
            lb0.a0(textView4, hallBookBean.getBook_type(), hallBookBean.getRead_count(), hallBookBean.getScore());
        } else {
            TextView textView5 = ((td5) holder.getDataBinding()).q.y;
            textView5.getClass();
            textView5.setVisibility(0);
            ImageView imageView3 = ((td5) holder.getDataBinding()).q.u;
            imageView3.getClass();
            imageView3.setVisibility(0);
            ConstraintLayout constraintLayout2 = ((td5) holder.getDataBinding()).q.r;
            constraintLayout2.getClass();
            constraintLayout2.setVisibility(4);
        }
        ((td5) holder.getDataBinding()).q.v.getClass();
        hallBookBean.getBook_title();
        TextView textView6 = ((td5) holder.getDataBinding()).q.v;
        textView6.getClass();
        searchActivity.P(textView6, hallBookBean.getBook_title());
        ((td5) holder.getDataBinding()).q.z.getClass();
        hallBookBean.getSpecial_desc();
        TextView textView7 = ((td5) holder.getDataBinding()).q.w;
        textView7.getClass();
        String bookSubTitle = hallBookBean.getBookSubTitle();
        textView7.setVisibility((bookSubTitle == null || bookSubTitle.length() == 0) ? 8 : 0);
        String bookSubTitle2 = hallBookBean.getBookSubTitle();
        if (bookSubTitle2 != null && bookSubTitle2.length() != 0) {
            String string = searchActivity.getString(R.string.search_result_alias_prefix);
            String bookSubTitle3 = hallBookBean.getBookSubTitle();
            if (bookSubTitle3 == null) {
                bookSubTitle3 = "";
            }
            String strI = js1.i(string, " ", bookSubTitle3);
            TextView textView8 = ((td5) holder.getDataBinding()).q.w;
            textView8.getClass();
            searchActivity.P(textView8, strI);
        }
        goa.n(new qv7(22, searchActivity, f89Var), holder.itemView);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        abc.I(this.b);
        return super.onCreateViewHolder(layoutInflater, viewGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onViewRecycled(c0 c0Var) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        holder.getClass();
        super.onViewRecycled(holder);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = ((td5) holder.getDataBinding()).q.s.animate();
        if (viewPropertyAnimatorAnimate != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
    }
}
