package com.crazymaple.reelshort.common.catalogmanager;

import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rv;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Lcom/newleaf/app/android/victor/net/exception/ErrException;"}, k = 3, mv = {2, 3, 0}, xi = 48)
@DebugMetadata(c = "com.crazymaple.reelshort.common.catalogmanager.NovelCatalogManagerImpl$getCatalogByNet$1", f = "NovelCatalogManagerImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class NovelCatalogManagerImpl$getCatalogByNet$1 extends SuspendLambda implements Function2<ErrException, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Throwable, Unit> $errorCallback;
    final /* synthetic */ Integer $pageIndex;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NovelCatalogManagerImpl$getCatalogByNet$1(Function1<? super Throwable, Unit> function1, b bVar, Integer num, Continuation<? super NovelCatalogManagerImpl$getCatalogByNet$1> continuation) {
        super(2, continuation);
        this.$errorCallback = function1;
        this.this$0 = bVar;
        this.$pageIndex = num;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NovelCatalogManagerImpl$getCatalogByNet$1 novelCatalogManagerImpl$getCatalogByNet$1 = new NovelCatalogManagerImpl$getCatalogByNet$1(this.$errorCallback, this.this$0, this.$pageIndex, continuation);
        novelCatalogManagerImpl$getCatalogByNet$1.L$0 = obj;
        return novelCatalogManagerImpl$getCatalogByNet$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ErrException errException, Continuation<? super Unit> continuation) {
        return ((NovelCatalogManagerImpl$getCatalogByNet$1) create(errException, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ErrException errException = (ErrException) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        Function1<Throwable, Unit> function1 = this.$errorCallback;
        if (function1 != null) {
            function1.invoke(errException);
        }
        rv.C(this.this$0.c, "NovelCatalogManagerImpl getCatalogByNet error  pageIndex=" + this.$pageIndex + "  errorMsg=" + errException);
        return Unit.a;
    }
}
