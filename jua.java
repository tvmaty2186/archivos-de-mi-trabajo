package defpackage;

import android.view.ViewGroup;
import androidx.recyclerview.widget.c0;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.profile.store.ResumeSubscriptionModule;
import com.newleaf.app.android.victor.vip.v2.ResumeSubscriptionModuleView;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class jua extends QuickMultiTypeViewHolder2 {
    public final LinkedHashSet a;
    public final /* synthetic */ Function0 b;
    public final /* synthetic */ Integer c;
    public final /* synthetic */ Integer d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Function1 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f3434h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ReportBean f3435i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jua(ds5 ds5Var, Function0 function0, Integer num, Integer num2, boolean z, boolean z2, Function1 function1, int i2, ReportBean reportBean) {
        super(ds5Var, 0, R.layout.item_resume_subscription_module);
        this.b = function0;
        this.c = num;
        this.d = num2;
        this.e = z;
        this.f = z2;
        this.g = function1;
        this.f3434h = i2;
        this.f3435i = reportBean;
        this.a = new LinkedHashSet();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, ResumeSubscriptionModule resumeSubscriptionModule) {
        holder.getClass();
        resumeSubscriptionModule.getClass();
        Integer num = this.d;
        if (num != null || this.e) {
            ViewGroup.LayoutParams layoutParams = ((pd5) holder.getDataBinding()).q.getLayoutParams();
            ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
            if (marginLayoutParams != null) {
                marginLayoutParams.width = num != null ? num.intValue() : -1;
                marginLayoutParams.setMarginStart(0);
                marginLayoutParams.setMarginEnd(0);
                ((pd5) holder.getDataBinding()).q.setLayoutParams(marginLayoutParams);
            }
            ((pd5) holder.getDataBinding()).q.setTranslationX(0.0f);
        }
        b(holder);
        ((pd5) holder.getDataBinding()).q.setTitleTopPadding(0);
        ((pd5) holder.getDataBinding()).q.setTitleVisible(this.f);
        ResumeSubscriptionModuleView resumeSubscriptionModuleView = ((pd5) holder.getDataBinding()).q;
        List<SubscriptionCouponInfo> coupons = resumeSubscriptionModule.getCoupons();
        resumeSubscriptionModuleView.getClass();
        resumeSubscriptionModuleView.c(coupons, true, null, new zr5(1, this.g));
        for (SubscriptionCouponInfo subscriptionCouponInfo : resumeSubscriptionModule.getCoupons()) {
            String order_id = subscriptionCouponInfo.getOrder_id();
            if (order_id == null) {
                order_id = "";
            }
            if (this.a.add(order_id)) {
                t57.i("entrance_show", this.f3434h, subscriptionCouponInfo, this.f3435i, null, null, 112);
            }
        }
        super.onBindViewHolder(holder, resumeSubscriptionModule);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(QuickMultiTypeViewHolder2.Holder holder) {
        Integer numValueOf;
        Function0 function0 = this.b;
        if (function0 != null) {
            numValueOf = Integer.valueOf(((Number) function0.invoke()).intValue());
            if (numValueOf.intValue() <= 0) {
                numValueOf = null;
            }
            if (numValueOf == null) {
                numValueOf = this.c;
            }
        } else {
            numValueOf = this.c;
        }
        if (numValueOf != null) {
            ((pd5) holder.getDataBinding()).q.setActionCouponHeight(numValueOf.intValue());
        }
    }

    @Override // com.newleaf.app.android.victor.base.multitype.ItemViewDelegate
    public final void onBindViewHolder(c0 c0Var, Object obj, List list) {
        QuickMultiTypeViewHolder2.Holder holder = (QuickMultiTypeViewHolder2.Holder) c0Var;
        ResumeSubscriptionModule resumeSubscriptionModule = (ResumeSubscriptionModule) obj;
        holder.getClass();
        resumeSubscriptionModule.getClass();
        list.getClass();
        if (list.isEmpty()) {
            super.onBindViewHolder(holder, resumeSubscriptionModule, list);
        } else {
            b(holder);
        }
    }
}
