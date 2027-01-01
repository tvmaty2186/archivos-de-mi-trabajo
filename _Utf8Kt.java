package com.applovin.shadow.okio.internal;

import com.applovin.shadow.okio.Utf8;
import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import defpackage.dv9;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\u001e\u0010\u0003\u001a\u00020\u0002*\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"commonAsUtf8ToByteArray", "", "", "commonToUtf8String", "beginIndex", "", "endIndex", "com.applovin.shadow.okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class _Utf8Kt {
    @NotNull
    public static final byte[] commonAsUtf8ToByteArray(@NotNull String str) {
        int i2;
        char cCharAt;
        str.getClass();
        byte[] bArr = new byte[str.length() * 4];
        int length = str.length();
        int i3 = 0;
        while (i3 < length) {
            char cCharAt2 = str.charAt(i3);
            if (Intrinsics.c(cCharAt2, 128) >= 0) {
                int length2 = str.length();
                int i4 = i3;
                while (i3 < length2) {
                    char cCharAt3 = str.charAt(i3);
                    if (Intrinsics.c(cCharAt3, 128) < 0) {
                        int i5 = i4 + 1;
                        bArr[i4] = (byte) cCharAt3;
                        i3++;
                        while (true) {
                            i4 = i5;
                            if (i3 >= length2 || Intrinsics.c(str.charAt(i3), 128) >= 0) {
                                break;
                            }
                            i5 = i4 + 1;
                            bArr[i4] = (byte) str.charAt(i3);
                            i3++;
                        }
                    } else {
                        if (Intrinsics.c(cCharAt3, VttCssStyle.STYLE_HAS_SHADOW_WIDTH) < 0) {
                            bArr[i4] = (byte) ((cCharAt3 >> 6) | 192);
                            i4 += 2;
                            bArr[i4 + 1] = (byte) ((cCharAt3 & '?') | 128);
                        } else if (55296 > cCharAt3 || cCharAt3 >= 57344) {
                            bArr[i4] = (byte) ((cCharAt3 >> '\f') | 224);
                            bArr[i4 + 1] = (byte) (((cCharAt3 >> 6) & 63) | 128);
                            i4 += 3;
                            bArr[i4 + 2] = (byte) ((cCharAt3 & '?') | 128);
                        } else if (Intrinsics.c(cCharAt3, 56319) > 0 || length2 <= (i2 = i3 + 1) || 56320 > (cCharAt = str.charAt(i2)) || cCharAt >= 57344) {
                            bArr[i4] = Utf8.REPLACEMENT_BYTE;
                            i3++;
                            i4++;
                        } else {
                            int iCharAt = (str.charAt(i2) + (cCharAt3 << '\n')) - 56613888;
                            bArr[i4] = (byte) ((iCharAt >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                            bArr[i4 + 1] = (byte) (((iCharAt >> 12) & 63) | 128);
                            bArr[i4 + 2] = (byte) (((iCharAt >> 6) & 63) | 128);
                            i4 += 4;
                            bArr[i4 + 3] = (byte) ((iCharAt & 63) | 128);
                            i3 += 2;
                        }
                        i3++;
                    }
                }
                return Arrays.copyOf(bArr, i4);
            }
            bArr[i3] = (byte) cCharAt2;
            i3++;
        }
        return Arrays.copyOf(bArr, str.length());
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0047 A[PHI: r6
      0x0047: PHI (r6v14 int) = (r6v11 int), (r6v15 int), (r6v24 int), (r6v24 int), (r6v26 int), (r6v40 int), (r6v40 int) binds: [B:22:0x0045, B:56:0x00ce, B:38:0x0087, B:40:0x008d, B:92:0x016c, B:62:0x00e6, B:64:0x00ec] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:30:0x0066 A[PHI: r6
      0x0066: PHI (r6v13 int) = (r6v9 int), (r6v10 int), (r6v16 int), (r6v24 int), (r6v27 int), (r6v40 int), (r6v40 int) binds: [B:29:0x005e, B:28:0x0057, B:55:0x00c7, B:40:0x008d, B:91:0x0164, B:66:0x00f0, B:68:0x00f6] A[DONT_GENERATE, DONT_INLINE]] */
    @NotNull
    public static final String commonToUtf8String(@NotNull byte[] bArr, int i2, int i3) {
        byte b;
        int i4;
        int i5;
        int i6;
        int i7 = i2;
        bArr.getClass();
        if (i7 < 0 || i3 > bArr.length || i7 > i3) {
            StringBuilder sb = new StringBuilder("size=");
            dv9.r(bArr.length, i7, " beginIndex=", " endIndex=", sb);
            sb.append(i3);
            throw new ArrayIndexOutOfBoundsException(sb.toString());
        }
        char[] cArr = new char[i3 - i7];
        int i8 = 0;
        while (i7 < i3) {
            byte b2 = bArr[i7];
            if (b2 >= 0) {
                int i9 = i8 + 1;
                cArr[i8] = (char) b2;
                i7++;
                while (true) {
                    i8 = i9;
                    if (i7 >= i3 || (b = bArr[i7]) < 0) {
                        break;
                    }
                    i7++;
                    i9 = i8 + 1;
                    cArr[i8] = (char) b;
                }
            } else if ((b2 >> 5) == -2) {
                int i10 = i7 + 1;
                if (i3 <= i10) {
                    i4 = i8 + 1;
                    cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                } else {
                    byte b3 = bArr[i10];
                    if ((b3 & 192) == 128) {
                        int i11 = (b2 << 6) ^ (b3 ^ 3968);
                        if (i11 < 128) {
                            i4 = i8 + 1;
                            cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                            Unit unit = Unit.a;
                        } else {
                            int i12 = i8 + 1;
                            cArr[i8] = (char) i11;
                            Unit unit2 = Unit.a;
                            i4 = i12;
                        }
                        i8 = i4;
                        i5 = 2;
                        i7 += i5;
                    } else {
                        i4 = i8 + 1;
                        cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                    }
                }
                Unit unit3 = Unit.a;
                i8 = i4;
                i5 = 1;
                i7 += i5;
            } else if ((b2 >> 4) == -2) {
                int i13 = i7 + 2;
                if (i3 <= i13) {
                    i4 = i8 + 1;
                    cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                    Unit unit4 = Unit.a;
                    int i14 = i7 + 1;
                    if (i3 <= i14 || (bArr[i14] & 192) != 128) {
                        i8 = i4;
                        i5 = 1;
                    } else {
                        i8 = i4;
                        i5 = 2;
                    }
                } else {
                    byte b4 = bArr[i7 + 1];
                    if ((b4 & 192) == 128) {
                        byte b5 = bArr[i13];
                        if ((b5 & 192) == 128) {
                            int i15 = (b2 << 12) ^ ((b5 ^ (-123008)) ^ (b4 << 6));
                            if (i15 < 2048) {
                                i4 = i8 + 1;
                                cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                            } else {
                                if (55296 > i15 || i15 >= 57344) {
                                    int i16 = i8 + 1;
                                    cArr[i8] = (char) i15;
                                    Unit unit5 = Unit.a;
                                    i4 = i16;
                                } else {
                                    i4 = i8 + 1;
                                    cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                                }
                                i8 = i4;
                                i5 = 3;
                            }
                            Unit unit6 = Unit.a;
                            i8 = i4;
                            i5 = 3;
                        } else {
                            i4 = i8 + 1;
                            cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                            Unit unit7 = Unit.a;
                            i8 = i4;
                            i5 = 2;
                        }
                    } else {
                        i4 = i8 + 1;
                        cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                        Unit unit8 = Unit.a;
                        i8 = i4;
                        i5 = 1;
                    }
                }
                i7 += i5;
            } else if ((b2 >> 3) == -2) {
                int i17 = i7 + 3;
                if (i3 <= i17) {
                    i4 = i8 + 1;
                    cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                    Unit unit9 = Unit.a;
                    int i18 = i7 + 1;
                    if (i3 <= i18 || (bArr[i18] & 192) != 128) {
                        i8 = i4;
                        i5 = 1;
                    } else {
                        int i19 = i7 + 2;
                        if (i3 <= i19 || (bArr[i19] & 192) != 128) {
                            i8 = i4;
                            i5 = 2;
                        } else {
                            i8 = i4;
                            i5 = 3;
                        }
                    }
                } else {
                    byte b6 = bArr[i7 + 1];
                    if ((b6 & 192) == 128) {
                        byte b7 = bArr[i7 + 2];
                        if ((b7 & 192) == 128) {
                            byte b8 = bArr[i17];
                            if ((b8 & 192) == 128) {
                                int i20 = (b2 << 18) ^ (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12));
                                if (i20 > 1114111) {
                                    i6 = i8 + 1;
                                    cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                                } else if ((55296 > i20 || i20 >= 57344) && i20 >= 65536 && i20 != 65533) {
                                    cArr[i8] = (char) ((i20 >>> 10) + Utf8.HIGH_SURROGATE_HEADER);
                                    cArr[i8 + 1] = (char) ((i20 & 1023) + Utf8.LOG_SURROGATE_HEADER);
                                    i6 = i8 + 2;
                                } else {
                                    i6 = i8 + 1;
                                    cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                                }
                                Unit unit10 = Unit.a;
                                i5 = 4;
                                i8 = i6;
                            } else {
                                i4 = i8 + 1;
                                cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                                Unit unit11 = Unit.a;
                                i8 = i4;
                                i5 = 3;
                            }
                        } else {
                            i4 = i8 + 1;
                            cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                            Unit unit12 = Unit.a;
                            i8 = i4;
                            i5 = 2;
                        }
                    } else {
                        i4 = i8 + 1;
                        cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                        Unit unit13 = Unit.a;
                        i8 = i4;
                        i5 = 1;
                    }
                }
                i7 += i5;
            } else {
                cArr[i8] = Utf8.REPLACEMENT_CHARACTER;
                i7++;
                i8++;
            }
        }
        return d.k(cArr, 0, i8);
    }

    public static /* synthetic */ String commonToUtf8String$default(byte[] bArr, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = bArr.length;
        }
        return commonToUtf8String(bArr, i2, i3);
    }
}
