package com.crazymaple.reelshort.novel.read.activity;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.novel.read.activity.NovelViewModel$notifySubmitRefresh$1$2$1$2", f = "NovelViewModel.kt", i = {2}, l = {1188, 1194, 1782}, m = "invokeSuspend", n = {"$i$f$runOnMain"}, nl = {1192, 1195, 1785}, s = {"I$0"}, v = 2)
final class NovelViewModel$notifySubmitRefresh$1$2$1$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $chapterId;
    final /* synthetic */ boolean $isNext;
    final /* synthetic */ Function0<Unit> $onError;
    final /* synthetic */ Function0<Unit> $onSuccess;
    int I$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelViewModel$notifySubmitRefresh$1$2$1$2(c cVar, String str, Function0<Unit> function0, boolean z, Function0<Unit> function1, Continuation<? super NovelViewModel$notifySubmitRefresh$1$2$1$2> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$chapterId = str;
        this.$onError = function0;
        this.$isNext = z;
        this.$onSuccess = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NovelViewModel$notifySubmitRefresh$1$2$1$2(this.this$0, this.$chapterId, this.$onError, this.$isNext, this.$onSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NovelViewModel$notifySubmitRefresh$1$2$1$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005f  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
    
        if (defpackage.ki1.S(r5, r6, r8) == r0) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L24
            if (r1 == r5) goto L20
            if (r1 == r4) goto L1c
            if (r1 != r3) goto L16
            kotlin.b.b(r9)
            goto L7a
        L16:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r2
        L1c:
            kotlin.b.b(r9)
            goto L57
        L20:
            kotlin.b.b(r9)
            goto L3d
        L24:
            kotlin.b.b(r9)
            com.crazymaple.reelshort.novel.read.activity.c r9 = r8.this$0
            java.lang.String r1 = r8.$chapterId
            kh1 r6 = new kh1
            kotlin.jvm.functions.Function0<kotlin.Unit> r7 = r8.$onSuccess
            r6.<init>(r5, r7)
            kotlin.jvm.functions.Function0<kotlin.Unit> r7 = r8.$onError
            r8.label = r5
            java.lang.Object r9 = r9.M(r1, r6, r7, r8)
            if (r9 != r0) goto L3d
            goto L79
        L3d:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L48
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        L48:
            com.crazymaple.reelshort.novel.read.activity.c r9 = r8.this$0
            java.lang.String r1 = r8.$chapterId
            boolean r5 = r8.$isNext
            r8.label = r4
            java.lang.Object r9 = com.crazymaple.reelshort.novel.read.activity.c.F(r9, r1, r5, r8)
            if (r9 != r0) goto L57
            goto L79
        L57:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L7a
            com.crazymaple.reelshort.novel.read.activity.c r9 = r8.this$0
            java.lang.String r1 = r8.$chapterId
            kotlin.jvm.functions.Function0<kotlin.Unit> r4 = r8.$onSuccess
            pa2 r5 = defpackage.ow2.a
            yg4 r5 = defpackage.b46.a
            com.crazymaple.reelshort.novel.read.activity.NovelViewModel$notifySubmitRefresh$1$2$1$2$invokeSuspend$$inlined$runOnMain$1 r6 = new com.crazymaple.reelshort.novel.read.activity.NovelViewModel$notifySubmitRefresh$1$2$1$2$invokeSuspend$$inlined$runOnMain$1
            r6.<init>(r2, r9, r1, r4)
            r9 = 0
            r8.I$0 = r9
            r8.label = r3
            java.lang.Object r8 = defpackage.ki1.S(r5, r6, r8)
            if (r8 != r0) goto L7a
        L79:
            return r0
        L7a:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.crazymaple.reelshort.novel.read.activity.NovelViewModel$notifySubmitRefresh$1$2$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
