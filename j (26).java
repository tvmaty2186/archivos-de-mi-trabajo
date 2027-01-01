package androidx.compose.ui.node;

import defpackage.es6;
import defpackage.lp9;
import defpackage.ni7;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class j {
    public final androidx.compose.runtime.snapshots.e a;
    public final Function1 b = new Function1<e, Unit>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingMeasure$1
        public final void invoke(@NotNull e eVar) {
            eVar.getClass();
            if (eVar.q()) {
                eVar.y(false);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((e) obj);
            return Unit.a;
        }
    };
    public final Function1 c = new Function1<e, Unit>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayout$1
        public final void invoke(@NotNull e eVar) {
            eVar.getClass();
            if (eVar.q()) {
                eVar.x(false);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((e) obj);
            return Unit.a;
        }
    };
    public final Function1 d = new Function1<e, Unit>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$onCommitAffectingLayoutModifier$1
        public final void invoke(@NotNull e eVar) {
            eVar.getClass();
            if (eVar.q()) {
                eVar.x(false);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((e) obj);
            return Unit.a;
        }
    };

    public j(Function1 function1) {
        this.a = new androidx.compose.runtime.snapshots.e(function1);
    }

    public final void a() {
        androidx.compose.runtime.snapshots.e eVar = this.a;
        OwnerSnapshotObserver$clearInvalidObservations$1 ownerSnapshotObserver$clearInvalidObservations$1 = new Function1<Object, Boolean>() { // from class: androidx.compose.ui.node.OwnerSnapshotObserver$clearInvalidObservations$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull Object obj) {
                obj.getClass();
                return Boolean.valueOf(!((ni7) obj).isValid());
            }
        };
        synchronized (eVar.f) {
            try {
                es6 es6Var = eVar.f;
                int i2 = es6Var.c;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    Object[] objArr = es6Var.a;
                    if (i3 < i2) {
                        lp9 lp9Var = (lp9) objArr[i3];
                        lp9Var.e(ownerSnapshotObserver$clearInvalidObservations$1);
                        if (lp9Var.f.e == 0) {
                            i4++;
                        } else if (i4 > 0) {
                            Object[] objArr2 = es6Var.a;
                            objArr2[i3 - i4] = objArr2[i3];
                        }
                        i3++;
                    } else {
                        int i5 = i2 - i4;
                        Arrays.fill(objArr, i5, i2, (Object) null);
                        es6Var.c = i5;
                        Unit unit = Unit.a;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(ni7 ni7Var, Function1 function1, Function0 function0) {
        ni7Var.getClass();
        function1.getClass();
        function0.getClass();
        this.a.c(ni7Var, function1, function0);
    }
}
