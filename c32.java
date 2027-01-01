package defpackage;

import java.io.IOException;
import java.util.Locale;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class c32 implements t45, r45 {
    public final String a;
    public final String b;
    public final boolean c;
    public final int d;
    public final int e;

    public c32(String str, String str2, boolean z, int i2) {
        this.a = str;
        this.b = str2;
        this.c = z;
        if (i2 < 2) {
            gx8.c();
            throw null;
        }
        this.d = 2;
        this.e = i2;
    }

    public static int a(CharSequence charSequence, int i2, int i3) {
        int i4 = 0;
        for (int iMin = Math.min(charSequence.length() - i2, i3); iMin > 0; iMin--) {
            char cCharAt = charSequence.charAt(i2 + i4);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            i4++;
        }
        return i4;
    }

    @Override // defpackage.r45
    public final int estimateParsedLength() {
        return estimatePrintedLength();
    }

    @Override // defpackage.t45
    public final int estimatePrintedLength() {
        int i2 = this.d;
        int i3 = (i2 + 1) << 1;
        if (this.c) {
            i3 += i2 - 1;
        }
        String str = this.a;
        return (str == null || str.length() <= i3) ? i3 : str.length();
    }

    /* JADX WARN: Code duplicated, block: B:60:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e7  */
    @Override // defpackage.r45
    public final int parseInto(h32 h32Var, CharSequence charSequence, int i2) {
        boolean z;
        char cCharAt;
        boolean z2 = false;
        int length = charSequence.length() - i2;
        String str = this.b;
        if (str != null) {
            if (str.length() == 0) {
                if (length <= 0 || ((cCharAt = charSequence.charAt(i2)) != '-' && cCharAt != '+')) {
                    h32Var.f2908i = null;
                    h32Var.e = 0;
                    return i2;
                }
            } else if (pz.W(str, charSequence, i2)) {
                h32Var.f2908i = null;
                h32Var.e = 0;
                return str.length() + i2;
            }
        }
        if (length <= 1) {
            return ~i2;
        }
        char cCharAt2 = charSequence.charAt(i2);
        if (cCharAt2 == '-') {
            z = true;
        } else {
            if (cCharAt2 != '+') {
                return ~i2;
            }
            z = false;
        }
        int i3 = i2 + 1;
        if (a(charSequence, i3, 2) < 2) {
            return ~i3;
        }
        int iE = px3.e(charSequence, i3);
        if (iE > 23) {
            return ~i3;
        }
        int iCharAt = iE * 3600000;
        int i4 = length - 3;
        int i5 = i2 + 3;
        if (i4 > 0) {
            char cCharAt3 = charSequence.charAt(i5);
            if (cCharAt3 == ':') {
                i4 = length - 4;
                i5 = i2 + 4;
                z2 = true;
            } else if (cCharAt3 >= '0' && cCharAt3 <= '9') {
            }
            int iA = a(charSequence, i5, 2);
            if (iA != 0 || z2) {
                if (iA < 2) {
                    return ~i5;
                }
                int iE2 = px3.e(charSequence, i5);
                if (iE2 > 59) {
                    return ~i5;
                }
                iCharAt += iE2 * 60000;
                int i6 = i4 - 2;
                int i7 = i5 + 2;
                if (i6 > 0) {
                    if (!z2) {
                        i5 = i7;
                    } else if (charSequence.charAt(i7) != ':') {
                        i5 = i7;
                    } else {
                        i6 = i4 - 3;
                        i5 += 3;
                    }
                    int iA2 = a(charSequence, i5, 2);
                    if (iA2 != 0 || z2) {
                        if (iA2 < 2) {
                            return ~i5;
                        }
                        int iE3 = px3.e(charSequence, i5);
                        if (iE3 > 59) {
                            return ~i5;
                        }
                        iCharAt += iE3 * 1000;
                        int i8 = i5 + 2;
                        if (i6 - 2 > 0) {
                            if (!z2) {
                                i5 = i8;
                            } else if (charSequence.charAt(i8) == '.' || charSequence.charAt(i8) == ',') {
                                i5 += 3;
                            } else {
                                i5 = i8;
                            }
                            int iA3 = a(charSequence, i5, 3);
                            if (iA3 != 0 || z2) {
                                if (iA3 < 1) {
                                    return ~i5;
                                }
                                int i9 = i5 + 1;
                                iCharAt += (charSequence.charAt(i5) - '0') * 100;
                                if (iA3 > 1) {
                                    int i10 = i5 + 2;
                                    iCharAt += (charSequence.charAt(i9) - '0') * 10;
                                    if (iA3 > 2) {
                                        i5 += 3;
                                        iCharAt += charSequence.charAt(i10) - '0';
                                    } else {
                                        i5 = i10;
                                    }
                                } else {
                                    i5 = i9;
                                }
                            }
                        } else {
                            i5 = i8;
                        }
                    }
                } else {
                    i5 = i7;
                }
            }
        }
        if (z) {
            iCharAt = -iCharAt;
        }
        Integer numValueOf = Integer.valueOf(iCharAt);
        h32Var.f2908i = null;
        h32Var.e = numValueOf;
        return i5;
    }

    @Override // defpackage.t45
    public final void printTo(Appendable appendable, long j, r61 r61Var, int i2, DateTimeZone dateTimeZone, Locale locale) throws IOException {
        String str;
        if (dateTimeZone == null) {
            return;
        }
        if (i2 == 0 && (str = this.a) != null) {
            appendable.append(str);
            return;
        }
        if (i2 >= 0) {
            appendable.append('+');
        } else {
            appendable.append('-');
            i2 = -i2;
        }
        int i3 = i2 / 3600000;
        px3.a(appendable, i3, 2);
        int i4 = this.e;
        if (i4 == 1) {
            return;
        }
        int i5 = i2 - (i3 * 3600000);
        int i6 = this.d;
        if (i5 != 0 || i6 > 1) {
            int i7 = i5 / 60000;
            boolean z = this.c;
            if (z) {
                appendable.append(':');
            }
            px3.a(appendable, i7, 2);
            if (i4 == 2) {
                return;
            }
            int i8 = i5 - (i7 * 60000);
            if (i8 != 0 || i6 > 2) {
                int i9 = i8 / 1000;
                if (z) {
                    appendable.append(':');
                }
                px3.a(appendable, i9, 2);
                if (i4 == 3) {
                    return;
                }
                int i10 = i8 - (i9 * 1000);
                if (i10 != 0 || i6 > 3) {
                    if (z) {
                        appendable.append('.');
                    }
                    px3.a(appendable, i10, 3);
                }
            }
        }
    }

    @Override // defpackage.t45
    public final void printTo(Appendable appendable, xm8 xm8Var, Locale locale) {
    }
}
