package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import defpackage.b46;
import defpackage.ip2;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.ws1;
import defpackage.yg4;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverCategoryViewModel$dealCacheData$1", f = "DiscoverCategoryViewModel.kt", i = {0, 0, 0}, l = {532}, m = "invokeSuspend", n = {"shelfInfo", "newList", "$i$f$runOnMain"}, nl = {535}, s = {"L$0", "L$1", "I$0"}, v = 2)
final class DiscoverCategoryViewModel$dealCacheData$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallResponse $data;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverCategoryViewModel$dealCacheData$1(HallResponse hallResponse, a aVar, Continuation<? super DiscoverCategoryViewModel$dealCacheData$1> continuation) {
        super(2, continuation);
        this.$data = hallResponse;
        this.this$0 = aVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DiscoverCategoryViewModel$dealCacheData$1(this.$data, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverCategoryViewModel$dealCacheData$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            ArrayList<HallBookShelf> lists = this.$data.getLists();
            HallBookShelf hallBookShelf = lists != null ? (HallBookShelf) CollectionsKt.firstOrNull(lists) : null;
            com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar = ip2.a;
            ArrayList arrayListQ = com.newleaf.app.android.victor.hall.discover.viewmodel.a.q(this.$data.getHall_id(), hallBookShelf);
            a aVar2 = this.this$0;
            HallResponse hallResponse = this.$data;
            pa2 pa2Var = ow2.a;
            yg4 yg4Var = b46.a;
            DiscoverCategoryViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1 discoverCategoryViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1 = new DiscoverCategoryViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1(null, arrayListQ, aVar2, hallResponse, hallBookShelf);
            this.L$0 = SpillingKt.nullOutSpilledVariable(hallBookShelf);
            this.L$1 = SpillingKt.nullOutSpilledVariable(arrayListQ);
            this.I$0 = 0;
            this.label = 1;
            if (ki1.S(yg4Var, discoverCategoryViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        return Unit.a;
    }
}
