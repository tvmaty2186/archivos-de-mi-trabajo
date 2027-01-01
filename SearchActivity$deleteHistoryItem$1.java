package com.newleaf.app.android.victor.search;

import android.view.View;
import com.newleaf.app.android.victor.search.view.SearchHistoryFlowLayout;
import defpackage.e05;
import defpackage.j2b;
import defpackage.jg8;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.search.SearchActivity$deleteHistoryItem$1", f = "SearchActivity.kt", i = {}, l = {682}, m = "invokeSuspend", n = {}, nl = {685}, s = {}, v = 2)
final class SearchActivity$deleteHistoryItem$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ SearchHistoryFlowLayout $historyList;
    final /* synthetic */ String $words;
    int label;
    final /* synthetic */ SearchActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchActivity$deleteHistoryItem$1(SearchHistoryFlowLayout searchHistoryFlowLayout, SearchActivity searchActivity, String str, Continuation<? super SearchActivity$deleteHistoryItem$1> continuation) {
        super(2, continuation);
        this.$historyList = searchHistoryFlowLayout;
        this.this$0 = searchActivity;
        this.$words = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchActivity$deleteHistoryItem$1(this.$historyList, this.this$0, this.$words, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SearchActivity$deleteHistoryItem$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objS;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            pa2 pa2Var = ow2.a;
            u82 u82Var = u82.b;
            SearchActivity$deleteHistoryItem$1$historyListEmpty$1 searchActivity$deleteHistoryItem$1$historyListEmpty$1 = new SearchActivity$deleteHistoryItem$1$historyListEmpty$1(null);
            this.label = 1;
            objS = ki1.S(u82Var, searchActivity$deleteHistoryItem$1$historyListEmpty$1, this);
            if (objS == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            objS = obj;
        }
        boolean zBooleanValue = ((Boolean) objS).booleanValue();
        IntRange intRangeJ = jg8.j(0, this.$historyList.getChildCount());
        SearchHistoryFlowLayout searchHistoryFlowLayout = this.$historyList;
        String str = this.$words;
        e05 it = intRangeJ.iterator();
        while (it.c) {
            View childAt = searchHistoryFlowLayout.getChildAt(it.nextInt());
            if (Intrinsics.b(childAt != null ? childAt.getTag() : null, str)) {
                childAt.getClass();
                searchHistoryFlowLayout.removeView(childAt);
                searchHistoryFlowLayout.requestLayout();
            }
        }
        if (zBooleanValue) {
            SearchActivity searchActivity = this.this$0;
            int i3 = SearchActivity.J;
            ((SearchViewModel) searchActivity.D()).s();
        }
        SearchActivity searchActivity2 = this.this$0;
        int i4 = SearchActivity.J;
        SearchViewModel.r((SearchViewModel) searchActivity2.D(), SearchViewModel.SearchAction.HISTORY_DELETE_CLICK, null, (SearchViewModel.PageType) ((SearchViewModel) this.this$0.D()).l.getValue(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, ((SearchViewModel) this.this$0.D()).y, 131066);
        return Unit.a;
    }
}
