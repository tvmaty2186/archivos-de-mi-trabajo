package defpackage;

import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.WireFormat$FieldType;
import androidx.datastore.preferences.protobuf.l;
import androidx.datastore.preferences.protobuf.n;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class w56 {
    public final jw a;

    public w56(WireFormat$FieldType wireFormat$FieldType, WireFormat$FieldType wireFormat$FieldType2, q58 q58Var) {
        this.a = new jw(wireFormat$FieldType, 7, wireFormat$FieldType2, q58Var);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x010d  */
    /* JADX WARN: Code duplicated, block: B:44:0x0118  */
    /* JADX WARN: Code duplicated, block: B:46:0x011c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0120  */
    /* JADX WARN: Code duplicated, block: B:49:0x012d  */
    /* JADX WARN: Code duplicated, block: B:50:0x013a  */
    /* JADX WARN: Code duplicated, block: B:51:0x0146  */
    /* JADX WARN: Code duplicated, block: B:52:0x0152  */
    /* JADX WARN: Code duplicated, block: B:54:0x015a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0162  */
    /* JADX WARN: Code duplicated, block: B:57:0x016e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0172  */
    /* JADX WARN: Code duplicated, block: B:61:0x0180  */
    /* JADX WARN: Code duplicated, block: B:62:0x0188  */
    /* JADX WARN: Code duplicated, block: B:64:0x018c  */
    /* JADX WARN: Code duplicated, block: B:65:0x0197  */
    /* JADX WARN: Code duplicated, block: B:66:0x019e  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:68:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:71:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:73:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e8  */
    /* JADX WARN: Code duplicated, block: B:75:0x01ef  */
    public static int a(jw jwVar, Object obj, Object obj2) {
        int i2;
        int iA;
        int iH;
        int i3;
        WireFormat$FieldType wireFormat$FieldType;
        int iG;
        int iA2;
        int iH2;
        WireFormat$FieldType wireFormat$FieldType2 = (WireFormat$FieldType) jwVar.b;
        int i4 = cl3.c;
        int i5 = 1;
        int iG2 = l.g(1);
        WireFormat$FieldType wireFormat$FieldType3 = WireFormat$FieldType.GROUP;
        if (wireFormat$FieldType2 == wireFormat$FieldType3) {
            iG2 *= 2;
        }
        int[] iArr = bl3.b;
        switch (iArr[wireFormat$FieldType2.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                i2 = 8;
                i3 = i2 + iG2;
                wireFormat$FieldType = (WireFormat$FieldType) jwVar.c;
                iG = l.g(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iG *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 3:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 4:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 5:
                        i5 = l.i(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i5 + iG + i3;
                    case 9:
                        i5 = ((n) ((gj6) obj2)).a(null);
                        return i5 + iG + i3;
                    case 10:
                        iA2 = ((n) ((gj6) obj2)).a(null);
                        iH2 = l.h(iA2);
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                            i5 = iH2 + iA2;
                        } else {
                            i5 = l.f((String) obj2);
                        }
                        return i5 + iG + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            iH2 = l.h(iA2);
                        }
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 13:
                        i5 = l.h(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 16:
                        i5 = l.d(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 17:
                        i5 = l.e(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 18:
                        if (obj2 instanceof v35) {
                            i5 = l.i(((v35) obj2).getNumber());
                        } else {
                            i5 = l.i(((Integer) obj2).intValue());
                        }
                        return i5 + iG + i3;
                    default:
                        my5.h("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 2:
                ((Float) obj).getClass();
                i2 = 4;
                i3 = i2 + iG2;
                wireFormat$FieldType = (WireFormat$FieldType) jwVar.c;
                iG = l.g(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iG *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 3:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 4:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 5:
                        i5 = l.i(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i5 + iG + i3;
                    case 9:
                        i5 = ((n) ((gj6) obj2)).a(null);
                        return i5 + iG + i3;
                    case 10:
                        iA2 = ((n) ((gj6) obj2)).a(null);
                        iH2 = l.h(iA2);
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                            i5 = iH2 + iA2;
                        } else {
                            i5 = l.f((String) obj2);
                        }
                        return i5 + iG + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            iH2 = l.h(iA2);
                        }
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 13:
                        i5 = l.h(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 16:
                        i5 = l.d(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 17:
                        i5 = l.e(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 18:
                        if (obj2 instanceof v35) {
                            i5 = l.i(((v35) obj2).getNumber());
                        } else {
                            i5 = l.i(((Integer) obj2).intValue());
                        }
                        return i5 + iG + i3;
                    default:
                        my5.h("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 3:
                i2 = l.i(((Long) obj).longValue());
                i3 = i2 + iG2;
                wireFormat$FieldType = (WireFormat$FieldType) jwVar.c;
                iG = l.g(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iG *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 3:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 4:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 5:
                        i5 = l.i(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i5 + iG + i3;
                    case 9:
                        i5 = ((n) ((gj6) obj2)).a(null);
                        return i5 + iG + i3;
                    case 10:
                        iA2 = ((n) ((gj6) obj2)).a(null);
                        iH2 = l.h(iA2);
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                            i5 = iH2 + iA2;
                        } else {
                            i5 = l.f((String) obj2);
                        }
                        return i5 + iG + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            iH2 = l.h(iA2);
                        }
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 13:
                        i5 = l.h(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 16:
                        i5 = l.d(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 17:
                        i5 = l.e(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 18:
                        if (obj2 instanceof v35) {
                            i5 = l.i(((v35) obj2).getNumber());
                        } else {
                            i5 = l.i(((Integer) obj2).intValue());
                        }
                        return i5 + iG + i3;
                    default:
                        my5.h("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 4:
                i2 = l.i(((Long) obj).longValue());
                i3 = i2 + iG2;
                wireFormat$FieldType = (WireFormat$FieldType) jwVar.c;
                iG = l.g(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iG *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 3:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 4:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 5:
                        i5 = l.i(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i5 + iG + i3;
                    case 9:
                        i5 = ((n) ((gj6) obj2)).a(null);
                        return i5 + iG + i3;
                    case 10:
                        iA2 = ((n) ((gj6) obj2)).a(null);
                        iH2 = l.h(iA2);
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                            i5 = iH2 + iA2;
                        } else {
                            i5 = l.f((String) obj2);
                        }
                        return i5 + iG + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            iH2 = l.h(iA2);
                        }
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 13:
                        i5 = l.h(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 16:
                        i5 = l.d(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 17:
                        i5 = l.e(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 18:
                        if (obj2 instanceof v35) {
                            i5 = l.i(((v35) obj2).getNumber());
                        } else {
                            i5 = l.i(((Integer) obj2).intValue());
                        }
                        return i5 + iG + i3;
                    default:
                        my5.h("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 5:
                i2 = l.i(((Integer) obj).intValue());
                i3 = i2 + iG2;
                wireFormat$FieldType = (WireFormat$FieldType) jwVar.c;
                iG = l.g(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iG *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 3:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 4:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 5:
                        i5 = l.i(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i5 + iG + i3;
                    case 9:
                        i5 = ((n) ((gj6) obj2)).a(null);
                        return i5 + iG + i3;
                    case 10:
                        iA2 = ((n) ((gj6) obj2)).a(null);
                        iH2 = l.h(iA2);
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                            i5 = iH2 + iA2;
                        } else {
                            i5 = l.f((String) obj2);
                        }
                        return i5 + iG + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            iH2 = l.h(iA2);
                        }
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 13:
                        i5 = l.h(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 16:
                        i5 = l.d(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 17:
                        i5 = l.e(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 18:
                        if (obj2 instanceof v35) {
                            i5 = l.i(((v35) obj2).getNumber());
                        } else {
                            i5 = l.i(((Integer) obj2).intValue());
                        }
                        return i5 + iG + i3;
                    default:
                        my5.h("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 6:
                ((Long) obj).getClass();
                i2 = 8;
                i3 = i2 + iG2;
                wireFormat$FieldType = (WireFormat$FieldType) jwVar.c;
                iG = l.g(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iG *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 3:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 4:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 5:
                        i5 = l.i(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i5 + iG + i3;
                    case 9:
                        i5 = ((n) ((gj6) obj2)).a(null);
                        return i5 + iG + i3;
                    case 10:
                        iA2 = ((n) ((gj6) obj2)).a(null);
                        iH2 = l.h(iA2);
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                            i5 = iH2 + iA2;
                        } else {
                            i5 = l.f((String) obj2);
                        }
                        return i5 + iG + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            iH2 = l.h(iA2);
                        }
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 13:
                        i5 = l.h(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 16:
                        i5 = l.d(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 17:
                        i5 = l.e(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 18:
                        if (obj2 instanceof v35) {
                            i5 = l.i(((v35) obj2).getNumber());
                        } else {
                            i5 = l.i(((Integer) obj2).intValue());
                        }
                        return i5 + iG + i3;
                    default:
                        my5.h("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 7:
                ((Integer) obj).getClass();
                i2 = 4;
                i3 = i2 + iG2;
                wireFormat$FieldType = (WireFormat$FieldType) jwVar.c;
                iG = l.g(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iG *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 3:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 4:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 5:
                        i5 = l.i(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i5 + iG + i3;
                    case 9:
                        i5 = ((n) ((gj6) obj2)).a(null);
                        return i5 + iG + i3;
                    case 10:
                        iA2 = ((n) ((gj6) obj2)).a(null);
                        iH2 = l.h(iA2);
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                            i5 = iH2 + iA2;
                        } else {
                            i5 = l.f((String) obj2);
                        }
                        return i5 + iG + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            iH2 = l.h(iA2);
                        }
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 13:
                        i5 = l.h(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 16:
                        i5 = l.d(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 17:
                        i5 = l.e(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 18:
                        if (obj2 instanceof v35) {
                            i5 = l.i(((v35) obj2).getNumber());
                        } else {
                            i5 = l.i(((Integer) obj2).intValue());
                        }
                        return i5 + iG + i3;
                    default:
                        my5.h("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 8:
                ((Boolean) obj).getClass();
                i2 = 1;
                i3 = i2 + iG2;
                wireFormat$FieldType = (WireFormat$FieldType) jwVar.c;
                iG = l.g(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iG *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 3:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 4:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 5:
                        i5 = l.i(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i5 + iG + i3;
                    case 9:
                        i5 = ((n) ((gj6) obj2)).a(null);
                        return i5 + iG + i3;
                    case 10:
                        iA2 = ((n) ((gj6) obj2)).a(null);
                        iH2 = l.h(iA2);
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                            i5 = iH2 + iA2;
                        } else {
                            i5 = l.f((String) obj2);
                        }
                        return i5 + iG + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            iH2 = l.h(iA2);
                        }
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 13:
                        i5 = l.h(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 16:
                        i5 = l.d(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 17:
                        i5 = l.e(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 18:
                        if (obj2 instanceof v35) {
                            i5 = l.i(((v35) obj2).getNumber());
                        } else {
                            i5 = l.i(((Integer) obj2).intValue());
                        }
                        return i5 + iG + i3;
                    default:
                        my5.h("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 9:
                i2 = ((n) ((gj6) obj)).a(null);
                i3 = i2 + iG2;
                wireFormat$FieldType = (WireFormat$FieldType) jwVar.c;
                iG = l.g(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iG *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 3:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 4:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 5:
                        i5 = l.i(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i5 + iG + i3;
                    case 9:
                        i5 = ((n) ((gj6) obj2)).a(null);
                        return i5 + iG + i3;
                    case 10:
                        iA2 = ((n) ((gj6) obj2)).a(null);
                        iH2 = l.h(iA2);
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                            i5 = iH2 + iA2;
                        } else {
                            i5 = l.f((String) obj2);
                        }
                        return i5 + iG + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            iH2 = l.h(iA2);
                        }
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 13:
                        i5 = l.h(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 16:
                        i5 = l.d(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 17:
                        i5 = l.e(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 18:
                        if (obj2 instanceof v35) {
                            i5 = l.i(((v35) obj2).getNumber());
                        } else {
                            i5 = l.i(((Integer) obj2).intValue());
                        }
                        return i5 + iG + i3;
                    default:
                        my5.h("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 10:
                iA = ((n) ((gj6) obj)).a(null);
                iH = l.h(iA);
                i2 = iA + iH;
                i3 = i2 + iG2;
                wireFormat$FieldType = (WireFormat$FieldType) jwVar.c;
                iG = l.g(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iG *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 3:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 4:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 5:
                        i5 = l.i(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i5 + iG + i3;
                    case 9:
                        i5 = ((n) ((gj6) obj2)).a(null);
                        return i5 + iG + i3;
                    case 10:
                        iA2 = ((n) ((gj6) obj2)).a(null);
                        iH2 = l.h(iA2);
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                            i5 = iH2 + iA2;
                        } else {
                            i5 = l.f((String) obj2);
                        }
                        return i5 + iG + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            iH2 = l.h(iA2);
                        }
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 13:
                        i5 = l.h(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 16:
                        i5 = l.d(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 17:
                        i5 = l.e(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 18:
                        if (obj2 instanceof v35) {
                            i5 = l.i(((v35) obj2).getNumber());
                        } else {
                            i5 = l.i(((Integer) obj2).intValue());
                        }
                        return i5 + iG + i3;
                    default:
                        my5.h("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 11:
                if (obj instanceof ByteString) {
                    iA = ((ByteString) obj).size();
                    iH = l.h(iA);
                    i2 = iA + iH;
                } else {
                    i2 = l.f((String) obj);
                }
                i3 = i2 + iG2;
                wireFormat$FieldType = (WireFormat$FieldType) jwVar.c;
                iG = l.g(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iG *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 3:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 4:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 5:
                        i5 = l.i(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i5 + iG + i3;
                    case 9:
                        i5 = ((n) ((gj6) obj2)).a(null);
                        return i5 + iG + i3;
                    case 10:
                        iA2 = ((n) ((gj6) obj2)).a(null);
                        iH2 = l.h(iA2);
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                            i5 = iH2 + iA2;
                        } else {
                            i5 = l.f((String) obj2);
                        }
                        return i5 + iG + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            iH2 = l.h(iA2);
                        }
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 13:
                        i5 = l.h(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 16:
                        i5 = l.d(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 17:
                        i5 = l.e(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 18:
                        if (obj2 instanceof v35) {
                            i5 = l.i(((v35) obj2).getNumber());
                        } else {
                            i5 = l.i(((Integer) obj2).intValue());
                        }
                        return i5 + iG + i3;
                    default:
                        my5.h("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 12:
                if (obj instanceof ByteString) {
                    iA = ((ByteString) obj).size();
                    iH = l.h(iA);
                } else {
                    iA = ((byte[]) obj).length;
                    iH = l.h(iA);
                }
                i2 = iA + iH;
                i3 = i2 + iG2;
                wireFormat$FieldType = (WireFormat$FieldType) jwVar.c;
                iG = l.g(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iG *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 3:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 4:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 5:
                        i5 = l.i(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i5 + iG + i3;
                    case 9:
                        i5 = ((n) ((gj6) obj2)).a(null);
                        return i5 + iG + i3;
                    case 10:
                        iA2 = ((n) ((gj6) obj2)).a(null);
                        iH2 = l.h(iA2);
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                            i5 = iH2 + iA2;
                        } else {
                            i5 = l.f((String) obj2);
                        }
                        return i5 + iG + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            iH2 = l.h(iA2);
                        }
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 13:
                        i5 = l.h(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 16:
                        i5 = l.d(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 17:
                        i5 = l.e(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 18:
                        if (obj2 instanceof v35) {
                            i5 = l.i(((v35) obj2).getNumber());
                        } else {
                            i5 = l.i(((Integer) obj2).intValue());
                        }
                        return i5 + iG + i3;
                    default:
                        my5.h("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 13:
                i2 = l.h(((Integer) obj).intValue());
                i3 = i2 + iG2;
                wireFormat$FieldType = (WireFormat$FieldType) jwVar.c;
                iG = l.g(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iG *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 3:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 4:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 5:
                        i5 = l.i(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i5 + iG + i3;
                    case 9:
                        i5 = ((n) ((gj6) obj2)).a(null);
                        return i5 + iG + i3;
                    case 10:
                        iA2 = ((n) ((gj6) obj2)).a(null);
                        iH2 = l.h(iA2);
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                            i5 = iH2 + iA2;
                        } else {
                            i5 = l.f((String) obj2);
                        }
                        return i5 + iG + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            iH2 = l.h(iA2);
                        }
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 13:
                        i5 = l.h(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 16:
                        i5 = l.d(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 17:
                        i5 = l.e(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 18:
                        if (obj2 instanceof v35) {
                            i5 = l.i(((v35) obj2).getNumber());
                        } else {
                            i5 = l.i(((Integer) obj2).intValue());
                        }
                        return i5 + iG + i3;
                    default:
                        my5.h("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 14:
                ((Integer) obj).getClass();
                i2 = 4;
                i3 = i2 + iG2;
                wireFormat$FieldType = (WireFormat$FieldType) jwVar.c;
                iG = l.g(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iG *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 3:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 4:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 5:
                        i5 = l.i(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i5 + iG + i3;
                    case 9:
                        i5 = ((n) ((gj6) obj2)).a(null);
                        return i5 + iG + i3;
                    case 10:
                        iA2 = ((n) ((gj6) obj2)).a(null);
                        iH2 = l.h(iA2);
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                            i5 = iH2 + iA2;
                        } else {
                            i5 = l.f((String) obj2);
                        }
                        return i5 + iG + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            iH2 = l.h(iA2);
                        }
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 13:
                        i5 = l.h(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 16:
                        i5 = l.d(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 17:
                        i5 = l.e(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 18:
                        if (obj2 instanceof v35) {
                            i5 = l.i(((v35) obj2).getNumber());
                        } else {
                            i5 = l.i(((Integer) obj2).intValue());
                        }
                        return i5 + iG + i3;
                    default:
                        my5.h("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 15:
                ((Long) obj).getClass();
                i2 = 8;
                i3 = i2 + iG2;
                wireFormat$FieldType = (WireFormat$FieldType) jwVar.c;
                iG = l.g(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iG *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 3:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 4:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 5:
                        i5 = l.i(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i5 + iG + i3;
                    case 9:
                        i5 = ((n) ((gj6) obj2)).a(null);
                        return i5 + iG + i3;
                    case 10:
                        iA2 = ((n) ((gj6) obj2)).a(null);
                        iH2 = l.h(iA2);
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                            i5 = iH2 + iA2;
                        } else {
                            i5 = l.f((String) obj2);
                        }
                        return i5 + iG + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            iH2 = l.h(iA2);
                        }
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 13:
                        i5 = l.h(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 16:
                        i5 = l.d(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 17:
                        i5 = l.e(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 18:
                        if (obj2 instanceof v35) {
                            i5 = l.i(((v35) obj2).getNumber());
                        } else {
                            i5 = l.i(((Integer) obj2).intValue());
                        }
                        return i5 + iG + i3;
                    default:
                        my5.h("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 16:
                i2 = l.d(((Integer) obj).intValue());
                i3 = i2 + iG2;
                wireFormat$FieldType = (WireFormat$FieldType) jwVar.c;
                iG = l.g(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iG *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 3:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 4:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 5:
                        i5 = l.i(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i5 + iG + i3;
                    case 9:
                        i5 = ((n) ((gj6) obj2)).a(null);
                        return i5 + iG + i3;
                    case 10:
                        iA2 = ((n) ((gj6) obj2)).a(null);
                        iH2 = l.h(iA2);
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                            i5 = iH2 + iA2;
                        } else {
                            i5 = l.f((String) obj2);
                        }
                        return i5 + iG + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            iH2 = l.h(iA2);
                        }
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 13:
                        i5 = l.h(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 16:
                        i5 = l.d(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 17:
                        i5 = l.e(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 18:
                        if (obj2 instanceof v35) {
                            i5 = l.i(((v35) obj2).getNumber());
                        } else {
                            i5 = l.i(((Integer) obj2).intValue());
                        }
                        return i5 + iG + i3;
                    default:
                        my5.h("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 17:
                i2 = l.e(((Long) obj).longValue());
                i3 = i2 + iG2;
                wireFormat$FieldType = (WireFormat$FieldType) jwVar.c;
                iG = l.g(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iG *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 3:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 4:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 5:
                        i5 = l.i(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i5 + iG + i3;
                    case 9:
                        i5 = ((n) ((gj6) obj2)).a(null);
                        return i5 + iG + i3;
                    case 10:
                        iA2 = ((n) ((gj6) obj2)).a(null);
                        iH2 = l.h(iA2);
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                            i5 = iH2 + iA2;
                        } else {
                            i5 = l.f((String) obj2);
                        }
                        return i5 + iG + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            iH2 = l.h(iA2);
                        }
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 13:
                        i5 = l.h(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 16:
                        i5 = l.d(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 17:
                        i5 = l.e(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 18:
                        if (obj2 instanceof v35) {
                            i5 = l.i(((v35) obj2).getNumber());
                        } else {
                            i5 = l.i(((Integer) obj2).intValue());
                        }
                        return i5 + iG + i3;
                    default:
                        my5.h("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 18:
                i2 = obj instanceof v35 ? l.i(((v35) obj).getNumber()) : l.i(((Integer) obj).intValue());
                i3 = i2 + iG2;
                wireFormat$FieldType = (WireFormat$FieldType) jwVar.c;
                iG = l.g(2);
                if (wireFormat$FieldType == wireFormat$FieldType3) {
                    iG *= 2;
                }
                switch (iArr[wireFormat$FieldType.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 2:
                        ((Float) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 3:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 4:
                        i5 = l.i(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 5:
                        i5 = l.i(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 6:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 7:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return i5 + iG + i3;
                    case 9:
                        i5 = ((n) ((gj6) obj2)).a(null);
                        return i5 + iG + i3;
                    case 10:
                        iA2 = ((n) ((gj6) obj2)).a(null);
                        iH2 = l.h(iA2);
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 11:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                            i5 = iH2 + iA2;
                        } else {
                            i5 = l.f((String) obj2);
                        }
                        return i5 + iG + i3;
                    case 12:
                        if (obj2 instanceof ByteString) {
                            iA2 = ((ByteString) obj2).size();
                            iH2 = l.h(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            iH2 = l.h(iA2);
                        }
                        i5 = iH2 + iA2;
                        return i5 + iG + i3;
                    case 13:
                        i5 = l.h(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 14:
                        ((Integer) obj2).getClass();
                        i5 = 4;
                        return i5 + iG + i3;
                    case 15:
                        ((Long) obj2).getClass();
                        i5 = 8;
                        return i5 + iG + i3;
                    case 16:
                        i5 = l.d(((Integer) obj2).intValue());
                        return i5 + iG + i3;
                    case 17:
                        i5 = l.e(((Long) obj2).longValue());
                        return i5 + iG + i3;
                    case 18:
                        if (obj2 instanceof v35) {
                            i5 = l.i(((v35) obj2).getNumber());
                        } else {
                            i5 = l.i(((Integer) obj2).intValue());
                        }
                        return i5 + iG + i3;
                    default:
                        my5.h("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            default:
                my5.h("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
    }
}
