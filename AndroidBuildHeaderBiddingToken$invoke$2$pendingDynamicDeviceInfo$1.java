package com.unity3d.ads.core.domain;

import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import gatewayprotocol.v1.DynamicDeviceInfoOuterClass;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lgatewayprotocol/v1/DynamicDeviceInfoOuterClass$DynamicDeviceInfo;", "<anonymous>", "(Lws1;)Lgatewayprotocol/v1/DynamicDeviceInfoOuterClass$DynamicDeviceInfo;"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.unity3d.ads.core.domain.AndroidBuildHeaderBiddingToken$invoke$2$pendingDynamicDeviceInfo$1", f = "AndroidBuildHeaderBiddingToken.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
public final class AndroidBuildHeaderBiddingToken$invoke$2$pendingDynamicDeviceInfo$1 extends SuspendLambda implements Function2<ws1, Continuation<? super DynamicDeviceInfoOuterClass.DynamicDeviceInfo>, Object> {
    int label;
    final /* synthetic */ AndroidBuildHeaderBiddingToken this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidBuildHeaderBiddingToken$invoke$2$pendingDynamicDeviceInfo$1(AndroidBuildHeaderBiddingToken androidBuildHeaderBiddingToken, Continuation<? super AndroidBuildHeaderBiddingToken$invoke$2$pendingDynamicDeviceInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = androidBuildHeaderBiddingToken;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AndroidBuildHeaderBiddingToken$invoke$2$pendingDynamicDeviceInfo$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super DynamicDeviceInfoOuterClass.DynamicDeviceInfo> continuation) {
        return ((AndroidBuildHeaderBiddingToken$invoke$2$pendingDynamicDeviceInfo$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            kotlin.b.b(obj);
            return this.this$0.deviceInfoRepository.getDynamicDeviceInfo();
        }
        j2b.h("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
