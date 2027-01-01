package j$.time;

import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.mbridge.msdk.MBridgeConstans;
import j$.time.temporal.Temporal;
import j$.time.temporal.TemporalAccessor;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class ZoneOffset extends ZoneId implements TemporalAccessor, j$.time.temporal.l, Comparable<ZoneOffset>, Serializable {
    private static final long serialVersionUID = 2357656521762053153L;
    public final int b;
    public final transient String c;
    public static final ConcurrentMap d = new ConcurrentHashMap(16, 0.75f, 4);
    public static final ConcurrentMap e = new ConcurrentHashMap(16, 0.75f, 4);
    public static final ZoneOffset UTC = f0(0);
    public static final ZoneOffset f = f0(-64800);
    public static final ZoneOffset g = f0(64800);

    public ZoneOffset(int i2) {
        String string;
        this.b = i2;
        if (i2 == 0) {
            string = "Z";
        } else {
            int iAbs = Math.abs(i2);
            StringBuilder sb = new StringBuilder();
            int i3 = iAbs / 3600;
            int i4 = (iAbs / 60) % 60;
            sb.append(i2 < 0 ? "-" : Marker.ANY_NON_NULL_MARKER);
            sb.append(i3 < 10 ? MBridgeConstans.ENDCARD_URL_TYPE_PL : "");
            sb.append(i3);
            sb.append(i4 < 10 ? ":0" : ":");
            sb.append(i4);
            int i5 = iAbs % 60;
            if (i5 != 0) {
                sb.append(i5 < 10 ? ":0" : ":");
                sb.append(i5);
            }
            string = sb.toString();
        }
        this.c = string;
    }

    public static ZoneOffset c0(TemporalAccessor temporalAccessor) {
        Objects.requireNonNull(temporalAccessor, "temporal");
        ZoneOffset zoneOffset = (ZoneOffset) temporalAccessor.d(j$.time.temporal.p.d);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        i.f("Unable to obtain ZoneOffset from TemporalAccessor: ", temporalAccessor, " of type ", temporalAccessor.getClass().getName());
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x009f  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a7  */
    public static ZoneOffset d0(String str) {
        int iG0;
        int iG1;
        int iG2;
        char cCharAt;
        Objects.requireNonNull(str, "offsetId");
        ZoneOffset zoneOffset = (ZoneOffset) ((ConcurrentHashMap) e).get(str);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        int length = str.length();
        if (length != 2) {
            if (length != 3) {
                if (length == 5) {
                    iG0 = g0(str, 1, false);
                    iG1 = g0(str, 3, false);
                } else if (length == 6) {
                    iG0 = g0(str, 1, false);
                    iG1 = g0(str, 4, true);
                } else if (length == 7) {
                    iG0 = g0(str, 1, false);
                    iG1 = g0(str, 3, false);
                    iG2 = g0(str, 5, false);
                } else {
                    if (length != 9) {
                        i.a("Invalid ID for ZoneOffset, invalid format: ".concat(str));
                        return null;
                    }
                    iG0 = g0(str, 1, false);
                    iG1 = g0(str, 4, true);
                    iG2 = g0(str, 7, true);
                }
                iG2 = 0;
            }
            cCharAt = str.charAt(0);
            if (cCharAt != '+' || cCharAt == '-') {
                return cCharAt == '-' ? e0(-iG0, -iG1, -iG2) : e0(iG0, iG1, iG2);
            }
            i.a("Invalid ID for ZoneOffset, plus/minus not found when expected: ".concat(str));
            return null;
        }
        str = str.charAt(0) + MBridgeConstans.ENDCARD_URL_TYPE_PL + str.charAt(1);
        iG0 = g0(str, 1, false);
        iG1 = 0;
        iG2 = 0;
        cCharAt = str.charAt(0);
        if (cCharAt != '+') {
        }
        if (cCharAt == '-') {
        }
    }

    public static ZoneOffset e0(int i2, int i3, int i4) {
        if (i2 < -18 || i2 > 18) {
            i.c("Zone offset hours not in valid range: value ", i2, " is not in the range -18 to 18");
            return null;
        }
        if (i2 > 0) {
            if (i3 < 0 || i4 < 0) {
                i.a("Zone offset minutes and seconds must be positive because hours is positive");
                return null;
            }
        } else if (i2 < 0) {
            if (i3 > 0 || i4 > 0) {
                i.a("Zone offset minutes and seconds must be negative because hours is negative");
                return null;
            }
        } else if ((i3 > 0 && i4 < 0) || (i3 < 0 && i4 > 0)) {
            i.a("Zone offset minutes and seconds must have the same sign");
            return null;
        }
        if (i3 < -59 || i3 > 59) {
            i.c("Zone offset minutes not in valid range: value ", i3, " is not in the range -59 to 59");
            return null;
        }
        if (i4 < -59 || i4 > 59) {
            i.c("Zone offset seconds not in valid range: value ", i4, " is not in the range -59 to 59");
            return null;
        }
        if (Math.abs(i2) != 18 || (i3 | i4) == 0) {
            return f0((i3 * 60) + (i2 * 3600) + i4);
        }
        i.a("Zone offset not in valid range: -18:00 to +18:00");
        return null;
    }

    public static ZoneOffset f0(int i2) {
        if (i2 < -64800 || i2 > 64800) {
            i.a("Zone offset not in valid range: -18:00 to +18:00");
            return null;
        }
        if (i2 % DescriptorProtos$Edition.EDITION_LEGACY_VALUE != 0) {
            return new ZoneOffset(i2);
        }
        Integer numValueOf = Integer.valueOf(i2);
        ConcurrentMap concurrentMap = d;
        ZoneOffset zoneOffset = (ZoneOffset) concurrentMap.get(numValueOf);
        if (zoneOffset != null) {
            return zoneOffset;
        }
        concurrentMap.putIfAbsent(numValueOf, new ZoneOffset(i2));
        ZoneOffset zoneOffset2 = (ZoneOffset) concurrentMap.get(numValueOf);
        e.putIfAbsent(zoneOffset2.c, zoneOffset2);
        return zoneOffset2;
    }

    public static int g0(CharSequence charSequence, int i2, boolean z) {
        if (z) {
            String str = (String) charSequence;
            if (str.charAt(i2 - 1) != ':') {
                i.i("Invalid ID for ZoneOffset, colon not found when expected: ", str);
                return 0;
            }
        }
        String str2 = (String) charSequence;
        char cCharAt = str2.charAt(i2);
        char cCharAt2 = str2.charAt(i2 + 1);
        if (cCharAt < '0' || cCharAt > '9' || cCharAt2 < '0' || cCharAt2 > '9') {
            i.i("Invalid ID for ZoneOffset, non numeric characters found: ", str2);
            return 0;
        }
        return (cCharAt2 - '0') + ((cCharAt - '0') * 10);
    }

    public static ZoneOffset h0(DataInput dataInput) {
        byte b = dataInput.readByte();
        return b == 127 ? f0(dataInput.readInt()) : f0(b * 900);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new u((byte) 8, this);
    }

    @Override // j$.time.ZoneId
    public final j$.time.zone.f D() {
        return new j$.time.zone.f(this);
    }

    @Override // j$.time.ZoneId
    public final void Z(DataOutput dataOutput) throws IOException {
        dataOutput.writeByte(8);
        i0(dataOutput);
    }

    @Override // java.lang.Comparable
    public final int compareTo(ZoneOffset zoneOffset) {
        return zoneOffset.b - this.b;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final Object d(f fVar) {
        return (fVar == j$.time.temporal.p.d || fVar == j$.time.temporal.p.e) ? this : super.d(fVar);
    }

    @Override // j$.time.ZoneId
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ZoneOffset) && this.b == ((ZoneOffset) obj).b;
    }

    @Override // j$.time.temporal.l
    public final Temporal f(Temporal temporal) {
        return temporal.a(this.b, j$.time.temporal.a.OFFSET_SECONDS);
    }

    @Override // j$.time.ZoneId
    public final String getId() {
        return this.c;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final int h(j$.time.temporal.o oVar) {
        if (oVar == j$.time.temporal.a.OFFSET_SECONDS) {
            return this.b;
        }
        if (oVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.r(d.a("Unsupported field: ", oVar));
        }
        return super.l(oVar).a(j(oVar), oVar);
    }

    @Override // j$.time.ZoneId
    public final int hashCode() {
        return this.b;
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final boolean i(j$.time.temporal.o oVar) {
        if (oVar instanceof j$.time.temporal.a) {
            return oVar == j$.time.temporal.a.OFFSET_SECONDS;
        }
        return oVar != null && oVar.t(this);
    }

    public final void i0(DataOutput dataOutput) {
        int i2 = this.b;
        int i3 = i2 % DescriptorProtos$Edition.EDITION_LEGACY_VALUE == 0 ? i2 / DescriptorProtos$Edition.EDITION_LEGACY_VALUE : 127;
        dataOutput.writeByte(i3);
        if (i3 == 127) {
            dataOutput.writeInt(i2);
        }
    }

    @Override // j$.time.temporal.TemporalAccessor
    public final long j(j$.time.temporal.o oVar) {
        if (oVar == j$.time.temporal.a.OFFSET_SECONDS) {
            return this.b;
        }
        if (oVar instanceof j$.time.temporal.a) {
            throw new j$.time.temporal.r(d.a("Unsupported field: ", oVar));
        }
        return oVar.S(this);
    }

    @Override // j$.time.ZoneId
    public final String toString() {
        return this.c;
    }
}
