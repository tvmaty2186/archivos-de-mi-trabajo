package androidx.compose.runtime;

import defpackage.ck6;
import defpackage.cp9;
import defpackage.ep9;
import defpackage.gp9;
import defpackage.jr6;
import defpackage.kv9;
import defpackage.lv9;
import defpackage.wo9;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class SnapshotMutableIntStateImpl extends kv9 implements jr6, ep9 {
    public static final int $stable = 0;

    @NotNull
    private cp9 next;

    public SnapshotMutableIntStateImpl(int i2) {
        cp9 cp9Var = new cp9(i2);
        if (androidx.compose.runtime.snapshots.c.b.Y() != null) {
            cp9 cp9Var2 = new cp9(i2);
            cp9Var2.a = 1;
            cp9Var.b = cp9Var2;
        }
        this.next = cp9Var;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: merged with bridge method [inline-methods] */
    public Integer m61component1() {
        return Integer.valueOf(getIntValue());
    }

    @NotNull
    public Function1<Integer, Unit> component2() {
        return new Function1<Integer, Unit>() { // from class: androidx.compose.runtime.SnapshotMutableIntStateImpl.component2.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return Unit.a;
            }

            public final void invoke(int i2) {
                SnapshotMutableIntStateImpl.this.setIntValue(i2);
            }
        };
    }

    public final int getDebuggerDisplayValue() {
        return ((cp9) androidx.compose.runtime.snapshots.c.i(this.next)).c;
    }

    @Override // defpackage.jv9
    @NotNull
    public lv9 getFirstStateRecord() {
        return this.next;
    }

    @Override // defpackage.jr6
    public int getIntValue() {
        return ((cp9) androidx.compose.runtime.snapshots.c.t(this.next, this)).c;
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
        if (((cp9) lv9Var2).c == ((cp9) lv9Var3).c) {
            return lv9Var2;
        }
        return null;
    }

    @Override // defpackage.jv9
    public void prependStateRecord(@NotNull lv9 lv9Var) {
        lv9Var.getClass();
        this.next = (cp9) lv9Var;
    }

    @Override // defpackage.jr6
    public void setIntValue(int i2) {
        wo9 wo9VarK;
        cp9 cp9Var = (cp9) androidx.compose.runtime.snapshots.c.i(this.next);
        if (cp9Var.c != i2) {
            cp9 cp9Var2 = this.next;
            synchronized (androidx.compose.runtime.snapshots.c.c) {
                wo9VarK = androidx.compose.runtime.snapshots.c.k();
                ((cp9) androidx.compose.runtime.snapshots.c.o(cp9Var2, this, wo9VarK, cp9Var)).c = i2;
                Unit unit = Unit.a;
            }
            androidx.compose.runtime.snapshots.c.n(wo9VarK, this);
        }
    }

    @NotNull
    public String toString() {
        return "MutableIntState(value=" + ((cp9) androidx.compose.runtime.snapshots.c.i(this.next)).c + ")@" + hashCode();
    }

    public static /* synthetic */ void getDebuggerDisplayValue$annotations() {
    }
}
