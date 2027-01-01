package com.unity3d.services;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.InitializeBoldSDK;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.abc;
import defpackage.bn6;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xca;
import defpackage.yca;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 1, 0})
@DebugMetadata(c = "com.unity3d.services.UnityAdsSDK$initialize$1$newInitializationJob$1", f = "UnityAdsSDK.kt", i = {}, l = {Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE}, m = "invokeSuspend", n = {}, s = {})
public final class UnityAdsSDK$initialize$1$newInitializationJob$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ws1 $initScope;
    final /* synthetic */ Lazy $initializeBoldSDK$delegate;
    final /* synthetic */ long $publicApiEntry;
    final /* synthetic */ Lazy $sendDiagnosticEvent$delegate;
    final /* synthetic */ String $source;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityAdsSDK$initialize$1$newInitializationJob$1(String str, long j, ws1 ws1Var, Lazy lazy, Lazy lazy2, Continuation<? super UnityAdsSDK$initialize$1$newInitializationJob$1> continuation) {
        super(2, continuation);
        this.$source = str;
        this.$publicApiEntry = j;
        this.$initScope = ws1Var;
        this.$sendDiagnosticEvent$delegate = lazy;
        this.$initializeBoldSDK$delegate = lazy2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new UnityAdsSDK$initialize$1$newInitializationJob$1(this.$source, this.$publicApiEntry, this.$initScope, this.$sendDiagnosticEvent$delegate, this.$initializeBoldSDK$delegate, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((UnityAdsSDK$initialize$1$newInitializationJob$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            b.b(obj);
            SendDiagnosticEvent sendDiagnosticEventInitialize$lambda$7$lambda$6 = UnityAdsSDK.initialize$lambda$7$lambda$6(this.$sendDiagnosticEvent$delegate);
            yca.a.getClass();
            bn6.a.getClass();
            long jB = bn6.b();
            InitializeBoldSDK initializeBoldSDKInitialize$lambda$7$lambda$5 = UnityAdsSDK.initialize$lambda$7$lambda$5(this.$initializeBoldSDK$delegate);
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEventInitialize$lambda$7$lambda$6, "native_init_di_resolution_time", Boxing.boxDouble(TimeExtensionsKt.elapsedMillis(new xca(jB))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
            String str = this.$source;
            xca xcaVar = new xca(this.$publicApiEntry);
            this.label = 1;
            if (initializeBoldSDKInitialize$lambda$7$lambda$5.invoke(str, xcaVar, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            b.b(obj);
        }
        abc.m(this.$initScope, null);
        return Unit.a;
    }
}
