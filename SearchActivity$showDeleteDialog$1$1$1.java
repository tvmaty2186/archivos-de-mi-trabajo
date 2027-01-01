package com.newleaf.app.android.victor.search;

import com.newleaf.app.android.victor.database.SearchHistoryRepository;
import defpackage.j2b;
import defpackage.m55;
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
@DebugMetadata(c = "com.newleaf.app.android.victor.search.SearchActivity$showDeleteDialog$1$1$1", f = "SearchActivity.kt", i = {1}, l = {715, 725}, m = "invokeSuspend", n = {"historySize"}, nl = {718, 729}, s = {"I$0"}, v = 2)
final class SearchActivity$showDeleteDialog$1$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    int I$0;
    int label;
    final /* synthetic */ SearchActivity this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.search.SearchActivity$showDeleteDialog$1$1$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.search.SearchActivity$showDeleteDialog$1$1$1$1", f = "SearchActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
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
            SearchHistoryRepository.INSTANCE.getInstance().deleteAll();
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchActivity$showDeleteDialog$1$1$1(SearchActivity searchActivity, Continuation<? super SearchActivity$showDeleteDialog$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = searchActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SearchActivity$showDeleteDialog$1$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((SearchActivity$showDeleteDialog$1$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x00a2, code lost:
    
        if (defpackage.ki1.S(r5, r6, r27) == r1) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r28) throws java.lang.Throwable {
        /*
            r27 = this;
            r0 = r27
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L22
            if (r2 == r5) goto L1c
            if (r2 != r4) goto L16
            kotlin.b.b(r28)
            goto La5
        L16:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r0)
            return r3
        L1c:
            kotlin.b.b(r28)
            r2 = r28
            goto L37
        L22:
            kotlin.b.b(r28)
            pa2 r2 = defpackage.ow2.a
            u82 r2 = defpackage.u82.b
            com.newleaf.app.android.victor.search.SearchActivity$showDeleteDialog$1$1$1$historySize$1 r6 = new com.newleaf.app.android.victor.search.SearchActivity$showDeleteDialog$1$1$1$historySize$1
            r6.<init>(r3)
            r0.label = r5
            java.lang.Object r2 = defpackage.ki1.S(r2, r6, r0)
            if (r2 != r1) goto L37
            goto La4
        L37:
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            com.newleaf.app.android.victor.search.SearchActivity r5 = r0.this$0
            int r6 = com.newleaf.app.android.victor.search.SearchActivity.J
            com.newleaf.app.android.victor.base.mvvm.a r5 = r5.D()
            r6 = r5
            com.newleaf.app.android.victor.search.SearchViewModel r6 = (com.newleaf.app.android.victor.search.SearchViewModel) r6
            com.newleaf.app.android.victor.search.SearchViewModel$SearchAction r7 = com.newleaf.app.android.victor.search.SearchViewModel.SearchAction.HISTORY_DELETE_CLICK
            com.newleaf.app.android.victor.search.SearchActivity r5 = r0.this$0
            com.newleaf.app.android.victor.base.mvvm.a r5 = r5.D()
            com.newleaf.app.android.victor.search.SearchViewModel r5 = (com.newleaf.app.android.victor.search.SearchViewModel) r5
            mr6 r5 = r5.l
            java.lang.Object r5 = r5.getValue()
            r9 = r5
            com.newleaf.app.android.victor.search.SearchViewModel$PageType r9 = (com.newleaf.app.android.victor.search.SearchViewModel.PageType) r9
            java.lang.Integer r22 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            com.newleaf.app.android.victor.search.SearchActivity r5 = r0.this$0
            com.newleaf.app.android.victor.base.mvvm.a r5 = r5.D()
            com.newleaf.app.android.victor.search.SearchViewModel r5 = (com.newleaf.app.android.victor.search.SearchViewModel) r5
            long r10 = r5.y
            r26 = 98298(0x17ffa, float:1.37745E-40)
            r8 = 0
            r24 = r10
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r23 = 0
            com.newleaf.app.android.victor.search.SearchViewModel.r(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r26)
            com.newleaf.app.android.victor.search.SearchActivity r5 = r0.this$0
            com.newleaf.app.android.victor.base.mvvm.a r5 = r5.D()
            com.newleaf.app.android.victor.search.SearchViewModel r5 = (com.newleaf.app.android.victor.search.SearchViewModel) r5
            r6 = 0
            r5.x = r6
            pa2 r5 = defpackage.ow2.a
            u82 r5 = defpackage.u82.b
            com.newleaf.app.android.victor.search.SearchActivity$showDeleteDialog$1$1$1$1 r6 = new com.newleaf.app.android.victor.search.SearchActivity$showDeleteDialog$1$1$1$1
            r6.<init>(r3)
            r0.I$0 = r2
            r0.label = r4
            java.lang.Object r2 = defpackage.ki1.S(r5, r6, r0)
            if (r2 != r1) goto La5
        La4:
            return r1
        La5:
            com.newleaf.app.android.victor.search.SearchActivity r0 = r0.this$0
            int r1 = com.newleaf.app.android.victor.search.SearchActivity.J
            com.newleaf.app.android.victor.base.mvvm.a r0 = r0.D()
            com.newleaf.app.android.victor.search.SearchViewModel r0 = (com.newleaf.app.android.victor.search.SearchViewModel) r0
            r0.s()
            kotlin.Unit r0 = kotlin.Unit.a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.search.SearchActivity$showDeleteDialog$1$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
