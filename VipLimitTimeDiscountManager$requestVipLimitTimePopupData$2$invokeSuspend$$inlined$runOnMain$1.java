package com.newleaf.app.android.victor.manager;

import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.UserInfo;
import com.newleaf.app.android.victor.bean.VipDialogBean;
import com.newleaf.app.android.victor.bean.VipLimitTimePopupConfig;
import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountFloatInfo;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountInfo;
import com.newleaf.app.android.victor.hall.bean.VipLimitTimeDiscountPopup;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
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
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.VipLimitTimeDiscountManager$requestVipLimitTimePopupData$2$invokeSuspend$$inlined$runOnMain$1", f = "VipLimitTimeDiscountManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class VipLimitTimeDiscountManager$requestVipLimitTimePopupData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $configId$inlined;
    final /* synthetic */ AppCompatActivity $context$inlined;
    final /* synthetic */ EpisodeEntity $entity$inlined;
    final /* synthetic */ boolean $isDirectShow$inlined;
    final /* synthetic */ xw5 $loadingDialog$inlined;
    final /* synthetic */ Function2 $nextAction$inlined;
    final /* synthetic */ Function2 $paySuccessAction$inlined;
    final /* synthetic */ ReportBean $reportBean$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    final /* synthetic */ VipLimitTimeDiscountManager$DialogShowScene $scene$inlined;
    final /* synthetic */ int $triggerFrequency$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipLimitTimeDiscountManager$requestVipLimitTimePopupData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, boolean z, int i2, String str, xw5 xw5Var, AppCompatActivity appCompatActivity, Function2 function2, EpisodeEntity episodeEntity, VipLimitTimeDiscountManager$DialogShowScene vipLimitTimeDiscountManager$DialogShowScene, ReportBean reportBean, Function2 function3) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
        this.$isDirectShow$inlined = z;
        this.$triggerFrequency$inlined = i2;
        this.$configId$inlined = str;
        this.$loadingDialog$inlined = xw5Var;
        this.$context$inlined = appCompatActivity;
        this.$nextAction$inlined = function2;
        this.$entity$inlined = episodeEntity;
        this.$scene$inlined = vipLimitTimeDiscountManager$DialogShowScene;
        this.$reportBean$inlined = reportBean;
        this.$paySuccessAction$inlined = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VipLimitTimeDiscountManager$requestVipLimitTimePopupData$2$invokeSuspend$$inlined$runOnMain$1 vipLimitTimeDiscountManager$requestVipLimitTimePopupData$2$invokeSuspend$$inlined$runOnMain$1 = new VipLimitTimeDiscountManager$requestVipLimitTimePopupData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$resp$inlined, this.$isDirectShow$inlined, this.$triggerFrequency$inlined, this.$configId$inlined, this.$loadingDialog$inlined, this.$context$inlined, this.$nextAction$inlined, this.$entity$inlined, this.$scene$inlined, this.$reportBean$inlined, this.$paySuccessAction$inlined);
        vipLimitTimeDiscountManager$requestVipLimitTimePopupData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return vipLimitTimeDiscountManager$requestVipLimitTimePopupData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VipLimitTimeDiscountManager$requestVipLimitTimePopupData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        VipDialogBean popConfig;
        String abtKey;
        VipSkuDetail product;
        m55.getCOROUTINE_SUSPENDED();
        VipSkuDetail product2 = null;
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        VipLimitTimeDiscountPopup vipLimitTimeDiscountPopup = (VipLimitTimeDiscountPopup) this.$resp$inlined.data;
        rv.S("VipLimitTimeDiscountManager", "--requestVipLimitTimePopupData  isDirectShow=" + this.$isDirectShow$inlined + " --");
        int triggerFrequency = this.$triggerFrequency$inlined;
        String configId = this.$configId$inlined;
        if (vipLimitTimeDiscountPopup.getVipLimitTimePopup() != null) {
            UserInfo userInfoB = xxa.a.B();
            if (userInfoB != null) {
                userInfoB.setVipLimitTimePopup(vipLimitTimeDiscountPopup.getVipLimitTimePopup());
            }
            VipLimitTimePopupConfig vipLimitTimePopup = vipLimitTimeDiscountPopup.getVipLimitTimePopup();
            triggerFrequency = vipLimitTimePopup != null ? vipLimitTimePopup.getTriggerFrequency() : this.$triggerFrequency$inlined;
            VipLimitTimePopupConfig vipLimitTimePopup2 = vipLimitTimeDiscountPopup.getVipLimitTimePopup();
            if (vipLimitTimePopup2 == null || (configId = vipLimitTimePopup2.getConfigId()) == null) {
                configId = this.$configId$inlined;
            }
        }
        VipLimitTimeDiscountInfo popupInfo = vipLimitTimeDiscountPopup.getPopupInfo();
        if (popupInfo != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            popupInfo.setResponseTime(jCurrentTimeMillis);
            VipDialogBean popConfig2 = popupInfo.getPopConfig();
            if (popConfig2 != null && (product = popConfig2.getProduct()) != null) {
                product.setCountDownUpdateTime(jCurrentTimeMillis);
            }
        }
        VipLimitTimeDiscountInfo popupInfo2 = vipLimitTimeDiscountPopup.getPopupInfo();
        if (popupInfo2 != null && (abtKey = popupInfo2.getAbtKey()) != null && abtKey.length() > 0) {
            p pVar = p.a;
            p.B(vipLimitTimeDiscountPopup.getPopupInfo().getAbtKey());
        }
        if (vipLimitTimeDiscountPopup.isShow() == 1) {
            VipLimitTimeDiscountInfo popupInfo3 = vipLimitTimeDiscountPopup.getPopupInfo();
            if (popupInfo3 != null) {
                if (this.$isDirectShow$inlined) {
                    AppCompatActivity appCompatActivity = this.$context$inlined;
                    ki1.C(androidx.lifecycle.b.a(appCompatActivity), null, null, new VipLimitTimeDiscountManager$requestVipLimitTimePopupData$2$invokeSuspend$lambda$0$0$1$$inlined$withOnResumed$1(appCompatActivity, null, this.$context$inlined, popupInfo3, this.$entity$inlined, this.$scene$inlined, this.$reportBean$inlined, this.$nextAction$inlined, this.$paySuccessAction$inlined, this.$loadingDialog$inlined), 3);
                } else {
                    VipDialogBean popConfig3 = popupInfo3.getPopConfig();
                    int trigger_count = popConfig3 != null ? popConfig3.getTrigger_count() : 0;
                    Lazy lazy = s2b.a;
                    s2b.C(Boxing.boxInt(trigger_count), configId);
                    p pVar2 = p.a;
                    if (p.c(triggerFrequency, trigger_count, configId)) {
                        AppCompatActivity appCompatActivity2 = this.$context$inlined;
                        ki1.C(androidx.lifecycle.b.a(appCompatActivity2), null, null, new VipLimitTimeDiscountManager$requestVipLimitTimePopupData$2$invokeSuspend$lambda$0$0$1$$inlined$withOnResumed$2(appCompatActivity2, null, this.$context$inlined, popupInfo3, this.$entity$inlined, this.$scene$inlined, this.$reportBean$inlined, this.$nextAction$inlined, this.$paySuccessAction$inlined, this.$loadingDialog$inlined), 3);
                    } else {
                        p.h(this.$loadingDialog$inlined, this.$context$inlined);
                        Function2 function2 = this.$nextAction$inlined;
                        if (function2 != null) {
                            function2.invoke(null, Boxing.boxBoolean(false));
                        }
                    }
                }
                VipLimitTimeDiscountFloatInfo susConfig = popupInfo3.getSusConfig();
                if (susConfig != null && susConfig.isShowSus() == 1) {
                    p.m.postValue(popupInfo3);
                    rv.S("VipLimitTimeDiscountManager", "--requestVipLimitTimePopupData  isShowSus=" + popupInfo3.getSusConfig().isShowSus() + " --");
                }
            }
        } else {
            p pVar3 = p.a;
            p.h(this.$loadingDialog$inlined, this.$context$inlined);
            Function2 function3 = this.$nextAction$inlined;
            if (function3 != null) {
                VipLimitTimeDiscountInfo popupInfo4 = vipLimitTimeDiscountPopup.getPopupInfo();
                if (popupInfo4 != null && (popConfig = popupInfo4.getPopConfig()) != null) {
                    product2 = popConfig.getProduct();
                }
                function3.invoke(product2, Boxing.boxBoolean(false));
            }
        }
        return Unit.a;
    }
}
