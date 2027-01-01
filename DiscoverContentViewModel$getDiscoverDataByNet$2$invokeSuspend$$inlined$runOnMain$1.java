package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import android.text.TextUtils;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import defpackage.fp2;
import defpackage.ip2;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mf4;
import defpackage.mr6;
import defpackage.od8;
import defpackage.sa2;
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
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverContentViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverContentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverContentViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallResponse $data$inlined;
    final /* synthetic */ RefreshScene $scene$inlined;
    final /* synthetic */ Ref$BooleanRef $shouldBindData$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverContentViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, c cVar, RefreshScene refreshScene, HallResponse hallResponse, Ref$BooleanRef ref$BooleanRef) {
        super(2, continuation);
        this.this$0 = cVar;
        this.$scene$inlined = refreshScene;
        this.$data$inlined = hallResponse;
        this.$shouldBindData$inlined = ref$BooleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverContentViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1 discoverContentViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverContentViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$scene$inlined, this.$data$inlined, this.$shouldBindData$inlined);
        discoverContentViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverContentViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverContentViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x015e  */
    /* JADX WARN: Code duplicated, block: B:87:0x019b  */
    /* JADX WARN: Code duplicated, block: B:90:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:93:0x01b3  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        e eVar;
        mr6 mr6Var;
        boolean zR;
        HallBookShelf hallBookShelf;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        c cVar = this.this$0;
        cVar.I = false;
        cVar.H = false;
        RefreshScene refreshScene = this.$scene$inlined;
        if (refreshScene == null) {
            refreshScene = RefreshScene.OTHER;
        }
        ArrayList<HallBookShelf> lists = this.$data$inlined.getLists();
        if (lists != null && (!lists.isEmpty())) {
            com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar = ip2.a;
            com.newleaf.app.android.victor.hall.discover.viewmodel.a.n(sa2.e(refreshScene));
            com.newleaf.app.android.victor.hall.discover.viewmodel.a.a(lists);
        }
        e eVar2 = this.this$0.g;
        String str = eVar2 != null ? eVar2.f2028h : null;
        if ((this.$scene$inlined != RefreshScene.SWITCH_TAB || !TextUtils.equals(str, this.$data$inlined.getTabMd5())) && (eVar = this.this$0.g) != null && (mr6Var = eVar.u) != null) {
            List<String> searchKeywordList = this.$data$inlined.getSearchKeywordList();
            if (searchKeywordList == null) {
                searchKeywordList = new ArrayList<>();
            }
            mr6Var.setValue(searchKeywordList);
        }
        e eVar3 = this.this$0.g;
        if (eVar3 != null) {
            Boxing.boxBoolean(eVar3.k(this.$data$inlined));
        }
        e eVar4 = this.this$0.g;
        if (eVar4 != null) {
            this.$data$inlined.getClass();
            zR = eVar4.r(this.$data$inlined, new fp2(this.this$0, 0));
        } else {
            zR = false;
        }
        c cVar2 = this.this$0;
        if (zR) {
            cVar2.X = false;
        } else {
            f fVar = cVar2.f2034h;
            if (fVar != null ? fVar.o(this.$data$inlined.getTabList(), new fp2(this.this$0, 1)) : false) {
                this.this$0.X = false;
            } else {
                ArrayList<HallBookShelf> lists2 = this.$data$inlined.getLists();
                if (lists2 == null || !(!lists2.isEmpty())) {
                    if (this.$data$inlined.getShelfPageSize() != null) {
                        c cVar3 = this.this$0;
                        HallResponse hallResponse = this.$data$inlined;
                        cVar3.C = hallResponse;
                        cVar3.T = Boxing.boxBoolean(hallResponse.getShelfPageSize() != null).booleanValue() ? hallResponse : null;
                        this.this$0.f2035i.clear();
                        this.this$0.r.setValue(Boxing.boxBoolean(false));
                    } else {
                        HallResponse hallResponse2 = this.this$0.C;
                        if ((hallResponse2 != null ? hallResponse2.getShelfPageSize() : null) != null) {
                            c cVar4 = this.this$0;
                            HallResponse hallResponse3 = this.$data$inlined;
                            cVar4.C = hallResponse3;
                            cVar4.T = Boxing.boxBoolean(hallResponse3.getShelfPageSize() != null).booleanValue() ? hallResponse3 : null;
                            this.this$0.f2035i.clear();
                            this.this$0.r.setValue(Boxing.boxBoolean(false));
                        }
                    }
                    c cVar5 = this.this$0;
                    cVar5.X = false;
                    cVar5.b.setValue(Boxing.boxInt(4));
                } else {
                    ArrayList<HallBookShelf> lists3 = this.$data$inlined.getLists();
                    HallBookShelf hallBookShelf2 = lists3 != null ? (HallBookShelf) CollectionsKt.W(lists3) : null;
                    this.this$0.y = (hallBookShelf2 == null || hallBookShelf2.getUi_style() != 12) ? 0 : 1;
                    c.x(this.this$0, this.$data$inlined.getLists(), this.$data$inlined.getHall_id());
                    c.w(this.this$0, this.$data$inlined.getLists(), this.$data$inlined.getHall_id());
                    this.this$0.p.clear();
                    ExecutorService executorService = od8.a;
                    PvPage pvPage = PvPage.Discover;
                    c cVar6 = this.this$0;
                    od8.c(pvPage, cVar6.n, cVar6.s());
                    c cVar7 = this.this$0;
                    ArrayList<HallBookShelf> lists4 = this.$data$inlined.getLists();
                    if (lists4 != null) {
                        cVar7.getClass();
                        hallBookShelf = (HallBookShelf) CollectionsKt.firstOrNull(lists4);
                    } else {
                        hallBookShelf = null;
                    }
                    Object objFirstOrNull = CollectionsKt.firstOrNull(cVar7.f2035i);
                    if (objFirstOrNull == null) {
                        this.this$0.k = 0;
                    } else if (objFirstOrNull instanceof mf4) {
                        if (!TextUtils.equals(hallBookShelf != null ? hallBookShelf.getBanner_md5() : null, ((mf4) objFirstOrNull).b.getBanner_md5())) {
                            this.this$0.k = 0;
                        }
                    }
                    this.this$0.J = hallBookShelf2 != null ? hallBookShelf2.getBatchId() : 0;
                    this.this$0.l = this.$data$inlined.getShow_session_id();
                    this.this$0.K = hallBookShelf2 != null ? hallBookShelf2.getLastBookId() : null;
                    this.$shouldBindData$inlined.element = true;
                }
            }
        }
        return Unit.a;
    }
}
