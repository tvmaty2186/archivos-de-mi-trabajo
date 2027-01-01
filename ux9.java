package defpackage;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.profile.store.ResumeSubscriptionModule;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.newleaf.app.android.victor.vip.v2.ResumeSubscriptionModuleView;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ux9 extends QuickMultiTypeViewHolder2 {
    public final LinkedHashSet a;
    public final /* synthetic */ StoreOldFragment b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ux9(StoreOldFragment storeOldFragment) {
        super(null, 0, R.layout.item_resume_subscription_module);
        this.b = storeOldFragment;
        this.a = new LinkedHashSet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, ResumeSubscriptionModule resumeSubscriptionModule) {
        holder.getClass();
        resumeSubscriptionModule.getClass();
        Iterator<T> it = resumeSubscriptionModule.getCoupons().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            StoreOldFragment storeOldFragment = this.b;
            if (!zHasNext) {
                ResumeSubscriptionModuleView resumeSubscriptionModuleView = ((pd5) holder.getDataBinding()).q;
                List<SubscriptionCouponInfo> coupons = resumeSubscriptionModule.getCoupons();
                gx9 gx9Var = new gx9(storeOldFragment, 9);
                resumeSubscriptionModuleView.getClass();
                resumeSubscriptionModuleView.c(coupons, true, null, new zr5(1, gx9Var));
                super.onBindViewHolder(holder, resumeSubscriptionModule);
                return;
            }
            SubscriptionCouponInfo subscriptionCouponInfo = (SubscriptionCouponInfo) it.next();
            String order_id = subscriptionCouponInfo.getOrder_id();
            if (order_id == null) {
                order_id = "";
            }
            if (this.a.add(order_id)) {
                t57.i("entrance_show", 7, subscriptionCouponInfo, (ReportBean) storeOldFragment.w.getValue(), null, null, 112);
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ViewGroup.LayoutParams layoutParams = holderOnCreateViewHolder.itemView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = 0;
            marginLayoutParams.setMarginStart(0);
            marginLayoutParams.setMarginEnd(0);
        }
        return holderOnCreateViewHolder;
    }
}
