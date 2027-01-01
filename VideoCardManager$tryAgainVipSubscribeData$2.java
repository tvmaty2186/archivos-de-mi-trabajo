package com.newleaf.app.android.victor.player.ad;

import defpackage.u3b;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.player.ad.VideoCardManager$tryAgainVipSubscribeData$2", f = "VideoCardManager.kt", i = {1, 1, 1}, l = {1651, 1755}, m = "invokeSuspend", n = {"ret", "data", "$i$f$runOnMain"}, nl = {1658, 1758}, s = {"L$0", "L$1", "I$0"}, v = 2)
final class VideoCardManager$tryAgainVipSubscribeData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ u3b $cacheData;
    final /* synthetic */ Function2<VipSubscribeVideoCardContent, Integer, Unit> $onSuccess;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoCardManager$tryAgainVipSubscribeData$2(d dVar, u3b u3bVar, String str, Function2<? super VipSubscribeVideoCardContent, ? super Integer, Unit> function2, Continuation<? super VideoCardManager$tryAgainVipSubscribeData$2> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$cacheData = u3bVar;
        this.$bookId = str;
        this.$onSuccess = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoCardManager$tryAgainVipSubscribeData$2(this.this$0, this.$cacheData, this.$bookId, this.$onSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VideoCardManager$tryAgainVipSubscribeData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x008c, code lost:
    
        if (defpackage.ki1.S(r6, r7, r8) == r0) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) throws com.newleaf.app.android.victor.net.HttpException {
        /*
            r8 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L26
            if (r1 == r4) goto L22
            if (r1 != r2) goto L1c
            java.lang.Object r0 = r8.L$1
            com.newleaf.app.android.victor.player.ad.VipSubscribeVideoCardContent r0 = (com.newleaf.app.android.victor.player.ad.VipSubscribeVideoCardContent) r0
            java.lang.Object r8 = r8.L$0
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            kotlin.b.b(r9)
            goto L8f
        L1c:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r3
        L22:
            kotlin.b.b(r9)
            goto L3f
        L26:
            kotlin.b.b(r9)
            com.newleaf.app.android.victor.player.ad.VideoCardManager$tryAgainVipSubscribeData$2$ret$1 r9 = new com.newleaf.app.android.victor.player.ad.VideoCardManager$tryAgainVipSubscribeData$2$ret$1
            java.lang.String r1 = r8.$bookId
            u3b r5 = r8.$cacheData
            com.newleaf.app.android.victor.player.ad.d r6 = r8.this$0
            r9.<init>(r1, r5, r6, r3)
            r8.label = r4
            r5 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r9 = kotlinx.coroutines.c.k(r5, r9, r8)
            if (r9 != r0) goto L3f
            goto L8e
        L3f:
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
            java.lang.String r1 = "data is error"
            if (r9 == 0) goto L98
            boolean r5 = r9.isResponceOk()
            if (r5 != r4) goto L98
            com.newleaf.app.android.victor.player.ad.d r4 = r8.this$0
            T r5 = r9.data
            com.newleaf.app.android.victor.player.ad.VideoCardData r5 = (com.newleaf.app.android.victor.player.ad.VideoCardData) r5
            if (r5 == 0) goto L58
            com.google.gson.JsonObject r5 = r5.getCard_data()
            goto L59
        L58:
            r5 = r3
        L59:
            r4.getClass()
            com.newleaf.app.android.victor.player.ad.VipSubscribeVideoCardContent r4 = com.newleaf.app.android.victor.player.ad.d.v(r5)
            if (r4 == 0) goto L92
            u3b r1 = r8.$cacheData
            T r5 = r9.data
            com.newleaf.app.android.victor.player.ad.VideoCardData r5 = (com.newleaf.app.android.victor.player.ad.VideoCardData) r5
            r1.a = r5
            r5 = 0
            r1.c = r5
            kotlin.jvm.functions.Function2<com.newleaf.app.android.victor.player.ad.VipSubscribeVideoCardContent, java.lang.Integer, kotlin.Unit> r1 = r8.$onSuccess
            pa2 r6 = defpackage.ow2.a
            yg4 r6 = defpackage.b46.a
            com.newleaf.app.android.victor.player.ad.VideoCardManager$tryAgainVipSubscribeData$2$invokeSuspend$$inlined$runOnMain$1 r7 = new com.newleaf.app.android.victor.player.ad.VideoCardManager$tryAgainVipSubscribeData$2$invokeSuspend$$inlined$runOnMain$1
            r7.<init>(r3, r1, r4, r9)
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$0 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r8.L$1 = r9
            r8.I$0 = r5
            r8.label = r2
            java.lang.Object r8 = defpackage.ki1.S(r6, r7, r8)
            if (r8 != r0) goto L8f
        L8e:
            return r0
        L8f:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L92:
            com.newleaf.app.android.victor.net.HttpException r8 = new com.newleaf.app.android.victor.net.HttpException
            r8.<init>(r1)
            throw r8
        L98:
            com.newleaf.app.android.victor.net.HttpException r8 = new com.newleaf.app.android.victor.net.HttpException
            r8.<init>(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.ad.VideoCardManager$tryAgainVipSubscribeData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
