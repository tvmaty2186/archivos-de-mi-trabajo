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
@DebugMetadata(c = "com.newleaf.app.android.victor.player.ad.VideoCardManager$tryAgainRewardData$2", f = "VideoCardManager.kt", i = {1, 1, 1, 1}, l = {1605, 1755}, m = "invokeSuspend", n = {"ret", "json", "data", "$i$f$runOnMain"}, nl = {1612, 1758}, s = {"L$0", "L$1", "L$2", "I$0"}, v = 2)
final class VideoCardManager$tryAgainRewardData$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ u3b $cacheData;
    final /* synthetic */ Function2<RewardVideoCardContent, Integer, Unit> $onSuccess;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public VideoCardManager$tryAgainRewardData$2(u3b u3bVar, String str, d dVar, Function2<? super RewardVideoCardContent, ? super Integer, Unit> function2, Continuation<? super VideoCardManager$tryAgainRewardData$2> continuation) {
        super(2, continuation);
        this.$cacheData = u3bVar;
        this.$bookId = str;
        this.this$0 = dVar;
        this.$onSuccess = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoCardManager$tryAgainRewardData$2(this.$cacheData, this.$bookId, this.this$0, this.$onSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VideoCardManager$tryAgainRewardData$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0097, code lost:
    
        if (defpackage.ki1.S(r7, r8, r9) == r0) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws com.newleaf.app.android.victor.net.HttpException {
        /*
            r9 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2a
            if (r1 == r4) goto L26
            if (r1 != r3) goto L20
            java.lang.Object r0 = r9.L$2
            com.newleaf.app.android.victor.player.ad.RewardVideoCardContent r0 = (com.newleaf.app.android.victor.player.ad.RewardVideoCardContent) r0
            java.lang.Object r0 = r9.L$1
            com.google.gson.JsonObject r0 = (com.google.gson.JsonObject) r0
            java.lang.Object r9 = r9.L$0
            com.newleaf.app.android.victor.base.BaseResp r9 = (com.newleaf.app.android.victor.base.BaseResp) r9
            kotlin.b.b(r10)
            goto L9a
        L20:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r9)
            return r2
        L26:
            kotlin.b.b(r10)
            goto L43
        L2a:
            kotlin.b.b(r10)
            com.newleaf.app.android.victor.player.ad.VideoCardManager$tryAgainRewardData$2$ret$1 r10 = new com.newleaf.app.android.victor.player.ad.VideoCardManager$tryAgainRewardData$2$ret$1
            java.lang.String r1 = r9.$bookId
            u3b r5 = r9.$cacheData
            com.newleaf.app.android.victor.player.ad.d r6 = r9.this$0
            r10.<init>(r1, r5, r6, r2)
            r9.label = r4
            r5 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r10 = kotlinx.coroutines.c.k(r5, r10, r9)
            if (r10 != r0) goto L43
            goto L99
        L43:
            com.newleaf.app.android.victor.base.BaseResp r10 = (com.newleaf.app.android.victor.base.BaseResp) r10
            java.lang.String r1 = "data is error"
            if (r10 == 0) goto La9
            boolean r5 = r10.isResponceOk()
            if (r5 != r4) goto La9
            T r4 = r10.data
            com.newleaf.app.android.victor.player.ad.VideoCardData r4 = (com.newleaf.app.android.victor.player.ad.VideoCardData) r4
            if (r4 == 0) goto La3
            com.google.gson.JsonObject r4 = r4.getCard_data()
            if (r4 == 0) goto La3
            com.google.gson.Gson r5 = defpackage.qc4.a
            java.lang.Class<com.newleaf.app.android.victor.player.ad.RewardVideoCardContent> r6 = com.newleaf.app.android.victor.player.ad.RewardVideoCardContent.class
            java.lang.Object r5 = r5.fromJson(r4, r6)
            com.newleaf.app.android.victor.player.ad.RewardVideoCardContent r5 = (com.newleaf.app.android.victor.player.ad.RewardVideoCardContent) r5
            if (r5 == 0) goto L9d
            u3b r1 = r9.$cacheData
            T r6 = r10.data
            com.newleaf.app.android.victor.player.ad.VideoCardData r6 = (com.newleaf.app.android.victor.player.ad.VideoCardData) r6
            r1.a = r6
            r6 = 0
            r1.c = r6
            kotlin.jvm.functions.Function2<com.newleaf.app.android.victor.player.ad.RewardVideoCardContent, java.lang.Integer, kotlin.Unit> r1 = r9.$onSuccess
            pa2 r7 = defpackage.ow2.a
            yg4 r7 = defpackage.b46.a
            com.newleaf.app.android.victor.player.ad.VideoCardManager$tryAgainRewardData$2$invokeSuspend$$inlined$runOnMain$1 r8 = new com.newleaf.app.android.victor.player.ad.VideoCardManager$tryAgainRewardData$2$invokeSuspend$$inlined$runOnMain$1
            r8.<init>(r2, r1, r5, r10)
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)
            r9.L$0 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
            r9.L$1 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r9.L$2 = r10
            r9.I$0 = r6
            r9.label = r3
            java.lang.Object r9 = defpackage.ki1.S(r7, r8, r9)
            if (r9 != r0) goto L9a
        L99:
            return r0
        L9a:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        L9d:
            com.newleaf.app.android.victor.net.HttpException r9 = new com.newleaf.app.android.victor.net.HttpException
            r9.<init>(r1)
            throw r9
        La3:
            com.newleaf.app.android.victor.net.HttpException r9 = new com.newleaf.app.android.victor.net.HttpException
            r9.<init>(r1)
            throw r9
        La9:
            com.newleaf.app.android.victor.net.HttpException r9 = new com.newleaf.app.android.victor.net.HttpException
            r9.<init>(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.ad.VideoCardManager$tryAgainRewardData$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
