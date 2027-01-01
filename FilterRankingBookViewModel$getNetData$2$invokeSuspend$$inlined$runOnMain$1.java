package com.newleaf.app.android.victor.hall.ranking;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.ItemPageList;
import com.newleaf.app.android.victor.hall.bean.RankingPageResponse;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.ranking.FilterRankingBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1", f = "FilterRankingBookViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class FilterRankingBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh$inlined;
    final /* synthetic */ BaseResp $ret$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterRankingBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, boolean z, b bVar, BaseResp baseResp) {
        super(2, continuation);
        this.$isRefresh$inlined = z;
        this.this$0 = bVar;
        this.$ret$inlined = baseResp;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FilterRankingBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 filterRankingBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 = new FilterRankingBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$isRefresh$inlined, this.this$0, this.$ret$inlined);
        filterRankingBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return filterRankingBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((FilterRankingBookViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        boolean z = this.$isRefresh$inlined;
        b bVar = this.this$0;
        if (z) {
            bVar.f2063i = 1;
            RankingPageResponse rankingPageResponse = (RankingPageResponse) this.$ret$inlined.data;
            bVar.v = rankingPageResponse != null ? rankingPageResponse.getShow_session_id() : null;
            ObservableArrayList observableArrayList = this.this$0.g;
            T t = this.$ret$inlined.data;
            t.getClass();
            ItemPageList lists = ((RankingPageResponse) t).getLists();
            lists.getClass();
            observableArrayList.setNewData(lists.rankingItems());
        } else {
            bVar.f2063i++;
            ObservableArrayList observableArrayList2 = bVar.g;
            T t2 = this.$ret$inlined.data;
            t2.getClass();
            ItemPageList lists2 = ((RankingPageResponse) t2).getLists();
            lists2.getClass();
            Boxing.boxBoolean(observableArrayList2.addAll(lists2.rankingItems()));
        }
        if (this.this$0.g.isEmpty() && this.$isRefresh$inlined) {
            this.this$0.j.setValue(UIStatus.STATE_EMPTY_DATA);
        } else {
            this.this$0.j.setValue(UIStatus.STATE_HIDE_LOADING);
        }
        b bVar2 = this.this$0;
        T t3 = this.$ret$inlined.data;
        t3.getClass();
        ItemPageList lists3 = ((RankingPageResponse) t3).getLists();
        lists3.getClass();
        bVar2.j(lists3);
        this.this$0.y = false;
        return Unit.a;
    }
}
