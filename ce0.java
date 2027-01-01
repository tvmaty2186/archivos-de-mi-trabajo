package defpackage;

import com.google.common.io.BaseEncoding$DecodingException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class ce0 {
    public static final be0 c = new be0("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
    public static final be0 d = new be0("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
    public final zd0 a;
    public final Character b;

    static {
        new ce0("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new ce0("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        new ae0(new zd0("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x001a  */
    public ce0(zd0 zd0Var, Character ch) {
        boolean z;
        zd0Var.getClass();
        this.a = zd0Var;
        if (ch != null) {
            char cCharValue = ch.charValue();
            byte[] bArr = zd0Var.g;
            if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        xz8.k(z, "Padding character %s was already in alphabet", ch);
        this.b = ch;
    }

    public final byte[] a(String str) {
        try {
            CharSequence charSequenceC = c(str);
            int length = (int) (((((long) this.a.d) * ((long) charSequenceC.length())) + 7) / 8);
            byte[] bArr = new byte[length];
            int iB = b(bArr, charSequenceC);
            if (iB == length) {
                return bArr;
            }
            byte[] bArr2 = new byte[iB];
            System.arraycopy(bArr, 0, bArr2, 0, iB);
            return bArr2;
        } catch (BaseEncoding$DecodingException e) {
            zg0.t(e);
            return null;
        }
    }

    public int b(byte[] bArr, CharSequence charSequence) throws BaseEncoding$DecodingException {
        CharSequence charSequenceC = c(charSequence);
        int length = charSequenceC.length();
        zd0 zd0Var = this.a;
        boolean[] zArr = zd0Var.f4719h;
        int i2 = zd0Var.d;
        int i3 = zd0Var.e;
        if (!zArr[length % i3]) {
            throw new BaseEncoding$DecodingException("Invalid input length " + charSequenceC.length());
        }
        int i4 = 0;
        for (int i5 = 0; i5 < charSequenceC.length(); i5 += i3) {
            long jA = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i3; i7++) {
                jA <<= i2;
                if (i5 + i7 < charSequenceC.length()) {
                    jA |= (long) zd0Var.a(charSequenceC.charAt(i6 + i5));
                    i6++;
                }
            }
            int i8 = zd0Var.f;
            int i9 = (i8 * 8) - (i6 * i2);
            int i10 = (i8 - 1) * 8;
            while (i10 >= i9) {
                bArr[i4] = (byte) ((jA >>> i10) & 255);
                i10 -= 8;
                i4++;
            }
        }
        return i4;
    }

    public final CharSequence c(CharSequence charSequence) {
        charSequence.getClass();
        Character ch = this.b;
        if (ch == null) {
            return charSequence;
        }
        char cCharValue = ch.charValue();
        int length = charSequence.length() - 1;
        while (length >= 0 && charSequence.charAt(length) == cCharValue) {
            length--;
        }
        return charSequence.subSequence(0, length + 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ce0) {
            ce0 ce0Var = (ce0) obj;
            if (this.a.equals(ce0Var.a) && Objects.equals(this.b, ce0Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.b) ^ this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        zd0 zd0Var = this.a;
        sb.append(zd0Var);
        if (8 % zd0Var.d != 0) {
            Character ch = this.b;
            if (ch == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public ce0(String str, String str2) {
        this(new zd0(str, str2.toCharArray()), (Character) '=');
    }
}
