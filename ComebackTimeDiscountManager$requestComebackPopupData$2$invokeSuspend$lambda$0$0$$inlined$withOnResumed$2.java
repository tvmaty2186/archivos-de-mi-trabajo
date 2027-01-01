package com.newleaf.app.android.victor.manager;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.dialog.bean.ComebackInfo;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import defpackage.b46;
import defpackage.ds5;
import defpackage.ie1;
import defpackage.j2b;
import defpackage.kd4;
import defpackage.lb0;
import defpackage.m55;
import defpackage.ne1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/common/ActivityExtKt$withOnResumed$1"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.ComebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$lambda$0$0$$inlined$withOnResumed$2", f = "ComebackTimeDiscountManager.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {457}, m = "invokeSuspend", n = {"$this$withResumed$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {458}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "Z$0"}, v = 2)
public final class ComebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$lambda$0$0$$inlined$withOnResumed$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $context$inlined;
    final /* synthetic */ ComebackInfo $data$inlined;
    final /* synthetic */ EpisodeEntity $entity$inlined;
    final /* synthetic */ Ref$ObjectRef $loadingDialog$inlined;
    final /* synthetic */ Function2 $nextAction$inlined;
    final /* synthetic */ Function2 $paySuccessAction$inlined;
    final /* synthetic */ ReportBean $reportBean$inlined;
    final /* synthetic */ int $scene$inlined;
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
    public ComebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$lambda$0$0$$inlined$withOnResumed$2(ds5 ds5Var, Continuation continuation, AppCompatActivity appCompatActivity, ComebackInfo comebackInfo, EpisodeEntity episodeEntity, int i2, ReportBean reportBean, Function2 function2, Function2 function3, Ref$ObjectRef ref$ObjectRef) {
        super(2, continuation);
        this.$this_withOnResumed = ds5Var;
        this.$context$inlined = appCompatActivity;
        this.$data$inlined = comebackInfo;
        this.$entity$inlined = episodeEntity;
        this.$scene$inlined = i2;
        this.$reportBean$inlined = reportBean;
        this.$nextAction$inlined = function2;
        this.$paySuccessAction$inlined = function3;
        this.$loadingDialog$inlined = ref$ObjectRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$lambda$0$0$$inlined$withOnResumed$2(this.$this_withOnResumed, continuation, this.$context$inlined, this.$data$inlined, this.$entity$inlined, this.$scene$inlined, this.$reportBean$inlined, this.$nextAction$inlined, this.$paySuccessAction$inlined, this.$loadingDialog$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ComebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$lambda$0$0$$inlined$withOnResumed$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x007d  */
    /* JADX WARN: Code duplicated, block: B:19:0x00be A[RETURN] */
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
                final AppCompatActivity appCompatActivity = this.$context$inlined;
                final ComebackInfo comebackInfo = this.$data$inlined;
                final EpisodeEntity episodeEntity = this.$entity$inlined;
                final int i3 = this.$scene$inlined;
                final ReportBean reportBean = this.$reportBean$inlined;
                final Function2 function2 = this.$nextAction$inlined;
                final Function2 function3 = this.$paySuccessAction$inlined;
                final Ref$ObjectRef ref$ObjectRef = this.$loadingDialog$inlined;
                function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.manager.ComebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$lambda$0$0$$inlined$withOnResumed$2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Unit invoke() {
                        ie1 ie1Var = ie1.b;
                        AppCompatActivity appCompatActivity2 = appCompatActivity;
                        ie1Var.a(appCompatActivity2, appCompatActivity2, comebackInfo, episodeEntity, i3, reportBean, function2, function3, new ne1(1, ref$ObjectRef));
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
                    ie1 ie1Var = ie1.b;
                    AppCompatActivity appCompatActivity2 = this.$context$inlined;
                    ie1Var.a(appCompatActivity2, appCompatActivity2, this.$data$inlined, this.$entity$inlined, this.$scene$inlined, this.$reportBean$inlined, this.$nextAction$inlined, this.$paySuccessAction$inlined, new ne1(1, this.$loadingDialog$inlined));
                    Unit unit = Unit.a;
                } else {
                    final AppCompatActivity appCompatActivity3 = this.$context$inlined;
                    final ComebackInfo comebackInfo2 = this.$data$inlined;
                    final EpisodeEntity episodeEntity2 = this.$entity$inlined;
                    final int i4 = this.$scene$inlined;
                    final ReportBean reportBean2 = this.$reportBean$inlined;
                    final Function2 function4 = this.$nextAction$inlined;
                    final Function2 function5 = this.$paySuccessAction$inlined;
                    final Ref$ObjectRef ref$ObjectRef2 = this.$loadingDialog$inlined;
                    function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.manager.ComebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$lambda$0$0$$inlined$withOnResumed$2.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            ie1 ie1Var2 = ie1.b;
                            AppCompatActivity appCompatActivity4 = appCompatActivity3;
                            ie1Var2.a(appCompatActivity4, appCompatActivity4, comebackInfo2, episodeEntity2, i4, reportBean2, function4, function5, new ne1(1, ref$ObjectRef2));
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
