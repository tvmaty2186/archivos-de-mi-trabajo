package androidx.compose.runtime;

import defpackage.ap9;
import defpackage.ck6;
import defpackage.ep9;
import defpackage.er6;
import defpackage.gp9;
import defpackage.kv9;
import defpackage.lv9;
import defpackage.wo9;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class SnapshotMutableDoubleStateImpl extends kv9 implements er6, ep9 {
    public static final int $stable = 0;

    @NotNull
    private ap9 next;

    public SnapshotMutableDoubleStateImpl(double d) {
        ap9 ap9Var = new ap9(d);
        if (androidx.compose.runtime.snapshots.c.b.Y() != null) {
            ap9 ap9Var2 = new ap9(d);
            ap9Var2.a = 1;
            ap9Var.b = ap9Var2;
        }
        this.next = ap9Var;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: merged with bridge method [inline-methods] */
    public Double m59component1() {
        return Double.valueOf(getDoubleValue());
    }

    @NotNull
    public Function1<Double, Unit> component2() {
        return new Function1<Double, Unit>() { // from class: androidx.compose.runtime.SnapshotMutableDoubleStateImpl.component2.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).doubleValue());
                return Unit.a;
            }

            public final void invoke(double d) {
                SnapshotMutableDoubleStateImpl.this.setDoubleValue(d);
            }
        };
    }

    @Override // defpackage.er6
    public double getDoubleValue() {
        return ((ap9) androidx.compose.runtime.snapshots.c.t(this.next, this)).c;
    }

    @Override // defpackage.jv9
    @NotNull
    public lv9 getFirstStateRecord() {
        return this.next;
    }

    @Override // defpackage.ep9
    @NotNull
    public gp9 getPolicy() {
        return ck6.e;
    }

    @Override // defpackage.jv9
    @Nullable
    public lv9 mergeRecords(@NotNull lv9 lv9Var, @NotNull lv9 lv9Var2, @NotNull lv9 lv9Var3) {
        lv9Var2.getClass();
        lv9Var3.getClass();
        if (((ap9) lv9Var2).c == ((ap9) lv9Var3).c) {
            return lv9Var2;
        }
        return null;
    }

    @Override // defpackage.jv9
    public void prependStateRecord(@NotNull lv9 lv9Var) {
        lv9Var.getClass();
        this.next = (ap9) lv9Var;
    }

    @Override // defpackage.er6
    public void setDoubleValue(double d) {
        wo9 wo9VarK;
        ap9 ap9Var = (ap9) androidx.compose.runtime.snapshots.c.i(this.next);
        if (ap9Var.c == d) {
            return;
        }
        ap9 ap9Var2 = this.next;
        synchronized (androidx.compose.runtime.snapshots.c.c) {
            wo9VarK = androidx.compose.runtime.snapshots.c.k();
            ((ap9) androidx.compose.runtime.snapshots.c.o(ap9Var2, this, wo9VarK, ap9Var)).c = d;
            Unit unit = Unit.a;
        }
        androidx.compose.runtime.snapshots.c.n(wo9VarK, this);
    }

    @NotNull
    public String toString() {
        return "MutableDoubleState(value=" + ((ap9) androidx.compose.runtime.snapshots.c.i(this.next)).c + ")@" + hashCode();
    }
}
