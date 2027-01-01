package androidx.room.coroutines;

import androidx.work.impl.WorkDatabase_Impl;
import defpackage.ir3;
import defpackage.op0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements ir3 {
    public final /* synthetic */ ir3 a;
    public final /* synthetic */ WorkDatabase_Impl b;
    public final /* synthetic */ op0 c;

    public b(ir3 ir3Var, WorkDatabase_Impl workDatabase_Impl, op0 op0Var) {
        this.a = ir3Var;
        this.b = workDatabase_Impl;
        this.c = op0Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        if (r6.emit(r8, r0) == r1) goto L22;
     */
    @Override // defpackage.ir3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2$1
            if (r0 == 0) goto L13
            r0 = r8
            androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2$1 r0 = (androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2$1 r0 = new androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1$2$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.b.b(r8)
            goto L5e
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r6)
            return r3
        L33:
            java.lang.Object r6 = r0.L$0
            ir3 r6 = (defpackage.ir3) r6
            kotlin.b.b(r8)
            goto L53
        L3b:
            kotlin.b.b(r8)
            java.util.Set r7 = (java.util.Set) r7
            ir3 r7 = r6.a
            r0.L$0 = r7
            r0.label = r5
            androidx.work.impl.WorkDatabase_Impl r8 = r6.b
            r2 = 0
            op0 r6 = r6.c
            java.lang.Object r8 = androidx.room.util.a.c(r8, r5, r2, r6, r0)
            if (r8 != r1) goto L52
            goto L5d
        L52:
            r6 = r7
        L53:
            r0.L$0 = r3
            r0.label = r4
            java.lang.Object r6 = r6.emit(r8, r0)
            if (r6 != r1) goto L5e
        L5d:
            return r1
        L5e:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.coroutines.b.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
