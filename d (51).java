package androidx.datastore.core;

import java.util.List;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class d extends k {
    public List c;
    public final /* synthetic */ f d;

    public d(f fVar, List list) {
        list.getClass();
        this.d = fVar;
        this.c = CollectionsKt.q0(list);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0062, code lost:
    
        if (r7 == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0071, code lost:
    
        if (r7 == r1) goto L27;
     */
    @Override // androidx.datastore.core.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(kotlin.coroutines.jvm.internal.ContinuationImpl r7) throws androidx.datastore.core.CorruptionException {
        /*
            r6 = this;
            boolean r0 = r7 instanceof androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1
            if (r0 == 0) goto L13
            r0 = r7
            androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1 r0 = (androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1 r0 = new androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$1
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L37
            if (r2 != r4) goto L31
            java.lang.Object r6 = r0.L$0
            androidx.datastore.core.d r6 = (androidx.datastore.core.d) r6
            kotlin.b.b(r7)
            goto L65
        L31:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r3
        L37:
            java.lang.Object r6 = r0.L$0
            androidx.datastore.core.d r6 = (androidx.datastore.core.d) r6
            kotlin.b.b(r7)
            goto L74
        L3f:
            kotlin.b.b(r7)
            java.util.List r7 = r6.c
            androidx.datastore.core.f r2 = r6.d
            if (r7 == 0) goto L68
            boolean r7 = r7.isEmpty()
            if (r7 == 0) goto L4f
            goto L68
        L4f:
            p05 r7 = r2.g()
            androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1 r5 = new androidx.datastore.core.DataStoreImpl$InitDataStore$doRun$initData$1
            r5.<init>(r2, r6, r3)
            r0.L$0 = r6
            r0.label = r4
            androidx.datastore.core.m r7 = (androidx.datastore.core.m) r7
            java.lang.Object r7 = r7.b(r5, r0)
            if (r7 != r1) goto L65
            goto L73
        L65:
            n02 r7 = (defpackage.n02) r7
            goto L76
        L68:
            r0.L$0 = r6
            r0.label = r5
            r7 = 0
            java.lang.Object r7 = androidx.datastore.core.f.f(r2, r7, r0)
            if (r7 != r1) goto L74
        L73:
            return r1
        L74:
            n02 r7 = (defpackage.n02) r7
        L76:
            androidx.datastore.core.f r6 = r6.d
            aa4 r6 = r6.f212h
            r6.q(r7)
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.core.d.a(kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
