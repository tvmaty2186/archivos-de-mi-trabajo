package com.newleaf.app.android.victor.library.viewmodel;

import androidx.databinding.ObservableArrayList;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.ct6;
import defpackage.eq8;
import defpackage.et6;
import defpackage.hd1;
import defpackage.j2b;
import defpackage.lt8;
import defpackage.m55;
import defpackage.qc4;
import defpackage.ws1;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.MyListBooksViewModel$remove$2", f = "MyListBooksViewModel.kt", i = {1, 2}, l = {Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 141, 149}, m = "invokeSuspend", n = {"response", "response"}, nl = {136, 142, 177}, s = {"L$0", "L$0"}, v = 2)
final class MyListBooksViewModel$remove$2 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $generation;
    final /* synthetic */ String $requestUserId;
    final /* synthetic */ boolean $selectAll;
    final /* synthetic */ Set<String> $selectedIds;
    final /* synthetic */ ct6 $state;
    final /* synthetic */ String $tabKey;
    Object L$0;
    int label;
    final /* synthetic */ c this$0;

    /* JADX INFO: renamed from: com.newleaf.app.android.victor.library.viewmodel.MyListBooksViewModel$remove$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
    @DebugMetadata(c = "com.newleaf.app.android.victor.library.viewmodel.MyListBooksViewModel$remove$2$1", f = "MyListBooksViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $generation;
        final /* synthetic */ boolean $selectAll;
        final /* synthetic */ Set<String> $selectedIds;
        final /* synthetic */ ct6 $state;
        final /* synthetic */ String $tabKey;
        int label;
        final /* synthetic */ c this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ct6 ct6Var, int i2, Set<String> set, String str, boolean z, c cVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$state = ct6Var;
            this.$generation = i2;
            this.$selectedIds = set;
            this.$tabKey = str;
            this.$selectAll = z;
            this.this$0 = cVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$state, this.$generation, this.$selectedIds, this.$tabKey, this.$selectAll, this.this$0, continuation);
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
            ct6 ct6Var = this.$state;
            if (ct6Var.f2571i != this.$generation) {
                return Unit.a;
            }
            ct6Var.f2570h = false;
            lt8.a.l0(Boxing.boxInt(this.$selectedIds.size()), "book_delete", "library_main", qc4.a.toJson(this.$selectedIds.toArray(new String[0])), Intrinsics.b(this.$tabKey, "300") ? "catch_up" : "reserved");
            ct6 ct6Var2 = this.$state;
            ct6Var2.b = 1;
            ct6Var2.d = false;
            ct6Var2.f = false;
            boolean z = this.$selectAll;
            ObservableArrayList observableArrayList = ct6Var2.a;
            if (z) {
                observableArrayList.clear();
                this.$state.c = 0;
            } else {
                hd1.w(new et6(0, this.$selectedIds), observableArrayList);
                ct6 ct6Var3 = this.$state;
                int size = ct6Var3.c - this.$selectedIds.size();
                ct6Var3.c = size >= 0 ? size : 0;
            }
            if (this.$state.c == 0) {
                eq8.a.c(this.$tabKey);
            }
            this.this$0.f2120h.setValue(this.$tabKey);
            this.this$0.j.setValue(this.$tabKey);
            this.this$0.k(this.$tabKey, true);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MyListBooksViewModel$remove$2(String str, boolean z, Set<String> set, String str2, ct6 ct6Var, int i2, c cVar, Continuation<? super MyListBooksViewModel$remove$2> continuation) {
        super(2, continuation);
        this.$tabKey = str;
        this.$selectAll = z;
        this.$selectedIds = set;
        this.$requestUserId = str2;
        this.$state = ct6Var;
        this.$generation = i2;
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MyListBooksViewModel$remove$2(this.$tabKey, this.$selectAll, this.$selectedIds, this.$requestUserId, this.$state, this.$generation, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((MyListBooksViewModel$remove$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c9, code lost:
    
        if (defpackage.ki1.S(r0, r4, r13) == r1) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.library.viewmodel.MyListBooksViewModel$remove$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
