package defpackage;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class hw extends ofa {
    public final /* synthetic */ int j;

    public /* synthetic */ hw(int i2) {
        this.j = i2;
    }

    public static vc3 k0(gl7 gl7Var) {
        String strO = gl7Var.o();
        strO.getClass();
        String strO2 = gl7Var.o();
        strO2.getClass();
        return new vc3(strO, strO2, gl7Var.n(), gl7Var.n(), Arrays.copyOfRange(gl7Var.a, gl7Var.b, gl7Var.c));
    }

    @Override // defpackage.ofa
    public final uj6 h(yj6 yj6Var, ByteBuffer byteBuffer) {
        switch (this.j) {
            case 0:
                if (byteBuffer.get() != 116) {
                    return null;
                }
                b31 b31Var = new b31(byteBuffer.array(), byteBuffer.limit(), 2, (byte) 0);
                int i2 = 12;
                b31Var.t(12);
                int iF = (b31Var.f() + b31Var.i(12)) - 4;
                b31Var.t(44);
                b31Var.u(b31Var.i(12));
                b31Var.t(16);
                ArrayList arrayList = new ArrayList();
                while (b31Var.f() < iF) {
                    b31Var.t(48);
                    int i3 = b31Var.i(8);
                    b31Var.t(4);
                    int iF2 = b31Var.f() + b31Var.i(i2);
                    String str = null;
                    String str2 = null;
                    while (b31Var.f() < iF2) {
                        int i4 = b31Var.i(8);
                        int i5 = b31Var.i(8);
                        int iF3 = b31Var.f() + i5;
                        if (i4 == 2) {
                            int i6 = b31Var.i(16);
                            b31Var.t(8);
                            if (i6 == 3) {
                                while (b31Var.f() < iF3) {
                                    int i7 = b31Var.i(8);
                                    Charset charset = StandardCharsets.US_ASCII;
                                    byte[] bArr = new byte[i7];
                                    b31Var.l(i7, bArr);
                                    str = new String(bArr, charset);
                                    int i8 = b31Var.i(8);
                                    for (int i9 = 0; i9 < i8; i9++) {
                                        b31Var.u(b31Var.i(8));
                                    }
                                }
                            }
                        } else if (i4 == 21) {
                            Charset charset2 = StandardCharsets.US_ASCII;
                            byte[] bArr2 = new byte[i5];
                            b31Var.l(i5, bArr2);
                            str2 = new String(bArr2, charset2);
                        }
                        b31Var.q(iF3 * 8);
                    }
                    b31Var.q(iF2 * 8);
                    if (str != null && str2 != null) {
                        arrayList.add(new gw(i3, str.concat(str2)));
                    }
                    i2 = 12;
                }
                if (arrayList.isEmpty()) {
                    return null;
                }
                return new uj6(arrayList);
            default:
                return new uj6(k0(new gl7(byteBuffer.array(), byteBuffer.limit())));
        }
    }
}
