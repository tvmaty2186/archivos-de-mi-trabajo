package com.newleaf.app.android.victor.vip.v2;

import com.newleaf.app.android.victor.bean.VipSkuDetail;
import com.newleaf.app.android.victor.vip.VipInfo;
import com.newleaf.app.android.victor.vip.VipMainInfoResp;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.b0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.vip.v2.VipMainViewModelV2$getMyVipInfo$2$2$4", f = "VipMainViewModelV2.kt", i = {}, l = {Sdk.SDKError.Reason.PRIVACY_ICON_FALLBACK_ERROR_VALUE}, m = "invokeSuspend", n = {}, nl = {Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE}, s = {}, v = 2)
public final class VipMainViewModelV2$getMyVipInfo$2$2$4 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ VipMainInfoResp $data;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VipMainViewModelV2$getMyVipInfo$2$2$4(a aVar, VipMainInfoResp vipMainInfoResp, Continuation<? super VipMainViewModelV2$getMyVipInfo$2$2$4> continuation) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$data = vipMainInfoResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VipMainViewModelV2$getMyVipInfo$2$2$4(this.this$0, this.$data, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VipMainViewModelV2$getMyVipInfo$2$2$4) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            b0 b0Var = this.this$0.u;
            VipInfo vip_module = this.$data.getVip_module();
            List<VipSkuDetail> vip_list = vip_module != null ? vip_module.getVip_list() : null;
            if (vip_list == null) {
                vip_list = EmptyList.INSTANCE;
            }
            this.label = 1;
            if (b0Var.emit(vip_list, this) == coroutine_suspended) {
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
