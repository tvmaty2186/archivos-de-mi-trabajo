package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.ItemPageList;
import com.newleaf.app.android.victor.hall.bean.RankingPageResponse;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import defpackage.j2b;
import defpackage.m55;
import defpackage.o57;
import defpackage.ws1;
import java.util.LinkedHashMap;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFilterRankingViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverFilterRankingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverFilterRankingViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh$inlined;
    final /* synthetic */ BaseResp $ret$inlined;
    final /* synthetic */ RefreshScene $scene$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverFilterRankingViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, boolean z, RefreshScene refreshScene, d dVar) {
        super(2, continuation);
        this.$ret$inlined = baseResp;
        this.$isRefresh$inlined = z;
        this.$scene$inlined = refreshScene;
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverFilterRankingViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 discoverFilterRankingViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverFilterRankingViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$ret$inlined, this.$isRefresh$inlined, this.$scene$inlined, this.this$0);
        discoverFilterRankingViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverFilterRankingViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverFilterRankingViewModel$getNetData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ItemPageList lists;
        d dVar;
        d dVar2;
        LinkedHashMap linkedHashMap;
        ItemPageList lists2;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        RankingPageResponse rankingPageResponse = (RankingPageResponse) this.$ret$inlined.data;
        List<Object> listRankingItems = (rankingPageResponse == null || (lists2 = rankingPageResponse.getLists()) == null) ? null : lists2.rankingItems();
        if (listRankingItems == null || listRankingItems.isEmpty()) {
            if (this.this$0.n.isEmpty() && this.$isRefresh$inlined) {
                this.this$0.q.setValue(UIStatus.STATE_EMPTY_DATA);
            } else {
                this.this$0.q.setValue(UIStatus.STATE_HIDE_LOADING);
            }
            RankingPageResponse rankingPageResponse2 = (RankingPageResponse) this.$ret$inlined.data;
            if (rankingPageResponse2 != null && (lists = rankingPageResponse2.getLists()) != null && lists.isFinished() == 1) {
                if (!(CollectionsKt.V(this.this$0.n) instanceof o57)) {
                    this.this$0.n.add(new o57(null, 3));
                }
                this.this$0.s.setValue(UIStatus.STATE_CLOSE_LOADMORE);
            }
        } else {
            if (this.$isRefresh$inlined) {
                RefreshScene refreshScene = this.$scene$inlined;
                if ((refreshScene == RefreshScene.DROP_DOWN || refreshScene == RefreshScene.CLICK_TAB) && (dVar2 = (dVar = this.this$0).k) != null && (linkedHashMap = dVar2.o) != null) {
                }
                d dVar3 = this.this$0;
                dVar3.p = 1;
                RankingPageResponse rankingPageResponse3 = (RankingPageResponse) this.$ret$inlined.data;
                dVar3.A = rankingPageResponse3 != null ? rankingPageResponse3.getShow_session_id() : null;
                ObservableArrayList observableArrayList = this.this$0.n;
                T t = this.$ret$inlined.data;
                t.getClass();
                ItemPageList lists3 = ((RankingPageResponse) t).getLists();
                lists3.getClass();
                observableArrayList.setNewData(lists3.rankingItems());
            } else {
                d dVar4 = this.this$0;
                dVar4.p++;
                ObservableArrayList observableArrayList2 = dVar4.n;
                T t2 = this.$ret$inlined.data;
                t2.getClass();
                ItemPageList lists4 = ((RankingPageResponse) t2).getLists();
                lists4.getClass();
                Boxing.boxBoolean(observableArrayList2.addAll(lists4.rankingItems()));
            }
            if (this.this$0.n.isEmpty() && this.$isRefresh$inlined) {
                this.this$0.q.setValue(UIStatus.STATE_EMPTY_DATA);
            } else {
                this.this$0.q.setValue(UIStatus.STATE_HIDE_LOADING);
            }
            d dVar5 = this.this$0;
            T t3 = this.$ret$inlined.data;
            t3.getClass();
            ItemPageList lists5 = ((RankingPageResponse) t3).getLists();
            lists5.getClass();
            dVar5.j(lists5);
        }
        this.this$0.B = false;
        return Unit.a;
    }
}
