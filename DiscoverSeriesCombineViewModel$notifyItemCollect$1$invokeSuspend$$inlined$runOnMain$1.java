package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverSeriesCombineViewModel$notifyItemCollect$1$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverSeriesCombineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverSeriesCombineViewModel$notifyItemCollect$1$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ List $changedPositions$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ g this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverSeriesCombineViewModel$notifyItemCollect$1$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, List list, g gVar) {
        super(2, continuation);
        this.$changedPositions$inlined = list;
        this.this$0 = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverSeriesCombineViewModel$notifyItemCollect$1$invokeSuspend$$inlined$runOnMain$1 discoverSeriesCombineViewModel$notifyItemCollect$1$invokeSuspend$$inlined$runOnMain$1 = new DiscoverSeriesCombineViewModel$notifyItemCollect$1$invokeSuspend$$inlined$runOnMain$1(continuation, this.$changedPositions$inlined, this.this$0);
        discoverSeriesCombineViewModel$notifyItemCollect$1$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverSeriesCombineViewModel$notifyItemCollect$1$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverSeriesCombineViewModel$notifyItemCollect$1$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        Iterator it = this.$changedPositions$inlined.iterator();
        while (it.hasNext()) {
            this.this$0.f2035i.notifyChanged(((Number) it.next()).intValue());
        }
        return Unit.a;
    }
}
