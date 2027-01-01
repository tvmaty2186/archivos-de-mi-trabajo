package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class d33 implements Comparable {

    @NotNull
    public static final c33 b = new c33(null);
    public static final long c = rv.y(4611686018427387903L);
    public static final long d = rv.y(-4611686018427387903L);
    public static final long e = 9223372036854759646L;
    public final long a;

    public /* synthetic */ d33(long j) {
        this.a = j;
    }

    public static final long a(long j, long j2) {
        long j3 = j2 / 1000000;
        long jC = rv.c(j, j3);
        if (-4611686018426L > jC || jC >= 4611686018427L) {
            return rv.y(jC);
        }
        return rv.A((jC * 1000000) + (j2 - (j3 * 1000000)));
    }

    public static final void b(StringBuilder sb, int i2, int i3, int i4, String str, boolean z) {
        sb.append(i2);
        if (i3 != 0) {
            sb.append('.');
            String strZ = StringsKt.Z(String.valueOf(i3), i4, '0');
            int i5 = -1;
            int length = strZ.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i6 = length - 1;
                    if (strZ.charAt(length) != '0') {
                        i5 = length;
                        break;
                    } else if (i6 < 0) {
                        break;
                    } else {
                        length = i6;
                    }
                }
            }
            int i7 = i5 + 1;
            if (z || i7 >= 3) {
                sb.append((CharSequence) strZ, 0, ((i5 + 3) / 3) * 3);
            } else {
                sb.append((CharSequence) strZ, 0, i7);
            }
        }
        sb.append(str);
    }

    public static int d(long j, long j2) {
        long j3 = j ^ j2;
        if (j3 < 0 || (((int) j3) & 1) == 0) {
            return Intrinsics.d(j, j2);
        }
        int i2 = (((int) j) & 1) - (((int) j2) & 1);
        return j < 0 ? -i2 : i2;
    }

    public static final boolean e(long j, long j2) {
        return j == j2;
    }

    public static final long f(long j) {
        return ((((int) j) & 1) != 1 || h(j)) ? k(j, DurationUnit.MILLISECONDS) : j >> 1;
    }

    public static final int g(long j) {
        if (h(j)) {
            return 0;
        }
        return (int) ((((int) j) & 1) == 1 ? ((j >> 1) % 1000) * 1000000 : (j >> 1) % C.NANOS_PER_SECOND);
    }

    public static final boolean h(long j) {
        return j == c || j == d;
    }

    public static final long i(long j, long j2) {
        int i2 = ((int) j) & 1;
        if (i2 != (((int) j2) & 1)) {
            return i2 == 1 ? a(j >> 1, j2 >> 1) : a(j2 >> 1, j >> 1);
        }
        if (i2 == 0) {
            long j3 = (j >> 1) + (j2 >> 1);
            return (-4611686018426999999L > j3 || j3 >= 4611686018427000000L) ? rv.y(j3 / 1000000) : rv.A(j3);
        }
        long jC = rv.c(j >> 1, j2 >> 1);
        if (jC != 9223372036854759646L) {
            return (jC == 4611686018427387903L || jC == -4611686018427387903L) ? rv.y(jC) : rv.z(jC);
        }
        zg0.p("Summing infinite durations of different signs yields an undefined result.");
        return 0L;
    }

    public static final double j(long j, DurationUnit durationUnit) {
        durationUnit.getClass();
        if (j == c) {
            return Double.POSITIVE_INFINITY;
        }
        if (j == d) {
            return Double.NEGATIVE_INFINITY;
        }
        return j33.a(j >> 1, (((int) j) & 1) == 0 ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS, durationUnit);
    }

    public static final long k(long j, DurationUnit durationUnit) {
        durationUnit.getClass();
        if (j == c) {
            return Long.MAX_VALUE;
        }
        if (j == d) {
            return Long.MIN_VALUE;
        }
        long j2 = j >> 1;
        DurationUnit durationUnit2 = (((int) j) & 1) == 0 ? DurationUnit.NANOSECONDS : DurationUnit.MILLISECONDS;
        durationUnit2.getClass();
        return durationUnit.getTimeUnit().convert(j2, durationUnit2.getTimeUnit());
    }

    public static String l(long j) {
        if (j == 0) {
            return "0s";
        }
        if (j == c) {
            return "Infinity";
        }
        if (j == d) {
            return "-Infinity";
        }
        int i2 = 0;
        boolean z = j < 0;
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('-');
        }
        if (j < 0) {
            j = m(j);
        }
        long jK = k(j, DurationUnit.DAYS);
        int iK = h(j) ? 0 : (int) (k(j, DurationUnit.HOURS) % 24);
        int iK2 = h(j) ? 0 : (int) (k(j, DurationUnit.MINUTES) % 60);
        int iK3 = h(j) ? 0 : (int) (k(j, DurationUnit.SECONDS) % 60);
        int iG = g(j);
        boolean z2 = jK != 0;
        boolean z3 = iK != 0;
        boolean z4 = iK2 != 0;
        boolean z5 = (iK3 == 0 && iG == 0) ? false : true;
        if (z2) {
            sb.append(jK);
            sb.append('d');
            i2 = 1;
        }
        if (z3 || (z2 && (z4 || z5))) {
            int i3 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            sb.append(iK);
            sb.append('h');
            i2 = i3;
        }
        if (z4 || (z5 && (z3 || z2))) {
            int i4 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            sb.append(iK2);
            sb.append('m');
            i2 = i4;
        }
        if (z5) {
            int i5 = i2 + 1;
            if (i2 > 0) {
                sb.append(' ');
            }
            if (iK3 != 0 || z2 || z3 || z4) {
                b(sb, iK3, iG, 9, "s", false);
            } else if (iG >= 1000000) {
                b(sb, iG / 1000000, iG % 1000000, 6, "ms", false);
            } else if (iG >= 1000) {
                b(sb, iG / 1000, iG % 1000, 3, "us", false);
            } else {
                sb.append(iG);
                sb.append("ns");
            }
            i2 = i5;
        }
        if (z && i2 > 1) {
            sb.insert(1, '(').append(')');
        }
        return sb.toString();
    }

    public static final long m(long j) {
        long j2 = ((-(j >> 1)) << 1) + ((long) (((int) j) & 1));
        b.getClass();
        int i2 = g33.a;
        return j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return d(this.a, ((d33) obj).a);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof d33) {
            return this.a == ((d33) obj).a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return l(this.a);
    }
}
