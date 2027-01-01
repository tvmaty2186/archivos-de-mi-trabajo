package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import android.text.TextUtils;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.RankingPageFilterTag;
import com.newleaf.app.android.victor.hall.bean.RankingPageResponse;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.gx8;
import defpackage.ip2;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mr6;
import defpackage.od8;
import defpackage.sa2;
import defpackage.up2;
import defpackage.ws1;
import java.util.ArrayList;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverFilterRankingViewModel$getFirstNetData$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverFilterRankingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverFilterRankingViewModel$getFirstNetData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $resp$inlined;
    final /* synthetic */ RefreshScene $scene$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverFilterRankingViewModel$getFirstNetData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, d dVar, BaseResp baseResp, RefreshScene refreshScene) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$resp$inlined = baseResp;
        this.$scene$inlined = refreshScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverFilterRankingViewModel$getFirstNetData$2$invokeSuspend$$inlined$runOnMain$1 discoverFilterRankingViewModel$getFirstNetData$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverFilterRankingViewModel$getFirstNetData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$resp$inlined, this.$scene$inlined);
        discoverFilterRankingViewModel$getFirstNetData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverFilterRankingViewModel$getFirstNetData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverFilterRankingViewModel$getFirstNetData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:78:0x014f  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ErrException {
        e eVar;
        mr6 mr6Var;
        int type;
        HallChannelDetail hallChannelDetail;
        m55.getCOROUTINE_SUSPENDED();
        Object obj2 = null;
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        d dVar = this.this$0;
        dVar.l = false;
        dVar.m = false;
        HallResponse hallResponse = (HallResponse) this.$resp$inlined.data;
        e eVar2 = dVar.f2027i;
        String str = eVar2 != null ? eVar2.f2028h : null;
        ArrayList<HallChannelDetail> tabList = hallResponse.getTabList();
        if (tabList != null) {
            int size = tabList.size();
            int i2 = 0;
            do {
                if (i2 >= size) {
                    hallChannelDetail = null;
                    break;
                }
                hallChannelDetail = tabList.get(i2);
                i2++;
            } while (hallChannelDetail.is_current() != 1);
        }
        d dVar2 = this.this$0;
        RefreshScene refreshScene = this.$scene$inlined;
        if (refreshScene == null) {
            refreshScene = RefreshScene.OTHER;
        }
        ArrayList<HallBookShelf> lists = hallResponse.getLists();
        dVar2.getClass();
        if (lists != null && (!lists.isEmpty())) {
            com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar = ip2.a;
            com.newleaf.app.android.victor.hall.discover.viewmodel.a.n(sa2.e(refreshScene));
        }
        if ((this.$scene$inlined != RefreshScene.SWITCH_TAB || !TextUtils.equals(str, hallResponse.getTabMd5())) && (eVar = this.this$0.f2027i) != null && (mr6Var = eVar.u) != null) {
            List<String> searchKeywordList = hallResponse.getSearchKeywordList();
            if (searchKeywordList == null) {
                searchKeywordList = new ArrayList<>();
            }
            mr6Var.setValue(searchKeywordList);
        }
        e eVar3 = this.this$0.f2027i;
        if (eVar3 != null) {
            Boxing.boxBoolean(eVar3.k(hallResponse));
        }
        d dVar3 = this.this$0;
        e eVar4 = dVar3.f2027i;
        if (!(eVar4 != null ? eVar4.r(hallResponse, new up2(dVar3, this.$scene$inlined, 0)) : false)) {
            f fVar = this.this$0.j;
            if (!(fVar != null ? fVar.o(hallResponse.getTabList(), new up2(this.this$0, this.$scene$inlined, 1)) : false)) {
                ArrayList<HallBookShelf> lists2 = hallResponse.getLists();
                HallBookShelf hallBookShelf = lists2 != null ? (HallBookShelf) CollectionsKt.firstOrNull(lists2) : null;
                if ((hallBookShelf != null ? hallBookShelf.getRankInfo() : null) == null || hallBookShelf.rankingItems().isEmpty()) {
                    gx8.f(4, "-5", "data is empty");
                    return null;
                }
                ExecutorService executorService = od8.a;
                PvPage pvPage = PvPage.Discover;
                d dVar4 = this.this$0;
                od8.c(pvPage, dVar4.g, dVar4.o());
                RankingPageResponse rankingPageResponseK = this.this$0.k(hallBookShelf, hallResponse.getShow_session_id());
                RefreshScene refreshScene2 = this.$scene$inlined;
                if (refreshScene2 == RefreshScene.DROP_DOWN || refreshScene2 == RefreshScene.CLICK_TAB) {
                    this.this$0.o.clear();
                }
                this.this$0.v = hallBookShelf.getBs_id();
                d dVar5 = this.this$0;
                List<RankingPageFilterTag> time_filter = rankingPageResponseK.getTime_filter();
                if (time_filter != null) {
                    for (Object obj3 : time_filter) {
                        if (((RankingPageFilterTag) obj3).isCurrent()) {
                            obj2 = obj3;
                            break;
                        }
                    }
                    RankingPageFilterTag rankingPageFilterTag = (RankingPageFilterTag) obj2;
                    if (rankingPageFilterTag != null) {
                        type = rankingPageFilterTag.getType();
                    } else {
                        type = -1;
                    }
                } else {
                    type = -1;
                }
                dVar5.x = type;
                this.this$0.A = hallResponse.getShow_session_id();
                this.this$0.t.postValue(rankingPageResponseK);
                this.this$0.p(UIStatus.STATE_HIDE_LOADING, this.$scene$inlined);
            }
        }
        return Unit.a;
    }
}
