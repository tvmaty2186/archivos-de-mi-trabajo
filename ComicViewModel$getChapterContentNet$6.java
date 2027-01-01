package com.crazymaple.reelshort.comic.read.activity;

import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import defpackage.sf1;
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
@DebugMetadata(c = "com.crazymaple.reelshort.comic.read.activity.ComicViewModel$getChapterContentNet$6", f = "ComicViewModel.kt", i = {0, 1, 1, 2, 2}, l = {379, 394, 1336}, m = "invokeSuspend", n = {"chapterContent", "chapterContent", "realDisplayData", "chapterContent", "$i$f$runOnMain"}, nl = {381, 399, 1339}, s = {"L$0", "L$0", "L$1", "L$0", "I$0"}, v = 2)
final class ComicViewModel$getChapterContentNet$6 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BookChapterEntity $cacheChapterEntity;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ sf1 $displayData;
    final /* synthetic */ boolean $isEndAddData;
    final /* synthetic */ boolean $isPreload;
    final /* synthetic */ Function0<Unit> $onError;
    final /* synthetic */ Function1<BookChapterEntity, Unit> $onSuccess;
    final /* synthetic */ boolean $showLoading;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ComicViewModel$getChapterContentNet$6(c cVar, String str, BookChapterEntity bookChapterEntity, boolean z, Function1<? super BookChapterEntity, Unit> function1, Function0<Unit> function0, sf1 sf1Var, boolean z2, boolean z3, Continuation<? super ComicViewModel$getChapterContentNet$6> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$chapterId = str;
        this.$cacheChapterEntity = bookChapterEntity;
        this.$isPreload = z;
        this.$onSuccess = function1;
        this.$onError = function0;
        this.$displayData = sf1Var;
        this.$isEndAddData = z2;
        this.$showLoading = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComicViewModel$getChapterContentNet$6(this.this$0, this.$chapterId, this.$cacheChapterEntity, this.$isPreload, this.$onSuccess, this.$onError, this.$displayData, this.$isEndAddData, this.$showLoading, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ComicViewModel$getChapterContentNet$6) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0084  */
    /* JADX WARN: Code duplicated, block: B:31:0x0087  */
    /* JADX WARN: Code duplicated, block: B:33:0x008b  */
    /* JADX WARN: Code duplicated, block: B:35:0x008f  */
    /* JADX WARN: Code duplicated, block: B:37:0x009e  */
    /* JADX WARN: Code duplicated, block: B:39:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:50:0x00de  */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0107, code lost:
    
        if (defpackage.ki1.S(r4, r5, r11) == r0) goto L53;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            Method dump skipped, instruction units count: 269
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.crazymaple.reelshort.comic.read.activity.ComicViewModel$getChapterContentNet$6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
