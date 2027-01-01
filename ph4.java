package defpackage;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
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
import com.newleaf.app.android.victor.vip.HaveVipInterestGroupInfo;
import com.newleaf.app.android.victor.vip.InterestInfo;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import com.newleaf.app.android.victor.vip.v2.a;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ph4 extends QuickMultiTypeViewHolder2 {
    public final a a;
    public final boolean b;

    public ph4(VipMainActivityV2 vipMainActivityV2, a aVar) {
        super(vipMainActivityV2, 0, R.layout.item_have_vip_benefits_list_layout);
        this.a = aVar;
        this.b = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, HaveVipInterestGroupInfo haveVipInterestGroupInfo) {
        List<InterestDetail> list;
        holder.getClass();
        haveVipInterestGroupInfo.getClass();
        super.onBindViewHolder(holder, haveVipInterestGroupInfo);
        InterestInfo ownedInterest = haveVipInterestGroupInfo.getOwnedInterest();
        if (ownedInterest == null || (list = ownedInterest.getList()) == null || !(!list.isEmpty())) {
            View view = ((q95) holder.getDataBinding()).d;
            view.getClass();
            goa.i(view);
            return;
        }
        View view2 = ((q95) holder.getDataBinding()).d;
        view2.getClass();
        goa.s(view2);
        TextView textView = ((q95) holder.getDataBinding()).s;
        textView.getClass();
        InterestInfo ownedInterest2 = haveVipInterestGroupInfo.getOwnedInterest();
        String title = ownedInterest2 != null ? ownedInterest2.getTitle() : null;
        String[] strArr = {"#F2CA91", "#FFF0DC", "#F2CA91"};
        if (title != null) {
            textView.setText(title);
            w34.J(textView, strArr, 0);
        }
        RecyclerView recyclerView = ((q95) holder.getDataBinding()).r;
        recyclerView.getClass();
        InterestInfo ownedInterest3 = haveVipInterestGroupInfo.getOwnedInterest();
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
        ConstraintLayout constraintLayout = ((q95) holderOnCreateViewHolder.getDataBinding()).q;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(goa.e(4.0f));
        gradientDrawable.setColor(Color.parseColor("#1B120C"));
        constraintLayout.setBackground(gradientDrawable);
        RecyclerView recyclerView = ((q95) holderOnCreateViewHolder.getDataBinding()).r;
        recyclerView.getClass();
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
        observableListMultiTypeAdapter.register(InterestDetail.class, (ItemViewDelegate) new oh4(this, getMLifecycleOwner()));
        recyclerView.setAdapter(observableListMultiTypeAdapter);
        return holderOnCreateViewHolder;
    }
}
