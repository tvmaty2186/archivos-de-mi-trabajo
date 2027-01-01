package com.newleaf.app.android.victor.deeplink;

import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.AppLinkDetail;
import com.newleaf.app.android.victor.bean.GoogleUacRespInfo;
import com.newleaf.app.android.victor.common.h;
import defpackage.j2b;
import defpackage.jl5;
import defpackage.m55;
import defpackage.qc4;
import defpackage.ws1;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.deeplink.GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3$invokeSuspend$lambda$0$$inlined$runOnMain$1", f = "GoogleDeepLinkHandler.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3$invokeSuspend$lambda$0$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $this_apply$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3$invokeSuspend$lambda$0$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, d dVar) {
        super(2, continuation);
        this.$this_apply$inlined = baseResp;
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3$invokeSuspend$lambda$0$$inlined$runOnMain$1 googleDeepLinkHandler$getGoogleUacInfo$task$1$3$invokeSuspend$lambda$0$$inlined$runOnMain$1 = new GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3$invokeSuspend$lambda$0$$inlined$runOnMain$1(continuation, this.$this_apply$inlined, this.this$0);
        googleDeepLinkHandler$getGoogleUacInfo$task$1$3$invokeSuspend$lambda$0$$inlined$runOnMain$1.L$0 = obj;
        return googleDeepLinkHandler$getGoogleUacInfo$task$1$3$invokeSuspend$lambda$0$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((GoogleDeepLinkHandler$getGoogleUacInfo$task$1$3$invokeSuspend$lambda$0$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
        try {
            boolean zIsResponceOk = this.$this_apply$inlined.isResponceOk();
            d dVar = this.this$0;
            if (zIsResponceOk) {
                dVar.b = new AppLinkDetail(null, ((GoogleUacRespInfo) this.$this_apply$inlined.data).getBook_id(), ((GoogleUacRespInfo) this.$this_apply$inlined.data).getBook_type(), ((GoogleUacRespInfo) this.$this_apply$inlined.data).getChapter_id(), null, null, Boxing.boxInt(((GoogleUacRespInfo) this.$this_apply$inlined.data).getPushType()), qc4.a.toJson(this.$this_apply$inlined.data), null, null, 0, null, ((GoogleUacRespInfo) this.$this_apply$inlined.data).getLanding_type(), 3889, null);
                d.d(this.this$0, TtmlNode.END, null, null, 6);
                d dVar2 = this.this$0;
                dVar2.getClass();
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.c(null, null, null, new GoogleDeepLinkHandler$googleUacReceiveLinkReport$1(dVar2, "", null));
                d dVar3 = this.this$0;
                b bVar = dVar3.a;
                AppLinkDetail appLinkDetail = dVar3.b;
                appLinkDetail.getClass();
                bVar.getClass();
                bVar.g = appLinkDetail;
                h hVar = h.a;
                h.c();
                this.this$0.a.o();
            } else {
                d.d(dVar, "error", "service error  code = " + this.$this_apply$inlined.code, null, 4);
            }
            Unit unit = Unit.a;
        } catch (Throwable th) {
            th.printStackTrace();
            this.this$0.getClass();
            d.d(this.this$0, "error", jl5.h("service error  ", th.getMessage()), null, 4);
            Unit unit2 = Unit.a;
        }
        return Unit.a;
    }
}
