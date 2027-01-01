package j$.time.format;

import j$.time.LocalDate;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.chrono.ChronoLocalDateTime;
import j$.time.chrono.ChronoZonedDateTime;
import j$.time.temporal.TemporalAccessor;
import java.io.IOException;
import java.text.ParsePosition;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class DateTimeFormatter {
    public static final DateTimeFormatter ISO_DATE_TIME;
    public static final DateTimeFormatter ISO_LOCAL_DATE;
    public static final DateTimeFormatter ISO_LOCAL_DATE_TIME;
    public static final DateTimeFormatter ISO_OFFSET_DATE_TIME;
    public static final DateTimeFormatter f;
    public static final DateTimeFormatter g;
    public final d a;
    public final Locale b;
    public final c0 c;
    public final e0 d;
    public final j$.time.chrono.k e;

    static {
        u uVar = new u();
        j$.time.temporal.a aVar = j$.time.temporal.a.YEAR;
        f0 f0Var = f0.EXCEEDS_PAD;
        uVar.m(aVar, 4, 10, f0Var);
        uVar.d('-');
        j$.time.temporal.a aVar2 = j$.time.temporal.a.MONTH_OF_YEAR;
        uVar.l(aVar2, 2);
        uVar.d('-');
        j$.time.temporal.a aVar3 = j$.time.temporal.a.DAY_OF_MONTH;
        uVar.l(aVar3, 2);
        e0 e0Var = e0.STRICT;
        j$.time.chrono.r rVar = j$.time.chrono.r.c;
        DateTimeFormatter dateTimeFormatterP = uVar.p(e0Var, rVar);
        ISO_LOCAL_DATE = dateTimeFormatterP;
        u uVar2 = new u();
        p pVar = p.INSENSITIVE;
        uVar2.c(pVar);
        uVar2.a(dateTimeFormatterP);
        j jVar = j.e;
        uVar2.c(jVar);
        uVar2.p(e0Var, rVar);
        u uVar3 = new u();
        uVar3.c(pVar);
        uVar3.a(dateTimeFormatterP);
        uVar3.o();
        uVar3.c(jVar);
        uVar3.p(e0Var, rVar);
        u uVar4 = new u();
        j$.time.temporal.a aVar4 = j$.time.temporal.a.HOUR_OF_DAY;
        uVar4.l(aVar4, 2);
        uVar4.d(':');
        j$.time.temporal.a aVar5 = j$.time.temporal.a.MINUTE_OF_HOUR;
        uVar4.l(aVar5, 2);
        uVar4.o();
        uVar4.d(':');
        j$.time.temporal.a aVar6 = j$.time.temporal.a.SECOND_OF_MINUTE;
        uVar4.l(aVar6, 2);
        uVar4.o();
        uVar4.b(j$.time.temporal.a.NANO_OF_SECOND, 0, 9, true);
        DateTimeFormatter dateTimeFormatterP2 = uVar4.p(e0Var, null);
        u uVar5 = new u();
        uVar5.c(pVar);
        uVar5.a(dateTimeFormatterP2);
        uVar5.c(jVar);
        uVar5.p(e0Var, null);
        u uVar6 = new u();
        uVar6.c(pVar);
        uVar6.a(dateTimeFormatterP2);
        uVar6.o();
        uVar6.c(jVar);
        uVar6.p(e0Var, null);
        u uVar7 = new u();
        uVar7.c(pVar);
        uVar7.a(dateTimeFormatterP);
        uVar7.d('T');
        uVar7.a(dateTimeFormatterP2);
        DateTimeFormatter dateTimeFormatterP3 = uVar7.p(e0Var, rVar);
        ISO_LOCAL_DATE_TIME = dateTimeFormatterP3;
        u uVar8 = new u();
        uVar8.c(pVar);
        uVar8.a(dateTimeFormatterP3);
        p pVar2 = p.LENIENT;
        uVar8.c(pVar2);
        uVar8.c(jVar);
        p pVar3 = p.STRICT;
        uVar8.c(pVar3);
        DateTimeFormatter dateTimeFormatterP4 = uVar8.p(e0Var, rVar);
        ISO_OFFSET_DATE_TIME = dateTimeFormatterP4;
        u uVar9 = new u();
        uVar9.a(dateTimeFormatterP4);
        uVar9.o();
        uVar9.d('[');
        p pVar4 = p.SENSITIVE;
        uVar9.c(pVar4);
        j$.time.f fVar = u.f3344h;
        uVar9.c(new s(fVar, "ZoneRegionId()"));
        uVar9.d(']');
        f = uVar9.p(e0Var, rVar);
        u uVar10 = new u();
        uVar10.a(dateTimeFormatterP3);
        uVar10.o();
        uVar10.c(jVar);
        uVar10.o();
        uVar10.d('[');
        uVar10.c(pVar4);
        uVar10.c(new s(fVar, "ZoneRegionId()"));
        uVar10.d(']');
        ISO_DATE_TIME = uVar10.p(e0Var, rVar);
        u uVar11 = new u();
        uVar11.c(pVar);
        uVar11.m(aVar, 4, 10, f0Var);
        uVar11.d('-');
        uVar11.l(j$.time.temporal.a.DAY_OF_YEAR, 3);
        uVar11.o();
        uVar11.c(jVar);
        uVar11.p(e0Var, rVar);
        u uVar12 = new u();
        uVar12.c(pVar);
        uVar12.m(j$.time.temporal.i.c, 4, 10, f0Var);
        uVar12.e("-W");
        uVar12.l(j$.time.temporal.i.b, 2);
        uVar12.d('-');
        j$.time.temporal.a aVar7 = j$.time.temporal.a.DAY_OF_WEEK;
        uVar12.l(aVar7, 1);
        uVar12.o();
        uVar12.c(jVar);
        uVar12.p(e0Var, rVar);
        u uVar13 = new u();
        uVar13.c(pVar);
        uVar13.c(new g());
        g = uVar13.p(e0Var, null);
        u uVar14 = new u();
        uVar14.c(pVar);
        uVar14.l(aVar, 4);
        uVar14.l(aVar2, 2);
        uVar14.l(aVar3, 2);
        uVar14.o();
        uVar14.c(pVar2);
        uVar14.g("+HHMMss", "Z");
        uVar14.c(pVar3);
        uVar14.p(e0Var, rVar);
        HashMap map = new HashMap();
        map.put(1L, "Mon");
        map.put(2L, "Tue");
        map.put(3L, "Wed");
        map.put(4L, "Thu");
        map.put(5L, "Fri");
        map.put(6L, "Sat");
        map.put(7L, "Sun");
        HashMap map2 = new HashMap();
        map2.put(1L, "Jan");
        map2.put(2L, "Feb");
        map2.put(3L, "Mar");
        map2.put(4L, "Apr");
        map2.put(5L, "May");
        map2.put(6L, "Jun");
        map2.put(7L, "Jul");
        map2.put(8L, "Aug");
        map2.put(9L, "Sep");
        map2.put(10L, "Oct");
        map2.put(11L, "Nov");
        map2.put(12L, "Dec");
        u uVar15 = new u();
        uVar15.c(pVar);
        uVar15.c(pVar2);
        uVar15.o();
        uVar15.h(aVar7, map);
        uVar15.e(", ");
        uVar15.n();
        uVar15.m(aVar3, 1, 2, f0.NOT_NEGATIVE);
        uVar15.d(' ');
        uVar15.h(aVar2, map2);
        uVar15.d(' ');
        uVar15.l(aVar, 4);
        uVar15.d(' ');
        uVar15.l(aVar4, 2);
        uVar15.d(':');
        uVar15.l(aVar5, 2);
        uVar15.o();
        uVar15.d(':');
        uVar15.l(aVar6, 2);
        uVar15.n();
        uVar15.d(' ');
        uVar15.g("+HHMM", "GMT");
        uVar15.p(e0.SMART, rVar);
    }

    public DateTimeFormatter(d dVar, Locale locale, e0 e0Var, j$.time.chrono.k kVar) {
        c0 c0Var = c0.a;
        this.a = dVar;
        Objects.requireNonNull(locale, "locale");
        this.b = locale;
        this.c = c0Var;
        Objects.requireNonNull(e0Var, "resolverStyle");
        this.d = e0Var;
        this.e = kVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:131:0x01d6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:149:0x0206  */
    /* JADX WARN: Code duplicated, block: B:151:0x020a  */
    /* JADX WARN: Code duplicated, block: B:152:0x0217  */
    /* JADX WARN: Code duplicated, block: B:154:0x021b  */
    /* JADX WARN: Code duplicated, block: B:155:0x0222 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:156:0x0224  */
    /* JADX WARN: Code duplicated, block: B:157:0x0229  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:83:0x011e  */
    public static DateTimeFormatter ofPattern(String str) {
        int i2;
        int i3;
        boolean z;
        int i4;
        int i5;
        u uVar = new u();
        Objects.requireNonNull(str, "pattern");
        int i6 = 0;
        while (i6 < str.length()) {
            char cCharAt = str.charAt(i6);
            if ((cCharAt >= 'A' && cCharAt <= 'Z') || (cCharAt >= 'a' && cCharAt <= 'z')) {
                int i7 = i6 + 1;
                while (i7 < str.length() && str.charAt(i7) == cCharAt) {
                    i7++;
                }
                int i8 = i7 - i6;
                if (cCharAt == 'p') {
                    if (i7 >= str.length() || (((cCharAt = str.charAt(i7)) < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z'))) {
                        i4 = i7;
                        i5 = i8;
                        i8 = 0;
                    } else {
                        i4 = i7 + 1;
                        while (i4 < str.length() && str.charAt(i4) == cCharAt) {
                            i4++;
                        }
                        i5 = i4 - i7;
                    }
                    if (i8 == 0) {
                        throw new IllegalArgumentException("Pad letter 'p' must be followed by valid pad pattern: ".concat(str));
                    }
                    if (i8 < 1) {
                        j$.time.i.h("The pad width must be at least one but was ", i8);
                        return null;
                    }
                    u uVar2 = uVar.a;
                    uVar2.e = i8;
                    uVar2.f = ' ';
                    uVar2.g = -1;
                    i8 = i5;
                    i7 = i4;
                }
                j$.time.temporal.o oVar = (j$.time.temporal.o) ((HashMap) u.f3345i).get(Character.valueOf(cCharAt));
                if (oVar != null) {
                    if (cCharAt != 'A') {
                        if (cCharAt == 'Q') {
                            i2 = i8;
                            i3 = 4;
                            z = false;
                            if (i2 == 1 || i2 == 2) {
                                if (cCharAt == 'e') {
                                    uVar.j(new r(cCharAt, i2, i2, i2, 0));
                                } else if (cCharAt == 'E') {
                                    uVar.i(oVar, g0.SHORT);
                                } else if (i2 == 1) {
                                    uVar.k(oVar);
                                } else {
                                    uVar.l(oVar, 2);
                                }
                            } else if (i2 == 3) {
                                uVar.i(oVar, z ? g0.SHORT_STANDALONE : g0.SHORT);
                            } else if (i2 == i3) {
                                uVar.i(oVar, z ? g0.FULL_STANDALONE : g0.FULL);
                            } else {
                                if (i2 != 5) {
                                    j$.time.i.j("Too many pattern letters: ", cCharAt);
                                    return null;
                                }
                                uVar.i(oVar, z ? g0.NARROW_STANDALONE : g0.NARROW);
                            }
                        } else if (cCharAt == 'S') {
                            int i9 = i8;
                            uVar.b(j$.time.temporal.a.NANO_OF_SECOND, i9, i9, false);
                        } else if (cCharAt != 'a') {
                            if (cCharAt != 'k') {
                                if (cCharAt == 'q') {
                                    i2 = i8;
                                    i3 = 4;
                                    z = true;
                                    if (i2 == 1) {
                                        if (cCharAt == 'e') {
                                            uVar.j(new r(cCharAt, i2, i2, i2, 0));
                                        } else if (cCharAt == 'E') {
                                            uVar.i(oVar, g0.SHORT);
                                        } else if (i2 == 1) {
                                            uVar.k(oVar);
                                        } else {
                                            uVar.l(oVar, 2);
                                        }
                                    } else if (cCharAt == 'e') {
                                        uVar.j(new r(cCharAt, i2, i2, i2, 0));
                                    } else if (cCharAt == 'E') {
                                        uVar.i(oVar, g0.SHORT);
                                    } else if (i2 == 1) {
                                        uVar.k(oVar);
                                    } else {
                                        uVar.l(oVar, 2);
                                    }
                                } else if (cCharAt != 's') {
                                    if (cCharAt == 'u' || cCharAt == 'y') {
                                        int i10 = i8;
                                        if (i10 == 2) {
                                            LocalDate localDate = o.f3340h;
                                            Objects.requireNonNull(localDate, "baseDate");
                                            uVar.j(new o(oVar, 2, 2, localDate, 0));
                                        } else if (i10 < 4) {
                                            uVar.m(oVar, i10, 19, f0.NORMAL);
                                        } else {
                                            uVar.m(oVar, i10, 19, f0.EXCEEDS_PAD);
                                        }
                                    } else if (cCharAt == 'g') {
                                        uVar.m(oVar, i8, 19, f0.NORMAL);
                                    } else if (cCharAt != 'h' && cCharAt != 'm') {
                                        if (cCharAt != 'n') {
                                            switch (cCharAt) {
                                                case 'D':
                                                    int i11 = i8;
                                                    if (i11 == 1) {
                                                        uVar.k(oVar);
                                                    } else {
                                                        if (i11 != 2 && i11 != 3) {
                                                            j$.time.i.j("Too many pattern letters: ", cCharAt);
                                                            return null;
                                                        }
                                                        uVar.m(oVar, i11, 3, f0.NOT_NEGATIVE);
                                                    }
                                                    break;
                                                case 'E':
                                                    i2 = i8;
                                                    i3 = 4;
                                                    z = false;
                                                    if (i2 == 1) {
                                                        if (cCharAt == 'e') {
                                                            uVar.j(new r(cCharAt, i2, i2, i2, 0));
                                                        } else if (cCharAt == 'E') {
                                                            uVar.i(oVar, g0.SHORT);
                                                        } else if (i2 == 1) {
                                                            uVar.l(oVar, 2);
                                                        } else {
                                                            uVar.k(oVar);
                                                        }
                                                    } else if (cCharAt == 'e') {
                                                        uVar.j(new r(cCharAt, i2, i2, i2, 0));
                                                    } else if (cCharAt == 'E') {
                                                        uVar.i(oVar, g0.SHORT);
                                                    } else if (i2 == 1) {
                                                        uVar.l(oVar, 2);
                                                    } else {
                                                        uVar.k(oVar);
                                                    }
                                                    break;
                                                case 'F':
                                                    if (i8 != 1) {
                                                        j$.time.i.j("Too many pattern letters: ", cCharAt);
                                                        return null;
                                                    }
                                                    uVar.k(oVar);
                                                    break;
                                                    break;
                                                case 'G':
                                                    int i12 = i8;
                                                    if (i12 == 1 || i12 == 2 || i12 == 3) {
                                                        uVar.i(oVar, g0.SHORT);
                                                    } else if (i12 == 4) {
                                                        uVar.i(oVar, g0.FULL);
                                                    } else {
                                                        if (i12 != 5) {
                                                            j$.time.i.j("Too many pattern letters: ", cCharAt);
                                                            return null;
                                                        }
                                                        uVar.i(oVar, g0.NARROW);
                                                    }
                                                    break;
                                                case 'H':
                                                    break;
                                                default:
                                                    switch (cCharAt) {
                                                        case BANNER_SIZE_NEGOTIATED_VALUE:
                                                            break;
                                                        case DNS_OVER_HTTP_FLOW_VALUE:
                                                            i2 = i8;
                                                            i3 = 4;
                                                            z = true;
                                                            if (i2 == 1) {
                                                                if (cCharAt == 'e') {
                                                                    uVar.j(new r(cCharAt, i2, i2, i2, 0));
                                                                } else if (cCharAt == 'E') {
                                                                    uVar.i(oVar, g0.SHORT);
                                                                } else if (i2 == 1) {
                                                                    uVar.l(oVar, 2);
                                                                } else {
                                                                    uVar.k(oVar);
                                                                }
                                                            } else if (cCharAt == 'e') {
                                                                uVar.j(new r(cCharAt, i2, i2, i2, 0));
                                                            } else if (cCharAt == 'E') {
                                                                uVar.i(oVar, g0.SHORT);
                                                            } else if (i2 == 1) {
                                                                uVar.l(oVar, 2);
                                                            } else {
                                                                uVar.k(oVar);
                                                            }
                                                            break;
                                                        case 'M':
                                                            i2 = i8;
                                                            i3 = 4;
                                                            z = false;
                                                            if (i2 == 1) {
                                                                if (cCharAt == 'e') {
                                                                    uVar.j(new r(cCharAt, i2, i2, i2, 0));
                                                                } else if (cCharAt == 'E') {
                                                                    uVar.i(oVar, g0.SHORT);
                                                                } else if (i2 == 1) {
                                                                    uVar.l(oVar, 2);
                                                                } else {
                                                                    uVar.k(oVar);
                                                                }
                                                            } else if (cCharAt == 'e') {
                                                                uVar.j(new r(cCharAt, i2, i2, i2, 0));
                                                            } else if (cCharAt == 'E') {
                                                                uVar.i(oVar, g0.SHORT);
                                                            } else if (i2 == 1) {
                                                                uVar.l(oVar, 2);
                                                            } else {
                                                                uVar.k(oVar);
                                                            }
                                                            break;
                                                        case 'N':
                                                            break;
                                                        default:
                                                            switch (cCharAt) {
                                                                case 'c':
                                                                    if (i8 != 1) {
                                                                        i2 = i8;
                                                                        i3 = 4;
                                                                        if (i2 == 2) {
                                                                            throw new IllegalArgumentException("Invalid pattern \"cc\"");
                                                                        }
                                                                        z = true;
                                                                        if (i2 == 1) {
                                                                            if (cCharAt == 'e') {
                                                                                uVar.j(new r(cCharAt, i2, i2, i2, 0));
                                                                            } else if (cCharAt == 'E') {
                                                                                uVar.i(oVar, g0.SHORT);
                                                                            } else if (i2 == 1) {
                                                                                uVar.l(oVar, 2);
                                                                            } else {
                                                                                uVar.k(oVar);
                                                                            }
                                                                        } else if (cCharAt == 'e') {
                                                                            uVar.j(new r(cCharAt, i2, i2, i2, 0));
                                                                        } else if (cCharAt == 'E') {
                                                                            uVar.i(oVar, g0.SHORT);
                                                                        } else if (i2 == 1) {
                                                                            uVar.l(oVar, 2);
                                                                        } else {
                                                                            uVar.k(oVar);
                                                                        }
                                                                    } else {
                                                                        int i13 = i8;
                                                                        uVar.j(new r(cCharAt, i13, i13, i13, 0));
                                                                    }
                                                                    break;
                                                                case 'd':
                                                                    break;
                                                                case 'e':
                                                                    i2 = i8;
                                                                    i3 = 4;
                                                                    z = false;
                                                                    if (i2 == 1) {
                                                                        if (cCharAt == 'e') {
                                                                            uVar.j(new r(cCharAt, i2, i2, i2, 0));
                                                                        } else if (cCharAt == 'E') {
                                                                            uVar.i(oVar, g0.SHORT);
                                                                        } else if (i2 == 1) {
                                                                            uVar.l(oVar, 2);
                                                                        } else {
                                                                            uVar.k(oVar);
                                                                        }
                                                                    } else if (cCharAt == 'e') {
                                                                        uVar.j(new r(cCharAt, i2, i2, i2, 0));
                                                                    } else if (cCharAt == 'E') {
                                                                        uVar.i(oVar, g0.SHORT);
                                                                    } else if (i2 == 1) {
                                                                        uVar.l(oVar, 2);
                                                                    } else {
                                                                        uVar.k(oVar);
                                                                    }
                                                                    break;
                                                                default:
                                                                    if (i8 != 1) {
                                                                        uVar.l(oVar, i8);
                                                                    } else {
                                                                        uVar.k(oVar);
                                                                    }
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                    break;
                                            }
                                        }
                                    }
                                }
                            }
                            if (i8 == 1) {
                                uVar.k(oVar);
                            } else {
                                if (i8 != 2) {
                                    j$.time.i.j("Too many pattern letters: ", cCharAt);
                                    return null;
                                }
                                uVar.l(oVar, i8);
                            }
                        } else {
                            if (i8 != 1) {
                                j$.time.i.j("Too many pattern letters: ", cCharAt);
                                return null;
                            }
                            uVar.i(oVar, g0.SHORT);
                        }
                    }
                    uVar.m(oVar, i8, 19, f0.NOT_NEGATIVE);
                } else {
                    int i14 = i8;
                    if (cCharAt == 'z') {
                        if (i14 > 4) {
                            j$.time.i.j("Too many pattern letters: ", cCharAt);
                            return null;
                        }
                        if (i14 == 4) {
                            uVar.c(new t(g0.FULL, false));
                        } else {
                            uVar.c(new t(g0.SHORT, false));
                        }
                    } else if (cCharAt == 'V') {
                        if (i14 != 2) {
                            j$.time.i.j("Pattern letter count must be 2: ", cCharAt);
                            return null;
                        }
                        uVar.c(new s(j$.time.temporal.p.a, "ZoneId()"));
                    } else if (cCharAt != 'v') {
                        String str2 = "+0000";
                        if (cCharAt == 'Z') {
                            if (i14 < 4) {
                                uVar.g("+HHMM", "+0000");
                            } else if (i14 == 4) {
                                uVar.f(g0.FULL);
                            } else {
                                if (i14 != 5) {
                                    j$.time.i.j("Too many pattern letters: ", cCharAt);
                                    return null;
                                }
                                uVar.g("+HH:MM:ss", "Z");
                            }
                        } else if (cCharAt == 'O') {
                            if (i14 == 1) {
                                uVar.f(g0.SHORT);
                            } else {
                                if (i14 != 4) {
                                    j$.time.i.j("Pattern letter count must be 1 or 4: ", cCharAt);
                                    return null;
                                }
                                uVar.f(g0.FULL);
                            }
                        } else if (cCharAt == 'X') {
                            if (i14 > 5) {
                                j$.time.i.j("Too many pattern letters: ", cCharAt);
                                return null;
                            }
                            uVar.g(j.d[(i14 == 1 ? 0 : 1) + i14], "Z");
                        } else if (cCharAt == 'x') {
                            if (i14 > 5) {
                                j$.time.i.j("Too many pattern letters: ", cCharAt);
                                return null;
                            }
                            if (i14 == 1) {
                                str2 = "+00";
                            } else if (i14 % 2 != 0) {
                                str2 = "+00:00";
                            }
                            uVar.g(j.d[(i14 == 1 ? 0 : 1) + i14], str2);
                        } else if (cCharAt == 'W') {
                            if (i14 > 1) {
                                j$.time.i.j("Too many pattern letters: ", cCharAt);
                                return null;
                            }
                            uVar.j(new r(cCharAt, i14, i14, i14, 0));
                        } else if (cCharAt == 'w') {
                            if (i14 > 2) {
                                j$.time.i.j("Too many pattern letters: ", cCharAt);
                                return null;
                            }
                            uVar.j(new r(cCharAt, i14, i14, 2, 0));
                        } else {
                            if (cCharAt != 'Y') {
                                j$.time.i.j("Unknown pattern letter: ", cCharAt);
                                return null;
                            }
                            if (i14 == 2) {
                                uVar.j(new r(cCharAt, i14, i14, 2, 0));
                            } else {
                                uVar.j(new r(cCharAt, i14, i14, 19, 0));
                            }
                        }
                    } else if (i14 == 1) {
                        uVar.c(new t(g0.SHORT, true));
                    } else {
                        if (i14 != 4) {
                            j$.time.i.j("Wrong number of  pattern letters: ", cCharAt);
                            return null;
                        }
                        uVar.c(new t(g0.FULL, true));
                    }
                }
                i6 = i7 - 1;
            } else if (cCharAt == '\'') {
                int i15 = i6 + 1;
                int i16 = i15;
                while (i16 < str.length()) {
                    if (str.charAt(i16) == '\'') {
                        int i17 = i16 + 1;
                        if (i17 >= str.length() || str.charAt(i17) != '\'') {
                            break;
                        }
                        i16 = i17;
                    }
                    i16++;
                }
                if (i16 >= str.length()) {
                    throw new IllegalArgumentException("Pattern ends with an incomplete string literal: ".concat(str));
                }
                String strSubstring = str.substring(i15, i16);
                if (strSubstring.isEmpty()) {
                    uVar.d('\'');
                } else {
                    uVar.e(strSubstring.replace("''", "'"));
                }
                i6 = i16;
            } else if (cCharAt == '[') {
                uVar.o();
            } else if (cCharAt == ']') {
                if (uVar.a.b == null) {
                    throw new IllegalArgumentException("Pattern invalid as it contains ] without previous [");
                }
                uVar.n();
            } else {
                if (cCharAt == '{' || cCharAt == '}' || cCharAt == '#') {
                    throw new IllegalArgumentException("Pattern includes reserved character: '" + cCharAt + "'");
                }
                uVar.d(cCharAt);
            }
            i6++;
        }
        return uVar.q(Locale.getDefault(), e0.SMART, null);
    }

    public final String a(TemporalAccessor temporalAccessor) {
        StringBuilder sb = new StringBuilder(32);
        try {
            this.a.t(new y(temporalAccessor, this), sb);
            return sb.toString();
        } catch (IOException e) {
            throw new j$.time.c(e.getMessage(), e);
        }
    }

    public final Object b(CharSequence charSequence, j$.time.f fVar) {
        String string;
        Objects.requireNonNull(charSequence, "text");
        try {
            return c(charSequence).d(fVar);
        } catch (w e) {
            throw e;
        } catch (RuntimeException e2) {
            if (charSequence.length() > 64) {
                string = charSequence.subSequence(0, 64).toString() + "...";
            } else {
                string = charSequence.toString();
            }
            w wVar = new w("Text '" + string + "' could not be parsed: " + e2.getMessage(), e2);
            charSequence.toString();
            throw wVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0284  */
    /* JADX WARN: Code duplicated, block: B:132:0x031b  */
    /* JADX WARN: Code duplicated, block: B:134:0x0329  */
    /* JADX WARN: Code duplicated, block: B:135:0x0354  */
    /* JADX WARN: Code duplicated, block: B:169:0x0294 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x029c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x027e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:173:0x027e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x0260  */
    public final d0 c(CharSequence charSequence) {
        j$.time.temporal.o oVar;
        j$.time.temporal.a aVar;
        j$.time.temporal.a aVar2;
        boolean zContainsKey;
        Map map;
        j$.time.temporal.o oVar2;
        int i2 = 0;
        ParsePosition parsePosition = new ParsePosition(0);
        Objects.requireNonNull(charSequence, "text");
        v vVar = new v(this);
        int iD = this.a.D(vVar, charSequence, parsePosition.getIndex());
        if (iD < 0) {
            parsePosition.setErrorIndex(~iD);
            vVar = null;
        } else {
            parsePosition.setIndex(iD);
        }
        if (vVar != null) {
            DateTimeFormatter dateTimeFormatter = vVar.a;
            if (parsePosition.getErrorIndex() < 0 && parsePosition.getIndex() >= charSequence.length()) {
                d0 d0VarC = vVar.c();
                j$.time.chrono.k kVar = vVar.c().c;
                if (kVar == null && (kVar = dateTimeFormatter.e) == null) {
                    kVar = j$.time.chrono.r.c;
                }
                d0VarC.c = kVar;
                ZoneId zoneId = d0VarC.b;
                if (zoneId == null) {
                    dateTimeFormatter.getClass();
                    zoneId = null;
                }
                d0VarC.b = zoneId;
                d0VarC.e = this.d;
                d0VarC.s();
                d0VarC.B(d0VarC.c.V(d0VarC.a, d0VarC.e));
                d0VarC.w();
                if (((HashMap) d0VarC.a).size() > 0) {
                    loop0: while (i2 < 50) {
                        Iterator it = ((HashMap) d0VarC.a).entrySet().iterator();
                        do {
                            if (!it.hasNext()) {
                                break loop0;
                            }
                            oVar2 = (j$.time.temporal.o) ((Map.Entry) it.next()).getKey();
                            TemporalAccessor temporalAccessorI = oVar2.I(d0VarC.a, d0VarC, d0VarC.e);
                            if (temporalAccessorI != null) {
                                if (temporalAccessorI instanceof ChronoZonedDateTime) {
                                    ChronoZonedDateTime chronoZonedDateTime = (ChronoZonedDateTime) temporalAccessorI;
                                    ZoneId zoneId2 = d0VarC.b;
                                    if (zoneId2 == null) {
                                        d0VarC.b = chronoZonedDateTime.L();
                                    } else if (!zoneId2.equals(chronoZonedDateTime.L())) {
                                        throw new j$.time.c("ChronoZonedDateTime must use the effective parsed zone: " + d0VarC.b);
                                    }
                                    temporalAccessorI = chronoZonedDateTime.z();
                                }
                                if (temporalAccessorI instanceof ChronoLocalDateTime) {
                                    ChronoLocalDateTime chronoLocalDateTime = (ChronoLocalDateTime) temporalAccessorI;
                                    d0VarC.x(chronoLocalDateTime.k(), j$.time.t.d);
                                    d0VarC.B(chronoLocalDateTime.n());
                                    break;
                                }
                                if (temporalAccessorI instanceof j$.time.chrono.b) {
                                    d0VarC.B((j$.time.chrono.b) temporalAccessorI);
                                    break;
                                }
                                if (temporalAccessorI instanceof j$.time.l) {
                                    d0VarC.x((j$.time.l) temporalAccessorI, j$.time.t.d);
                                    break;
                                }
                                j$.time.i.a("Method resolve() can only return ChronoZonedDateTime, ChronoLocalDateTime, ChronoLocalDate or LocalTime");
                                return null;
                            }
                        } while (((HashMap) d0VarC.a).containsKey(oVar2));
                        i2++;
                    }
                    if (i2 == 50) {
                        j$.time.i.a("One of the parsed fields has an incorrectly implemented resolve method");
                        return null;
                    }
                    if (i2 > 0) {
                        d0VarC.s();
                        d0VarC.B(d0VarC.c.V(d0VarC.a, d0VarC.e));
                        d0VarC.w();
                    }
                }
                long j = 1000000;
                if (d0VarC.g == null) {
                    Map map2 = d0VarC.a;
                    j$.time.temporal.a aVar3 = j$.time.temporal.a.MILLI_OF_SECOND;
                    boolean zContainsKey2 = ((HashMap) map2).containsKey(aVar3);
                    Map map3 = d0VarC.a;
                    if (zContainsKey2) {
                        long jLongValue = ((Long) ((HashMap) map3).remove(aVar3)).longValue();
                        Map map4 = d0VarC.a;
                        j$.time.temporal.a aVar4 = j$.time.temporal.a.MICRO_OF_SECOND;
                        boolean zContainsKey3 = ((HashMap) map4).containsKey(aVar4);
                        Map map5 = d0VarC.a;
                        if (zContainsKey3) {
                            long jLongValue2 = (((Long) ((HashMap) map5).get(aVar4)).longValue() % 1000) + (jLongValue * 1000);
                            d0VarC.C(aVar3, aVar4, Long.valueOf(jLongValue2));
                            ((HashMap) d0VarC.a).remove(aVar4);
                            ((HashMap) d0VarC.a).put(j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(jLongValue2 * 1000));
                        } else {
                            ((HashMap) map5).put(j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(jLongValue * 1000000));
                        }
                    } else {
                        j$.time.temporal.a aVar5 = j$.time.temporal.a.MICRO_OF_SECOND;
                        if (((HashMap) map3).containsKey(aVar5)) {
                            ((HashMap) d0VarC.a).put(j$.time.temporal.a.NANO_OF_SECOND, Long.valueOf(((Long) ((HashMap) d0VarC.a).remove(aVar5)).longValue() * 1000));
                        }
                    }
                    Map map6 = d0VarC.a;
                    j$.time.temporal.a aVar6 = j$.time.temporal.a.HOUR_OF_DAY;
                    Long l = (Long) ((HashMap) map6).get(aVar6);
                    if (l != null) {
                        Map map7 = d0VarC.a;
                        j$.time.temporal.a aVar7 = j$.time.temporal.a.MINUTE_OF_HOUR;
                        Long l2 = (Long) ((HashMap) map7).get(aVar7);
                        Map map8 = d0VarC.a;
                        j$.time.temporal.a aVar8 = j$.time.temporal.a.SECOND_OF_MINUTE;
                        Long l3 = (Long) ((HashMap) map8).get(aVar8);
                        Map map9 = d0VarC.a;
                        j$.time.temporal.a aVar9 = j$.time.temporal.a.NANO_OF_SECOND;
                        Long l4 = (Long) ((HashMap) map9).get(aVar9);
                        if ((l2 != null || (l3 == null && l4 == null)) && (l2 == null || l3 != null || l4 == null)) {
                            d0VarC.v(l.longValue(), l2 != null ? l2.longValue() : 0L, l3 != null ? l3.longValue() : 0L, l4 != null ? l4.longValue() : 0L);
                            ((HashMap) d0VarC.a).remove(aVar6);
                            ((HashMap) d0VarC.a).remove(aVar7);
                            ((HashMap) d0VarC.a).remove(aVar8);
                            ((HashMap) d0VarC.a).remove(aVar9);
                        } else {
                            j = 1000000;
                        }
                    }
                    if (d0VarC.e != e0.LENIENT && ((HashMap) d0VarC.a).size() > 0) {
                        for (Map.Entry entry : ((HashMap) d0VarC.a).entrySet()) {
                            oVar = (j$.time.temporal.o) entry.getKey();
                            if (oVar instanceof j$.time.temporal.a) {
                                aVar = (j$.time.temporal.a) oVar;
                                if (aVar.d0()) {
                                    aVar.c0(((Long) entry.getValue()).longValue());
                                }
                            }
                        }
                    }
                } else if (d0VarC.e != e0.LENIENT) {
                    while (r0.hasNext()) {
                        oVar = (j$.time.temporal.o) entry.getKey();
                        if (oVar instanceof j$.time.temporal.a) {
                            aVar = (j$.time.temporal.a) oVar;
                            if (aVar.d0()) {
                                aVar.c0(((Long) entry.getValue()).longValue());
                            }
                        }
                    }
                }
                j$.time.chrono.b bVar = d0VarC.f;
                if (bVar != null) {
                    d0VarC.r(bVar);
                }
                j$.time.l lVar = d0VarC.g;
                if (lVar != null) {
                    d0VarC.r(lVar);
                    if (d0VarC.f != null && ((HashMap) d0VarC.a).size() > 0) {
                        d0VarC.r(d0VarC.f.N(d0VarC.g));
                    }
                }
                if (d0VarC.f != null && d0VarC.g != null) {
                    j$.time.t tVar = d0VarC.f3339h;
                    tVar.getClass();
                    j$.time.t tVar2 = j$.time.t.d;
                    if (tVar != tVar2) {
                        d0VarC.f = d0VarC.f.U(d0VarC.f3339h);
                        d0VarC.f3339h = tVar2;
                    }
                }
                if (d0VarC.g == null) {
                    if (((HashMap) d0VarC.a).containsKey(j$.time.temporal.a.INSTANT_SECONDS)) {
                        Map map10 = d0VarC.a;
                        aVar2 = j$.time.temporal.a.NANO_OF_SECOND;
                        zContainsKey = ((HashMap) map10).containsKey(aVar2);
                        map = d0VarC.a;
                        if (zContainsKey) {
                            long jLongValue3 = ((Long) ((HashMap) map).get(aVar2)).longValue();
                            ((HashMap) d0VarC.a).put(j$.time.temporal.a.MICRO_OF_SECOND, Long.valueOf(jLongValue3 / 1000));
                            ((HashMap) d0VarC.a).put(j$.time.temporal.a.MILLI_OF_SECOND, Long.valueOf(jLongValue3 / j));
                        } else {
                            ((HashMap) map).put(aVar2, 0L);
                            ((HashMap) d0VarC.a).put(j$.time.temporal.a.MICRO_OF_SECOND, 0L);
                            ((HashMap) d0VarC.a).put(j$.time.temporal.a.MILLI_OF_SECOND, 0L);
                        }
                    } else if (((HashMap) d0VarC.a).containsKey(j$.time.temporal.a.SECOND_OF_DAY)) {
                        Map map11 = d0VarC.a;
                        aVar2 = j$.time.temporal.a.NANO_OF_SECOND;
                        zContainsKey = ((HashMap) map11).containsKey(aVar2);
                        map = d0VarC.a;
                        if (zContainsKey) {
                            long jLongValue4 = ((Long) ((HashMap) map).get(aVar2)).longValue();
                            ((HashMap) d0VarC.a).put(j$.time.temporal.a.MICRO_OF_SECOND, Long.valueOf(jLongValue4 / 1000));
                            ((HashMap) d0VarC.a).put(j$.time.temporal.a.MILLI_OF_SECOND, Long.valueOf(jLongValue4 / j));
                        } else {
                            ((HashMap) map).put(aVar2, 0L);
                            ((HashMap) d0VarC.a).put(j$.time.temporal.a.MICRO_OF_SECOND, 0L);
                            ((HashMap) d0VarC.a).put(j$.time.temporal.a.MILLI_OF_SECOND, 0L);
                        }
                    } else if (((HashMap) d0VarC.a).containsKey(j$.time.temporal.a.SECOND_OF_MINUTE)) {
                        Map map12 = d0VarC.a;
                        aVar2 = j$.time.temporal.a.NANO_OF_SECOND;
                        zContainsKey = ((HashMap) map12).containsKey(aVar2);
                        map = d0VarC.a;
                        if (zContainsKey) {
                            long jLongValue5 = ((Long) ((HashMap) map).get(aVar2)).longValue();
                            ((HashMap) d0VarC.a).put(j$.time.temporal.a.MICRO_OF_SECOND, Long.valueOf(jLongValue5 / 1000));
                            ((HashMap) d0VarC.a).put(j$.time.temporal.a.MILLI_OF_SECOND, Long.valueOf(jLongValue5 / j));
                        } else {
                            ((HashMap) map).put(aVar2, 0L);
                            ((HashMap) d0VarC.a).put(j$.time.temporal.a.MICRO_OF_SECOND, 0L);
                            ((HashMap) d0VarC.a).put(j$.time.temporal.a.MILLI_OF_SECOND, 0L);
                        }
                    }
                }
                if (d0VarC.f != null && d0VarC.g != null) {
                    Long l5 = (Long) ((HashMap) d0VarC.a).get(j$.time.temporal.a.OFFSET_SECONDS);
                    if (l5 != null) {
                        ((HashMap) d0VarC.a).put(j$.time.temporal.a.INSTANT_SECONDS, Long.valueOf(d0VarC.f.N(d0VarC.g).H(ZoneOffset.f0(l5.intValue())).b0()));
                        return d0VarC;
                    }
                    if (d0VarC.b != null) {
                        ((HashMap) d0VarC.a).put(j$.time.temporal.a.INSTANT_SECONDS, Long.valueOf(d0VarC.f.N(d0VarC.g).H(d0VarC.b).b0()));
                    }
                }
                return d0VarC;
            }
        }
        String string = charSequence.length() > 64 ? charSequence.subSequence(0, 64).toString() + "..." : charSequence.toString();
        if (parsePosition.getErrorIndex() >= 0) {
            String str = "Text '" + string + "' could not be parsed at index " + parsePosition.getErrorIndex();
            parsePosition.getErrorIndex();
            throw new w(str, charSequence);
        }
        String str2 = "Text '" + string + "' could not be parsed, unparsed text found at index " + parsePosition.getIndex();
        parsePosition.getIndex();
        throw new w(str2, charSequence);
    }

    public final String toString() {
        String string = this.a.toString();
        return string.startsWith("[") ? string : string.substring(1, string.length() - 1);
    }
}
