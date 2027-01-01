package androidx.compose.ui.focus;

import androidx.compose.ui.platform.i;
import defpackage.al1;
import defpackage.bm6;
import defpackage.hya;
import defpackage.nt3;
import defpackage.qb8;
import defpackage.qhc;
import defpackage.u44;
import defpackage.vt3;
import defpackage.zk1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e {
    public static final qb8 a = qhc.I(new Function0<d>() { // from class: androidx.compose.ui.focus.FocusModifierKt$ModifierLocalParentFocusModifier$1
        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final d invoke() {
            return null;
        }
    });
    public static final bm6 b = new vt3(0).w(new vt3(1)).w(new vt3(2));

    public static final bm6 a(bm6 bm6Var) {
        bm6Var.getClass();
        return androidx.compose.ui.b.a(bm6Var, i.a, new u44() { // from class: androidx.compose.ui.focus.FocusModifierKt$focusTarget$2
            @NotNull
            public final bm6 invoke(@NotNull bm6 bm6Var2, @Nullable al1 al1Var, int i2) {
                bm6Var2.getClass();
                androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(-326009031);
                dVar.O(-492369756);
                Object objF = dVar.F();
                if (objF == zk1.a) {
                    objF = new d(FocusStateImpl.Inactive);
                    dVar.V(objF);
                }
                dVar.p(false);
                final d dVar2 = (d) objF;
                hya.f(new Function0<Unit>() { // from class: androidx.compose.ui.focus.FocusModifierKt$focusTarget$2.1
                    {
                        super(0);
                    }

                    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                    public final void m73invoke() {
                        d dVar3 = dVar2;
                        dVar3.getClass();
                        nt3 nt3Var = dVar3.g;
                        if (nt3Var != null) {
                            nt3Var.f();
                        }
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m73invoke();
                        return Unit.a;
                    }
                }, dVar);
                qb8 qb8Var = e.a;
                dVar2.getClass();
                bm6 bm6VarW = bm6Var2.w(dVar2).w(e.b);
                dVar.p(false);
                return bm6VarW;
            }

            @Override // defpackage.u44
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((bm6) obj, (al1) obj2, ((Number) obj3).intValue());
            }
        });
    }
}
