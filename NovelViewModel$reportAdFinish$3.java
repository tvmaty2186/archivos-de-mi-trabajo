package com.crazymaple.reelshort.novel.read.activity;

import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.hall.bean.StatusBean;
import com.newleaf.app.android.victor.net.exception.ErrException;
import com.newleaf.app.android.victor.player.bean.AdvUnlockEntity;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.novel.read.activity.NovelViewModel$reportAdFinish$3", f = "NovelViewModel.kt", i = {1}, l = {1635, 1636}, m = "invokeSuspend", n = {HandleInvocationsFromAdViewer.KEY_AD_DATA}, nl = {1634, 1649}, s = {"L$0"}, v = 2)
final class NovelViewModel$reportAdFinish$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ Integer $adPlayTime;
    final /* synthetic */ Integer $adType;
    final /* synthetic */ String $advId;
    Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX INFO: renamed from: com.crazymaple.reelshort.novel.read.activity.NovelViewModel$reportAdFinish$3$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.crazymaple.reelshort.novel.read.activity.NovelViewModel$reportAdFinish$3$1", f = "NovelViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ BaseResp<StatusBean> $adData;
        int label;
        final /* synthetic */ c this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c cVar, BaseResp<StatusBean> baseResp, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = cVar;
            this.$adData = baseResp;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$adData, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws ErrException {
            String str;
            AdvUnlockEntity advUnlock;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            this.this$0.t().setValue(Boxing.boxBoolean(false));
            BaseResp<StatusBean> baseResp = this.$adData;
            if (baseResp == null || !baseResp.isResponceOk()) {
                BaseResp<StatusBean> baseResp2 = this.$adData;
                String strValueOf = String.valueOf(baseResp2 != null ? Boxing.boxInt(baseResp2.code) : "-1");
                BaseResp<StatusBean> baseResp3 = this.$adData;
                if (baseResp3 == null || (str = baseResp3.msg) == null) {
                    str = "";
                }
                throw new ErrException(strValueOf, str, null, 4, null);
            }
            BookChapterEntity bookChapterEntityK = this.this$0.k();
            if (bookChapterEntityK != null && (advUnlock = bookChapterEntityK.getAdvUnlock()) != null) {
                int require_watch = advUnlock.getRequire_watch() - 1;
                advUnlock.setRequire_watch(require_watch >= 0 ? require_watch : 0);
            }
            this.this$0.P();
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelViewModel$reportAdFinish$3(String str, Integer num, Integer num2, c cVar, Continuation<? super NovelViewModel$reportAdFinish$3> continuation) {
        super(2, continuation);
        this.$advId = str;
        this.$adPlayTime = num;
        this.$adType = num2;
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NovelViewModel$reportAdFinish$3(this.$advId, this.$adPlayTime, this.$adType, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NovelViewModel$reportAdFinish$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
    
        if (defpackage.ki1.S(r1, r4, r7) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r7.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r7 = r7.L$0
            com.newleaf.app.android.victor.base.BaseResp r7 = (com.newleaf.app.android.victor.base.BaseResp) r7
            kotlin.b.b(r8)
            goto L57
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r7)
            return r2
        L1d:
            kotlin.b.b(r8)
            goto L3b
        L21:
            kotlin.b.b(r8)
            java.lang.Class<n3b> r8 = defpackage.n3b.class
            java.lang.Object r8 = defpackage.ji1.n(r8)
            n3b r8 = (defpackage.n3b) r8
            java.lang.String r1 = r7.$advId
            java.lang.Integer r5 = r7.$adPlayTime
            java.lang.Integer r6 = r7.$adType
            r7.label = r4
            java.lang.Object r8 = r8.G0(r1, r5, r6, r7)
            if (r8 != r0) goto L3b
            goto L56
        L3b:
            com.newleaf.app.android.victor.base.BaseResp r8 = (com.newleaf.app.android.victor.base.BaseResp) r8
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.crazymaple.reelshort.novel.read.activity.NovelViewModel$reportAdFinish$3$1 r4 = new com.crazymaple.reelshort.novel.read.activity.NovelViewModel$reportAdFinish$3$1
            com.crazymaple.reelshort.novel.read.activity.c r5 = r7.this$0
            r4.<init>(r5, r8, r2)
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$0 = r8
            r7.label = r3
            java.lang.Object r7 = defpackage.ki1.S(r1, r4, r7)
            if (r7 != r0) goto L57
        L56:
            return r0
        L57:
            kotlin.Unit r7 = kotlin.Unit.a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.crazymaple.reelshort.novel.read.activity.NovelViewModel$reportAdFinish$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
