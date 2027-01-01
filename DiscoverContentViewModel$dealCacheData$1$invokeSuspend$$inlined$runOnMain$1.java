package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.bean.VipEntryBannerInfo;
import com.newleaf.app.android.victor.bean.VipEntryInfoResp;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallChannelDetail;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.manager.o;
import defpackage.ip2;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mr6;
import defpackage.o57;
import defpackage.ws1;
import java.util.ArrayList;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverContentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverContentViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallResponse $data$inlined;
    final /* synthetic */ ArrayList $newList$inlined;
    final /* synthetic */ long $requestVersion$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverContentViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, HallResponse hallResponse, long j, c cVar, ArrayList arrayList) {
        super(2, continuation);
        this.$data$inlined = hallResponse;
        this.$requestVersion$inlined = j;
        this.this$0 = cVar;
        this.$newList$inlined = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverContentViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1 discoverContentViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1 = new DiscoverContentViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1(continuation, this.$data$inlined, this.$requestVersion$inlined, this.this$0, this.$newList$inlined);
        discoverContentViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverContentViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverContentViewModel$dealCacheData$1$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HallChannelDetail hallChannelDetail;
        HallBookShelf hallBookShelf;
        HallBookShelf hallBookShelf2;
        HallBookShelf hallBookShelf3;
        HallBookShelf hallBookShelf4;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        if (this.$data$inlined.getShelfPageSize() == null || this.$requestVersion$inlined == this.this$0.V) {
            ArrayList arrayList = this.$newList$inlined;
            if (arrayList == null || !(!arrayList.isEmpty())) {
                c cVar = this.this$0;
                RefreshScene refreshScene = RefreshScene.SWITCH_TAB;
                int i2 = c.Z;
                cVar.z(refreshScene, true);
            } else {
                c cVar2 = this.this$0;
                HallResponse hallResponse = this.$data$inlined;
                cVar2.C = hallResponse;
                if (!Boxing.boxBoolean(hallResponse.getShelfPageSize() != null).booleanValue()) {
                    hallResponse = null;
                }
                cVar2.T = hallResponse;
                c cVar3 = this.this$0;
                ArrayList<HallBookShelf> lists = this.$data$inlined.getLists();
                cVar3.U = lists != null ? lists.size() : 0;
                this.this$0.l = this.$data$inlined.getShow_session_id();
                c cVar4 = this.this$0;
                ArrayList<HallBookShelf> lists2 = this.$data$inlined.getLists();
                cVar4.K = (lists2 == null || (hallBookShelf4 = (HallBookShelf) CollectionsKt.W(lists2)) == null) ? null : hallBookShelf4.getLastBookId();
                c cVar5 = this.this$0;
                ArrayList<HallBookShelf> lists3 = this.$data$inlined.getLists();
                cVar5.v = (lists3 == null || (hallBookShelf3 = (HallBookShelf) CollectionsKt.W(lists3)) == null) ? 0 : hallBookShelf3.getUi_style();
                mr6 mr6Var = this.this$0.D;
                ArrayList<HallBookShelf> lists4 = this.$data$inlined.getLists();
                mr6Var.setValue((lists4 == null || (hallBookShelf2 = (HallBookShelf) CollectionsKt.W(lists4)) == null) ? Boxing.boxInt(0) : Boxing.boxInt(hallBookShelf2.getUi_style()));
                c.x(this.this$0, this.$data$inlined.getLists(), this.$data$inlined.getHall_id());
                c.w(this.this$0, this.$data$inlined.getLists(), this.$data$inlined.getHall_id());
                try {
                    ArrayList<HallBookShelf> lists5 = this.$data$inlined.getLists();
                    int ui_style = (lists5 == null || (hallBookShelf = (HallBookShelf) CollectionsKt.firstOrNull(lists5)) == null) ? 0 : hallBookShelf.getUi_style();
                    Lazy lazy = o.a;
                    VipEntryInfoResp vipEntryInfoResp = o.b;
                    VipEntryBannerInfo vipBanner = vipEntryInfoResp != null ? vipEntryInfoResp.getVipBanner() : null;
                    ArrayList<HallChannelDetail> tabList = this.$data$inlined.getTabList();
                    Integer numBoxInt = (tabList == null || (hallChannelDetail = (HallChannelDetail) CollectionsKt.firstOrNull(tabList)) == null) ? null : Boxing.boxInt(hallChannelDetail.getTab_id());
                    int i3 = this.this$0.n;
                    if (numBoxInt != null && numBoxInt.intValue() == i3 && this.this$0.m == 0) {
                        ArrayList<HallBookShelf> lists6 = this.$data$inlined.getLists();
                        if ((lists6 != null ? lists6.size() : 0) > 1) {
                            this.this$0.getClass();
                            if (c.E(ui_style) && vipBanner != null) {
                                com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar = ip2.a;
                                if (com.newleaf.app.android.victor.hall.discover.viewmodel.a.l(vipBanner)) {
                                    com.newleaf.app.android.victor.hall.discover.viewmodel.a.k(this.$newList$inlined, vipBanner);
                                    if (!o.c) {
                                        com.newleaf.app.android.victor.hall.discover.viewmodel.a.p(vipBanner.getPopupOrder());
                                        o.c = true;
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                Object objW = CollectionsKt.W(this.$newList$inlined);
                this.this$0.E.setValue(CollectionsKt.firstOrNull(this.$newList$inlined));
                if (this.$data$inlined.getShelfPageSize() != null) {
                    boolean z = this.$data$inlined.getShelfIsFinished() != 1;
                    if (!z) {
                        c cVar6 = this.this$0;
                        ArrayList arrayList2 = this.$newList$inlined;
                        cVar6.getClass();
                        com.newleaf.app.android.victor.hall.discover.viewmodel.c.l(objW, arrayList2);
                    }
                    this.this$0.f2035i.setNewData(this.$newList$inlined);
                    this.this$0.r.setValue(Boxing.boxBoolean(z));
                } else {
                    com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar2 = ip2.a;
                    if (com.newleaf.app.android.victor.hall.discover.viewmodel.a.m(this.this$0.v)) {
                        this.this$0.f2035i.setNewData(this.$newList$inlined);
                        this.this$0.r.setValue(Boxing.boxBoolean(true));
                    } else {
                        if (!(objW instanceof o57)) {
                            this.$newList$inlined.add(new o57(null, 3));
                        }
                        this.this$0.f2035i.setNewData(this.$newList$inlined);
                        this.this$0.r.setValue(Boxing.boxBoolean(false));
                    }
                }
            }
        }
        return Unit.a;
    }
}
