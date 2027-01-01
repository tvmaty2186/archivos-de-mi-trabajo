package com.newleaf.app.android.victor.manager;

import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.dialog.bean.ComebackInfo;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mr6;
import defpackage.rv;
import defpackage.ws1;
import defpackage.xw5;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.ComebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$$inlined$runOnMain$1", f = "ComebackTimeDiscountManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class ComebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ AppCompatActivity $context$inlined;
    final /* synthetic */ EpisodeEntity $entity$inlined;
    final /* synthetic */ boolean $isDirectShow$inlined;
    final /* synthetic */ Ref$ObjectRef $loadingDialog$inlined;
    final /* synthetic */ Function2 $nextAction$inlined;
    final /* synthetic */ Function2 $paySuccessAction$inlined;
    final /* synthetic */ ReportBean $reportBean$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    final /* synthetic */ int $scene$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, boolean z, AppCompatActivity appCompatActivity, int i2, Ref$ObjectRef ref$ObjectRef, Function2 function2, EpisodeEntity episodeEntity, ReportBean reportBean, Function2 function3) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
        this.$isDirectShow$inlined = z;
        this.$context$inlined = appCompatActivity;
        this.$scene$inlined = i2;
        this.$loadingDialog$inlined = ref$ObjectRef;
        this.$nextAction$inlined = function2;
        this.$entity$inlined = episodeEntity;
        this.$reportBean$inlined = reportBean;
        this.$paySuccessAction$inlined = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ComebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$$inlined$runOnMain$1 comebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$$inlined$runOnMain$1 = new ComebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$resp$inlined, this.$isDirectShow$inlined, this.$context$inlined, this.$scene$inlined, this.$loadingDialog$inlined, this.$nextAction$inlined, this.$entity$inlined, this.$reportBean$inlined, this.$paySuccessAction$inlined);
        comebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return comebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ComebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        ComebackInfo comebackInfo = (ComebackInfo) this.$resp$inlined.data;
        rv.S("ComebackTimeDiscountManager", "--requestComebackPopupData  isDirectShow=" + this.$isDirectShow$inlined + " --");
        comebackInfo.getClass();
        comebackInfo.setResponseTime(System.currentTimeMillis());
        c cVar = c.a;
        mr6 mr6Var = c.f2142h;
        mr6Var.setValue(comebackInfo);
        if (this.$isDirectShow$inlined) {
            AppCompatActivity appCompatActivity = this.$context$inlined;
            ki1.C(androidx.lifecycle.b.a(appCompatActivity), null, null, new ComebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$lambda$0$0$$inlined$withOnResumed$1(appCompatActivity, null, this.$context$inlined, comebackInfo, this.$entity$inlined, this.$scene$inlined, this.$reportBean$inlined, this.$nextAction$inlined, this.$paySuccessAction$inlined, this.$loadingDialog$inlined), 3);
        } else if (c.a(this.$scene$inlined)) {
            AppCompatActivity appCompatActivity2 = this.$context$inlined;
            ki1.C(androidx.lifecycle.b.a(appCompatActivity2), null, null, new ComebackTimeDiscountManager$requestComebackPopupData$2$invokeSuspend$lambda$0$0$$inlined$withOnResumed$2(appCompatActivity2, null, this.$context$inlined, comebackInfo, this.$entity$inlined, this.$scene$inlined, this.$reportBean$inlined, this.$nextAction$inlined, this.$paySuccessAction$inlined, this.$loadingDialog$inlined), 3);
        } else {
            c.b((xw5) this.$loadingDialog$inlined.element);
            Function2 function2 = this.$nextAction$inlined;
            if (function2 != null) {
                function2.invoke(null, Boxing.boxBoolean(false));
            }
        }
        mr6Var.postValue(comebackInfo);
        return Unit.a;
    }
}
