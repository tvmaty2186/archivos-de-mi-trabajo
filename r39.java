package defpackage;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import com.th3rdwave.safeareacontext.SafeAreaViewEdgeModes;
import com.th3rdwave.safeareacontext.SafeAreaViewMode;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class r39 extends mp5 {
    public final float[] A;
    public final float[] B;
    public boolean C;
    public p39 z;

    public r39() {
        int[] iArr = kdb.a;
        this.A = new float[9];
        this.B = new float[9];
        for (int i2 = 0; i2 < 9; i2++) {
            this.A[i2] = Float.NaN;
            this.B[i2] = Float.NaN;
        }
    }

    public static float I(SafeAreaViewEdgeModes safeAreaViewEdgeModes, float f, float f2) {
        if (safeAreaViewEdgeModes == SafeAreaViewEdgeModes.OFF) {
            return f2;
        }
        return safeAreaViewEdgeModes == SafeAreaViewEdgeModes.MAXIMUM ? Math.max(f, f2) : f + f2;
    }

    public final void J() {
        p39 p39Var = this.z;
        if (p39Var == null) {
            return;
        }
        SafeAreaViewMode safeAreaViewMode = p39Var.b;
        SafeAreaViewMode safeAreaViewMode2 = SafeAreaViewMode.PADDING;
        float[] fArr = safeAreaViewMode == safeAreaViewMode2 ? this.A : this.B;
        float f = fArr[8];
        if (Float.isNaN(f)) {
            f = 0.0f;
        }
        float f2 = f;
        float f3 = f2;
        float f4 = f3;
        float f5 = fArr[7];
        if (!Float.isNaN(f5)) {
            f = f5;
            f3 = f;
        }
        float f6 = fArr[6];
        if (!Float.isNaN(f6)) {
            f2 = f6;
            f4 = f2;
        }
        float f7 = fArr[1];
        if (!Float.isNaN(f7)) {
            f = f7;
        }
        float f8 = fArr[2];
        if (!Float.isNaN(f8)) {
            f2 = f8;
        }
        float f9 = fArr[3];
        if (!Float.isNaN(f9)) {
            f3 = f9;
        }
        float f10 = fArr[0];
        if (!Float.isNaN(f10)) {
            f4 = f10;
        }
        float fU = jr0.U(f);
        float fU2 = jr0.U(f2);
        float fU3 = jr0.U(f3);
        float fU4 = jr0.U(f4);
        o39 o39Var = p39Var.c;
        SafeAreaViewEdgeModes safeAreaViewEdgeModes = o39Var.d;
        SafeAreaViewEdgeModes safeAreaViewEdgeModes2 = o39Var.c;
        SafeAreaViewEdgeModes safeAreaViewEdgeModes3 = o39Var.b;
        e53 e53Var = p39Var.a;
        SafeAreaViewEdgeModes safeAreaViewEdgeModes4 = o39Var.a;
        if (safeAreaViewMode == safeAreaViewMode2) {
            c(I(safeAreaViewEdgeModes4, e53Var.a, fU), 1);
            c(I(safeAreaViewEdgeModes3, e53Var.b, fU2), 2);
            c(I(safeAreaViewEdgeModes2, e53Var.c, fU3), 3);
            c(I(safeAreaViewEdgeModes, e53Var.d, fU4), 0);
            return;
        }
        B(I(safeAreaViewEdgeModes4, e53Var.a, fU), 1);
        B(I(safeAreaViewEdgeModes3, e53Var.b, fU2), 2);
        B(I(safeAreaViewEdgeModes2, e53Var.c, fU3), 3);
        B(I(safeAreaViewEdgeModes, e53Var.d, fU4), 0);
    }

    @Override // defpackage.zk8, defpackage.yk8
    public final void e(nx6 nx6Var) {
        nx6Var.getClass();
        if (this.C) {
            this.C = false;
            J();
        }
    }

    @Override // defpackage.zk8, defpackage.yk8
    public final void f(Object obj) {
        SafeAreaViewMode safeAreaViewMode;
        obj.getClass();
        if (obj instanceof p39) {
            p39 p39Var = this.z;
            if (p39Var != null && (safeAreaViewMode = p39Var.b) != ((p39) obj).b) {
                if (safeAreaViewMode == SafeAreaViewMode.PADDING) {
                    float[] fArr = this.A;
                    c(fArr[1], 1);
                    c(fArr[2], 2);
                    c(fArr[3], 3);
                    c(fArr[0], 0);
                } else {
                    float[] fArr2 = this.B;
                    B(fArr2[1], 1);
                    B(fArr2[2], 2);
                    B(fArr2[3], 3);
                    B(fArr2[0], 0);
                }
                r();
            }
            this.z = (p39) obj;
            this.C = false;
            J();
        }
    }

    @Override // defpackage.mp5
    @ek8(names = {"margin", "marginVertical", "marginHorizontal", "marginStart", "marginEnd", "marginTop", "marginBottom", "marginLeft", "marginRight"})
    public void setMargins(int i2, @NotNull Dynamic dynamic) {
        dynamic.getClass();
        this.B[kdb.b[i2]] = dynamic.getType() == ReadableType.Number ? (float) dynamic.asDouble() : Float.NaN;
        super.setMargins(i2, dynamic);
        this.C = true;
    }

    @Override // defpackage.mp5
    @ek8(names = {"padding", "paddingVertical", "paddingHorizontal", "paddingStart", "paddingEnd", "paddingTop", "paddingBottom", "paddingLeft", "paddingRight"})
    public void setPaddings(int i2, @NotNull Dynamic dynamic) {
        dynamic.getClass();
        this.A[kdb.b[i2]] = dynamic.getType() == ReadableType.Number ? (float) dynamic.asDouble() : Float.NaN;
        super.setPaddings(i2, dynamic);
        this.C = true;
    }
}
