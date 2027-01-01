package defpackage;

import java.io.IOException;
import org.joda.time.DurationFieldType;
import org.joda.time.MutablePeriod;
import org.joda.time.PeriodType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class go7 implements no7, mo7 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final go7[] e;
    public final ho7 f;

    public go7(go7 go7Var, ko7 ko7Var) {
        this.a = go7Var.a;
        this.b = go7Var.b;
        this.c = go7Var.c;
        this.d = go7Var.d;
        this.e = go7Var.e;
        ho7 ho7Var = go7Var.f;
        this.f = ho7Var != null ? new fo7(ho7Var, ko7Var) : ko7Var;
    }

    public static boolean f(PeriodType periodType, int i2) {
        switch (i2) {
            case 0:
                return periodType.isSupported(DurationFieldType.years());
            case 1:
                return periodType.isSupported(DurationFieldType.months());
            case 2:
                return periodType.isSupported(DurationFieldType.weeks());
            case 3:
                return periodType.isSupported(DurationFieldType.days());
            case 4:
                return periodType.isSupported(DurationFieldType.hours());
            case 5:
                return periodType.isSupported(DurationFieldType.minutes());
            case 6:
                return periodType.isSupported(DurationFieldType.seconds());
            case 7:
                return periodType.isSupported(DurationFieldType.millis());
            case 8:
            case 9:
                return periodType.isSupported(DurationFieldType.seconds()) || periodType.isSupported(DurationFieldType.millis());
            default:
                return false;
        }
    }

    public static int g(String str, int i2, int i3) {
        if (i3 >= 10) {
            return Integer.parseInt(str.substring(i2, i3 + i2));
        }
        boolean z = false;
        if (i3 > 0) {
            int i4 = i2 + 1;
            char cCharAt = str.charAt(i2);
            int i5 = i3 - 1;
            if (cCharAt == '-') {
                i5 = i3 - 2;
                if (i5 >= 0) {
                    cCharAt = str.charAt(i4);
                    z = true;
                    i4 = i2 + 2;
                }
            }
            int i6 = cCharAt - '0';
            while (true) {
                int i7 = i5 - 1;
                if (i5 <= 0) {
                    break;
                }
                int iCharAt = (str.charAt(i4) + ((i6 << 3) + (i6 << 1))) - 48;
                i5 = i7;
                i4++;
                i6 = iCharAt;
            }
            return z ? -i6 : i6;
        }
        return 0;
    }

    public static void h(MutablePeriod mutablePeriod, int i2, int i3) {
        switch (i2) {
            case 0:
                mutablePeriod.setYears(i3);
                break;
            case 1:
                mutablePeriod.setMonths(i3);
                break;
            case 2:
                mutablePeriod.setWeeks(i3);
                break;
            case 3:
                mutablePeriod.setDays(i3);
                break;
            case 4:
                mutablePeriod.setHours(i3);
                break;
            case 5:
                mutablePeriod.setMinutes(i3);
                break;
            case 6:
                mutablePeriod.setSeconds(i3);
                break;
            case 7:
                mutablePeriod.setMillis(i3);
                break;
        }
    }

    @Override // defpackage.mo7
    public final int a(MutablePeriod mutablePeriod, String str, int i2) {
        int iF;
        int i3;
        int iG;
        char cCharAt;
        int i4 = i2;
        boolean z = this.b == 4;
        if (i4 < str.length()) {
            ho7 ho7Var = this.f;
            int i5 = -1;
            if (ho7Var == null || z) {
                iF = -1;
            } else {
                iF = ho7Var.f(i4, str);
                if (iF < 0) {
                    return !z ? ~iF : iF;
                }
                z = true;
            }
            int i6 = this.d;
            if (z || f(mutablePeriod.getPeriodType(), i6)) {
                int i7 = this.c;
                int iMin = iF > 0 ? Math.min(i7, iF - i4) : Math.min(i7, str.length() - i4);
                int i8 = 0;
                boolean z2 = false;
                boolean z3 = false;
                while (true) {
                    if (i8 >= iMin) {
                        i3 = 1;
                        break;
                    }
                    int i9 = i4 + i8;
                    i3 = 1;
                    char cCharAt2 = str.charAt(i9);
                    if (i8 == 0 && (cCharAt2 == '-' || cCharAt2 == '+')) {
                        z3 = cCharAt2 == '-';
                        int i10 = i8 + 1;
                        if (i10 >= iMin || (cCharAt = str.charAt(i9 + 1)) < '0' || cCharAt > '9') {
                            break;
                        }
                        if (z3) {
                            i8 = i10;
                        } else {
                            i4++;
                        }
                        iMin = Math.min(iMin + 1, str.length() - i4);
                    } else {
                        if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                            z2 = true;
                        } else {
                            if ((cCharAt2 != '.' && cCharAt2 != ',') || ((i6 != 8 && i6 != 9) || i5 >= 0)) {
                                break;
                            }
                            iMin = Math.min(iMin + 1, str.length() - i4);
                            i5 = i9 + 1;
                        }
                        i8++;
                    }
                }
                if (!z2) {
                    return ~i4;
                }
                if (iF >= 0 && i4 + i8 != iF) {
                    return i4;
                }
                if (i6 != 8 && i6 != 9) {
                    h(mutablePeriod, i6, g(str, i4, i8));
                } else if (i5 < 0) {
                    h(mutablePeriod, 6, g(str, i4, i8));
                    h(mutablePeriod, 7, 0);
                } else {
                    int iG2 = g(str, i4, (i5 - i4) - 1);
                    h(mutablePeriod, 6, iG2);
                    int i11 = (i4 + i8) - i5;
                    if (i11 <= 0) {
                        iG = 0;
                    } else {
                        if (i11 >= 3) {
                            iG = g(str, i5, 3);
                        } else {
                            int iG3 = g(str, i5, i11);
                            iG = i11 == i3 ? iG3 * 100 : iG3 * 10;
                        }
                        if (z3 || iG2 < 0) {
                            iG = -iG;
                        }
                    }
                    h(mutablePeriod, 7, iG);
                }
                int i12 = i4 + i8;
                return (i12 < 0 || ho7Var == null) ? i12 : ho7Var.d(i12, str);
            }
        } else if (z) {
            return ~i4;
        }
        return i4;
    }

    @Override // defpackage.no7
    public final int b(j2 j2Var) {
        long jE = e(j2Var);
        if (jE == Long.MAX_VALUE) {
            return 0;
        }
        int iMax = Math.max(px3.c(jE), this.a);
        int i2 = this.d;
        if (i2 >= 8) {
            int iMax2 = Math.max(iMax, jE < 0 ? 5 : 4);
            iMax = (i2 == 9 && Math.abs(jE) % 1000 == 0) ? iMax2 - 3 : iMax2 + 1;
            jE /= 1000;
        }
        int i3 = (int) jE;
        ho7 ho7Var = this.f;
        return ho7Var != null ? ho7Var.a(i3) + iMax : iMax;
    }

    @Override // defpackage.no7
    public final int c(j2 j2Var, int i2) {
        if (i2 <= 0) {
            return 0;
        }
        return (this.b == 4 || e(j2Var) != Long.MAX_VALUE) ? 1 : 0;
    }

    @Override // defpackage.no7
    public final void d(StringBuffer stringBuffer, j2 j2Var) {
        long jE = e(j2Var);
        if (jE == Long.MAX_VALUE) {
            return;
        }
        int i2 = (int) jE;
        int i3 = this.d;
        if (i3 >= 8) {
            i2 = (int) (jE / 1000);
        }
        int length = stringBuffer.length();
        int i4 = this.a;
        try {
            if (i4 <= 1) {
                px3.b(stringBuffer, i2);
            } else {
                px3.a(stringBuffer, i2, i4);
            }
        } catch (IOException unused) {
        }
        if (i3 >= 8) {
            int iAbs = (int) (Math.abs(jE) % 1000);
            if (i3 == 8 || iAbs > 0) {
                if (jE < 0 && jE > -1000) {
                    stringBuffer.insert(length, '-');
                }
                stringBuffer.append('.');
                try {
                    px3.a(stringBuffer, iAbs, 3);
                } catch (IOException unused2) {
                }
            }
        }
        ho7 ho7Var = this.f;
        if (ho7Var != null) {
            ho7Var.e(stringBuffer, i2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0082  */
    /* JADX WARN: Code duplicated, block: B:27:0x0088  */
    /* JADX WARN: Code duplicated, block: B:29:0x008b  */
    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    /* JADX WARN: Code duplicated, block: B:37:0x009c A[LOOP:0: B:33:0x0093->B:37:0x009c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:43:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c3 A[LOOP:2: B:50:0x00ba->B:54:0x00c3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:57:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:60:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00de A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:67:0x009f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e4 A[EDGE_INSN: B:69:0x00e4->B:66:0x00e4 BREAK  A[LOOP:0: B:33:0x0093->B:37:0x009c], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00b3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00de A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00e4 A[EDGE_INSN: B:75:0x00e4->B:66:0x00e4 BREAK  A[LOOP:2: B:50:0x00ba->B:54:0x00c3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00d0 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:82:? A[RETURN, SYNTHETIC] */
    public final long e(j2 j2Var) {
        int i2;
        long j;
        int i3;
        go7[] go7VarArr;
        int size;
        int iMin;
        int size2;
        int i4;
        int i5 = this.b;
        PeriodType periodType = i5 == 4 ? null : j2Var.getPeriodType();
        int i6 = this.d;
        if (periodType != null && !f(periodType, i6)) {
            return Long.MAX_VALUE;
        }
        switch (i6) {
            case 0:
                i2 = j2Var.get(DurationFieldType.years());
                j = i2;
                if (j == 0) {
                    i3 = 0;
                    go7VarArr = this.e;
                    if (i5 == 1) {
                        size = j2Var.size();
                        while (true) {
                            if (i3 < size) {
                                if (j2Var.getValue(i3) != 0) {
                                    return Long.MAX_VALUE;
                                }
                                i3++;
                            } else {
                                if (go7VarArr[i6] != this) {
                                    return Long.MAX_VALUE;
                                }
                                iMin = Math.min(i6, 8);
                                while (true) {
                                    iMin--;
                                    if (iMin < 0) {
                                        break;
                                    }
                                    if (!f(periodType, iMin) && go7VarArr[iMin] != null) {
                                        return Long.MAX_VALUE;
                                    }
                                }
                            }
                        }
                    } else if (i5 == 2) {
                        size2 = j2Var.size();
                        while (true) {
                            if (i3 < size2) {
                                if (j2Var.getValue(i3) != 0) {
                                    return Long.MAX_VALUE;
                                }
                                i3++;
                            } else {
                                if (go7VarArr[i6] != this) {
                                    return Long.MAX_VALUE;
                                }
                                i4 = i6 + 1;
                                while (true) {
                                    if (i4 > 9) {
                                        break;
                                    }
                                    if (!f(periodType, i4) && go7VarArr[i4] != null) {
                                        return Long.MAX_VALUE;
                                    }
                                    i4++;
                                }
                            }
                        }
                    } else if (i5 == 5) {
                        return Long.MAX_VALUE;
                    }
                }
                return j;
            case 1:
                i2 = j2Var.get(DurationFieldType.months());
                j = i2;
                if (j == 0) {
                    i3 = 0;
                    go7VarArr = this.e;
                    if (i5 == 1) {
                        size = j2Var.size();
                        while (true) {
                            if (i3 < size) {
                                if (j2Var.getValue(i3) != 0) {
                                    return Long.MAX_VALUE;
                                }
                                i3++;
                            } else {
                                if (go7VarArr[i6] != this) {
                                    return Long.MAX_VALUE;
                                }
                                iMin = Math.min(i6, 8);
                                while (true) {
                                    iMin--;
                                    if (iMin < 0) {
                                        break;
                                        break;
                                    }
                                    if (!f(periodType, iMin)) {
                                    }
                                }
                            }
                        }
                    } else {
                        if (i5 == 2) {
                            if (i5 == 5) {
                                break;
                            }
                            return Long.MAX_VALUE;
                        }
                        size2 = j2Var.size();
                        while (true) {
                            if (i3 < size2) {
                                if (j2Var.getValue(i3) != 0) {
                                    return Long.MAX_VALUE;
                                }
                                i3++;
                            } else {
                                if (go7VarArr[i6] != this) {
                                    return Long.MAX_VALUE;
                                }
                                i4 = i6 + 1;
                                while (true) {
                                    if (i4 > 9) {
                                        break;
                                        break;
                                    }
                                    if (!f(periodType, i4)) {
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                }
                return j;
            case 2:
                i2 = j2Var.get(DurationFieldType.weeks());
                j = i2;
                if (j == 0) {
                    i3 = 0;
                    go7VarArr = this.e;
                    if (i5 == 1) {
                        size = j2Var.size();
                        while (true) {
                            if (i3 < size) {
                                if (j2Var.getValue(i3) != 0) {
                                    return Long.MAX_VALUE;
                                }
                                i3++;
                            } else {
                                if (go7VarArr[i6] != this) {
                                    return Long.MAX_VALUE;
                                }
                                iMin = Math.min(i6, 8);
                                while (true) {
                                    iMin--;
                                    if (iMin < 0) {
                                        break;
                                        break;
                                    }
                                    if (!f(periodType, iMin)) {
                                    }
                                }
                            }
                        }
                    } else {
                        if (i5 == 2) {
                            if (i5 == 5) {
                                break;
                            }
                            return Long.MAX_VALUE;
                        }
                        size2 = j2Var.size();
                        while (true) {
                            if (i3 < size2) {
                                if (j2Var.getValue(i3) != 0) {
                                    return Long.MAX_VALUE;
                                }
                                i3++;
                            } else {
                                if (go7VarArr[i6] != this) {
                                    return Long.MAX_VALUE;
                                }
                                i4 = i6 + 1;
                                while (true) {
                                    if (i4 > 9) {
                                        break;
                                        break;
                                    }
                                    if (!f(periodType, i4)) {
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                }
                return j;
            case 3:
                i2 = j2Var.get(DurationFieldType.days());
                j = i2;
                if (j == 0) {
                    i3 = 0;
                    go7VarArr = this.e;
                    if (i5 == 1) {
                        size = j2Var.size();
                        while (true) {
                            if (i3 < size) {
                                if (j2Var.getValue(i3) != 0) {
                                    return Long.MAX_VALUE;
                                }
                                i3++;
                            } else {
                                if (go7VarArr[i6] != this) {
                                    return Long.MAX_VALUE;
                                }
                                iMin = Math.min(i6, 8);
                                while (true) {
                                    iMin--;
                                    if (iMin < 0) {
                                        break;
                                        break;
                                    }
                                    if (!f(periodType, iMin)) {
                                    }
                                }
                            }
                        }
                    } else {
                        if (i5 == 2) {
                            if (i5 == 5) {
                                break;
                            }
                            return Long.MAX_VALUE;
                        }
                        size2 = j2Var.size();
                        while (true) {
                            if (i3 < size2) {
                                if (j2Var.getValue(i3) != 0) {
                                    return Long.MAX_VALUE;
                                }
                                i3++;
                            } else {
                                if (go7VarArr[i6] != this) {
                                    return Long.MAX_VALUE;
                                }
                                i4 = i6 + 1;
                                while (true) {
                                    if (i4 > 9) {
                                        break;
                                        break;
                                    }
                                    if (!f(periodType, i4)) {
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                }
                return j;
            case 4:
                i2 = j2Var.get(DurationFieldType.hours());
                j = i2;
                if (j == 0) {
                    i3 = 0;
                    go7VarArr = this.e;
                    if (i5 == 1) {
                        size = j2Var.size();
                        while (true) {
                            if (i3 < size) {
                                if (j2Var.getValue(i3) != 0) {
                                    return Long.MAX_VALUE;
                                }
                                i3++;
                            } else {
                                if (go7VarArr[i6] != this) {
                                    return Long.MAX_VALUE;
                                }
                                iMin = Math.min(i6, 8);
                                while (true) {
                                    iMin--;
                                    if (iMin < 0) {
                                        break;
                                        break;
                                    }
                                    if (!f(periodType, iMin)) {
                                    }
                                }
                            }
                        }
                    } else {
                        if (i5 == 2) {
                            if (i5 == 5) {
                                break;
                            }
                            return Long.MAX_VALUE;
                        }
                        size2 = j2Var.size();
                        while (true) {
                            if (i3 < size2) {
                                if (j2Var.getValue(i3) != 0) {
                                    return Long.MAX_VALUE;
                                }
                                i3++;
                            } else {
                                if (go7VarArr[i6] != this) {
                                    return Long.MAX_VALUE;
                                }
                                i4 = i6 + 1;
                                while (true) {
                                    if (i4 > 9) {
                                        break;
                                        break;
                                    }
                                    if (!f(periodType, i4)) {
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                }
                return j;
            case 5:
                i2 = j2Var.get(DurationFieldType.minutes());
                j = i2;
                if (j == 0) {
                    i3 = 0;
                    go7VarArr = this.e;
                    if (i5 == 1) {
                        size = j2Var.size();
                        while (true) {
                            if (i3 < size) {
                                if (j2Var.getValue(i3) != 0) {
                                    return Long.MAX_VALUE;
                                }
                                i3++;
                            } else {
                                if (go7VarArr[i6] != this) {
                                    return Long.MAX_VALUE;
                                }
                                iMin = Math.min(i6, 8);
                                while (true) {
                                    iMin--;
                                    if (iMin < 0) {
                                        break;
                                        break;
                                    }
                                    if (!f(periodType, iMin)) {
                                    }
                                }
                            }
                        }
                    } else {
                        if (i5 == 2) {
                            if (i5 == 5) {
                                break;
                            }
                            return Long.MAX_VALUE;
                        }
                        size2 = j2Var.size();
                        while (true) {
                            if (i3 < size2) {
                                if (j2Var.getValue(i3) != 0) {
                                    return Long.MAX_VALUE;
                                }
                                i3++;
                            } else {
                                if (go7VarArr[i6] != this) {
                                    return Long.MAX_VALUE;
                                }
                                i4 = i6 + 1;
                                while (true) {
                                    if (i4 > 9) {
                                        break;
                                        break;
                                    }
                                    if (!f(periodType, i4)) {
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                }
                return j;
            case 6:
                i2 = j2Var.get(DurationFieldType.seconds());
                j = i2;
                if (j == 0) {
                    i3 = 0;
                    go7VarArr = this.e;
                    if (i5 == 1) {
                        size = j2Var.size();
                        while (true) {
                            if (i3 < size) {
                                if (j2Var.getValue(i3) != 0) {
                                    return Long.MAX_VALUE;
                                }
                                i3++;
                            } else {
                                if (go7VarArr[i6] != this) {
                                    return Long.MAX_VALUE;
                                }
                                iMin = Math.min(i6, 8);
                                while (true) {
                                    iMin--;
                                    if (iMin < 0) {
                                        break;
                                        break;
                                    }
                                    if (!f(periodType, iMin)) {
                                    }
                                }
                            }
                        }
                    } else {
                        if (i5 == 2) {
                            if (i5 == 5) {
                                break;
                            }
                            return Long.MAX_VALUE;
                        }
                        size2 = j2Var.size();
                        while (true) {
                            if (i3 < size2) {
                                if (j2Var.getValue(i3) != 0) {
                                    return Long.MAX_VALUE;
                                }
                                i3++;
                            } else {
                                if (go7VarArr[i6] != this) {
                                    return Long.MAX_VALUE;
                                }
                                i4 = i6 + 1;
                                while (true) {
                                    if (i4 > 9) {
                                        break;
                                        break;
                                    }
                                    if (!f(periodType, i4)) {
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                }
                return j;
            case 7:
                i2 = j2Var.get(DurationFieldType.millis());
                j = i2;
                if (j == 0) {
                    i3 = 0;
                    go7VarArr = this.e;
                    if (i5 == 1) {
                        size = j2Var.size();
                        while (true) {
                            if (i3 < size) {
                                if (j2Var.getValue(i3) != 0) {
                                    return Long.MAX_VALUE;
                                }
                                i3++;
                            } else {
                                if (go7VarArr[i6] != this) {
                                    return Long.MAX_VALUE;
                                }
                                iMin = Math.min(i6, 8);
                                while (true) {
                                    iMin--;
                                    if (iMin < 0) {
                                        break;
                                        break;
                                    }
                                    if (!f(periodType, iMin)) {
                                    }
                                }
                            }
                        }
                    } else {
                        if (i5 == 2) {
                            if (i5 == 5) {
                                break;
                            }
                            return Long.MAX_VALUE;
                        }
                        size2 = j2Var.size();
                        while (true) {
                            if (i3 < size2) {
                                if (j2Var.getValue(i3) != 0) {
                                    return Long.MAX_VALUE;
                                }
                                i3++;
                            } else {
                                if (go7VarArr[i6] != this) {
                                    return Long.MAX_VALUE;
                                }
                                i4 = i6 + 1;
                                while (true) {
                                    if (i4 > 9) {
                                        break;
                                        break;
                                    }
                                    if (!f(periodType, i4)) {
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                }
                return j;
            case 8:
            case 9:
                j = (((long) j2Var.get(DurationFieldType.seconds())) * 1000) + ((long) j2Var.get(DurationFieldType.millis()));
                if (j == 0) {
                    i3 = 0;
                    go7VarArr = this.e;
                    if (i5 == 1) {
                        size = j2Var.size();
                        while (true) {
                            if (i3 < size) {
                                if (j2Var.getValue(i3) != 0) {
                                    return Long.MAX_VALUE;
                                }
                                i3++;
                            } else {
                                if (go7VarArr[i6] != this) {
                                    return Long.MAX_VALUE;
                                }
                                iMin = Math.min(i6, 8);
                                while (true) {
                                    iMin--;
                                    if (iMin < 0) {
                                        break;
                                        break;
                                    }
                                    if (!f(periodType, iMin)) {
                                    }
                                }
                            }
                        }
                    } else {
                        if (i5 == 2) {
                            if (i5 == 5) {
                                break;
                            }
                            return Long.MAX_VALUE;
                        }
                        size2 = j2Var.size();
                        while (true) {
                            if (i3 < size2) {
                                if (j2Var.getValue(i3) != 0) {
                                    return Long.MAX_VALUE;
                                }
                                i3++;
                            } else {
                                if (go7VarArr[i6] != this) {
                                    return Long.MAX_VALUE;
                                }
                                i4 = i6 + 1;
                                while (true) {
                                    if (i4 > 9) {
                                        break;
                                        break;
                                    }
                                    if (!f(periodType, i4)) {
                                    }
                                    i4++;
                                }
                            }
                        }
                    }
                }
                return j;
            default:
                return Long.MAX_VALUE;
        }
    }

    public go7(int i2, go7[] go7VarArr) {
        this.a = 1;
        this.b = 2;
        this.c = 10;
        this.d = i2;
        this.e = go7VarArr;
        this.f = null;
    }
}
