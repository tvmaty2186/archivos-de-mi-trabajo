package j$.time.format;

import com.mbridge.msdk.MBridgeConstans;
import java.util.Objects;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class j implements e {
    public static final String[] d = {"+HH", "+HHmm", "+HH:mm", "+HHMM", "+HH:MM", "+HHMMss", "+HH:MM:ss", "+HHMMSS", "+HH:MM:SS", "+HHmmss", "+HH:mm:ss", "+H", "+Hmm", "+H:mm", "+HMM", "+H:MM", "+HMMss", "+H:MM:ss", "+HMMSS", "+H:MM:SS", "+Hmmss", "+H:mm:ss"};
    public static final j e = new j("+HH:MM:ss", "Z");
    public static final j f = new j("+HH:MM:ss", MBridgeConstans.ENDCARD_URL_TYPE_PL);
    public final String a;
    public final int b;
    public final int c;

    public j(String str, String str2) {
        Objects.requireNonNull(str, "pattern");
        for (int i2 = 0; i2 < 22; i2++) {
            if (d[i2].equals(str)) {
                this.b = i2;
                this.c = i2 % 11;
                this.a = str2;
                return;
            }
        }
        throw new IllegalArgumentException("Invalid zone offset pattern: ".concat(str));
    }

    public static void a(boolean z, int i2, StringBuilder sb) {
        sb.append(z ? ":" : "");
        sb.append((char) ((i2 / 10) + 48));
        sb.append((char) ((i2 % 10) + 48));
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0026  */
    public static boolean b(CharSequence charSequence, boolean z, int i2, int[] iArr) {
        int i3;
        char cCharAt;
        char cCharAt2;
        int i4;
        int i5 = iArr[0];
        if (i5 < 0) {
            return true;
        }
        if (!z || i2 == 1) {
            i3 = i5 + 2;
            if (i3 <= charSequence.length()) {
                int i6 = i5 + 1;
                cCharAt = charSequence.charAt(i5);
                cCharAt2 = charSequence.charAt(i6);
                if (cCharAt >= '0' && cCharAt <= '9' && cCharAt2 >= '0' && cCharAt2 <= '9') {
                    i4 = (cCharAt2 - '0') + ((cCharAt - '0') * 10);
                    if (i4 >= 0 && i4 <= 59) {
                        iArr[i2] = i4;
                        iArr[0] = i3;
                        return true;
                    }
                }
            }
        } else {
            int i7 = i5 + 1;
            if (i7 <= charSequence.length() && charSequence.charAt(i5) == ':') {
                i5 = i7;
                i3 = i5 + 2;
                if (i3 <= charSequence.length()) {
                    int i8 = i5 + 1;
                    cCharAt = charSequence.charAt(i5);
                    cCharAt2 = charSequence.charAt(i8);
                    if (cCharAt >= '0') {
                        i4 = (cCharAt2 - '0') + ((cCharAt - '0') * 10);
                        if (i4 >= 0) {
                            iArr[i2] = i4;
                            iArr[0] = i3;
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public static void c(CharSequence charSequence, boolean z, int[] iArr) {
        if (!z) {
            e(charSequence, 1, 2, iArr);
        } else {
            if (b(charSequence, false, 1, iArr)) {
                return;
            }
            iArr[0] = ~iArr[0];
        }
    }

    public static void d(CharSequence charSequence, boolean z, boolean z2, int[] iArr) {
        if (b(charSequence, z, 2, iArr) || !z2) {
            return;
        }
        iArr[0] = ~iArr[0];
    }

    public static void e(CharSequence charSequence, int i2, int i3, int[] iArr) {
        int i4;
        char cCharAt;
        int i5 = iArr[0];
        char[] cArr = new char[i3];
        int i6 = 0;
        int i7 = 0;
        while (i6 < i3 && (i4 = i5 + 1) <= charSequence.length() && (cCharAt = charSequence.charAt(i5)) >= '0' && cCharAt <= '9') {
            cArr[i6] = cCharAt;
            i7++;
            i6++;
            i5 = i4;
        }
        if (i7 < i2) {
            iArr[0] = ~iArr[0];
            return;
        }
        switch (i7) {
            case 1:
                iArr[1] = cArr[0] - '0';
                break;
            case 2:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                break;
            case 3:
                iArr[1] = cArr[0] - '0';
                iArr[2] = (cArr[2] - '0') + ((cArr[1] - '0') * 10);
                break;
            case 4:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                iArr[2] = (cArr[3] - '0') + ((cArr[2] - '0') * 10);
                break;
            case 5:
                iArr[1] = cArr[0] - '0';
                iArr[2] = (cArr[2] - '0') + ((cArr[1] - '0') * 10);
                iArr[3] = (cArr[4] - '0') + ((cArr[3] - '0') * 10);
                break;
            case 6:
                iArr[1] = (cArr[1] - '0') + ((cArr[0] - '0') * 10);
                iArr[2] = (cArr[3] - '0') + ((cArr[2] - '0') * 10);
                iArr[3] = (cArr[5] - '0') + ((cArr[4] - '0') * 10);
                break;
        }
        iArr[0] = i5;
    }

    @Override // j$.time.format.e
    public final int D(v vVar, CharSequence charSequence, int i2) {
        v vVar2;
        int i3;
        CharSequence charSequence2;
        int i4;
        int i5;
        int i6;
        int i7;
        int length = charSequence.length();
        int length2 = this.a.length();
        if (length2 != 0) {
            vVar2 = vVar;
            i3 = i2;
            if (i3 == length) {
                return ~i3;
            }
            charSequence2 = charSequence;
            if (vVar2.g(charSequence2, i3, this.a, 0, length2)) {
                return vVar2.f(j$.time.temporal.a.OFFSET_SECONDS, 0L, i3, i3 + length2);
            }
        } else {
            if (i2 == length) {
                return vVar.f(j$.time.temporal.a.OFFSET_SECONDS, 0L, i2, i2);
            }
            vVar2 = vVar;
            charSequence2 = charSequence;
            i3 = i2;
        }
        char cCharAt = charSequence2.charAt(i3);
        if (cCharAt == '+' || cCharAt == '-') {
            int i8 = cCharAt == '-' ? -1 : 1;
            int i9 = this.c;
            boolean z = i9 > 0 && i9 % 2 == 0;
            int i10 = this.b;
            boolean z2 = i10 < 11;
            int[] iArr = new int[4];
            iArr[0] = i3 + 1;
            if (!vVar2.c) {
                if (z2) {
                    if (z || (i10 == 0 && length > (i7 = i3 + 3) && charSequence2.charAt(i7) == ':')) {
                        i10 = 10;
                        z = true;
                    } else {
                        i10 = 9;
                    }
                } else if (z || (i10 == 11 && length > (i6 = i3 + 3) && (charSequence2.charAt(i3 + 2) == ':' || charSequence2.charAt(i6) == ':'))) {
                    i10 = 21;
                    z = true;
                } else {
                    i10 = 20;
                }
            }
            switch (i10) {
                case 0:
                case 11:
                    c(charSequence2, z2, iArr);
                    break;
                case 1:
                case 2:
                case 13:
                    c(charSequence2, z2, iArr);
                    d(charSequence2, z, false, iArr);
                    break;
                case 3:
                case 4:
                case 15:
                    c(charSequence2, z2, iArr);
                    d(charSequence2, z, true, iArr);
                    break;
                case 5:
                case 6:
                case 17:
                    c(charSequence2, z2, iArr);
                    d(charSequence2, z, true, iArr);
                    b(charSequence2, z, 3, iArr);
                    break;
                case 7:
                case 8:
                case 19:
                    c(charSequence2, z2, iArr);
                    d(charSequence2, z, true, iArr);
                    if (!b(charSequence2, z, 3, iArr)) {
                        iArr[0] = ~iArr[0];
                    }
                    break;
                case 9:
                case 10:
                case 21:
                    c(charSequence2, z2, iArr);
                    if (b(charSequence2, z, 2, iArr)) {
                        b(charSequence2, z, 3, iArr);
                    }
                    break;
                case 12:
                    e(charSequence2, 1, 4, iArr);
                    break;
                case 14:
                    e(charSequence2, 3, 4, iArr);
                    break;
                case 16:
                    e(charSequence2, 3, 6, iArr);
                    break;
                case 18:
                    e(charSequence2, 5, 6, iArr);
                    break;
                case 20:
                    e(charSequence2, 1, 6, iArr);
                    break;
            }
            int i11 = iArr[0];
            if (i11 > 0) {
                int i12 = iArr[1];
                if (i12 <= 23 && (i4 = iArr[2]) <= 59 && (i5 = iArr[3]) <= 59) {
                    return vVar2.f(j$.time.temporal.a.OFFSET_SECONDS, ((long) i8) * ((((long) i4) * 60) + (((long) i12) * 3600) + ((long) i5)), i3, i11);
                }
                j$.time.i.a("Value out of range: Hour[0-23], Minute[0-59], Second[0-59]");
                return 0;
            }
        }
        return length2 == 0 ? vVar2.f(j$.time.temporal.a.OFFSET_SECONDS, 0L, i3, i3) : ~i3;
    }

    @Override // j$.time.format.e
    public final boolean t(y yVar, StringBuilder sb) {
        Long lA = yVar.a(j$.time.temporal.a.OFFSET_SECONDS);
        boolean z = false;
        if (lA == null) {
            return false;
        }
        int intExact = Math.toIntExact(lA.longValue());
        String str = this.a;
        if (intExact == 0) {
            sb.append(str);
            return true;
        }
        int iAbs = Math.abs((intExact / 3600) % 100);
        int iAbs2 = Math.abs((intExact / 60) % 60);
        int iAbs3 = Math.abs(intExact % 60);
        int length = sb.length();
        sb.append(intExact < 0 ? "-" : Marker.ANY_NON_NULL_MARKER);
        if (this.b >= 11 && iAbs < 10) {
            sb.append((char) (iAbs + 48));
        } else {
            a(false, iAbs, sb);
        }
        int i2 = this.c;
        if ((i2 >= 3 && i2 <= 8) || ((i2 >= 9 && iAbs3 > 0) || (i2 >= 1 && iAbs2 > 0))) {
            a(i2 > 0 && i2 % 2 == 0, iAbs2, sb);
            iAbs += iAbs2;
            if (i2 == 7 || i2 == 8 || (i2 >= 5 && iAbs3 > 0)) {
                if (i2 > 0 && i2 % 2 == 0) {
                    z = true;
                }
                a(z, iAbs3, sb);
                iAbs += iAbs3;
            }
        }
        if (iAbs == 0) {
            sb.setLength(length);
            sb.append(str);
        }
        return true;
    }

    public final String toString() {
        String strReplace = this.a.replace("'", "''");
        return "Offset(" + d[this.b] + ",'" + strReplace + "')";
    }
}
