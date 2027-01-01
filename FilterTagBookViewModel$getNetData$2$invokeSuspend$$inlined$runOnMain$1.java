package com.newleaf.app.android.victor.hall.tag;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.ItemPageList;
import defpackage.j2b;
import defpackage.m55;
import defpackage.o57;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.tag.FilterTagBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1", f = "FilterTagBookViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class FilterTagBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh$inlined;
    final /* synthetic */ BaseResp $ret$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterTagBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, boolean z, a aVar, BaseResp baseResp) {
        super(2, continuation);
        this.$isRefresh$inlined = z;
        this.this$0 = aVar;
        this.$ret$inlined = baseResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FilterTagBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 filterTagBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 = new FilterTagBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$isRefresh$inlined, this.this$0, this.$ret$inlined);
        filterTagBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return filterTagBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((FilterTagBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        b.b(obj);
        boolean z = this.$isRefresh$inlined;
        a aVar = this.this$0;
        if (z) {
            T t = this.$ret$inlined.data;
            t.getClass();
            ((ItemPageList) t).getTagId();
            aVar.getClass();
            a aVar2 = this.this$0;
            aVar2.s = 1;
            ObservableArrayList observableArrayList = aVar2.f2078i;
            T t2 = this.$ret$inlined.data;
            t2.getClass();
            observableArrayList.setNewData(((ItemPageList) t2).getBooks());
            a aVar3 = this.this$0;
            T t3 = this.$ret$inlined.data;
            t3.getClass();
            aVar3.t = ((ItemPageList) t3).getShow_session_id();
        } else {
            aVar.s++;
            ObservableArrayList observableArrayList2 = aVar.f2078i;
            T t4 = this.$ret$inlined.data;
            t4.getClass();
            List<HallBookBean> books = ((ItemPageList) t4).getBooks();
            books.getClass();
            Boxing.boxBoolean(observableArrayList2.addAll(books));
        }
        if (this.this$0.f2078i.isEmpty() && this.$isRefresh$inlined) {
            this.this$0.g.setValue(UIStatus.STATE_EMPTY_DATA);
        } else {
            this.this$0.g.setValue(UIStatus.STATE_HIDE_LOADING);
        }
        T t5 = this.$ret$inlined.data;
        t5.getClass();
        int iIsFinished = ((ItemPageList) t5).isFinished();
        a aVar4 = this.this$0;
        if (iIsFinished == 1) {
            if (!(CollectionsKt.V(aVar4.f2078i) instanceof o57)) {
                this.this$0.f2078i.add(new o57(null, 3));
            }
            this.this$0.f2077h.setValue(UIStatus.STATE_CLOSE_LOADMORE);
        } else {
            aVar4.f2077h.setValue(UIStatus.STATE_ENABLE_LOADMORE);
        }
        this.this$0.w = false;
        return Unit.a;
    }
}
