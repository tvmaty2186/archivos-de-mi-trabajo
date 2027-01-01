package j$.time.zone;

import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import j$.time.ZoneOffset;
import j$.time.l;
import j$.time.n;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements Serializable {
    private static final long serialVersionUID = 6889046316657758795L;
    public final n a;
    public final byte b;
    public final j$.time.e c;
    public final l d;
    public final boolean e;
    public final d f;
    public final ZoneOffset g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ZoneOffset f3350h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ZoneOffset f3351i;

    public e(n nVar, int i2, j$.time.e eVar, l lVar, boolean z, d dVar, ZoneOffset zoneOffset, ZoneOffset zoneOffset2, ZoneOffset zoneOffset3) {
        this.a = nVar;
        this.b = (byte) i2;
        this.c = eVar;
        this.d = lVar;
        this.e = z;
        this.f = dVar;
        this.g = zoneOffset;
        this.f3350h = zoneOffset2;
        this.f3351i = zoneOffset3;
    }

    public static e a(DataInput dataInput) {
        l lVarD;
        int i2;
        int i3;
        int i4 = dataInput.readInt();
        n nVarK = n.K(i4 >>> 28);
        int i5 = ((264241152 & i4) >>> 22) - 32;
        int i6 = (3670016 & i4) >>> 19;
        j$.time.e eVarT = i6 == 0 ? null : j$.time.e.t(i6);
        int i7 = (507904 & i4) >>> 14;
        d dVar = d.values()[(i4 & 12288) >>> 12];
        int i8 = (i4 & 4080) >>> 4;
        int i9 = (i4 & 12) >>> 2;
        int i10 = i4 & 3;
        if (i7 == 31) {
            long j = dataInput.readInt();
            l lVar = l.e;
            j$.time.temporal.a.SECOND_OF_DAY.c0(j);
            int i11 = (int) (j / 3600);
            long j2 = j - ((long) (i11 * 3600));
            int i12 = (int) (j2 / 60);
            lVarD = l.D(i11, i12, (int) (j2 - ((long) (i12 * 60))), 0);
        } else {
            int i13 = i7 % 24;
            l lVar2 = l.e;
            j$.time.temporal.a.HOUR_OF_DAY.c0(i13);
            lVarD = l.f3346h[i13];
        }
        ZoneOffset zoneOffsetF0 = ZoneOffset.f0(i8 == 255 ? dataInput.readInt() : (i8 - 128) * DescriptorProtos$Edition.EDITION_LEGACY_VALUE);
        if (i9 == 3) {
            i2 = dataInput.readInt();
        } else {
            i2 = (i9 * 1800) + zoneOffsetF0.b;
        }
        ZoneOffset zoneOffsetF1 = ZoneOffset.f0(i2);
        if (i10 == 3) {
            i3 = dataInput.readInt();
        } else {
            i3 = (i10 * 1800) + zoneOffsetF0.b;
        }
        ZoneOffset zoneOffsetF2 = ZoneOffset.f0(i3);
        boolean z = i7 == 24;
        Objects.requireNonNull(nVarK, "month");
        Objects.requireNonNull(lVarD, "time");
        Objects.requireNonNull(dVar, "timeDefnition");
        if (i5 < -28 || i5 > 31 || i5 == 0) {
            throw new IllegalArgumentException("Day of month indicator must be between -28 and 31 inclusive excluding zero");
        }
        if (z && !lVarD.equals(l.g)) {
            throw new IllegalArgumentException("Time must be midnight when end of day flag is true");
        }
        if (lVarD.d == 0) {
            return new e(nVarK, i5, eVarT, lVarD, z, dVar, zoneOffsetF0, zoneOffsetF1, zoneOffsetF2);
        }
        throw new IllegalArgumentException("Time's nano-of-second must be zero");
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization via serialization delegate");
    }

    private Object writeReplace() {
        return new a((byte) 3, this);
    }

    public final void b(DataOutput dataOutput) {
        byte b;
        int iJ0 = this.e ? 86400 : this.d.j0();
        int i2 = this.g.b;
        int i3 = this.f3350h.b - i2;
        int i4 = this.f3351i.b - i2;
        if (iJ0 % 3600 == 0) {
            b = this.e ? (byte) 24 : this.d.a;
        } else {
            b = 31;
        }
        int i5 = i2 % DescriptorProtos$Edition.EDITION_LEGACY_VALUE == 0 ? (i2 / DescriptorProtos$Edition.EDITION_LEGACY_VALUE) + 128 : 255;
        int i6 = (i3 == 0 || i3 == 1800 || i3 == 3600) ? i3 / 1800 : 3;
        int i7 = (i4 == 0 || i4 == 1800 || i4 == 3600) ? i4 / 1800 : 3;
        j$.time.e eVar = this.c;
        dataOutput.writeInt((this.a.getValue() << 28) + ((this.b + 32) << 22) + ((eVar == null ? 0 : eVar.getValue()) << 19) + (b << 14) + (this.f.ordinal() << 12) + (i5 << 4) + (i6 << 2) + i7);
        if (b == 31) {
            dataOutput.writeInt(iJ0);
        }
        if (i5 == 255) {
            dataOutput.writeInt(i2);
        }
        if (i6 == 3) {
            dataOutput.writeInt(this.f3350h.b);
        }
        if (i7 == 3) {
            dataOutput.writeInt(this.f3351i.b);
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.a == eVar.a && this.b == eVar.b && this.c == eVar.c && this.f == eVar.f && this.d.equals(eVar.d) && this.e == eVar.e && this.g.equals(eVar.g) && this.f3350h.equals(eVar.f3350h) && this.f3351i.equals(eVar.f3351i);
    }

    public final int hashCode() {
        int iJ0 = ((this.d.j0() + (this.e ? 1 : 0)) << 15) + (this.a.ordinal() << 11) + ((this.b + 32) << 5);
        j$.time.e eVar = this.c;
        return this.f3351i.b ^ ((this.g.b ^ (this.f.ordinal() + (iJ0 + ((eVar == null ? 7 : eVar.ordinal()) << 2)))) ^ this.f3350h.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TransitionRule[");
        sb.append(this.f3351i.b - this.f3350h.b > 0 ? "Gap " : "Overlap ");
        sb.append(this.f3350h);
        sb.append(" to ");
        sb.append(this.f3351i);
        sb.append(", ");
        j$.time.e eVar = this.c;
        if (eVar != null) {
            byte b = this.b;
            if (b == -1) {
                sb.append(eVar.name());
                sb.append(" on or before last day of ");
                sb.append(this.a.name());
            } else if (b < 0) {
                sb.append(eVar.name());
                sb.append(" on or before last day minus ");
                sb.append((-this.b) - 1);
                sb.append(" of ");
                sb.append(this.a.name());
            } else {
                sb.append(eVar.name());
                sb.append(" on or after ");
                sb.append(this.a.name());
                sb.append(' ');
                sb.append((int) this.b);
            }
        } else {
            sb.append(this.a.name());
            sb.append(' ');
            sb.append((int) this.b);
        }
        sb.append(" at ");
        sb.append(this.e ? "24:00" : this.d.toString());
        sb.append(" ");
        sb.append(this.f);
        sb.append(", standard offset ");
        sb.append(this.g);
        sb.append(']');
        return sb.toString();
    }
}
