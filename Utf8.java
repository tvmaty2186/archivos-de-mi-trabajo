package com.applovin.shadow.okio;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.tapjoy.TJAdUnitConstants;
import defpackage.dv9;
import defpackage.gha;
import defpackage.jl5;
import defpackage.js1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\u001a\u0011\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0001H\u0080\b\u001a\u0011\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0007H\u0080\b\u001a4\u0010\u0010\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u0017\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u0018\u001a\u00020\u0001*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u0019\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u001a\u001a\u00020\u0016*\u00020\u001b2\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a4\u0010\u001c\u001a\u00020\u0016*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u00012\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\u0015H\u0080\bø\u0001\u0000\u001a%\u0010\u001d\u001a\u00020\u001e*\u00020\u001b2\b\b\u0002\u0010\u0012\u001a\u00020\u00012\b\b\u0002\u0010\u0013\u001a\u00020\u0001H\u0007¢\u0006\u0002\b\u001f\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0007X\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\tX\u0080T¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006 "}, d2 = {"HIGH_SURROGATE_HEADER", "", "LOG_SURROGATE_HEADER", "MASK_2BYTES", "MASK_3BYTES", "MASK_4BYTES", "REPLACEMENT_BYTE", "", "REPLACEMENT_CHARACTER", "", "REPLACEMENT_CODE_POINT", "isIsoControl", "", "codePoint", "isUtf8Continuation", "byte", "process2Utf8Bytes", "", "beginIndex", "endIndex", "yield", "Lkotlin/Function1;", "", "process3Utf8Bytes", "process4Utf8Bytes", "processUtf16Chars", "processUtf8Bytes", "", "processUtf8CodePoints", "utf8Size", "", TJAdUnitConstants.String.SIZE, "com.applovin.shadow.okio"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class Utf8 {
    public static final int HIGH_SURROGATE_HEADER = 55232;
    public static final int LOG_SURROGATE_HEADER = 56320;
    public static final int MASK_2BYTES = 3968;
    public static final int MASK_3BYTES = -123008;
    public static final int MASK_4BYTES = 3678080;
    public static final byte REPLACEMENT_BYTE = 63;
    public static final char REPLACEMENT_CHARACTER = 65533;
    public static final int REPLACEMENT_CODE_POINT = 65533;

    public static final boolean isIsoControl(int i2) {
        if (i2 < 0 || i2 >= 32) {
            return 127 <= i2 && i2 < 160;
        }
        return true;
    }

    public static final boolean isUtf8Continuation(byte b) {
        return (b & 192) == 128;
    }

    public static final int process2Utf8Bytes(@NotNull byte[] bArr, int i2, int i3, @NotNull Function1<? super Integer, Unit> function1) {
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        bArr.getClass();
        function1.getClass();
        int i4 = i2 + 1;
        if (i3 <= i4) {
            function1.invoke(numValueOf);
            return 1;
        }
        byte b = bArr[i2];
        byte b2 = bArr[i4];
        if ((b2 & 192) != 128) {
            function1.invoke(numValueOf);
            return 1;
        }
        int i5 = (b2 ^ 3968) ^ (b << 6);
        if (i5 < 128) {
            function1.invoke(numValueOf);
            return 2;
        }
        function1.invoke(Integer.valueOf(i5));
        return 2;
    }

    public static final int process3Utf8Bytes(@NotNull byte[] bArr, int i2, int i3, @NotNull Function1<? super Integer, Unit> function1) {
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        bArr.getClass();
        function1.getClass();
        int i4 = i2 + 2;
        if (i3 <= i4) {
            function1.invoke(numValueOf);
            int i5 = i2 + 1;
            return (i3 <= i5 || (bArr[i5] & 192) != 128) ? 1 : 2;
        }
        byte b = bArr[i2];
        byte b2 = bArr[i2 + 1];
        if ((b2 & 192) != 128) {
            function1.invoke(numValueOf);
            return 1;
        }
        byte b3 = bArr[i4];
        if ((b3 & 192) != 128) {
            function1.invoke(numValueOf);
            return 2;
        }
        int i6 = ((b3 ^ (-123008)) ^ (b2 << 6)) ^ (b << 12);
        if (i6 < 2048) {
            function1.invoke(numValueOf);
            return 3;
        }
        if (55296 > i6 || i6 >= 57344) {
            function1.invoke(Integer.valueOf(i6));
            return 3;
        }
        function1.invoke(numValueOf);
        return 3;
    }

    public static final int process4Utf8Bytes(@NotNull byte[] bArr, int i2, int i3, @NotNull Function1<? super Integer, Unit> function1) {
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        bArr.getClass();
        function1.getClass();
        int i4 = i2 + 3;
        if (i3 <= i4) {
            function1.invoke(numValueOf);
            int i5 = i2 + 1;
            if (i3 <= i5 || (bArr[i5] & 192) != 128) {
                return 1;
            }
            int i6 = i2 + 2;
            return (i3 <= i6 || (bArr[i6] & 192) != 128) ? 2 : 3;
        }
        byte b = bArr[i2];
        byte b2 = bArr[i2 + 1];
        if ((b2 & 192) != 128) {
            function1.invoke(numValueOf);
            return 1;
        }
        byte b3 = bArr[i2 + 2];
        if ((b3 & 192) != 128) {
            function1.invoke(numValueOf);
            return 2;
        }
        byte b4 = bArr[i4];
        if ((b4 & 192) != 128) {
            function1.invoke(numValueOf);
            return 3;
        }
        int i7 = (((b4 ^ 3678080) ^ (b3 << 6)) ^ (b2 << 12)) ^ (b << 18);
        if (i7 > 1114111) {
            function1.invoke(numValueOf);
            return 4;
        }
        if (55296 <= i7 && i7 < 57344) {
            function1.invoke(numValueOf);
            return 4;
        }
        if (i7 < 65536) {
            function1.invoke(numValueOf);
            return 4;
        }
        function1.invoke(Integer.valueOf(i7));
        return 4;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    public static final void processUtf16Chars(@NotNull byte[] bArr, int i2, int i3, @NotNull Function1<? super Character, Unit> function1) {
        Character chValueOf = Character.valueOf(REPLACEMENT_CHARACTER);
        bArr.getClass();
        function1.getClass();
        while (i2 < i3) {
            byte b = bArr[i2];
            if (b >= 0) {
                function1.invoke(Character.valueOf((char) b));
                i2++;
                while (i2 < i3) {
                    byte b2 = bArr[i2];
                    if (b2 < 0) {
                        break;
                    }
                    i2++;
                    function1.invoke(Character.valueOf((char) b2));
                }
            } else {
                int i4 = 2;
                if ((b >> 5) == -2) {
                    int i5 = i2 + 1;
                    if (i3 > i5) {
                        byte b3 = bArr[i5];
                        if ((b3 & 192) == 128) {
                            int i6 = (b << 6) ^ (b3 ^ 3968);
                            if (i6 < 128) {
                                function1.invoke(chValueOf);
                            } else {
                                function1.invoke(Character.valueOf((char) i6));
                            }
                            Unit unit = Unit.a;
                        }
                        i2 += i4;
                    }
                    function1.invoke(chValueOf);
                    Unit unit2 = Unit.a;
                    i4 = 1;
                    i2 += i4;
                } else if ((b >> 4) == -2) {
                    int i7 = i2 + 2;
                    if (i3 <= i7) {
                        function1.invoke(chValueOf);
                        Unit unit3 = Unit.a;
                        int i8 = i2 + 1;
                        if (i3 <= i8 || (bArr[i8] & 192) != 128) {
                            i4 = 1;
                        }
                    } else {
                        byte b4 = bArr[i2 + 1];
                        if ((b4 & 192) == 128) {
                            byte b5 = bArr[i7];
                            if ((b5 & 192) == 128) {
                                int i9 = (b << 12) ^ ((b5 ^ (-123008)) ^ (b4 << 6));
                                if (i9 >= 2048 && (55296 > i9 || i9 >= 57344)) {
                                    function1.invoke(Character.valueOf((char) i9));
                                } else {
                                    function1.invoke(chValueOf);
                                }
                                Unit unit4 = Unit.a;
                                i4 = 3;
                            } else {
                                function1.invoke(chValueOf);
                                Unit unit5 = Unit.a;
                            }
                        } else {
                            function1.invoke(chValueOf);
                            Unit unit6 = Unit.a;
                            i4 = 1;
                        }
                    }
                    i2 += i4;
                } else if ((b >> 3) == -2) {
                    int i10 = i2 + 3;
                    if (i3 <= i10) {
                        function1.invoke(chValueOf);
                        Unit unit7 = Unit.a;
                        int i11 = i2 + 1;
                        if (i3 <= i11 || (bArr[i11] & 192) != 128) {
                            i4 = 1;
                        } else {
                            int i12 = i2 + 2;
                            if (i3 > i12 && (bArr[i12] & 192) == 128) {
                                i4 = 3;
                            }
                        }
                    } else {
                        byte b6 = bArr[i2 + 1];
                        if ((b6 & 192) == 128) {
                            byte b7 = bArr[i2 + 2];
                            if ((b7 & 192) == 128) {
                                byte b8 = bArr[i10];
                                if ((b8 & 192) == 128) {
                                    int i13 = (b << 18) ^ (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12));
                                    if (i13 <= 1114111 && ((55296 > i13 || i13 >= 57344) && i13 >= 65536 && i13 != 65533)) {
                                        function1.invoke(Character.valueOf((char) ((i13 >>> 10) + HIGH_SURROGATE_HEADER)));
                                        function1.invoke(Character.valueOf((char) ((i13 & 1023) + LOG_SURROGATE_HEADER)));
                                    } else {
                                        function1.invoke(chValueOf);
                                    }
                                    Unit unit8 = Unit.a;
                                    i4 = 4;
                                } else {
                                    function1.invoke(chValueOf);
                                    Unit unit9 = Unit.a;
                                    i4 = 3;
                                }
                            } else {
                                function1.invoke(chValueOf);
                                Unit unit10 = Unit.a;
                            }
                        } else {
                            function1.invoke(chValueOf);
                            Unit unit11 = Unit.a;
                            i4 = 1;
                        }
                    }
                    i2 += i4;
                } else {
                    function1.invoke(chValueOf);
                    i2++;
                }
            }
        }
    }

    public static final void processUtf8Bytes(@NotNull String str, int i2, int i3, @NotNull Function1<? super Byte, Unit> function1) {
        int i4;
        char cCharAt;
        str.getClass();
        function1.getClass();
        while (i2 < i3) {
            char cCharAt2 = str.charAt(i2);
            if (Intrinsics.c(cCharAt2, 128) < 0) {
                function1.invoke(Byte.valueOf((byte) cCharAt2));
                i2++;
                while (i2 < i3 && Intrinsics.c(str.charAt(i2), 128) < 0) {
                    function1.invoke(Byte.valueOf((byte) str.charAt(i2)));
                    i2++;
                }
            } else {
                if (Intrinsics.c(cCharAt2, VttCssStyle.STYLE_HAS_SHADOW_WIDTH) < 0) {
                    function1.invoke(Byte.valueOf((byte) ((cCharAt2 >> 6) | 192)));
                    function1.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (55296 > cCharAt2 || cCharAt2 >= 57344) {
                    function1.invoke(Byte.valueOf((byte) ((cCharAt2 >> '\f') | 224)));
                    function1.invoke(Byte.valueOf((byte) (((cCharAt2 >> 6) & 63) | 128)));
                    function1.invoke(Byte.valueOf((byte) ((cCharAt2 & '?') | 128)));
                } else if (Intrinsics.c(cCharAt2, 56319) > 0 || i3 <= (i4 = i2 + 1) || 56320 > (cCharAt = str.charAt(i4)) || cCharAt >= 57344) {
                    function1.invoke(Byte.valueOf(REPLACEMENT_BYTE));
                } else {
                    int iCharAt = (str.charAt(i4) + (cCharAt2 << '\n')) - 56613888;
                    function1.invoke(Byte.valueOf((byte) ((iCharAt >> 18) | PsExtractor.VIDEO_STREAM_MASK)));
                    function1.invoke(Byte.valueOf((byte) (((iCharAt >> 12) & 63) | 128)));
                    function1.invoke(Byte.valueOf((byte) (((iCharAt >> 6) & 63) | 128)));
                    function1.invoke(Byte.valueOf((byte) ((iCharAt & 63) | 128)));
                    i2 += 2;
                }
                i2++;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x003e  */
    public static final void processUtf8CodePoints(@NotNull byte[] bArr, int i2, int i3, @NotNull Function1<? super Integer, Unit> function1) {
        Integer numValueOf = Integer.valueOf(REPLACEMENT_CODE_POINT);
        bArr.getClass();
        function1.getClass();
        while (i2 < i3) {
            byte b = bArr[i2];
            if (b >= 0) {
                function1.invoke(Integer.valueOf(b));
                i2++;
                while (i2 < i3) {
                    byte b2 = bArr[i2];
                    if (b2 < 0) {
                        break;
                    }
                    i2++;
                    function1.invoke(Integer.valueOf(b2));
                }
            } else {
                int i4 = 2;
                if ((b >> 5) == -2) {
                    int i5 = i2 + 1;
                    if (i3 > i5) {
                        byte b3 = bArr[i5];
                        if ((b3 & 192) == 128) {
                            int i6 = (b << 6) ^ (b3 ^ 3968);
                            if (i6 < 128) {
                                function1.invoke(numValueOf);
                            } else {
                                function1.invoke(Integer.valueOf(i6));
                            }
                            Unit unit = Unit.a;
                        }
                        i2 += i4;
                    }
                    function1.invoke(numValueOf);
                    Unit unit2 = Unit.a;
                    i4 = 1;
                    i2 += i4;
                } else if ((b >> 4) == -2) {
                    int i7 = i2 + 2;
                    if (i3 <= i7) {
                        function1.invoke(numValueOf);
                        Unit unit3 = Unit.a;
                        int i8 = i2 + 1;
                        if (i3 <= i8 || (bArr[i8] & 192) != 128) {
                            i4 = 1;
                        }
                    } else {
                        byte b4 = bArr[i2 + 1];
                        if ((b4 & 192) == 128) {
                            byte b5 = bArr[i7];
                            if ((b5 & 192) == 128) {
                                int i9 = (b << 12) ^ ((b5 ^ (-123008)) ^ (b4 << 6));
                                if (i9 >= 2048 && (55296 > i9 || i9 >= 57344)) {
                                    function1.invoke(Integer.valueOf(i9));
                                } else {
                                    function1.invoke(numValueOf);
                                }
                                Unit unit4 = Unit.a;
                                i4 = 3;
                            } else {
                                function1.invoke(numValueOf);
                                Unit unit5 = Unit.a;
                            }
                        } else {
                            function1.invoke(numValueOf);
                            Unit unit6 = Unit.a;
                            i4 = 1;
                        }
                    }
                    i2 += i4;
                } else if ((b >> 3) == -2) {
                    int i10 = i2 + 3;
                    if (i3 <= i10) {
                        function1.invoke(numValueOf);
                        Unit unit7 = Unit.a;
                        int i11 = i2 + 1;
                        if (i3 <= i11 || (bArr[i11] & 192) != 128) {
                            i4 = 1;
                        } else {
                            int i12 = i2 + 2;
                            if (i3 > i12 && (bArr[i12] & 192) == 128) {
                                i4 = 3;
                            }
                        }
                    } else {
                        byte b6 = bArr[i2 + 1];
                        if ((b6 & 192) == 128) {
                            byte b7 = bArr[i2 + 2];
                            if ((b7 & 192) == 128) {
                                byte b8 = bArr[i10];
                                if ((b8 & 192) == 128) {
                                    int i13 = (b << 18) ^ (((b8 ^ 3678080) ^ (b7 << 6)) ^ (b6 << 12));
                                    if (i13 <= 1114111 && ((55296 > i13 || i13 >= 57344) && i13 >= 65536)) {
                                        function1.invoke(Integer.valueOf(i13));
                                    } else {
                                        function1.invoke(numValueOf);
                                    }
                                    Unit unit8 = Unit.a;
                                    i4 = 4;
                                } else {
                                    function1.invoke(numValueOf);
                                    Unit unit9 = Unit.a;
                                    i4 = 3;
                                }
                            } else {
                                function1.invoke(numValueOf);
                                Unit unit10 = Unit.a;
                            }
                        } else {
                            function1.invoke(numValueOf);
                            Unit unit11 = Unit.a;
                            i4 = 1;
                        }
                    }
                    i2 += i4;
                } else {
                    function1.invoke(numValueOf);
                    i2++;
                }
            }
        }
    }

    public static final long size(@NotNull String str, int i2, int i3) {
        long j;
        str.getClass();
        long j2 = 0;
        if (i2 < 0) {
            gha.i(dv9.h("beginIndex < 0: ", i2));
            return 0L;
        }
        if (i3 < i2) {
            gha.i(jl5.e(i3, i2, "endIndex < beginIndex: ", " < "));
            return 0L;
        }
        if (i3 > str.length()) {
            gha.g(str.length(), js1.m(i3, "endIndex > string.length: ", " > "));
            return 0L;
        }
        while (i2 < i3) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                j2++;
            } else {
                if (cCharAt < 2048) {
                    j = 2;
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    j = 3;
                } else {
                    int i4 = i2 + 1;
                    char cCharAt2 = i4 < i3 ? str.charAt(i4) : (char) 0;
                    if (cCharAt > 56319 || cCharAt2 < 56320 || cCharAt2 > 57343) {
                        j2++;
                        i2 = i4;
                    } else {
                        j2 += 4;
                        i2 += 2;
                    }
                }
                j2 += j;
            }
            i2++;
        }
        return j2;
    }

    public static /* synthetic */ long size$default(String str, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i2 = 0;
        }
        if ((i4 & 2) != 0) {
            i3 = str.length();
        }
        return size(str, i2, i3);
    }

    public static final long size(@NotNull String str, int i2) {
        str.getClass();
        return size$default(str, i2, 0, 2, null);
    }

    public static final long size(@NotNull String str) {
        str.getClass();
        return size$default(str, 0, 0, 3, null);
    }
}
