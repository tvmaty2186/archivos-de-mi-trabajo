package com.newleaf.app.android.victor.common.vote.v2;

import android.text.TextUtils;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.gx8;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mr6;
import defpackage.wa3;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelViewModel$getHallRankPageV2$2$invokeSuspend$$inlined$runOnMain$1", f = "EpisodeVoteChannelViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class EpisodeVoteChannelViewModel$getHallRankPageV2$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $resp$inlined;
    final /* synthetic */ RefreshScene $scene$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EpisodeVoteChannelViewModel$getHallRankPageV2$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, BaseResp baseResp, c cVar, RefreshScene refreshScene) {
        super(2, continuation);
        this.$resp$inlined = baseResp;
        this.this$0 = cVar;
        this.$scene$inlined = refreshScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EpisodeVoteChannelViewModel$getHallRankPageV2$2$invokeSuspend$$inlined$runOnMain$1 episodeVoteChannelViewModel$getHallRankPageV2$2$invokeSuspend$$inlined$runOnMain$1 = new EpisodeVoteChannelViewModel$getHallRankPageV2$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.$resp$inlined, this.this$0, this.$scene$inlined);
        episodeVoteChannelViewModel$getHallRankPageV2$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return episodeVoteChannelViewModel$getHallRankPageV2$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((EpisodeVoteChannelViewModel$getHallRankPageV2$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ErrException {
        List<String> searchKeywordList;
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e eVar;
        mr6 mr6Var;
        boolean zR;
        ArrayList<HallBookShelf> lists;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        HallResponse hallResponse = (HallResponse) this.$resp$inlined.data;
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e eVar2 = this.this$0.G;
        String str = eVar2 != null ? eVar2.f2028h : null;
        if ((this.$scene$inlined != RefreshScene.SWITCH_TAB || !TextUtils.equals(str, hallResponse.getTabMd5())) && (searchKeywordList = hallResponse.getSearchKeywordList()) != null && (eVar = this.this$0.G) != null && (mr6Var = eVar.u) != null) {
            mr6Var.setValue(searchKeywordList);
        }
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e eVar3 = this.this$0.G;
        if (eVar3 != null) {
            Boxing.boxBoolean(eVar3.k(hallResponse));
        }
        com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e eVar4 = this.this$0.G;
        if (eVar4 != null) {
            hallResponse.getClass();
            zR = eVar4.r(hallResponse, new wa3(this.this$0, 0));
        } else {
            zR = false;
        }
        if (!zR) {
            com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.f fVar = this.this$0.H;
            if (!(fVar != null ? fVar.o(hallResponse.getTabList(), new wa3(this.this$0, 1)) : false)) {
                this.this$0.I = false;
                HallBookShelf hallBookShelf = (hallResponse == null || (lists = hallResponse.getLists()) == null) ? null : (HallBookShelf) CollectionsKt.firstOrNull(lists);
                if ((hallBookShelf != null ? hallBookShelf.getWebInfo() : null) == null) {
                    gx8.f(4, "-5", "data is empty");
                    return null;
                }
                c cVar = this.this$0;
                hallBookShelf.getBs_id();
                cVar.getClass();
                c cVar2 = this.this$0;
                hallResponse.getShow_session_id();
                cVar2.getClass();
                String vote_id = hallBookShelf.getWebInfo().getVote_id();
                int i2 = hallBookShelf.getWebInfo().getApp_page() != 6 ? 2 : 1;
                c cVar3 = this.this$0;
                if (vote_id == null) {
                    vote_id = "";
                }
                cVar3.m(0, i2, vote_id, "");
            }
        }
        return Unit.a;
    }
}
