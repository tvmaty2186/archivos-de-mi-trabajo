package com.newleaf.app.android.victor.search;

import com.newleaf.app.android.victor.base.BaseResp;
import com.newleaf.app.android.victor.base.UIStatus;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.cd1;
import defpackage.f89;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.search.SearchViewModel$reRequestSearch$2", f = "SearchViewModel.kt", i = {2, 2, 2, 2, 2, 2}, l = {160, 161, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE}, m = "invokeSuspend", n = {"ret", "tempList", "searchItems", "listBook", "listSeries", "positionStart"}, nl = {161, 166, 232}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0"}, v = 2)
final class SearchViewModel$reRequestSearch$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $isRefresh;
    final /* synthetic */ int $loadedResultItemCount;
    final /* synthetic */ SearchViewModel.PageType $pageType;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ SearchViewModel this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.search.SearchViewModel$reRequestSearch$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.search.SearchViewModel$reRequestSearch$2$1", f = "SearchViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $isRefresh;
        final /* synthetic */ BaseResp<SearchListBody> $ret;
        final /* synthetic */ List<Object> $tempList;
        int label;
        final /* synthetic */ SearchViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(boolean z, SearchViewModel searchViewModel, BaseResp<SearchListBody> baseResp, List<Object> list, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$isRefresh = z;
            this.this$0 = searchViewModel;
            this.$ret = baseResp;
            this.$tempList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$isRefresh, this.this$0, this.$ret, this.$tempList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            if (this.$isRefresh) {
                SearchViewModel searchViewModel = this.this$0;
                String search = this.$ret.data.getSearch();
                if (search == null) {
                    search = "";
                }
                searchViewModel.getClass();
                searchViewModel.o = search;
                this.this$0.k.clear();
            }
            this.this$0.k.addAll(this.$tempList);
            SearchViewModel searchViewModel2 = this.this$0;
            int i2 = 0;
            searchViewModel2.x = false;
            ObservableArrayList observableArrayList = searchViewModel2.k;
            if (observableArrayList == null || !observableArrayList.isEmpty()) {
                int size = observableArrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    T t = observableArrayList.get(i3);
                    i3++;
                    if ((t instanceof f89) && !((f89) t).e && (i2 = i2 + 1) < 0) {
                        cd1.m();
                        throw null;
                    }
                }
            }
            int total = this.$ret.data.getTotal();
            SearchViewModel searchViewModel3 = this.this$0;
            if (i2 >= total) {
                searchViewModel3.f2322h.setValue(UIStatus.STATE_CLOSE_LOADMORE);
            } else {
                searchViewModel3.f2322h.setValue(UIStatus.STATE_LOAD_MORE_FINISH);
            }
            this.this$0.g.setValue(UIStatus.STATE_HIDE_LOADING);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchViewModel$reRequestSearch$2(SearchViewModel searchViewModel, int i2, boolean z, SearchViewModel.PageType pageType, Continuation<? super SearchViewModel$reRequestSearch$2> continuation) {
        super(2, continuation);
        this.this$0 = searchViewModel;
        this.$loadedResultItemCount = i2;
        this.$isRefresh = z;
        this.$pageType = pageType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchViewModel$reRequestSearch$2(this.this$0, this.$loadedResultItemCount, this.$isRefresh, this.$pageType, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SearchViewModel$reRequestSearch$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0079  */
    /* JADX WARN: Code duplicated, block: B:22:0x0091  */
    /* JADX WARN: Code duplicated, block: B:25:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:27:0x00af  */
    /* JADX WARN: Code duplicated, block: B:29:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:30:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:35:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:39:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:45:0x0117  */
    /* JADX WARN: Code duplicated, block: B:50:0x012d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0133  */
    /* JADX WARN: Code duplicated, block: B:54:0x013d  */
    /* JADX WARN: Code duplicated, block: B:57:0x0153  */
    /* JADX WARN: Code duplicated, block: B:59:0x015b A[LOOP:3: B:55:0x014d->B:59:0x015b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x0177  */
    /* JADX WARN: Code duplicated, block: B:66:0x0199  */
    /* JADX WARN: Code duplicated, block: B:67:0x01af  */
    /* JADX WARN: Code duplicated, block: B:74:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x00f6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x016f A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01ec, code lost:
    
        if (defpackage.ki1.S(r5, r8, r21) == r1) goto L71;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v2, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v13, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v3, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r9v4 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) throws com.newleaf.app.android.victor.net.exception.ErrException, java.io.UnsupportedEncodingException {
        /*
            Method dump skipped, instruction units count: 509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.search.SearchViewModel$reRequestSearch$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
