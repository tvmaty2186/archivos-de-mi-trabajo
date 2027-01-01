package j$.time;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import j$.time.temporal.ChronoUnit;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class l implements Temporal, j$.time.temporal.l, Comparable, Serializable {
    public static final l e;
    public static final l f;
    public static final l g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l[] f3346h = new l[24];
    private static final long serialVersionUID = 6414437269572265201L;
    public final byte a;
    public final byte b;
    public final byte c;
    public final int d;

    static {
        int i2 = 0;
        while (true) {
            l[] lVarArr = f3346h;
            if (i2 >= lVarArr.length) {
                l lVar = lVarArr[0];
                g = lVar;
                l lVar2 = lVarArr[12];
                e = lVar;
                f = new l(23, 59, 59, 999999999);
                return;
            }
            lVarArr[i2] = new l(i2, 0, 0, 0);
            i2++;
        }
    }

    public l(int i2, int i3, int i4, int i5) {
        this.a = (byte) i2;
        this.b = (byte) i3;
        this.c = (byte) i4;
        this.d = i5;
    }

    public static l D(int i2, int i3, int i4, int i5) {
        return ((i3 | i4) | i5) == 0 ? f3346h[i2] : new l(i2, i3, i4, i5);
    }

    public static l I(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        l lVar = (l) temporalAccessor.d(j$.time.temporal.p.g);
        if (lVar != null) {
            return lVar;
        }
        i.f("Unable to obtain LocalTime from TemporalAccessor: ", temporalAccessor, " of type ", temporalAccessor.getClass().getName());
        return null;
    }

    public static l S(int i2, int i3, int i4, int i5) {
        j$.time.temporal.a.HOUR_OF_DAY.c0(i2);
        j$.time.temporal.a.MINUTE_OF_HOUR.c0(i3);
        j$.time.temporal.a.SECOND_OF_MINUTE.c0(i4);
        j$.time.temporal.a.NANO_OF_SECOND.c0(i5);
        return D(i2, i3, i4, i5);
    }

    public static l Z(long j) {
        j$.time.temporal.a.NANO_OF_DAY.c0(j);
        int i2 = (int) (j / 3600000000000L);
        long j2 = j - (((long) i2) * 3600000000000L);
        int i3 = (int) (j2 / 60000000000L);
        long j3 = j2 - (((long) i3) * 60000000000L);
        int i4 = (int) (j3 / C.NANOS_PER_SECOND);
        return D(i2, i3, i4, (int) (j3 - (((long) i4) * C.NANOS_PER_SECOND)));
    }

    public static l h0(DataInput dataInput) throws IOException {
        int i2;
        int i3;
        int i4 = dataInput.readByte();
        int i5 = 0;
        if (i4 < 0) {
            i4 = ~i4;
            i3 = 0;
            i2 = 0;
        } else {
            byte b = dataInput.readByte();
            if (b < 0) {
                int i6 = ~b;
                i2 = 0;
                i5 = i6;
                i3 = 0;
            } else {
                byte b2 = dataInput.readByte();
                if (b2 < 0) {
                    i3 = ~b2;
                    i2 = 0;
                    i5 = b;
                } else {
                    i2 = dataInput.readInt();
                    i5 = b;
                    i3 = b2;
                }
            }
        }
        return S(i4, i5, i3, i2);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new u((byte) 4, this);
    }

    public final int K(j$.time.temporal.o oVar) {
        switch (k.a[((j$.time.temporal.a) oVar).ordinal()]) {
            case 1:
                return this.d;
            case 2:
                throw new j$.time.temporal.r("Invalid field 'NanoOfDay' for get() method, use getLong() instead");
            case 3:
                return this.d / 1000;
            case 4:
                throw new j$.time.temporal.r("Invalid field 'MicroOfDay' for get() method, use getLong() instead");
            case 5:
                return this.d / 1000000;
            case 6:
                return (int) (i0() / 1000000);
            case 7:
                return this.c;
            case 8:
                return j0();
            case 9:
                return this.b;
            case 10:
                return (this.a * 60) + this.b;
            case 11:
                return this.a % 12;
            case 12:
                int i2 = this.a % 12;
                if (i2 % 12 == 0) {
                    return 12;
                }
                return i2;
            case 13:
                return this.a;
            case 14:
                byte b = this.a;
                if (b == 0) {
                    return 24;
                }
                return b;
            case 15:
                return this.a / 12;
            default:
                throw new j$.time.temporal.r(d.a("Unsupported field: ", oVar));
        }
    }

    @Override // j$.time.temporal.Temporal
    public final Temporal c(long j, j$.time.temporal.q qVar) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = b(Long.MAX_VALUE, qVar);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.b(j2, qVar);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public final l b(long j, j$.time.temporal.q qVar) {
        if (!(qVar instanceof ChronoUnit)) {
            return (l) qVar.t(this, j);
        }
        switch (k.b[((ChronoUnit) qVar).ordinal()]) {
            case 1:
                return f0(j);
            case 2:
                return f0((j % 86400000000L) * 1000);
            case 3:
                return f0((j % 86400000) * 1000000);
            case 4:
                return g0(j);
            case 5:
                return e0(j);
            case 6:
                return d0(j);
            case 7:
                return d0((j % 2) * 12);
            default:
                i.d("Unsupported unit: ", qVar);
                return null;
        }
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(f fVar) {
        if (fVar == j$.time.temporal.p.b || fVar == j$.time.temporal.p.a || fVar == j$.time.temporal.p.e || fVar == j$.time.temporal.p.d) {
            return null;
        }
        if (fVar == j$.time.temporal.p.g) {
            return this;
        }
        if (fVar == j$.time.temporal.p.f) {
            return null;
        }
        return fVar == j$.time.temporal.p.c ? ChronoUnit.NANOS : fVar.l(this);
    }

    public final l d0(long j) {
        return j == 0 ? this : D(((((int) (j % 24)) + this.a) + 24) % 24, this.b, this.c, this.d);
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: e */
    public final Temporal m(LocalDate localDate) {
        return (l) localDate.f(this);
    }

    public final l e0(long j) {
        if (j != 0) {
            int i2 = (this.a * 60) + this.b;
            int i3 = ((((int) (j % 1440)) + i2) + 1440) % 1440;
            if (i2 != i3) {
                return D(i3 / 60, i3 % 60, this.c, this.d);
            }
        }
        return this;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof l) {
            l lVar = (l) obj;
            if (this.a == lVar.a && this.b == lVar.b && this.c == lVar.c && this.d == lVar.d) {
                return true;
            }
        }
        return false;
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        return temporal.a(i0(), j$.time.temporal.a.NANO_OF_DAY);
    }

    public final l f0(long j) {
        if (j != 0) {
            long jI0 = i0();
            long j2 = (((j % 86400000000000L) + jI0) + 86400000000000L) % 86400000000000L;
            if (jI0 != j2) {
                return D((int) (j2 / 3600000000000L), (int) ((j2 / 60000000000L) % 60), (int) ((j2 / C.NANOS_PER_SECOND) % 60), (int) (j2 % C.NANOS_PER_SECOND));
            }
        }
        return this;
    }

    public final l g0(long j) {
        if (j != 0) {
            int i2 = (this.b * 60) + (this.a * 3600) + this.c;
            int i3 = ((((int) (j % 86400)) + i2) + 86400) % 86400;
            if (i2 != i3) {
                return D(i3 / 3600, (i3 / 60) % 60, i3 % 60, this.d);
            }
        }
        return this;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.o oVar) {
        return oVar instanceof j$.time.temporal.a ? K(oVar) : super.h(oVar);
    }

    public final int hashCode() {
        long jI0 = i0();
        return (int) (jI0 ^ (jI0 >>> 32));
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return ((j$.time.temporal.a) oVar).d0();
        }
        return oVar != null && oVar.t(this);
    }

    public final long i0() {
        return (((long) this.c) * C.NANOS_PER_SECOND) + (((long) this.b) * 60000000000L) + (((long) this.a) * 3600000000000L) + ((long) this.d);
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return oVar.S(this);
        }
        if (oVar == j$.time.temporal.a.NANO_OF_DAY) {
            return i0();
        }
        return oVar == j$.time.temporal.a.MICRO_OF_DAY ? i0() / 1000 : K(oVar);
    }

    public final int j0() {
        return (this.b * 60) + (this.a * 3600) + this.c;
    }

    @Override // j$.time.temporal.Temporal
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public final l a(long j, j$.time.temporal.o oVar) {
        if (!(oVar instanceof j$.time.temporal.a)) {
            return (l) oVar.Z(this, j);
        }
        j$.time.temporal.a aVar = (j$.time.temporal.a) oVar;
        aVar.c0(j);
        switch (k.a[aVar.ordinal()]) {
            case 1:
                return l0((int) j);
            case 2:
                return Z(j);
            case 3:
                return l0(((int) j) * 1000);
            case 4:
                return Z(j * 1000);
            case 5:
                return l0(((int) j) * 1000000);
            case 6:
                return Z(j * 1000000);
            case 7:
                int i2 = (int) j;
                if (this.c != i2) {
                    j$.time.temporal.a.SECOND_OF_MINUTE.c0(i2);
                    return D(this.a, this.b, i2, this.d);
                }
                return this;
            case 8:
                return g0(j - ((long) j0()));
            case 9:
                int i3 = (int) j;
                if (this.b != i3) {
                    j$.time.temporal.a.MINUTE_OF_HOUR.c0(i3);
                    return D(this.a, i3, this.c, this.d);
                }
                return this;
            case 10:
                return e0(j - ((long) ((this.a * 60) + this.b)));
            case 11:
                return d0(j - ((long) (this.a % 12)));
            case 12:
                if (j == 12) {
                    j = 0;
                }
                return d0(j - ((long) (this.a % 12)));
            case 13:
                int i4 = (int) j;
                if (this.a != i4) {
                    j$.time.temporal.a.HOUR_OF_DAY.c0(i4);
                    return D(i4, this.b, this.c, this.d);
                }
                return this;
            case 14:
                if (j == 24) {
                    j = 0;
                }
                int i5 = (int) j;
                if (this.a != i5) {
                    j$.time.temporal.a.HOUR_OF_DAY.c0(i5);
                    return D(i5, this.b, this.c, this.d);
                }
                return this;
            case 15:
                return d0((j - ((long) (this.a / 12))) * 12);
            default:
                throw new j$.time.temporal.r(d.a("Unsupported field: ", oVar));
        }
    }

    public final l l0(int i2) {
        if (this.d == i2) {
            return this;
        }
        j$.time.temporal.a.NANO_OF_SECOND.c0(i2);
        return D(this.a, this.b, this.c, i2);
    }

    public final void m0(DataOutput dataOutput) {
        if (this.d != 0) {
            dataOutput.writeByte(this.a);
            dataOutput.writeByte(this.b);
            dataOutput.writeByte(this.c);
            dataOutput.writeInt(this.d);
            return;
        }
        if (this.c != 0) {
            dataOutput.writeByte(this.a);
            dataOutput.writeByte(this.b);
            dataOutput.writeByte(~this.c);
            return;
        }
        byte b = this.b;
        byte b2 = this.a;
        if (b == 0) {
            dataOutput.writeByte(~b2);
        } else {
            dataOutput.writeByte(b2);
            dataOutput.writeByte(~this.b);
        }
    }

    @Override // j$.time.temporal.Temporal
    public final long o(Temporal temporal, j$.time.temporal.q qVar) {
        l lVarI = I(temporal);
        if (!(qVar instanceof ChronoUnit)) {
            return qVar.between(this, lVarI);
        }
        long jI0 = lVarI.i0() - i0();
        switch (k.b[((ChronoUnit) qVar).ordinal()]) {
            case 1:
                return jI0;
            case 2:
                return jI0 / 1000;
            case 3:
                return jI0 / 1000000;
            case 4:
                return jI0 / C.NANOS_PER_SECOND;
            case 5:
                return jI0 / 60000000000L;
            case 6:
                return jI0 / 3600000000000L;
            case 7:
                return jI0 / 43200000000000L;
            default:
                i.d("Unsupported unit: ", qVar);
                return 0L;
        }
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public final int compareTo(l lVar) {
        int iCompare = Integer.compare(this.a, lVar.a);
        return (iCompare == 0 && (iCompare = Integer.compare(this.b, lVar.b)) == 0 && (iCompare = Integer.compare(this.c, lVar.c)) == 0) ? Integer.compare(this.d, lVar.d) : iCompare;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(18);
        byte b = this.a;
        byte b2 = this.b;
        byte b3 = this.c;
        int i2 = this.d;
        sb.append(b < 10 ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "");
        sb.append((int) b);
        sb.append(b2 < 10 ? ":0" : ":");
        sb.append((int) b2);
        if (b3 > 0 || i2 > 0) {
            sb.append(b3 < 10 ? ":0" : ":");
            sb.append((int) b3);
            if (i2 > 0) {
                sb.append('.');
                if (i2 % 1000000 == 0) {
                    sb.append(Integer.toString((i2 / 1000000) + 1000).substring(1));
                } else if (i2 % 1000 == 0) {
                    sb.append(Integer.toString((i2 / 1000) + 1000000).substring(1));
                } else {
                    sb.append(Integer.toString(i2 + 1000000000).substring(1));
                }
            }
        }
        return sb.toString();
    }
}
