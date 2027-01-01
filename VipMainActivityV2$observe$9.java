package com.newleaf.app.android.victor.vip.v2;

import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.d;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.SubscribeVipInfo;
import com.newleaf.app.android.victor.bean.SubscriptionCouponInfo;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.player.report.PopPosition;
import defpackage.goa;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.qr5;
import defpackage.ta;
import defpackage.ws1;
import defpackage.xgb;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.b0;
import kotlinx.coroutines.flow.e;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.vip.v2.VipMainActivityV2$observe$9", f = "VipMainActivityV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class VipMainActivityV2$observe$9 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ VipMainActivityV2 this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.vip.v2.VipMainActivityV2$observe$9$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.vip.v2.VipMainActivityV2$observe$9$1", f = "VipMainActivityV2.kt", i = {}, l = {1127}, m = "invokeSuspend", n = {}, nl = {1208}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ VipMainActivityV2 this$0;

        /* JADX INFO: renamed from: com.newleaf.app.android.victor.vip.v2.VipMainActivityV2$observe$9$1$1, reason: invalid class name and collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
        @DebugMetadata(c = "com.newleaf.app.android.victor.vip.v2.VipMainActivityV2$observe$9$1$1", f = "VipMainActivityV2.kt", i = {}, l = {1128}, m = "invokeSuspend", n = {}, nl = {1207}, s = {}, v = 2)
        public static final class C03981 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ VipMainActivityV2 this$0;

            /* JADX INFO: renamed from: com.newleaf.app.android.victor.vip.v2.VipMainActivityV2$observe$9$1$1$1, reason: invalid class name and collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
            @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, d2 = {"<anonymous>", "", "vipList", "", "Lcom/newleaf/app/android/victor/bean/VipSkuDetail;"}, k = 3, mv = {2, 3, 0}, xi = 48)
            @DebugMetadata(c = "com.newleaf.app.android.victor.vip.v2.VipMainActivityV2$observe$9$1$1$1", f = "VipMainActivityV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
            public static final class C03991 extends SuspendLambda implements Function2<List<? extends VipSkuDetail>, Continuation<? super Unit>, Object> {
                /* synthetic */ Object L$0;
                int label;
                final /* synthetic */ VipMainActivityV2 this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C03991(VipMainActivityV2 vipMainActivityV2, Continuation<? super C03991> continuation) {
                    super(2, continuation);
                    this.this$0 = vipMainActivityV2;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    C03991 c03991 = new C03991(this.this$0, continuation);
                    c03991.L$0 = obj;
                    return c03991;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(List<VipSkuDetail> list, Continuation<? super Unit> continuation) {
                    return ((C03991) create(list, continuation)).invokeSuspend(Unit.a);
                }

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
                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object next;
                    List list = (List) this.L$0;
                    m55.getCOROUTINE_SUSPENDED();
                    Object obj2 = null;
                    vipSkuDetail = null;
                    VipSkuDetail vipSkuDetail = null;
                    if (this.label != 0) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    b.b(obj);
                    VipMainActivityV2 vipMainActivityV2 = this.this$0;
                    int i2 = VipMainActivityV2.W;
                    List list2 = ((a) vipMainActivityV2.D()).w;
                    SubscriptionCouponInfo subscriptionCouponInfo = ((a) this.this$0.D()).y;
                    SubscribeVipInfo subscribeVipInfo = ((a) this.this$0.D()).z;
                    int i3 = R.string.vip_subscription_resume;
                    int i4 = 8;
                    if (subscriptionCouponInfo != null) {
                        VipMainActivityV2 vipMainActivityV3 = this.this$0;
                        vipMainActivityV3.R = null;
                        vipMainActivityV3.Q = subscriptionCouponInfo;
                        vipMainActivityV3.U();
                        ((ta) vipMainActivityV3.C()).A.setText(R.string.vip_subscription_resume);
                        String strO = VipMainActivityV2.O(subscriptionCouponInfo);
                        ((ta) vipMainActivityV3.C()).z.setGravity(17);
                        ((ta) vipMainActivityV3.C()).z.setText(strO);
                        TextView textView = ((ta) vipMainActivityV3.C()).z;
                        textView.getClass();
                        textView.setVisibility(StringsKt.V(strO) ? 8 : 0);
                    } else if (subscribeVipInfo != null) {
                        List<SubscriptionCouponInfo> resumeCoupons = subscribeVipInfo.getResumeCoupons();
                        VipMainActivityV2 vipMainActivityV4 = this.this$0;
                        Iterator<T> it = resumeCoupons.iterator();
                        while (it.hasNext()) {
                            vipMainActivityV4.V((SubscriptionCouponInfo) it.next());
                        }
                        SubscriptionCouponInfo subscriptionCouponInfo2 = (SubscriptionCouponInfo) CollectionsKt.firstOrNull(subscribeVipInfo.getResumeCoupons());
                        if (subscriptionCouponInfo2 == null || !subscribeVipInfo.getVipList().isEmpty()) {
                            subscriptionCouponInfo2 = null;
                        }
                        if (subscriptionCouponInfo2 == null) {
                            Iterator<T> it2 = subscribeVipInfo.getVipList().iterator();
                            do {
                                if (!it2.hasNext()) {
                                    next = null;
                                    break;
                                }
                                next = it2.next();
                            } while (((VipSkuDetail) next).getIs_select() != 1);
                            VipSkuDetail vipSkuDetail2 = (VipSkuDetail) next;
                            if (vipSkuDetail2 == null) {
                                VipSkuDetail vipSkuDetail3 = (VipSkuDetail) CollectionsKt.firstOrNull(subscribeVipInfo.getVipList());
                                if (vipSkuDetail3 != null) {
                                    vipSkuDetail3.set_select(1);
                                    vipSkuDetail = vipSkuDetail3;
                                }
                            } else {
                                vipSkuDetail = vipSkuDetail2;
                            }
                        }
                        this.this$0.L(vipSkuDetail, subscriptionCouponInfo2);
                    } else {
                        VipMainActivityV2 vipMainActivityV5 = this.this$0;
                        List list3 = list;
                        boolean zIsEmpty = list3.isEmpty();
                        vipMainActivityV5.R = null;
                        ((ta) vipMainActivityV5.C()).r.setBackground(null);
                        TextView textView2 = ((ta) vipMainActivityV5.C()).B;
                        textView2.getClass();
                        textView2.setVisibility(0);
                        VipListViewV4 vipListViewV4 = ((ta) vipMainActivityV5.C()).x;
                        vipListViewV4.getClass();
                        vipListViewV4.setVisibility(!zIsEmpty ? 0 : 8);
                        ((ta) vipMainActivityV5.C()).z.setGravity(17);
                        ConstraintLayout constraintLayout = ((ta) vipMainActivityV5.C()).q;
                        constraintLayout.getClass();
                        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
                        if (layoutParams == null) {
                            j2b.o("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                            return null;
                        }
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                        layoutParams2.f198i = -1;
                        layoutParams2.j = R.id.rv_sub;
                        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = goa.e(16.0f);
                        constraintLayout.setLayoutParams(layoutParams2);
                        vipMainActivityV5.Q = (SubscriptionCouponInfo) CollectionsKt.firstOrNull(list2);
                        Iterator it3 = list2.iterator();
                        while (it3.hasNext()) {
                            vipMainActivityV5.V((SubscriptionCouponInfo) it3.next());
                        }
                        ((ta) vipMainActivityV5.C()).v.setTitleTopPadding(0);
                        ResumeSubscriptionModuleView resumeSubscriptionModuleView = ((ta) vipMainActivityV5.C()).v;
                        SubscriptionCouponInfo subscriptionCouponInfo3 = vipMainActivityV5.Q;
                        xgb xgbVar = new xgb(vipMainActivityV5, 7);
                        resumeSubscriptionModuleView.getClass();
                        resumeSubscriptionModuleView.c(list2, false, subscriptionCouponInfo3, xgbVar);
                        ConstraintLayout constraintLayout2 = ((ta) vipMainActivityV5.C()).r;
                        constraintLayout2.getClass();
                        ViewGroup.LayoutParams layoutParams3 = constraintLayout2.getLayoutParams();
                        if (layoutParams3 == null) {
                            j2b.o("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                            return null;
                        }
                        List list4 = list2;
                        layoutParams3.height = goa.e(!list4.isEmpty() ? 407.0f : 279.0f);
                        constraintLayout2.setLayoutParams(layoutParams3);
                        TextView textView3 = ((ta) vipMainActivityV5.C()).A;
                        if (vipMainActivityV5.Q == null) {
                            i3 = R.string.vip_list_title;
                        }
                        textView3.setText(i3);
                        SubscriptionCouponInfo subscriptionCouponInfo4 = vipMainActivityV5.Q;
                        if (subscriptionCouponInfo4 != null) {
                            ((ta) vipMainActivityV5.C()).x.f();
                            String strO2 = VipMainActivityV2.O(subscriptionCouponInfo4);
                            ((ta) vipMainActivityV5.C()).z.setText(strO2);
                            TextView textView4 = ((ta) vipMainActivityV5.C()).z;
                            textView4.getClass();
                            textView4.setVisibility(!StringsKt.V(strO2) ? 0 : 8);
                        }
                        if (list3.isEmpty() && list4.isEmpty()) {
                            ConstraintLayout constraintLayout3 = ((ta) this.this$0.C()).r;
                            constraintLayout3.getClass();
                            constraintLayout3.setVisibility(8);
                        } else {
                            ConstraintLayout constraintLayout4 = ((ta) this.this$0.C()).r;
                            constraintLayout4.getClass();
                            constraintLayout4.setVisibility(0);
                            boolean zIsEmpty2 = list3.isEmpty();
                            VipMainActivityV2 vipMainActivityV6 = this.this$0;
                            if (zIsEmpty2) {
                                VipListViewV4 vipListViewV5 = ((ta) vipMainActivityV6.C()).x;
                                vipListViewV5.getClass();
                                vipListViewV5.setVisibility(8);
                            } else {
                                if (vipMainActivityV6.Q == null) {
                                    for (Object obj3 : list) {
                                        if (((VipSkuDetail) obj3).getIs_select() == 1) {
                                            obj2 = obj3;
                                            break;
                                        }
                                    }
                                    VipSkuDetail vipSkuDetail4 = (VipSkuDetail) obj2;
                                    if (vipSkuDetail4 != null) {
                                        this.this$0.Q(vipSkuDetail4);
                                    } else {
                                        ((VipSkuDetail) CollectionsKt.P(list)).set_select(1);
                                        this.this$0.Q((VipSkuDetail) CollectionsKt.P(list));
                                    }
                                }
                                VipListViewV4 vipListViewV6 = ((ta) this.this$0.C()).x;
                                vipListViewV6.getClass();
                                vipListViewV6.h(list, PopPosition.MY_VIP.getValue(), 0, new xgb(this.this$0, i4));
                                VipMainActivityV2 vipMainActivityV7 = this.this$0;
                                if (vipMainActivityV7.Q != null) {
                                    ((ta) vipMainActivityV7.C()).x.f();
                                }
                            }
                        }
                    }
                    return Unit.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03981(VipMainActivityV2 vipMainActivityV2, Continuation<? super C03981> continuation) {
                super(2, continuation);
                this.this$0 = vipMainActivityV2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C03981(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
                return ((C03981) create(ws1Var, continuation)).invokeSuspend(Unit.a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
                int i2 = this.label;
                if (i2 == 0) {
                    b.b(obj);
                    VipMainActivityV2 vipMainActivityV2 = this.this$0;
                    int i3 = VipMainActivityV2.W;
                    b0 b0Var = ((a) vipMainActivityV2.D()).v;
                    C03991 c03991 = new C03991(this.this$0, null);
                    this.label = 1;
                    if (e.f(b0Var, c03991, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i2 != 1) {
                        j2b.h("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    b.b(obj);
                }
                return Unit.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(VipMainActivityV2 vipMainActivityV2, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = vipMainActivityV2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                b.b(obj);
                qr5 lifecycle = this.this$0.getLifecycle();
                Lifecycle$State lifecycle$State = Lifecycle$State.STARTED;
                C03981 c03981 = new C03981(this.this$0, null);
                this.label = 1;
                if (d.a(lifecycle, lifecycle$State, c03981, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    j2b.h("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                b.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipMainActivityV2$observe$9(VipMainActivityV2 vipMainActivityV2, Continuation<? super VipMainActivityV2$observe$9> continuation) {
        super(2, continuation);
        this.this$0 = vipMainActivityV2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VipMainActivityV2$observe$9 vipMainActivityV2$observe$9 = new VipMainActivityV2$observe$9(this.this$0, continuation);
        vipMainActivityV2$observe$9.L$0 = obj;
        return vipMainActivityV2$observe$9;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VipMainActivityV2$observe$9) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ws1 ws1Var = (ws1) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        ki1.C(ws1Var, null, null, new AnonymousClass1(this.this$0, null), 3);
        return Unit.a;
    }
}
