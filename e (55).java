package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import defpackage.al1;
import defpackage.hw6;
import defpackage.la6;
import defpackage.mk3;
import defpackage.ql4;
import defpackage.sj0;
import defpackage.tw1;
import defpackage.xe2;
import defpackage.y44;
import defpackage.zk1;
import kotlin.Unit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class e {
    public static final k a;

    static {
        LayoutOrientation layoutOrientation = LayoutOrientation.Vertical;
        a = hw6.l0(0.0f, new tw1(mk3.s, 0), new y44() { // from class: androidx.compose.foundation.layout.ColumnKt$DefaultColumnMeasurePolicy$1
            public final void invoke(int i2, @NotNull int[] iArr, @NotNull LayoutDirection layoutDirection, @NotNull xe2 xe2Var, @NotNull int[] iArr2) {
                iArr.getClass();
                layoutDirection.getClass();
                xe2Var.getClass();
                iArr2.getClass();
                xe2Var.getClass();
                iArr.getClass();
                iArr2.getClass();
                int length = iArr.length;
                int i3 = 0;
                int i4 = 0;
                int i5 = 0;
                while (i3 < length) {
                    int i6 = iArr[i3];
                    iArr2[i4] = i5;
                    i5 += i6;
                    i3++;
                    i4++;
                }
            }

            @Override // defpackage.y44
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
                invoke(((Number) obj).intValue(), (int[]) obj2, (LayoutDirection) obj3, (xe2) obj4, (int[]) obj5);
                return Unit.a;
            }
        }, layoutOrientation, SizeMode.Wrap);
    }

    public static final la6 a(al1 al1Var) {
        k kVarL0;
        sj0 sj0Var = mk3.t;
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(1089876336);
        dVar.O(511388516);
        final ql4 ql4Var = a.c;
        boolean zE = dVar.e(ql4Var) | dVar.e(sj0Var);
        Object objF = dVar.F();
        if (zE || objF == zk1.a) {
            if (ql4Var == a.b && sj0Var.equals(mk3.s)) {
                kVarL0 = a;
            } else {
                LayoutOrientation layoutOrientation = LayoutOrientation.Vertical;
                kVarL0 = hw6.l0(0.0f, new tw1(sj0Var, 0), new y44() { // from class: androidx.compose.foundation.layout.ColumnKt$columnMeasurePolicy$1$1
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
                        ql4Var.b(xe2Var, i2, iArr, iArr2);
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
