package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.StaggeredPageList;
import defpackage.cd1;
import defpackage.hr7;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ql4;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.List;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverSeriesCombineViewModel$loadMoreData$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverSeriesCombineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverSeriesCombineViewModel$loadMoreData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ StaggeredPageList $data$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ g this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverSeriesCombineViewModel$loadMoreData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, g gVar, StaggeredPageList staggeredPageList) {
        super(2, continuation);
        this.this$0 = gVar;
        this.$data$inlined = staggeredPageList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverSeriesCombineViewModel$loadMoreData$2$invokeSuspend$$inlined$runOnMain$1 discoverSeriesCombineViewModel$loadMoreData$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverSeriesCombineViewModel$loadMoreData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$data$inlined);
        discoverSeriesCombineViewModel$loadMoreData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverSeriesCombineViewModel$loadMoreData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverSeriesCombineViewModel$loadMoreData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List<HallBookBean> lists;
        int i2;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        g gVar = this.this$0;
        gVar.D = false;
        StaggeredPageList staggeredPageList = this.$data$inlined;
        gVar.F = staggeredPageList != null ? staggeredPageList.getBatchId() : 0;
        g gVar2 = this.this$0;
        StaggeredPageList staggeredPageList2 = this.$data$inlined;
        gVar2.H = staggeredPageList2 != null ? staggeredPageList2.getLastPlayListId() : null;
        g gVar3 = this.this$0;
        StaggeredPageList staggeredPageList3 = this.$data$inlined;
        gVar3.l = staggeredPageList3 != null ? staggeredPageList3.getShowSessionId() : null;
        this.this$0.y++;
        StaggeredPageList staggeredPageList4 = this.$data$inlined;
        if (staggeredPageList4 != null && (lists = staggeredPageList4.getLists()) != null && (!lists.isEmpty())) {
            Integer numBoxInt = Boxing.boxInt(this.this$0.E);
            Integer numBoxInt2 = Boxing.boxInt(this.this$0.G);
            String strValueOf = String.valueOf(this.this$0.n);
            String strS = this.this$0.s();
            ObservableArrayList observableArrayList = this.this$0.f2035i;
            if (observableArrayList == null || !observableArrayList.isEmpty()) {
                int size = observableArrayList.size();
                int i3 = 0;
                int i4 = 0;
                while (i4 < size) {
                    T t = observableArrayList.get(i4);
                    i4++;
                    if ((t instanceof hr7) && (i3 = i3 + 1) < 0) {
                        cd1.m();
                        throw null;
                    }
                }
                i2 = i3;
            } else {
                i2 = 0;
            }
            ArrayList arrayListM = ql4.M("discover", numBoxInt, numBoxInt2, strValueOf, strS, 0, i2, this.$data$inlined.getLists(), 32);
            if (!arrayListM.isEmpty()) {
                this.this$0.f2035i.addAll(arrayListM);
            }
        }
        StaggeredPageList staggeredPageList5 = this.$data$inlined;
        if (staggeredPageList5 == null || staggeredPageList5.isFinished() != 1) {
            this.this$0.r.setValue(Boxing.boxBoolean(true));
        } else {
            ObservableArrayList observableArrayList2 = this.this$0.f2035i;
            com.newleaf.app.android.victor.hall.discover.viewmodel.c.l(CollectionsKt.W(observableArrayList2), observableArrayList2);
            this.this$0.r.setValue(Boxing.boxBoolean(false));
        }
        return Unit.a;
    }
}
