package com.crazymaple.reelshort.comic.read.activity;

import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.bean.UnlockMethod;
import defpackage.sf1;
import defpackage.ws1;
import java.util.Map;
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
@DebugMetadata(c = "com.crazymaple.reelshort.comic.read.activity.ComicViewModel$getChapterContentNet$3", f = "ComicViewModel.kt", i = {0, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3}, l = {258, 279, 332, 1345}, m = "invokeSuspend", n = {"jumpChapterId", "jumpChapterId", "ret", "chapterEntity", "jumpChapterId", "ret", "chapterEntity", "chapterContent", "realDisplayData", "jumpChapterId", "ret", "chapterEntity", "chapterContent", "$i$f$runOnMain"}, nl = {264, 281, 339, 1348}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "I$0"}, v = 2)
final class ComicViewModel$getChapterContentNet$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ Map<String, BookChapterEntity> $chapterMap;
    final /* synthetic */ sf1 $displayData;
    final /* synthetic */ boolean $isEndAddData;
    final /* synthetic */ boolean $isPreload;
    final /* synthetic */ Function0<Unit> $onError;
    final /* synthetic */ Function1<BookChapterEntity, Unit> $onSuccess;
    final /* synthetic */ Integer $setAutoValue;
    final /* synthetic */ boolean $showLoading;
    final /* synthetic */ UnlockMethod $unlockMethod;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ComicViewModel$getChapterContentNet$3(String str, c cVar, String str2, UnlockMethod unlockMethod, Integer num, boolean z, Function1<? super BookChapterEntity, Unit> function1, Function0<Unit> function0, Map<String, BookChapterEntity> map, boolean z2, sf1 sf1Var, boolean z3, Continuation<? super ComicViewModel$getChapterContentNet$3> continuation) {
        super(2, continuation);
        this.$chapterId = str;
        this.this$0 = cVar;
        this.$bookId = str2;
        this.$unlockMethod = unlockMethod;
        this.$setAutoValue = num;
        this.$isPreload = z;
        this.$onSuccess = function1;
        this.$onError = function0;
        this.$chapterMap = map;
        this.$showLoading = z2;
        this.$displayData = sf1Var;
        this.$isEndAddData = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ComicViewModel$getChapterContentNet$3(this.$chapterId, this.this$0, this.$bookId, this.$unlockMethod, this.$setAutoValue, this.$isPreload, this.$onSuccess, this.$onError, this.$chapterMap, this.$showLoading, this.$displayData, this.$isEndAddData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ComicViewModel$getChapterContentNet$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x028c  */
    /* JADX WARN: Code duplicated, block: B:109:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:110:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:122:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:124:0x0307  */
    /* JADX WARN: Code duplicated, block: B:128:0x0334  */
    /* JADX WARN: Code duplicated, block: B:133:0x0344  */
    /* JADX WARN: Code duplicated, block: B:137:0x0356  */
    /* JADX WARN: Code duplicated, block: B:138:0x035a  */
    /* JADX WARN: Code duplicated, block: B:144:0x0396  */
    /* JADX WARN: Code duplicated, block: B:146:0x039c  */
    /* JADX WARN: Code duplicated, block: B:23:0x0082  */
    /* JADX WARN: Code duplicated, block: B:53:0x0110  */
    /* JADX WARN: Code duplicated, block: B:55:0x0116  */
    /* JADX WARN: Code duplicated, block: B:58:0x012d  */
    /* JADX WARN: Code duplicated, block: B:61:0x0152  */
    /* JADX WARN: Code duplicated, block: B:64:0x0182  */
    /* JADX WARN: Code duplicated, block: B:79:0x0211  */
    /* JADX WARN: Code duplicated, block: B:81:0x0217  */
    /* JADX WARN: Code duplicated, block: B:83:0x0233  */
    /* JADX WARN: Code duplicated, block: B:84:0x023a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0257  */
    /* JADX WARN: Code duplicated, block: B:91:0x0269  */
    /* JADX WARN: Code duplicated, block: B:93:0x026d  */
    /* JADX WARN: Code duplicated, block: B:95:0x0271  */
    /* JADX WARN: Code duplicated, block: B:97:0x0275  */
    /* JADX WARN: Code duplicated, block: B:98:0x0283  */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0390, code lost:
    
        if (defpackage.ki1.S(r5, r7, r4) == r6) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f8, code lost:
    
        if (r3 == r6) goto L141;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r35) throws com.newleaf.app.android.victor.net.exception.ErrException {
        /*
            Method dump skipped, instruction units count: 955
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.crazymaple.reelshort.comic.read.activity.ComicViewModel$getChapterContentNet$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
