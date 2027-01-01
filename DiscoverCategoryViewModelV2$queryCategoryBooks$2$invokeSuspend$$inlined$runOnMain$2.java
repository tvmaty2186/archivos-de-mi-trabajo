package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.QueryBooksByTagResponse;
import com.newleaf.app.android.victor.hall.bean.RequestScene;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.gx8;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.od8;
import defpackage.ws1;
import defpackage.xo2;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverCategoryViewModelV2$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$2", f = "DiscoverCategoryViewModelV2.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverCategoryViewModelV2$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh$inlined;
    final /* synthetic */ RequestScene $requestScene$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ b this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverCategoryViewModelV2$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$2(Continuation continuation, b bVar, BaseResp baseResp, RequestScene requestScene, boolean z) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$resp$inlined = baseResp;
        this.$requestScene$inlined = requestScene;
        this.$isRefresh$inlined = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverCategoryViewModelV2$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$2 discoverCategoryViewModelV2$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$2 = new DiscoverCategoryViewModelV2$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$2(continuation, this.this$0, this.$resp$inlined, this.$requestScene$inlined, this.$isRefresh$inlined);
        discoverCategoryViewModelV2$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$2.L$0 = obj;
        return discoverCategoryViewModelV2$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverCategoryViewModelV2$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ErrException {
        List<HallBookBean> books;
        QueryBooksByTagResponse queryBooksByTagResponse;
        b bVar;
        f fVar;
        List<HallBookBean> books2;
        List<HallBookBean> books3;
        ws1 ws1Var = (ws1) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        b bVar2 = this.this$0;
        int i2 = b.R;
        int size = 0;
        bVar2.w = false;
        if (!this.$resp$inlined.isResponceOk()) {
            gx8.f(4, "-5", "data is empty");
            return null;
        }
        b bVar3 = this.this$0;
        QueryBooksByTagResponse queryBooksByTagResponse2 = (QueryBooksByTagResponse) this.$resp$inlined.data;
        bVar3.L = queryBooksByTagResponse2 != null ? queryBooksByTagResponse2.getLastBookId() : null;
        b bVar4 = this.this$0;
        QueryBooksByTagResponse queryBooksByTagResponse3 = (QueryBooksByTagResponse) this.$resp$inlined.data;
        bVar4.l = queryBooksByTagResponse3 != null ? queryBooksByTagResponse3.getShowSessionId() : null;
        b bVar5 = this.this$0;
        bVar5.y++;
        RequestScene requestScene = this.$requestScene$inlined;
        RequestScene requestScene2 = RequestScene.REQUEST_FILTER;
        boolean z = requestScene == requestScene2 || requestScene == RequestScene.REQUEST_SORT || bVar5.N;
        T t = this.$resp$inlined.data;
        t.getClass();
        QueryBooksByTagResponse queryBooksByTagResponse4 = (QueryBooksByTagResponse) t;
        boolean z2 = this.$isRefresh$inlined;
        ArrayList arrayListN = bVar5.n(queryBooksByTagResponse4, z, z2);
        b.F(arrayListN, z2 && (books3 = queryBooksByTagResponse4.getBooks()) != null && (books3.isEmpty() ^ true));
        if (arrayListN != null && (!arrayListN.isEmpty())) {
            boolean z3 = this.$isRefresh$inlined;
            b bVar6 = this.this$0;
            if (z3) {
                bVar6.D.setValue(Boxing.boxInt(2));
                String strS = this.this$0.D() ? this.this$0.s() : "filter-001";
                ExecutorService executorService = od8.a;
                od8.c(PvPage.Discover, this.this$0.n, strS);
                ki1.C(ws1Var, null, null, new DiscoverCategoryViewModelV2$queryCategoryBooks$2$2$1(this.this$0, null), 3);
                this.this$0.f2035i.setNewData(arrayListN);
                this.this$0.C.setValue(Boxing.boxBoolean(true));
                if (this.$requestScene$inlined == requestScene2 && (fVar = (bVar = this.this$0).f2034h) != null) {
                    String strW = b.w(bVar);
                    QueryBooksByTagResponse queryBooksByTagResponse5 = (QueryBooksByTagResponse) this.$resp$inlined.data;
                    fVar.p((queryBooksByTagResponse5 == null || (books2 = queryBooksByTagResponse5.getBooks()) == null) ? 0 : books2.size(), "result_show", strS, strW);
                }
            } else {
                Boxing.boxBoolean(bVar6.f2035i.addAll(arrayListN));
            }
        } else if (this.$isRefresh$inlined) {
            this.this$0.f2035i.clear();
            this.this$0.D.setValue(Boxing.boxInt(4));
        }
        if (arrayListN == null || !(!arrayListN.isEmpty()) || ((queryBooksByTagResponse = (QueryBooksByTagResponse) this.$resp$inlined.data) != null && queryBooksByTagResponse.isFinished() == 1)) {
            ObservableArrayList observableArrayList = this.this$0.f2035i;
            com.newleaf.app.android.victor.hall.discover.viewmodel.c.l(CollectionsKt.W(observableArrayList), observableArrayList);
            b bVar7 = this.this$0;
            bVar7.P = false;
            bVar7.r.setValue(Boxing.boxBoolean(false));
        } else {
            b bVar8 = this.this$0;
            bVar8.P = true;
            bVar8.r.setValue(Boxing.boxBoolean(true));
        }
        if (this.$isRefresh$inlined) {
            b bVar9 = this.this$0;
            List listQ0 = CollectionsKt.q0(bVar9.f2035i);
            QueryBooksByTagResponse queryBooksByTagResponse6 = (QueryBooksByTagResponse) this.$resp$inlined.data;
            if (queryBooksByTagResponse6 != null && (books = queryBooksByTagResponse6.getBooks()) != null) {
                size = books.size();
            }
            bVar9.I(new xo2(bVar9.J, bVar9.K, b.A(bVar9.M)), listQ0, size);
        }
        return Unit.a;
    }
}
