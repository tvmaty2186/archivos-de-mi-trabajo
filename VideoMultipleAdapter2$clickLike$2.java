package com.newleaf.app.android.victor.player.view;

import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.player.view.VideoMultipleAdapter2$clickLike$2", f = "VideoMultipleAdapter2.kt", i = {}, l = {1673, 1676}, m = "invokeSuspend", n = {}, nl = {1675, 1671}, s = {}, v = 2)
final class VideoMultipleAdapter2$clickLike$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isLike;
    final /* synthetic */ EpisodeEntity $item;
    int label;
    final /* synthetic */ l this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoMultipleAdapter2$clickLike$2(boolean z, EpisodeEntity episodeEntity, l lVar, Continuation<? super VideoMultipleAdapter2$clickLike$2> continuation) {
        super(2, continuation);
        this.$isLike = z;
        this.$item = episodeEntity;
        this.this$0 = lVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VideoMultipleAdapter2$clickLike$2(this.$isLike, this.$item, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((VideoMultipleAdapter2$clickLike$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0041, code lost:
    
        if (r12 == r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0062, code lost:
    
        if (r12 == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws java.io.IOException {
        /*
            r11 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r11.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L1d
            if (r1 == r4) goto L19
            if (r1 != r3) goto L13
            kotlin.b.b(r12)
            goto L65
        L13:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r11)
            return r2
        L19:
            kotlin.b.b(r12)
            goto L44
        L1d:
            kotlin.b.b(r12)
            boolean r12 = r11.$isLike
            java.lang.Class<n3b> r1 = defpackage.n3b.class
            if (r12 == 0) goto L47
            java.lang.Object r12 = defpackage.ji1.n(r1)
            r12.getClass()
            n3b r12 = (defpackage.n3b) r12
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r1 = r11.$item
            java.lang.String r1 = r1.getBook_id()
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r3 = r11.$item
            java.lang.String r3 = r3.getChapter_id()
            r11.label = r4
            java.lang.Object r12 = r12.x0(r1, r3, r2, r11)
            if (r12 != r0) goto L44
            goto L64
        L44:
            com.newleaf.app.android.victor.base.BaseResp r12 = (com.newleaf.app.android.victor.base.BaseResp) r12
            goto L67
        L47:
            java.lang.Object r12 = defpackage.ji1.n(r1)
            r12.getClass()
            n3b r12 = (defpackage.n3b) r12
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r1 = r11.$item
            java.lang.String r1 = r1.getBook_id()
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r4 = r11.$item
            java.lang.String r4 = r4.getChapter_id()
            r11.label = r3
            java.lang.Object r12 = r12.l1(r1, r4, r2, r11)
            if (r12 != r0) goto L65
        L64:
            return r0
        L65:
            com.newleaf.app.android.victor.base.BaseResp r12 = (com.newleaf.app.android.victor.base.BaseResp) r12
        L67:
            boolean r12 = r12.isSuccess()
            if (r12 == 0) goto Lc2
            com.newleaf.app.android.victor.report.kissreport.c r0 = defpackage.lt8.a
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r12 = r11.$item
            java.lang.String r3 = r12.getBook_id()
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r12 = r11.$item
            java.lang.String r4 = r12.getChapter_id()
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r12 = r11.$item
            int r1 = r12.getSerial_number()
            boolean r10 = r11.$isLike
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r12 = r11.$item
            java.lang.String r7 = r12.getT_book_id()
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r12 = r11.$item
            int r2 = r12.getVideo_type()
            com.newleaf.app.android.victor.player.view.l r12 = r11.this$0
            com.newleaf.app.android.victor.player.view.h r12 = r12.k
            java.lang.String r8 = r12.R0
            java.lang.String r9 = r12.x1
            java.lang.String r5 = "chap_play_scene"
            java.lang.String r6 = "player"
            r0.h(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            boolean r12 = r11.$isLike
            if (r12 == 0) goto La5
            java.lang.String r12 = "event_book_like_change_add"
            goto La7
        La5:
            java.lang.String r12 = "event_book_like_change_del"
        La7:
            com.jeremyliao.liveeventbus.core.Observable r12 = com.jeremyliao.liveeventbus.LiveEventBus.get(r12)
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r0 = r11.$item
            java.lang.String r0 = r0.getBook_id()
            com.newleaf.app.android.victor.player.bean.EpisodeEntity r11 = r11.$item
            java.lang.String r11 = r11.getChapter_id()
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r0, r11)
            r12.post(r1)
            kotlin.Unit r11 = kotlin.Unit.a
            return r11
        Lc2:
            java.io.IOException r11 = new java.io.IOException
            r11.<init>()
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.player.view.VideoMultipleAdapter2$clickLike$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
