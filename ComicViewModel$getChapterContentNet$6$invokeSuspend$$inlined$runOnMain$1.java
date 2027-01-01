package com.crazymaple.reelshort.comic.read.activity;

import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.comic.read.activity.ComicViewModel$getChapterContentNet$6$invokeSuspend$$inlined$runOnMain$1", f = "ComicViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class ComicViewModel$getChapterContentNet$6$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BookChapterEntity $cacheChapterEntity$inlined;
    final /* synthetic */ Function1 $onSuccess$inlined;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ComicViewModel$getChapterContentNet$6$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, Function1 function1, BookChapterEntity bookChapterEntity) {
        super(2, continuation);
        this.$onSuccess$inlined = function1;
        this.$cacheChapterEntity$inlined = bookChapterEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ComicViewModel$getChapterContentNet$6$invokeSuspend$$inlined$runOnMain$1 comicViewModel$getChapterContentNet$6$invokeSuspend$$inlined$runOnMain$1 = new ComicViewModel$getChapterContentNet$6$invokeSuspend$$inlined$runOnMain$1(continuation, this.$onSuccess$inlined, this.$cacheChapterEntity$inlined);
        comicViewModel$getChapterContentNet$6$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return comicViewModel$getChapterContentNet$6$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((ComicViewModel$getChapterContentNet$6$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        Function1 function1 = this.$onSuccess$inlined;
        if (function1 != null) {
            function1.invoke(this.$cacheChapterEntity$inlined);
        }
        return Unit.a;
    }
}
