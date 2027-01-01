package androidx.compose.ui.focus;

import androidx.compose.ui.node.j;
import defpackage.au3;
import defpackage.bu3;
import defpackage.ju1;
import defpackage.mi7;
import defpackage.qb8;
import defpackage.qhc;
import defpackage.zt3;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class f {
    public static final qb8 a = qhc.I(new Function0<au3>() { // from class: androidx.compose.ui.focus.FocusPropertiesKt$ModifierLocalFocusProperties$1
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final au3 invoke() {
            return null;
        }
    });

    public static final void a(final d dVar) {
        j snapshotObserver;
        dVar.getClass();
        androidx.compose.ui.node.f fVar = dVar.l;
        zt3 zt3Var = dVar.j;
        if (fVar == null) {
            return;
        }
        zt3Var.getClass();
        zt3Var.a = true;
        bu3 bu3Var = bu3.b;
        bu3Var.getClass();
        zt3Var.b = bu3Var;
        zt3Var.c = bu3Var;
        zt3Var.d = bu3Var;
        zt3Var.e = bu3Var;
        zt3Var.f = bu3Var;
        zt3Var.g = bu3Var;
        zt3Var.f4770h = bu3Var;
        zt3Var.f4771i = bu3Var;
        mi7 mi7Var = fVar.e.g;
        if (mi7Var != null && (snapshotObserver = mi7Var.getSnapshotObserver()) != null) {
            snapshotObserver.b(dVar, d.p, new Function0<Unit>() { // from class: androidx.compose.ui.focus.FocusPropertiesKt$refreshFocusProperties$1
                {
                    super(0);
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m74invoke() {
                    d dVar2 = dVar;
                    au3 au3Var = dVar2.f128i;
                    if (au3Var != null) {
                        au3Var.J(dVar2.j);
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m74invoke();
                    return Unit.a;
                }
            });
        }
        if (zt3Var.a) {
            ju1.b(dVar);
        } else {
            ju1.r(dVar);
        }
    }
}
