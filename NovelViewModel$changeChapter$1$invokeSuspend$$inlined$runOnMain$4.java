package com.crazymaple.reelshort.novel.read.activity;

import defpackage.j2b;
import defpackage.jh1;
import defpackage.m55;
import defpackage.va7;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.novel.read.activity.NovelViewModel$changeChapter$1$invokeSuspend$$inlined$runOnMain$4", f = "NovelViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class NovelViewModel$changeChapter$1$invokeSuspend$$inlined$runOnMain$4 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $chapterId$inlined;
    final /* synthetic */ Function0 $onError$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelViewModel$changeChapter$1$invokeSuspend$$inlined$runOnMain$4(Continuation continuation, c cVar, String str, Function0 function0) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$chapterId$inlined = str;
        this.$onError$inlined = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NovelViewModel$changeChapter$1$invokeSuspend$$inlined$runOnMain$4 novelViewModel$changeChapter$1$invokeSuspend$$inlined$runOnMain$4 = new NovelViewModel$changeChapter$1$invokeSuspend$$inlined$runOnMain$4(continuation, this.this$0, this.$chapterId$inlined, this.$onError$inlined);
        novelViewModel$changeChapter$1$invokeSuspend$$inlined$runOnMain$4.L$0 = obj;
        return novelViewModel$changeChapter$1$invokeSuspend$$inlined$runOnMain$4;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NovelViewModel$changeChapter$1$invokeSuspend$$inlined$runOnMain$4) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        c cVar = this.this$0;
        c.R(cVar, cVar.S(), this.$chapterId$inlined, false, true, true, null, null, null, new va7(this.this$0, 0), new jh1(1, this.$onError$inlined), 1248);
        return Unit.a;
    }
}
