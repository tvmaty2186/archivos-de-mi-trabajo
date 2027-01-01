package com.newleaf.app.android.victor.dialog.vip;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle$State;
import defpackage.b46;
import defpackage.ds5;
import defpackage.j2b;
import defpackage.kd4;
import defpackage.lb0;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.ws1;
import defpackage.yg4;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/common/ActivityExtKt$withOnResumed$1"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.dialog.vip.ShowSubscribeVipDialogHelper$showDialog2$job$2$invokeSuspend$lambda$0$3$$inlined$withOnResumed$1", f = "ShowSubscribeVipDialogHelper.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {452}, m = "invokeSuspend", n = {"$this$withResumed$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {453}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "Z$0"}, v = 2)
public final class ShowSubscribeVipDialogHelper$showDialog2$job$2$invokeSuspend$lambda$0$3$$inlined$withOnResumed$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $activity$inlined;
    final /* synthetic */ Function2 $callBack$inlined;
    final /* synthetic */ SubscribeVipDialog $dialog$inlined;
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
    public ShowSubscribeVipDialogHelper$showDialog2$job$2$invokeSuspend$lambda$0$3$$inlined$withOnResumed$1(ds5 ds5Var, Continuation continuation, Function2 function2, SubscribeVipDialog subscribeVipDialog, AppCompatActivity appCompatActivity) {
        super(2, continuation);
        this.$this_withOnResumed = ds5Var;
        this.$callBack$inlined = function2;
        this.$dialog$inlined = subscribeVipDialog;
        this.$activity$inlined = appCompatActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ShowSubscribeVipDialogHelper$showDialog2$job$2$invokeSuspend$lambda$0$3$$inlined$withOnResumed$1(this.$this_withOnResumed, continuation, this.$callBack$inlined, this.$dialog$inlined, this.$activity$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ShowSubscribeVipDialogHelper$showDialog2$job$2$invokeSuspend$lambda$0$3$$inlined$withOnResumed$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0075  */
    /* JADX WARN: Code duplicated, block: B:19:0x00a8 A[RETURN] */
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
                final Function2 function2 = this.$callBack$inlined;
                final SubscribeVipDialog subscribeVipDialog = this.$dialog$inlined;
                final AppCompatActivity appCompatActivity = this.$activity$inlined;
                function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.dialog.vip.ShowSubscribeVipDialogHelper$showDialog2$job$2$invokeSuspend$lambda$0$3$$inlined$withOnResumed$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Unit invoke() {
                        function2.invoke(5, subscribeVipDialog);
                        SubscribeVipDialog subscribeVipDialog2 = subscribeVipDialog;
                        w supportFragmentManager = appCompatActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        subscribeVipDialog2.x(supportFragmentManager);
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
                    this.$callBack$inlined.invoke(Boxing.boxInt(5), this.$dialog$inlined);
                    SubscribeVipDialog subscribeVipDialog2 = this.$dialog$inlined;
                    w supportFragmentManager = this.$activity$inlined.getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    subscribeVipDialog2.x(supportFragmentManager);
                    Unit unit = Unit.a;
                } else {
                    final Function2 function3 = this.$callBack$inlined;
                    final SubscribeVipDialog subscribeVipDialog3 = this.$dialog$inlined;
                    final AppCompatActivity appCompatActivity2 = this.$activity$inlined;
                    function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.dialog.vip.ShowSubscribeVipDialogHelper$showDialog2$job$2$invokeSuspend$lambda$0$3$$inlined$withOnResumed$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            function3.invoke(5, subscribeVipDialog3);
                            SubscribeVipDialog subscribeVipDialog4 = subscribeVipDialog3;
                            w supportFragmentManager2 = appCompatActivity2.getSupportFragmentManager();
                            supportFragmentManager2.getClass();
                            subscribeVipDialog4.x(supportFragmentManager2);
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
