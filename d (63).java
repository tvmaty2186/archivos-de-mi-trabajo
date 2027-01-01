package androidx.compose.ui.focus;

import androidx.compose.ui.platform.i;
import defpackage.au3;
import defpackage.bu3;
import defpackage.cm6;
import defpackage.dm6;
import defpackage.du3;
import defpackage.es6;
import defpackage.fm6;
import defpackage.j2b;
import defpackage.jt3;
import defpackage.ju1;
import defpackage.mi7;
import defpackage.ni7;
import defpackage.nt3;
import defpackage.qb8;
import defpackage.re7;
import defpackage.rt3;
import defpackage.ut3;
import defpackage.ve;
import defpackage.wl5;
import defpackage.zt3;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends ve implements cm6, dm6, ni7, re7 {
    public static final Function1 p = new Function1<d, Unit>() { // from class: androidx.compose.ui.focus.FocusModifier$Companion$RefreshFocusProperties$1
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((d) obj);
            return Unit.a;
        }

        public final void invoke(@NotNull d dVar) {
            dVar.getClass();
            f.a(dVar);
        }
    };
    public d c;
    public final es6 d;
    public FocusStateImpl e;
    public d f;
    public nt3 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public jt3 f127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public au3 f128i;
    public final zt3 j;
    public du3 k;
    public androidx.compose.ui.node.f l;
    public boolean m;
    public wl5 n;
    public final es6 o;

    /* JADX WARN: Illegal instructions before constructor call */
    public d(FocusStateImpl focusStateImpl) {
        Function1 function1 = i.a;
        focusStateImpl.getClass();
        function1.getClass();
        super(function1);
        this.d = new es6(new d[16]);
        this.e = focusStateImpl;
        zt3 zt3Var = new zt3();
        zt3Var.a = true;
        bu3 bu3Var = bu3.b;
        zt3Var.b = bu3Var;
        zt3Var.c = bu3Var;
        zt3Var.d = bu3Var;
        zt3Var.e = bu3Var;
        zt3Var.f = bu3Var;
        zt3Var.g = bu3Var;
        zt3Var.f4770h = bu3Var;
        zt3Var.f4771i = bu3Var;
        this.j = zt3Var;
        this.o = new es6(new wl5[16]);
    }

    public final void J(FocusStateImpl focusStateImpl) {
        focusStateImpl.getClass();
        this.e = focusStateImpl;
        nt3 nt3Var = this.g;
        if (nt3Var != null) {
            nt3Var.f();
        }
    }

    @Override // defpackage.dm6
    public final qb8 getKey() {
        return e.a;
    }

    @Override // defpackage.ni7
    public final boolean isValid() {
        return this.c != null;
    }

    @Override // defpackage.re7
    public final void j(androidx.compose.ui.node.f fVar) {
        fVar.getClass();
        boolean z = this.l == null;
        this.l = fVar;
        if (z) {
            f.a(this);
        }
        if (this.m) {
            this.m = false;
            ju1.V(this);
        }
    }

    @Override // defpackage.cm6
    public final void u(fm6 fm6Var) {
        es6 es6Var;
        es6 es6Var2;
        androidx.compose.ui.node.f fVar;
        androidx.compose.ui.node.e eVar;
        mi7 mi7Var;
        rt3 focusManager;
        fm6Var.getClass();
        d dVar = (d) fm6Var.b(e.a);
        if (!Intrinsics.b(dVar, this.c)) {
            if (dVar == null) {
                int i2 = ut3.$EnumSwitchMapping$0[this.e.ordinal()];
                if ((i2 == 1 || i2 == 2) && (fVar = this.l) != null && (eVar = fVar.e) != null && (mi7Var = eVar.g) != null && (focusManager = mi7Var.getFocusManager()) != null) {
                    ((c) focusManager).a(true);
                }
            }
            d dVar2 = this.c;
            if (dVar2 != null && (es6Var2 = dVar2.d) != null) {
                es6Var2.k(this);
            }
            if (dVar != null && (es6Var = dVar.d) != null) {
                es6Var.b(this);
            }
        }
        this.c = dVar;
        nt3 nt3Var = (nt3) fm6Var.b(b.a);
        if (!Intrinsics.b(nt3Var, this.g)) {
            nt3 nt3Var2 = this.g;
            if (nt3Var2 != null) {
                nt3Var2.h(this);
            }
            if (nt3Var != null) {
                nt3Var.c(this);
            }
        }
        this.g = nt3Var;
        du3 du3Var = (du3) fm6Var.b(g.a);
        if (!Intrinsics.b(du3Var, this.k)) {
            du3 du3Var2 = this.k;
            if (du3Var2 != null) {
                du3Var2.f(this);
            }
            if (du3Var != null) {
                du3Var.c(this);
            }
        }
        this.k = du3Var;
        this.f127h = (jt3) fm6Var.b(androidx.compose.ui.input.rotary.a.a);
        if (fm6Var.b(androidx.compose.ui.layout.b.a) != null) {
            j2b.c();
            return;
        }
        this.n = (wl5) fm6Var.b(androidx.compose.ui.input.key.a.a);
        this.f128i = (au3) fm6Var.b(f.a);
        f.a(this);
    }

    @Override // defpackage.dm6
    public final Object getValue() {
        return this;
    }
}
