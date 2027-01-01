package j$.time.zone;

import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import j$.time.ZoneOffset;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Externalizable {
    private static final long serialVersionUID = -8885321777449118786L;
    public byte a;
    public Object b;

    public a(byte b, Object obj) {
        this.a = b;
        this.b = obj;
    }

    public static long a(DataInput dataInput) {
        int i2 = dataInput.readByte() & 255;
        if (i2 == 255) {
            return dataInput.readLong();
        }
        return (((long) (((i2 << 16) + ((dataInput.readByte() & 255) << 8)) + (dataInput.readByte() & 255))) * 900) - 4575744000L;
    }

    public static ZoneOffset b(DataInput dataInput) throws IOException {
        byte b = dataInput.readByte();
        return b == 127 ? ZoneOffset.f0(dataInput.readInt()) : ZoneOffset.f0(b * 900);
    }

    public static void c(long j, DataOutput dataOutput) throws IOException {
        if (j < -4575744000L || j >= 10413792000L || j % 900 != 0) {
            dataOutput.writeByte(255);
            dataOutput.writeLong(j);
        } else {
            int i2 = (int) ((j + 4575744000L) / 900);
            dataOutput.writeByte((i2 >>> 16) & 255);
            dataOutput.writeByte((i2 >>> 8) & 255);
            dataOutput.writeByte(i2 & 255);
        }
    }

    public static void d(ZoneOffset zoneOffset, DataOutput dataOutput) throws IOException {
        int i2 = zoneOffset.b;
        int i3 = i2 % DescriptorProtos$Edition.EDITION_LEGACY_VALUE == 0 ? i2 / DescriptorProtos$Edition.EDITION_LEGACY_VALUE : 127;
        dataOutput.writeByte(i3);
        if (i3 == 127) {
            dataOutput.writeInt(i2);
        }
    }

    private Object readResolve() {
        return this.b;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) throws IOException {
        Object fVar;
        byte b = objectInput.readByte();
        this.a = b;
        if (b == 1) {
            long[] jArr = f.f3352i;
            int i2 = objectInput.readInt();
            long[] jArr2 = i2 == 0 ? jArr : new long[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                jArr2[i3] = a(objectInput);
            }
            int i4 = i2 + 1;
            ZoneOffset[] zoneOffsetArr = new ZoneOffset[i4];
            for (int i5 = 0; i5 < i4; i5++) {
                zoneOffsetArr[i5] = b(objectInput);
            }
            int i6 = objectInput.readInt();
            if (i6 != 0) {
                jArr = new long[i6];
            }
            long[] jArr3 = jArr;
            for (int i7 = 0; i7 < i6; i7++) {
                jArr3[i7] = a(objectInput);
            }
            int i8 = i6 + 1;
            ZoneOffset[] zoneOffsetArr2 = new ZoneOffset[i8];
            for (int i9 = 0; i9 < i8; i9++) {
                zoneOffsetArr2[i9] = b(objectInput);
            }
            int i10 = objectInput.readByte();
            e[] eVarArr = i10 == 0 ? f.j : new e[i10];
            for (int i11 = 0; i11 < i10; i11++) {
                eVarArr[i11] = e.a(objectInput);
            }
            fVar = new f(jArr2, zoneOffsetArr, jArr3, zoneOffsetArr2, eVarArr);
        } else if (b == 2) {
            int i12 = b.e;
            long jA = a(objectInput);
            ZoneOffset zoneOffsetB = b(objectInput);
            ZoneOffset zoneOffsetB2 = b(objectInput);
            if (zoneOffsetB.equals(zoneOffsetB2)) {
                throw new IllegalArgumentException("Offsets must not be equal");
            }
            fVar = new b(jA, zoneOffsetB, zoneOffsetB2);
        } else if (b == 3) {
            fVar = e.a(objectInput);
        } else {
            if (b != 100) {
                throw new StreamCorruptedException("Unknown serialized type");
            }
            fVar = new f(TimeZone.getTimeZone(objectInput.readUTF()));
        }
        this.b = fVar;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) throws IOException {
        byte b = this.a;
        Object obj = this.b;
        objectOutput.writeByte(b);
        if (b != 1) {
            if (b == 2) {
                b bVar = (b) obj;
                c(bVar.a, objectOutput);
                d(bVar.c, objectOutput);
                d(bVar.d, objectOutput);
                return;
            }
            if (b == 3) {
                ((e) obj).b(objectOutput);
                return;
            } else {
                if (b != 100) {
                    throw new InvalidClassException("Unknown serialized type");
                }
                objectOutput.writeUTF(((f) obj).g.getID());
                return;
            }
        }
        f fVar = (f) obj;
        objectOutput.writeInt(fVar.a.length);
        for (long j : fVar.a) {
            c(j, objectOutput);
        }
        for (ZoneOffset zoneOffset : fVar.b) {
            d(zoneOffset, objectOutput);
        }
        objectOutput.writeInt(fVar.c.length);
        for (long j2 : fVar.c) {
            c(j2, objectOutput);
        }
        for (ZoneOffset zoneOffset2 : fVar.e) {
            d(zoneOffset2, objectOutput);
        }
        objectOutput.writeByte(fVar.f.length);
        for (e eVar : fVar.f) {
            eVar.b(objectOutput);
        }
    }

    public a() {
    }
}
