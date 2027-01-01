package com.newleaf.app.android.victor.manager;

import androidx.appcompat.app.AppCompatActivity;
import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.CancelRetainPopupConfig;
import com.newleaf.app.android.victor.bean.CancelRetainPopupResp;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.VipDialogBean;
import com.newleaf.app.android.victor.profile.store.EnterStoreBookData;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.rv;
import defpackage.s2b;
import defpackage.ws1;
import defpackage.xw5;
import defpackage.xxa;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$requestCancelRetainPopupData$2$invokeSuspend$$inlined$runOnMain$1", f = "VipLimitTimeDiscountManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class VipLimitTimeDiscountManager$requestCancelRetainPopupData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ CancelRetainPopupConfig $config$inlined;
    final /* synthetic */ AppCompatActivity $context$inlined;
    final /* synthetic */ EnterStoreBookData $entity$inlined;
    final /* synthetic */ boolean $isDirectShow$inlined;
    final /* synthetic */ Ref$ObjectRef $loadingDialog$inlined;
    final /* synthetic */ Function0 $nextAction$inlined;
    final /* synthetic */ Function2 $paySuccessAction$inlined;
    final /* synthetic */ ReportBean $reportBean$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipLimitTimeDiscountManager$requestCancelRetainPopupData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, Ref$ObjectRef ref$ObjectRef, AppCompatActivity appCompatActivity, BaseResp baseResp, boolean z, CancelRetainPopupConfig cancelRetainPopupConfig, Function0 function0, ReportBean reportBean, EnterStoreBookData enterStoreBookData, Function2 function2) {
        super(2, continuation);
        this.$loadingDialog$inlined = ref$ObjectRef;
        this.$context$inlined = appCompatActivity;
        this.$resp$inlined = baseResp;
        this.$isDirectShow$inlined = z;
        this.$config$inlined = cancelRetainPopupConfig;
        this.$nextAction$inlined = function0;
        this.$reportBean$inlined = reportBean;
        this.$entity$inlined = enterStoreBookData;
        this.$paySuccessAction$inlined = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VipLimitTimeDiscountManager$requestCancelRetainPopupData$2$invokeSuspend$$inlined$runOnMain$1 vipLimitTimeDiscountManager$requestCancelRetainPopupData$2$invokeSuspend$$inlined$runOnMain$1 = new VipLimitTimeDiscountManager$requestCancelRetainPopupData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$loadingDialog$inlined, this.$context$inlined, this.$resp$inlined, this.$isDirectShow$inlined, this.$config$inlined, this.$nextAction$inlined, this.$reportBean$inlined, this.$entity$inlined, this.$paySuccessAction$inlined);
        vipLimitTimeDiscountManager$requestCancelRetainPopupData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return vipLimitTimeDiscountManager$requestCancelRetainPopupData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VipLimitTimeDiscountManager$requestCancelRetainPopupData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        p pVar = p.a;
        p.a((xw5) this.$loadingDialog$inlined.element, this.$context$inlined);
        VipDialogBean retainPop = ((CancelRetainPopupResp) this.$resp$inlined.data).getRetainPop();
        if (retainPop != null) {
            rv.S("VipLimitTimeDiscountManager", "--requestCancelRetainPopupData  isDirectShow=" + this.$isDirectShow$inlined + " --");
            if (this.$isDirectShow$inlined) {
                AppCompatActivity appCompatActivity = this.$context$inlined;
                ki1.C(androidx.lifecycle.b.a(appCompatActivity), null, null, new VipLimitTimeDiscountManager$requestCancelRetainPopupData$2$invokeSuspend$lambda$0$0$$inlined$withOnResumed$1(appCompatActivity, null, this.$context$inlined, this.$reportBean$inlined, this.$entity$inlined, retainPop, this.$nextAction$inlined, this.$paySuccessAction$inlined), 3);
            } else {
                int trigger_count = retainPop.getTrigger_count();
                Lazy lazy = s2b.a;
                String configId = this.$config$inlined.getConfigId();
                if (configId != null) {
                    try {
                        if (configId.length() > 0) {
                            String str = "member_marketing_strategy_retain_show_limit_" + xxa.a.A();
                            s2b.k().j(str, configId + SubSlotAdStatusManager.SPLIT_S + trigger_count);
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                p pVar2 = p.a;
                if (p.c(this.$config$inlined.getTriggerFrequency(), trigger_count, this.$config$inlined.getConfigId())) {
                    AppCompatActivity appCompatActivity2 = this.$context$inlined;
                    ki1.C(androidx.lifecycle.b.a(appCompatActivity2), null, null, new VipLimitTimeDiscountManager$requestCancelRetainPopupData$2$invokeSuspend$lambda$0$0$$inlined$withOnResumed$2(appCompatActivity2, null, this.$context$inlined, this.$reportBean$inlined, this.$entity$inlined, retainPop, this.$nextAction$inlined, this.$paySuccessAction$inlined), 3);
                } else {
                    Function0 function0 = this.$nextAction$inlined;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            }
        }
        return Unit.a;
    }
}
