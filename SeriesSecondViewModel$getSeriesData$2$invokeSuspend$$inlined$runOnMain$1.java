package com.newleaf.app.android.victor.hall.series.second;

import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.StaggeredPageList;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import defpackage.j2b;
import defpackage.m55;
import defpackage.o57;
import defpackage.od8;
import defpackage.ws1;
import java.util.List;
import java.util.concurrent.ExecutorService;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.series.second.SeriesSecondViewModel$getSeriesData$2$invokeSuspend$$inlined$runOnMain$1", f = "SeriesSecondViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class SeriesSecondViewModel$getSeriesData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ StaggeredPageList $data$inlined;
    final /* synthetic */ boolean $isRefresh$inlined;
    final /* synthetic */ List $newItems$inlined;
    final /* synthetic */ int $page$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesSecondViewModel$getSeriesData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, boolean z, c cVar, StaggeredPageList staggeredPageList, int i2, List list) {
        super(2, continuation);
        this.$isRefresh$inlined = z;
        this.this$0 = cVar;
        this.$data$inlined = staggeredPageList;
        this.$page$inlined = i2;
        this.$newItems$inlined = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SeriesSecondViewModel$getSeriesData$2$invokeSuspend$$inlined$runOnMain$1 seriesSecondViewModel$getSeriesData$2$invokeSuspend$$inlined$runOnMain$1 = new SeriesSecondViewModel$getSeriesData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$isRefresh$inlined, this.this$0, this.$data$inlined, this.$page$inlined, this.$newItems$inlined);
        seriesSecondViewModel$getSeriesData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return seriesSecondViewModel$getSeriesData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SeriesSecondViewModel$getSeriesData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (this.$isRefresh$inlined) {
            ExecutorService executorService = od8.a;
            od8.d(PvPage.WatchList, 0, 6);
            this.this$0.t.clear();
        }
        this.this$0.q = this.$data$inlined.getLastPlayListId();
        this.this$0.p = this.$data$inlined.getShowSessionId();
        this.this$0.n = this.$data$inlined.getBatchId();
        c cVar = this.this$0;
        cVar.u = this.$page$inlined;
        boolean z = this.$isRefresh$inlined;
        ObservableArrayList observableArrayList = cVar.g;
        if (z) {
            observableArrayList.setNewData(this.$newItems$inlined);
        } else {
            Boxing.boxBoolean(observableArrayList.addAll(this.$newItems$inlined));
        }
        c cVar2 = this.this$0;
        cVar2.f2072h.setValue((cVar2.g.isEmpty() && this.$isRefresh$inlined) ? UIStatus.STATE_EMPTY_DATA : UIStatus.STATE_HIDE_LOADING);
        int iIsFinished = this.$data$inlined.isFinished();
        c cVar3 = this.this$0;
        if (iIsFinished == 1) {
            ObservableArrayList observableArrayList2 = cVar3.g;
            if (!observableArrayList2.isEmpty() && !(CollectionsKt.W(observableArrayList2) instanceof o57)) {
                observableArrayList2.add(new o57(null, 3));
            }
            cVar3.o = false;
            cVar3.f2073i.setValue(UIStatus.STATE_CLOSE_LOADMORE);
        } else {
            cVar3.o = true;
            cVar3.f2073i.setValue(UIStatus.STATE_ENABLE_LOADMORE);
        }
        this.this$0.v = false;
        return Unit.a;
    }
}
