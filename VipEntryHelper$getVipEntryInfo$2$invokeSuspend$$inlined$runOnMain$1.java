package com.newleaf.app.android.victor.manager;

import com.jeremyliao.liveeventbus.LiveEventBus;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.VipEntryBannerInfo;
import com.newleaf.app.android.victor.bean.VipEntryInfoResp;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import defpackage.ws1;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.manager.VipEntryHelper$getVipEntryInfo$2$invokeSuspend$$inlined$runOnMain$1", f = "VipEntryHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class VipEntryHelper$getVipEntryInfo$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipEntryHelper$getVipEntryInfo$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        VipEntryHelper$getVipEntryInfo$2$invokeSuspend$$inlined$runOnMain$1 vipEntryHelper$getVipEntryInfo$2$invokeSuspend$$inlined$runOnMain$1 = new VipEntryHelper$getVipEntryInfo$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$resp$inlined);
        vipEntryHelper$getVipEntryInfo$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return vipEntryHelper$getVipEntryInfo$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VipEntryHelper$getVipEntryInfo$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Exception {
        VipEntryBannerInfo vipBanner;
        VipEntryBannerInfo vipBanner2;
        m55.getCOROUTINE_SUSPENDED();
        Integer numBoxInt = null;
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        o.d = false;
        if (!this.$resp$inlined.isResponceOk()) {
            throw new Exception("vip入口数据异常");
        }
        VipEntryInfoResp vipEntryInfoResp = (VipEntryInfoResp) this.$resp$inlined.data;
        Integer numBoxInt2 = (vipEntryInfoResp == null || (vipBanner2 = vipEntryInfoResp.getVipBanner()) == null) ? null : Boxing.boxInt(vipBanner2.getPopupOrder());
        VipEntryInfoResp vipEntryInfoResp2 = (VipEntryInfoResp) this.$resp$inlined.data;
        if (vipEntryInfoResp2 != null && (vipBanner = vipEntryInfoResp2.getVipBanner()) != null) {
            numBoxInt = Boxing.boxInt(vipBanner.getTriggerFrequency());
        }
        rv.C("VipEntryHelper", "getVipEntryInfo success   vipBanner=" + numBoxInt2 + "  trigger=" + numBoxInt);
        o.b = (VipEntryInfoResp) this.$resp$inlined.data;
        LiveEventBus.get(EventBusConfigKt.EVENT_VIP_ENTRY_REQUEST_SUCCESS).post(Boxing.boxBoolean(true));
        return Unit.a;
    }
}
