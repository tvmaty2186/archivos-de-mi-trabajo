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
@DebugMetadata(c = "com.newleaf.app.android.victor.player.ad.VideoCardManager$onVideoCardViewShow$3", f = "VideoCardManager.kt", i = {1, 1}, l = {478, 1755}, m = "invokeSuspend", n = {"audioFile", "$i$f$runOnMain"}, nl = {479, 1758}, s = {"L$0", "I$0"}, v = 2)
final class VideoCardManager$onVideoCardViewShow$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $audioUrl;
    final /* synthetic */ long $requestToken;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoCardManager$onVideoCardViewShow$3(d dVar, String str, long j, Continuation<? super VideoCardManager$onVideoCardViewShow$3> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$audioUrl = str;
        this.$requestToken = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoCardManager$onVideoCardViewShow$3(this.this$0, this.$audioUrl, this.$requestToken, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VideoCardManager$onVideoCardViewShow$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
    
        if (defpackage.ki1.S(r11, r3, r10) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L21
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L16
            java.lang.Object r10 = r10.L$0
            java.io.File r10 = (java.io.File) r10
            kotlin.b.b(r11)
            goto L58
        L16:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r10)
            r10 = 0
            return r10
        L1d:
            kotlin.b.b(r11)
            goto L33
        L21:
            kotlin.b.b(r11)
            com.newleaf.app.android.victor.player.ad.d r11 = r10.this$0
            java.lang.String r1 = r10.$audioUrl
            long r4 = r10.$requestToken
            r10.label = r3
            java.lang.Object r11 = com.newleaf.app.android.victor.player.ad.d.b(r11, r1, r4, r10)
            if (r11 != r0) goto L33
            goto L57
        L33:
            r5 = r11
            java.io.File r5 = (java.io.File) r5
            com.newleaf.app.android.victor.player.ad.d r6 = r10.this$0
            java.lang.String r7 = r10.$audioUrl
            long r8 = r10.$requestToken
            pa2 r11 = defpackage.ow2.a
            yg4 r11 = defpackage.b46.a
            com.newleaf.app.android.victor.player.ad.VideoCardManager$onVideoCardViewShow$3$invokeSuspend$$inlined$runOnMain$1 r3 = new com.newleaf.app.android.victor.player.ad.VideoCardManager$onVideoCardViewShow$3$invokeSuspend$$inlined$runOnMain$1
            r4 = 0
            r3.<init>(r4, r5, r6, r7, r8)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r10.L$0 = r1
            r1 = 0
            r10.I$0 = r1
            r10.label = r2
            java.lang.Object r10 = defpackage.ki1.S(r11, r3, r10)
            if (r10 != r0) goto L58
        L57:
            return r0
        L58:
            kotlin.Unit r10 = kotlin.Unit.a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.ad.VideoCardManager$onVideoCardViewShow$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
