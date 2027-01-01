package com.newleaf.app.android.victor.player.ad;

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
@DebugMetadata(c = "com.newleaf.app.android.victor.player.ad.VideoCardManager$getVideoCardConfig$6", f = "VideoCardManager.kt", i = {1, 1}, l = {711, 733}, m = "invokeSuspend", n = {"ret", "videoCardConfig"}, nl = {712, 734}, s = {"L$0", "L$1"}, v = 2)
final class VideoCardManager$getVideoCardConfig$6 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapterId;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCardManager$getVideoCardConfig$6(String str, d dVar, String str2, Continuation<? super VideoCardManager$getVideoCardConfig$6> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.this$0 = dVar;
        this.$chapterId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoCardManager$getVideoCardConfig$6(this.$bookId, this.this$0, this.$chapterId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VideoCardManager$getVideoCardConfig$6) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (com.newleaf.app.android.victor.player.ad.d.a(r4, r3, r5, r6) == r0) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L26
            if (r1 == r3) goto L22
            if (r1 != r2) goto L1c
            java.lang.Object r0 = r6.L$1
            com.newleaf.app.android.victor.player.ad.VideoCardConfig r0 = (com.newleaf.app.android.victor.player.ad.VideoCardConfig) r0
            java.lang.Object r6 = r6.L$0
            com.newleaf.app.android.victor.base.BaseResp r6 = (com.newleaf.app.android.victor.base.BaseResp) r6
            kotlin.b.b(r7)
            goto L94
        L1c:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r4
        L22:
            kotlin.b.b(r7)
            goto L38
        L26:
            kotlin.b.b(r7)
            n3b r7 = defpackage.qp.c()
            java.lang.String r1 = r6.$bookId
            r6.label = r3
            java.lang.Object r7 = r7.I1(r1, r6)
            if (r7 != r0) goto L38
            goto L93
        L38:
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            com.newleaf.app.android.victor.player.ad.d r1 = r6.this$0
            java.lang.String r3 = r6.$bookId
            boolean r1 = r1.t(r3)
            if (r1 == 0) goto L57
            com.newleaf.app.android.victor.player.ad.d r7 = r6.this$0
            java.lang.String r7 = r7.e
            java.lang.String r0 = r6.$bookId
            boolean r7 = kotlin.jvm.internal.Intrinsics.b(r7, r0)
            if (r7 == 0) goto L54
            com.newleaf.app.android.victor.player.ad.d r6 = r6.this$0
            r6.e = r4
        L54:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        L57:
            if (r7 == 0) goto L5e
            T r1 = r7.data
            com.newleaf.app.android.victor.player.ad.VideoCardConfig r1 = (com.newleaf.app.android.victor.player.ad.VideoCardConfig) r1
            goto L5f
        L5e:
            r1 = r4
        L5f:
            com.newleaf.app.android.victor.player.ad.d r3 = r6.this$0
            r3.c = r1
            if (r1 == 0) goto L68
            java.lang.String r5 = r6.$bookId
            goto L69
        L68:
            r5 = r4
        L69:
            r3.d = r5
            java.lang.String r3 = r3.e
            java.lang.String r5 = r6.$bookId
            boolean r3 = kotlin.jvm.internal.Intrinsics.b(r3, r5)
            if (r3 == 0) goto L79
            com.newleaf.app.android.victor.player.ad.d r3 = r6.this$0
            r3.e = r4
        L79:
            java.lang.String r3 = r6.$bookId
            com.newleaf.app.android.victor.player.ad.d r4 = r6.this$0
            java.lang.String r5 = r6.$chapterId
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$0 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r6.L$1 = r7
            r6.label = r2
            java.lang.Object r6 = com.newleaf.app.android.victor.player.ad.d.a(r4, r3, r5, r6)
            if (r6 != r0) goto L94
        L93:
            return r0
        L94:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.ad.VideoCardManager$getVideoCardConfig$6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
