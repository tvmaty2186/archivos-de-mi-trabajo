package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import android.text.TextUtils;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mr6;
import defpackage.ns2;
import defpackage.od8;
import defpackage.tr7;
import defpackage.ws1;
import defpackage.xxa;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverSeriesCombineViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverSeriesCombineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverSeriesCombineViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallResponse $data$inlined;
    final /* synthetic */ HallBookShelf $lastShelfItem$inlined;
    final /* synthetic */ List $newList$inlined;
    final /* synthetic */ RefreshScene $scene$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ g this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverSeriesCombineViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, g gVar, RefreshScene refreshScene, HallResponse hallResponse, List list, HallBookShelf hallBookShelf) {
        super(2, continuation);
        this.this$0 = gVar;
        this.$scene$inlined = refreshScene;
        this.$data$inlined = hallResponse;
        this.$newList$inlined = list;
        this.$lastShelfItem$inlined = hallBookShelf;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverSeriesCombineViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1 discoverSeriesCombineViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverSeriesCombineViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$scene$inlined, this.$data$inlined, this.$newList$inlined, this.$lastShelfItem$inlined);
        discoverSeriesCombineViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverSeriesCombineViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverSeriesCombineViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        e eVar;
        mr6 mr6Var;
        boolean zR;
        ws1 ws1Var = (ws1) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        g gVar = this.this$0;
        gVar.D = false;
        gVar.C = false;
        e eVar2 = gVar.g;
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
            zR = eVar4.r(this.$data$inlined, new ns2(this.this$0, 0));
        } else {
            zR = false;
        }
        if (!zR) {
            f fVar = this.this$0.f2034h;
            boolean z = true;
            if (!(fVar != null ? fVar.o(this.$data$inlined.getTabList(), new ns2(this.this$0, 1)) : false)) {
                ExecutorService executorService = od8.a;
                PvPage pvPage = PvPage.Discover;
                g gVar2 = this.this$0;
                od8.c(pvPage, gVar2.n, gVar2.s());
                this.this$0.p.clear();
                boolean zIsEmpty = this.$newList$inlined.isEmpty();
                g gVar3 = this.this$0;
                if (zIsEmpty) {
                    gVar3.y = 1;
                    gVar3.B = null;
                    gVar3.f2035i.clear();
                    this.this$0.r.setValue(Boxing.boxBoolean(false));
                    this.this$0.b.setValue(Boxing.boxInt(4));
                } else {
                    gVar3.y = 1;
                    this.$data$inlined.getClass();
                    g.w(gVar3, this.$data$inlined, this.$lastShelfItem$inlined);
                    ki1.C(ws1Var, null, null, new DiscoverSeriesCombineViewModel$getDiscoverDataByNet$2$1$1(this.this$0, null), 3);
                    HallBookShelf hallBookShelf = this.$lastShelfItem$inlined;
                    if (hallBookShelf != null && hallBookShelf.isFinished() == 1) {
                        g gVar4 = this.this$0;
                        List list = this.$newList$inlined;
                        Object objW = CollectionsKt.W(list);
                        gVar4.getClass();
                        com.newleaf.app.android.victor.hall.discover.viewmodel.c.l(objW, list);
                        z = false;
                    }
                    g gVar5 = this.this$0;
                    List list2 = this.$newList$inlined;
                    gVar5.getClass();
                    if (xxa.a.j0()) {
                        list2.add(0, tr7.a);
                    }
                    this.this$0.f2035i.setNewData(this.$newList$inlined);
                    this.this$0.b.setValue(Boxing.boxInt(2));
                    this.this$0.r.setValue(Boxing.boxBoolean(z));
                }
            }
        }
        return Unit.a;
    }
}
