package com.newleaf.app.android.victor.hall.discover;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.MultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import defpackage.ds5;
import defpackage.dv2;
import defpackage.ev2;
import defpackage.f6c;
import defpackage.goa;
import defpackage.ho2;
import defpackage.ji1;
import defpackage.u8b;
import defpackage.z69;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f extends QuickMultiTypeViewHolderNoBinding {
    public final /* synthetic */ ev2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ev2 ev2Var, ds5 ds5Var) {
        super(ds5Var, R.layout.item_hall_watch_history_child_layout);
        this.a = ev2Var;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, HallBookBean hallBookBean) {
        String strP;
        HallBookShelf hallBookShelf;
        baseRecyclerViewRootViewHolder.getClass();
        hallBookBean.getClass();
        int position = getPosition(baseRecyclerViewRootViewHolder);
        TextView textView = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_read);
        View view = baseRecyclerViewRootViewHolder.itemView;
        view.getClass();
        u8b.r(goa.e(4.0f), view);
        f6c.A((ImageView) baseRecyclerViewRootViewHolder.view(R.id.img_poster), hallBookBean.getBook_pic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, new Pair(Integer.valueOf(z69.a(66.0f)), Integer.valueOf(z69.a(88.0f))), false, Integer.valueOf(goa.e(66.0f)), 6072);
        TextView textView2 = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_book_name);
        String book_title = hallBookBean.getBook_title();
        if (book_title == null) {
            book_title = "";
        }
        textView2.setText(book_title);
        TextView textView3 = (TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_progress);
        try {
            Locale locale = Locale.ENGLISH;
            String strO = ji1.o(R.string.ch_d_d);
            strO.getClass();
            strP = String.format(locale, strO, Arrays.copyOf(new Object[]{Integer.valueOf(hallBookBean.getReadEpisode()), Integer.valueOf(hallBookBean.getChapter_count())}, 2));
        } catch (Exception unused) {
            strP = ji1.p(R.string.ch_d_d, Integer.valueOf(hallBookBean.getReadEpisode()), Integer.valueOf(hallBookBean.getChapter_count()));
        }
        textView3.setText(strP);
        MultiTypeAdapter adapter = getAdapter();
        ho2 ho2Var = adapter instanceof ho2 ? (ho2) adapter : null;
        if (Intrinsics.b((ho2Var == null || (hallBookShelf = ho2Var.f2944i) == null) ? null : hallBookShelf.getItemColor(), "red")) {
            textView.setBackgroundResource(R.drawable.bg_e52e2e_corner_4);
        } else {
            textView.setBackgroundResource(R.drawable.bg_ffffff_alpha_10_corner4);
        }
        MultiTypeAdapter adapter2 = getAdapter();
        ho2 ho2Var2 = adapter2 instanceof ho2 ? (ho2) adapter2 : null;
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        ev2 ev2Var = this.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new DiscoverWatchHistoryViewHolderV2$collectBookPv$1(ev2Var, position, hallBookBean, ho2Var2, null));
        goa.n(new dv2(ev2Var, baseRecyclerViewRootViewHolder, position, hallBookBean, this), baseRecyclerViewRootViewHolder.itemView);
    }
}
