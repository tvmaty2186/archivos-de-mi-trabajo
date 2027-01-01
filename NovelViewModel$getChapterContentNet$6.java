package com.crazymaple.reelshort.novel.read.activity;

import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import defpackage.w97;
import defpackage.ws1;
import io.bidmachine.protobuf.EventTypeExtended;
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
@DebugMetadata(c = "com.crazymaple.reelshort.novel.read.activity.NovelViewModel$getChapterContentNet$6", f = "NovelViewModel.kt", i = {0, 1, 1, 2, 2}, l = {EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_CLICK_VALUE, 632, 1782}, m = "invokeSuspend", n = {"chapterContent", "chapterContent", "realDisplayData", "chapterContent", "$i$f$runOnMain"}, nl = {EventTypeExtended.EVENT_TYPE_EXTENDED_MRAID_LOADED_VALUE, 638, 1785}, s = {"L$0", "L$0", "L$1", "L$0", "I$0"}, v = 2)
final class NovelViewModel$getChapterContentNet$6 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BookChapterEntity $cacheChapterEntity;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ w97 $displayData;
    final /* synthetic */ int $generation;
    final /* synthetic */ boolean $isEndAddData;
    final /* synthetic */ boolean $isPreload;
    final /* synthetic */ Function0<Unit> $onError;
    final /* synthetic */ Function1<BookChapterEntity, Unit> $onSuccess;
    final /* synthetic */ boolean $showLoading;
    final /* synthetic */ String $uid;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NovelViewModel$getChapterContentNet$6(int i2, c cVar, String str, String str2, BookChapterEntity bookChapterEntity, boolean z, Function1<? super BookChapterEntity, Unit> function1, Function0<Unit> function0, w97 w97Var, boolean z2, boolean z3, Continuation<? super NovelViewModel$getChapterContentNet$6> continuation) {
        super(2, continuation);
        this.$generation = i2;
        this.this$0 = cVar;
        this.$uid = str;
        this.$chapterId = str2;
        this.$cacheChapterEntity = bookChapterEntity;
        this.$isPreload = z;
        this.$onSuccess = function1;
        this.$onError = function0;
        this.$displayData = w97Var;
        this.$isEndAddData = z2;
        this.$showLoading = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NovelViewModel$getChapterContentNet$6(this.$generation, this.this$0, this.$uid, this.$chapterId, this.$cacheChapterEntity, this.$isPreload, this.$onSuccess, this.$onError, this.$displayData, this.$isEndAddData, this.$showLoading, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NovelViewModel$getChapterContentNet$6) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x009b  */
    /* JADX WARN: Code duplicated, block: B:33:0x009e  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:37:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6  */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x012a, code lost:
    
        if (defpackage.ki1.S(r3, r11, r18) == r7) goto L54;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            Method dump skipped, instruction units count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.crazymaple.reelshort.novel.read.activity.NovelViewModel$getChapterContentNet$6.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
