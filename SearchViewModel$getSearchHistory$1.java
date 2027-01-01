package com.newleaf.app.android.victor.search;

import com.bytedance.sdk.openadsdk.TTAdConstant;
import defpackage.h89;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.mr6;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.search.SearchViewModel$getSearchHistory$1", f = "SearchViewModel.kt", i = {}, l = {TTAdConstant.IMAGE_CODE}, m = "invokeSuspend", n = {}, nl = {TTAdConstant.VIDEO_URL_CODE}, s = {}, v = 2)
final class SearchViewModel$getSearchHistory$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SearchViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchViewModel$getSearchHistory$1(SearchViewModel searchViewModel, Continuation<? super SearchViewModel$getSearchHistory$1> continuation) {
        super(2, continuation);
        this.this$0 = searchViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchViewModel$getSearchHistory$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SearchViewModel$getSearchHistory$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0060 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0062  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            pa2 pa2Var = ow2.a;
            u82 u82Var = u82.b;
            SearchViewModel$getSearchHistory$1$searchHistoryList$1 searchViewModel$getSearchHistory$1$searchHistoryList$1 = new SearchViewModel$getSearchHistory$1$searchHistoryList$1(null);
            this.label = 1;
            obj = ki1.S(u82Var, searchViewModel$getSearchHistory$1$searchHistoryList$1, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        List list = (List) obj;
        boolean z = CollectionsKt.R(0, this.this$0.k) instanceof h89;
        if (list != null) {
            List list2 = list;
            if (!list2.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(list2);
                h89 h89Var = new h89(arrayList);
                SearchViewModel searchViewModel = this.this$0;
                if (z) {
                    searchViewModel.k.set(0, h89Var);
                } else {
                    searchViewModel.k.add(0, h89Var);
                }
            } else if (z) {
                this.this$0.k.remove(0);
            }
        } else if (z) {
            this.this$0.k.remove(0);
        }
        mr6 mr6Var = this.this$0.j;
        Unit unit = Unit.a;
        mr6Var.setValue(unit);
        return unit;
    }
}
