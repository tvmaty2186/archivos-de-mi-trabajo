package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import android.text.TextUtils;
import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.fv2;
import defpackage.gx8;
import defpackage.ip2;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mr6;
import defpackage.sa2;
import defpackage.v57;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverWebViewModel$getFirstNetData$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverWebViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverWebViewModel$getFirstNetData$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ BaseResp $resp$inlined;
    final /* synthetic */ RefreshScene $scene$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverWebViewModel$getFirstNetData$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, h hVar, BaseResp baseResp, RefreshScene refreshScene) {
        super(2, continuation);
        this.this$0 = hVar;
        this.$resp$inlined = baseResp;
        this.$scene$inlined = refreshScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverWebViewModel$getFirstNetData$2$invokeSuspend$$inlined$runOnMain$1 discoverWebViewModel$getFirstNetData$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverWebViewModel$getFirstNetData$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$resp$inlined, this.$scene$inlined);
        discoverWebViewModel$getFirstNetData$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverWebViewModel$getFirstNetData$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverWebViewModel$getFirstNetData$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ErrException {
        e eVar;
        mr6 mr6Var;
        HallChannelDetail hallChannelDetail;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        h hVar = this.this$0;
        hVar.k = false;
        HallResponse hallResponse = (HallResponse) this.$resp$inlined.data;
        e eVar2 = hVar.f2033i;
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
        h hVar2 = this.this$0;
        RefreshScene refreshScene = this.$scene$inlined;
        if (refreshScene == null) {
            refreshScene = RefreshScene.OTHER;
        }
        ArrayList<HallBookShelf> lists = hallResponse.getLists();
        hVar2.getClass();
        if (lists != null && (!lists.isEmpty())) {
            com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar = ip2.a;
            com.newleaf.app.android.victor.hall.discover.viewmodel.a.n(sa2.e(refreshScene));
        }
        if ((this.$scene$inlined != RefreshScene.SWITCH_TAB || !TextUtils.equals(str, hallResponse.getTabMd5())) && (eVar = this.this$0.f2033i) != null && (mr6Var = eVar.u) != null) {
            List<String> searchKeywordList = hallResponse.getSearchKeywordList();
            if (searchKeywordList == null) {
                searchKeywordList = new ArrayList<>();
            }
            mr6Var.setValue(searchKeywordList);
        }
        e eVar3 = this.this$0.f2033i;
        if (eVar3 != null) {
            Boxing.boxBoolean(eVar3.k(hallResponse));
        }
        h hVar3 = this.this$0;
        e eVar4 = hVar3.f2033i;
        if (!(eVar4 != null ? eVar4.r(hallResponse, new fv2(hVar3, 0)) : false)) {
            f fVar = this.this$0.j;
            if (!(fVar != null ? fVar.o(hallResponse.getTabList(), new fv2(this.this$0, 1)) : false)) {
                ArrayList<HallBookShelf> lists2 = hallResponse.getLists();
                HallBookShelf hallBookShelf = lists2 != null ? (HallBookShelf) CollectionsKt.firstOrNull(lists2) : null;
                if ((hallBookShelf != null ? hallBookShelf.getWebInfo() : null) == null) {
                    gx8.f(4, "-5", "data is empty");
                    return null;
                }
                h hVar4 = this.this$0;
                hallBookShelf.getBs_id();
                hVar4.getClass();
                h hVar5 = this.this$0;
                hallResponse.getShow_session_id();
                hVar5.getClass();
                this.this$0.l.setValue(UIStatus.STATE_HIDE_LOADING);
                Lazy lazy = com.newleaf.app.android.victor.webReward.b.d;
                com.newleaf.app.android.victor.webReward.b bVarP = v57.p();
                String jumpUrl = hallBookShelf.getWebInfo().getJumpUrl();
                if (jumpUrl == null) {
                    jumpUrl = "";
                }
                this.this$0.m.setValue(bVarP.k(jumpUrl, "discover", false));
            }
        }
        return Unit.a;
    }
}
