package defpackage;

import com.google.android.exoplayer2.ParserException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ka0 {
    public final ArrayList a;
    public final int b;
    public final int c;
    public final int d;
    public final float e;
    public final String f;

    public ka0(ArrayList arrayList, int i2, int i3, int i4, float f, String str) {
        this.a = arrayList;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = f;
        this.f = str;
    }

    public static ka0 a(hl7 hl7Var) {
        float f;
        String str;
        int i2;
        int i3;
        byte[] bArr = te6.a;
        try {
            hl7Var.B(4);
            int iQ = (hl7Var.q() & 3) + 1;
            if (iQ == 3) {
                throw new IllegalStateException();
            }
            ArrayList arrayList = new ArrayList();
            int iQ2 = hl7Var.q() & 31;
            for (int i4 = 0; i4 < iQ2; i4++) {
                int iV = hl7Var.v();
                int i5 = hl7Var.b;
                hl7Var.B(iV);
                byte[] bArr2 = hl7Var.a;
                byte[] bArr3 = new byte[iV + 4];
                System.arraycopy(bArr, 0, bArr3, 0, 4);
                System.arraycopy(bArr2, i5, bArr3, 4, iV);
                arrayList.add(bArr3);
            }
            int iQ3 = hl7Var.q();
            for (int i6 = 0; i6 < iQ3; i6++) {
                int iV2 = hl7Var.v();
                int i7 = hl7Var.b;
                hl7Var.B(iV2);
                byte[] bArr4 = hl7Var.a;
                byte[] bArr5 = new byte[iV2 + 4];
                System.arraycopy(bArr, 0, bArr5, 0, 4);
                System.arraycopy(bArr4, i7, bArr5, 4, iV2);
                arrayList.add(bArr5);
            }
            if (iQ2 > 0) {
                pu6 pu6VarW = jna.W(iQ, ((byte[]) arrayList.get(0)).length, (byte[]) arrayList.get(0));
                int i8 = pu6VarW.e;
                int i9 = pu6VarW.f;
                f = pu6VarW.g;
                str = String.format("avc1.%02X%02X%02X", Integer.valueOf(pu6VarW.a), Integer.valueOf(pu6VarW.b), Integer.valueOf(pu6VarW.c));
                i2 = i8;
                i3 = i9;
            } else {
                f = 1.0f;
                str = null;
                i2 = -1;
                i3 = -1;
            }
            return new ka0(arrayList, iQ, i2, i3, f, str);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw ParserException.createForMalformedContainer("Error parsing AVC config", e);
        }
    }
}
