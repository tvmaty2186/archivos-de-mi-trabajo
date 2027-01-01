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
import defpackage.ws1;
import defpackage.zo2;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverCategoryViewModelV2$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverCategoryViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverCategoryViewModelV2$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ HallResponse $data$inlined;
    final /* synthetic */ RefreshScene $scene$inlined;
    final /* synthetic */ Ref$ObjectRef $shelfInfoForBind$inlined;
    final /* synthetic */ Ref$BooleanRef $shouldBindData$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverCategoryViewModelV2$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, b bVar, RefreshScene refreshScene, HallResponse hallResponse, Ref$ObjectRef ref$ObjectRef, Ref$BooleanRef ref$BooleanRef) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$scene$inlined = refreshScene;
        this.$data$inlined = hallResponse;
        this.$shelfInfoForBind$inlined = ref$ObjectRef;
        this.$shouldBindData$inlined = ref$BooleanRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverCategoryViewModelV2$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1 discoverCategoryViewModelV2$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverCategoryViewModelV2$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$scene$inlined, this.$data$inlined, this.$shelfInfoForBind$inlined, this.$shouldBindData$inlined);
        discoverCategoryViewModelV2$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverCategoryViewModelV2$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverCategoryViewModelV2$getDiscoverDataByNet$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23, types: [T, com.newleaf.app.android.victor.hall.bean.HallBookShelf] */
    /* JADX WARN: Type inference failed for: r7v46 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        e eVar;
        mr6 mr6Var;
        boolean zR;
        ArrayList<HallBookBean> books;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        this.this$0.H = false;
        RefreshScene refreshScene = this.$scene$inlined;
        if (refreshScene == null) {
            refreshScene = RefreshScene.OTHER;
        }
        ArrayList<HallBookShelf> lists = this.$data$inlined.getLists();
        if (lists != null && (!lists.isEmpty())) {
            com.newleaf.app.android.victor.hall.discover.viewmodel.a aVar = ip2.a;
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
            zR = eVar4.r(this.$data$inlined, new zo2(this.this$0, 0));
        } else {
            zR = false;
        }
        b bVar = this.this$0;
        if (zR) {
            bVar.I = false;
        } else {
            f fVar = bVar.f2034h;
            if (fVar != null ? fVar.o(this.$data$inlined.getTabList(), new zo2(this.this$0, 1)) : false) {
                this.this$0.I = false;
            } else {
                ArrayList<HallBookShelf> lists2 = this.$data$inlined.getLists();
                ?? r7 = lists2 != null ? (HallBookShelf) CollectionsKt.firstOrNull(lists2) : 0;
                this.this$0.J = r7 != 0 ? r7.getBs_id() : 0;
                if (r7 == 0 || (books = r7.getBooks()) == null || !(!books.isEmpty())) {
                    b bVar2 = this.this$0;
                    bVar2.y = 1;
                    bVar2.L = r7 != 0 ? r7.getLastBookId() : null;
                    this.this$0.l = this.$data$inlined.getShow_session_id();
                    this.this$0.v = r7 != 0 ? r7.getUi_style() : 0;
                    b bVar3 = this.this$0;
                    bVar3.B.setValue(Boxing.boxInt(bVar3.v));
                    this.this$0.f2035i.clear();
                    b bVar4 = this.this$0;
                    bVar4.P = false;
                    bVar4.r.setValue(Boxing.boxBoolean(false));
                    b bVar5 = this.this$0;
                    bVar5.I = false;
                    bVar5.b.setValue(Boxing.boxInt(4));
                    b bVar6 = this.this$0;
                    bVar6.I(bVar6.y(), EmptyList.INSTANCE, 0);
                } else {
                    b bVar7 = this.this$0;
                    bVar7.y = 1;
                    ExecutorService executorService = od8.a;
                    od8.c(PvPage.Discover, bVar7.n, bVar7.s());
                    this.this$0.l = this.$data$inlined.getShow_session_id();
                    this.$shelfInfoForBind$inlined.element = r7;
                    this.$shouldBindData$inlined.element = true;
                }
            }
        }
        return Unit.a;
    }
}
