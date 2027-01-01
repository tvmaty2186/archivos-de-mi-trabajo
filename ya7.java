package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.MutableInterval;
import org.joda.time.MutablePeriod;
import org.joda.time.Period;
import org.joda.time.PeriodType;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class ya7 extends l55 implements mz4, nl7, e33, co7, h55 {
    public static final ya7 j = new ya7(0);
    public static final ya7 k = new ya7(1);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f4615i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ya7(int i2) {
        super(4);
        this.f4615i = i2;
    }

    @Override // defpackage.h55
    public final void c(MutableInterval mutableInterval, Object obj, r61 r61Var) {
        Period periodB;
        long jAdd;
        long jAdd2;
        switch (this.f4615i) {
            case 0:
                mutableInterval.setChronology(r61Var);
                AtomicReference atomicReference = j32.a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                mutableInterval.setInterval(jCurrentTimeMillis, jCurrentTimeMillis);
                break;
            default:
                String str = (String) obj;
                int iIndexOf = str.indexOf(47);
                if (iIndexOf < 0) {
                    zg0.p("Format requires a '/' separator: ".concat(str));
                } else {
                    String strSubstring = str.substring(0, iIndexOf);
                    if (strSubstring.length() <= 0) {
                        zg0.p("Format invalid: ".concat(str));
                    } else {
                        String strSubstring2 = str.substring(iIndexOf + 1);
                        if (strSubstring2.length() <= 0) {
                            zg0.p("Format invalid: ".concat(str));
                        } else {
                            r22 r22VarH = fq4.e0.h(r61Var);
                            do7 do7VarR = w34.R();
                            char cCharAt = strSubstring.charAt(0);
                            r61 chronology = null;
                            if (cCharAt == 'P' || cCharAt == 'p') {
                                periodB = do7VarR.d(PeriodType.standard()).b(strSubstring);
                                jAdd = 0;
                            } else {
                                DateTime dateTimeA = r22VarH.a(strSubstring);
                                jAdd = dateTimeA.getMillis();
                                chronology = dateTimeA.getChronology();
                                periodB = null;
                            }
                            char cCharAt2 = strSubstring2.charAt(0);
                            if (cCharAt2 != 'P' && cCharAt2 != 'p') {
                                DateTime dateTimeA2 = r22VarH.a(strSubstring2);
                                jAdd2 = dateTimeA2.getMillis();
                                if (chronology == null) {
                                    chronology = dateTimeA2.getChronology();
                                }
                                if (r61Var == null) {
                                    r61Var = chronology;
                                }
                                if (periodB != null) {
                                    jAdd = r61Var.add(periodB, jAdd2, -1);
                                }
                            } else if (periodB != null) {
                                zg0.p("Interval composed of two durations: ".concat(str));
                            } else {
                                Period periodB2 = do7VarR.d(PeriodType.standard()).b(strSubstring2);
                                if (r61Var == null) {
                                    r61Var = chronology;
                                }
                                jAdd2 = r61Var.add(periodB2, jAdd, 1);
                            }
                            mutableInterval.setInterval(jAdd, jAdd2);
                            mutableInterval.setChronology(r61Var);
                        }
                    }
                }
                break;
        }
    }

    @Override // defpackage.co7
    public final void e(MutablePeriod mutablePeriod, Object obj, r61 r61Var) {
        switch (this.f4615i) {
            case 0:
                mutablePeriod.setPeriod((zm8) null);
                break;
            default:
                String str = (String) obj;
                do7 do7VarR = w34.R();
                mutablePeriod.clear();
                mo7 mo7Var = do7VarR.b;
                if (mo7Var == null) {
                    zg0.v("Parsing not supported");
                } else {
                    int iA = mo7Var.a(mutablePeriod, str, 0);
                    if (iA < str.length()) {
                        if (iA < 0) {
                            do7VarR.d(mutablePeriod.getPeriodType()).a(str);
                        }
                        zg0.p(ij6.h('\"', "Invalid format: \"", str));
                    }
                }
                break;
        }
    }

    @Override // defpackage.sr1
    public final Class f() {
        switch (this.f4615i) {
            case 0:
                return null;
            default:
                return String.class;
        }
    }

    @Override // defpackage.l55, defpackage.nl7
    public int[] g(h2 h2Var, Object obj, r61 r61Var, r22 r22Var) {
        switch (this.f4615i) {
            case 1:
                DateTimeZone dateTimeZone = r22Var.f;
                if (dateTimeZone != null) {
                    r61Var = r61Var.withZone(dateTimeZone);
                }
                return r61Var.get(h2Var, r22Var.h(r61Var).c((String) obj));
            default:
                return super.g(h2Var, obj, r61Var, r22Var);
        }
    }

    @Override // defpackage.e33
    public final long h(Object obj) {
        long j2;
        long j3;
        switch (this.f4615i) {
            case 0:
                return 0L;
            default:
                String str = (String) obj;
                int length = str.length();
                if (length >= 4 && ((str.charAt(0) == 'P' || str.charAt(0) == 'p') && (str.charAt(1) == 'T' || str.charAt(1) == 't'))) {
                    int i2 = length - 1;
                    if (str.charAt(i2) == 'S' || str.charAt(i2) == 's') {
                        String strSubstring = str.substring(2, i2);
                        int i3 = 0;
                        int i4 = 0;
                        int i5 = -1;
                        while (true) {
                            if (i3 >= strSubstring.length()) {
                                if (i5 > 0) {
                                    j2 = Long.parseLong(strSubstring.substring(i4, i5));
                                    String strSubstring2 = strSubstring.substring(i5 + 1);
                                    if (strSubstring2.length() != 3) {
                                        strSubstring2 = strSubstring2.concat("000").substring(0, 3);
                                    }
                                    j3 = Integer.parseInt(strSubstring2);
                                } else {
                                    j2 = i4 != 0 ? Long.parseLong(strSubstring.substring(i4, strSubstring.length())) : Long.parseLong(strSubstring);
                                    j3 = 0;
                                }
                                return i4 != 0 ? yk7.U(yk7.W(1000, -j2), -j3) : yk7.U(yk7.W(1000, j2), j3);
                            }
                            if (strSubstring.charAt(i3) < '0' || strSubstring.charAt(i3) > '9') {
                                if (i3 == 0 && strSubstring.charAt(0) == '-') {
                                    i4 = 1;
                                } else {
                                    if (i3 <= i4 || strSubstring.charAt(i3) != '.' || i5 != -1) {
                                        break;
                                    }
                                    i5 = i3;
                                }
                            }
                            i3++;
                        }
                        zg0.p(ij6.h('\"', "Invalid format: \"", str));
                        return 0L;
                    }
                }
                zg0.p(ij6.h('\"', "Invalid format: \"", str));
                return 0L;
        }
    }

    @Override // defpackage.l55, defpackage.mz4
    public long j(Object obj, r61 r61Var) {
        switch (this.f4615i) {
            case 1:
                return fq4.e0.h(r61Var).c((String) obj);
            default:
                return super.j(obj, r61Var);
        }
    }
}
