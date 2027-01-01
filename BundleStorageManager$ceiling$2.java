package com.newleaf.app.android.victor.cmsrn.bundle;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.ws1;
import defpackage.zt0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lws1;", "Lzt0;", "<anonymous>", "(Lws1;)Lzt0;"}, k = 3, mv = {2, 3, 0})
@DebugMetadata(c = "com.newleaf.app.android.victor.cmsrn.bundle.BundleStorageManager$ceiling$2", f = "BundleStorageManager.kt", i = {1}, l = {Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 134}, m = "invokeSuspend", n = {"e"}, nl = {127, 136}, s = {"L$1"}, v = 2)
final class BundleStorageManager$ceiling$2 extends SuspendLambda implements Function2<ws1, Continuation<? super zt0>, Object> {
    final /* synthetic */ String $biz;
    final /* synthetic */ String $entry;
    final /* synthetic */ String $target;
    Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BundleStorageManager$ceiling$2(String str, String str2, String str3, Continuation<? super BundleStorageManager$ceiling$2> continuation) {
        super(2, continuation);
        this.$biz = str;
        this.$entry = str2;
        this.$target = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BundleStorageManager$ceiling$2(this.$biz, this.$entry, this.$target, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ws1 ws1Var, Continuation<? super zt0> continuation) {
        return ((BundleStorageManager$ceiling$2) create(ws1Var, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:21:0x006f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0062 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x006e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x00a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
    
        if (com.newleaf.app.android.victor.cmsrn.bundle.i.d(r10) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r1 = r10.label
            r2 = 1
            r3 = 0
            r4 = 2
            if (r1 == 0) goto L25
            if (r1 == r2) goto L21
            if (r1 != r4) goto L1b
            java.lang.Object r1 = r10.L$1
            zt0 r1 = (defpackage.zt0) r1
            java.lang.Object r1 = r10.L$0
            java.util.Iterator r1 = (java.util.Iterator) r1
            kotlin.b.b(r11)
            goto L42
        L1b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r10)
            return r3
        L21:
            kotlin.b.b(r11)
            goto L33
        L25:
            kotlin.b.b(r11)
            com.newleaf.app.android.victor.cmsrn.bundle.i r11 = com.newleaf.app.android.victor.cmsrn.bundle.i.a
            r10.label = r2
            java.lang.Object r11 = com.newleaf.app.android.victor.cmsrn.bundle.i.d(r10)
            if (r11 != r0) goto L33
            goto La9
        L33:
            com.newleaf.app.android.victor.cmsrn.bundle.i r11 = com.newleaf.app.android.victor.cmsrn.bundle.i.a
            java.lang.String r11 = r10.$biz
            java.lang.String r1 = r10.$entry
            java.util.List r11 = com.newleaf.app.android.victor.cmsrn.bundle.i.j(r11, r1)
            java.util.Iterator r11 = r11.iterator()
            r1 = r11
        L42:
            boolean r11 = r1.hasNext()
            if (r11 == 0) goto Laa
            java.lang.Object r11 = r1.next()
            zt0 r11 = (defpackage.zt0) r11
            kotlin.text.Regex r2 = defpackage.o1b.a
            java.lang.String r2 = r11.getVersion()
            java.lang.String r5 = r10.$target
            r2.getClass()
            r5.getClass()
            int r2 = defpackage.o1b.a(r2, r5)
            if (r2 > 0) goto L42
            com.newleaf.app.android.victor.cmsrn.bundle.i r2 = com.newleaf.app.android.victor.cmsrn.bundle.i.a
            au0 r5 = r11.g()
            boolean r5 = com.newleaf.app.android.victor.cmsrn.bundle.i.r(r11, r5)
            if (r5 == 0) goto L6f
            return r11
        L6f:
            java.lang.String r5 = r10.$biz
            kotlin.Pair r6 = new kotlin.Pair
            java.lang.String r7 = "biz"
            r6.<init>(r7, r5)
            java.lang.String r5 = r10.$entry
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "entry"
            r7.<init>(r8, r5)
            java.lang.String r5 = r11.getVersion()
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r9 = "version"
            r8.<init>(r9, r5)
            kotlin.Pair[] r5 = new kotlin.Pair[]{r6, r7, r8}
            java.util.Map r5 = kotlin.collections.b.h(r5)
            java.lang.String r6 = "BUNDLE_MD5_MISMATCH"
            defpackage.f6c.M(r6, r5)
            r10.L$0 = r1
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)
            r10.L$1 = r5
            r10.label = r4
            java.lang.Object r11 = com.newleaf.app.android.victor.cmsrn.bundle.i.a(r2, r11, r10)
            if (r11 != r0) goto L42
        La9:
            return r0
        Laa:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.cmsrn.bundle.BundleStorageManager$ceiling$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
