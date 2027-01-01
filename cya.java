package defpackage;

import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.m2;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class cya extends m2 {
    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
    
        if (r14[r12] > (-65)) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0047, code lost:
    
        if (r14[r12] > (-65)) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0082, code lost:
    
        if (r14[r12] > (-65)) goto L50;
     */
    @Override // com.google.protobuf.m2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int e(int r11, int r12, int r13, byte[] r14) {
        /*
            Method dump skipped, instruction units count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cya.e(int, int, int, byte[]):int");
    }

    @Override // com.google.protobuf.m2
    public final int g(int i2, int i3, int i4, ByteBuffer byteBuffer) {
        return m2.f(i2, i3, i4, byteBuffer);
    }

    public final String h(int i2, int i3, byte[] bArr) throws InvalidProtocolBufferException {
        if ((i2 | i3 | ((bArr.length - i2) - i3)) < 0) {
            gha.o("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i2), Integer.valueOf(i3)});
            return null;
        }
        int i4 = i2 + i3;
        char[] cArr = new char[i3];
        int i5 = 0;
        while (i2 < i4) {
            byte b = bArr[i2];
            if (b < 0) {
                break;
            }
            i2++;
            cArr[i5] = (char) b;
            i5++;
        }
        int i6 = i5;
        while (i2 < i4) {
            int i7 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                int i8 = i6 + 1;
                cArr[i6] = (char) b2;
                int i9 = i7;
                while (i9 < i4) {
                    byte b3 = bArr[i9];
                    if (b3 < 0) {
                        break;
                    }
                    i9++;
                    cArr[i8] = (char) b3;
                    i8++;
                }
                i6 = i8;
                i2 = i9;
            } else if (b2 < -32) {
                if (i7 >= i4) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                i2 += 2;
                abc.f(b2, bArr[i7], cArr, i6);
                i6++;
            } else if (b2 < -16) {
                if (i7 >= i4 - 1) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                int i10 = i2 + 2;
                i2 += 3;
                abc.g(b2, bArr[i7], bArr[i10], cArr, i6);
                i6++;
            } else {
                if (i7 >= i4 - 2) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                byte b4 = bArr[i7];
                int i11 = i2 + 3;
                byte b5 = bArr[i2 + 2];
                i2 += 4;
                abc.e(b2, b4, b5, bArr[i11], cArr, i6);
                i6 += 2;
            }
        }
        return new String(cArr, 0, i6);
    }
}
