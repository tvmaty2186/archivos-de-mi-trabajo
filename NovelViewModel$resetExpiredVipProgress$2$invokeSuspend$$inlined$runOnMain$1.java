package com.crazymaple.reelshort.novel.read.activity;

import defpackage.j2b;
import defpackage.m55;
import defpackage.va7;
import defpackage.w97;
import defpackage.ws1;
import defpackage.xxa;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.novel.read.activity.NovelViewModel$resetExpiredVipProgress$2$invokeSuspend$$inlined$runOnMain$1", f = "NovelViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class NovelViewModel$resetExpiredVipProgress$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId$inlined;
    final /* synthetic */ String $firstId$inlined;
    final /* synthetic */ int $generation$inlined;
    final /* synthetic */ String $uid$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NovelViewModel$resetExpiredVipProgress$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, int i2, c cVar, String str, String str2, String str3) {
        super(2, continuation);
        this.$generation$inlined = i2;
        this.this$0 = cVar;
        this.$uid$inlined = str;
        this.$firstId$inlined = str2;
        this.$bookId$inlined = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NovelViewModel$resetExpiredVipProgress$2$invokeSuspend$$inlined$runOnMain$1 novelViewModel$resetExpiredVipProgress$2$invokeSuspend$$inlined$runOnMain$1 = new NovelViewModel$resetExpiredVipProgress$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$generation$inlined, this.this$0, this.$uid$inlined, this.$firstId$inlined, this.$bookId$inlined);
        novelViewModel$resetExpiredVipProgress$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return novelViewModel$resetExpiredVipProgress$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((NovelViewModel$resetExpiredVipProgress$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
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
            c cVar = this.this$0;
            cVar.s0 = this.$firstId$inlined;
            com.crazymaple.reelshort.common.base.a.y(cVar, this.$bookId$inlined, false, null, null, 30);
            w97 w97Var = new w97(null, Boxing.boxInt(0), Boxing.boxInt(0), 1);
            c cVar2 = this.this$0;
            c.R(cVar2, this.$bookId$inlined, this.$firstId$inlined, false, false, false, null, null, w97Var, new va7(cVar2, 2), null, 636);
        }
        return Unit.a;
    }
}
