package defpackage;

import com.google.android.exoplayer2.ParserException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ui4 {
    public final List a;
    public final int b;
    public final float c;
    public final String d;

    public ui4(List list, int i2, float f, String str) {
        this.a = list;
        this.b = i2;
        this.c = f;
        this.d = str;
    }

    public static ui4 a(hl7 hl7Var) {
        boolean z;
        try {
            hl7Var.B(21);
            int iQ = hl7Var.q() & 3;
            int iQ2 = hl7Var.q();
            int i2 = hl7Var.b;
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (true) {
                z = true;
                if (i4 >= iQ2) {
                    break;
                }
                hl7Var.B(1);
                int iV = hl7Var.v();
                for (int i6 = 0; i6 < iV; i6++) {
                    int iV2 = hl7Var.v();
                    i5 += iV2 + 4;
                    hl7Var.B(iV2);
                }
                i4++;
            }
            hl7Var.A(i2);
            byte[] bArr = new byte[i5];
            float f = 1.0f;
            String strQ = null;
            int i7 = 0;
            int i8 = 0;
            while (i7 < iQ2) {
                int iQ3 = hl7Var.q() & 63;
                int iV3 = hl7Var.v();
                int i9 = i3;
                while (i9 < iV3) {
                    int iV4 = hl7Var.v();
                    boolean z2 = z;
                    System.arraycopy(jna.b, i3, bArr, i8, 4);
                    int i10 = i8 + 4;
                    System.arraycopy(hl7Var.a, hl7Var.b, bArr, i10, iV4);
                    if (iQ3 == 33 && i9 == 0) {
                        ku6 ku6VarV = jna.V(i10, i10 + iV4, bArr);
                        float f2 = ku6VarV.g;
                        strQ = te6.Q(ku6VarV.a, ku6VarV.b, ku6VarV.c, ku6VarV.d, ku6VarV.e, ku6VarV.f);
                        f = f2;
                    }
                    i8 = i10 + iV4;
                    hl7Var.B(iV4);
                    i9++;
                    z = z2;
                    iQ = iQ;
                    i3 = 0;
                }
                i7++;
                i3 = 0;
            }
            return new ui4(i5 == 0 ? Collections.EMPTY_LIST : Collections.singletonList(bArr), iQ + 1, f, strQ);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.createForMalformedContainer("Error parsing HEVC config", e);
        }
    }
}
