package com.newleaf.app.android.victor.cmsrn.bundle;

import defpackage.ws1;
import defpackage.zt0;
import io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheetConstant;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lzt0;", "<anonymous>", "(Lws1;)Lzt0;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.bundle.BundleStorageManager$highest$2", f = "BundleStorageManager.kt", i = {1}, l = {149, AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA}, m = "invokeSuspend", n = {"e"}, nl = {151, 155}, s = {"L$1"}, v = 2)
final class BundleStorageManager$highest$2 extends SuspendLambda implements Function2<ws1, Continuation<? super zt0>, Object> {
    final /* synthetic */ String $biz;
    final /* synthetic */ String $entry;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BundleStorageManager$highest$2(String str, String str2, Continuation<? super BundleStorageManager$highest$2> continuation) {
        super(2, continuation);
        this.$biz = str;
        this.$entry = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BundleStorageManager$highest$2(this.$biz, this.$entry, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super zt0> continuation) {
        return ((BundleStorageManager$highest$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:19:0x005b  */
    /* JADX WARN: Code duplicated, block: B:23:0x005a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:24:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:? A[LOOP:0: B:14:0x0042->B:27:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        if (com.newleaf.app.android.victor.cmsrn.bundle.i.d(r6) == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            r3 = 0
            r4 = 2
            if (r1 == 0) goto L25
            if (r1 == r2) goto L21
            if (r1 != r4) goto L1b
            java.lang.Object r1 = r6.L$1
            zt0 r1 = (defpackage.zt0) r1
            java.lang.Object r1 = r6.L$0
            java.util.Iterator r1 = (java.util.Iterator) r1
            kotlin.b.b(r7)
            goto L42
        L1b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r3
        L21:
            kotlin.b.b(r7)
            goto L33
        L25:
            kotlin.b.b(r7)
            com.newleaf.app.android.victor.cmsrn.bundle.i r7 = com.newleaf.app.android.victor.cmsrn.bundle.i.a
            r6.label = r2
            java.lang.Object r7 = com.newleaf.app.android.victor.cmsrn.bundle.i.d(r6)
            if (r7 != r0) goto L33
            goto L6b
        L33:
            com.newleaf.app.android.victor.cmsrn.bundle.i r7 = com.newleaf.app.android.victor.cmsrn.bundle.i.a
            java.lang.String r7 = r6.$biz
            java.lang.String r1 = r6.$entry
            java.util.List r7 = com.newleaf.app.android.victor.cmsrn.bundle.i.j(r7, r1)
            java.util.Iterator r7 = r7.iterator()
            r1 = r7
        L42:
            boolean r7 = r1.hasNext()
            if (r7 == 0) goto L6c
            java.lang.Object r7 = r1.next()
            zt0 r7 = (defpackage.zt0) r7
            com.newleaf.app.android.victor.cmsrn.bundle.i r2 = com.newleaf.app.android.victor.cmsrn.bundle.i.a
            au0 r5 = r7.g()
            boolean r5 = com.newleaf.app.android.victor.cmsrn.bundle.i.r(r7, r5)
            if (r5 == 0) goto L5b
            return r7
        L5b:
            r6.L$0 = r1
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r6.L$1 = r5
            r6.label = r4
            java.lang.Object r7 = com.newleaf.app.android.victor.cmsrn.bundle.i.a(r2, r7, r6)
            if (r7 != r0) goto L42
        L6b:
            return r0
        L6c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.cmsrn.bundle.BundleStorageManager$highest$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
