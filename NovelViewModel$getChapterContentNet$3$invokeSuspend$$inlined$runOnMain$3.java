package com.crazymaple.reelshort.novel.read.activity;

import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.novel.read.activity.NovelViewModel$getChapterContentNet$3$invokeSuspend$$inlined$runOnMain$3", f = "NovelViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class NovelViewModel$getChapterContentNet$3$invokeSuspend$$inlined$runOnMain$3 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BookChapterEntity $chapterEntity$inlined;
    final /* synthetic */ int $generation$inlined;
    final /* synthetic */ Function1 $onSuccess$inlined;
    final /* synthetic */ String $uid$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelViewModel$getChapterContentNet$3$invokeSuspend$$inlined$runOnMain$3(Continuation continuation, int i2, c cVar, String str, BookChapterEntity bookChapterEntity, Function1 function1) {
        super(2, continuation);
        this.$generation$inlined = i2;
        this.this$0 = cVar;
        this.$uid$inlined = str;
        this.$chapterEntity$inlined = bookChapterEntity;
        this.$onSuccess$inlined = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NovelViewModel$getChapterContentNet$3$invokeSuspend$$inlined$runOnMain$3 novelViewModel$getChapterContentNet$3$invokeSuspend$$inlined$runOnMain$3 = new NovelViewModel$getChapterContentNet$3$invokeSuspend$$inlined$runOnMain$3(continuation, this.$generation$inlined, this.this$0, this.$uid$inlined, this.$chapterEntity$inlined, this.$onSuccess$inlined);
        novelViewModel$getChapterContentNet$3$invokeSuspend$$inlined$runOnMain$3.L$0 = obj;
        return novelViewModel$getChapterContentNet$3$invokeSuspend$$inlined$runOnMain$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NovelViewModel$getChapterContentNet$3$invokeSuspend$$inlined$runOnMain$3) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (this.$generation$inlined == this.this$0.m0 && Intrinsics.b(this.$uid$inlined, xxa.a.A())) {
            Object value = this.this$0.e0.getValue();
            value.getClass();
            if (!((Boolean) ((Pair) value).getFirst()).booleanValue()) {
                this.this$0.e0.setValue(new Pair(Boxing.boxBoolean(false), Boxing.boxInt(this.$chapterEntity$inlined.is_auto())));
            }
            Function1 function1 = this.$onSuccess$inlined;
            if (function1 != null) {
                function1.invoke(this.$chapterEntity$inlined);
            }
        }
        return Unit.a;
    }
}
