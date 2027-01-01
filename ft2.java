package defpackage;

import android.content.Context;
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
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.hall.discover.viewmodel.h;
import com.newleaf.app.android.victor.hall.serieslist.SeriesSecondaryListActivity;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ft2 extends QuickMultiTypeViewHolder2 {
    public final c a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ft2(ds5 ds5Var, c cVar) {
        super(ds5Var, 0, R.layout.item_discover_staggered_grid_series_list_v2_layout);
        cVar.getClass();
        this.a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final QuickMultiTypeViewHolder2.Holder holder, h hVar) {
        holder.getClass();
        hVar.getClass();
        m85 m85Var = (m85) holder.getDataBinding();
        hw6.L(m85Var, hVar.b());
        AppCompatTextView appCompatTextView = m85Var.u;
        appCompatTextView.setText(hVar.c());
        final int i2 = 0;
        goa.n(new Function0(this) { // from class: dt2
            public final /* synthetic */ ft2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i3 = i2;
                QuickMultiTypeViewHolder2.Holder holder2 = holder;
                ft2 ft2Var = this.b;
                switch (i3) {
                    case 0:
                        ft2Var.c(holder2);
                        ft2Var.b(holder2);
                        break;
                    default:
                        ft2Var.c(holder2);
                        ft2Var.b(holder2);
                        break;
                }
                return Unit.a;
            }
        }, appCompatTextView);
        final int i3 = 1;
        goa.n(new Function0(this) { // from class: dt2
            public final /* synthetic */ ft2 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i4 = i3;
                QuickMultiTypeViewHolder2.Holder holder2 = holder;
                ft2 ft2Var = this.b;
                switch (i4) {
                    case 0:
                        ft2Var.c(holder2);
                        ft2Var.b(holder2);
                        break;
                    default:
                        ft2Var.c(holder2);
                        ft2Var.b(holder2);
                        break;
                }
                return Unit.a;
            }
        }, m85Var.t);
        RecyclerView recyclerView = m85Var.s;
        Object tag = recyclerView.getTag(R.id.key_tag_series_book_list_child_binder);
        et2 et2Var = tag instanceof et2 ? (et2) tag : null;
        if (et2Var != null) {
            et2Var.a = hVar;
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
        et2 et2Var = new et2(this, getMLifecycleOwner());
        ConstraintLayout constraintLayout = ((m85) holderOnCreateViewHolder.getDataBinding()).q;
        constraintLayout.getClass();
        u8b.r(goa.e(12.0f), constraintLayout);
        RecyclerView recyclerView = ((m85) holderOnCreateViewHolder.getDataBinding()).s;
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new LinearLayoutManager(viewGroup.getContext()));
        lb0.Y(recyclerView, new ql9(0, goa.e(4.0f), 0, 0, 0, 0, cd1.e(0), 61));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(HallBookBean.class, (ItemViewDelegate) et2Var);
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        recyclerView.setTag(R.id.key_tag_series_book_list_child_binder, et2Var);
        return holderOnCreateViewHolder;
    }
}
