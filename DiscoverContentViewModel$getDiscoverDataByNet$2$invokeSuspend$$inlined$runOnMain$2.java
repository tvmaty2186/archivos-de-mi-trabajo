package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.s;
import defpackage.ss2;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$2", f = "DiscoverContentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverContentViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallResponse $data$inlined;
    final /* synthetic */ boolean $enableLoadMore$inlined;
    final /* synthetic */ int $newGridShelfUIStyle$inlined;
    final /* synthetic */ ArrayList $newList$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverContentViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$2(Continuation continuation, c cVar, HallResponse hallResponse, int i2, boolean z, ArrayList arrayList) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$data$inlined = hallResponse;
        this.$newGridShelfUIStyle$inlined = i2;
        this.$enableLoadMore$inlined = z;
        this.$newList$inlined = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverContentViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$2 discoverContentViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$2 = new DiscoverContentViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$2(continuation, this.this$0, this.$data$inlined, this.$newGridShelfUIStyle$inlined, this.$enableLoadMore$inlined, this.$newList$inlined);
        discoverContentViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$2.L$0 = obj;
        return discoverContentViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverContentViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ws1 ws1Var = (ws1) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        c cVar = this.this$0;
        HallResponse hallResponse = this.$data$inlined;
        cVar.C = hallResponse;
        if (!Boxing.boxBoolean(hallResponse.getShelfPageSize() != null).booleanValue()) {
            hallResponse = null;
        }
        cVar.T = hallResponse;
        c cVar2 = this.this$0;
        ArrayList<HallBookShelf> lists = this.$data$inlined.getLists();
        cVar2.U = lists != null ? lists.size() : 0;
        this.this$0.X = false;
        ((ThreadPoolExecutor) ss2.a.getValue()).execute(new s(14));
        this.this$0.b.setValue(Boxing.boxInt(2));
        c cVar3 = this.this$0;
        int i2 = this.$newGridShelfUIStyle$inlined;
        cVar3.v = i2;
        cVar3.D.setValue(Boxing.boxInt(i2));
        ki1.C(ws1Var, null, null, new DiscoverContentViewModel$getDiscoverDataByNet$2$2$2(this.this$0, null), 3);
        this.this$0.r.setValue(Boxing.boxBoolean(this.$enableLoadMore$inlined));
        this.this$0.E.setValue(CollectionsKt.firstOrNull(this.$newList$inlined));
        this.this$0.f2035i.setNewData(this.$newList$inlined);
        return Unit.a;
    }
}
