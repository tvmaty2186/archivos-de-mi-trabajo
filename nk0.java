package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class nk0 {
    public static final String b;
    public static final String c;
    public static final nk0 d;
    public static final nk0 e;
    public final boolean a;

    static {
        eg0 eg0Var = n9a.c;
        b = Character.toString((char) 8206);
        c = Character.toString((char) 8207);
        d = new nk0(false);
        e = new nk0(true);
    }

    public nk0(boolean z) {
        eg0 eg0Var = n9a.a;
        this.a = z;
    }

    public static int a(CharSequence charSequence) {
        byte directionality;
        mk0 mk0Var = new mk0(charSequence);
        mk0Var.c = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = mk0Var.c;
            if (i5 >= mk0Var.b || i2 != 0) {
                break;
            }
            CharSequence charSequence2 = mk0Var.a;
            char cCharAt = charSequence2.charAt(i5);
            mk0Var.d = cCharAt;
            boolean zIsHighSurrogate = Character.isHighSurrogate(cCharAt);
            int i6 = mk0Var.c;
            if (zIsHighSurrogate) {
                int iCodePointAt = Character.codePointAt(charSequence2, i6);
                mk0Var.c = Character.charCount(iCodePointAt) + mk0Var.c;
                directionality = Character.getDirectionality(iCodePointAt);
            } else {
                mk0Var.c = i6 + 1;
                char c2 = mk0Var.d;
                directionality = c2 < 1792 ? mk0.e[c2] : Character.getDirectionality(c2);
            }
            if (directionality != 0) {
                if (directionality == 1 || directionality == 2) {
                    if (i4 == 0) {
                        return 1;
                    }
                } else if (directionality != 9) {
                    switch (directionality) {
                        case 14:
                        case 15:
                            i4++;
                            i3 = -1;
                            continue;
                        case 16:
                        case 17:
                            i4++;
                            i3 = 1;
                            continue;
                        case 18:
                            i4--;
                            i3 = 0;
                            continue;
                    }
                }
            } else if (i4 == 0) {
                return -1;
            }
            i2 = i4;
        }
        if (i2 != 0) {
            if (i3 == 0) {
                while (mk0Var.c > 0) {
                    switch (mk0Var.a()) {
                        case 14:
                        case 15:
                            if (i2 == i4) {
                                return -1;
                            }
                            i4--;
                            break;
                        case 16:
                        case 17:
                            if (i2 == i4) {
                                return 1;
                            }
                            i4--;
                            break;
                        case 18:
                            i4++;
                            break;
                        default:
                            break;
                    }
                }
            } else {
                return i3;
            }
        }
        return 0;
    }

    public static int b(CharSequence charSequence) {
        mk0 mk0Var = new mk0(charSequence);
        mk0Var.c = mk0Var.b;
        int i2 = 0;
        while (true) {
            int i3 = i2;
            while (true) {
                if (mk0Var.c <= 0) {
                    return 0;
                }
                byte bA = mk0Var.a();
                if (bA != 0) {
                    if (bA == 1 || bA == 2) {
                        if (i2 == 0) {
                            return 1;
                        }
                        if (i3 == 0) {
                            break;
                        }
                    } else if (bA != 9) {
                        switch (bA) {
                            case 14:
                            case 15:
                                if (i3 == i2) {
                                    return -1;
                                }
                                i2--;
                                break;
                            case 16:
                            case 17:
                                if (i3 == i2) {
                                    return 1;
                                }
                                i2--;
                                break;
                            case 18:
                                i2++;
                                break;
                            default:
                                if (i3 != 0) {
                                    break;
                                } else {
                                    break;
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    if (i2 == 0) {
                        return -1;
                    }
                    if (i3 == 0) {
                        break;
                    }
                }
            }
        }
    }

    public static nk0 c() {
        return TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? e : d;
    }

    public final SpannableStringBuilder d(CharSequence charSequence) {
        String str;
        eg0 eg0Var = n9a.c;
        if (charSequence == null) {
            return null;
        }
        boolean zM = eg0Var.m(charSequence, charSequence.length());
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean zM2 = (zM ? n9a.b : n9a.a).m(charSequence, charSequence.length());
        String str2 = "";
        String str3 = c;
        String str4 = b;
        boolean z = this.a;
        if (z || !(zM2 || a(charSequence) == 1)) {
            str = (!z || (zM2 && a(charSequence) != -1)) ? "" : str3;
        } else {
            str = str4;
        }
        spannableStringBuilder.append((CharSequence) str);
        if (zM != z) {
            spannableStringBuilder.append(zM ? (char) 8235 : (char) 8234);
            spannableStringBuilder.append(charSequence);
            spannableStringBuilder.append((char) 8236);
        } else {
            spannableStringBuilder.append(charSequence);
        }
        boolean zM3 = (zM ? n9a.b : n9a.a).m(charSequence, charSequence.length());
        if (!z && (zM3 || b(charSequence) == 1)) {
            str2 = str4;
        } else if (z && (!zM3 || b(charSequence) == -1)) {
            str2 = str3;
        }
        spannableStringBuilder.append((CharSequence) str2);
        return spannableStringBuilder;
    }
}
