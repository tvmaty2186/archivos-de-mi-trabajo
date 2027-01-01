package com.newleaf.app.android.victor.deeplink;

import com.mbridge.msdk.out.MBSupportMuteAdType;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.bean.AppLinkDetail;
import com.newleaf.app.android.victor.bean.GoogleUacRespInfo;
import com.newleaf.app.android.victor.common.h;
import defpackage.gi1;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.jl5;
import defpackage.m55;
import defpackage.qc4;
import defpackage.ws1;
import defpackage.y02;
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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.deeplink.GoogleInstallRefferrerHandler$requestData$2", f = "GoogleInstallRefferrerHandler.kt", i = {0, 0}, l = {MBSupportMuteAdType.REWARD_VIDEO}, m = "invokeSuspend", n = {"$this$simpleLaunch", "resp"}, nl = {93}, s = {"L$0", "L$1"}, v = 2)
final class GoogleInstallRefferrerHandler$requestData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $refferrerUrl;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleInstallRefferrerHandler$requestData$2(String str, f fVar, Continuation<? super GoogleInstallRefferrerHandler$requestData$2> continuation) {
        super(2, continuation);
        this.$refferrerUrl = str;
        this.this$0 = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        GoogleInstallRefferrerHandler$requestData$2 googleInstallRefferrerHandler$requestData$2 = new GoogleInstallRefferrerHandler$requestData$2(this.$refferrerUrl, this.this$0, continuation);
        googleInstallRefferrerHandler$requestData$2.L$0 = obj;
        return googleInstallRefferrerHandler$requestData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((GoogleInstallRefferrerHandler$requestData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Ref$ObjectRef ref$ObjectRefO;
        Ref$ObjectRef ref$ObjectRef;
        T t;
        ws1 ws1Var = (ws1) this.L$0;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ref$ObjectRefO = y02.o(obj);
            gi1 gi1Var = (gi1) ji1.n(gi1.class);
            String str = this.$refferrerUrl;
            this.L$0 = ws1Var;
            this.L$1 = ref$ObjectRefO;
            this.L$2 = ref$ObjectRefO;
            this.label = 1;
            Object objD = gi1Var.d(str, this);
            if (objD == coroutine_suspended) {
                return coroutine_suspended;
            }
            ref$ObjectRef = ref$ObjectRefO;
            t = objD;
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Ref$ObjectRef ref$ObjectRef2 = (Ref$ObjectRef) this.L$2;
            ref$ObjectRef = (Ref$ObjectRef) this.L$1;
            kotlin.b.b(obj);
            ref$ObjectRefO = ref$ObjectRef2;
            t = obj;
        }
        ref$ObjectRefO.element = t;
        f fVar = this.this$0;
        try {
            if (((BaseResp) ref$ObjectRef.element).isResponceOk()) {
                fVar.c = new AppLinkDetail(null, ((GoogleUacRespInfo) ((BaseResp) ref$ObjectRef.element).data).getBook_id(), ((GoogleUacRespInfo) ((BaseResp) ref$ObjectRef.element).data).getBook_type(), ((GoogleUacRespInfo) ((BaseResp) ref$ObjectRef.element).data).getChapter_id(), null, null, Boxing.boxInt(((GoogleUacRespInfo) ((BaseResp) ref$ObjectRef.element).data).getPushType()), qc4.a.toJson(((BaseResp) ref$ObjectRef.element).data), null, null, 0, null, 0, 7985, null);
                b bVar = fVar.a;
                f.a(fVar, TtmlNode.END, "", System.currentTimeMillis() - fVar.d, null, 8);
                AppLinkDetail appLinkDetail = fVar.c;
                appLinkDetail.getClass();
                bVar.getClass();
                bVar.f1946h = appLinkDetail;
                h hVar = h.a;
                h.c();
                bVar.o();
            } else {
                f.a(fVar, "error", "service error  code = " + ref$ObjectRef.element + ".code", 0L, null, 12);
            }
            Unit unit = Unit.a;
        } catch (Throwable th) {
            th.printStackTrace();
            fVar.getClass();
            f.a(fVar, "error", jl5.h("service error  ", th.getMessage()), 0L, null, 12);
            Unit unit2 = Unit.a;
        }
        return Unit.a;
    }
}
