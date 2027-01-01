package com.newleaf.app.android.victor.hall.discover;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.ev2;
import defpackage.ho2;
import defpackage.j2b;
import defpackage.m55;
import defpackage.od8;
import defpackage.ws1;
import defpackage.xd0;
import defpackage.yz0;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.DiscoverWatchHistoryViewHolderV2$collectBookPv$1", f = "DiscoverWatchHistoryViewHolderV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class DiscoverWatchHistoryViewHolderV2$collectBookPv$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ ho2 $adt;
    final /* synthetic */ HallBookBean $item;
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ ev2 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverWatchHistoryViewHolderV2$collectBookPv$1(ev2 ev2Var, int i2, HallBookBean hallBookBean, ho2 ho2Var, Continuation<? super DiscoverWatchHistoryViewHolderV2$collectBookPv$1> continuation) {
        super(2, continuation);
        this.this$0 = ev2Var;
        this.$position = i2;
        this.$item = hallBookBean;
        this.$adt = ho2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverWatchHistoryViewHolderV2$collectBookPv$1(this.this$0, this.$position, this.$item, this.$adt, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverWatchHistoryViewHolderV2$collectBookPv$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        try {
            com.newleaf.app.android.victor.hall.discover.viewmodel.c cVar = this.this$0.b;
            int i2 = cVar.n;
            String strS = cVar.s();
            ExecutorService executorService = od8.a;
            od8.b(PvPage.Discover, i2, strS, this.this$0.getMLifecycleOwner(), new xd0(this.$position, this.$item, this.$adt, i2, this.this$0, strS, 1), 16);
        } catch (Exception e) {
            yz0.p("DiscoverWatchHistoryViewHolderV2  collectPv Exception=", e);
        }
        return Unit.a;
    }
}
