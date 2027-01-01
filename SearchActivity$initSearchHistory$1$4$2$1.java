package com.newleaf.app.android.victor.search;

import com.newleaf.app.android.victor.database.SearchHistoryRepository;
import com.newleaf.app.android.victor.search.view.SearchHistoryFlowLayout;
import defpackage.b46;
import defpackage.j2b;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.sr5;
import defpackage.u82;
import defpackage.vd5;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.search.SearchActivity$initSearchHistory$1$4$2$1", f = "SearchActivity.kt", i = {}, l = {645}, m = "invokeSuspend", n = {}, nl = {648}, s = {}, v = 2)
final class SearchActivity$initSearchHistory$1$4$2$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $it;
    final /* synthetic */ vd5 $this_apply;
    int label;
    final /* synthetic */ SearchActivity this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.search.SearchActivity$initSearchHistory$1$4$2$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.search.SearchActivity$initSearchHistory$1$4$2$1$1", f = "SearchActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $it;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$it = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$it, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            SearchHistoryRepository.INSTANCE.getInstance().delete(this.$it);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchActivity$initSearchHistory$1$4$2$1(SearchActivity searchActivity, vd5 vd5Var, String str, Continuation<? super SearchActivity$initSearchHistory$1$4$2$1> continuation) {
        super(2, continuation);
        this.this$0 = searchActivity;
        this.$this_apply = vd5Var;
        this.$it = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchActivity$initSearchHistory$1$4$2$1(this.this$0, this.$this_apply, this.$it, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SearchActivity$initSearchHistory$1$4$2$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            kotlin.b.b(obj);
            pa2 pa2Var = ow2.a;
            u82 u82Var = u82.b;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$it, null);
            this.label = 1;
            if (ki1.S(u82Var, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
        }
        SearchActivity searchActivity = this.this$0;
        SearchHistoryFlowLayout searchHistoryFlowLayout = this.$this_apply.t;
        searchHistoryFlowLayout.getClass();
        String str = this.$it;
        int i3 = SearchActivity.J;
        searchActivity.getClass();
        sr5 sr5VarA = androidx.lifecycle.b.a(searchActivity);
        pa2 pa2Var2 = ow2.a;
        ki1.C(sr5VarA, b46.a, null, new SearchActivity$deleteHistoryItem$1(searchHistoryFlowLayout, searchActivity, str, null), 2);
        return Unit.a;
    }
}
