package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.hall.discover.viewmodel.h;
import com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListActivity;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.RoundImageView;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import jp.wasabeef.glide.transformations.BlurTransformation;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class it2 extends QuickMultiTypeViewHolder2 {
    public final c a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public it2(ds5 ds5Var, c cVar) {
        super(ds5Var, 0, R.layout.item_discover_staggered_grid_series_list_item_layout);
        cVar.getClass();
        this.a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final QuickMultiTypeViewHolder2.Holder holder, h hVar) {
        holder.getClass();
        hVar.getClass();
        l85 l85Var = (l85) holder.getDataBinding();
        Integer numValueOf = Integer.valueOf(R.drawable.icon_poster_default);
        final boolean z = false;
        if (r32.z().booleanValue()) {
            RoundImageView roundImageView = l85Var.r;
            roundImageView.getClass();
            roundImageView.setVisibility(8);
            l85Var.v.setBackgroundColor(Color.parseColor("#291C1C"));
        } else {
            RoundImageView roundImageView2 = l85Var.r;
            roundImageView2.getClass();
            roundImageView2.setVisibility(0);
            View view = l85Var.v;
            view.setBackgroundColor(pq1.getColor(view.getContext(), R.color.mask_mask));
            Set set = x94.a;
            String strB = hVar.b();
            RoundImageView roundImageView3 = l85Var.r;
            roundImageView3.getClass();
            x94.m(strB, roundImageView3, 0, numValueOf, numValueOf, null, new BlurTransformation(25, 15), null, false, false, false, new ImageProcessOptions(Integer.valueOf(z69.i() / 3), null, null, 6, null), 8096);
        }
        RecyclerView recyclerView = l85Var.s;
        TextView textView = l85Var.u;
        textView.setText(hVar.c());
        goa.n(new Function0(this) { // from class: gt2
            public final /* synthetic */ it2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i2 = z;
                QuickMultiTypeViewHolder2.Holder holder2 = holder;
                it2 it2Var = this.b;
                switch (i2) {
                    case 0:
                        it2Var.c(holder2);
                        it2Var.b(holder2);
                        break;
                    default:
                        it2Var.c(holder2);
                        it2Var.b(holder2);
                        break;
                }
                return Unit.a;
            }
        }, textView);
        final int i2 = 1;
        goa.n(new Function0(this) { // from class: gt2
            public final /* synthetic */ it2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                QuickMultiTypeViewHolder2.Holder holder2 = holder;
                it2 it2Var = this.b;
                switch (i3) {
                    case 0:
                        it2Var.c(holder2);
                        it2Var.b(holder2);
                        break;
                    default:
                        it2Var.c(holder2);
                        it2Var.b(holder2);
                        break;
                }
                return Unit.a;
            }
        }, l85Var.t);
        Object tag = recyclerView.getTag(R.id.key_tag_series_book_list_child_binder);
        ht2 ht2Var = tag instanceof ht2 ? (ht2) tag : null;
        if (ht2Var != null) {
            ht2Var.a = hVar;
        }
        q adapter = recyclerView.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            List<HallBookBean> rank_list = hVar.b.getRank_list();
            if (rank_list == null) {
                rank_list = EmptyList.INSTANCE;
            }
            hya.r0(observableListMultiTypeAdapter, rank_list);
        }
        c cVar = this.a;
        hVar.a(cVar.n, cVar.s(), getMLifecycleOwner());
    }

    public final void b(QuickMultiTypeViewHolder2.Holder holder) {
        int position = getPosition(holder);
        h hVar = null;
        if (position != -1) {
            Object objR = CollectionsKt.R(position, getAdapter().getItems());
            if (objR instanceof h) {
                hVar = (h) objR;
            }
        }
        if (hVar == null) {
            return;
        }
        HallBookBean hallBookBean = hVar.b;
        int i2 = SeriesSecondaryListActivity.F;
        Context context = holder.itemView.getContext();
        context.getClass();
        String strC = hVar.c();
        int sortType = hallBookBean.getSortType();
        String rankListConditions = hallBookBean.getRankListConditions();
        if (rankListConditions == null) {
            rankListConditions = "";
        }
        jx6.A(context, strC, sortType, rankListConditions);
    }

    /* JADX WARN: Code duplicated, block: B:4:0x0008  */
    public final void c(QuickMultiTypeViewHolder2.Holder holder) {
        h hVar;
        HallBookBean hallBookBean;
        int position = getPosition(holder);
        String book_id = null;
        if (position == -1) {
            hVar = null;
        } else {
            Object objR = CollectionsKt.R(position, getAdapter().getItems());
            if (objR instanceof h) {
                hVar = (h) objR;
            } else {
                hVar = null;
            }
        }
        LinkedHashMap linkedHashMapN = v10.n("_scene_name", "main_scene", "_page_name", "discover");
        linkedHashMapN.put("_element_name", "explore_more");
        if (hVar != null && (hallBookBean = hVar.b) != null) {
            book_id = hallBookBean.getBook_id();
        }
        if (book_id == null) {
            book_id = "";
        }
        linkedHashMapN.put("_story_id", book_id);
        linkedHashMapN.put("shelf_id", Integer.valueOf(hVar != null ? hVar.c : 0));
        linkedHashMapN.put("sort_type", Integer.valueOf(hVar != null ? hVar.b.getSortType() : 0));
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        cVar.getClass();
        cVar.I("m_widget_click", "", linkedHashMapN);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ht2 ht2Var = new ht2(this, getMLifecycleOwner());
        ConstraintLayout constraintLayout = ((l85) holderOnCreateViewHolder.getDataBinding()).q;
        constraintLayout.getClass();
        u8b.r(goa.e(4.0f), constraintLayout);
        RecyclerView recyclerView = ((l85) holderOnCreateViewHolder.getDataBinding()).s;
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(viewGroup.getContext()));
        lb0.Y(recyclerView, new ql9(0, goa.e(8.0f), 0, 0, 0, 0, cd1.e(0), 61));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) ht2Var);
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        recyclerView.setTag(R.id.key_tag_series_book_list_child_binder, ht2Var);
        return holderOnCreateViewHolder;
    }
}
