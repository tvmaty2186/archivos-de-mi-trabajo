package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.LayoutDirection;
import defpackage.bs6;
import defpackage.cp5;
import defpackage.es6;
import defpackage.ia6;
import defpackage.l19;
import defpackage.la6;
import defpackage.ma6;
import defpackage.po1;
import defpackage.sa2;
import defpackage.uq7;
import defpackage.uw1;
import defpackage.vq7;
import defpackage.y44;
import defpackage.y73;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class k implements la6 {
    public final /* synthetic */ LayoutOrientation a;
    public final /* synthetic */ float b;
    public final /* synthetic */ SizeMode c;
    public final /* synthetic */ y44 d;
    public final /* synthetic */ uw1 e;

    public k(float f, uw1 uw1Var, y44 y44Var, LayoutOrientation layoutOrientation, SizeMode sizeMode) {
        this.a = layoutOrientation;
        this.b = f;
        this.c = sizeMode;
        this.d = y44Var;
        this.e = uw1Var;
    }

    @Override // defpackage.la6
    public final y73 a(final cp5 cp5Var, final bs6 bs6Var, long j) {
        bs6 bs6Var2 = bs6Var;
        es6 es6Var = bs6Var2.a;
        cp5Var.getClass();
        LayoutOrientation layoutOrientation = LayoutOrientation.Horizontal;
        LayoutOrientation layoutOrientation2 = this.a;
        int iG = layoutOrientation2 == layoutOrientation ? po1.g(j) : po1.f(j);
        int iE = layoutOrientation2 == layoutOrientation ? po1.e(j) : po1.d(j);
        int iF = layoutOrientation2 == layoutOrientation ? po1.f(j) : po1.g(j);
        int iD = layoutOrientation2 == layoutOrientation ? po1.d(j) : po1.e(j);
        int iB = cp5Var.B(this.b);
        int i2 = es6Var.c;
        vq7[] vq7VarArr = new vq7[i2];
        final l19[] l19VarArr = new l19[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            ((ia6) bs6Var2.get(i3)).a();
            l19VarArr[i3] = null;
        }
        int i4 = es6Var.c;
        int i5 = 0;
        int i6 = 0;
        int iMin = 0;
        int iMax = 0;
        while (true) {
            if (i5 >= i4) {
                break;
            }
            ia6 ia6Var = (ia6) bs6Var2.get(i5);
            l19 l19Var = l19VarArr[i5];
            int i7 = iE != Integer.MAX_VALUE ? iE - i6 : Integer.MAX_VALUE;
            layoutOrientation2.getClass();
            LayoutOrientation layoutOrientation3 = LayoutOrientation.Horizontal;
            int i8 = i4;
            vq7[] vq7VarArr2 = vq7VarArr;
            vq7 vq7VarB = ia6Var.b(layoutOrientation2 == layoutOrientation3 ? sa2.a(0, i7, 0, iD) : sa2.a(0, iD, 0, i7));
            iMin = Math.min(iB, (iE - i6) - (layoutOrientation2 == layoutOrientation3 ? vq7VarB.a : vq7VarB.b));
            i6 += (layoutOrientation2 == layoutOrientation3 ? vq7VarB.a : vq7VarB.b) + iMin;
            iMax = Math.max(iMax, layoutOrientation2 == layoutOrientation3 ? vq7VarB.b : vq7VarB.a);
            vq7VarArr2[i5] = vq7VarB;
            i5++;
            bs6Var2 = bs6Var;
            i4 = i8;
            vq7VarArr = vq7VarArr2;
            iE = iE;
        }
        final vq7[] vq7VarArr3 = vq7VarArr;
        int i9 = iMax;
        final Ref$IntRef ref$IntRef = new Ref$IntRef();
        final int iMax2 = Math.max(i6 - iMin, iG);
        if (iD == Integer.MAX_VALUE || this.c != SizeMode.Expand) {
            iD = Math.max(i9, Math.max(iF, ref$IntRef.element));
        }
        final int i10 = iD;
        LayoutOrientation layoutOrientation4 = LayoutOrientation.Horizontal;
        int i11 = layoutOrientation2 == layoutOrientation4 ? iMax2 : i10;
        int i12 = layoutOrientation2 == layoutOrientation4 ? i10 : iMax2;
        int i13 = es6Var.c;
        final int[] iArr = new int[i13];
        for (int i14 = 0; i14 < i13; i14++) {
            iArr[i14] = 0;
        }
        final LayoutOrientation layoutOrientation5 = this.a;
        final uw1 uw1Var = this.e;
        final y44 y44Var = this.d;
        return ma6.n(cp5Var, i11, i12, new Function1<uq7, Unit>() { // from class: androidx.compose.foundation.layout.RowColumnImplKt$rowColumnMeasurePolicy$1$measure$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            public final void invoke(@NotNull uq7 uq7Var) {
                uq7Var.getClass();
                int size = bs6Var.size();
                int[] iArr2 = new int[size];
                int i15 = 0;
                for (int i16 = 0; i16 < size; i16++) {
                    vq7 vq7Var = vq7VarArr3[i16];
                    vq7Var.getClass();
                    iArr2[i16] = layoutOrientation5 == LayoutOrientation.Horizontal ? vq7Var.a : vq7Var.b;
                }
                y44 y44Var2 = y44Var;
                Integer numValueOf = Integer.valueOf(iMax2);
                ma6 ma6Var = cp5Var;
                y44Var2.invoke(numValueOf, iArr2, ((cp5) ma6Var).a.q, ma6Var, iArr);
                vq7[] vq7VarArr4 = vq7VarArr3;
                l19[] l19VarArr2 = l19VarArr;
                uw1 uw1Var2 = uw1Var;
                int i17 = i10;
                LayoutOrientation layoutOrientation6 = layoutOrientation5;
                ma6 ma6Var2 = cp5Var;
                Ref$IntRef ref$IntRef2 = ref$IntRef;
                int[] iArr3 = iArr;
                int length = vq7VarArr4.length;
                int i18 = 0;
                while (i15 < length) {
                    vq7 vq7Var2 = vq7VarArr4[i15];
                    int i19 = i18 + 1;
                    vq7Var2.getClass();
                    l19 l19Var2 = l19VarArr2[i18];
                    LayoutOrientation layoutOrientation7 = LayoutOrientation.Horizontal;
                    int i20 = i17 - (layoutOrientation6 == layoutOrientation7 ? vq7Var2.b : vq7Var2.a);
                    LayoutDirection layoutDirection = layoutOrientation6 == layoutOrientation7 ? LayoutDirection.Ltr : ((cp5) ma6Var2).a.q;
                    int[] iArr4 = iArr3;
                    int i21 = ref$IntRef2.element;
                    int iA = uw1Var2.a(i20, layoutDirection, vq7Var2);
                    if (layoutOrientation6 == layoutOrientation7) {
                        uq7.a(vq7Var2, iArr4[i18], iA, 0.0f);
                    } else {
                        uq7.a(vq7Var2, iA, iArr4[i18], 0.0f);
                    }
                    i15++;
                    iArr3 = iArr4;
                    i18 = i19;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((uq7) obj);
                return Unit.a;
            }
        });
    }
}
