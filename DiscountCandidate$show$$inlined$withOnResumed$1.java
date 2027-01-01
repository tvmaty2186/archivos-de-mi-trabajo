package com.newleaf.app.android.victor.marketing;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountInfo;
import com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$DialogShowScene;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import defpackage.b46;
import defpackage.ds5;
import defpackage.igb;
import defpackage.j2b;
import defpackage.jk9;
import defpackage.kd4;
import defpackage.lb0;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.uka;
import defpackage.ws1;
import defpackage.yg4;
import defpackage.zn2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/common/ActivityExtKt$withOnResumed$1"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.marketing.DiscountCandidate$show$$inlined$withOnResumed$1", f = "MarketingCandidates.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {467}, m = "invokeSuspend", n = {"$this$withResumed$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {468}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "Z$0"}, v = 2)
public final class DiscountCandidate$show$$inlined$withOnResumed$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ jk9 $callback$inlined;
    final /* synthetic */ uka $ctx$inlined;
    final /* synthetic */ String $id$inlined;
    final /* synthetic */ VipLimitTimeDiscountInfo $info$inlined;
    final /* synthetic */ VipLimitTimeDiscountManager$DialogShowScene $legacyScene$inlined;
    final /* synthetic */ ds5 $this_withOnResumed;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    boolean Z$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscountCandidate$show$$inlined$withOnResumed$1(ds5 ds5Var, Continuation continuation, uka ukaVar, VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo, VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene, String str, jk9 jk9Var) {
        super(2, continuation);
        this.$this_withOnResumed = ds5Var;
        this.$ctx$inlined = ukaVar;
        this.$info$inlined = vipLimitTimeDiscountInfo;
        this.$legacyScene$inlined = vipLimitTimeDiscountManager$DialogShowScene;
        this.$id$inlined = str;
        this.$callback$inlined = jk9Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscountCandidate$show$$inlined$withOnResumed$1(this.$this_withOnResumed, continuation, this.$ctx$inlined, this.$info$inlined, this.$legacyScene$inlined, this.$id$inlined, this.$callback$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscountCandidate$show$$inlined$withOnResumed$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0091  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ca A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function0<Unit> function0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            qr5 lifecycle = this.$this_withOnResumed.getLifecycle();
            Lifecycle$State lifecycle$State = Lifecycle$State.RESUMED;
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a.e;
            boolean zS = yg4Var.s(getContext());
            if (zS) {
                final uka ukaVar = this.$ctx$inlined;
                final VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo = this.$info$inlined;
                final VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene = this.$legacyScene$inlined;
                final String str = this.$id$inlined;
                final jk9 jk9Var = this.$callback$inlined;
                function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.marketing.DiscountCandidate$show$$inlined$withOnResumed$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Unit invoke() {
                        igb igbVar = igb.d;
                        uka ukaVar2 = ukaVar;
                        AppCompatActivity appCompatActivity = ukaVar2.a;
                        ds5 ds5Var = ukaVar2.c;
                        VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo2 = vipLimitTimeDiscountInfo;
                        EpisodeEntity episodeEntity = ukaVar2.l;
                        VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene2 = vipLimitTimeDiscountManager$DialogShowScene;
                        ReportBean reportBean = ukaVar2.k;
                        jk9 jk9Var2 = jk9Var;
                        igb.c(igbVar, appCompatActivity, ds5Var, vipLimitTimeDiscountInfo2, episodeEntity, vipLimitTimeDiscountManager$DialogShowScene2, reportBean, false, new zn2(ukaVar2, jk9Var2), new zn2(jk9Var2, ukaVar2, 1), null, new BundleDialogArgs(str, ukaVar2.b), 576);
                        return Unit.a;
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycle);
                this.L$1 = SpillingKt.nullOutSpilledVariable(lifecycle);
                this.L$2 = SpillingKt.nullOutSpilledVariable(lifecycle$State);
                this.L$3 = SpillingKt.nullOutSpilledVariable(yg4Var);
                this.I$0 = 0;
                this.I$1 = 0;
                this.Z$0 = zS;
                this.label = 1;
                if (lb0.d0(lifecycle, lifecycle$State, zS, yg4Var, function0, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (lifecycle.b() == Lifecycle$State.DESTROYED) {
                    kd4.a();
                    return null;
                }
                if (lifecycle.b().compareTo(lifecycle$State) >= 0) {
                    igb igbVar = igb.d;
                    uka ukaVar2 = this.$ctx$inlined;
                    AppCompatActivity appCompatActivity = ukaVar2.a;
                    ds5 ds5Var = ukaVar2.c;
                    VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo2 = this.$info$inlined;
                    EpisodeEntity episodeEntity = ukaVar2.l;
                    VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene2 = this.$legacyScene$inlined;
                    ReportBean reportBean = ukaVar2.k;
                    jk9 jk9Var2 = this.$callback$inlined;
                    igb.c(igbVar, appCompatActivity, ds5Var, vipLimitTimeDiscountInfo2, episodeEntity, vipLimitTimeDiscountManager$DialogShowScene2, reportBean, false, new zn2(ukaVar2, jk9Var2), new zn2(jk9Var2, ukaVar2, 1), null, new BundleDialogArgs(this.$id$inlined, ukaVar2.b), 576);
                    Unit unit = Unit.a;
                } else {
                    final uka ukaVar3 = this.$ctx$inlined;
                    final VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo3 = this.$info$inlined;
                    final VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene3 = this.$legacyScene$inlined;
                    final String str2 = this.$id$inlined;
                    final jk9 jk9Var3 = this.$callback$inlined;
                    function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.marketing.DiscountCandidate$show$$inlined$withOnResumed$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            igb igbVar2 = igb.d;
                            uka ukaVar4 = ukaVar3;
                            AppCompatActivity appCompatActivity2 = ukaVar4.a;
                            ds5 ds5Var2 = ukaVar4.c;
                            VipLimitTimeDiscountInfo vipLimitTimeDiscountInfo4 = vipLimitTimeDiscountInfo3;
                            EpisodeEntity episodeEntity2 = ukaVar4.l;
                            VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene4 = vipLimitTimeDiscountManager$DialogShowScene3;
                            ReportBean reportBean2 = ukaVar4.k;
                            jk9 jk9Var4 = jk9Var3;
                            igb.c(igbVar2, appCompatActivity2, ds5Var2, vipLimitTimeDiscountInfo4, episodeEntity2, vipLimitTimeDiscountManager$DialogShowScene4, reportBean2, false, new zn2(ukaVar4, jk9Var4), new zn2(jk9Var4, ukaVar4, 1), null, new BundleDialogArgs(str2, ukaVar4.b), 576);
                            return Unit.a;
                        }
                    };
                    this.L$0 = SpillingKt.nullOutSpilledVariable(lifecycle);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(lifecycle);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(lifecycle$State);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(yg4Var);
                    this.I$0 = 0;
                    this.I$1 = 0;
                    this.Z$0 = zS;
                    this.label = 1;
                    if (lb0.d0(lifecycle, lifecycle$State, zS, yg4Var, function0, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
