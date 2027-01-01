package com.crazymaple.reelshort.novel.read.activity;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.novel.read.activity.NovelViewModel$getBookDetailNet$1", f = "NovelViewModel.kt", i = {1}, l = {916, 1782}, m = "invokeSuspend", n = {"$i$f$runOnMain"}, nl = {917, 1785}, s = {"I$0"}, v = 2)
final class NovelViewModel$getBookDetailNet$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelViewModel$getBookDetailNet$1(c cVar, String str, Continuation<? super NovelViewModel$getBookDetailNet$1> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$bookId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NovelViewModel$getBookDetailNet$1(this.this$0, this.$bookId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NovelViewModel$getBookDetailNet$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
    
        if (defpackage.ki1.S(r1, r4, r5) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L19
            if (r1 != r3) goto L13
            kotlin.b.b(r6)
            goto L50
        L13:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r5)
            return r2
        L19:
            java.lang.Object r1 = r5.L$0
            com.crazymaple.reelshort.novel.read.activity.c r1 = (com.crazymaple.reelshort.novel.read.activity.c) r1
            kotlin.b.b(r6)
            goto L33
        L21:
            kotlin.b.b(r6)
            com.crazymaple.reelshort.novel.read.activity.c r1 = r5.this$0
            java.lang.String r6 = r5.$bookId
            r5.L$0 = r1
            r5.label = r4
            java.lang.Object r6 = com.crazymaple.reelshort.novel.read.activity.c.D(r1, r6, r5)
            if (r6 != r0) goto L33
            goto L4f
        L33:
            com.crazymaple.reelshort.common.bean.BookDetailEntity r6 = (com.crazymaple.reelshort.common.bean.BookDetailEntity) r6
            r1.i0 = r6
            com.crazymaple.reelshort.novel.read.activity.c r6 = r5.this$0
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.crazymaple.reelshort.novel.read.activity.NovelViewModel$getBookDetailNet$1$invokeSuspend$$inlined$runOnMain$1 r4 = new com.crazymaple.reelshort.novel.read.activity.NovelViewModel$getBookDetailNet$1$invokeSuspend$$inlined$runOnMain$1
            r4.<init>(r2, r6)
            r5.L$0 = r2
            r6 = 0
            r5.I$0 = r6
            r5.label = r3
            java.lang.Object r6 = defpackage.ki1.S(r1, r4, r5)
            if (r6 != r0) goto L50
        L4f:
            return r0
        L50:
            com.crazymaple.reelshort.novel.read.activity.c r5 = r5.this$0
            com.crazymaple.reelshort.common.bean.BookDetailEntity r5 = r5.i0
            if (r5 == 0) goto L9a
            com.crazymaple.reelshort.common.bean.BookInfoEntity r5 = r5.getBookInfo()
            if (r5 == 0) goto L9a
            java.util.List r6 = r5.getReader_color_settings()
            java.util.Collection r6 = (java.util.Collection) r6
            java.lang.String r0 = "preferences"
            java.lang.String r1 = "novel_config_theme_id"
            if (r6 == 0) goto L8a
            boolean r6 = r6.isEmpty()
            if (r6 == 0) goto L6f
            goto L8a
        L6f:
            com.newleaf.app.android.victor.util.g r6 = com.newleaf.app.android.victor.util.g.a
            com.google.gson.Gson r6 = defpackage.qc4.a
            java.util.List r5 = r5.getReader_color_settings()
            java.lang.String r5 = r6.toJson(r5)
            r5.getClass()
            g58 r6 = com.newleaf.app.android.victor.util.g.b
            if (r6 == 0) goto L86
            r6.j(r1, r5)
            goto L9a
        L86:
            kotlin.jvm.internal.Intrinsics.h(r0)
            throw r2
        L8a:
            com.newleaf.app.android.victor.util.g r5 = com.newleaf.app.android.victor.util.g.a
            g58 r5 = com.newleaf.app.android.victor.util.g.b
            if (r5 == 0) goto L96
            java.lang.String r6 = ""
            r5.j(r1, r6)
            goto L9a
        L96:
            kotlin.jvm.internal.Intrinsics.h(r0)
            throw r2
        L9a:
            kotlin.Unit r5 = kotlin.Unit.a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.crazymaple.reelshort.novel.read.activity.NovelViewModel$getBookDetailNet$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
