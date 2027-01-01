package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.ArrayList;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getSeriesShelfPage$2$invokeSuspend$$inlined$runOnMain$2", f = "DiscoverContentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverContentViewModel$getSeriesShelfPage$2$invokeSuspend$$inlined$runOnMain$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallResponse $data$inlined;
    final /* synthetic */ ArrayList $newList$inlined;
    final /* synthetic */ int $nextPage$inlined;
    final /* synthetic */ long $requestVersion$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverContentViewModel$getSeriesShelfPage$2$invokeSuspend$$inlined$runOnMain$2(Continuation continuation, long j, c cVar, HallResponse hallResponse, int i2, ArrayList arrayList) {
        super(2, continuation);
        this.$requestVersion$inlined = j;
        this.this$0 = cVar;
        this.$data$inlined = hallResponse;
        this.$nextPage$inlined = i2;
        this.$newList$inlined = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverContentViewModel$getSeriesShelfPage$2$invokeSuspend$$inlined$runOnMain$2 discoverContentViewModel$getSeriesShelfPage$2$invokeSuspend$$inlined$runOnMain$2 = new DiscoverContentViewModel$getSeriesShelfPage$2$invokeSuspend$$inlined$runOnMain$2(continuation, this.$requestVersion$inlined, this.this$0, this.$data$inlined, this.$nextPage$inlined, this.$newList$inlined);
        discoverContentViewModel$getSeriesShelfPage$2$invokeSuspend$$inlined$runOnMain$2.L$0 = obj;
        return discoverContentViewModel$getSeriesShelfPage$2$invokeSuspend$$inlined$runOnMain$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverContentViewModel$getSeriesShelfPage$2$invokeSuspend$$inlined$runOnMain$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        long j = this.$requestVersion$inlined;
        c cVar = this.this$0;
        if (j == cVar.V) {
            cVar.W = false;
            this.$data$inlined.setPage(this.$nextPage$inlined);
            c cVar2 = this.this$0;
            HallResponse hallResponse = this.$data$inlined;
            cVar2.T = hallResponse;
            int i2 = cVar2.U;
            ArrayList<HallBookShelf> lists = hallResponse.getLists();
            cVar2.U = i2 + (lists != null ? lists.size() : 0);
            ArrayList arrayList = this.$newList$inlined;
            if (arrayList != null && !arrayList.isEmpty()) {
                this.this$0.f2035i.addAll(this.$newList$inlined);
            }
            if (this.$data$inlined.getShelfIsFinished() == 1) {
                ObservableArrayList observableArrayList = this.this$0.f2035i;
                com.newleaf.app.android.victor.hall.discover.viewmodel.c.l(CollectionsKt.W(observableArrayList), observableArrayList);
            }
            this.this$0.r.setValue(Boxing.boxBoolean(this.$data$inlined.getShelfIsFinished() != 1));
        }
        return Unit.a;
    }
}
