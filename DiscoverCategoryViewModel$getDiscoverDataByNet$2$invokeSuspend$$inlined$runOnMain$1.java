package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import android.text.TextUtils;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.HallBookShelf;
import com.newleaf.app.android.victor.hall.bean.HallResponse;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import defpackage.ip2;
import defpackage.j2b;
import defpackage.m55;
import defpackage.mr6;
import defpackage.od8;
import defpackage.sa2;
import defpackage.vo2;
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
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V", "com/newleaf/app/android/victor/util/ext/CoroutinueExtKt$runOnMain$2"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverCategoryViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverCategoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverCategoryViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallResponse $data$inlined;
    final /* synthetic */ RefreshScene $scene$inlined;
    final /* synthetic */ Ref$ObjectRef $shelfInfoForBind$inlined;
    final /* synthetic */ Ref$BooleanRef $shouldBindData$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverCategoryViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, a aVar, RefreshScene refreshScene, HallResponse hallResponse, Ref$ObjectRef ref$ObjectRef, Ref$BooleanRef ref$BooleanRef) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$scene$inlined = refreshScene;
        this.$data$inlined = hallResponse;
        this.$shelfInfoForBind$inlined = ref$ObjectRef;
        this.$shouldBindData$inlined = ref$BooleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverCategoryViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1 discoverCategoryViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverCategoryViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$scene$inlined, this.$data$inlined, this.$shelfInfoForBind$inlined, this.$shouldBindData$inlined);
        discoverCategoryViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverCategoryViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverCategoryViewModel$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22, types: [T, com.newleaf.app.android.victor.hall.bean.HallBookShelf] */
    /* JADX WARN: Type inference failed for: r7v33 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        e eVar;
        mr6 mr6Var;
        boolean zR;
        ?? r7;
        ArrayList<HallBookBean> books;
        HallBookShelf hallBookShelf;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        a aVar = this.this$0;
        aVar.G = false;
        aVar.F = false;
        RefreshScene refreshScene = this.$scene$inlined;
        if (refreshScene == null) {
            refreshScene = RefreshScene.OTHER;
        }
        ArrayList<HallBookShelf> lists = this.$data$inlined.getLists();
        if (lists != null && (!lists.isEmpty())) {
            com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar2 = ip2.a;
            com.newleaf.app.android.victor.hall.discover.viewmodel.a.n(sa2.e(refreshScene));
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
            zR = eVar4.r(this.$data$inlined, new vo2(this.this$0, 0));
        } else {
            zR = false;
        }
        if (!zR) {
            f fVar = this.this$0.f2034h;
            if (!(fVar != null ? fVar.o(this.$data$inlined.getTabList(), new vo2(this.this$0, 1)) : false)) {
                ArrayList<HallBookShelf> lists2 = this.$data$inlined.getLists();
                if (lists2 != null) {
                    hallBookShelf = (HallBookShelf) CollectionsKt.firstOrNull(lists2);
                } else {
                    r7 = 0;
                }
                if (r7 != 0) {
                    this.this$0.H = r7.getBs_id();
                    a aVar3 = this.this$0;
                    f fVar2 = aVar3.f2034h;
                    if (fVar2 != null) {
                        r7 = hallBookShelf;
                        fVar2.k(aVar3.H, null, null);
                    }
                }
                if (r7 == 0 || (books = r7.getBooks()) == null || !(!books.isEmpty())) {
                    this.this$0.b.setValue(Boxing.boxInt(4));
                } else {
                    a aVar4 = this.this$0;
                    aVar4.y = 1;
                    ExecutorService executorService = od8.a;
                    od8.c(PvPage.Discover, aVar4.n, aVar4.s());
                    this.this$0.l = this.$data$inlined.getShow_session_id();
                    this.$shelfInfoForBind$inlined.element = r7;
                    this.$shouldBindData$inlined.element = true;
                }
            }
        }
        return Unit.a;
    }
}
