package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ga6 implements tj6 {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public ga6(String str, byte[] bArr, int i2, int i3) {
        byte b;
        str.getClass();
        boolean z = false;
        switch (str) {
            case "com.android.capture.fps":
                if (i3 == 23 && bArr.length == 4) {
                    z = true;
                }
                bxb.h(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i3 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                bxb.h(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i3 == 78 && bArr.length == 8) {
                    z = true;
                }
                bxb.h(z);
                break;
            case "auxiliary.tracks.map":
                bxb.h(i3 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i2;
        this.d = i3;
    }

    public final ArrayList b() {
        bxb.l("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < b; i2++) {
            arrayList.add(Integer.valueOf(bArr[i2 + 2]));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ga6.class == obj.getClass()) {
            ga6 ga6Var = (ga6) obj;
            if (this.a.equals(ga6Var.a) && Arrays.equals(this.b, ga6Var.b) && this.c == ga6Var.c && this.d == ga6Var.d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + y02.d(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:34:0x00c7 A[LOOP:0: B:32:0x00c4->B:34:0x00c7, LOOP_END] */
    public final String toString() {
        String string;
        StringBuilder sb;
        String str = this.a;
        byte[] bArr = this.b;
        int i2 = this.d;
        if (i2 != 0) {
            if (i2 == 1) {
                string = jya.p(bArr);
            } else if (i2 == 23) {
                xz8.f(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
                byte b = bArr[0];
                string = String.valueOf(Float.intBitsToFloat(((bArr[1] & 255) << 16) | (b << 24) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)));
            } else if (i2 == 67) {
                xz8.f(bArr.length, 4, "array too small: %s < %s", bArr.length >= 4);
                byte b2 = bArr[0];
                string = String.valueOf(((bArr[1] & 255) << 16) | (b2 << 24) | ((bArr[2] & 255) << 8) | (bArr[3] & 255));
            } else if (i2 == 75) {
                string = String.valueOf(bArr[0] & 255);
            } else if (i2 != 78) {
                int i3 = jya.a;
                sb = new StringBuilder(bArr.length * 2);
                for (int i4 = 0; i4 < bArr.length; i4++) {
                    sb.append(Character.forDigit((bArr[i4] >> 4) & 15, 16));
                    sb.append(Character.forDigit(bArr[i4] & 15, 16));
                }
                string = sb.toString();
            } else {
                string = String.valueOf(new gl7(bArr).y());
            }
        } else if (str.equals("auxiliary.tracks.map")) {
            ArrayList arrayListB = b();
            StringBuilder sbN = js1.n("track types = ");
            new a53(String.valueOf(','), 2).c(sbN, arrayListB.iterator());
            string = sbN.toString();
        } else {
            int i5 = jya.a;
            sb = new StringBuilder(bArr.length * 2);
            while (i4 < bArr.length) {
                sb.append(Character.forDigit((bArr[i4] >> 4) & 15, 16));
                sb.append(Character.forDigit(bArr[i4] & 15, 16));
            }
            string = sb.toString();
        }
        return do3.j("mdta: key=", str, ", value=", string);
    }
}
