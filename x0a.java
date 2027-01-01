package defpackage;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2;
import com.newleaf.app.android.victor.bean.SubscribeVipInfo;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.player.report.PopPosition;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$Angle;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable2$RoundType;
import com.newleaf.app.android.victor.vip.v2.ResumeSubscriptionModuleView;
import com.newleaf.app.android.victor.vip.v2.VipListViewV4;
import com.newleaf.app.android.victor.vip.v2.VipMainActivityV2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class x0a extends QuickMultiTypeViewHolder2 {
    public final xgb a;
    public final bhb b;

    public x0a(VipMainActivityV2 vipMainActivityV2, xgb xgbVar, bhb bhbVar) {
        super(vipMainActivityV2, 0, R.layout.view_my_vip_subscribe_vip_holder_layout);
        this.a = xgbVar;
        this.b = bhbVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder2.Holder holder, SubscribeVipInfo subscribeVipInfo) {
        T t;
        holder.getClass();
        subscribeVipInfo.getClass();
        final jbb jbbVar = (jbb) holder.getDataBinding();
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        SubscriptionCouponInfo subscriptionCouponInfo = (SubscriptionCouponInfo) CollectionsKt.firstOrNull(subscribeVipInfo.getResumeCoupons());
        if (subscriptionCouponInfo == null || !subscribeVipInfo.getVipList().isEmpty()) {
            t = subscriptionCouponInfo;
            t = 0;
        }
        t = subscriptionCouponInfo;
        ref$ObjectRef.element = t;
        TextView textView = jbbVar.t;
        VipListViewV4 vipListViewV4 = jbbVar.s;
        textView.setText(subscribeVipInfo.getExpiresTitle());
        ResumeSubscriptionModuleView resumeSubscriptionModuleView = jbbVar.r;
        List<SubscriptionCouponInfo> resumeCoupons = subscribeVipInfo.getResumeCoupons();
        SubscriptionCouponInfo subscriptionCouponInfo2 = (SubscriptionCouponInfo) ref$ObjectRef.element;
        final int i2 = 0;
        Function1 function1 = new Function1() { // from class: w0a
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v1, types: [T, com.newleaf.app.android.victor.bean.SubscriptionCouponInfo, java.lang.Object] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i3 = i2;
                x0a x0aVar = this;
                jbb jbbVar2 = jbbVar;
                Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
                switch (i3) {
                    case 0:
                        ?? r5 = (SubscriptionCouponInfo) obj;
                        r5.getClass();
                        ref$ObjectRef2.element = r5;
                        jbbVar2.s.f();
                        bhb bhbVar = x0aVar.b;
                        if (bhbVar != 0) {
                            bhbVar.invoke(null, r5);
                        }
                        break;
                    default:
                        VipSkuDetail vipSkuDetail = (VipSkuDetail) obj;
                        vipSkuDetail.getClass();
                        ref$ObjectRef2.element = null;
                        jbbVar2.r.d(null);
                        bhb bhbVar2 = x0aVar.b;
                        if (bhbVar2 != null) {
                            bhbVar2.invoke(vipSkuDetail, null);
                        }
                        xgb xgbVar = x0aVar.a;
                        if (xgbVar != null) {
                            xgbVar.invoke(vipSkuDetail);
                        }
                        break;
                }
                return Unit.a;
            }
        };
        resumeSubscriptionModuleView.getClass();
        resumeSubscriptionModuleView.c(resumeCoupons, false, subscriptionCouponInfo2, function1);
        List<VipSkuDetail> vipList = subscribeVipInfo.getVipList();
        VipSkuDetail vipSkuDetail = (VipSkuDetail) CollectionsKt.firstOrNull(vipList);
        final int i3 = 1;
        if (vipSkuDetail != null) {
            vipSkuDetail.set_select(1);
        }
        vipListViewV4.h(vipList, PopPosition.MY_VIP.getValue(), 1, new Function1() { // from class: w0a
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v1, types: [T, com.newleaf.app.android.victor.bean.SubscriptionCouponInfo, java.lang.Object] */
            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                int i4 = i3;
                x0a x0aVar = this;
                jbb jbbVar2 = jbbVar;
                Ref$ObjectRef ref$ObjectRef2 = ref$ObjectRef;
                switch (i4) {
                    case 0:
                        ?? r5 = (SubscriptionCouponInfo) obj;
                        r5.getClass();
                        ref$ObjectRef2.element = r5;
                        jbbVar2.s.f();
                        bhb bhbVar = x0aVar.b;
                        if (bhbVar != 0) {
                            bhbVar.invoke(null, r5);
                        }
                        break;
                    default:
                        VipSkuDetail vipSkuDetail2 = (VipSkuDetail) obj;
                        vipSkuDetail2.getClass();
                        ref$ObjectRef2.element = null;
                        jbbVar2.r.d(null);
                        bhb bhbVar2 = x0aVar.b;
                        if (bhbVar2 != null) {
                            bhbVar2.invoke(vipSkuDetail2, null);
                        }
                        xgb xgbVar = x0aVar.a;
                        if (xgbVar != null) {
                            xgbVar.invoke(vipSkuDetail2);
                        }
                        break;
                }
                return Unit.a;
            }
        });
        bhb bhbVar = this.b;
        if (bhbVar != null) {
            bhbVar.invoke(vipListViewV4.getSelectedVipItem(), ref$ObjectRef.element);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder2, com.newleaf.app.android.victor.base.multitype.ItemViewBinder
    public final QuickMultiTypeViewHolder2.Holder onCreateViewHolder(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        layoutInflater.getClass();
        viewGroup.getClass();
        QuickMultiTypeViewHolder2.Holder holderOnCreateViewHolder = super.onCreateViewHolder(layoutInflater, viewGroup);
        TextView textView = ((jbb) holderOnCreateViewHolder.getDataBinding()).t;
        textView.getClass();
        w34.J(textView, new String[]{"#F2CA91", "#FFF0DC", "#F2CA91"}, 0);
        ((jbb) holderOnCreateViewHolder.getDataBinding()).r.a();
        ConstraintLayout constraintLayout = ((jbb) holderOnCreateViewHolder.getDataBinding()).q;
        ArrayList arrayListK = cd1.k(new tx1(Color.parseColor("#2E1303"), 0.5f), new tx1(Color.parseColor("#1B120C"), 1.0f));
        CustomBackgroundLinearDrawable2$Angle customBackgroundLinearDrawable2$Angle = CustomBackgroundLinearDrawable2$Angle.TOP_BOTTOM;
        constraintLayout.setBackground(new wx1(cd1.k(new ux1(arrayListK, customBackgroundLinearDrawable2$Angle)), z69.a(4.0f), CustomBackgroundLinearDrawable2$RoundType.ROUND_ALL, new ux1(cd1.k(new tx1(Color.parseColor("#FFEFEE"), 0.0f), new tx1(Color.parseColor("#33FFF7EE"), 0.27f), new tx1(Color.parseColor("#00281A0A"), 1.0f)), customBackgroundLinearDrawable2$Angle), z69.a(0.5f), 32));
        return holderOnCreateViewHolder;
    }
}
