package com.google.protobuf;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import defpackage.abc;
import defpackage.cya;
import defpackage.gha;
import defpackage.hw6;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class m2 {
    public static String a(ByteBuffer byteBuffer, int i2, int i3) throws InvalidProtocolBufferException {
        if ((i2 | i3 | ((byteBuffer.limit() - i2) - i3)) < 0) {
            gha.o("buffer limit=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(byteBuffer.limit()), Integer.valueOf(i2), Integer.valueOf(i3)});
            return null;
        }
        int i4 = i2 + i3;
        char[] cArr = new char[i3];
        int i5 = 0;
        while (i2 < i4) {
            byte b = byteBuffer.get(i2);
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
            byte b2 = byteBuffer.get(i2);
            if (b2 >= 0) {
                int i8 = i6 + 1;
                cArr[i6] = (char) b2;
                int i9 = i7;
                while (i9 < i4) {
                    byte b3 = byteBuffer.get(i9);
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
                abc.f(b2, byteBuffer.get(i7), cArr, i6);
                i6++;
            } else if (b2 < -16) {
                if (i7 >= i4 - 1) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                int i10 = i2 + 2;
                i2 += 3;
                abc.g(b2, byteBuffer.get(i7), byteBuffer.get(i10), cArr, i6);
                i6++;
            } else {
                if (i7 >= i4 - 2) {
                    throw InvalidProtocolBufferException.invalidUtf8();
                }
                byte b4 = byteBuffer.get(i7);
                int i11 = i2 + 3;
                byte b5 = byteBuffer.get(i2 + 2);
                i2 += 4;
                abc.e(b2, b4, b5, byteBuffer.get(i11), cArr, i6);
                i6 += 2;
            }
        }
        return new String(cArr, 0, i6);
    }

    public static void b(CharSequence charSequence, ByteBuffer byteBuffer) {
        int length = charSequence.length();
        int iPosition = byteBuffer.position();
        int i2 = 0;
        while (i2 < length) {
            try {
                char cCharAt = charSequence.charAt(i2);
                if (cCharAt >= 128) {
                    break;
                }
                byteBuffer.put(iPosition + i2, (byte) cCharAt);
                i2++;
            } catch (IndexOutOfBoundsException unused) {
            }
        }
        if (i2 == length) {
            hw6.i0(iPosition + i2, byteBuffer);
            return;
        }
        iPosition += i2;
        while (i2 < length) {
            char cCharAt2 = charSequence.charAt(i2);
            if (cCharAt2 < 128) {
                byteBuffer.put(iPosition, (byte) cCharAt2);
            } else if (cCharAt2 < 2048) {
                int i3 = iPosition + 1;
                try {
                    byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> 6) | 192));
                    byteBuffer.put(i3, (byte) ((cCharAt2 & '?') | 128));
                    iPosition = i3;
                } catch (IndexOutOfBoundsException unused2) {
                    iPosition = i3;
                }
            } else {
                if (cCharAt2 >= 55296 && 57343 >= cCharAt2) {
                    int i4 = i2 + 1;
                    if (i4 != length) {
                        try {
                            char cCharAt3 = charSequence.charAt(i4);
                            if (Character.isSurrogatePair(cCharAt2, cCharAt3)) {
                                int codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                                int i5 = iPosition + 1;
                                try {
                                    byteBuffer.put(iPosition, (byte) ((codePoint >>> 18) | PsExtractor.VIDEO_STREAM_MASK));
                                    int i6 = iPosition + 2;
                                    try {
                                        byteBuffer.put(i5, (byte) (((codePoint >>> 12) & 63) | 128));
                                        iPosition += 3;
                                        byteBuffer.put(i6, (byte) (((codePoint >>> 6) & 63) | 128));
                                        byteBuffer.put(iPosition, (byte) ((codePoint & 63) | 128));
                                        i2 = i4;
                                    } catch (IndexOutOfBoundsException unused3) {
                                        i2 = i4;
                                        iPosition = i6;
                                    }
                                } catch (IndexOutOfBoundsException unused4) {
                                    iPosition = i5;
                                    i2 = i4;
                                }
                            } else {
                                i2 = i4;
                            }
                        } catch (IndexOutOfBoundsException unused5) {
                        }
                        i2 = i4;
                        gha.r(charSequence.charAt(i2), Math.max(i2, (iPosition - byteBuffer.position()) + 1) + byteBuffer.position());
                        return;
                    }
                    throw new Utf8$UnpairedSurrogateException(i2, length);
                }
                int i7 = iPosition + 1;
                byteBuffer.put(iPosition, (byte) ((cCharAt2 >>> '\f') | 224));
                iPosition += 2;
                byteBuffer.put(i7, (byte) (((cCharAt2 >>> 6) & 63) | 128));
                byteBuffer.put(iPosition, (byte) ((cCharAt2 & '?') | 128));
            }
            i2++;
            iPosition++;
        }
        hw6.i0(iPosition, byteBuffer);
    }

    public static int f(int i2, int i3, int i4, ByteBuffer byteBuffer) {
        byte b;
        int i5;
        byte b2;
        int i6;
        int i7 = i3;
        if (i2 != 0) {
            if (i7 >= i4) {
                return i2;
            }
            byte b3 = (byte) i2;
            if (b3 < -32) {
                if (b3 < -62) {
                    return -1;
                }
                int i8 = i7 + 1;
                if (byteBuffer.get(i7) > -65) {
                    return -1;
                }
                i7 = i8;
            } else if (b3 < -16) {
                byte b4 = (byte) (~(i2 >> 8));
                if (b4 == 0) {
                    i6 = i7 + 1;
                    b2 = byteBuffer.get(i7);
                    if (i6 >= i4) {
                        return n2.g(b3, b2);
                    }
                } else {
                    b2 = b4;
                    i6 = i7;
                }
                if (b2 > -65) {
                    return -1;
                }
                if (b3 == -32 && b2 < -96) {
                    return -1;
                }
                if (b3 == -19 && b2 >= -96) {
                    return -1;
                }
                i7 = i6 + 1;
                if (byteBuffer.get(i6) > -65) {
                    return -1;
                }
            } else {
                byte b5 = (byte) (~(i2 >> 8));
                if (b5 == 0) {
                    i5 = i7 + 1;
                    b5 = byteBuffer.get(i7);
                    if (i5 >= i4) {
                        return n2.g(b3, b5);
                    }
                    b = 0;
                } else {
                    b = (byte) (i2 >> 16);
                    i5 = i7;
                }
                if (b == 0) {
                    int i9 = i5 + 1;
                    byte b6 = byteBuffer.get(i5);
                    if (i9 >= i4) {
                        return n2.h(b3, b5, b6);
                    }
                    b = b6;
                    i5 = i9;
                }
                if (b5 > -65) {
                    return -1;
                }
                if ((((b5 + 112) + (b3 << 28)) >> 30) != 0 || b > -65) {
                    return -1;
                }
                i7 = i5 + 1;
                if (byteBuffer.get(i5) > -65) {
                    return -1;
                }
            }
        }
        cya cyaVar = n2.a;
        int i10 = i4 - 7;
        int i11 = i7;
        while (i11 < i10 && (byteBuffer.getLong(i11) & (-9187201950435737472L)) == 0) {
            i11 += 8;
        }
        int i12 = (i11 - i7) + i7;
        while (i12 < i4) {
            int i13 = i12 + 1;
            byte b7 = byteBuffer.get(i12);
            if (b7 >= 0) {
                i12 = i13;
            } else if (b7 < -32) {
                if (i13 >= i4) {
                    return b7;
                }
                if (b7 < -62 || byteBuffer.get(i13) > -65) {
                    return -1;
                }
                i12 += 2;
            } else if (b7 < -16) {
                if (i13 >= i4 - 1) {
                    return n2.b(b7, i13, i4 - i13, byteBuffer);
                }
                int i14 = i12 + 2;
                byte b8 = byteBuffer.get(i13);
                if (b8 > -65) {
                    return -1;
                }
                if (b7 == -32 && b8 < -96) {
                    return -1;
                }
                if ((b7 == -19 && b8 >= -96) || byteBuffer.get(i14) > -65) {
                    return -1;
                }
                i12 += 3;
            } else {
                if (i13 >= i4 - 2) {
                    return n2.b(b7, i13, i4 - i13, byteBuffer);
                }
                int i15 = i12 + 2;
                byte b9 = byteBuffer.get(i13);
                if (b9 > -65) {
                    return -1;
                }
                if ((((b9 + 112) + (b7 << 28)) >> 30) != 0) {
                    return -1;
                }
                int i16 = i12 + 3;
                if (byteBuffer.get(i15) > -65) {
                    return -1;
                }
                i12 += 4;
                if (byteBuffer.get(i16) > -65) {
                    return -1;
                }
            }
        }
        return 0;
    }

    public final boolean c(int i2, int i3, byte[] bArr) {
        return e(0, i2, i3, bArr) == 0;
    }

    public final int d(int i2, int i3, int i4, ByteBuffer byteBuffer) {
        if (!byteBuffer.hasArray()) {
            return byteBuffer.isDirect() ? g(i2, i3, i4, byteBuffer) : f(i2, i3, i4, byteBuffer);
        }
        int iArrayOffset = byteBuffer.arrayOffset();
        return e(i2, i3 + iArrayOffset, iArrayOffset + i4, byteBuffer.array());
    }

    public abstract int e(int i2, int i3, int i4, byte[] bArr);

    public abstract int g(int i2, int i3, int i4, ByteBuffer byteBuffer);
}
