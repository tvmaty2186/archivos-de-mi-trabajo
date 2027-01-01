package com.newleaf.app.android.victor.deeplink;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.hall.bean.LandingPageRecBook;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.n3b;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.deeplink.DeeplinkManager$landingPageInvoke$1", f = "DeeplinkManager.kt", i = {}, l = {Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE}, m = "invokeSuspend", n = {}, nl = {Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE}, s = {}, v = 2)
final class DeeplinkManager$landingPageInvoke$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeeplinkManager$landingPageInvoke$1(b bVar, Continuation<? super DeeplinkManager$landingPageInvoke$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DeeplinkManager$landingPageInvoke$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DeeplinkManager$landingPageInvoke$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            n3b n3bVar = (n3b) ji1.n(n3b.class);
            this.label = 1;
            obj = n3bVar.B1(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        BaseResp baseResp = (BaseResp) obj;
        if (baseResp.isResponceOk()) {
            this.this$0.u = (LandingPageRecBook) baseResp.data;
        }
        return Unit.a;
    }
}
