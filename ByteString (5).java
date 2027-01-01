package com.applovin.shadow.okio.internal;

import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.applovin.shadow.okio.Base64;
import com.applovin.shadow.okio.Buffer;
import com.applovin.shadow.okio.SegmentedByteString;
import com.applovin.shadow.okio._JvmPlatformKt;
import defpackage.gha;
import defpackage.ij6;
import defpackage.lz;
import defpackage.v10;
import defpackage.zg0;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.applovin.shadow.okio.internal.-ByteString, reason: invalid class name */
/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000R\n\u0000\n\u0002\u0010\u0019\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\f\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0005\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0002\u001a\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\tH\u0080\b\u001a\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u0010H\u0002\u001a\r\u0010\u0011\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a\r\u0010\u0013\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a\u0015\u0010\u0014\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u0015\u001a\u00020\fH\u0080\b\u001a-\u0010\u0016\u001a\u00020\u0017*\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0080\b\u001a\u000f\u0010\u001c\u001a\u0004\u0018\u00010\f*\u00020\u0012H\u0080\b\u001a\r\u0010\u001d\u001a\u00020\f*\u00020\u0012H\u0080\b\u001a\r\u0010\u001e\u001a\u00020\f*\u00020\u0012H\u0080\b\u001a\u0015\u0010\u001f\u001a\u00020 *\u00020\f2\u0006\u0010!\u001a\u00020\tH\u0080\b\u001a\u0015\u0010\u001f\u001a\u00020 *\u00020\f2\u0006\u0010!\u001a\u00020\fH\u0080\b\u001a\u0017\u0010\"\u001a\u00020 *\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010#H\u0080\b\u001a\u0015\u0010$\u001a\u00020%*\u00020\f2\u0006\u0010&\u001a\u00020\u0007H\u0080\b\u001a\r\u0010'\u001a\u00020\u0007*\u00020\fH\u0080\b\u001a\r\u0010(\u001a\u00020\u0007*\u00020\fH\u0080\b\u001a\r\u0010)\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a\u001d\u0010*\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u0007H\u0080\b\u001a\r\u0010,\u001a\u00020\t*\u00020\fH\u0080\b\u001a\u001d\u0010-\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010+\u001a\u00020\u0007H\u0080\b\u001a\u001d\u0010-\u001a\u00020\u0007*\u00020\f2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010+\u001a\u00020\u0007H\u0080\b\u001a-\u0010.\u001a\u00020 *\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0080\b\u001a-\u0010.\u001a\u00020 *\u00020\f2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010/\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0080\b\u001a\u0015\u00100\u001a\u00020 *\u00020\f2\u0006\u00101\u001a\u00020\tH\u0080\b\u001a\u0015\u00100\u001a\u00020 *\u00020\f2\u0006\u00101\u001a\u00020\fH\u0080\b\u001a\u001d\u00102\u001a\u00020\f*\u00020\f2\u0006\u00103\u001a\u00020\u00072\u0006\u00104\u001a\u00020\u0007H\u0080\b\u001a\r\u00105\u001a\u00020\f*\u00020\fH\u0080\b\u001a\r\u00106\u001a\u00020\f*\u00020\fH\u0080\b\u001a\r\u00107\u001a\u00020\t*\u00020\fH\u0080\b\u001a\u001d\u00108\u001a\u00020\f*\u00020\t2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0080\b\u001a\r\u00109\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a\r\u0010:\u001a\u00020\u0012*\u00020\fH\u0080\b\u001a$\u0010;\u001a\u00020\u0017*\u00020\f2\u0006\u0010<\u001a\u00020=2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u0007H\u0000\"\u001c\u0010\u0000\u001a\u00020\u00018\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006>"}, d2 = {"HEX_DIGIT_CHARS", "", "getHEX_DIGIT_CHARS$annotations", "()V", "getHEX_DIGIT_CHARS", "()[C", "codePointIndexToCharIndex", "", "s", "", "codePointCount", "commonOf", "Lcom/applovin/shadow/okio/ByteString;", "data", "decodeHexDigit", "c", "", "commonBase64", "", "commonBase64Url", "commonCompareTo", "other", "commonCopyInto", "", "offset", "target", "targetOffset", "byteCount", "commonDecodeBase64", "commonDecodeHex", "commonEncodeUtf8", "commonEndsWith", "", "suffix", "commonEquals", "", "commonGetByte", "", "pos", "commonGetSize", "commonHashCode", "commonHex", "commonIndexOf", "fromIndex", "commonInternalArray", "commonLastIndexOf", "commonRangeEquals", "otherOffset", "commonStartsWith", RequestParameters.PREFIX, "commonSubstring", "beginIndex", "endIndex", "commonToAsciiLowercase", "commonToAsciiUppercase", "commonToByteArray", "commonToByteString", "commonToString", "commonUtf8", "commonWrite", "buffer", "Lcom/applovin/shadow/okio/Buffer;", "com.applovin.shadow.okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class ByteString {

    @NotNull
    private static final char[] HEX_DIGIT_CHARS = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* JADX INFO: Access modifiers changed from: private */
    public static final int codePointIndexToCharIndex(byte[] bArr, int i2) {
        byte b;
        int i3;
        int length = bArr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        while (i4 < length) {
            byte b2 = bArr[i4];
            if (b2 >= 0) {
                int i7 = i6 + 1;
                if (i6 == i2) {
                    break;
                }
                if ((b2 != 10 && b2 != 13 && ((b2 >= 0 && b2 < 32) || (127 <= b2 && b2 < 160))) || b2 == 65533) {
                    return -1;
                }
                i5 += b2 < 65536 ? 1 : 2;
                i4++;
                while (true) {
                    i6 = i7;
                    if (i4 >= length || (b = bArr[i4]) < 0) {
                        break;
                    }
                    i4++;
                    i7 = i6 + 1;
                    if (i6 == i2) {
                        return i5;
                    }
                    if ((b != 10 && b != 13 && ((b >= 0 && b < 32) || (127 <= b && b < 160))) || b == 65533) {
                        return -1;
                    }
                    i5 += b < 65536 ? 1 : 2;
                }
            } else if ((b2 >> 5) == -2) {
                int i8 = i4 + 1;
                if (length <= i8) {
                    if (i6 == i2) {
                        break;
                    }
                    return -1;
                }
                byte b3 = bArr[i8];
                if ((b3 & 192) != 128) {
                    if (i6 == i2) {
                        break;
                    }
                    return -1;
                }
                int i9 = (b2 << 6) ^ (b3 ^ 3968);
                if (i9 < 128) {
                    if (i6 == i2) {
                        break;
                    }
                    return -1;
                }
                int i10 = i6 + 1;
                if (i6 == i2) {
                    break;
                }
                if ((i9 != 10 && i9 != 13 && ((i9 >= 0 && i9 < 32) || (127 <= i9 && i9 < 160))) || i9 == 65533) {
                    return -1;
                }
                i5 += i9 < 65536 ? 1 : 2;
                Unit unit = Unit.a;
                i4 += 2;
                i6 = i10;
            } else if ((b2 >> 4) == -2) {
                int i11 = i4 + 2;
                if (length <= i11) {
                    if (i6 == i2) {
                        break;
                    }
                    return -1;
                }
                byte b4 = bArr[i4 + 1];
                if ((b4 & 192) != 128) {
                    if (i6 == i2) {
                        break;
                    }
                    return -1;
                }
                byte b5 = bArr[i11];
                if ((b5 & 192) != 128) {
                    if (i6 == i2) {
                        break;
                    }
                    return -1;
                }
                int i12 = (b2 << 12) ^ ((b5 ^ (-123008)) ^ (b4 << 6));
                if (i12 < 2048) {
                    if (i6 == i2) {
                        break;
                    }
                    return -1;
                }
                if (55296 <= i12 && i12 < 57344) {
                    if (i6 == i2) {
                        break;
                    }
                    return -1;
                }
                i3 = i6 + 1;
                if (i6 == i2) {
                    break;
                }
                if ((i12 != 10 && i12 != 13 && ((i12 >= 0 && i12 < 32) || (127 <= i12 && i12 < 160))) || i12 == 65533) {
                    return -1;
                }
                i5 += i12 < 65536 ? 1 : 2;
                Unit unit2 = Unit.a;
                i4 += 3;
                i6 = i3;
            } else {
                if ((b2 >> 3) != -2) {
                    if (i6 == i2) {
                        break;
                    }
                    return -1;
                }
                int i13 = i4 + 3;
                if (length <= i13) {
                    if (i6 == i2) {
                        break;
                    }
                    return -1;
                }
                byte b6 = bArr[i4 + 1];
                if ((b6 & 192) != 128) {
                    if (i6 == i2) {
                        break;
                    }
                    return -1;
                }
                byte b7 = bArr[i4 + 2];
                if ((b7 & 192) != 128) {
                    if (i6 == i2) {
                        break;
                    }
                    return -1;
                }
                byte b8 = bArr[i13];
                if ((b8 & 192) != 128) {
                    if (i6 == i2) {
                        break;
                    }
                    return -1;
                }
                int i14 = (b2 << 18) ^ (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12));
                if (i14 > 1114111) {
                    if (i6 == i2) {
                        break;
                    }
                    return -1;
                }
                if (55296 <= i14 && i14 < 57344) {
                    if (i6 == i2) {
                        break;
                    }
                    return -1;
                }
                if (i14 < 65536) {
                    if (i6 == i2) {
                        break;
                    }
                    return -1;
                }
                i3 = i6 + 1;
                if (i6 == i2) {
                    break;
                }
                if ((i14 != 10 && i14 != 13 && ((i14 >= 0 && i14 < 32) || (127 <= i14 && i14 < 160))) || i14 == 65533) {
                    return -1;
                }
                i5 += i14 < 65536 ? 1 : 2;
                Unit unit3 = Unit.a;
                i4 += 4;
                i6 = i3;
            }
        }
        return i5;
    }

    @NotNull
    public static final String commonBase64(@NotNull com.applovin.shadow.okio.ByteString byteString) {
        byteString.getClass();
        return Base64.encodeBase64$default(byteString.getData(), null, 1, null);
    }

    @NotNull
    public static final String commonBase64Url(@NotNull com.applovin.shadow.okio.ByteString byteString) {
        byteString.getClass();
        return Base64.encodeBase64(byteString.getData(), Base64.getBASE64_URL_SAFE());
    }

    public static final int commonCompareTo(@NotNull com.applovin.shadow.okio.ByteString byteString, @NotNull com.applovin.shadow.okio.ByteString byteString2) {
        byteString.getClass();
        byteString2.getClass();
        int size = byteString.size();
        int size2 = byteString2.size();
        int iMin = Math.min(size, size2);
        for (int i2 = 0; i2 < iMin; i2++) {
            int i3 = byteString.getByte(i2) & 255;
            int i4 = byteString2.getByte(i2) & 255;
            if (i3 != i4) {
                return i3 < i4 ? -1 : 1;
            }
        }
        if (size == size2) {
            return 0;
        }
        return size < size2 ? -1 : 1;
    }

    public static final void commonCopyInto(@NotNull com.applovin.shadow.okio.ByteString byteString, int i2, @NotNull byte[] bArr, int i3, int i4) {
        byteString.getClass();
        bArr.getClass();
        lz.e(i3, i2, i4 + i2, byteString.getData(), bArr);
    }

    @Nullable
    public static final com.applovin.shadow.okio.ByteString commonDecodeBase64(@NotNull String str) {
        str.getClass();
        byte[] bArrDecodeBase64ToArray = Base64.decodeBase64ToArray(str);
        if (bArrDecodeBase64ToArray != null) {
            return new com.applovin.shadow.okio.ByteString(bArrDecodeBase64ToArray);
        }
        return null;
    }

    @NotNull
    public static final com.applovin.shadow.okio.ByteString commonDecodeHex(@NotNull String str) {
        str.getClass();
        if (str.length() % 2 != 0) {
            gha.i("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i2 = 0; i2 < length; i2++) {
            int i3 = i2 * 2;
            bArr[i2] = (byte) (decodeHexDigit(str.charAt(i3 + 1)) + (decodeHexDigit(str.charAt(i3)) << 4));
        }
        return new com.applovin.shadow.okio.ByteString(bArr);
    }

    @NotNull
    public static final com.applovin.shadow.okio.ByteString commonEncodeUtf8(@NotNull String str) {
        str.getClass();
        com.applovin.shadow.okio.ByteString byteString = new com.applovin.shadow.okio.ByteString(_JvmPlatformKt.asUtf8ToByteArray(str));
        byteString.setUtf8$okio(str);
        return byteString;
    }

    public static final boolean commonEndsWith(@NotNull com.applovin.shadow.okio.ByteString byteString, @NotNull com.applovin.shadow.okio.ByteString byteString2) {
        byteString.getClass();
        byteString2.getClass();
        return byteString.rangeEquals(byteString.size() - byteString2.size(), byteString2, 0, byteString2.size());
    }

    public static final boolean commonEquals(@NotNull com.applovin.shadow.okio.ByteString byteString, @Nullable Object obj) {
        byteString.getClass();
        if (obj == byteString) {
            return true;
        }
        if (obj instanceof com.applovin.shadow.okio.ByteString) {
            com.applovin.shadow.okio.ByteString byteString2 = (com.applovin.shadow.okio.ByteString) obj;
            if (byteString2.size() == byteString.getData().length && byteString2.rangeEquals(0, byteString.getData(), 0, byteString.getData().length)) {
                return true;
            }
        }
        return false;
    }

    public static final byte commonGetByte(@NotNull com.applovin.shadow.okio.ByteString byteString, int i2) {
        byteString.getClass();
        return byteString.getData()[i2];
    }

    public static final int commonGetSize(@NotNull com.applovin.shadow.okio.ByteString byteString) {
        byteString.getClass();
        return byteString.getData().length;
    }

    public static final int commonHashCode(@NotNull com.applovin.shadow.okio.ByteString byteString) {
        byteString.getClass();
        int hashCode = byteString.getHashCode();
        if (hashCode != 0) {
            return hashCode;
        }
        int iHashCode = Arrays.hashCode(byteString.getData());
        byteString.setHashCode$okio(iHashCode);
        return iHashCode;
    }

    @NotNull
    public static final String commonHex(@NotNull com.applovin.shadow.okio.ByteString byteString) {
        byteString.getClass();
        char[] cArr = new char[byteString.getData().length * 2];
        int i2 = 0;
        for (byte b : byteString.getData()) {
            int i3 = i2 + 1;
            cArr[i2] = getHEX_DIGIT_CHARS()[(b >> 4) & 15];
            i2 += 2;
            cArr[i3] = getHEX_DIGIT_CHARS()[b & 15];
        }
        return new String(cArr);
    }

    public static final int commonIndexOf(@NotNull com.applovin.shadow.okio.ByteString byteString, @NotNull byte[] bArr, int i2) {
        byteString.getClass();
        bArr.getClass();
        int length = byteString.getData().length - bArr.length;
        int iMax = Math.max(i2, 0);
        if (iMax > length) {
            return -1;
        }
        while (!SegmentedByteString.arrayRangeEquals(byteString.getData(), iMax, bArr, 0, bArr.length)) {
            if (iMax == length) {
                return -1;
            }
            iMax++;
        }
        return iMax;
    }

    @NotNull
    public static final byte[] commonInternalArray(@NotNull com.applovin.shadow.okio.ByteString byteString) {
        byteString.getClass();
        return byteString.getData();
    }

    public static final int commonLastIndexOf(@NotNull com.applovin.shadow.okio.ByteString byteString, @NotNull byte[] bArr, int i2) {
        byteString.getClass();
        bArr.getClass();
        for (int iMin = Math.min(SegmentedByteString.resolveDefaultParameter(byteString, i2), byteString.getData().length - bArr.length); -1 < iMin; iMin--) {
            if (SegmentedByteString.arrayRangeEquals(byteString.getData(), iMin, bArr, 0, bArr.length)) {
                return iMin;
            }
        }
        return -1;
    }

    @NotNull
    public static final com.applovin.shadow.okio.ByteString commonOf(@NotNull byte[] bArr) {
        bArr.getClass();
        return new com.applovin.shadow.okio.ByteString(Arrays.copyOf(bArr, bArr.length));
    }

    public static final boolean commonRangeEquals(@NotNull com.applovin.shadow.okio.ByteString byteString, int i2, @NotNull byte[] bArr, int i3, int i4) {
        byteString.getClass();
        bArr.getClass();
        return i2 >= 0 && i2 <= byteString.getData().length - i4 && i3 >= 0 && i3 <= bArr.length - i4 && SegmentedByteString.arrayRangeEquals(byteString.getData(), i2, bArr, i3, i4);
    }

    public static final boolean commonStartsWith(@NotNull com.applovin.shadow.okio.ByteString byteString, @NotNull com.applovin.shadow.okio.ByteString byteString2) {
        byteString.getClass();
        byteString2.getClass();
        return byteString.rangeEquals(0, byteString2, 0, byteString2.size());
    }

    @NotNull
    public static final com.applovin.shadow.okio.ByteString commonSubstring(@NotNull com.applovin.shadow.okio.ByteString byteString, int i2, int i3) {
        byteString.getClass();
        int iResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(byteString, i3);
        if (i2 < 0) {
            zg0.p("beginIndex < 0");
            return null;
        }
        if (iResolveDefaultParameter > byteString.getData().length) {
            gha.i(v10.g(new StringBuilder("endIndex > length("), byteString.getData().length, ')'));
            return null;
        }
        if (iResolveDefaultParameter - i2 >= 0) {
            return (i2 == 0 && iResolveDefaultParameter == byteString.getData().length) ? byteString : new com.applovin.shadow.okio.ByteString(lz.j(i2, iResolveDefaultParameter, byteString.getData()));
        }
        zg0.p("endIndex < beginIndex");
        return null;
    }

    @NotNull
    public static final com.applovin.shadow.okio.ByteString commonToAsciiLowercase(@NotNull com.applovin.shadow.okio.ByteString byteString) {
        byteString.getClass();
        for (int i2 = 0; i2 < byteString.getData().length; i2++) {
            byte b = byteString.getData()[i2];
            if (b >= 65 && b <= 90) {
                byte[] data = byteString.getData();
                byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
                bArrCopyOf[i2] = (byte) (b + 32);
                for (int i3 = i2 + 1; i3 < bArrCopyOf.length; i3++) {
                    byte b2 = bArrCopyOf[i3];
                    if (b2 >= 65 && b2 <= 90) {
                        bArrCopyOf[i3] = (byte) (b2 + 32);
                    }
                }
                return new com.applovin.shadow.okio.ByteString(bArrCopyOf);
            }
        }
        return byteString;
    }

    @NotNull
    public static final com.applovin.shadow.okio.ByteString commonToAsciiUppercase(@NotNull com.applovin.shadow.okio.ByteString byteString) {
        byteString.getClass();
        for (int i2 = 0; i2 < byteString.getData().length; i2++) {
            byte b = byteString.getData()[i2];
            if (b >= 97 && b <= 122) {
                byte[] data = byteString.getData();
                byte[] bArrCopyOf = Arrays.copyOf(data, data.length);
                bArrCopyOf[i2] = (byte) (b - 32);
                for (int i3 = i2 + 1; i3 < bArrCopyOf.length; i3++) {
                    byte b2 = bArrCopyOf[i3];
                    if (b2 >= 97 && b2 <= 122) {
                        bArrCopyOf[i3] = (byte) (b2 - 32);
                    }
                }
                return new com.applovin.shadow.okio.ByteString(bArrCopyOf);
            }
        }
        return byteString;
    }

    @NotNull
    public static final byte[] commonToByteArray(@NotNull com.applovin.shadow.okio.ByteString byteString) {
        byteString.getClass();
        byte[] data = byteString.getData();
        return Arrays.copyOf(data, data.length);
    }

    @NotNull
    public static final com.applovin.shadow.okio.ByteString commonToByteString(@NotNull byte[] bArr, int i2, int i3) {
        bArr.getClass();
        int iResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(bArr, i3);
        SegmentedByteString.checkOffsetAndCount(bArr.length, i2, iResolveDefaultParameter);
        return new com.applovin.shadow.okio.ByteString(lz.j(i2, iResolveDefaultParameter + i2, bArr));
    }

    @NotNull
    public static final String commonToString(@NotNull com.applovin.shadow.okio.ByteString byteString) {
        byteString.getClass();
        if (byteString.getData().length == 0) {
            return "[size=0]";
        }
        int iCodePointIndexToCharIndex = codePointIndexToCharIndex(byteString.getData(), 64);
        if (iCodePointIndexToCharIndex != -1) {
            String strUtf8 = byteString.utf8();
            String strU = d.u(d.u(d.u(strUtf8.substring(0, iCodePointIndexToCharIndex), "\\", "\\\\", false), "\n", "\\n", false), "\r", "\\r", false);
            if (iCodePointIndexToCharIndex >= strUtf8.length()) {
                return ij6.h(']', "[text=", strU);
            }
            return "[size=" + byteString.getData().length + " text=" + strU + "…]";
        }
        if (byteString.getData().length <= 64) {
            return "[hex=" + byteString.hex() + ']';
        }
        StringBuilder sb = new StringBuilder("[size=");
        sb.append(byteString.getData().length);
        sb.append(" hex=");
        int iResolveDefaultParameter = SegmentedByteString.resolveDefaultParameter(byteString, 64);
        if (iResolveDefaultParameter > byteString.getData().length) {
            gha.i(v10.g(new StringBuilder("endIndex > length("), byteString.getData().length, ')'));
            return null;
        }
        if (iResolveDefaultParameter < 0) {
            zg0.p("endIndex < beginIndex");
            return null;
        }
        if (iResolveDefaultParameter != byteString.getData().length) {
            byteString = new com.applovin.shadow.okio.ByteString(lz.j(0, iResolveDefaultParameter, byteString.getData()));
        }
        sb.append(byteString.hex());
        sb.append("…]");
        return sb.toString();
    }

    @NotNull
    public static final String commonUtf8(@NotNull com.applovin.shadow.okio.ByteString byteString) {
        byteString.getClass();
        String utf8 = byteString.getUtf8();
        if (utf8 != null) {
            return utf8;
        }
        String utf8String = _JvmPlatformKt.toUtf8String(byteString.internalArray$okio());
        byteString.setUtf8$okio(utf8String);
        return utf8String;
    }

    public static final void commonWrite(@NotNull com.applovin.shadow.okio.ByteString byteString, @NotNull Buffer buffer, int i2, int i3) {
        byteString.getClass();
        buffer.getClass();
        buffer.write(byteString.getData(), i2, i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int decodeHexDigit(char c) {
        if ('0' <= c && c < ':') {
            return c - '0';
        }
        if ('a' <= c && c < 'g') {
            return c - 'W';
        }
        if ('A' <= c && c < 'G') {
            return c - '7';
        }
        zg0.p(ij6.n("Unexpected hex digit: ", c));
        return 0;
    }

    @NotNull
    public static final char[] getHEX_DIGIT_CHARS() {
        return HEX_DIGIT_CHARS;
    }

    public static final boolean commonStartsWith(@NotNull com.applovin.shadow.okio.ByteString byteString, @NotNull byte[] bArr) {
        byteString.getClass();
        bArr.getClass();
        return byteString.rangeEquals(0, bArr, 0, bArr.length);
    }

    public static /* synthetic */ void getHEX_DIGIT_CHARS$annotations() {
    }

    public static final boolean commonEndsWith(@NotNull com.applovin.shadow.okio.ByteString byteString, @NotNull byte[] bArr) {
        byteString.getClass();
        bArr.getClass();
        return byteString.rangeEquals(byteString.size() - bArr.length, bArr, 0, bArr.length);
    }

    public static final boolean commonRangeEquals(@NotNull com.applovin.shadow.okio.ByteString byteString, int i2, @NotNull com.applovin.shadow.okio.ByteString byteString2, int i3, int i4) {
        byteString.getClass();
        byteString2.getClass();
        return byteString2.rangeEquals(i3, byteString.getData(), i2, i4);
    }

    public static final int commonLastIndexOf(@NotNull com.applovin.shadow.okio.ByteString byteString, @NotNull com.applovin.shadow.okio.ByteString byteString2, int i2) {
        byteString.getClass();
        byteString2.getClass();
        return byteString.lastIndexOf(byteString2.internalArray$okio(), i2);
    }
}
