package com.crazymaple.reelshort.novel.read.activity;

import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.newleaf.app.android.victor.R;
import defpackage.j2b;
import defpackage.m55;
import defpackage.rea;
import defpackage.t97;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.novel.read.activity.NovelViewModel$checkChapterOfflineChange$2", f = "NovelViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class NovelViewModel$checkChapterOfflineChange$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BookChapterEntity $chapterEntity;
    final /* synthetic */ Function0<Unit> $onError;
    final /* synthetic */ Function1<BookChapterEntity, Unit> $onSuccess;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public NovelViewModel$checkChapterOfflineChange$2(c cVar, BookChapterEntity bookChapterEntity, Function0<Unit> function0, Function1<? super BookChapterEntity, Unit> function1, Continuation<? super NovelViewModel$checkChapterOfflineChange$2> continuation) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$chapterEntity = bookChapterEntity;
        this.$onError = function0;
        this.$onSuccess = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NovelViewModel$checkChapterOfflineChange$2(this.this$0, this.$chapterEntity, this.$onError, this.$onSuccess, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NovelViewModel$checkChapterOfflineChange$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        rea.g(R.string.content_refresh_toast);
        this.this$0.O(this.$chapterEntity);
        this.this$0.r().setValue(Boxing.boxBoolean(true));
        c.R(this.this$0, this.$chapterEntity.getBook_id(), "", false, true, true, null, null, null, new t97(3, this.$onSuccess, this.this$0), this.$onError, 1248);
        return Unit.a;
    }
}
