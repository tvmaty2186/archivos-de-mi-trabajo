package androidx.compose.runtime.snapshots;

import defpackage.fn8;
import defpackage.hw6;
import defpackage.lb0;
import defpackage.wo9;
import defpackage.xr6;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends xr6 {
    /* JADX WARN: Illegal instructions before constructor call */
    public a(int i2, b bVar) {
        Function1<Object, Unit> function1;
        synchronized (c.c) {
            final List list = c.f123i;
            function1 = (Function1) CollectionsKt.f0(list);
            function1 = function1 == null ? new Function1<Object, Unit>() { // from class: androidx.compose.runtime.snapshots.GlobalSnapshot$1$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m66invoke(@NotNull Object obj) {
                    List<Function1<Object, Unit>> list2 = list;
                    int size = list2.size();
                    for (int i3 = 0; i3 < size; i3++) {
                        list2.get(i3).invoke(obj);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    m66invoke(obj);
                    return Unit.a;
                }
            } : function1;
        }
        super(i2, bVar, null, function1);
    }

    @Override // defpackage.xr6
    public final xr6 B(final Function1 function1, final Function1 function2) {
        return (xr6) ((wo9) c.f(new SnapshotKt$takeNewSnapshot$1(new Function1<b, xr6>() { // from class: androidx.compose.runtime.snapshots.GlobalSnapshot$takeNestedMutableSnapshot$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final xr6 invoke(@NotNull b bVar) {
                int i2;
                synchronized (c.c) {
                    i2 = c.e;
                    c.e = i2 + 1;
                }
                return new xr6(i2, bVar, function1, function2);
            }
        })));
    }

    @Override // defpackage.xr6, defpackage.wo9
    public final void c() {
        synchronized (c.c) {
            int i2 = this.d;
            if (i2 >= 0) {
                c.u(i2);
                this.d = -1;
            }
            Unit unit = Unit.a;
        }
    }

    @Override // defpackage.xr6, defpackage.wo9
    public final void k() {
        hw6.t0();
        throw null;
    }

    @Override // defpackage.xr6, defpackage.wo9
    public final void l() {
        hw6.t0();
        throw null;
    }

    @Override // defpackage.xr6, defpackage.wo9
    public final void m() {
        c.a();
    }

    @Override // defpackage.xr6, defpackage.wo9
    public final wo9 t(final Function1 function1) {
        return (wo9) c.f(new SnapshotKt$takeNewSnapshot$1(new Function1<b, fn8>() { // from class: androidx.compose.runtime.snapshots.GlobalSnapshot$takeNestedSnapshot$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final fn8 invoke(@NotNull b bVar) {
                int i2;
                synchronized (c.c) {
                    i2 = c.e;
                    c.e = i2 + 1;
                }
                return new fn8(i2, bVar, function1);
            }
        }));
    }

    @Override // defpackage.xr6
    public final lb0 v() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
