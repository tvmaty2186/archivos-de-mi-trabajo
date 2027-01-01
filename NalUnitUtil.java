package com.mbridge.msdk.playercommon.exoplayer2.util;

import defpackage.do3;
import java.nio.ByteBuffer;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class NalUnitUtil {
    public static final int EXTENDED_SAR = 255;
    private static final int H264_NAL_UNIT_TYPE_SEI = 6;
    private static final int H264_NAL_UNIT_TYPE_SPS = 7;
    private static final int H265_NAL_UNIT_TYPE_PREFIX_SEI = 39;
    private static final String TAG = "NalUnitUtil";
    public static final byte[] NAL_START_CODE = {0, 0, 0, 1};
    public static final float[] ASPECT_RATIO_IDC_VALUES = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object scratchEscapePositionsLock = new Object();
    private static int[] scratchEscapePositions = new int[10];

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class PpsData {
        public final boolean bottomFieldPicOrderInFramePresentFlag;
        public final int picParameterSetId;
        public final int seqParameterSetId;

        public PpsData(int i2, int i3, boolean z) {
            this.picParameterSetId = i2;
            this.seqParameterSetId = i3;
            this.bottomFieldPicOrderInFramePresentFlag = z;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class SpsData {
        public final boolean deltaPicOrderAlwaysZeroFlag;
        public final boolean frameMbsOnlyFlag;
        public final int frameNumLength;
        public final int height;
        public final int picOrderCntLsbLength;
        public final int picOrderCountType;
        public final float pixelWidthAspectRatio;
        public final boolean separateColorPlaneFlag;
        public final int seqParameterSetId;
        public final int width;

        public SpsData(int i2, int i3, int i4, float f, boolean z, boolean z2, int i5, int i6, int i7, boolean z3) {
            this.seqParameterSetId = i2;
            this.width = i3;
            this.height = i4;
            this.pixelWidthAspectRatio = f;
            this.separateColorPlaneFlag = z;
            this.frameMbsOnlyFlag = z2;
            this.frameNumLength = i5;
            this.picOrderCountType = i6;
            this.picOrderCntLsbLength = i7;
            this.deltaPicOrderAlwaysZeroFlag = z3;
        }
    }

    private NalUnitUtil() {
    }

    public static void clearPrefixFlags(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    public static void discardToSps(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int i4 = i2 + 1;
            if (i4 >= iPosition) {
                byteBuffer.clear();
                return;
            }
            int i5 = byteBuffer.get(i2) & 255;
            if (i3 == 3) {
                if (i5 == 1 && (byteBuffer.get(i4) & 31) == 7) {
                    ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                    byteBufferDuplicate.position(i2 - 3);
                    byteBufferDuplicate.limit(iPosition);
                    byteBuffer.position(0);
                    byteBuffer.put(byteBufferDuplicate);
                    return;
                }
            } else if (i5 == 0) {
                i3++;
            }
            if (i5 != 0) {
                i3 = 0;
            }
            i2 = i4;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0094, code lost:
    
        r9 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int findNalUnit(byte[] r8, int r9, int r10, boolean[] r11) {
        /*
            int r0 = r10 - r9
            r1 = 0
            r2 = 1
            if (r0 < 0) goto L8
            r3 = r2
            goto L9
        L8:
            r3 = r1
        L9:
            com.mbridge.msdk.playercommon.exoplayer2.util.Assertions.checkState(r3)
            if (r0 != 0) goto L10
            goto Lba
        L10:
            r3 = 2
            if (r11 == 0) goto L41
            boolean r4 = r11[r1]
            if (r4 == 0) goto L1d
            clearPrefixFlags(r11)
            int r9 = r9 + (-3)
            return r9
        L1d:
            if (r0 <= r2) goto L2c
            boolean r4 = r11[r2]
            if (r4 == 0) goto L2c
            r4 = r8[r9]
            if (r4 != r2) goto L2c
            clearPrefixFlags(r11)
            int r9 = r9 - r3
            return r9
        L2c:
            if (r0 <= r3) goto L41
            boolean r4 = r11[r3]
            if (r4 == 0) goto L41
            r4 = r8[r9]
            if (r4 != 0) goto L41
            int r4 = r9 + 1
            r4 = r8[r4]
            if (r4 != r2) goto L41
            clearPrefixFlags(r11)
            int r9 = r9 - r2
            return r9
        L41:
            int r4 = r10 + (-1)
            int r9 = r9 + r3
        L44:
            if (r9 >= r4) goto L66
            r5 = r8[r9]
            r6 = r5 & 254(0xfe, float:3.56E-43)
            if (r6 == 0) goto L4d
            goto L63
        L4d:
            int r6 = r9 + (-2)
            r7 = r8[r6]
            if (r7 != 0) goto L61
            int r7 = r9 + (-1)
            r7 = r8[r7]
            if (r7 != 0) goto L61
            if (r5 != r2) goto L61
            if (r11 == 0) goto L60
            clearPrefixFlags(r11)
        L60:
            return r6
        L61:
            int r9 = r9 + (-2)
        L63:
            int r9 = r9 + 3
            goto L44
        L66:
            if (r11 == 0) goto Lba
            if (r0 <= r3) goto L7b
            int r9 = r10 + (-3)
            r9 = r8[r9]
            if (r9 != 0) goto L96
            int r9 = r10 + (-2)
            r9 = r8[r9]
            if (r9 != 0) goto L96
            r9 = r8[r4]
            if (r9 != r2) goto L96
            goto L94
        L7b:
            if (r0 != r3) goto L8c
            boolean r9 = r11[r3]
            if (r9 == 0) goto L96
            int r9 = r10 + (-2)
            r9 = r8[r9]
            if (r9 != 0) goto L96
            r9 = r8[r4]
            if (r9 != r2) goto L96
            goto L94
        L8c:
            boolean r9 = r11[r2]
            if (r9 == 0) goto L96
            r9 = r8[r4]
            if (r9 != r2) goto L96
        L94:
            r9 = r2
            goto L97
        L96:
            r9 = r1
        L97:
            r11[r1] = r9
            if (r0 <= r2) goto La6
            int r9 = r10 + (-2)
            r9 = r8[r9]
            if (r9 != 0) goto Lb0
            r9 = r8[r4]
            if (r9 != 0) goto Lb0
            goto Lae
        La6:
            boolean r9 = r11[r3]
            if (r9 == 0) goto Lb0
            r9 = r8[r4]
            if (r9 != 0) goto Lb0
        Lae:
            r9 = r2
            goto Lb1
        Lb0:
            r9 = r1
        Lb1:
            r11[r2] = r9
            r8 = r8[r4]
            if (r8 != 0) goto Lb8
            r1 = r2
        Lb8:
            r11[r3] = r1
        Lba:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.playercommon.exoplayer2.util.NalUnitUtil.findNalUnit(byte[], int, int, boolean[]):int");
    }

    private static int findNextUnescapeIndex(byte[] bArr, int i2, int i3) {
        while (i2 < i3 - 2) {
            if (bArr[i2] == 0 && bArr[i2 + 1] == 0 && bArr[i2 + 2] == 3) {
                return i2;
            }
            i2++;
        }
        return i3;
    }

    public static int getH265NalUnitType(byte[] bArr, int i2) {
        return (bArr[i2 + 3] & 126) >> 1;
    }

    public static int getNalUnitType(byte[] bArr, int i2) {
        return bArr[i2 + 3] & 31;
    }

    public static boolean isNalUnitSei(String str, byte b) {
        return ("video/avc".equals(str) && (b & 31) == 6) || ("video/hevc".equals(str) && ((b & 126) >> 1) == 39);
    }

    public static PpsData parsePpsNalUnit(byte[] bArr, int i2, int i3) {
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i2, i3);
        parsableNalUnitBitArray.skipBits(8);
        int unsignedExpGolombCodedInt = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        int unsignedExpGolombCodedInt2 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        parsableNalUnitBitArray.skipBit();
        return new PpsData(unsignedExpGolombCodedInt, unsignedExpGolombCodedInt2, parsableNalUnitBitArray.readBit());
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:67:0x0103  */
    /* JADX WARN: Code duplicated, block: B:70:0x0109  */
    /* JADX WARN: Code duplicated, block: B:87:0x014a  */
    /* JADX WARN: Instruction removed from duplicated block: B:63:0x00fb, please report this as an issue */
    public static SpsData parseSpsNalUnit(byte[] bArr, int i2, int i3) {
        int unsignedExpGolombCodedInt;
        boolean z;
        int unsignedExpGolombCodedInt2;
        boolean z2;
        boolean bit;
        int i4;
        int iA;
        int iA2;
        float f;
        int i5;
        int i6;
        ParsableNalUnitBitArray parsableNalUnitBitArray = new ParsableNalUnitBitArray(bArr, i2, i3);
        parsableNalUnitBitArray.skipBits(8);
        int bits = parsableNalUnitBitArray.readBits(8);
        parsableNalUnitBitArray.skipBits(16);
        int unsignedExpGolombCodedInt3 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        if (bits == 100 || bits == 110 || bits == 122 || bits == 244 || bits == 44 || bits == 83 || bits == 86 || bits == 118 || bits == 128 || bits == 138) {
            unsignedExpGolombCodedInt = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            boolean bit2 = unsignedExpGolombCodedInt == 3 ? parsableNalUnitBitArray.readBit() : false;
            parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            parsableNalUnitBitArray.skipBit();
            if (parsableNalUnitBitArray.readBit()) {
                int i7 = unsignedExpGolombCodedInt != 3 ? 8 : 12;
                int i8 = 0;
                while (i8 < i7) {
                    if (parsableNalUnitBitArray.readBit()) {
                        skipScalingList(parsableNalUnitBitArray, i8 < 6 ? 16 : 64);
                    }
                    i8++;
                }
            }
            z = bit2;
        } else {
            unsignedExpGolombCodedInt = 1;
            z = false;
        }
        int unsignedExpGolombCodedInt4 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 4;
        int unsignedExpGolombCodedInt5 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        if (unsignedExpGolombCodedInt5 != 0) {
            if (unsignedExpGolombCodedInt5 == 1) {
                boolean bit3 = parsableNalUnitBitArray.readBit();
                parsableNalUnitBitArray.readSignedExpGolombCodedInt();
                parsableNalUnitBitArray.readSignedExpGolombCodedInt();
                long unsignedExpGolombCodedInt6 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                z = z;
                for (int i9 = 0; i9 < unsignedExpGolombCodedInt6; i9++) {
                    parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                }
                z2 = bit3;
                unsignedExpGolombCodedInt2 = 0;
            } else {
                unsignedExpGolombCodedInt2 = 0;
            }
            parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            parsableNalUnitBitArray.skipBit();
            int unsignedExpGolombCodedInt7 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 1;
            int unsignedExpGolombCodedInt8 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 1;
            bit = parsableNalUnitBitArray.readBit();
            i4 = 2 - (bit ? 1 : 0);
            int i10 = unsignedExpGolombCodedInt8 * i4;
            if (!bit) {
                parsableNalUnitBitArray.skipBit();
            }
            parsableNalUnitBitArray.skipBit();
            iA = unsignedExpGolombCodedInt7 * 16;
            iA2 = i10 * 16;
            if (parsableNalUnitBitArray.readBit()) {
                int unsignedExpGolombCodedInt9 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt10 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt11 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                int unsignedExpGolombCodedInt12 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
                if (unsignedExpGolombCodedInt == 0) {
                    i6 = 1;
                } else {
                    if (unsignedExpGolombCodedInt == 3) {
                        i5 = 1;
                    } else {
                        i5 = 2;
                    }
                    i4 *= unsignedExpGolombCodedInt != 1 ? 1 : 2;
                    i6 = i5;
                }
                iA = do3.a(unsignedExpGolombCodedInt9, unsignedExpGolombCodedInt10, i6, iA);
                iA2 = do3.a(unsignedExpGolombCodedInt11, unsignedExpGolombCodedInt12, i4, iA2);
            }
            int i11 = iA;
            int i12 = iA2;
            if (parsableNalUnitBitArray.readBit() || !parsableNalUnitBitArray.readBit()) {
                f = 1.0f;
            } else {
                int bits2 = parsableNalUnitBitArray.readBits(8);
                if (bits2 == 255) {
                    int bits3 = parsableNalUnitBitArray.readBits(16);
                    int bits4 = parsableNalUnitBitArray.readBits(16);
                    if (bits3 == 0 || bits4 == 0) {
                        f = 1.0f;
                    } else {
                        f = bits3 / bits4;
                    }
                } else {
                    float[] fArr = ASPECT_RATIO_IDC_VALUES;
                    if (bits2 < fArr.length) {
                        f = fArr[bits2];
                    } else {
                        f = 1.0f;
                    }
                }
            }
            return new SpsData(unsignedExpGolombCodedInt3, i11, i12, f, z, bit, unsignedExpGolombCodedInt4, unsignedExpGolombCodedInt5, unsignedExpGolombCodedInt2, z2);
        }
        unsignedExpGolombCodedInt2 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 4;
        z2 = false;
        parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
        parsableNalUnitBitArray.skipBit();
        int unsignedExpGolombCodedInt13 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 1;
        int unsignedExpGolombCodedInt14 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt() + 1;
        bit = parsableNalUnitBitArray.readBit();
        i4 = 2 - (bit ? 1 : 0);
        int i13 = unsignedExpGolombCodedInt14 * i4;
        if (!bit) {
            parsableNalUnitBitArray.skipBit();
        }
        parsableNalUnitBitArray.skipBit();
        iA = unsignedExpGolombCodedInt13 * 16;
        iA2 = i13 * 16;
        if (parsableNalUnitBitArray.readBit()) {
            int unsignedExpGolombCodedInt15 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt16 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt17 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            int unsignedExpGolombCodedInt18 = parsableNalUnitBitArray.readUnsignedExpGolombCodedInt();
            if (unsignedExpGolombCodedInt == 0) {
                i6 = 1;
            } else {
                if (unsignedExpGolombCodedInt == 3) {
                    i5 = 1;
                } else {
                    i5 = 2;
                }
                i4 *= unsignedExpGolombCodedInt != 1 ? 1 : 2;
                i6 = i5;
            }
            iA = do3.a(unsignedExpGolombCodedInt15, unsignedExpGolombCodedInt16, i6, iA);
            iA2 = do3.a(unsignedExpGolombCodedInt17, unsignedExpGolombCodedInt18, i4, iA2);
        }
        int i14 = iA;
        int i15 = iA2;
        if (parsableNalUnitBitArray.readBit()) {
            f = 1.0f;
        } else {
            f = 1.0f;
        }
        return new SpsData(unsignedExpGolombCodedInt3, i14, i15, f, z, bit, unsignedExpGolombCodedInt4, unsignedExpGolombCodedInt5, unsignedExpGolombCodedInt2, z2);
    }

    private static void skipScalingList(ParsableNalUnitBitArray parsableNalUnitBitArray, int i2) {
        int signedExpGolombCodedInt = 8;
        int i3 = 8;
        for (int i4 = 0; i4 < i2; i4++) {
            if (signedExpGolombCodedInt != 0) {
                signedExpGolombCodedInt = ((parsableNalUnitBitArray.readSignedExpGolombCodedInt() + i3) + 256) % 256;
            }
            if (signedExpGolombCodedInt != 0) {
                i3 = signedExpGolombCodedInt;
            }
        }
    }

    public static int unescapeStream(byte[] bArr, int i2) {
        int i3;
        synchronized (scratchEscapePositionsLock) {
            int iFindNextUnescapeIndex = 0;
            int i4 = 0;
            while (iFindNextUnescapeIndex < i2) {
                try {
                    iFindNextUnescapeIndex = findNextUnescapeIndex(bArr, iFindNextUnescapeIndex, i2);
                    if (iFindNextUnescapeIndex < i2) {
                        int[] iArr = scratchEscapePositions;
                        if (iArr.length <= i4) {
                            scratchEscapePositions = Arrays.copyOf(iArr, iArr.length * 2);
                        }
                        scratchEscapePositions[i4] = iFindNextUnescapeIndex;
                        iFindNextUnescapeIndex += 3;
                        i4++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            i3 = i2 - i4;
            int i5 = 0;
            int i6 = 0;
            for (int i7 = 0; i7 < i4; i7++) {
                int i8 = scratchEscapePositions[i7] - i5;
                System.arraycopy(bArr, i5, bArr, i6, i8);
                int i9 = i6 + i8;
                int i10 = i9 + 1;
                bArr[i9] = 0;
                i6 = i9 + 2;
                bArr[i10] = 0;
                i5 += i8 + 3;
            }
            System.arraycopy(bArr, i5, bArr, i6, i3 - i6);
        }
        return i3;
    }
}
