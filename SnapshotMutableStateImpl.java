package androidx.compose.runtime;

import defpackage.ep9;
import defpackage.fp9;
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
public abstract class SnapshotMutableStateImpl extends kv9 implements ep9 {
    public static final int $stable = 0;

    @NotNull
    private fp9 next;

    @NotNull
    private final gp9 policy;

    public SnapshotMutableStateImpl(Object obj, gp9 gp9Var) {
        this.policy = gp9Var;
        fp9 fp9Var = new fp9(obj);
        if (androidx.compose.runtime.snapshots.c.b.Y() != null) {
            fp9 fp9Var2 = new fp9(obj);
            fp9Var2.a = 1;
            fp9Var.b = fp9Var2;
        }
        this.next = fp9Var;
    }

    public Object component1() {
        return getValue();
    }

    @NotNull
    public Function1<Object, Unit> component2() {
        return new Function1<Object, Unit>() { // from class: androidx.compose.runtime.SnapshotMutableStateImpl.component2.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m63invoke(obj);
                return Unit.a;
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m63invoke(Object obj) {
                SnapshotMutableStateImpl.this.setValue(obj);
            }
        };
    }

    public final Object getDebuggerDisplayValue() {
        return ((fp9) androidx.compose.runtime.snapshots.c.i(this.next)).c;
    }

    @Override // defpackage.jv9
    @NotNull
    public lv9 getFirstStateRecord() {
        return this.next;
    }

    @Override // defpackage.ep9
    @NotNull
    public gp9 getPolicy() {
        return this.policy;
    }

    @Override // defpackage.av9
    public Object getValue() {
        return ((fp9) androidx.compose.runtime.snapshots.c.t(this.next, this)).c;
    }

    @Override // defpackage.jv9
    @Nullable
    public lv9 mergeRecords(@NotNull lv9 lv9Var, @NotNull lv9 lv9Var2, @NotNull lv9 lv9Var3) {
        lv9Var.getClass();
        lv9Var2.getClass();
        lv9Var3.getClass();
        if (getPolicy().h(((fp9) lv9Var2).c, ((fp9) lv9Var3).c)) {
            return lv9Var2;
        }
        getPolicy().getClass();
        return null;
    }

    @Override // defpackage.jv9
    public void prependStateRecord(@NotNull lv9 lv9Var) {
        lv9Var.getClass();
        this.next = (fp9) lv9Var;
    }

    @Override // defpackage.zr6
    public void setValue(Object obj) {
        wo9 wo9VarK;
        fp9 fp9Var = (fp9) androidx.compose.runtime.snapshots.c.i(this.next);
        if (getPolicy().h(fp9Var.c, obj)) {
            return;
        }
        fp9 fp9Var2 = this.next;
        synchronized (androidx.compose.runtime.snapshots.c.c) {
            wo9VarK = androidx.compose.runtime.snapshots.c.k();
            ((fp9) androidx.compose.runtime.snapshots.c.o(fp9Var2, this, wo9VarK, fp9Var)).c = obj;
            Unit unit = Unit.a;
        }
        androidx.compose.runtime.snapshots.c.n(wo9VarK, this);
    }

    @NotNull
    public String toString() {
        return "MutableState(value=" + ((fp9) androidx.compose.runtime.snapshots.c.i(this.next)).c + ")@" + hashCode();
    }

    public static /* synthetic */ void getDebuggerDisplayValue$annotations() {
    }

    public static /* synthetic */ void getValue$annotations() {
    }
}
