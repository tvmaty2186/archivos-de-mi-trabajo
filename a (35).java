package org.joda.time.format;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.TsExtractor;
import defpackage.a32;
import defpackage.b32;
import defpackage.c32;
import defpackage.d32;
import defpackage.pz;
import defpackage.r22;
import defpackage.zg0;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReferenceArray;
import org.joda.time.DateTime;
import org.joda.time.DateTimeFieldType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class a {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    static {
        new AtomicReferenceArray(25);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x019f  */
    /* JADX WARN: Code duplicated, block: B:101:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:171:0x023f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0105  */
    /* JADX WARN: Code duplicated, block: B:68:0x0109  */
    /* JADX WARN: Code duplicated, block: B:70:0x010d  */
    /* JADX WARN: Code duplicated, block: B:72:0x011c  */
    /* JADX WARN: Code duplicated, block: B:75:0x0124 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0126 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:77:0x0128  */
    /* JADX WARN: Code duplicated, block: B:79:0x0130  */
    /* JADX WARN: Code duplicated, block: B:81:0x0133  */
    /* JADX WARN: Code duplicated, block: B:82:0x014c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0165  */
    /* JADX WARN: Code duplicated, block: B:85:0x016b  */
    /* JADX WARN: Code duplicated, block: B:87:0x017a  */
    /* JADX WARN: Code duplicated, block: B:90:0x0182 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:91:0x0184 A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:95:0x018e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:96:0x0190  */
    /* JADX WARN: Code duplicated, block: B:99:0x0196  */
    /* JADX WARN: Switch 'out' block B:66:0x0105 for B:41:0x0079 already processed. Defaulting to fallback option. */
    public static r22 a(String str) {
        r22 r22Var;
        int i2;
        String strB;
        int length;
        boolean z;
        String strB2;
        int length2;
        boolean z2;
        if (str.length() == 0) {
            zg0.p("Invalid pattern specification");
            return null;
        }
        ConcurrentHashMap concurrentHashMap = a;
        r22 r22Var2 = (r22) concurrentHashMap.get(str);
        if (r22Var2 != null) {
            return r22Var2;
        }
        pz pzVar = new pz(28);
        int length3 = str.length();
        int[] iArr = new int[1];
        int i3 = 0;
        while (i3 < length3) {
            iArr[0] = i3;
            String strB3 = b(str, iArr);
            int i4 = iArr[0];
            int length4 = strB3.length();
            if (length4 == 0) {
                break;
            }
            char cCharAt = strB3.charAt(0);
            if (cCharAt == '\'') {
                String strSubstring = strB3.substring(1);
                if (strSubstring.length() == 1) {
                    pzVar.D(strSubstring.charAt(0));
                } else {
                    pzVar.E(new String(strSubstring));
                }
            } else if (cCharAt == 'K') {
                pzVar.y(DateTimeFieldType.hourOfHalfday(), length4, 2);
            } else if (cCharAt != 'M') {
                if (cCharAt == 'S') {
                    pzVar.C(DateTimeFieldType.secondOfDay(), length4, length4);
                } else if (cCharAt == 'a') {
                    pzVar.K(DateTimeFieldType.halfdayOfDay());
                } else if (cCharAt == 'h') {
                    pzVar.y(DateTimeFieldType.clockhourOfHalfday(), length4, 2);
                } else if (cCharAt == 'k') {
                    pzVar.y(DateTimeFieldType.clockhourOfDay(), length4, 2);
                } else if (cCharAt == 'm') {
                    pzVar.y(DateTimeFieldType.minuteOfHour(), length4, 2);
                } else if (cCharAt == 's') {
                    pzVar.y(DateTimeFieldType.secondOfMinute(), length4, 2);
                } else if (cCharAt == 'G') {
                    pzVar.K(DateTimeFieldType.era());
                } else if (cCharAt == 'H') {
                    pzVar.y(DateTimeFieldType.hourOfDay(), length4, 2);
                } else if (cCharAt == 'Y') {
                    if (length4 != 2) {
                        if (i4 + 1 < length3) {
                            iArr[0] = iArr[0] + 1;
                            strB2 = b(str, iArr);
                            length2 = strB2.length();
                            if (length2 > 0) {
                                switch (strB2.charAt(0)) {
                                    case 'M':
                                        if (length2 <= 2) {
                                            z2 = false;
                                            break;
                                        }
                                    case 'C':
                                    case 'D':
                                    case 'F':
                                    case 'H':
                                    case BANNER_SIZE_NEGOTIATED_VALUE:
                                    case 'S':
                                    case 'W':
                                    case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                                    case 'c':
                                    case 'd':
                                    case 'e':
                                    case 'h':
                                    case 'k':
                                    case 'm':
                                    case 's':
                                    case JSON_ENCODE_ERROR_VALUE:
                                    case 'x':
                                    case TPAT_ERROR_VALUE:
                                        z2 = true;
                                        break;
                                    default:
                                        z2 = false;
                                        break;
                                }
                            } else {
                                z2 = false;
                            }
                            z = !z2;
                            iArr[0] = iArr[0] - 1;
                        } else {
                            z = true;
                        }
                        if (cCharAt == 'x') {
                            pzVar.v(new d32(DateTimeFieldType.year(), new DateTime().getYear() - 30, z));
                        } else {
                            pzVar.v(new d32(DateTimeFieldType.weekyear(), new DateTime().getWeekyear() - 30, z));
                        }
                    } else {
                        i2 = 9;
                        if (i4 + 1 < length3) {
                            iArr[0] = iArr[0] + 1;
                            strB = b(str, iArr);
                            length = strB.length();
                            if (length > 0) {
                                switch (strB.charAt(0)) {
                                    case 'M':
                                        if (length <= 2) {
                                        }
                                    case 'C':
                                    case 'D':
                                    case 'F':
                                    case 'H':
                                    case BANNER_SIZE_NEGOTIATED_VALUE:
                                    case 'S':
                                    case 'W':
                                    case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                                    case 'c':
                                    case 'd':
                                    case 'e':
                                    case 'h':
                                    case 'k':
                                    case 'm':
                                    case 's':
                                    case JSON_ENCODE_ERROR_VALUE:
                                    case 'x':
                                    case TPAT_ERROR_VALUE:
                                        i2 = length4;
                                        break;
                                }
                            }
                            iArr[0] = iArr[0] - 1;
                        }
                        if (cCharAt != 'Y') {
                            pzVar.y(DateTimeFieldType.yearOfEra(), length4, i2);
                        } else if (cCharAt != 'x') {
                            pzVar.I(DateTimeFieldType.weekyear(), length4, i2);
                        } else if (cCharAt != 'y') {
                            pzVar.I(DateTimeFieldType.year(), length4, i2);
                        }
                    }
                } else if (cCharAt != 'Z') {
                    if (cCharAt == 'd') {
                        pzVar.w(length4);
                    } else if (cCharAt != 'e') {
                        switch (cCharAt) {
                            case 'C':
                                pzVar.I(DateTimeFieldType.centuryOfEra(), length4, length4);
                                continue;
                            case 'D':
                                pzVar.y(DateTimeFieldType.dayOfYear(), length4, 3);
                                continue;
                            case 'E':
                                if (length4 >= 4) {
                                    pzVar.K(DateTimeFieldType.dayOfWeek());
                                    continue;
                                } else {
                                    DateTimeFieldType dateTimeFieldTypeDayOfWeek = DateTimeFieldType.dayOfWeek();
                                    if (dateTimeFieldTypeDayOfWeek == null) {
                                        zg0.p("Field type must not be null");
                                        return null;
                                    }
                                    pzVar.v(new a32(dateTimeFieldTypeDayOfWeek, true));
                                }
                                break;
                            default:
                                switch (cCharAt) {
                                    case JSON_ENCODE_ERROR_VALUE:
                                        pzVar.y(DateTimeFieldType.weekOfWeekyear(), length4, 2);
                                        break;
                                    case 'x':
                                    case TPAT_ERROR_VALUE:
                                        if (length4 != 2) {
                                            i2 = 9;
                                            if (i4 + 1 < length3) {
                                                iArr[0] = iArr[0] + 1;
                                                strB = b(str, iArr);
                                                length = strB.length();
                                                if (length > 0) {
                                                    switch (strB.charAt(0)) {
                                                        case 'M':
                                                            if (length <= 2) {
                                                            }
                                                        case 'C':
                                                        case 'D':
                                                        case 'F':
                                                        case 'H':
                                                        case BANNER_SIZE_NEGOTIATED_VALUE:
                                                        case 'S':
                                                        case 'W':
                                                        case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                                                        case 'c':
                                                        case 'd':
                                                        case 'e':
                                                        case 'h':
                                                        case 'k':
                                                        case 'm':
                                                        case 's':
                                                        case JSON_ENCODE_ERROR_VALUE:
                                                        case 'x':
                                                        case TPAT_ERROR_VALUE:
                                                            i2 = length4;
                                                            break;
                                                    }
                                                }
                                                iArr[0] = iArr[0] - 1;
                                            }
                                            if (cCharAt != 'Y') {
                                                pzVar.y(DateTimeFieldType.yearOfEra(), length4, i2);
                                            } else if (cCharAt != 'x') {
                                                pzVar.I(DateTimeFieldType.weekyear(), length4, i2);
                                            } else if (cCharAt != 'y') {
                                                pzVar.I(DateTimeFieldType.year(), length4, i2);
                                            }
                                        } else {
                                            if (i4 + 1 < length3) {
                                                iArr[0] = iArr[0] + 1;
                                                strB2 = b(str, iArr);
                                                length2 = strB2.length();
                                                if (length2 > 0) {
                                                    switch (strB2.charAt(0)) {
                                                        case 'M':
                                                            if (length2 <= 2) {
                                                                z2 = false;
                                                                break;
                                                            }
                                                        case 'C':
                                                        case 'D':
                                                        case 'F':
                                                        case 'H':
                                                        case BANNER_SIZE_NEGOTIATED_VALUE:
                                                        case 'S':
                                                        case 'W':
                                                        case TsExtractor.TS_STREAM_TYPE_DVBSUBS /* 89 */:
                                                        case 'c':
                                                        case 'd':
                                                        case 'e':
                                                        case 'h':
                                                        case 'k':
                                                        case 'm':
                                                        case 's':
                                                        case JSON_ENCODE_ERROR_VALUE:
                                                        case 'x':
                                                        case TPAT_ERROR_VALUE:
                                                            z2 = true;
                                                            break;
                                                        default:
                                                            z2 = false;
                                                            break;
                                                    }
                                                } else {
                                                    z2 = false;
                                                }
                                                z = !z2;
                                                iArr[0] = iArr[0] - 1;
                                            } else {
                                                z = true;
                                            }
                                            if (cCharAt == 'x') {
                                                pzVar.v(new d32(DateTimeFieldType.weekyear(), new DateTime().getWeekyear() - 30, z));
                                            } else {
                                                pzVar.v(new d32(DateTimeFieldType.year(), new DateTime().getYear() - 30, z));
                                            }
                                        }
                                        break;
                                    case INVALID_ADS_ENDPOINT_VALUE:
                                        if (length4 < 4) {
                                            b32 b32Var = new b32(1);
                                            pzVar.t(b32Var, b32Var);
                                        } else {
                                            pzVar.t(new b32(0), null);
                                            continue;
                                        }
                                        break;
                                    default:
                                        zg0.p("Illegal pattern component: ".concat(strB3));
                                        return null;
                                }
                                break;
                        }
                    } else {
                        pzVar.x(length4);
                    }
                } else if (length4 == 1) {
                    pzVar.v(new c32(null, "Z", false, 2));
                } else if (length4 == 2) {
                    pzVar.v(new c32(null, "Z", true, 2));
                } else {
                    DateTimeFormatterBuilder$TimeZoneId dateTimeFormatterBuilder$TimeZoneId = DateTimeFormatterBuilder$TimeZoneId.INSTANCE;
                    pzVar.t(dateTimeFormatterBuilder$TimeZoneId, dateTimeFormatterBuilder$TimeZoneId);
                }
            } else if (length4 < 3) {
                pzVar.y(DateTimeFieldType.monthOfYear(), length4, 2);
            } else if (length4 >= 4) {
                pzVar.K(DateTimeFieldType.monthOfYear());
            } else {
                DateTimeFieldType dateTimeFieldTypeMonthOfYear = DateTimeFieldType.monthOfYear();
                if (dateTimeFieldTypeMonthOfYear == null) {
                    zg0.p("Field type must not be null");
                    return null;
                }
                pzVar.v(new a32(dateTimeFieldTypeMonthOfYear, true));
            }
            i3 = i4 + 1;
        }
        r22 r22VarQ0 = pzVar.q0();
        return (concurrentHashMap.size() >= 500 || (r22Var = (r22) concurrentHashMap.putIfAbsent(str, r22VarQ0)) == null) ? r22VarQ0 : r22Var;
    }

    public static String b(String str, int[] iArr) {
        StringBuilder sb = new StringBuilder();
        int i2 = iArr[0];
        int length = str.length();
        char cCharAt = str.charAt(i2);
        if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
            sb.append('\'');
            boolean z = false;
            while (i2 < length) {
                char cCharAt2 = str.charAt(i2);
                if (cCharAt2 != '\'') {
                    if (!z && ((cCharAt2 >= 'A' && cCharAt2 <= 'Z') || (cCharAt2 >= 'a' && cCharAt2 <= 'z'))) {
                        i2--;
                        break;
                    }
                    sb.append(cCharAt2);
                } else {
                    int i3 = i2 + 1;
                    if (i3 >= length || str.charAt(i3) != '\'') {
                        z = !z;
                    } else {
                        sb.append(cCharAt2);
                        i2 = i3;
                    }
                }
                i2++;
            }
        } else {
            sb.append(cCharAt);
            while (true) {
                int i4 = i2 + 1;
                if (i4 >= length || str.charAt(i4) != cCharAt) {
                    break;
                }
                sb.append(cCharAt);
                i2 = i4;
            }
        }
        iArr[0] = i2;
        return sb.toString();
    }
}
