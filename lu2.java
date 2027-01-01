package defpackage;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.s;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.BaseRecyclerViewRootViewHolder;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallRankDetail;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.view.LoadFailView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lu2 extends QuickMultiTypeViewHolderNoBinding {
    public final ds5 a;
    public final c b;
    public final int c;
    public final Lazy d;
    public final Lazy e;

    public lu2(ds5 ds5Var, c cVar) {
        super(ds5Var, R.layout.view_item_hall_trend_rank_layout);
        this.a = ds5Var;
        this.b = cVar;
        this.c = 4;
        this.d = a.b(new nt2(3));
        this.e = a.b(new nt2(4));
    }

    public static final void a(lu2 lu2Var, TextView textView, boolean z) {
        textView.setBackgroundResource(z ? R.drawable.bg_ffffff_alpha_20_corner4 : R.drawable.bg_ffffff_alpha_10_corner4);
        textView.setTextColor(z ? pq1.getColor(textView.getContext(), R.color.texticon_primary) : pq1.getColor(textView.getContext(), R.color.texticon_tertiary));
    }

    public static HallRankDetail b(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder) {
        Object next;
        List<Object> items;
        q adapter = ((RecyclerView) baseRecyclerViewRootViewHolder.view(R.id.rlv_rank_tab)).getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null && (items = observableListMultiTypeAdapter.getItems()) != null) {
            Iterator<T> it = items.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if ((next instanceof HallRankDetail) && ((HallRankDetail) next).isSelect()) {
                    break;
                }
            }
        } else {
            next = null;
            break;
        }
        if (next instanceof HallRankDetail) {
            return (HallRankDetail) next;
        }
        return null;
    }

    public static void c(RecyclerView recyclerView) {
        recyclerView.clearOnScrollListeners();
        recyclerView.setOnFlingListener(null);
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setHasFixedSize(true);
        Object tag = recyclerView.getTag(R.id.key_tag_decoration);
        if (tag == null || !(tag instanceof s)) {
            return;
        }
        recyclerView.removeItemDecoration((s) tag);
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, ng4 ng4Var) {
        baseRecyclerViewRootViewHolder.getClass();
        ng4Var.getClass();
        super.onBindViewHolder(baseRecyclerViewRootViewHolder, ng4Var);
        HallBookShelf hallBookShelf = ng4Var.b;
        w34.M((TextView) baseRecyclerViewRootViewHolder.view(R.id.tv_shelf_name), hallBookShelf.getBookshelf_name());
        RecyclerView recyclerView = (RecyclerView) baseRecyclerViewRootViewHolder.view(R.id.rlv_rank_tab);
        List rank_list = hallBookShelf.getRank_list();
        if ((rank_list != null ? rank_list.size() : 0) > 1) {
            goa.s(recyclerView);
        } else {
            goa.i(recyclerView);
        }
        q adapter = recyclerView.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            if (rank_list == null) {
                rank_list = EmptyList.INSTANCE;
            }
            hya.s0(observableListMultiTypeAdapter, rank_list);
            if (!rank_list.isEmpty()) {
                recyclerView.post(new qo2(recyclerView, 5));
            }
        }
        q adapter2 = ((RecyclerView) baseRecyclerViewRootViewHolder.view(R.id.rlv_rank_list)).getAdapter();
        ho2 ho2Var = adapter2 instanceof ho2 ? (ho2) adapter2 : null;
        if (ho2Var != null) {
            ho2Var.b(ng4Var);
        }
        ArrayList<HallRankDetail> rank_list2 = hallBookShelf.getRank_list();
        e(baseRecyclerViewRootViewHolder, rank_list2 != null ? (HallRankDetail) CollectionsKt.R(0, rank_list2) : null);
    }

    public final void e(BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolder, HallRankDetail hallRankDetail) {
        LoadFailView loadFailView = (LoadFailView) baseRecyclerViewRootViewHolder.view(R.id.load_fail_view);
        if (hallRankDetail == null) {
            loadFailView.i();
            return;
        }
        this.b.r(hallRankDetail.getShelfId(), hallRankDetail.getTitle(), hallRankDetail.getTimeFilter(), new iu2(loadFailView, 0), new kp2(loadFailView, 4), new ee1(loadFailView, this, baseRecyclerViewRootViewHolder));
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolderNoBinding, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final BaseRecyclerViewRootViewHolder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        ds5 ds5Var = this.a;
        layoutInflater.getClass();
        viewGroup.getClass();
        BaseRecyclerViewRootViewHolder baseRecyclerViewRootViewHolderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        View view = baseRecyclerViewRootViewHolderOnCreateViewHolder.itemView;
        view.getClass();
        u8b.t(view);
        try {
            RecyclerView recyclerView = (RecyclerView) baseRecyclerViewRootViewHolderOnCreateViewHolder.view(R.id.rlv_rank_tab);
            c(recyclerView);
            recyclerView.setRecycledViewPool((tp8) this.d.getValue());
            ku2 ku2Var = new ku2(this, recyclerView, baseRecyclerViewRootViewHolderOnCreateViewHolder, ds5Var);
            ho2 ho2Var = new ho2();
            ho2Var.register(HallRankDetail.class, (ItemViewDelegate) ku2Var);
            recyclerView.setAdapter(ho2Var);
            lb0.Y(recyclerView, new ql9(z69.a(8.0f), 0, 0, 0, z69.a(16.0f), z69.a(16.0f), null, 78));
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            RecyclerView recyclerView2 = (RecyclerView) baseRecyclerViewRootViewHolderOnCreateViewHolder.view(R.id.rlv_rank_list);
            c(recyclerView2);
            recyclerView2.setRecycledViewPool((tp8) this.e.getValue());
            c cVar = this.b;
            hu2 hu2Var = new hu2(this, baseRecyclerViewRootViewHolderOnCreateViewHolder);
            ds5Var.getClass();
            cVar.getClass();
            com.newleaf.app.android.victor.hall.discover.rank.a aVar = new com.newleaf.app.android.victor.hall.discover.rank.a(ds5Var, R.layout.item_hall_trend_rank_book_layout);
            aVar.a = cVar;
            aVar.b = hu2Var;
            ho2 ho2Var2 = new ho2();
            ho2Var2.register(HallBookBean.class, (ItemViewDelegate) aVar);
            recyclerView2.setAdapter(ho2Var2);
            GridLayoutManager gridLayoutManager = new GridLayoutManager(recyclerView2.getContext(), this.c);
            gridLayoutManager.setOrientation(0);
            recyclerView2.setLayoutManager(gridLayoutManager);
            new pw9(ji1.x() ? 8388613 : 8388611).attachToRecyclerView(recyclerView2);
            lb0.Y(recyclerView2, new ql9(0, 0, z69.a(12.0f), z69.a(12.0f), 0, 0, null, 115));
            bh7.O(recyclerView2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        LoadFailView loadFailView = (LoadFailView) baseRecyclerViewRootViewHolderOnCreateViewHolder.view(R.id.load_fail_view);
        loadFailView.setAsyncBackground(true);
        loadFailView.setOnClickRefresh(new gr1(17, this, baseRecyclerViewRootViewHolderOnCreateViewHolder));
        return baseRecyclerViewRootViewHolderOnCreateViewHolder;
    }
}
