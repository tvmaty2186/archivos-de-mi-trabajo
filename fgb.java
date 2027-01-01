package defpackage;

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
import com.newleaf.app.android.victor.bean.InterestDetail;
import com.newleaf.app.android.victor.vip.InterestGroupInfo;
import com.newleaf.app.android.victor.vip.InterestInfo;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import com.newleaf.app.android.victor.vip.v2.a;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class fgb extends QuickMultiTypeViewHolder2 {
    public final a a;
    public final boolean b;

    public fgb(VipMainActivityV2 vipMainActivityV2, a aVar) {
        super(vipMainActivityV2, 0, R.layout.item_vip_benefits_list_layout);
        this.a = aVar;
        this.b = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, InterestGroupInfo interestGroupInfo) {
        List<InterestDetail> list;
        holder.getClass();
        interestGroupInfo.getClass();
        super.onBindViewHolder(holder, interestGroupInfo);
        InterestInfo ownedInterest = interestGroupInfo.getOwnedInterest();
        if (ownedInterest == null || (list = ownedInterest.getList()) == null || !(!list.isEmpty())) {
            View view = ((wf5) holder.getDataBinding()).d;
            view.getClass();
            goa.i(view);
            return;
        }
        View view2 = ((wf5) holder.getDataBinding()).d;
        view2.getClass();
        goa.s(view2);
        TextView textView = ((wf5) holder.getDataBinding()).s;
        textView.getClass();
        InterestInfo ownedInterest2 = interestGroupInfo.getOwnedInterest();
        String title = ownedInterest2 != null ? ownedInterest2.getTitle() : null;
        String[] strArr = {"#F2CA91", "#FFF0DC", "#F2CA91"};
        if (title != null) {
            textView.setText(title);
            w34.J(textView, strArr, 0);
        }
        RecyclerView recyclerView = ((wf5) holder.getDataBinding()).r;
        recyclerView.getClass();
        InterestInfo ownedInterest3 = interestGroupInfo.getOwnedInterest();
        List<InterestDetail> list2 = ownedInterest3 != null ? ownedInterest3.getList() : null;
        q adapter = recyclerView.getAdapter();
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
        if (observableListMultiTypeAdapter != null) {
            if (list2 == null) {
                list2 = EmptyList.INSTANCE;
            }
            observableListMultiTypeAdapter.setItems(list2);
            observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItems().size());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ConstraintLayout constraintLayout = ((wf5) holderOnCreateViewHolder.getDataBinding()).q;
        constraintLayout.getClass();
        goa.u(goa.e(82.0f) + z69.b, constraintLayout);
        RecyclerView recyclerView = ((wf5) holderOnCreateViewHolder.getDataBinding()).r;
        recyclerView.getClass();
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        lb0.Y(recyclerView, new rl9(0, 0, goa.e(12.0f), true));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(InterestDetail.class, (ItemViewDelegate) new egb(this, getMLifecycleOwner()));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        return holderOnCreateViewHolder;
    }
}
