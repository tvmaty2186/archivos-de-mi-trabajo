package com.newleaf.app.android.victor.interackPlayer.viewmodel;

import com.newleaf.app.android.victor.manager.q;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import defpackage.zy5;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.interackPlayer.viewmodel.InteractViewModel$loadDetailAndCatalogue$2$invokeSuspend$lambda$0$$inlined$runOnMain$1", f = "InteractViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class InteractViewModel$loadDetailAndCatalogue$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $bookId$inlined;
    final /* synthetic */ List $it$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractViewModel$loadDetailAndCatalogue$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(Continuation continuation, String str, List list, a aVar) {
        super(2, continuation);
        this.$bookId$inlined = str;
        this.$it$inlined = list;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        InteractViewModel$loadDetailAndCatalogue$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 interactViewModel$loadDetailAndCatalogue$2$invokeSuspend$lambda$0$$inlined$runOnMain$1 = new InteractViewModel$loadDetailAndCatalogue$2$invokeSuspend$lambda$0$$inlined$runOnMain$1(continuation, this.$bookId$inlined, this.$it$inlined, this.this$0);
        interactViewModel$loadDetailAndCatalogue$2$invokeSuspend$lambda$0$$inlined$runOnMain$1.L$0 = obj;
        return interactViewModel$loadDetailAndCatalogue$2$invokeSuspend$lambda$0$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((InteractViewModel$loadDetailAndCatalogue$2$invokeSuspend$lambda$0$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        zy5 zy5Var = zy5.a;
        zy5.a.f("reelshort", "updateCanStatisticsCheck, bookId==>" + this.$bookId$inlined + ", list==>" + this.$it$inlined);
        Lazy lazy = q.a;
        q.s(this.$it$inlined);
        this.this$0.f0.setValue(Boxing.boxBoolean(true));
        return Unit.a;
    }
}
