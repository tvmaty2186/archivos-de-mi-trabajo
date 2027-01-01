package com.newleaf.app.android.victor.marketing;

import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.Lifecycle$State;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.VipDialogBean;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import defpackage.ay8;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.marketing.RetainCandidate$show$$inlined$withOnResumed$1", f = "MarketingCandidates.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {464}, m = "invokeSuspend", n = {"$this$withResumed$iv", "$this$withStateAtLeastUnchecked$iv$iv", "state$iv$iv", "lifecycleDispatcher$iv$iv", "$i$f$withResumed", "$i$f$withStateAtLeastUnchecked", "dispatchNeeded$iv$iv"}, nl = {465}, s = {"L$0", "L$1", "L$2", "L$3", "I$0", "I$1", "Z$0"}, v = 2)
public final class RetainCandidate$show$$inlined$withOnResumed$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ jk9 $callback$inlined;
    final /* synthetic */ uka $ctx$inlined;
    final /* synthetic */ String $id$inlined;
    final /* synthetic */ VipDialogBean $pop$inlined;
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
    public RetainCandidate$show$$inlined$withOnResumed$1(ds5 ds5Var, Continuation continuation, uka ukaVar, VipDialogBean vipDialogBean, jk9 jk9Var, String str) {
        super(2, continuation);
        this.$this_withOnResumed = ds5Var;
        this.$ctx$inlined = ukaVar;
        this.$pop$inlined = vipDialogBean;
        this.$callback$inlined = jk9Var;
        this.$id$inlined = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RetainCandidate$show$$inlined$withOnResumed$1(this.$this_withOnResumed, continuation, this.$ctx$inlined, this.$pop$inlined, this.$callback$inlined, this.$id$inlined);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((RetainCandidate$show$$inlined$withOnResumed$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0083  */
    /* JADX WARN: Code duplicated, block: B:20:0x00be A[RETURN] */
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
                final VipDialogBean vipDialogBean = this.$pop$inlined;
                final jk9 jk9Var = this.$callback$inlined;
                final String str = this.$id$inlined;
                function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.marketing.RetainCandidate$show$$inlined$withOnResumed$1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Unit invoke() {
                        igb igbVar = igb.d;
                        uka ukaVar2 = ukaVar;
                        AppCompatActivity appCompatActivity = ukaVar2.a;
                        ReportBean reportBean = ukaVar2.k;
                        EnterStoreBookData enterStoreBookData = ukaVar2.m;
                        VipDialogBean vipDialogBean2 = vipDialogBean;
                        jk9 jk9Var2 = jk9Var;
                        igbVar.d(appCompatActivity, reportBean, enterStoreBookData, vipDialogBean2, jk9Var2.a, new ay8(jk9Var2), new zn2(jk9Var2, ukaVar2, 2), new BundleDialogArgs(str, ukaVar2.b));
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
                    ReportBean reportBean = ukaVar2.k;
                    EnterStoreBookData enterStoreBookData = ukaVar2.m;
                    VipDialogBean vipDialogBean2 = this.$pop$inlined;
                    jk9 jk9Var2 = this.$callback$inlined;
                    igbVar.d(appCompatActivity, reportBean, enterStoreBookData, vipDialogBean2, jk9Var2.a, new ay8(jk9Var2), new zn2(jk9Var2, ukaVar2, 2), new BundleDialogArgs(this.$id$inlined, ukaVar2.b));
                    Unit unit = Unit.a;
                } else {
                    final uka ukaVar3 = this.$ctx$inlined;
                    final VipDialogBean vipDialogBean3 = this.$pop$inlined;
                    final jk9 jk9Var3 = this.$callback$inlined;
                    final String str2 = this.$id$inlined;
                    function0 = new Function0<Unit>() { // from class: com.newleaf.app.android.victor.marketing.RetainCandidate$show$$inlined$withOnResumed$1.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Unit invoke() {
                            igb igbVar2 = igb.d;
                            uka ukaVar4 = ukaVar3;
                            AppCompatActivity appCompatActivity2 = ukaVar4.a;
                            ReportBean reportBean2 = ukaVar4.k;
                            EnterStoreBookData enterStoreBookData2 = ukaVar4.m;
                            VipDialogBean vipDialogBean4 = vipDialogBean3;
                            jk9 jk9Var4 = jk9Var3;
                            igbVar2.d(appCompatActivity2, reportBean2, enterStoreBookData2, vipDialogBean4, jk9Var4.a, new ay8(jk9Var4), new zn2(jk9Var4, ukaVar4, 2), new BundleDialogArgs(str2, ukaVar4.b));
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
