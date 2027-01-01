package com.crazymaple.reelshort.common.catalogmanager;

import com.crazymaple.reelshort.common.bean.BookCatalog;
import com.crazymaple.reelshort.common.bean.BookInfoEntity;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.common.catalogmanager.NovelCatalogManagerImpl$getCatalogByNet$2", f = "NovelCatalogManagerImpl.kt", i = {1, 1}, l = {140, 285}, m = "invokeSuspend", n = {"resp", "$i$f$runOnMain"}, nl = {146, 288}, s = {"L$0", "I$0"}, v = 2)
final class NovelCatalogManagerImpl$getCatalogByNet$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId;
    final /* synthetic */ String $chapterId;
    final /* synthetic */ Integer $pageIndex;
    final /* synthetic */ Integer $pageSize;
    final /* synthetic */ Function2<BookInfoEntity, List<BookCatalog>, Unit> $successCallback;
    int I$0;
    Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NovelCatalogManagerImpl$getCatalogByNet$2(String str, String str2, Integer num, Integer num2, b bVar, Function2<? super BookInfoEntity, ? super List<BookCatalog>, Unit> function2, Continuation<? super NovelCatalogManagerImpl$getCatalogByNet$2> continuation) {
        super(2, continuation);
        this.$bookId = str;
        this.$chapterId = str2;
        this.$pageIndex = num;
        this.$pageSize = num2;
        this.this$0 = bVar;
        this.$successCallback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NovelCatalogManagerImpl$getCatalogByNet$2(this.$bookId, this.$chapterId, this.$pageIndex, this.$pageSize, this.this$0, this.$successCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NovelCatalogManagerImpl$getCatalogByNet$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x006e, code lost:
    
        if (defpackage.ki1.S(r1, r10, r18) == r6) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r5 = r18
            java.lang.Object r6 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r0 = r5.label
            r7 = 0
            r8 = 2
            r9 = 1
            if (r0 == 0) goto L25
            if (r0 == r9) goto L1f
            if (r0 != r8) goto L19
            java.lang.Object r0 = r5.L$0
            com.newleaf.app.android.victor.base.BaseResp r0 = (com.newleaf.app.android.victor.base.BaseResp) r0
            kotlin.b.b(r19)
            goto L71
        L19:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            return r7
        L1f:
            kotlin.b.b(r19)
            r0 = r19
            goto L3d
        L25:
            kotlin.b.b(r19)
            if8 r0 = defpackage.qp.a()
            java.lang.String r1 = r5.$bookId
            java.lang.String r2 = r5.$chapterId
            java.lang.Integer r3 = r5.$pageIndex
            java.lang.Integer r4 = r5.$pageSize
            r5.label = r9
            java.lang.Object r0 = r0.j(r1, r2, r3, r4, r5)
            if (r0 != r6) goto L3d
            goto L70
        L3d:
            r16 = r0
            com.newleaf.app.android.victor.base.BaseResp r16 = (com.newleaf.app.android.victor.base.BaseResp) r16
            if (r16 == 0) goto L74
            boolean r0 = r16.isResponceOk()
            if (r0 != r9) goto L74
            com.crazymaple.reelshort.common.catalogmanager.b r12 = r5.this$0
            java.lang.String r13 = r5.$bookId
            java.lang.String r14 = r5.$chapterId
            java.lang.Integer r15 = r5.$pageIndex
            kotlin.jvm.functions.Function2<com.crazymaple.reelshort.common.bean.BookInfoEntity, java.util.List<com.crazymaple.reelshort.common.bean.BookCatalog>, kotlin.Unit> r0 = r5.$successCallback
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.crazymaple.reelshort.common.catalogmanager.NovelCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1 r10 = new com.crazymaple.reelshort.common.catalogmanager.NovelCatalogManagerImpl$getCatalogByNet$2$invokeSuspend$$inlined$runOnMain$1
            r11 = 0
            r17 = r0
            r10.<init>(r11, r12, r13, r14, r15, r16, r17)
            java.lang.Object r0 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r16)
            r5.L$0 = r0
            r0 = 0
            r5.I$0 = r0
            r5.label = r8
            java.lang.Object r0 = defpackage.ki1.S(r1, r10, r5)
            if (r0 != r6) goto L71
        L70:
            return r6
        L71:
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        L74:
            java.lang.String r0 = "获取目录失败"
            defpackage.my5.h(r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.crazymaple.reelshort.common.catalogmanager.NovelCatalogManagerImpl$getCatalogByNet$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
