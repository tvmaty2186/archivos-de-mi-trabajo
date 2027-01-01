package com.newleaf.app.android.victor.hall.discover.newhall.viewmodel;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.hall.bean.DiscoverCategoryInfo;
import com.newleaf.app.android.victor.hall.bean.FilterTagInfo;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.bean.QueryBooksByTagResponse;
import com.newleaf.app.android.victor.hall.bean.RequestScene;
import com.newleaf.app.android.victor.hall.discover.PvPage;
import com.newleaf.app.android.victor.net.exception.ErrException;
import defpackage.cd1;
import defpackage.gx8;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.od8;
import defpackage.qc4;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.HashMap;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.DiscoverCategoryViewModel$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$1", f = "DiscoverCategoryViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
public final class DiscoverCategoryViewModel$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh$inlined;
    final /* synthetic */ RequestScene $requestScene$inlined;
    final /* synthetic */ BaseResp $resp$inlined;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DiscoverCategoryViewModel$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$1(Continuation continuation, a aVar, BaseResp baseResp, RequestScene requestScene, boolean z) {
        super(2, continuation);
        this.this$0 = aVar;
        this.$resp$inlined = baseResp;
        this.$requestScene$inlined = requestScene;
        this.$isRefresh$inlined = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DiscoverCategoryViewModel$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$1 discoverCategoryViewModel$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$1 = new DiscoverCategoryViewModel$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$1(continuation, this.this$0, this.$resp$inlined, this.$requestScene$inlined, this.$isRefresh$inlined);
        discoverCategoryViewModel$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$1.L$0 = obj;
        return discoverCategoryViewModel$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((DiscoverCategoryViewModel$queryCategoryBooks$2$invokeSuspend$$inlined$runOnMain$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ErrException {
        a aVar;
        f fVar;
        List<HallBookBean> books;
        String json;
        FilterTagInfo filterTagInfo;
        String id;
        FilterTagInfo filterTagInfo2;
        ws1 ws1Var = (ws1) this.L$0;
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        a aVar2 = this.this$0;
        int i2 = a.M;
        aVar2.w = false;
        if (!this.$resp$inlined.isResponceOk()) {
            gx8.f(4, "-5", "data is empty");
            return null;
        }
        a aVar3 = this.this$0;
        QueryBooksByTagResponse queryBooksByTagResponse = (QueryBooksByTagResponse) this.$resp$inlined.data;
        aVar3.J = queryBooksByTagResponse != null ? queryBooksByTagResponse.getLastBookId() : null;
        a aVar4 = this.this$0;
        QueryBooksByTagResponse queryBooksByTagResponse2 = (QueryBooksByTagResponse) this.$resp$inlined.data;
        aVar4.l = queryBooksByTagResponse2 != null ? queryBooksByTagResponse2.getShowSessionId() : null;
        a aVar5 = this.this$0;
        aVar5.y++;
        RequestScene requestScene = this.$requestScene$inlined;
        RequestScene requestScene2 = RequestScene.REQUEST_FILTER;
        boolean z = requestScene == requestScene2 || requestScene == RequestScene.REQUEST_SORT || aVar5.L;
        T t = this.$resp$inlined.data;
        t.getClass();
        ArrayList arrayListN = aVar5.n((QueryBooksByTagResponse) t, z, this.$isRefresh$inlined);
        if (arrayListN != null && (!arrayListN.isEmpty())) {
            boolean z2 = this.$isRefresh$inlined;
            a aVar6 = this.this$0;
            if (z2) {
                aVar6.D.setValue(Boxing.boxInt(2));
                String strS = this.this$0.z() ? this.this$0.s() : "filter-001";
                ExecutorService executorService = od8.a;
                od8.c(PvPage.Discover, this.this$0.n, strS);
                ki1.C(ws1Var, null, null, new DiscoverCategoryViewModel$queryCategoryBooks$2$1$1(this.this$0, null), 3);
                this.this$0.f2035i.setNewData(arrayListN);
                this.this$0.C.setValue(Boxing.boxBoolean(true));
                if (this.$requestScene$inlined == requestScene2 && (fVar = (aVar = this.this$0).f2034h) != null) {
                    ArrayList arrayList = aVar.K;
                    String str = "";
                    try {
                        if (arrayList.isEmpty()) {
                            json = "";
                        } else {
                            HashMap map = new HashMap();
                            int size = arrayList.size();
                            int i3 = 0;
                            while (i3 < size) {
                                Object obj2 = arrayList.get(i3);
                                i3++;
                                DiscoverCategoryInfo discoverCategoryInfo = (DiscoverCategoryInfo) obj2;
                                ArrayList<FilterTagInfo> list = discoverCategoryInfo.getList();
                                if (list != null) {
                                    int size2 = list.size();
                                    int i4 = 0;
                                    do {
                                        if (i4 >= size2) {
                                            filterTagInfo2 = null;
                                            break;
                                        }
                                        filterTagInfo2 = list.get(i4);
                                        i4++;
                                    } while (!filterTagInfo2.isSelect());
                                    filterTagInfo = filterTagInfo2;
                                } else {
                                    filterTagInfo = null;
                                }
                                String strValueOf = String.valueOf(discoverCategoryInfo.getCategoryType());
                                if (filterTagInfo != null && filterTagInfo.isAll()) {
                                    id = "all";
                                } else if (filterTagInfo == null || (id = filterTagInfo.getId()) == null) {
                                    id = "";
                                }
                                map.put(strValueOf, cd1.e(id));
                            }
                            json = qc4.a.toJson(map);
                        }
                        json.getClass();
                        str = json;
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    QueryBooksByTagResponse queryBooksByTagResponse3 = (QueryBooksByTagResponse) this.$resp$inlined.data;
                    fVar.p((queryBooksByTagResponse3 == null || (books = queryBooksByTagResponse3.getBooks()) == null) ? 0 : books.size(), "result_show", strS, str);
                }
            } else {
                Boxing.boxBoolean(aVar6.f2035i.addAll(arrayListN));
            }
        } else if (this.$isRefresh$inlined) {
            this.this$0.f2035i.clear();
            this.this$0.D.setValue(Boxing.boxInt(4));
        }
        QueryBooksByTagResponse queryBooksByTagResponse4 = (QueryBooksByTagResponse) this.$resp$inlined.data;
        if (queryBooksByTagResponse4 == null || queryBooksByTagResponse4.isFinished() != 1) {
            this.this$0.r.setValue(Boxing.boxBoolean(true));
        } else {
            ObservableArrayList observableArrayList = this.this$0.f2035i;
            com.newleaf.app.android.victor.hall.discover.viewmodel.c.l(CollectionsKt.W(observableArrayList), observableArrayList);
            this.this$0.r.setValue(Boxing.boxBoolean(false));
        }
        return Unit.a;
    }
}
