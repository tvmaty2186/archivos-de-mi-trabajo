package com.moloco.sdk.internal;

import defpackage.al1;
import defpackage.hw6;
import defpackage.kd1;
import defpackage.uj0;
import defpackage.xi7;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class q implements Function2 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ com.moloco.sdk.internal.ortb.model.d b;

    public q(com.moloco.sdk.internal.ortb.model.d dVar, boolean z) {
        this.a = z;
        this.b = dVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        androidx.compose.runtime.internal.a aVarS;
        com.moloco.sdk.internal.ortb.model.f0 f0Var;
        ((Number) obj2).intValue();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) ((al1) obj);
        dVar.O(-874204308);
        if (this.a || (f0Var = this.b.e) == null) {
            aVarS = null;
        } else {
            uj0 uj0VarA = r.a(f0Var.d, f0Var.e);
            float f = f0Var.c;
            xi7 xi7Var = new xi7(f, f, f, f);
            String str = f0Var.a;
            long j = f0Var.f;
            kd1 kd1Var = f0Var.g;
            long j2 = kd1Var != null ? kd1Var.a : k0.a;
            String str2 = f0Var.b;
            dVar.O(959702933);
            aVarS = hw6.S(dVar, -927135997, new j0(uj0VarA, xi7Var, str2, str, j, j2));
            dVar.p(false);
        }
        dVar.p(false);
        return aVarS;
    }
}
