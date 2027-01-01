package com.newleaf.app.android.victor.hall.discover;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$Angle;
import defpackage.cd1;
import defpackage.ds5;
import defpackage.f85;
import defpackage.goa;
import defpackage.hya;
import defpackage.ji1;
import defpackage.lb0;
import defpackage.ql9;
import defpackage.tx1;
import defpackage.u8b;
import defpackage.ux1;
import defpackage.we;
import defpackage.wt2;
import defpackage.wx1;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d extends QuickMultiTypeViewHolder2 {
    public final com.newleaf.app.android.victor.hall.discover.viewmodel.c a;
    public final NumberFormat b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ds5 ds5Var, com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar) {
        super(ds5Var, 0, R.layout.item_discover_staggered_grid_ranking_v2_layout);
        cVar.getClass();
        this.a = cVar;
        this.b = NumberFormat.getNumberInstance(Locale.US);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, com.newleaf.app.android.victor.hall.discover.viewmodel.d dVar) {
        holder.getClass();
        dVar.getClass();
        f85 f85Var = (f85) holder.getDataBinding();
        AppCompatTextView appCompatTextView = f85Var.t;
        RecyclerView recyclerView = f85Var.r;
        HallBookBean hallBookBean = dVar.b;
        String title = hallBookBean.getTitle();
        if (title == null) {
            title = "";
        }
        appCompatTextView.setText(title);
        Object tag = recyclerView.getTag(R.id.key_tag_series_book_list_child_binder);
        wt2 wt2Var = tag instanceof wt2 ? (wt2) tag : null;
        if (wt2Var != null) {
            wt2Var.a = dVar;
        }
        q adapter = recyclerView.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            List<HallBookBean> rank_list = hallBookBean.getRank_list();
            if (rank_list == null) {
                rank_list = EmptyList.INSTANCE;
            }
            hya.r0(observableListMultiTypeAdapter, CollectionsKt.l0(rank_list, 3));
        }
        goa.n(new we(this, 19, holder, dVar), f85Var.s);
        com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar = this.a;
        int i2 = cVar.n;
        String strS = cVar.s();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new DiscoverStaggeredRankingGridV2ViewHolder$postVisibleItemPv$1(dVar, i2, strS, this, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        wt2 wt2Var = new wt2(this, getMLifecycleOwner());
        ConstraintLayout constraintLayout = ((f85) holderOnCreateViewHolder.getDataBinding()).q;
        constraintLayout.getClass();
        u8b.r(goa.e(12.0f), constraintLayout);
        constraintLayout.setBackground(new wx1(kotlin.collections.a.b(new ux1(cd1.i(new tx1(ji1.g(R.color.rs_fills_backgrounds_bg_2), 0.0f), new tx1(Color.parseColor("#FF120808"), 0.4f), new tx1(Color.parseColor("#FF271211"), 0.8f), new tx1(Color.parseColor("#FF3A1614"), 1.0f)), CustomBackgroundLinearDrawable2$Angle.TOP_BOTTOM)), goa.e(12.0f), null, null, 0.0f, 60));
        RecyclerView recyclerView = ((f85) holderOnCreateViewHolder.getDataBinding()).r;
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(viewGroup.getContext()));
        lb0.Y(recyclerView, new ql9(0, goa.e(4.0f), 0, 0, 0, 0, cd1.e(0), 61));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) wt2Var);
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        recyclerView.setTag(R.id.key_tag_series_book_list_child_binder, wt2Var);
        return holderOnCreateViewHolder;
    }
}
