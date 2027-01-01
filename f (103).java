package com.google.protobuf;

import defpackage.fy;
import defpackage.o69;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static int a(byte[] bArr, int i2, fy fyVar) {
        int iR = r(bArr, i2, fyVar);
        int i3 = fyVar.a;
        if (i3 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i3 > bArr.length - iR) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i3 == 0) {
            fyVar.c = ByteString.EMPTY;
            return iR;
        }
        fyVar.c = ByteString.copyFrom(bArr, iR, i3);
        return iR + i3;
    }

    public static int b(int i2, byte[] bArr) {
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public static long c(int i2, byte[] bArr) {
        return ((((long) bArr[i2 + 7]) & 255) << 56) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
    }

    public static int d(o69 o69Var, byte[] bArr, int i2, int i3, int i4, fy fyVar) {
        Object objC = o69Var.c();
        int iU = u(objC, o69Var, bArr, i2, i3, i4, fyVar);
        o69Var.b(objC);
        fyVar.c = objC;
        return iU;
    }

    public static int e(o69 o69Var, byte[] bArr, int i2, int i3, fy fyVar) {
        Object objC = o69Var.c();
        int iV = v(objC, o69Var, bArr, i2, i3, fyVar);
        o69Var.b(objC);
        fyVar.c = objC;
        return iV;
    }

    public static int f(o69 o69Var, int i2, byte[] bArr, int i3, int i4, Internal.ProtobufList protobufList, fy fyVar) {
        int iE = e(o69Var, bArr, i3, i4, fyVar);
        protobufList.add(fyVar.c);
        while (iE < i4) {
            int iR = r(bArr, iE, fyVar);
            if (i2 != fyVar.a) {
                break;
            }
            iE = e(o69Var, bArr, iR, i4, fyVar);
            protobufList.add(fyVar.c);
        }
        return iE;
    }

    public static int g(byte[] bArr, int i2, Internal.ProtobufList protobufList, fy fyVar) {
        h hVar = (h) protobufList;
        int iR = r(bArr, i2, fyVar);
        int i3 = fyVar.a + iR;
        while (iR < i3) {
            iR = t(bArr, iR, fyVar);
            hVar.addBoolean(fyVar.b != 0);
        }
        if (iR == i3) {
            return iR;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int h(byte[] bArr, int i2, Internal.ProtobufList protobufList, fy fyVar) {
        a0 a0Var = (a0) protobufList;
        int iR = r(bArr, i2, fyVar);
        int i3 = fyVar.a + iR;
        while (iR < i3) {
            a0Var.addDouble(Double.longBitsToDouble(c(iR, bArr)));
            iR += 8;
        }
        if (iR == i3) {
            return iR;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int i(byte[] bArr, int i2, Internal.ProtobufList protobufList, fy fyVar) {
        y0 y0Var = (y0) protobufList;
        int iR = r(bArr, i2, fyVar);
        int i3 = fyVar.a + iR;
        while (iR < i3) {
            y0Var.addInt(b(iR, bArr));
            iR += 4;
        }
        if (iR == i3) {
            return iR;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int j(byte[] bArr, int i2, Internal.ProtobufList protobufList, fy fyVar) {
        h1 h1Var = (h1) protobufList;
        int iR = r(bArr, i2, fyVar);
        int i3 = fyVar.a + iR;
        while (iR < i3) {
            h1Var.addLong(c(iR, bArr));
            iR += 8;
        }
        if (iR == i3) {
            return iR;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int k(byte[] bArr, int i2, Internal.ProtobufList protobufList, fy fyVar) {
        s0 s0Var = (s0) protobufList;
        int iR = r(bArr, i2, fyVar);
        int i3 = fyVar.a + iR;
        while (iR < i3) {
            s0Var.addFloat(Float.intBitsToFloat(b(iR, bArr)));
            iR += 4;
        }
        if (iR == i3) {
            return iR;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int l(byte[] bArr, int i2, Internal.ProtobufList protobufList, fy fyVar) {
        y0 y0Var = (y0) protobufList;
        int iR = r(bArr, i2, fyVar);
        int i3 = fyVar.a + iR;
        while (iR < i3) {
            iR = r(bArr, iR, fyVar);
            y0Var.addInt(CodedInputStream.decodeZigZag32(fyVar.a));
        }
        if (iR == i3) {
            return iR;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int m(byte[] bArr, int i2, Internal.ProtobufList protobufList, fy fyVar) {
        h1 h1Var = (h1) protobufList;
        int iR = r(bArr, i2, fyVar);
        int i3 = fyVar.a + iR;
        while (iR < i3) {
            iR = t(bArr, iR, fyVar);
            h1Var.addLong(CodedInputStream.decodeZigZag64(fyVar.b));
        }
        if (iR == i3) {
            return iR;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int n(byte[] bArr, int i2, Internal.ProtobufList protobufList, fy fyVar) {
        y0 y0Var = (y0) protobufList;
        int iR = r(bArr, i2, fyVar);
        int i3 = fyVar.a + iR;
        while (iR < i3) {
            iR = r(bArr, iR, fyVar);
            y0Var.addInt(fyVar.a);
        }
        if (iR == i3) {
            return iR;
        }
        throw InvalidProtocolBufferException.truncatedMessage();
    }

    public static int o(byte[] bArr, int i2, fy fyVar) {
        int iR = r(bArr, i2, fyVar);
        int i3 = fyVar.a;
        if (i3 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        if (i3 == 0) {
            fyVar.c = "";
            return iR;
        }
        fyVar.c = new String(bArr, iR, i3, Internal.UTF_8);
        return iR + i3;
    }

    public static int p(int i2, byte[] bArr, int i3, int i4, UnknownFieldSetLite unknownFieldSetLite, fy fyVar) {
        if (WireFormat.getTagFieldNumber(i2) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int tagWireType = WireFormat.getTagWireType(i2);
        if (tagWireType == 0) {
            int iT = t(bArr, i3, fyVar);
            unknownFieldSetLite.storeField(i2, Long.valueOf(fyVar.b));
            return iT;
        }
        if (tagWireType == 1) {
            unknownFieldSetLite.storeField(i2, Long.valueOf(c(i3, bArr)));
            return i3 + 8;
        }
        if (tagWireType == 2) {
            int iR = r(bArr, i3, fyVar);
            int i5 = fyVar.a;
            if (i5 < 0) {
                throw InvalidProtocolBufferException.negativeSize();
            }
            if (i5 > bArr.length - iR) {
                throw InvalidProtocolBufferException.truncatedMessage();
            }
            if (i5 == 0) {
                unknownFieldSetLite.storeField(i2, ByteString.EMPTY);
            } else {
                unknownFieldSetLite.storeField(i2, ByteString.copyFrom(bArr, iR, i5));
            }
            return iR + i5;
        }
        if (tagWireType != 3) {
            if (tagWireType != 5) {
                throw InvalidProtocolBufferException.invalidTag();
            }
            unknownFieldSetLite.storeField(i2, Integer.valueOf(b(i3, bArr)));
            return i3 + 4;
        }
        UnknownFieldSetLite unknownFieldSetLiteNewInstance = UnknownFieldSetLite.newInstance();
        int i6 = (i2 & (-8)) | 4;
        int i7 = fyVar.e + 1;
        fyVar.e = i7;
        if (i7 >= 100) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int i8 = 0;
        while (i3 < i4) {
            int iR2 = r(bArr, i3, fyVar);
            i8 = fyVar.a;
            if (i8 == i6) {
                i3 = iR2;
                break;
            }
            i3 = p(i8, bArr, iR2, i4, unknownFieldSetLiteNewInstance, fyVar);
        }
        fyVar.e--;
        if (i3 > i4 || i8 != i6) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        unknownFieldSetLite.storeField(i2, unknownFieldSetLiteNewInstance);
        return i3;
    }

    public static int q(int i2, byte[] bArr, int i3, fy fyVar) {
        int i4 = i2 & 127;
        int i5 = i3 + 1;
        byte b = bArr[i3];
        if (b >= 0) {
            fyVar.a = i4 | (b << 7);
            return i5;
        }
        int i6 = i4 | ((b & 127) << 7);
        int i7 = i3 + 2;
        byte b2 = bArr[i5];
        if (b2 >= 0) {
            fyVar.a = i6 | (b2 << 14);
            return i7;
        }
        int i8 = i6 | ((b2 & 127) << 14);
        int i9 = i3 + 3;
        byte b3 = bArr[i7];
        if (b3 >= 0) {
            fyVar.a = i8 | (b3 << 21);
            return i9;
        }
        int i10 = i8 | ((b3 & 127) << 21);
        int i11 = i3 + 4;
        byte b4 = bArr[i9];
        if (b4 >= 0) {
            fyVar.a = i10 | (b4 << 28);
            return i11;
        }
        int i12 = i10 | ((b4 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                fyVar.a = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static int r(byte[] bArr, int i2, fy fyVar) {
        int i3 = i2 + 1;
        byte b = bArr[i2];
        if (b < 0) {
            return q(b, bArr, i3, fyVar);
        }
        fyVar.a = b;
        return i3;
    }

    public static int s(int i2, byte[] bArr, int i3, int i4, Internal.ProtobufList protobufList, fy fyVar) {
        y0 y0Var = (y0) protobufList;
        int iR = r(bArr, i3, fyVar);
        y0Var.addInt(fyVar.a);
        while (iR < i4) {
            int iR2 = r(bArr, iR, fyVar);
            if (i2 != fyVar.a) {
                break;
            }
            iR = r(bArr, iR2, fyVar);
            y0Var.addInt(fyVar.a);
        }
        return iR;
    }

    public static int t(byte[] bArr, int i2, fy fyVar) {
        int i3 = i2 + 1;
        long j = bArr[i2];
        if (j >= 0) {
            fyVar.b = j;
            return i3;
        }
        int i4 = i2 + 2;
        byte b = bArr[i3];
        long j2 = (j & 127) | (((long) (b & 127)) << 7);
        int i5 = 7;
        while (b < 0) {
            int i6 = i4 + 1;
            byte b2 = bArr[i4];
            i5 += 7;
            j2 |= ((long) (b2 & 127)) << i5;
            b = b2;
            i4 = i6;
        }
        fyVar.b = j2;
        return i4;
    }

    public static int u(Object obj, o69 o69Var, byte[] bArr, int i2, int i3, int i4, fy fyVar) {
        m1 m1Var = (m1) o69Var;
        int i5 = fyVar.e + 1;
        fyVar.e = i5;
        if (i5 >= 100) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int iH = m1Var.H(obj, bArr, i2, i3, i4, fyVar);
        fyVar.e--;
        fyVar.c = obj;
        return iH;
    }

    public static int v(Object obj, o69 o69Var, byte[] bArr, int i2, int i3, fy fyVar) {
        int iQ = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iQ = q(i4, bArr, iQ, fyVar);
            i4 = fyVar.a;
        }
        int i5 = iQ;
        if (i4 < 0 || i4 > i3 - i5) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i6 = fyVar.e + 1;
        fyVar.e = i6;
        if (i6 >= 100) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
        int i7 = i5 + i4;
        o69Var.j(obj, bArr, i5, i7, fyVar);
        fyVar.e--;
        fyVar.c = obj;
        return i7;
    }

    public static int w(int i2, byte[] bArr, int i3, int i4, fy fyVar) {
        if (WireFormat.getTagFieldNumber(i2) == 0) {
            throw InvalidProtocolBufferException.invalidTag();
        }
        int tagWireType = WireFormat.getTagWireType(i2);
        if (tagWireType == 0) {
            return t(bArr, i3, fyVar);
        }
        if (tagWireType == 1) {
            return i3 + 8;
        }
        if (tagWireType == 2) {
            return r(bArr, i3, fyVar) + fyVar.a;
        }
        if (tagWireType != 3) {
            if (tagWireType == 5) {
                return i3 + 4;
            }
            throw InvalidProtocolBufferException.invalidTag();
        }
        int i5 = (i2 & (-8)) | 4;
        int i6 = 0;
        while (i3 < i4) {
            i3 = r(bArr, i3, fyVar);
            i6 = fyVar.a;
            if (i6 == i5) {
                break;
            }
            i3 = w(i6, bArr, i3, i4, fyVar);
        }
        if (i3 > i4 || i6 != i5) {
            throw InvalidProtocolBufferException.parseFailure();
        }
        return i3;
    }
}
