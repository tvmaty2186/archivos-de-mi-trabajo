package defpackage;

import io.bidmachine.media3.common.ParserException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ja0 {
    public final ArrayList a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3382h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3383i;
    public final int j;
    public final float k;
    public final String l;

    public ja0(ArrayList arrayList, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, float f, String str) {
        this.a = arrayList;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.f3382h = i8;
        this.f3383i = i9;
        this.j = i10;
        this.k = f;
        this.l = str;
    }

    public static ja0 a(gl7 gl7Var) {
        String str;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        float f;
        int i8;
        int i9;
        try {
            gl7Var.G(4);
            int iT = (gl7Var.t() & 3) + 1;
            if (iT == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iT2 = gl7Var.t() & 31;
            for (int i10 = 0; i10 < iT2; i10++) {
                int iZ = gl7Var.z();
                int i11 = gl7Var.b;
                gl7Var.G(iZ);
                byte[] bArr = gl7Var.a;
                byte[] bArr2 = new byte[iZ + 4];
                System.arraycopy(wb1.a, 0, bArr2, 0, 4);
                System.arraycopy(bArr, i11, bArr2, 4, iZ);
                arrayList.add(bArr2);
            }
            int iT3 = gl7Var.t();
            for (int i12 = 0; i12 < iT3; i12++) {
                int iZ2 = gl7Var.z();
                int i13 = gl7Var.b;
                gl7Var.G(iZ2);
                byte[] bArr3 = gl7Var.a;
                byte[] bArr4 = new byte[iZ2 + 4];
                System.arraycopy(wb1.a, 0, bArr4, 0, 4);
                System.arraycopy(bArr3, i13, bArr4, 4, iZ2);
                arrayList.add(bArr4);
            }
            if (iT2 > 0) {
                ou6 ou6VarK = ofa.K(4, ((byte[]) arrayList.get(0)).length, (byte[]) arrayList.get(0));
                int i14 = ou6VarK.e;
                int i15 = ou6VarK.f;
                int i16 = ou6VarK.f3845h + 8;
                int i17 = ou6VarK.f3846i + 8;
                int i18 = ou6VarK.p;
                int i19 = ou6VarK.q;
                int i20 = ou6VarK.r;
                int i21 = ou6VarK.s;
                float f2 = ou6VarK.g;
                int i22 = ou6VarK.a;
                int i23 = ou6VarK.b;
                int i24 = ou6VarK.c;
                byte[] bArr5 = wb1.a;
                str = String.format("avc1.%02X%02X%02X", Integer.valueOf(i22), Integer.valueOf(i23), Integer.valueOf(i24));
                i5 = i19;
                i6 = i20;
                i7 = i21;
                f = f2;
                i3 = i15;
                i4 = i16;
                i8 = i17;
                i9 = i18;
                i2 = i14;
            } else {
                str = null;
                i2 = -1;
                i3 = -1;
                i4 = -1;
                i5 = -1;
                i6 = -1;
                i7 = 16;
                f = 1.0f;
                i8 = -1;
                i9 = -1;
            }
            return new ja0(arrayList, iT, i2, i3, i4, i8, i9, i5, i6, i7, f, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.createForMalformedContainer("Error parsing AVC config", e);
        }
    }
}
