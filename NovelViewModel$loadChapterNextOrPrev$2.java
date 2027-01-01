package com.crazymaple.reelshort.novel.read.activity;

import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.novel.read.activity.NovelViewModel$loadChapterNextOrPrev$2", f = "NovelViewModel.kt", i = {0, 0, 1, 2, 3, 3}, l = {1782, 1098, 1104, 1786}, m = "invokeSuspend", n = {"targetChapterId", "$i$f$runOnMain", "targetChapterId", "targetChapterId", "targetChapterId", "$i$f$runOnMain"}, nl = {1785, 1102, 1105, 1789}, s = {"L$0", "I$0", "L$0", "L$0", "L$0", "I$0"}, v = 2)
final class NovelViewModel$loadChapterNextOrPrev$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isNext;
    final /* synthetic */ Function0<Unit> $onError;
    final /* synthetic */ Function1<Function0<Unit>, Unit> $onPreLoad;
    final /* synthetic */ Function0<Unit> $onRepeatedLoad;
    final /* synthetic */ Function0<Unit> $onSuccess;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NovelViewModel$loadChapterNextOrPrev$2(c cVar, boolean z, Function0<Unit> function0, Function0<Unit> function1, Function0<Unit> function2, Function1<? super Function0<Unit>, Unit> function3, Continuation<? super NovelViewModel$loadChapterNextOrPrev$2> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$isNext = z;
        this.$onRepeatedLoad = function0;
        this.$onError = function1;
        this.$onSuccess = function2;
        this.$onPreLoad = function3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NovelViewModel$loadChapterNextOrPrev$2(this.this$0, this.$isNext, this.$onRepeatedLoad, this.$onError, this.$onSuccess, this.$onPreLoad, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NovelViewModel$loadChapterNextOrPrev$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0030 A[PHI: r2 r5
      0x0030: PHI (r2v11 java.lang.String) = (r2v10 java.lang.String), (r2v18 java.lang.String) binds: [B:43:0x00b8, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x0030: PHI (r5v4 java.lang.Object) = (r5v3 java.lang.Object), (r5v7 java.lang.Object) binds: [B:43:0x00b8, B:11:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:20:0x005f  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e5  */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00df, code lost:
    
        if (defpackage.ki1.S(r6, r7, r21) == r1) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x012d, code lost:
    
        if (defpackage.ki1.S(r5, r6, r21) == r1) goto L55;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.crazymaple.reelshort.novel.read.activity.NovelViewModel$loadChapterNextOrPrev$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
