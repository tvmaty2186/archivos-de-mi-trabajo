package com.crazymaple.reelshort.common.pay;

import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import defpackage.ws1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "", "<anonymous>", "(Lws1;)V"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.crazymaple.reelshort.common.pay.BookRechargeDialog$initView$3$1$1", f = "BookRechargeDialog.kt", i = {0, 1}, l = {194, 197}, m = "invokeSuspend", n = {"count", "count"}, nl = {195, 198}, s = {"I$0", "I$0"}, v = 2)
final class BookRechargeDialog$initView$3$1$1 extends SuspendLambda implements Function2<ws1, Continuation<? super Unit>, Object> {
    final /* synthetic */ MaxHeightRecyclerView $recyclerView;
    int I$0;
    int label;
    final /* synthetic */ BookRechargeDialog this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookRechargeDialog$initView$3$1$1(MaxHeightRecyclerView maxHeightRecyclerView, BookRechargeDialog bookRechargeDialog, Continuation<? super BookRechargeDialog$initView$3$1$1> continuation) {
        super(2, continuation);
        this.$recyclerView = maxHeightRecyclerView;
        this.this$0 = bookRechargeDialog;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BookRechargeDialog$initView$3$1$1(this.$recyclerView, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super Unit> continuation) {
        return ((BookRechargeDialog$initView$3$1$1) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x003e  */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0039, code lost:
    
        if (defpackage.l8c.e(50, r8) == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0048, code lost:
    
        if (defpackage.l8c.e(200, r8) == r0) goto L21;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0039 -> B:18:0x003c). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 0
            r3 = 0
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L20
            if (r1 == r5) goto L1a
            if (r1 != r4) goto L14
            kotlin.b.b(r9)
            goto L4b
        L14:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r2
        L1a:
            int r1 = r8.I$0
            kotlin.b.b(r9)
            goto L3c
        L20:
            kotlin.b.b(r9)
            r1 = r3
        L24:
            com.newleaf.app.android.victor.view.MaxHeightRecyclerView r9 = r8.$recyclerView
            boolean r9 = r9.isComputingLayout()
            if (r9 == 0) goto L3e
            r9 = 4
            if (r1 >= r9) goto L3e
            r8.I$0 = r1
            r8.label = r5
            r6 = 50
            java.lang.Object r9 = defpackage.l8c.e(r6, r8)
            if (r9 != r0) goto L3c
            goto L4a
        L3c:
            int r1 = r1 + r5
            goto L24
        L3e:
            r8.I$0 = r1
            r8.label = r4
            r4 = 200(0xc8, double:9.9E-322)
            java.lang.Object r9 = defpackage.l8c.e(r4, r8)
            if (r9 != r0) goto L4b
        L4a:
            return r0
        L4b:
            com.crazymaple.reelshort.common.pay.BookRechargeDialog r9 = r8.this$0
            com.newleaf.app.android.victor.view.MaxHeightRecyclerView r8 = r8.$recyclerView
            r9.getClass()
            androidx.recyclerview.widget.v r8 = r8.getLayoutManager()
            boolean r9 = r8 instanceof androidx.recyclerview.widget.LinearLayoutManager
            if (r9 == 0) goto L5d
            r2 = r8
            androidx.recyclerview.widget.LinearLayoutManager r2 = (androidx.recyclerview.widget.LinearLayoutManager) r2
        L5d:
            if (r2 == 0) goto L62
            r2.scrollToPositionWithOffset(r3, r3)
        L62:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.crazymaple.reelshort.common.pay.BookRechargeDialog$initView$3$1$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
