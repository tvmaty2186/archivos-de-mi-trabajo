package defpackage;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.hall.bean.HallActorRankBean;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.DiscoverStaggeredActorRankingViewHolder$onCreateViewHolder$1$2$1;
import com.newleaf.app.android.victor.hall.discover.viewmodel.c;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$Angle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class qs2 extends QuickMultiTypeViewHolder2 {
    public final c a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qs2(ds5 ds5Var, c cVar) {
        super(ds5Var, 0, R.layout.item_discover_staggered_actor_ranking);
        cVar.getClass();
        this.a = cVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, bg4 bg4Var) {
        holder.getClass();
        bg4Var.getClass();
        c85 c85Var = (c85) holder.getDataBinding();
        AppCompatTextView appCompatTextView = c85Var.s;
        HallBookBean hallBookBean = bg4Var.b;
        String title = hallBookBean.getTitle();
        if (title == null) {
            title = "";
        }
        appCompatTextView.setText(title);
        q adapter = c85Var.r.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            List<HallActorRankBean> actor_rank_list = hallBookBean.getActor_rank_list();
            if (actor_rank_list == null) {
                actor_rank_list = EmptyList.INSTANCE;
            }
            hya.r0(observableListMultiTypeAdapter, CollectionsKt.l0(actor_rank_list, 3));
        }
        goa.n(new we(bg4Var, 13, holder, this), c85Var.q);
        Lazy lazy = ss2.a;
        int i2 = this.a.n;
        List<HallActorRankBean> actor_rank_list2 = hallBookBean.getActor_rank_list();
        if (actor_rank_list2 == null) {
            actor_rank_list2 = EmptyList.INSTANCE;
        }
        List listL0 = CollectionsKt.l0(actor_rank_list2, 3);
        ArrayList arrayList = new ArrayList();
        Iterator it = listL0.iterator();
        while (it.hasNext()) {
            String actor_id = ((HallActorRankBean) it.next()).getActor_id();
            if (actor_id == null || StringsKt.V(actor_id)) {
                actor_id = null;
            }
            if (actor_id != null) {
                arrayList.add(actor_id);
            }
        }
        ((ThreadPoolExecutor) ss2.a.getValue()).execute(new u11(bg4Var, i2, CollectionsKt.q0(CollectionsKt.s0(arrayList)), 8));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ConstraintLayout constraintLayout = ((c85) holderOnCreateViewHolder.getDataBinding()).q;
        constraintLayout.getClass();
        u8b.r(goa.e(12.0f), constraintLayout);
        constraintLayout.setBackground(new wx1(a.b(new ux1(cd1.i(new tx1(ji1.g(R.color.rs_fills_backgrounds_bg_2), 0.0f), new tx1(Color.parseColor("#FF120808"), 0.4f), new tx1(Color.parseColor("#FF271211"), 0.8f), new tx1(Color.parseColor("#FF3A1614"), 1.0f)), CustomBackgroundLinearDrawable2$Angle.TOP_BOTTOM)), goa.e(12.0f), null, null, 0.0f, 60));
        RecyclerView recyclerView = ((c85) holderOnCreateViewHolder.getDataBinding()).r;
        recyclerView.setItemAnimator(null);
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setLayoutManager(new DiscoverStaggeredActorRankingViewHolder$onCreateViewHolder$1$2$1(viewGroup.getContext()));
        lb0.Y(recyclerView, new ql9(0, goa.e(8.0f), 0, 0, 0, 0, cd1.e(0), 61));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(HallActorRankBean.class, (ItemViewDelegate) new ps2(getMLifecycleOwner(), new os2(holderOnCreateViewHolder, 0)));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        return holderOnCreateViewHolder;
    }
}
