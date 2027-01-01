package com.cms.ad.sdk.core;

import com.cms.ad.sdk.report.ReportManager;
import com.cms.ad.sdk.serviceconfig.AdServiceConfigManager;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.cms.ad.sdk.core.AdSdkCore$adInitLifecycle$1$endGetConfig$1", f = "AdSdkCore.kt", i = {}, l = {192}, m = "invokeSuspend", n = {}, nl = {PsExtractor.PRIVATE_STREAM_1}, s = {}, v = 2)
public final class AdSdkCore$adInitLifecycle$1$endGetConfig$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $endTime;
    final /* synthetic */ boolean $retry;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ AdSdkCore$adInitLifecycle$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdSdkCore$adInitLifecycle$1$endGetConfig$1(long j, AdSdkCore$adInitLifecycle$1 adSdkCore$adInitLifecycle$1, boolean z, Continuation<? super AdSdkCore$adInitLifecycle$1$endGetConfig$1> continuation) {
        super(2, continuation);
        this.$endTime = j;
        this.this$0 = adSdkCore$adInitLifecycle$1;
        this.$retry = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AdSdkCore$adInitLifecycle$1$endGetConfig$1(this.$endTime, this.this$0, this.$retry, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((AdSdkCore$adInitLifecycle$1$endGetConfig$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ReportManager companion;
        String str;
        Pair[] pairArr;
        String str2;
        int i2;
        Pair[] pairArr2;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = this.label;
        if (i3 == 0) {
            b.b(obj);
            companion = ReportManager.INSTANCE.getInstance();
            Pair[] pairArr3 = new Pair[4];
            pairArr3[0] = new Pair("code", "200");
            pairArr3[1] = new Pair("duration", String.valueOf(this.$endTime - this.this$0.startGetConfig));
            pairArr3[2] = new Pair("is_retry", Boxing.boxInt(this.$retry ? 2 : 1));
            AdServiceConfigManager adServiceConfigManager = AdSdkCore.INSTANCE.getAdServiceConfigManager();
            this.L$0 = pairArr3;
            this.L$1 = companion;
            str = ReportManager.EVENT_SDK_C_GET_INIT_CONFIG_END;
            this.L$2 = ReportManager.EVENT_SDK_C_GET_INIT_CONFIG_END;
            this.L$3 = pairArr3;
            this.L$4 = "config_type";
            this.I$0 = 3;
            this.label = 1;
            Object configType = adServiceConfigManager.getConfigType(this);
            if (configType == coroutine_suspended) {
                return coroutine_suspended;
            }
            pairArr = pairArr3;
            str2 = "config_type";
            i2 = 3;
            obj = configType;
            pairArr2 = pairArr;
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = this.I$0;
            str2 = (String) this.L$4;
            pairArr = (Pair[]) this.L$3;
            str = (String) this.L$2;
            companion = (ReportManager) this.L$1;
            pairArr2 = (Pair[]) this.L$0;
            b.b(obj);
        }
        pairArr[i2] = new Pair(str2, obj);
        companion.addPoint(str, kotlin.collections.b.h(pairArr2));
        return Unit.a;
    }
}
