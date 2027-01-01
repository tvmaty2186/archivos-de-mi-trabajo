package defpackage;

import com.bumptech.glide.load.ImageHeaderParser$ImageType;
import com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser$Reader$EndOfFileException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class s82 implements ms4 {
    public static final byte[] a = "Exif\u0000\u0000".getBytes(Charset.forName(C.UTF8_NAME));
    public static final int[] b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    public static int e(r82 r82Var, a36 a36Var) {
        int iN;
        short sV;
        try {
            int iN2 = r82Var.n();
            if ((iN2 & 65496) != 65496 && iN2 != 19789 && iN2 != 18761) {
                return -1;
            }
            while (true) {
                if (r82Var.v() == 255 && (sV = r82Var.v()) != 218 && sV != 217) {
                    iN = r82Var.n() - 2;
                    if (sV == 225) {
                        break;
                    }
                    long j = iN;
                    if (r82Var.skip(j) != j) {
                        iN = -1;
                        break;
                    }
                } else {
                    iN = -1;
                    break;
                }
            }
            if (iN == -1) {
                return -1;
            }
            byte[] bArr = (byte[]) a36Var.d(iN, byte[].class);
            try {
                return g(r82Var, bArr, iN);
            } finally {
                a36Var.h(bArr);
            }
        } catch (DefaultImageHeaderParser$Reader$EndOfFileException unused) {
        }
    }

    public static ImageHeaderParser$ImageType f(r82 r82Var) {
        try {
            int iN = r82Var.n();
            if (iN == 65496) {
                return ImageHeaderParser$ImageType.JPEG;
            }
            int iV = (iN << 8) | r82Var.v();
            if (iV == 4671814) {
                return ImageHeaderParser$ImageType.GIF;
            }
            int iV2 = (iV << 8) | r82Var.v();
            if (iV2 == -1991225785) {
                r82Var.skip(21L);
                try {
                    return r82Var.v() >= 3 ? ImageHeaderParser$ImageType.PNG_A : ImageHeaderParser$ImageType.PNG;
                } catch (DefaultImageHeaderParser$Reader$EndOfFileException unused) {
                    return ImageHeaderParser$ImageType.PNG;
                }
            }
            if (iV2 != 1380533830) {
                if (((r82Var.n() << 16) | r82Var.n()) == 1718909296) {
                    int iN2 = (r82Var.n() << 16) | r82Var.n();
                    if (iN2 != 1635150182 && iN2 != 1635150195) {
                        r82Var.skip(4L);
                        int i2 = iV2 - 16;
                        if (i2 % 4 == 0) {
                            int i3 = 0;
                            while (i3 < 5 && i2 > 0) {
                                int iN3 = (r82Var.n() << 16) | r82Var.n();
                                if (iN3 != 1635150182 && iN3 != 1635150195) {
                                    i3++;
                                    i2 -= 4;
                                }
                            }
                        }
                    }
                    return ImageHeaderParser$ImageType.AVIF;
                }
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            r82Var.skip(4L);
            if (((r82Var.n() << 16) | r82Var.n()) != 1464156752) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int iN4 = (r82Var.n() << 16) | r82Var.n();
            if ((iN4 & (-256)) != 1448097792) {
                return ImageHeaderParser$ImageType.UNKNOWN;
            }
            int i4 = iN4 & 255;
            if (i4 != 88) {
                if (i4 != 76) {
                    return ImageHeaderParser$ImageType.WEBP;
                }
                r82Var.skip(4L);
                return (r82Var.v() & 8) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
            }
            r82Var.skip(4L);
            short sV = r82Var.v();
            if ((sV & 2) != 0) {
                return ImageHeaderParser$ImageType.ANIMATED_WEBP;
            }
            return (sV & 16) != 0 ? ImageHeaderParser$ImageType.WEBP_A : ImageHeaderParser$ImageType.WEBP;
        } catch (DefaultImageHeaderParser$Reader$EndOfFileException unused2) {
            return ImageHeaderParser$ImageType.UNKNOWN;
        }
    }

    public static int g(r82 r82Var, byte[] bArr, int i2) {
        int i3;
        int i4;
        if (r82Var.i(i2, bArr) == i2) {
            byte[] bArr2 = a;
            boolean z = bArr != null && i2 > bArr2.length;
            if (z) {
                for (int i5 = 0; i5 < bArr2.length; i5++) {
                    if (bArr[i5] != bArr2[i5]) {
                        z = false;
                        break;
                    }
                }
            }
            if (z) {
                ByteBuffer byteBuffer = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i2);
                short s = byteBuffer.remaining() - 6 >= 2 ? byteBuffer.getShort(6) : (short) -1;
                byteBuffer.order(s != 18761 ? s != 19789 ? ByteOrder.BIG_ENDIAN : ByteOrder.BIG_ENDIAN : ByteOrder.LITTLE_ENDIAN);
                int i6 = byteBuffer.remaining() - 10 >= 4 ? byteBuffer.getInt(10) : -1;
                int i7 = i6 + 6;
                short s2 = byteBuffer.remaining() - i7 >= 2 ? byteBuffer.getShort(i7) : (short) -1;
                for (int i8 = 0; i8 < s2; i8++) {
                    int i9 = (i8 * 12) + i6 + 8;
                    if ((byteBuffer.remaining() - i9 >= 2 ? byteBuffer.getShort(i9) : (short) -1) == 274) {
                        int i10 = i9 + 2;
                        short s3 = byteBuffer.remaining() - i10 >= 2 ? byteBuffer.getShort(i10) : (short) -1;
                        if (s3 >= 1 && s3 <= 12) {
                            int i11 = i9 + 4;
                            int i12 = byteBuffer.remaining() - i11 >= 4 ? byteBuffer.getInt(i11) : -1;
                            if (i12 >= 0 && (i3 = i12 + b[s3]) <= 4 && (i4 = i9 + 8) >= 0 && i4 <= byteBuffer.remaining() && i3 >= 0 && i3 + i4 <= byteBuffer.remaining()) {
                                if (byteBuffer.remaining() - i4 >= 2) {
                                    return byteBuffer.getShort(i4);
                                }
                                return -1;
                            }
                        }
                    }
                }
            }
        }
        return -1;
    }

    @Override // defpackage.ms4
    public final int a(InputStream inputStream, a36 a36Var) {
        oz6 oz6Var = new oz6(inputStream, 20);
        in7.q(a36Var, "Argument must not be null");
        return e(oz6Var, a36Var);
    }

    @Override // defpackage.ms4
    public final int b(ByteBuffer byteBuffer, a36 a36Var) {
        gz6 gz6Var = new gz6(byteBuffer);
        in7.q(a36Var, "Argument must not be null");
        return e(gz6Var, a36Var);
    }

    @Override // defpackage.ms4
    public final ImageHeaderParser$ImageType c(InputStream inputStream) {
        return f(new oz6(inputStream, 20));
    }

    @Override // defpackage.ms4
    public final ImageHeaderParser$ImageType d(ByteBuffer byteBuffer) {
        in7.q(byteBuffer, "Argument must not be null");
        return f(new gz6(byteBuffer));
    }
}
