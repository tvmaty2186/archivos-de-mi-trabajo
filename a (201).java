package androidx.compose.ui.graphics.vector;

import android.graphics.PathMeasure;
import defpackage.a1b;
import defpackage.cm;
import defpackage.cm7;
import defpackage.cza;
import defpackage.dm;
import defpackage.gz9;
import defpackage.h03;
import defpackage.lb0;
import defpackage.oc2;
import defpackage.ss0;
import defpackage.vc7;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends cza {
    public ss0 b;
    public float f;
    public ss0 g;
    public float k;
    public float m;
    public gz9 q;
    public float c = 1.0f;
    public List d = a1b.a;
    public float e = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f135h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f136i = 0;
    public float j = 4.0f;
    public float l = 1.0f;
    public boolean n = true;
    public boolean o = true;
    public boolean p = true;
    public final cm r = lb0.a();
    public final cm s = lb0.a();
    public final Lazy t = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0<cm7>() { // from class: androidx.compose.ui.graphics.vector.PathComponent$pathMeasure$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final cm7 invoke() {
            return new dm(new PathMeasure());
        }
    });
    public final oc2 u = new oc2(7);

    @Override // defpackage.cza
    public final void a(h03 h03Var) {
        h03 h03Var2;
        gz9 gz9Var;
        h03Var.getClass();
        if (this.n) {
            oc2 oc2Var = this.u;
            ((ArrayList) oc2Var.d).clear();
            cm cmVar = this.r;
            cmVar.c();
            List list = this.d;
            list.getClass();
            ((ArrayList) oc2Var.d).addAll(list);
            oc2Var.t(cmVar);
            e();
        } else if (this.p) {
            e();
        }
        this.n = false;
        this.p = false;
        ss0 ss0Var = this.b;
        cm cmVar2 = this.s;
        if (ss0Var != null) {
            h03Var2 = h03Var;
            h03.h(h03Var2, cmVar2, ss0Var, this.c, null, 56);
        } else {
            h03Var2 = h03Var;
        }
        ss0 ss0Var2 = this.g;
        if (ss0Var2 != null) {
            gz9 gz9Var2 = this.q;
            if (this.o || gz9Var2 == null) {
                gz9 gz9Var3 = new gz9(this.f135h, this.f136i, this.f, this.j, 16);
                this.q = gz9Var3;
                this.o = false;
                gz9Var = gz9Var3;
            } else {
                gz9Var = gz9Var2;
            }
            h03.h(h03Var2, cmVar2, ss0Var2, this.e, gz9Var, 48);
        }
    }

    public final void e() {
        cm cmVar = this.s;
        cmVar.c();
        float f = this.k;
        cm cmVar2 = this.r;
        if (f == 0.0f && this.l == 1.0f) {
            long j = vc7.b;
            cmVar.getClass();
            cmVar2.getClass();
            cmVar.a.addPath(cmVar2.a, vc7.b(j), vc7.c(j));
            return;
        }
        Lazy lazy = this.t;
        ((dm) ((cm7) lazy.getValue())).a.setPath(cmVar2 != null ? cmVar2.a : null, false);
        float length = ((dm) ((cm7) lazy.getValue())).a.getLength();
        float f2 = this.k;
        float f3 = this.m;
        float f4 = ((f2 + f3) % 1.0f) * length;
        float f5 = ((this.l + f3) % 1.0f) * length;
        if (f4 <= f5) {
            ((dm) ((cm7) lazy.getValue())).a(f4, f5, cmVar);
        } else {
            ((dm) ((cm7) lazy.getValue())).a(f4, length, cmVar);
            ((dm) ((cm7) lazy.getValue())).a(0.0f, f5, cmVar);
        }
    }

    public final String toString() {
        return this.r.toString();
    }
}
