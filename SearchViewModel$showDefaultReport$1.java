package com.newleaf.app.android.victor.search;

import com.cms.ad.sdk.cache.SubSlotAdStatusManager;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.database.SearchHistoryRepository;
import defpackage.dd1;
import defpackage.f89;
import defpackage.j2b;
import defpackage.ji1;
import defpackage.m55;
import defpackage.ws1;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.search.SearchViewModel$showDefaultReport$1", f = "SearchViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
final class SearchViewModel$showDefaultReport$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SearchViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchViewModel$showDefaultReport$1(SearchViewModel searchViewModel, Continuation<? super SearchViewModel$showDefaultReport$1> continuation) {
        super(2, continuation);
        this.this$0 = searchViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchViewModel$showDefaultReport$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SearchViewModel$showDefaultReport$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        m55.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            j2b.h("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        kotlin.b.b(obj);
        CopyOnWriteArrayList copyOnWriteArrayList = SearchViewModel.A;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : copyOnWriteArrayList) {
            if (obj2 instanceof SearchTagItem) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(dd1.o(arrayList, 10));
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj3 = arrayList.get(i2);
            i2++;
            SearchTagItem searchTagItem = (SearchTagItem) obj3;
            arrayList2.add(searchTagItem.getPosition() + SubSlotAdStatusManager.SPLIT_S + searchTagItem.getTagName());
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = SearchViewModel.A;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj4 : copyOnWriteArrayList2) {
            if (obj4 instanceof f89) {
                arrayList3.add(obj4);
            }
        }
        ArrayList arrayList4 = new ArrayList(dd1.o(arrayList3, 10));
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj5 = arrayList3.get(i3);
            i3++;
            f89 f89Var = (f89) obj5;
            arrayList4.add(f89Var.a + SubSlotAdStatusManager.SPLIT_S + f89Var.c.getBook_id());
        }
        SearchViewModel searchViewModel = this.this$0;
        searchViewModel.q = arrayList2;
        searchViewModel.r = arrayList4;
        SearchViewModel.SearchAction searchAction = SearchViewModel.SearchAction.DEFAULT_PAGE_SHOW;
        SearchViewModel.PageType pageType = SearchViewModel.PageType.DEFAULT;
        String strO = searchViewModel.p;
        if (strO.length() == 0) {
            strO = ji1.o(R.string.search_page_input_default);
        }
        SearchViewModel.r(searchViewModel, searchAction, null, pageType, strO, SearchViewModel.WordSource.DEFAULT_FILL, arrayList2, arrayList4, null, null, null, null, null, null, null, null, null, Boxing.boxBoolean(SearchHistoryRepository.INSTANCE.getInstance().getHistorySize() > 0), this.this$0.y, 65410);
        return Unit.a;
    }
}
