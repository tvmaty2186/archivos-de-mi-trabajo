package com.newleaf.app.android.victor.hall.discover;

import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import defpackage.cd1;
import defpackage.j2b;
import defpackage.m55;
import defpackage.od8;
import defpackage.ws1;
import defpackage.xt2;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.DiscoverStaggeredRankingGridV2ViewHolder$postVisibleItemPv$1", f = "DiscoverStaggeredRankingGridV2ViewHolder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class DiscoverStaggeredRankingGridV2ViewHolder$postVisibleItemPv$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $channelId;
    final /* synthetic */ com.newleaf.app.android.victor.hall.discover.viewmodel.d $item;
    final /* synthetic */ String $sonChannelId;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverStaggeredRankingGridV2ViewHolder$postVisibleItemPv$1(com.newleaf.app.android.victor.hall.discover.viewmodel.d dVar, int i2, String str, d dVar2, Continuation<? super DiscoverStaggeredRankingGridV2ViewHolder$postVisibleItemPv$1> continuation) {
        super(2, continuation);
        this.$item = dVar;
        this.$channelId = i2;
        this.$sonChannelId = str;
        this.this$0 = dVar2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverStaggeredRankingGridV2ViewHolder$postVisibleItemPv$1 discoverStaggeredRankingGridV2ViewHolder$postVisibleItemPv$1 = new DiscoverStaggeredRankingGridV2ViewHolder$postVisibleItemPv$1(this.$item, this.$channelId, this.$sonChannelId, this.this$0, continuation);
        discoverStaggeredRankingGridV2ViewHolder$postVisibleItemPv$1.L$0 = obj;
        return discoverStaggeredRankingGridV2ViewHolder$postVisibleItemPv$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverStaggeredRankingGridV2ViewHolder$postVisibleItemPv$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        com.newleaf.app.android.victor.hall.discover.viewmodel.d dVar = this.$item;
        int i2 = this.$channelId;
        String str = this.$sonChannelId;
        d dVar2 = this.this$0;
        try {
            List<HallBookBean> rank_list = dVar.b.getRank_list();
            if (rank_list == null) {
                rank_list = EmptyList.INSTANCE;
            }
            int i3 = 0;
            for (Object obj2 : CollectionsKt.l0(rank_list, 3)) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    cd1.n();
                    throw null;
                }
                HallBookBean hallBookBean = (HallBookBean) obj2;
                ExecutorService executorService = od8.a;
                od8.b(PvPage.Discover, i2, str, dVar2.getMLifecycleOwner(), new xt2(dVar, hallBookBean, i2, str, i3), 16);
                i3 = i4;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return Unit.a;
    }
}
