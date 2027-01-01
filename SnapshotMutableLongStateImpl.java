package androidx.compose.runtime;

import defpackage.ck6;
import defpackage.dp9;
import defpackage.ep9;
import defpackage.gp9;
import defpackage.kv9;
import defpackage.lv9;
import defpackage.or6;
import defpackage.wo9;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class SnapshotMutableLongStateImpl extends kv9 implements or6, ep9 {
    public static final int $stable = 0;

    @NotNull
    private dp9 next;

    public SnapshotMutableLongStateImpl(long j) {
        dp9 dp9Var = new dp9(j);
        if (androidx.compose.runtime.snapshots.c.b.Y() != null) {
            dp9 dp9Var2 = new dp9(j);
            dp9Var2.a = 1;
            dp9Var.b = dp9Var2;
        }
        this.next = dp9Var;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: merged with bridge method [inline-methods] */
    public Long m62component1() {
        return Long.valueOf(getLongValue());
    }

    @NotNull
    public Function1<Long, Unit> component2() {
        return new Function1<Long, Unit>() { // from class: androidx.compose.runtime.SnapshotMutableLongStateImpl.component2.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).longValue());
                return Unit.a;
            }

            public final void invoke(long j) {
                SnapshotMutableLongStateImpl.this.setLongValue(j);
            }
        };
    }

    @Override // defpackage.jv9
    @NotNull
    public lv9 getFirstStateRecord() {
        return this.next;
    }

    @Override // defpackage.or6
    public long getLongValue() {
        return ((dp9) androidx.compose.runtime.snapshots.c.t(this.next, this)).c;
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
        if (((dp9) lv9Var2).c == ((dp9) lv9Var3).c) {
            return lv9Var2;
        }
        return null;
    }

    @Override // defpackage.jv9
    public void prependStateRecord(@NotNull lv9 lv9Var) {
        lv9Var.getClass();
        this.next = (dp9) lv9Var;
    }

    @Override // defpackage.or6
    public void setLongValue(long j) {
        wo9 wo9VarK;
        dp9 dp9Var = (dp9) androidx.compose.runtime.snapshots.c.i(this.next);
        if (dp9Var.c != j) {
            dp9 dp9Var2 = this.next;
            synchronized (androidx.compose.runtime.snapshots.c.c) {
                wo9VarK = androidx.compose.runtime.snapshots.c.k();
                ((dp9) androidx.compose.runtime.snapshots.c.o(dp9Var2, this, wo9VarK, dp9Var)).c = j;
                Unit unit = Unit.a;
            }
            androidx.compose.runtime.snapshots.c.n(wo9VarK, this);
        }
    }

    @NotNull
    public String toString() {
        return "MutableLongState(value=" + ((dp9) androidx.compose.runtime.snapshots.c.i(this.next)).c + ")@" + hashCode();
    }
}
