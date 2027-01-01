package com.newleaf.app.android.victor.rewards.bindemail;

import defpackage.ir3;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c implements ir3 {
    public final /* synthetic */ ir3 a;
    public final /* synthetic */ Function2 b;

    public c(ir3 ir3Var, Function2 function2) {
        this.a = ir3Var;
        this.b = function2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c2, code lost:
    
        if (r9.emit(r10, r0) == r1) goto L22;
     */
    @Override // defpackage.ir3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object emit(java.lang.Object r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeActivity$countdown$$inlined$map$1$2$1
            if (r0 == 0) goto L13
            r0 = r10
            com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeActivity$countdown$$inlined$map$1$2$1 r0 = (com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeActivity$countdown$$inlined$map$1$2$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeActivity$countdown$$inlined$map$1$2$1 r0 = new com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeActivity$countdown$$inlined$map$1$2$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = defpackage.m55.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L56
            if (r2 == r5) goto L3c
            if (r2 != r4) goto L36
            java.lang.Object r8 = r0.L$3
            ir3 r8 = (defpackage.ir3) r8
            java.lang.Object r8 = r0.L$1
            com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeActivity$countdown$$inlined$map$1$2$1 r8 = (com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeActivity$countdown$$inlined$map$1$2$1) r8
            kotlin.b.b(r10)
            goto Lc5
        L36:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j2b.h(r8)
            return r3
        L3c:
            int r8 = r0.I$0
            java.lang.Object r9 = r0.L$5
            kotlin.coroutines.Continuation r9 = (kotlin.coroutines.Continuation) r9
            java.lang.Object r9 = r0.L$4
            ir3 r9 = (defpackage.ir3) r9
            java.lang.Object r2 = r0.L$3
            ir3 r2 = (defpackage.ir3) r2
            java.lang.Object r5 = r0.L$2
            java.lang.Object r6 = r0.L$1
            com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeActivity$countdown$$inlined$map$1$2$1 r6 = (com.newleaf.app.android.victor.rewards.bindemail.BindEmailCodeActivity$countdown$$inlined$map$1$2$1) r6
            java.lang.Object r7 = r0.L$0
            kotlin.b.b(r10)
            goto L9e
        L56:
            kotlin.b.b(r10)
            r10 = r9
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r10)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r0.L$1 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r0.L$2 = r6
            ir3 r6 = r8.a
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$3 = r7
            r0.L$4 = r6
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r0.L$5 = r7
            r7 = 0
            r0.I$0 = r7
            r0.I$1 = r10
            r0.I$2 = r7
            r0.label = r5
            kotlin.jvm.functions.Function2 r8 = r8.b
            java.lang.Object r10 = r8.invoke(r2, r0)
            if (r10 != r1) goto L98
            goto Lc4
        L98:
            r5 = r9
            r2 = r6
            r8 = r7
            r7 = r5
            r6 = r0
            r9 = r2
        L9e:
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$0 = r7
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r6
            java.lang.Object r5 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r5)
            r0.L$2 = r5
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r2)
            r0.L$3 = r2
            r0.L$4 = r3
            r0.L$5 = r3
            r0.I$0 = r8
            r0.label = r4
            java.lang.Object r8 = r9.emit(r10, r0)
            if (r8 != r1) goto Lc5
        Lc4:
            return r1
        Lc5:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.newleaf.app.android.victor.rewards.bindemail.c.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
