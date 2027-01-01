package androidx.compose.ui.text;

import androidx.compose.ui.unit.LayoutDirection;
import defpackage.aaa;
import defpackage.be1;
import defpackage.i9a;
import defpackage.ju1;
import defpackage.kd1;
import defpackage.l2c;
import defpackage.m9a;
import defpackage.mv3;
import defpackage.o9a;
import defpackage.ov3;
import defpackage.pv3;
import defpackage.qx5;
import defpackage.sk7;
import defpackage.te6;
import defpackage.tk7;
import defpackage.ug9;
import defpackage.uu3;
import defpackage.vh0;
import defpackage.wq9;
import defpackage.xaa;
import defpackage.xq9;
import defpackage.yaa;
import defpackage.z8a;
import defpackage.z9a;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e {
    /* JADX WARN: Code duplicated, block: B:77:0x011a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0121  */
    public static final xaa a(xaa xaaVar, LayoutDirection layoutDirection) {
        int i2;
        int i3;
        aaa aaaVar;
        xaaVar.getClass();
        layoutDirection.getClass();
        wq9 wq9Var = xaaVar.a;
        int i4 = xq9.e;
        wq9Var.getClass();
        androidx.compose.ui.text.style.a aVar = wq9Var.a;
        long j = wq9Var.f4514h;
        SpanStyleKt$resolveSpanStyleDefaults$1 spanStyleKt$resolveSpanStyleDefaults$1 = new Function0<androidx.compose.ui.text.style.a>() { // from class: androidx.compose.ui.text.SpanStyleKt$resolveSpanStyleDefaults$1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final androidx.compose.ui.text.style.a invoke() {
                long j2 = xq9.d;
                return j2 != kd1.f3479i ? new be1(j2) : o9a.a;
            }
        };
        aVar.getClass();
        spanStyleKt$resolveSpanStyleDefaults$1.getClass();
        if (aVar.equals(o9a.a)) {
            aVar = (androidx.compose.ui.text.style.a) spanStyleKt$resolveSpanStyleDefaults$1.invoke();
        }
        androidx.compose.ui.text.style.a aVar2 = aVar;
        long j2 = wq9Var.b;
        if (ju1.E(j2)) {
            j2 = xq9.a;
        }
        pv3 pv3Var = wq9Var.c;
        if (pv3Var == null) {
            pv3Var = pv3.d;
        }
        pv3 pv3Var2 = pv3Var;
        mv3 mv3Var = wq9Var.d;
        mv3 mv3Var2 = new mv3(mv3Var != null ? mv3Var.a : 0);
        ov3 ov3Var = wq9Var.e;
        if (ov3Var != null) {
            i2 = ov3Var.a;
            i3 = 1;
        } else {
            i2 = 1;
            i3 = 1;
        }
        ov3 ov3Var2 = new ov3(i2);
        uu3 uu3Var = wq9Var.f;
        if (uu3Var == null) {
            uu3Var = uu3.a;
        }
        String str = wq9Var.g;
        if (str == null) {
            str = "";
        }
        if (ju1.E(j)) {
            j = xq9.b;
        }
        long j3 = j;
        vh0 vh0Var = wq9Var.f4515i;
        vh0 vh0Var2 = new vh0(vh0Var != null ? vh0Var.a : 0.0f);
        z9a z9aVar = wq9Var.j;
        if (z9aVar == null) {
            z9aVar = z9a.c;
        }
        z9a z9aVar2 = z9aVar;
        qx5 qx5VarG0 = wq9Var.k;
        if (qx5VarG0 == null) {
            qx5VarG0 = te6.g0();
        }
        qx5 qx5Var = qx5VarG0;
        long j4 = wq9Var.l;
        if (j4 == kd1.f3479i) {
            j4 = xq9.c;
        }
        long j5 = j4;
        i9a i9aVar = wq9Var.m;
        if (i9aVar == null) {
            i9aVar = i9a.b;
        }
        i9a i9aVar2 = i9aVar;
        ug9 ug9Var = wq9Var.n;
        if (ug9Var == null) {
            ug9Var = ug9.d;
        }
        ug9 ug9Var2 = ug9Var;
        int i5 = i3;
        wq9 wq9Var2 = new wq9(aVar2, j2, pv3Var2, mv3Var2, ov3Var2, uu3Var, str, j3, vh0Var2, z9aVar2, qx5Var, j5, i9aVar2, ug9Var2);
        sk7 sk7Var = xaaVar.b;
        int i6 = tk7.b;
        sk7Var.getClass();
        z8a z8aVar = sk7Var.a;
        int i7 = 5;
        long j6 = sk7Var.c;
        z8a z8aVar2 = new z8a(z8aVar != null ? z8aVar.a : 5);
        m9a m9aVar = sk7Var.b;
        if (m9aVar != null && m9aVar.a == 3) {
            int i8 = yaa.$EnumSwitchMapping$0[layoutDirection.ordinal()];
            if (i8 == i5) {
                i7 = 4;
            } else if (i8 != 2) {
                l2c.g();
                return null;
            }
        } else {
            if (m9aVar == null) {
                int i9 = yaa.$EnumSwitchMapping$0[layoutDirection.ordinal()];
                if (i9 == i5) {
                    i7 = i5;
                } else {
                    if (i9 != 2) {
                        l2c.g();
                        return null;
                    }
                    i7 = 2;
                }
                m9a m9aVar2 = new m9a(i7);
                if (ju1.E(j6)) {
                    j6 = tk7.a;
                }
                long j7 = j6;
                aaaVar = sk7Var.d;
                if (aaaVar == null) {
                    aaaVar = aaa.c;
                }
                return new xaa(wq9Var2, new sk7(z8aVar2, m9aVar2, j7, aaaVar, null), 0);
            }
            i7 = m9aVar.a;
        }
        m9a m9aVar3 = new m9a(i7);
        if (ju1.E(j6)) {
            j6 = tk7.a;
        }
        long j8 = j6;
        aaaVar = sk7Var.d;
        if (aaaVar == null) {
            aaaVar = aaa.c;
        }
        return new xaa(wq9Var2, new sk7(z8aVar2, m9aVar3, j8, aaaVar, null), 0);
    }
}
