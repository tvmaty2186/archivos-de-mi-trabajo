package defpackage;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.e;
import androidx.compose.ui.focus.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class au3 extends ve implements cm6, dm6 {
    public final Function1 c;
    public final ParcelableSnapshotMutableState d;
    public final qb8 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public au3(Function1 function1, Function1 function2) {
        super(function2);
        function2.getClass();
        this.c = function1;
        this.d = e.f(null, ck6.e);
        this.e = f.a;
    }

    public final void J(yt3 yt3Var) {
        yt3Var.getClass();
        this.c.invoke(yt3Var);
        au3 au3Var = (au3) this.d.getValue();
        if (au3Var != null) {
            au3Var.J(yt3Var);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof au3) {
            return Intrinsics.b(this.c, ((au3) obj).c);
        }
        return false;
    }

    @Override // defpackage.dm6
    public final qb8 getKey() {
        return this.e;
    }

    public final int hashCode() {
        return this.c.hashCode();
    }

    @Override // defpackage.cm6
    public final void u(fm6 fm6Var) {
        fm6Var.getClass();
        this.d.setValue((au3) fm6Var.b(f.a));
    }

    @Override // defpackage.dm6
    public final Object getValue() {
        return this;
    }
}
