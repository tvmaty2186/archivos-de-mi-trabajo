package defpackage;

import com.google.common.collect.ImmutableList;
import io.bidmachine.media3.common.ParserException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ti4 {
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4206i;
    public final float j;
    public final int k;
    public final String l;
    public final ve9 m;

    public ti4(List list, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, float f, int i10, String str, ve9 ve9Var) {
        this.a = list;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.f4205h = i8;
        this.f4206i = i9;
        this.j = f;
        this.k = i10;
        this.l = str;
        this.m = ve9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ti4 a(gl7 gl7Var, boolean z, ve9 ve9Var) {
        boolean z2;
        a0b a0bVarH;
        int i2 = 4;
        try {
            if (z) {
                gl7Var.G(4);
            } else {
                gl7Var.G(21);
            }
            int iT = gl7Var.t() & 3;
            int iT2 = gl7Var.t();
            int i3 = gl7Var.b;
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                z2 = true;
                if (i5 >= iT2) {
                    break;
                }
                gl7Var.G(1);
                int iZ = gl7Var.z();
                for (int i7 = 0; i7 < iZ; i7++) {
                    int iZ2 = gl7Var.z();
                    i6 += iZ2 + 4;
                    gl7Var.G(iZ2);
                }
                i5++;
            }
            gl7Var.F(i3);
            byte[] bArr = new byte[i6];
            ve9 ve9Var2 = ve9Var;
            int i8 = -1;
            int i9 = -1;
            int i10 = -1;
            int i11 = -1;
            int i12 = -1;
            int i13 = -1;
            int i14 = -1;
            int i15 = -1;
            float f = 1.0f;
            String strA = null;
            int i16 = 0;
            int i17 = 0;
            while (i16 < iT2) {
                int iT3 = gl7Var.t() & 63;
                int iZ3 = gl7Var.z();
                int i18 = i4;
                ve9 ve9VarJ = ve9Var2;
                while (i18 < iZ3) {
                    boolean z3 = z2;
                    int iZ4 = gl7Var.z();
                    int i19 = iT;
                    System.arraycopy(ofa.b, i4, bArr, i17, i2);
                    int i20 = i17 + 4;
                    System.arraycopy(gl7Var.a, gl7Var.b, bArr, i20, iZ4);
                    if (iT3 == 32 && i18 == 0) {
                        ve9VarJ = ofa.J(i20, i20 + iZ4, bArr);
                    } else {
                        if (iT3 == 33 && i18 == 0) {
                            ju6 ju6VarI = ofa.I(bArr, i20, i20 + iZ4, ve9VarJ);
                            i8 = ju6VarI.a + 1;
                            i9 = ju6VarI.c + 8;
                            i10 = ju6VarI.d + 8;
                            int i21 = ju6VarI.f3429i;
                            int i22 = ju6VarI.j;
                            i11 = i21;
                            int i23 = ju6VarI.k;
                            float f2 = ju6VarI.g;
                            int i24 = ju6VarI.f3428h;
                            gu6 gu6Var = ju6VarI.b;
                            if (gu6Var != null) {
                                strA = wb1.a(gu6Var.a, gu6Var.b, gu6Var.c, gu6Var.d, gu6Var.e, gu6Var.f);
                            }
                            i15 = i24;
                            f = f2;
                            i13 = i23;
                            i12 = i22;
                        } else if (iT3 == 39 && i18 == 0 && (a0bVarH = ofa.H(i20, i20 + iZ4, bArr)) != null && ve9VarJ != null) {
                            i4 = 0;
                            i14 = a0bVarH.b == ((fu6) ((ImmutableList) ve9VarJ.b).get(0)).b ? 4 : 5;
                        }
                        i4 = 0;
                    }
                    i17 = i20 + iZ4;
                    gl7Var.G(iZ4);
                    i18++;
                    z2 = z3;
                    iT = i19;
                    i2 = 4;
                }
                i16++;
                ve9Var2 = ve9VarJ;
                i2 = 4;
            }
            return new ti4(i6 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iT + 1, i8, i9, i10, i11, i12, i13, i14, f, i15, strA, ve9Var2);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.createForMalformedContainer("Error parsing".concat(z ? "L-HEVC config" : "HEVC config"), e);
        }
    }
}
