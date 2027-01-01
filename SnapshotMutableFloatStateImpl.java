package androidx.compose.runtime;

import defpackage.bp9;
import defpackage.ck6;
import defpackage.ep9;
import defpackage.fr6;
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
public abstract class SnapshotMutableFloatStateImpl extends kv9 implements fr6, ep9 {
    public static final int $stable = 0;

    @NotNull
    private bp9 next;

    public SnapshotMutableFloatStateImpl(float f) {
        bp9 bp9Var = new bp9(f);
        if (androidx.compose.runtime.snapshots.c.b.Y() != null) {
            bp9 bp9Var2 = new bp9(f);
            bp9Var2.a = 1;
            bp9Var.b = bp9Var2;
        }
        this.next = bp9Var;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: merged with bridge method [inline-methods] */
    public Float m60component1() {
        return Float.valueOf(getFloatValue());
    }

    @NotNull
    public Function1<Float, Unit> component2() {
        return new Function1<Float, Unit>() { // from class: androidx.compose.runtime.SnapshotMutableFloatStateImpl.component2.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).floatValue());
                return Unit.a;
            }

            public final void invoke(float f) {
                SnapshotMutableFloatStateImpl.this.setFloatValue(f);
            }
        };
    }

    @Override // defpackage.jv9
    @NotNull
    public lv9 getFirstStateRecord() {
        return this.next;
    }

    @Override // defpackage.fr6
    public float getFloatValue() {
        return ((bp9) androidx.compose.runtime.snapshots.c.t(this.next, this)).c;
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
        if (((bp9) lv9Var2).c == ((bp9) lv9Var3).c) {
            return lv9Var2;
        }
        return null;
    }

    @Override // defpackage.jv9
    public void prependStateRecord(@NotNull lv9 lv9Var) {
        lv9Var.getClass();
        this.next = (bp9) lv9Var;
    }

    @Override // defpackage.fr6
    public void setFloatValue(float f) {
        wo9 wo9VarK;
        bp9 bp9Var = (bp9) androidx.compose.runtime.snapshots.c.i(this.next);
        if (bp9Var.c == f) {
            return;
        }
        bp9 bp9Var2 = this.next;
        synchronized (androidx.compose.runtime.snapshots.c.c) {
            wo9VarK = androidx.compose.runtime.snapshots.c.k();
            ((bp9) androidx.compose.runtime.snapshots.c.o(bp9Var2, this, wo9VarK, bp9Var)).c = f;
            Unit unit = Unit.a;
        }
        androidx.compose.runtime.snapshots.c.n(wo9VarK, this);
    }

    @NotNull
    public String toString() {
        return "MutableFloatState(value=" + ((bp9) androidx.compose.runtime.snapshots.c.i(this.next)).c + ")@" + hashCode();
    }
}
