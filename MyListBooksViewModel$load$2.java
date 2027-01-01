package com.newleaf.app.android.victor.library.viewmodel;

import androidx.databinding.ObservableArrayList;
import com.newleaf.app.android.victor.library.bean.LibraryBookBean;
import com.newleaf.app.android.victor.library.bean.MyListBooksResp;
import defpackage.ct6;
import defpackage.j2b;
import defpackage.m55;
import defpackage.ws1;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.MyListBooksViewModel$load$2", f = "MyListBooksViewModel.kt", i = {1, 1}, l = {82, 85}, m = "invokeSuspend", n = {"response", "data"}, nl = {83, 98}, s = {"L$0", "L$1"}, v = 2)
final class MyListBooksViewModel$load$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $generation;
    final /* synthetic */ int $page;
    final /* synthetic */ boolean $refresh;
    final /* synthetic */ ct6 $state;
    final /* synthetic */ String $tabKey;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ c this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.viewmodel.MyListBooksViewModel$load$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.MyListBooksViewModel$load$2$1", f = "MyListBooksViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ MyListBooksResp $data;
        final /* synthetic */ int $generation;
        final /* synthetic */ int $page;
        final /* synthetic */ boolean $refresh;
        final /* synthetic */ ct6 $state;
        final /* synthetic */ String $tabKey;
        int label;
        final /* synthetic */ c this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ct6 ct6Var, int i2, boolean z, MyListBooksResp myListBooksResp, int i3, c cVar, String str, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$state = ct6Var;
            this.$generation = i2;
            this.$refresh = z;
            this.$data = myListBooksResp;
            this.$page = i3;
            this.this$0 = cVar;
            this.$tabKey = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$state, this.$generation, this.$refresh, this.$data, this.$page, this.this$0, this.$tabKey, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List<LibraryBookBean> lists;
            m55.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            kotlin.b.b(obj);
            ct6 ct6Var = this.$state;
            if (ct6Var.f2571i != this.$generation) {
                return Unit.a;
            }
            if (this.$refresh) {
                ct6Var.a.clear();
            }
            ObservableArrayList observableArrayList = this.$state.a;
            List<LibraryBookBean> lists2 = this.$data.getLists();
            if (lists2 == null) {
                lists2 = EmptyList.INSTANCE;
            }
            observableArrayList.addAll(lists2);
            this.$state.c = this.$data.getTotal();
            ct6 ct6Var2 = this.$state;
            ct6Var2.b = this.$page + 1;
            ct6Var2.d = (this.$data.is_finished() == 1 || (lists = this.$data.getLists()) == null || lists.isEmpty()) ? false : true;
            ct6 ct6Var3 = this.$state;
            ct6Var3.e = false;
            ct6Var3.f = true;
            ct6Var3.g = false;
            this.this$0.f2120h.setValue(this.$tabKey);
            this.this$0.j(this.$state);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyListBooksViewModel$load$2(String str, int i2, ct6 ct6Var, int i3, boolean z, c cVar, Continuation<? super MyListBooksViewModel$load$2> continuation) {
        super(2, continuation);
        this.$tabKey = str;
        this.$page = i2;
        this.$state = ct6Var;
        this.$generation = i3;
        this.$refresh = z;
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MyListBooksViewModel$load$2(this.$tabKey, this.$page, this.$state, this.$generation, this.$refresh, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MyListBooksViewModel$load$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0079, code lost:
    
        if (defpackage.ki1.S(r1, r4, r13) == r0) goto L19;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.io.IOException {
        /*
            r13 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r13.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L21
            if (r1 != r3) goto L1b
            java.lang.Object r0 = r13.L$1
            com.newleaf.app.android.victor.library.bean.MyListBooksResp r0 = (com.newleaf.app.android.victor.library.bean.MyListBooksResp) r0
            java.lang.Object r13 = r13.L$0
            com.newleaf.app.android.victor.base.BaseResp r13 = (com.newleaf.app.android.victor.base.BaseResp) r13
            kotlin.b.b(r14)
            goto L7c
        L1b:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r13)
            return r2
        L21:
            kotlin.b.b(r14)
            goto L42
        L25:
            kotlin.b.b(r14)
            n3b r14 = defpackage.qp.c()
            r14.getClass()
            java.lang.String r1 = r13.$tabKey
            int r1 = java.lang.Integer.parseInt(r1)
            int r5 = r13.$page
            r13.label = r4
            r4 = 24
            java.lang.Object r14 = r14.r(r1, r5, r4, r13)
            if (r14 != r0) goto L42
            goto L7b
        L42:
            com.newleaf.app.android.victor.base.BaseResp r14 = (com.newleaf.app.android.victor.base.BaseResp) r14
            boolean r1 = r14.isResponceOk()
            if (r1 == 0) goto L85
            T r1 = r14.data
            r8 = r1
            com.newleaf.app.android.victor.library.bean.MyListBooksResp r8 = (com.newleaf.app.android.victor.library.bean.MyListBooksResp) r8
            if (r8 == 0) goto L7f
            pa2 r1 = defpackage.ow2.a
            yg4 r1 = defpackage.b46.a
            com.newleaf.app.android.victor.library.viewmodel.MyListBooksViewModel$load$2$1 r4 = new com.newleaf.app.android.victor.library.viewmodel.MyListBooksViewModel$load$2$1
            ct6 r5 = r13.$state
            int r6 = r13.$generation
            boolean r7 = r13.$refresh
            int r9 = r13.$page
            com.newleaf.app.android.victor.library.viewmodel.c r10 = r13.this$0
            java.lang.String r11 = r13.$tabKey
            r12 = 0
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r14)
            r13.L$0 = r14
            java.lang.Object r14 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r13.L$1 = r14
            r13.label = r3
            java.lang.Object r13 = defpackage.ki1.S(r1, r4, r13)
            if (r13 != r0) goto L7c
        L7b:
            return r0
        L7c:
            kotlin.Unit r13 = kotlin.Unit.a
            return r13
        L7f:
            java.lang.String r13 = "Empty My List response"
            defpackage.ho3.h(r13)
            return r2
        L85:
            java.lang.String r13 = r14.msg
            defpackage.ho3.h(r13)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.library.viewmodel.MyListBooksViewModel$load$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
