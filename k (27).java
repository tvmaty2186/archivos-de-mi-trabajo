package androidx.compose.material;

import defpackage.aaa;
import defpackage.aw9;
import defpackage.be1;
import defpackage.i9a;
import defpackage.kd1;
import defpackage.m9a;
import defpackage.mv3;
import defpackage.o9a;
import defpackage.ona;
import defpackage.ov3;
import defpackage.pv3;
import defpackage.qx5;
import defpackage.sk7;
import defpackage.ug9;
import defpackage.uu3;
import defpackage.vh0;
import defpackage.wq9;
import defpackage.xaa;
import defpackage.z8a;
import defpackage.z9a;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k {
    public static final aw9 a = new aw9(new Function0<ona>() { // from class: androidx.compose.material.TypographyKt$LocalTypography$1
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ona invoke() {
            return new ona(16383, null);
        }
    });

    public static final xaa a(xaa xaaVar, uu3 uu3Var) {
        wq9 wq9Var = xaaVar.a;
        uu3 uu3Var2 = wq9Var.f;
        androidx.compose.ui.text.style.a aVar = wq9Var.a;
        if (uu3Var2 != null) {
            return xaaVar;
        }
        long jA = aVar.a();
        long j = wq9Var.b;
        pv3 pv3Var = wq9Var.c;
        mv3 mv3Var = wq9Var.d;
        ov3 ov3Var = wq9Var.e;
        String str = wq9Var.g;
        long j2 = wq9Var.f4514h;
        vh0 vh0Var = wq9Var.f4515i;
        z9a z9aVar = wq9Var.j;
        qx5 qx5Var = wq9Var.k;
        long j3 = wq9Var.l;
        i9a i9aVar = wq9Var.m;
        ug9 ug9Var = wq9Var.n;
        sk7 sk7Var = xaaVar.b;
        z8a z8aVar = sk7Var.a;
        m9a m9aVar = sk7Var.b;
        long j4 = sk7Var.c;
        aaa aaaVar = sk7Var.d;
        androidx.compose.ui.text.style.a be1Var = aVar;
        if (!kd1.b(jA, be1Var.a())) {
            be1Var = jA != kd1.f3479i ? new be1(jA) : o9a.a;
        }
        return new xaa(new wq9(be1Var, j, pv3Var, mv3Var, ov3Var, uu3Var, str, j2, vh0Var, z9aVar, qx5Var, j3, i9aVar, ug9Var), new sk7(z8aVar, m9aVar, j4, aaaVar, null), 0);
    }
}
