package defpackage;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class bw0 implements Comparable {
    public static final bw0 c = new bw0(new byte[0]);
    public static final char[] d = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public final byte[] a;
    public int b;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public bw0(byte[] bArr, int i2, int i3) {
        this(lz.j(i2, i3, bArr));
        bArr.getClass();
    }

    public final byte a(int i2) {
        byte[] bArr = this.a;
        if (i2 >= 0 && i2 < bArr.length) {
            return bArr[i2];
        }
        l2c.i(v10.g(js1.m(i2, "index (", ") is out of byte string bounds: [0.."), bArr.length, ')'));
        return (byte) 0;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        bw0 bw0Var = (bw0) obj;
        bw0Var.getClass();
        byte[] bArr = bw0Var.a;
        if (bw0Var == this) {
            return 0;
        }
        byte[] bArr2 = this.a;
        int iMin = Math.min(bArr2.length, bArr.length);
        for (int i2 = 0; i2 < iMin; i2++) {
            byte b = bArr2[i2];
            pna pnaVar = qna.b;
            int iC = Intrinsics.c(b & 255, bArr[i2] & 255);
            if (iC != 0) {
                return iC;
            }
        }
        return Intrinsics.c(bArr2.length, bArr.length);
    }

    public final boolean equals(Object obj) {
        int i2;
        if (this == obj) {
            return true;
        }
        if (obj == null || bw0.class != obj.getClass()) {
            return false;
        }
        bw0 bw0Var = (bw0) obj;
        byte[] bArr = bw0Var.a;
        int length = bArr.length;
        byte[] bArr2 = this.a;
        if (length != bArr2.length) {
            return false;
        }
        int i3 = bw0Var.b;
        if (i3 == 0 || (i2 = this.b) == 0 || i3 == i2) {
            return Arrays.equals(bArr2, bArr);
        }
        return false;
    }

    public final int hashCode() {
        int i2 = this.b;
        if (i2 != 0) {
            return i2;
        }
        int iHashCode = Arrays.hashCode(this.a);
        this.b = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        byte[] bArr = this.a;
        if (bArr.length == 0) {
            return "ByteString(size=0)";
        }
        String strValueOf = String.valueOf(bArr.length);
        StringBuilder sb = new StringBuilder((bArr.length * 2) + strValueOf.length() + 22);
        sb.append("ByteString(size=");
        sb.append(strValueOf);
        sb.append(" hex=");
        for (byte b : bArr) {
            char[] cArr = d;
            sb.append(cArr[(b >>> 4) & 15]);
            sb.append(cArr[b & 15]);
        }
        sb.append(')');
        return sb.toString();
    }

    public /* synthetic */ bw0(byte[] bArr, int i2) {
        this(bArr, 0, bArr.length);
    }

    public bw0(byte[] bArr) {
        this.a = bArr;
    }
}
