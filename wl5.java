package defpackage;

import android.view.KeyEvent;
import androidx.compose.ui.focus.d;
import androidx.compose.ui.input.key.a;
import androidx.compose.ui.node.e;
import androidx.compose.ui.node.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class wl5 implements cm6, dm6, re7 {
    public final Function1 a;
    public d b;
    public wl5 c;
    public e d;

    public wl5(Function1 function1) {
        this.a = function1;
    }

    public final boolean c(KeyEvent keyEvent) {
        Boolean bool = (Boolean) this.a.invoke(new rl5(keyEvent));
        if (Intrinsics.b(bool, Boolean.TRUE)) {
            return bool.booleanValue();
        }
        wl5 wl5Var = this.c;
        if (wl5Var != null) {
            return wl5Var.c(keyEvent);
        }
        return false;
    }

    public final boolean e(KeyEvent keyEvent) {
        wl5 wl5Var = this.c;
        Boolean boolValueOf = wl5Var != null ? Boolean.valueOf(wl5Var.e(keyEvent)) : null;
        if (Intrinsics.b(boolValueOf, Boolean.TRUE)) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // defpackage.dm6
    public final qb8 getKey() {
        return a.a;
    }

    @Override // defpackage.re7
    public final void j(f fVar) {
        fVar.getClass();
        this.d = fVar.e;
    }

    @Override // defpackage.cm6
    public final void u(fm6 fm6Var) {
        es6 es6Var;
        es6 es6Var2;
        fm6Var.getClass();
        d dVar = this.b;
        if (dVar != null && (es6Var2 = dVar.o) != null) {
            es6Var2.k(this);
        }
        d dVar2 = (d) fm6Var.b(androidx.compose.ui.focus.e.a);
        this.b = dVar2;
        if (dVar2 != null && (es6Var = dVar2.o) != null) {
            es6Var.b(this);
        }
        this.c = (wl5) fm6Var.b(a.a);
    }

    @Override // defpackage.dm6
    public final Object getValue() {
        return this;
    }
}
