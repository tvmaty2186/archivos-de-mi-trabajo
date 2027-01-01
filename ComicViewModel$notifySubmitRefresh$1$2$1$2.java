package com.crazymaple.reelshort.comic.read.activity;

import defpackage.ws1;
import io.bidmachine.protobuf.EventTypeExtended;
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
@DebugMetadata(c = "com.crazymaple.reelshort.comic.read.activity.ComicViewModel$notifySubmitRefresh$1$2$1$2", f = "ComicViewModel.kt", i = {2}, l = {796, EventTypeExtended.EVENT_TYPE_EXTENDED_NURL_VALUE, 1336}, m = "invokeSuspend", n = {"$i$f$runOnMain"}, nl = {800, EventTypeExtended.EVENT_TYPE_EXTENDED_LURL_VALUE, 1339}, s = {"I$0"}, v = 2)
final class ComicViewModel$notifySubmitRefresh$1$2$1$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $chapterId;
    final /* synthetic */ boolean $isNext;
    final /* synthetic */ Function0<Unit> $onError;
    final /* synthetic */ Function0<Unit> $onSuccess;
    int I$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComicViewModel$notifySubmitRefresh$1$2$1$2(c cVar, String str, Function0<Unit> function0, boolean z, Function0<Unit> function1, Continuation<? super ComicViewModel$notifySubmitRefresh$1$2$1$2> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$chapterId = str;
        this.$onError = function0;
        this.$isNext = z;
        this.$onSuccess = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComicViewModel$notifySubmitRefresh$1$2$1$2(this.this$0, this.$chapterId, this.$onError, this.$isNext, this.$onSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ComicViewModel$notifySubmitRefresh$1$2$1$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0060  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
    
        if (defpackage.ki1.S(r6, r7, r9) == r0) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 0
            r3 = 0
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L25
            if (r1 == r6) goto L21
            if (r1 == r5) goto L1d
            if (r1 != r4) goto L17
            kotlin.b.b(r10)
            goto L7a
        L17:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r9)
            return r3
        L1d:
            kotlin.b.b(r10)
            goto L58
        L21:
            kotlin.b.b(r10)
            goto L3e
        L25:
            kotlin.b.b(r10)
            com.crazymaple.reelshort.comic.read.activity.c r10 = r9.this$0
            java.lang.String r1 = r9.$chapterId
            kh1 r7 = new kh1
            kotlin.jvm.functions.Function0<kotlin.Unit> r8 = r9.$onSuccess
            r7.<init>(r2, r8)
            kotlin.jvm.functions.Function0<kotlin.Unit> r8 = r9.$onError
            r9.label = r6
            java.lang.Object r10 = r10.L(r1, r7, r8, r9)
            if (r10 != r0) goto L3e
            goto L79
        L3e:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L49
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        L49:
            com.crazymaple.reelshort.comic.read.activity.c r10 = r9.this$0
            java.lang.String r1 = r9.$chapterId
            boolean r6 = r9.$isNext
            r9.label = r5
            java.lang.Object r10 = com.crazymaple.reelshort.comic.read.activity.c.G(r10, r1, r6, r9)
            if (r10 != r0) goto L58
            goto L79
        L58:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L7a
            com.crazymaple.reelshort.comic.read.activity.c r10 = r9.this$0
            java.lang.String r1 = r9.$chapterId
            kotlin.jvm.functions.Function0<kotlin.Unit> r5 = r9.$onSuccess
            pa2 r6 = defpackage.ow2.a
            yg4 r6 = defpackage.b46.a
            com.crazymaple.reelshort.comic.read.activity.ComicViewModel$notifySubmitRefresh$1$2$1$2$invokeSuspend$$inlined$runOnMain$1 r7 = new com.crazymaple.reelshort.comic.read.activity.ComicViewModel$notifySubmitRefresh$1$2$1$2$invokeSuspend$$inlined$runOnMain$1
            r7.<init>(r3, r10, r1, r5)
            r9.I$0 = r2
            r9.label = r4
            java.lang.Object r9 = defpackage.ki1.S(r6, r7, r9)
            if (r9 != r0) goto L7a
        L79:
            return r0
        L7a:
            kotlin.Unit r9 = kotlin.Unit.a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.crazymaple.reelshort.comic.read.activity.ComicViewModel$notifySubmitRefresh$1$2$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
