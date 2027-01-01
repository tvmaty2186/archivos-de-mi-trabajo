package org.joda.time.tz;

import defpackage.dv9;
import defpackage.gx8;
import defpackage.ho3;
import defpackage.vwb;
import defpackage.zg0;
import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import java.io.PrintStream;
import java.text.DateFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.Period;
import org.joda.time.PeriodType;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
final class DateTimeZoneBuilder$PrecalculatedZone extends DateTimeZone {
    private static final long serialVersionUID = 7811976468055766265L;
    private final String[] iNameKeys;
    private final int[] iStandardOffsets;
    private final DateTimeZoneBuilder$DSTZone iTailZone;
    private final long[] iTransitions;
    private final int[] iWallOffsets;

    public DateTimeZoneBuilder$PrecalculatedZone(String str, long[] jArr, int[] iArr, int[] iArr2, String[] strArr, DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone) {
        super(str);
        this.iTransitions = jArr;
        this.iWallOffsets = iArr;
        this.iStandardOffsets = iArr2;
        this.iNameKeys = strArr;
        this.iTailZone = dateTimeZoneBuilder$DSTZone;
    }

    public static DateTimeZoneBuilder$PrecalculatedZone create(String str, boolean z, ArrayList<Object> arrayList, DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone) {
        DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone2;
        int i2;
        int size = arrayList.size();
        if (size == 0) {
            gx8.c();
            return null;
        }
        long[] jArr = new long[size];
        int[] iArr = new int[size];
        int[] iArr2 = new int[size];
        String[] strArr = new String[size];
        int i3 = 0;
        if (size > 0) {
            throw dv9.d(0, arrayList);
        }
        String[] strArr2 = new String[5];
        for (String[] strArr3 : new DateFormatSymbols(Locale.ENGLISH).getZoneStrings()) {
            if (strArr3 != null && strArr3.length == 5) {
                if (str.equals(strArr3[0])) {
                    strArr2 = strArr3;
                }
            }
        }
        ISOChronology instanceUTC = ISOChronology.getInstanceUTC();
        while (i3 < size - 1) {
            String str2 = strArr[i3];
            int i4 = i3 + 1;
            String str3 = strArr[i4];
            long j = iArr[i3];
            long j2 = iArr[i4];
            int i5 = size;
            int i6 = i3;
            long j3 = iArr2[i3];
            long j4 = iArr2[i4];
            Period period = new Period(jArr[i6], jArr[i4], PeriodType.yearMonthDay(), instanceUTC);
            ISOChronology iSOChronology = instanceUTC;
            if (j != j2 && j3 == j4 && str2.equals(str3) && period.getYears() == 0 && period.getMonths() > 4 && period.getMonths() < 8 && str2.equals(strArr2[2]) && str2.equals(strArr2[4])) {
                if (((Boolean) vwb.a.get()).booleanValue()) {
                    System.out.getClass();
                    PrintStream printStream = System.out;
                    new DateTime(jArr[i6], iSOChronology).toString();
                    new DateTime(jArr[i4], iSOChronology).toString();
                    printStream.getClass();
                }
                if (j > j2) {
                    strArr[i6] = str2.concat("-Summer").intern();
                } else {
                    strArr[i4] = (str3 + "-Summer").intern();
                    i2 = i4;
                }
                i3 = i2 + 1;
                iArr = iArr;
                instanceUTC = iSOChronology;
                iArr2 = iArr2;
                size = i5;
            } else {
                iArr = iArr;
                iArr2 = iArr2;
            }
            i2 = i6;
            i3 = i2 + 1;
            iArr = iArr;
            instanceUTC = iSOChronology;
            iArr2 = iArr2;
            size = i5;
        }
        int[] iArr3 = iArr;
        int[] iArr4 = iArr2;
        if (dateTimeZoneBuilder$DSTZone == null || !dateTimeZoneBuilder$DSTZone.iStartRecurrence.b.equals(dateTimeZoneBuilder$DSTZone.iEndRecurrence.b)) {
            dateTimeZoneBuilder$DSTZone2 = dateTimeZoneBuilder$DSTZone;
        } else {
            if (((Boolean) vwb.a.get()).booleanValue()) {
                PrintStream printStream2 = System.out;
                String str4 = dateTimeZoneBuilder$DSTZone.iStartRecurrence.b;
                printStream2.getClass();
            }
            dateTimeZoneBuilder$DSTZone2 = dateTimeZoneBuilder$DSTZone.iStartRecurrence.c > 0 ? new DateTimeZoneBuilder$DSTZone(dateTimeZoneBuilder$DSTZone.getID(), dateTimeZoneBuilder$DSTZone.iStandardOffset, dateTimeZoneBuilder$DSTZone.iStartRecurrence.d(), dateTimeZoneBuilder$DSTZone.iEndRecurrence) : new DateTimeZoneBuilder$DSTZone(dateTimeZoneBuilder$DSTZone.getID(), dateTimeZoneBuilder$DSTZone.iStandardOffset, dateTimeZoneBuilder$DSTZone.iStartRecurrence, dateTimeZoneBuilder$DSTZone.iEndRecurrence.d());
        }
        return new DateTimeZoneBuilder$PrecalculatedZone(z ? str : "", jArr, iArr3, iArr4, strArr, dateTimeZoneBuilder$DSTZone2);
    }

    public static DateTimeZoneBuilder$PrecalculatedZone readFrom(DataInput dataInput, String str) throws IOException {
        int unsignedByte;
        int unsignedShort = dataInput.readUnsignedShort();
        String[] strArr = new String[unsignedShort];
        int i2 = 0;
        for (int i3 = 0; i3 < unsignedShort; i3++) {
            strArr[i3] = dataInput.readUTF();
        }
        int i4 = dataInput.readInt();
        long[] jArr = new long[i4];
        int[] iArr = new int[i4];
        int[] iArr2 = new int[i4];
        String[] strArr2 = new String[i4];
        while (true) {
            if (i2 >= i4) {
                break;
            }
            jArr[i2] = a.b(dataInput);
            iArr[i2] = (int) a.b(dataInput);
            iArr2[i2] = (int) a.b(dataInput);
            if (unsignedShort < 256) {
                try {
                    unsignedByte = dataInput.readUnsignedByte();
                } catch (ArrayIndexOutOfBoundsException unused) {
                    ho3.h("Invalid encoding");
                    return null;
                }
            } else {
                unsignedByte = dataInput.readUnsignedShort();
            }
            strArr2[i2] = strArr[unsignedByte];
            i2++;
        }
        return new DateTimeZoneBuilder$PrecalculatedZone(str, jArr, iArr, iArr2, strArr2, dataInput.readBoolean() ? DateTimeZoneBuilder$DSTZone.readFrom(dataInput, str) : null);
    }

    @Override // org.joda.time.DateTimeZone
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DateTimeZoneBuilder$PrecalculatedZone) {
            DateTimeZoneBuilder$PrecalculatedZone dateTimeZoneBuilder$PrecalculatedZone = (DateTimeZoneBuilder$PrecalculatedZone) obj;
            if (getID().equals(dateTimeZoneBuilder$PrecalculatedZone.getID()) && Arrays.equals(this.iTransitions, dateTimeZoneBuilder$PrecalculatedZone.iTransitions) && Arrays.equals(this.iNameKeys, dateTimeZoneBuilder$PrecalculatedZone.iNameKeys) && Arrays.equals(this.iWallOffsets, dateTimeZoneBuilder$PrecalculatedZone.iWallOffsets) && Arrays.equals(this.iStandardOffsets, dateTimeZoneBuilder$PrecalculatedZone.iStandardOffsets)) {
                DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
                DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone2 = dateTimeZoneBuilder$PrecalculatedZone.iTailZone;
                if (dateTimeZoneBuilder$DSTZone != null ? dateTimeZoneBuilder$DSTZone.equals(dateTimeZoneBuilder$DSTZone2) : dateTimeZoneBuilder$DSTZone2 == null) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // org.joda.time.DateTimeZone
    public String getNameKey(long j) {
        long[] jArr = this.iTransitions;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch >= 0) {
            return this.iNameKeys[iBinarySearch];
        }
        int i2 = ~iBinarySearch;
        if (i2 < jArr.length) {
            return i2 > 0 ? this.iNameKeys[i2 - 1] : "UTC";
        }
        DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
        return dateTimeZoneBuilder$DSTZone == null ? this.iNameKeys[i2 - 1] : dateTimeZoneBuilder$DSTZone.getNameKey(j);
    }

    @Override // org.joda.time.DateTimeZone
    public int getOffset(long j) {
        long[] jArr = this.iTransitions;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch >= 0) {
            return this.iWallOffsets[iBinarySearch];
        }
        int i2 = ~iBinarySearch;
        if (i2 >= jArr.length) {
            DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
            return dateTimeZoneBuilder$DSTZone == null ? this.iWallOffsets[i2 - 1] : dateTimeZoneBuilder$DSTZone.getOffset(j);
        }
        if (i2 > 0) {
            return this.iWallOffsets[i2 - 1];
        }
        return 0;
    }

    @Override // org.joda.time.DateTimeZone
    public int getStandardOffset(long j) {
        long[] jArr = this.iTransitions;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch >= 0) {
            return this.iStandardOffsets[iBinarySearch];
        }
        int i2 = ~iBinarySearch;
        if (i2 >= jArr.length) {
            DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
            return dateTimeZoneBuilder$DSTZone == null ? this.iStandardOffsets[i2 - 1] : dateTimeZoneBuilder$DSTZone.getStandardOffset(j);
        }
        if (i2 > 0) {
            return this.iStandardOffsets[i2 - 1];
        }
        return 0;
    }

    @Override // org.joda.time.DateTimeZone
    public int hashCode() {
        return getID().hashCode();
    }

    public boolean isCachable() {
        if (this.iTailZone != null) {
            return true;
        }
        long[] jArr = this.iTransitions;
        if (jArr.length <= 1) {
            return false;
        }
        double d = 0.0d;
        int i2 = 0;
        for (int i3 = 1; i3 < jArr.length; i3++) {
            long j = jArr[i3] - jArr[i3 - 1];
            if (j < 63158400000L) {
                d += j;
                i2++;
            }
        }
        return i2 > 0 && (d / ((double) i2)) / 8.64E7d >= 25.0d;
    }

    @Override // org.joda.time.DateTimeZone
    public boolean isFixed() {
        return false;
    }

    @Override // org.joda.time.DateTimeZone
    public long nextTransition(long j) {
        long[] jArr = this.iTransitions;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        int i2 = iBinarySearch >= 0 ? iBinarySearch + 1 : ~iBinarySearch;
        if (i2 < jArr.length) {
            return jArr[i2];
        }
        DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
        if (dateTimeZoneBuilder$DSTZone == null) {
            return j;
        }
        long j2 = jArr[jArr.length - 1];
        if (j < j2) {
            j = j2;
        }
        return dateTimeZoneBuilder$DSTZone.nextTransition(j);
    }

    @Override // org.joda.time.DateTimeZone
    public long previousTransition(long j) {
        long[] jArr = this.iTransitions;
        int iBinarySearch = Arrays.binarySearch(jArr, j);
        if (iBinarySearch < 0) {
            int i2 = ~iBinarySearch;
            if (i2 >= jArr.length) {
                DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
                if (dateTimeZoneBuilder$DSTZone != null) {
                    long jPreviousTransition = dateTimeZoneBuilder$DSTZone.previousTransition(j);
                    if (jPreviousTransition < j) {
                        return jPreviousTransition;
                    }
                }
                long j2 = jArr[i2 - 1];
                if (j2 > Long.MIN_VALUE) {
                    return j2 - 1;
                }
            } else if (i2 > 0) {
                long j3 = jArr[i2 - 1];
                if (j3 > Long.MIN_VALUE) {
                    return j3 - 1;
                }
            }
        } else if (j > Long.MIN_VALUE) {
            return j - 1;
        }
        return j;
    }

    public void writeTo(DataOutput dataOutput) throws IOException {
        int length = this.iTransitions.length;
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < length; i2++) {
            hashSet.add(this.iNameKeys[i2]);
        }
        int size = hashSet.size();
        if (size > 65535) {
            zg0.v("String pool is too large");
            return;
        }
        String[] strArr = new String[size];
        Iterator it = hashSet.iterator();
        int i3 = 0;
        while (it.hasNext()) {
            strArr[i3] = (String) it.next();
            i3++;
        }
        dataOutput.writeShort(size);
        for (int i4 = 0; i4 < size; i4++) {
            dataOutput.writeUTF(strArr[i4]);
        }
        dataOutput.writeInt(length);
        for (int i5 = 0; i5 < length; i5++) {
            a.c(dataOutput, this.iTransitions[i5]);
            a.c(dataOutput, this.iWallOffsets[i5]);
            a.c(dataOutput, this.iStandardOffsets[i5]);
            String str = this.iNameKeys[i5];
            for (int i6 = 0; i6 < size; i6++) {
                if (strArr[i6].equals(str)) {
                    if (size < 256) {
                        dataOutput.writeByte(i6);
                        break;
                    } else {
                        dataOutput.writeShort(i6);
                        break;
                    }
                }
            }
        }
        dataOutput.writeBoolean(this.iTailZone != null);
        DateTimeZoneBuilder$DSTZone dateTimeZoneBuilder$DSTZone = this.iTailZone;
        if (dateTimeZoneBuilder$DSTZone != null) {
            dateTimeZoneBuilder$DSTZone.writeTo(dataOutput);
        }
    }
}
