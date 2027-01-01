package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a1b {
    public static final EmptyList a = EmptyList.INSTANCE;

    static {
        int i2 = kd1.j;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003a  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e3  */
    public static final List a(String str) {
        char c;
        float[] fArr;
        if (str == null) {
            return a;
        }
        oc2 oc2Var = new oc2(7);
        ArrayList arrayList = (ArrayList) oc2Var.d;
        arrayList.clear();
        int i2 = 1;
        int i3 = 0;
        int i4 = 1;
        while (i4 < str.length()) {
            while (i4 < str.length()) {
                char cCharAt = str.charAt(i4);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        break;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i4++;
            }
            String strSubstring = str.substring(i3, i4);
            int length = strSubstring.length() - i2;
            int i5 = 0;
            int i6 = 0;
            while (true) {
                c = ' ';
                if (i5 > length) {
                    break;
                }
                int i7 = Intrinsics.c(strSubstring.charAt(i6 == 0 ? i5 : length), 32) <= 0 ? i2 : 0;
                if (i6 == 0) {
                    if (i7 == 0) {
                        i6 = i2;
                    } else {
                        i5++;
                    }
                } else {
                    if (i7 == 0) {
                        break;
                    }
                    length--;
                }
            }
            String string = strSubstring.subSequence(i5, length + 1).toString();
            if (string.length() > 0) {
                if (string.charAt(0) == 'z' || string.charAt(0) == 'Z') {
                    fArr = new float[0];
                } else {
                    int length2 = string.length();
                    float[] fArr2 = new float[length2];
                    int length3 = string.length();
                    int i8 = 0;
                    int i9 = i2;
                    while (i9 < length3) {
                        boolean z = false;
                        boolean z2 = false;
                        boolean z3 = false;
                        boolean z4 = false;
                        int i10 = i9;
                        while (i10 < string.length()) {
                            char cCharAt2 = string.charAt(i10);
                            if (cCharAt2 == c || cCharAt2 == ',') {
                                z = false;
                                z3 = true;
                            } else if (cCharAt2 == '-') {
                                if (i10 == i9 || z) {
                                    z = false;
                                } else {
                                    z = false;
                                    z3 = true;
                                    z4 = true;
                                }
                            } else if (cCharAt2 == '.') {
                                if (z2) {
                                    z = false;
                                    z3 = true;
                                    z4 = true;
                                } else {
                                    z = false;
                                    z2 = true;
                                }
                            } else if (cCharAt2 == 'e' || cCharAt2 == 'E') {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z3) {
                                break;
                            }
                            i10++;
                            c = ' ';
                        }
                        if (i9 < i10) {
                            fArr2[i8] = Float.parseFloat(string.substring(i9, i10));
                            i8++;
                        }
                        i9 = z4 ? i10 : i10 + 1;
                        c = ' ';
                    }
                    if (i8 < 0) {
                        gx8.c();
                        return null;
                    }
                    if (length2 < 0) {
                        kd4.l();
                        return null;
                    }
                    int iMin = Math.min(i8, length2);
                    fArr = new float[i8];
                    System.arraycopy(fArr2, 0, fArr, 0, iMin);
                }
                oc2Var.b(string.charAt(0), fArr);
            }
            i3 = i4;
            i4++;
            i2 = 1;
        }
        if (i4 - i3 == 1 && i3 < str.length()) {
            oc2Var.b(str.charAt(i3), new float[0]);
        }
        return arrayList;
    }
}
