package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import defpackage.al1;
import defpackage.hw6;
import defpackage.la6;
import defpackage.mk3;
import defpackage.tj0;
import defpackage.tw1;
import defpackage.wx;
import defpackage.xe2;
import defpackage.y44;
import defpackage.zk1;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l {
    public static final k a;

    static {
        LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
        a = hw6.l0(0.0f, new tw1(mk3.q, 1), new y44() { // from class: androidx.compose.foundation.layout.RowKt$DefaultRowMeasurePolicy$1
            @Override // defpackage.y44
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                invoke(((Number) obj).intValue(), (int[]) obj2, (LayoutDirection) obj3, (xe2) obj4, (int[]) obj5);
                return Unit.a;
            }

            public final void invoke(int i2, @NotNull int[] iArr, @NotNull LayoutDirection layoutDirection, @NotNull xe2 xe2Var, @NotNull int[] iArr2) {
                iArr.getClass();
                layoutDirection.getClass();
                xe2Var.getClass();
                iArr2.getClass();
                a.a.a(i2, iArr, layoutDirection, xe2Var, iArr2);
            }
        }, layoutOrientation, SizeMode.Wrap);
    }

    public static final la6 a(final wx wxVar, al1 al1Var) {
        k kVarL0;
        tj0 tj0Var = mk3.r;
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(-837807694);
        dVar.O(511388516);
        boolean zE = dVar.e(wxVar) | dVar.e(tj0Var);
        Object objF = dVar.F();
        if (zE || objF == zk1.a) {
            if (wxVar.equals(a.a) && tj0Var.equals(mk3.q)) {
                kVarL0 = a;
            } else {
                LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
                kVarL0 = hw6.l0(wxVar.i(), new tw1(tj0Var, 1), new y44() { // from class: androidx.compose.foundation.layout.RowKt$rowMeasurePolicy$1$1
                    {
                        super(5);
                    }

                    @Override // defpackage.y44
                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                        invoke(((Number) obj).intValue(), (int[]) obj2, (LayoutDirection) obj3, (xe2) obj4, (int[]) obj5);
                        return Unit.a;
                    }

                    public final void invoke(int i2, @NotNull int[] iArr, @NotNull LayoutDirection layoutDirection, @NotNull xe2 xe2Var, @NotNull int[] iArr2) {
                        iArr.getClass();
                        layoutDirection.getClass();
                        xe2Var.getClass();
                        iArr2.getClass();
                        wxVar.a(i2, iArr, layoutDirection, xe2Var, iArr2);
                    }
                }, layoutOrientation, SizeMode.Wrap);
            }
            objF = kVarL0;
            dVar.V(objF);
        }
        dVar.p(false);
        la6 la6Var = (la6) objF;
        dVar.p(false);
        return la6Var;
    }
}
