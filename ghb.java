package defpackage;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$Angle;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$RoundType;
import com.newleaf.app.android.victor.vip.VipPausedSubscriptionEntry;
import com.newleaf.app.android.victor.vip.v2.ResumeSubscriptionModuleView;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import java.util.ArrayList;
import kotlin.collections.EmptyList;
import kotlin.collections.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class ghb extends QuickMultiTypeViewHolder2 {
    public final xgb a;
    public final xgb b;

    public ghb(VipMainActivityV2 vipMainActivityV2, xgb xgbVar, xgb xgbVar2) {
        super(vipMainActivityV2, 0, R.layout.item_vip_paused_subscription_layout);
        this.a = xgbVar;
        this.b = xgbVar2;
    }

    public static wx1 a() {
        ArrayList arrayListK = cd1.k(new tx1(Color.parseColor("#2E1303"), 0.5f), new tx1(Color.parseColor("#1B120C"), 1.0f));
        CustomBackgroundLinearDrawable2$Angle customBackgroundLinearDrawable2$Angle = CustomBackgroundLinearDrawable2$Angle.TOP_BOTTOM;
        return new wx1(cd1.k(new ux1(arrayListK, customBackgroundLinearDrawable2$Angle)), z69.a(4.0f), CustomBackgroundLinearDrawable2$RoundType.ROUND_ALL, new ux1(cd1.k(new tx1(Color.parseColor("#FFEFEE"), 0.0f), new tx1(Color.parseColor("#33FFF7EE"), 0.27f), new tx1(Color.parseColor("#00281A0A"), 1.0f)), customBackgroundLinearDrawable2$Angle), z69.a(0.5f), 32);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, VipPausedSubscriptionEntry vipPausedSubscriptionEntry) {
        holder.getClass();
        vipPausedSubscriptionEntry.getClass();
        eg5 eg5Var = (eg5) holder.getDataBinding();
        SubscriptionCouponInfo coupon = vipPausedSubscriptionEntry.getCoupon();
        boolean z = coupon != null;
        ConstraintLayout constraintLayout = eg5Var.r;
        ResumeSubscriptionModuleView resumeSubscriptionModuleView = eg5Var.s;
        constraintLayout.getClass();
        constraintLayout.setVisibility(0);
        TextView textView = eg5Var.t;
        textView.getClass();
        textView.setVisibility(!z ? 0 : 8);
        ConstraintLayout constraintLayout2 = eg5Var.q;
        constraintLayout2.getClass();
        constraintLayout2.setVisibility(z ? 8 : 0);
        if (coupon == null) {
            constraintLayout.setBackground(a());
            resumeSubscriptionModuleView.getClass();
            resumeSubscriptionModuleView.c(EmptyList.INSTANCE, true, null, new zr5(1, null));
        } else {
            this.a.invoke(coupon);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(goa.e(4.0f));
            gradientDrawable.setColor(Color.parseColor("#1B120C"));
            constraintLayout.setBackground(gradientDrawable);
            resumeSubscriptionModuleView.setTitleTopPadding(0);
            resumeSubscriptionModuleView.c(a.b(coupon), false, coupon, new p2b(18));
        }
        super.onBindViewHolder(holder, vipPausedSubscriptionEntry);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        ((eg5) holderOnCreateViewHolder.getDataBinding()).s.a();
        goa.n(new pr9(this, 20), ((eg5) holderOnCreateViewHolder.getDataBinding()).q);
        ConstraintLayout constraintLayout = ((eg5) holderOnCreateViewHolder.getDataBinding()).q;
        constraintLayout.getClass();
        jr0.O(constraintLayout, goa.e(4.0f));
        ((eg5) holderOnCreateViewHolder.getDataBinding()).r.setBackground(a());
        return holderOnCreateViewHolder;
    }
}
