package com.crazymaple.reelshort.novel.read.activity;

import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.common.bean.UnlockMethod;
import defpackage.w97;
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
@DebugMetadata(c = "com.crazymaple.reelshort.novel.read.activity.NovelViewModel$getChapterContentNet$3", f = "NovelViewModel.kt", i = {0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5}, l = {457, 1783, 1787, 503, 567, 1799}, m = "invokeSuspend", n = {"jumpChapterId", "jumpChapterId", "ret", "chapterEntity", "previousVip", "$i$f$runOnMain", "jumpChapterId", "ret", "chapterEntity", "previousVip", "$i$f$runOnMain", "jumpChapterId", "ret", "chapterEntity", "previousVip", "jumpChapterId", "ret", "chapterEntity", "chapterContent", "realDisplayData", "previousVip", "jumpChapterId", "ret", "chapterEntity", "chapterContent", "previousVip", "$i$f$runOnMain"}, nl = {464, 1786, 1790, 505, 575, 1802}, s = {"L$0", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "I$1", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "I$0", "I$1"}, v = 2)
final class NovelViewModel$getChapterContentNet$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ BookChapterEntity $cacheChapterEntity;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ Map<String, BookChapterEntity> $chapterMap;
    final /* synthetic */ w97 $displayData;
    final /* synthetic */ int $generation;
    final /* synthetic */ boolean $isEndAddData;
    final /* synthetic */ boolean $isPreload;
    final /* synthetic */ Function0<Unit> $onError;
    final /* synthetic */ Function1<BookChapterEntity, Unit> $onSuccess;
    final /* synthetic */ UnlockMethod $requestMethod;
    final /* synthetic */ Integer $setAutoValue;
    final /* synthetic */ boolean $showLoading;
    final /* synthetic */ String $uid;
    final /* synthetic */ UnlockMethod $unlockMethod;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NovelViewModel$getChapterContentNet$3(String str, c cVar, String str2, UnlockMethod unlockMethod, Integer num, int i2, String str3, BookChapterEntity bookChapterEntity, boolean z, Function1<? super BookChapterEntity, Unit> function1, Function0<Unit> function0, Map<String, BookChapterEntity> map, boolean z2, UnlockMethod unlockMethod2, w97 w97Var, boolean z3, Continuation<? super NovelViewModel$getChapterContentNet$3> continuation) {
        super(2, continuation);
        this.$chapterId = str;
        this.this$0 = cVar;
        this.$bookId = str2;
        this.$requestMethod = unlockMethod;
        this.$setAutoValue = num;
        this.$generation = i2;
        this.$uid = str3;
        this.$cacheChapterEntity = bookChapterEntity;
        this.$isPreload = z;
        this.$onSuccess = function1;
        this.$onError = function0;
        this.$chapterMap = map;
        this.$showLoading = z2;
        this.$unlockMethod = unlockMethod2;
        this.$displayData = w97Var;
        this.$isEndAddData = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NovelViewModel$getChapterContentNet$3(this.$chapterId, this.this$0, this.$bookId, this.$requestMethod, this.$setAutoValue, this.$generation, this.$uid, this.$cacheChapterEntity, this.$isPreload, this.$onSuccess, this.$onError, this.$chapterMap, this.$showLoading, this.$unlockMethod, this.$displayData, this.$isEndAddData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NovelViewModel$getChapterContentNet$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0243  */
    /* JADX WARN: Code duplicated, block: B:102:0x024d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0252  */
    /* JADX WARN: Code duplicated, block: B:110:0x0269  */
    /* JADX WARN: Code duplicated, block: B:113:0x0284  */
    /* JADX WARN: Code duplicated, block: B:114:0x028b  */
    /* JADX WARN: Code duplicated, block: B:118:0x029b  */
    /* JADX WARN: Code duplicated, block: B:120:0x029f  */
    /* JADX WARN: Code duplicated, block: B:127:0x02c7 A[PHI: r0 r1 r3 r4 r18 r24
      0x02c7: PHI (r0v78 int) = (r0v72 int), (r0v122 int) binds: [B:119:0x029d, B:124:0x02c2] A[DONT_GENERATE, DONT_INLINE]
      0x02c7: PHI (r1v17 java.lang.String) = (r1v13 java.lang.String), (r1v26 java.lang.String) binds: [B:119:0x029d, B:124:0x02c2] A[DONT_GENERATE, DONT_INLINE]
      0x02c7: PHI (r3v7 com.crazymaple.reelshort.common.bean.BookChapterEntity) = 
      (r3v4 com.crazymaple.reelshort.common.bean.BookChapterEntity)
      (r3v19 com.crazymaple.reelshort.common.bean.BookChapterEntity)
     binds: [B:119:0x029d, B:124:0x02c2] A[DONT_GENERATE, DONT_INLINE]
      0x02c7: PHI (r4v8 com.newleaf.app.android.victor.base.BaseResp) = (r4v5 com.newleaf.app.android.victor.base.BaseResp), (r4v16 com.newleaf.app.android.victor.base.BaseResp) binds: [B:119:0x029d, B:124:0x02c2] A[DONT_GENERATE, DONT_INLINE]
      0x02c7: PHI (r18v5 long) = (r18v3 long), (r18v6 long) binds: [B:119:0x029d, B:124:0x02c2] A[DONT_GENERATE, DONT_INLINE]
      0x02c7: PHI (r24v3 int) = (r13v0 int), (r24v4 int) binds: [B:119:0x029d, B:124:0x02c2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:129:0x02d1  */
    /* JADX WARN: Code duplicated, block: B:131:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:134:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:137:0x0311  */
    /* JADX WARN: Code duplicated, block: B:140:0x0333  */
    /* JADX WARN: Code duplicated, block: B:143:0x033f  */
    /* JADX WARN: Code duplicated, block: B:148:0x0369  */
    /* JADX WARN: Code duplicated, block: B:152:0x037d  */
    /* JADX WARN: Code duplicated, block: B:167:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:170:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:172:0x03ef  */
    /* JADX WARN: Code duplicated, block: B:174:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:176:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:177:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:180:0x0406  */
    /* JADX WARN: Code duplicated, block: B:183:0x0417  */
    /* JADX WARN: Code duplicated, block: B:185:0x041b  */
    /* JADX WARN: Code duplicated, block: B:187:0x041f  */
    /* JADX WARN: Code duplicated, block: B:188:0x0430  */
    /* JADX WARN: Code duplicated, block: B:190:0x043c  */
    /* JADX WARN: Code duplicated, block: B:194:0x044f  */
    /* JADX WARN: Code duplicated, block: B:199:0x0464  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:200:0x0469  */
    /* JADX WARN: Code duplicated, block: B:203:0x0474  */
    /* JADX WARN: Code duplicated, block: B:212:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:213:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:217:0x04e8  */
    /* JADX WARN: Code duplicated, block: B:219:0x04f2 A[PHI: r1 r8 r9 r10 r13
      0x04f2: PHI (r1v28 java.util.List) = (r1v22 java.util.List), (r1v22 java.util.List), (r1v31 java.util.List) binds: [B:182:0x0415, B:208:0x0492, B:218:0x04ed] A[DONT_GENERATE, DONT_INLINE]
      0x04f2: PHI (r8v22 int) = (r8v20 int), (r8v20 int), (r8v24 int) binds: [B:182:0x0415, B:208:0x0492, B:218:0x04ed] A[DONT_GENERATE, DONT_INLINE]
      0x04f2: PHI (r9v12 com.crazymaple.reelshort.common.bean.BookChapterEntity) = 
      (r9v11 com.crazymaple.reelshort.common.bean.BookChapterEntity)
      (r9v11 com.crazymaple.reelshort.common.bean.BookChapterEntity)
      (r9v13 com.crazymaple.reelshort.common.bean.BookChapterEntity)
     binds: [B:182:0x0415, B:208:0x0492, B:218:0x04ed] A[DONT_GENERATE, DONT_INLINE]
      0x04f2: PHI (r10v14 com.newleaf.app.android.victor.base.BaseResp) = 
      (r10v11 com.newleaf.app.android.victor.base.BaseResp)
      (r10v11 com.newleaf.app.android.victor.base.BaseResp)
      (r10v15 com.newleaf.app.android.victor.base.BaseResp)
     binds: [B:182:0x0415, B:208:0x0492, B:218:0x04ed] A[DONT_GENERATE, DONT_INLINE]
      0x04f2: PHI (r13v3 java.lang.String) = (r13v2 java.lang.String), (r13v2 java.lang.String), (r13v4 java.lang.String) binds: [B:182:0x0415, B:208:0x0492, B:218:0x04ed] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:221:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:225:0x050a  */
    /* JADX WARN: Code duplicated, block: B:226:0x050f  */
    /* JADX WARN: Code duplicated, block: B:232:0x0562  */
    /* JADX WARN: Code duplicated, block: B:234:0x056b  */
    /* JADX WARN: Code duplicated, block: B:236:0x0574  */
    /* JADX WARN: Code duplicated, block: B:246:0x034b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x0339 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x0216  */
    /* JADX WARN: Code duplicated, block: B:93:0x0226  */
    /* JADX WARN: Code duplicated, block: B:99:0x0240  */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02b8, code lost:
    
        if (r2 == r7) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x055c, code lost:
    
        if (defpackage.ki1.S(r6, r18, r33) == r7) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01da, code lost:
    
        if (defpackage.ki1.S(r8, r10, r33) == r7) goto L229;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0206, code lost:
    
        if (defpackage.ki1.S(r6, r8, r33) == r7) goto L229;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r34) throws com.newleaf.app.android.victor.net.exception.ErrException, java.io.IOException {
        /*
            Method dump skipped, instruction units count: 1460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.crazymaple.reelshort.novel.read.activity.NovelViewModel$getChapterContentNet$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
