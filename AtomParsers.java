package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import android.util.Pair;
import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.Format;
import com.mbridge.msdk.playercommon.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.audio.Ac3Util;
import com.mbridge.msdk.playercommon.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.GaplessInfoHolder;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.metadata.Metadata;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.CodecSpecificDataUtil;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.video.AvcConfig;
import com.mbridge.msdk.playercommon.exoplayer2.video.HevcConfig;
import defpackage.gha;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
final class AtomParsers {
    private static final int MAX_GAPLESS_TRIM_SIZE_SAMPLES = 3;
    private static final String TAG = "AtomParsers";
    private static final int TYPE_vide = Util.getIntegerCodeForString("vide");
    private static final int TYPE_soun = Util.getIntegerCodeForString("soun");
    private static final int TYPE_text = Util.getIntegerCodeForString("text");
    private static final int TYPE_sbtl = Util.getIntegerCodeForString("sbtl");
    private static final int TYPE_subt = Util.getIntegerCodeForString("subt");
    private static final int TYPE_clcp = Util.getIntegerCodeForString("clcp");
    private static final int TYPE_meta = Util.getIntegerCodeForString("meta");

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class ChunkIterator {
        private final ParsableByteArray chunkOffsets;
        private final boolean chunkOffsetsAreLongs;
        public int index;
        public final int length;
        private int nextSamplesPerChunkChangeIndex;
        public int numSamples;
        public long offset;
        private int remainingSamplesPerChunkChanges;
        private final ParsableByteArray stsc;

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z) {
            this.stsc = parsableByteArray;
            this.chunkOffsets = parsableByteArray2;
            this.chunkOffsetsAreLongs = z;
            parsableByteArray2.setPosition(12);
            this.length = parsableByteArray2.readUnsignedIntToInt();
            parsableByteArray.setPosition(12);
            this.remainingSamplesPerChunkChanges = parsableByteArray.readUnsignedIntToInt();
            Assertions.checkState(parsableByteArray.readInt() == 1, "first_chunk must be 1");
            this.index = -1;
        }

        public boolean moveNext() {
            int i2 = this.index + 1;
            this.index = i2;
            if (i2 == this.length) {
                return false;
            }
            boolean z = this.chunkOffsetsAreLongs;
            ParsableByteArray parsableByteArray = this.chunkOffsets;
            this.offset = z ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
            if (this.index == this.nextSamplesPerChunkChangeIndex) {
                this.numSamples = this.stsc.readUnsignedIntToInt();
                this.stsc.skipBytes(4);
                int i3 = this.remainingSamplesPerChunkChanges - 1;
                this.remainingSamplesPerChunkChanges = i3;
                this.nextSamplesPerChunkChangeIndex = i3 > 0 ? this.stsc.readUnsignedIntToInt() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface SampleSizeBox {
        int getSampleCount();

        boolean isFixedSampleSize();

        int readNextSampleSize();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class StsdData {
        public static final int STSD_HEADER_SIZE = 8;
        public Format format;
        public int nalUnitLengthFieldLength;
        public int requiredSampleTransformation = 0;
        public final TrackEncryptionBox[] trackEncryptionBoxes;

        public StsdData(int i2) {
            this.trackEncryptionBoxes = new TrackEncryptionBox[i2];
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class StszSampleSizeBox implements SampleSizeBox {
        private final ParsableByteArray data;
        private final int fixedSampleSize;
        private final int sampleCount;

        public StszSampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fixedSampleSize = parsableByteArray.readUnsignedIntToInt();
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public boolean isFixedSampleSize() {
            return this.fixedSampleSize != 0;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i2 = this.fixedSampleSize;
            return i2 == 0 ? this.data.readUnsignedIntToInt() : i2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class Stz2SampleSizeBox implements SampleSizeBox {
        private int currentByte;
        private final ParsableByteArray data;
        private final int fieldSize;
        private final int sampleCount;
        private int sampleIndex;

        public Stz2SampleSizeBox(Atom.LeafAtom leafAtom) {
            ParsableByteArray parsableByteArray = leafAtom.data;
            this.data = parsableByteArray;
            parsableByteArray.setPosition(12);
            this.fieldSize = parsableByteArray.readUnsignedIntToInt() & 255;
            this.sampleCount = parsableByteArray.readUnsignedIntToInt();
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int getSampleCount() {
            return this.sampleCount;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public boolean isFixedSampleSize() {
            return false;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        public int readNextSampleSize() {
            int i2 = this.fieldSize;
            if (i2 == 8) {
                return this.data.readUnsignedByte();
            }
            if (i2 == 16) {
                return this.data.readUnsignedShort();
            }
            int i3 = this.sampleIndex;
            this.sampleIndex = i3 + 1;
            if (i3 % 2 != 0) {
                return this.currentByte & 15;
            }
            int unsignedByte = this.data.readUnsignedByte();
            this.currentByte = unsignedByte;
            return (unsignedByte & PsExtractor.VIDEO_STREAM_MASK) >> 4;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class TkhdData {
        private final long duration;
        private final int id;
        private final int rotationDegrees;

        public TkhdData(int i2, long j, int i3) {
            this.id = i2;
            this.duration = j;
            this.rotationDegrees = i3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class UnhandledEditListException extends ParserException {
    }

    private AtomParsers() {
    }

    private static boolean canApplyEditWithGaplessInfo(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[Util.constrainValue(3, 0, length)] && jArr[Util.constrainValue(jArr.length - 3, 0, length)] < j3 && j3 <= j;
    }

    private static int findEsdsPosition(ParsableByteArray parsableByteArray, int i2, int i3) {
        int position = parsableByteArray.getPosition();
        while (position - i2 < i3) {
            parsableByteArray.setPosition(position);
            int i4 = parsableByteArray.readInt();
            Assertions.checkArgument(i4 > 0, "childAtomSize should be positive");
            if (parsableByteArray.readInt() == Atom.TYPE_esds) {
                return position;
            }
            position += i4;
        }
        return -1;
    }

    private static void parseAudioSampleEntry(ParsableByteArray parsableByteArray, int i2, int i3, int i4, int i5, String str, boolean z, DrmInitData drmInitData, StsdData stsdData, int i6) throws ParserException {
        int unsignedShort;
        int unsignedFixedPoint1616;
        int unsignedIntToInt;
        String str2;
        int i7;
        DrmInitData drmInitData2;
        int i8;
        String str3;
        int i9;
        boolean z2;
        int i10;
        int i11 = i3;
        int i12 = i4;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        parsableByteArray.setPosition(i11 + 16);
        if (z) {
            unsignedShort = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
        } else {
            parsableByteArray.skipBytes(8);
            unsignedShort = 0;
        }
        int i13 = 2;
        boolean z3 = true;
        if (unsignedShort == 0 || unsignedShort == 1) {
            int unsignedShort2 = parsableByteArray.readUnsignedShort();
            parsableByteArray.skipBytes(6);
            unsignedFixedPoint1616 = parsableByteArray.readUnsignedFixedPoint1616();
            if (unsignedShort == 1) {
                parsableByteArray.skipBytes(16);
            }
            unsignedIntToInt = unsignedShort2;
        } else {
            if (unsignedShort != 2) {
                return;
            }
            parsableByteArray.skipBytes(16);
            unsignedFixedPoint1616 = (int) Math.round(parsableByteArray.readDouble());
            unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
            parsableByteArray.skipBytes(20);
        }
        int position = parsableByteArray.getPosition();
        int iIntValue = i2;
        if (iIntValue == Atom.TYPE_enca) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i11, i12);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData.trackEncryptionBoxes[i6] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        DrmInitData drmInitData3 = drmInitDataCopyWithSchemeType;
        int i14 = Atom.TYPE_ac_3;
        String str4 = MimeTypes.AUDIO_RAW;
        if (iIntValue == i14) {
            str2 = MimeTypes.AUDIO_AC3;
        } else if (iIntValue == Atom.TYPE_ec_3) {
            str2 = MimeTypes.AUDIO_E_AC3;
        } else if (iIntValue == Atom.TYPE_dtsc) {
            str2 = MimeTypes.AUDIO_DTS;
        } else if (iIntValue == Atom.TYPE_dtsh || iIntValue == Atom.TYPE_dtsl) {
            str2 = MimeTypes.AUDIO_DTS_HD;
        } else if (iIntValue == Atom.TYPE_dtse) {
            str2 = MimeTypes.AUDIO_DTS_EXPRESS;
        } else if (iIntValue == Atom.TYPE_samr) {
            str2 = MimeTypes.AUDIO_AMR_NB;
        } else if (iIntValue == Atom.TYPE_sawb) {
            str2 = MimeTypes.AUDIO_AMR_WB;
        } else if (iIntValue == Atom.TYPE_lpcm || iIntValue == Atom.TYPE_sowt) {
            str2 = MimeTypes.AUDIO_RAW;
        } else if (iIntValue == Atom.TYPE__mp3) {
            str2 = MimeTypes.AUDIO_MPEG;
        } else {
            str2 = iIntValue == Atom.TYPE_alac ? MimeTypes.AUDIO_ALAC : null;
        }
        int i15 = unsignedFixedPoint1616;
        String str5 = str2;
        int i16 = i15;
        int iIntValue2 = unsignedIntToInt;
        int i17 = position;
        byte[] bArr = null;
        while (i17 - i11 < i12) {
            parsableByteArray.setPosition(i17);
            int i18 = parsableByteArray.readInt();
            Assertions.checkArgument(i18 > 0 ? z3 : false, "childAtomSize should be positive");
            int i19 = parsableByteArray.readInt();
            int i20 = Atom.TYPE_esds;
            if (i19 == i20 || (z && i19 == Atom.TYPE_wave)) {
                i7 = i17;
                drmInitData2 = drmInitData3;
                i8 = i18;
                str3 = str4;
                i9 = 2;
                z2 = true;
                i10 = i16;
                int iFindEsdsPosition = i19 == i20 ? i7 : findEsdsPosition(parsableByteArray, i7, i8);
                if (iFindEsdsPosition != -1) {
                    Pair<String, byte[]> esdsFromParent = parseEsdsFromParent(parsableByteArray, iFindEsdsPosition);
                    str5 = (String) esdsFromParent.first;
                    bArr = (byte[]) esdsFromParent.second;
                    if (MimeTypes.AUDIO_AAC.equals(str5)) {
                        Pair<Integer, Integer> aacAudioSpecificConfig = CodecSpecificDataUtil.parseAacAudioSpecificConfig(bArr);
                        int iIntValue3 = ((Integer) aacAudioSpecificConfig.first).intValue();
                        iIntValue2 = ((Integer) aacAudioSpecificConfig.second).intValue();
                        i16 = iIntValue3;
                    }
                }
                i17 = i8 + i7;
                str4 = str3;
                drmInitData3 = drmInitData2;
                i13 = i9;
                z3 = z2;
                i11 = i3;
                i12 = i4;
            } else {
                if (i19 == Atom.TYPE_dac3) {
                    parsableByteArray.setPosition(i17 + 8);
                    stsdData.format = Ac3Util.parseAc3AnnexFFormat(parsableByteArray, Integer.toString(i5), str, drmInitData3);
                } else if (i19 == Atom.TYPE_dec3) {
                    parsableByteArray.setPosition(i17 + 8);
                    stsdData.format = Ac3Util.parseEAc3AnnexFFormat(parsableByteArray, Integer.toString(i5), str, drmInitData3);
                } else if (i19 == Atom.TYPE_ddts) {
                    drmInitData2 = drmInitData3;
                    i10 = i16;
                    i7 = i17;
                    i8 = i18;
                    str3 = str4;
                    i9 = 2;
                    z2 = true;
                    stsdData.format = Format.createAudioSampleFormat(Integer.toString(i5), str5, null, -1, -1, iIntValue2, i10, null, drmInitData2, 0, str);
                } else {
                    i7 = i17;
                    drmInitData2 = drmInitData3;
                    i8 = i18;
                    str3 = str4;
                    i9 = 2;
                    z2 = true;
                    i10 = i16;
                    if (i19 == Atom.TYPE_alac) {
                        byte[] bArr2 = new byte[i8];
                        parsableByteArray.setPosition(i7);
                        parsableByteArray.readBytes(bArr2, 0, i8);
                        bArr = bArr2;
                    }
                }
                i7 = i17;
                drmInitData2 = drmInitData3;
                i8 = i18;
                str3 = str4;
                i9 = 2;
                z2 = true;
                i10 = i16;
            }
            i16 = i10;
            i17 = i8 + i7;
            str4 = str3;
            drmInitData3 = drmInitData2;
            i13 = i9;
            z3 = z2;
            i11 = i3;
            i12 = i4;
        }
        int i21 = i13;
        DrmInitData drmInitData4 = drmInitData3;
        String str6 = str4;
        int i22 = i16;
        if (stsdData.format != null || str5 == null) {
            return;
        }
        stsdData.format = Format.createAudioSampleFormat(Integer.toString(i5), str5, null, -1, -1, iIntValue2, i22, str6.equals(str5) ? i21 : -1, bArr != null ? Collections.singletonList(bArr) : null, drmInitData4, 0, str);
    }

    public static Pair<Integer, TrackEncryptionBox> parseCommonEncryptionSinfFromParent(ParsableByteArray parsableByteArray, int i2, int i3) {
        int i4 = i2 + 8;
        int i5 = -1;
        int i6 = 0;
        String string = null;
        Integer numValueOf = null;
        while (i4 - i2 < i3) {
            parsableByteArray.setPosition(i4);
            int i7 = parsableByteArray.readInt();
            int i8 = parsableByteArray.readInt();
            if (i8 == Atom.TYPE_frma) {
                numValueOf = Integer.valueOf(parsableByteArray.readInt());
            } else if (i8 == Atom.TYPE_schm) {
                parsableByteArray.skipBytes(4);
                string = parsableByteArray.readString(4);
            } else if (i8 == Atom.TYPE_schi) {
                i5 = i4;
                i6 = i7;
            }
            i4 += i7;
        }
        if (!C.CENC_TYPE_cenc.equals(string) && !C.CENC_TYPE_cbc1.equals(string) && !C.CENC_TYPE_cens.equals(string) && !C.CENC_TYPE_cbcs.equals(string)) {
            return null;
        }
        Assertions.checkArgument(numValueOf != null, "frma atom is mandatory");
        Assertions.checkArgument(i5 != -1, "schi atom is mandatory");
        TrackEncryptionBox schiFromParent = parseSchiFromParent(parsableByteArray, i5, i6, string);
        Assertions.checkArgument(schiFromParent != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, schiFromParent);
    }

    private static Pair<long[], long[]> parseEdts(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom leafAtomOfType;
        if (containerAtom == null || (leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_elst)) == null) {
            return Pair.create(null, null);
        }
        ParsableByteArray parsableByteArray = leafAtomOfType.data;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        int unsignedIntToInt = parsableByteArray.readUnsignedIntToInt();
        long[] jArr = new long[unsignedIntToInt];
        long[] jArr2 = new long[unsignedIntToInt];
        for (int i2 = 0; i2 < unsignedIntToInt; i2++) {
            jArr[i2] = fullAtomVersion == 1 ? parsableByteArray.readUnsignedLongToLong() : parsableByteArray.readUnsignedInt();
            jArr2[i2] = fullAtomVersion == 1 ? parsableByteArray.readLong() : parsableByteArray.readInt();
            if (parsableByteArray.readShort() != 1) {
                zg0.p("Unsupported media rate.");
                return null;
            }
            parsableByteArray.skipBytes(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static Pair<String, byte[]> parseEsdsFromParent(ParsableByteArray parsableByteArray, int i2) {
        parsableByteArray.setPosition(i2 + 12);
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        parsableByteArray.skipBytes(2);
        int unsignedByte = parsableByteArray.readUnsignedByte();
        if ((unsignedByte & 128) != 0) {
            parsableByteArray.skipBytes(2);
        }
        if ((unsignedByte & 64) != 0) {
            parsableByteArray.skipBytes(parsableByteArray.readUnsignedShort());
        }
        if ((unsignedByte & 32) != 0) {
            parsableByteArray.skipBytes(2);
        }
        parsableByteArray.skipBytes(1);
        parseExpandableClassSize(parsableByteArray);
        String mimeTypeFromMp4ObjectType = MimeTypes.getMimeTypeFromMp4ObjectType(parsableByteArray.readUnsignedByte());
        if (MimeTypes.AUDIO_MPEG.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS.equals(mimeTypeFromMp4ObjectType) || MimeTypes.AUDIO_DTS_HD.equals(mimeTypeFromMp4ObjectType)) {
            return Pair.create(mimeTypeFromMp4ObjectType, null);
        }
        parsableByteArray.skipBytes(12);
        parsableByteArray.skipBytes(1);
        int expandableClassSize = parseExpandableClassSize(parsableByteArray);
        byte[] bArr = new byte[expandableClassSize];
        parsableByteArray.readBytes(bArr, 0, expandableClassSize);
        return Pair.create(mimeTypeFromMp4ObjectType, bArr);
    }

    private static int parseExpandableClassSize(ParsableByteArray parsableByteArray) {
        int unsignedByte = parsableByteArray.readUnsignedByte();
        int i2 = unsignedByte & 127;
        while ((unsignedByte & 128) == 128) {
            unsignedByte = parsableByteArray.readUnsignedByte();
            i2 = (i2 << 7) | (unsignedByte & 127);
        }
        return i2;
    }

    private static int parseHdlr(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(16);
        int i2 = parsableByteArray.readInt();
        if (i2 == TYPE_soun) {
            return 1;
        }
        if (i2 == TYPE_vide) {
            return 2;
        }
        if (i2 == TYPE_text || i2 == TYPE_sbtl || i2 == TYPE_subt || i2 == TYPE_clcp) {
            return 3;
        }
        return i2 == TYPE_meta ? 4 : -1;
    }

    private static Metadata parseIlst(ParsableByteArray parsableByteArray, int i2) {
        parsableByteArray.skipBytes(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.getPosition() < i2) {
            Metadata.Entry ilstElement = MetadataUtil.parseIlstElement(parsableByteArray);
            if (ilstElement != null) {
                arrayList.add(ilstElement);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static Pair<Long, String> parseMdhd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        long unsignedInt = parsableByteArray.readUnsignedInt();
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 4 : 8);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        return Pair.create(Long.valueOf(unsignedInt), "" + ((char) (((unsignedShort >> 10) & 31) + 96)) + ((char) (((unsignedShort >> 5) & 31) + 96)) + ((char) ((unsignedShort & 31) + 96)));
    }

    private static Metadata parseMetaAtom(ParsableByteArray parsableByteArray, int i2) {
        parsableByteArray.skipBytes(12);
        while (parsableByteArray.getPosition() < i2) {
            int position = parsableByteArray.getPosition();
            int i3 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_ilst) {
                parsableByteArray.setPosition(position);
                return parseIlst(parsableByteArray, position + i3);
            }
            parsableByteArray.skipBytes(i3 - 8);
        }
        return null;
    }

    private static long parseMvhd(ParsableByteArray parsableByteArray) {
        parsableByteArray.setPosition(8);
        parsableByteArray.skipBytes(Atom.parseFullAtomVersion(parsableByteArray.readInt()) != 0 ? 16 : 8);
        return parsableByteArray.readUnsignedInt();
    }

    private static float parsePaspFromParent(ParsableByteArray parsableByteArray, int i2) {
        parsableByteArray.setPosition(i2 + 8);
        return parsableByteArray.readUnsignedIntToInt() / parsableByteArray.readUnsignedIntToInt();
    }

    private static byte[] parseProjFromParent(ParsableByteArray parsableByteArray, int i2, int i3) {
        int i4 = i2 + 8;
        while (i4 - i2 < i3) {
            parsableByteArray.setPosition(i4);
            int i5 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_proj) {
                return Arrays.copyOfRange(parsableByteArray.data, i4, i5 + i4);
            }
            i4 += i5;
        }
        return null;
    }

    private static Pair<Integer, TrackEncryptionBox> parseSampleEntryEncryptionData(ParsableByteArray parsableByteArray, int i2, int i3) {
        Pair<Integer, TrackEncryptionBox> commonEncryptionSinfFromParent;
        int position = parsableByteArray.getPosition();
        while (position - i2 < i3) {
            parsableByteArray.setPosition(position);
            int i4 = parsableByteArray.readInt();
            Assertions.checkArgument(i4 > 0, "childAtomSize should be positive");
            if (parsableByteArray.readInt() == Atom.TYPE_sinf && (commonEncryptionSinfFromParent = parseCommonEncryptionSinfFromParent(parsableByteArray, position, i4)) != null) {
                return commonEncryptionSinfFromParent;
            }
            position += i4;
        }
        return null;
    }

    private static TrackEncryptionBox parseSchiFromParent(ParsableByteArray parsableByteArray, int i2, int i3, String str) {
        int i4;
        int i5;
        int i6 = i2 + 8;
        while (true) {
            byte[] bArr = null;
            if (i6 - i2 >= i3) {
                return null;
            }
            parsableByteArray.setPosition(i6);
            int i7 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_tenc) {
                int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
                parsableByteArray.skipBytes(1);
                if (fullAtomVersion == 0) {
                    parsableByteArray.skipBytes(1);
                    i5 = 0;
                    i4 = 0;
                } else {
                    int unsignedByte = parsableByteArray.readUnsignedByte();
                    i4 = unsignedByte & 15;
                    i5 = (unsignedByte & PsExtractor.VIDEO_STREAM_MASK) >> 4;
                }
                boolean z = parsableByteArray.readUnsignedByte() == 1;
                int unsignedByte2 = parsableByteArray.readUnsignedByte();
                byte[] bArr2 = new byte[16];
                parsableByteArray.readBytes(bArr2, 0, 16);
                if (z && unsignedByte2 == 0) {
                    int unsignedByte3 = parsableByteArray.readUnsignedByte();
                    bArr = new byte[unsignedByte3];
                    parsableByteArray.readBytes(bArr, 0, unsignedByte3);
                }
                return new TrackEncryptionBox(z, str, unsignedByte2, bArr2, i5, i4, bArr);
            }
            i6 += i7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0206  */
    /* JADX WARN: Code duplicated, block: B:202:0x0175 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:47:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ff A[ADDED_TO_REGION, LOOP:1: B:49:0x00ff->B:50:0x0101, LOOP_START, PHI: r7 r8 r24 r28
      0x00ff: PHI (r7v29 int) = (r7v27 int), (r7v41 int) binds: [B:48:0x00fd, B:50:0x0101] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r8v19 long[]) = (r8v17 long[]), (r8v24 long[]) binds: [B:48:0x00fd, B:50:0x0101] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r24v4 int) = (r24v3 int), (r24v7 int) binds: [B:48:0x00fd, B:50:0x0101] A[DONT_GENERATE, DONT_INLINE]
      0x00ff: PHI (r28v3 long) = (r28v2 long), (r28v5 long) binds: [B:48:0x00fd, B:50:0x0101] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x0101 A[LOOP:1: B:49:0x00ff->B:50:0x0101, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:53:0x011f A[ADDED_TO_REGION, LOOP:2: B:53:0x011f->B:55:0x0123, LOOP_START, PHI: r4 r15 r22
      0x011f: PHI (r4v32 int) = (r4v27 int), (r4v33 int) binds: [B:52:0x011d, B:55:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x011f: PHI (r15v12 int) = (r15v8 int), (r15v13 int) binds: [B:52:0x011d, B:55:0x0123] A[DONT_GENERATE, DONT_INLINE]
      0x011f: PHI (r22v4 int) = (r22v2 int), (r22v6 int) binds: [B:52:0x011d, B:55:0x0123] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:54:0x0121 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:59:0x013a  */
    /* JADX WARN: Code duplicated, block: B:62:0x0142  */
    /* JADX WARN: Code duplicated, block: B:63:0x0145  */
    /* JADX WARN: Code duplicated, block: B:66:0x014b  */
    /* JADX WARN: Code duplicated, block: B:68:0x0151  */
    /* JADX WARN: Code duplicated, block: B:70:0x015b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0167 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:78:0x018d  */
    /* JADX WARN: Code duplicated, block: B:79:0x0190  */
    /* JADX WARN: Code duplicated, block: B:82:0x0197  */
    /* JADX WARN: Code duplicated, block: B:84:0x019d  */
    /* JADX WARN: Code duplicated, block: B:85:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:88:0x01ad A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:91:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:94:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:97:0x01ce A[LOOP:8: B:95:0x01c8->B:97:0x01ce, LOOP_END] */
    /* JADX WARN: Multi-variable type inference failed */
    public static TrackSampleTable parseStbl(Track track, Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder) throws ParserException {
        SampleSizeBox stz2SampleSizeBox;
        boolean z;
        int unsignedIntToInt;
        int unsignedIntToInt2;
        int i2;
        int i3;
        int i4;
        long[] jArr;
        int[] iArr;
        long[] jArr2;
        int[] iArr2;
        int[] iArr3;
        long[] jArr3;
        long j;
        int i5;
        int[] iArr4;
        long jScaleLargeTimestamp;
        int i6;
        long[] jArr4;
        int[] iArr5;
        long[] jArr5;
        long[] jArr6;
        ParsableByteArray parsableByteArray;
        int[] iArr6;
        int unsignedIntToInt3;
        ParsableByteArray parsableByteArray2;
        SampleSizeBox sampleSizeBox;
        int i7;
        int i8;
        int i9;
        int unsignedIntToInt4;
        int i10;
        long j2;
        long j3;
        int i11;
        boolean z2;
        boolean z3;
        int i12;
        int nextSampleSize;
        int i13;
        Atom.LeafAtom leafAtomOfType = containerAtom.getLeafAtomOfType(Atom.TYPE_stsz);
        ParsableByteArray parsableByteArray3 = null;
        if (leafAtomOfType != null) {
            stz2SampleSizeBox = new StszSampleSizeBox(leafAtomOfType);
        } else {
            Atom.LeafAtom leafAtomOfType2 = containerAtom.getLeafAtomOfType(Atom.TYPE_stz2);
            if (leafAtomOfType2 == null) {
                gha.m("Track has no sample table size information");
                return null;
            }
            stz2SampleSizeBox = new Stz2SampleSizeBox(leafAtomOfType2);
        }
        int sampleCount = stz2SampleSizeBox.getSampleCount();
        if (sampleCount == 0) {
            return new TrackSampleTable(track, new long[0], new int[0], 0, new long[0], new int[0], C.TIME_UNSET);
        }
        Atom.LeafAtom leafAtomOfType3 = containerAtom.getLeafAtomOfType(Atom.TYPE_stco);
        if (leafAtomOfType3 == null) {
            leafAtomOfType3 = containerAtom.getLeafAtomOfType(Atom.TYPE_co64);
            z = true;
        } else {
            z = false;
        }
        ParsableByteArray parsableByteArray4 = leafAtomOfType3.data;
        ParsableByteArray parsableByteArray5 = containerAtom.getLeafAtomOfType(Atom.TYPE_stsc).data;
        ParsableByteArray parsableByteArray6 = containerAtom.getLeafAtomOfType(Atom.TYPE_stts).data;
        Atom.LeafAtom leafAtomOfType4 = containerAtom.getLeafAtomOfType(Atom.TYPE_stss);
        ParsableByteArray parsableByteArray7 = leafAtomOfType4 != null ? leafAtomOfType4.data : null;
        Atom.LeafAtom leafAtomOfType5 = containerAtom.getLeafAtomOfType(Atom.TYPE_ctts);
        ParsableByteArray parsableByteArray8 = leafAtomOfType5 != null ? leafAtomOfType5.data : null;
        ChunkIterator chunkIterator = new ChunkIterator(parsableByteArray5, parsableByteArray4, z);
        parsableByteArray6.setPosition(12);
        int unsignedIntToInt5 = parsableByteArray6.readUnsignedIntToInt() - 1;
        int unsignedIntToInt6 = parsableByteArray6.readUnsignedIntToInt();
        int unsignedIntToInt7 = parsableByteArray6.readUnsignedIntToInt();
        if (parsableByteArray8 != null) {
            parsableByteArray8.setPosition(12);
            unsignedIntToInt = parsableByteArray8.readUnsignedIntToInt();
        } else {
            unsignedIntToInt = 0;
        }
        int unsignedIntToInt8 = -1;
        if (parsableByteArray7 != null) {
            parsableByteArray7.setPosition(12);
            unsignedIntToInt2 = parsableByteArray7.readUnsignedIntToInt();
            unsignedIntToInt8 = unsignedIntToInt2 > 0 ? parsableByteArray7.readUnsignedIntToInt() - 1 : -1;
            if (stz2SampleSizeBox.isFixedSampleSize()) {
                i2 = 0;
                if (!MimeTypes.AUDIO_RAW.equals(track.format.sampleMimeType) && unsignedIntToInt5 == 0 && unsignedIntToInt == 0 && unsignedIntToInt2 == 0) {
                    i3 = 1;
                }
                if (i3 == 0) {
                    jArr5 = new long[sampleCount];
                    iArr2 = new int[sampleCount];
                    i4 = 1;
                    jArr6 = new long[sampleCount];
                    parsableByteArray = parsableByteArray8;
                    iArr6 = new int[sampleCount];
                    unsignedIntToInt3 = unsignedIntToInt8;
                    parsableByteArray2 = parsableByteArray3;
                    sampleSizeBox = stz2SampleSizeBox;
                    i7 = i2;
                    i8 = i7;
                    i9 = i8;
                    unsignedIntToInt4 = i9;
                    i10 = unsignedIntToInt4;
                    j2 = 0;
                    j3 = 0;
                    while (i7 < sampleCount) {
                        while (i10 == 0) {
                            Assertions.checkState(chunkIterator.moveNext());
                            j3 = chunkIterator.offset;
                            i10 = chunkIterator.numSamples;
                            jArr6 = jArr6;
                            unsignedIntToInt2 = unsignedIntToInt2;
                        }
                        i12 = unsignedIntToInt2;
                        long[] jArr7 = jArr6;
                        if (parsableByteArray != null) {
                            while (unsignedIntToInt4 == 0 && unsignedIntToInt > 0) {
                                unsignedIntToInt4 = parsableByteArray.readUnsignedIntToInt();
                                i8 = parsableByteArray.readInt();
                                unsignedIntToInt--;
                            }
                            unsignedIntToInt4--;
                        }
                        jArr5[i7] = j3;
                        nextSampleSize = sampleSizeBox.readNextSampleSize();
                        iArr2[i7] = nextSampleSize;
                        if (nextSampleSize > i9) {
                            i9 = nextSampleSize;
                        }
                        jArr7[i7] = j2 + ((long) i8);
                        if (parsableByteArray2 == null) {
                            i13 = 1;
                        } else {
                            i13 = i2;
                        }
                        iArr6[i7] = i13;
                        if (i7 == unsignedIntToInt3) {
                            iArr6[i7] = 1;
                            unsignedIntToInt2 = i12 - 1;
                            if (unsignedIntToInt2 > 0) {
                                unsignedIntToInt3 = parsableByteArray2.readUnsignedIntToInt() - 1;
                            }
                        } else {
                            unsignedIntToInt2 = i12;
                        }
                        j2 += (long) unsignedIntToInt7;
                        unsignedIntToInt6--;
                        if (unsignedIntToInt6 != 0 && unsignedIntToInt5 > 0) {
                            unsignedIntToInt5--;
                            unsignedIntToInt6 = parsableByteArray6.readUnsignedIntToInt();
                            unsignedIntToInt7 = parsableByteArray6.readInt();
                        }
                        j3 += (long) iArr2[i7];
                        i10--;
                        i7++;
                        jArr6 = jArr7;
                        i8 = i8;
                    }
                    i11 = unsignedIntToInt2;
                    long[] jArr8 = jArr6;
                    long j4 = j2 + ((long) i8);
                    if (unsignedIntToInt4 == 0) {
                        z2 = 1;
                    } else {
                        z2 = i2;
                    }
                    Assertions.checkArgument(z2);
                    while (unsignedIntToInt > 0) {
                        if (parsableByteArray.readUnsignedIntToInt() == 0) {
                            z3 = 1;
                        } else {
                            z3 = i2;
                        }
                        Assertions.checkArgument(z3);
                        parsableByteArray.readInt();
                        unsignedIntToInt--;
                    }
                    if (i11 == 0 || unsignedIntToInt6 != 0 || i10 != 0 || unsignedIntToInt5 != 0) {
                        int i14 = track.id;
                    }
                    i5 = i9;
                    iArr3 = iArr6;
                    jArr2 = jArr5;
                    j = j4;
                    jArr3 = jArr8;
                } else {
                    i4 = 1;
                    int i15 = chunkIterator.length;
                    jArr = new long[i15];
                    iArr = new int[i15];
                    while (chunkIterator.moveNext()) {
                        int i16 = chunkIterator.index;
                        jArr[i16] = chunkIterator.offset;
                        iArr[i16] = chunkIterator.numSamples;
                    }
                    Format format = track.format;
                    FixedSampleSizeRechunker.Results resultsRechunk = FixedSampleSizeRechunker.rechunk(Util.getPcmFrameSize(format.pcmEncoding, format.channelCount), jArr, iArr, unsignedIntToInt7);
                    jArr2 = resultsRechunk.offsets;
                    iArr2 = resultsRechunk.sizes;
                    int i17 = resultsRechunk.maximumSize;
                    long[] jArr9 = resultsRechunk.timestamps;
                    int[] iArr7 = resultsRechunk.flags;
                    long j5 = resultsRechunk.duration;
                    iArr3 = iArr7;
                    jArr3 = jArr9;
                    j = j5;
                    i5 = i17;
                }
                iArr4 = iArr2;
                jScaleLargeTimestamp = Util.scaleLargeTimestamp(j, 1000000L, track.timescale);
                if (track.editListDurations != null || gaplessInfoHolder.hasGaplessInfo()) {
                    int i18 = i5;
                    long[] jArr10 = jArr2;
                    long[] jArr11 = jArr3;
                    int[] iArr8 = iArr3;
                    Util.scaleLargeTimestampsInPlace(jArr11, 1000000L, track.timescale);
                    return new TrackSampleTable(track, jArr10, iArr4, i18, jArr11, iArr8, jScaleLargeTimestamp);
                }
                long[] jArr12 = track.editListDurations;
                int i19 = i4;
                if (jArr12.length == i19 && track.type == i19 && jArr3.length >= 2) {
                    long j6 = track.editListMediaTimes[i2];
                    int i20 = i5;
                    long jScaleLargeTimestamp2 = Util.scaleLargeTimestamp(jArr12[i2], track.timescale, track.movieTimescale) + j6;
                    if (canApplyEditWithGaplessInfo(jArr3, j, j6, jScaleLargeTimestamp2)) {
                        long jScaleLargeTimestamp3 = Util.scaleLargeTimestamp(j6 - jArr3[i2], track.format.sampleRate, track.timescale);
                        long jScaleLargeTimestamp4 = Util.scaleLargeTimestamp(j - jScaleLargeTimestamp2, track.format.sampleRate, track.timescale);
                        if ((jScaleLargeTimestamp3 != 0 || jScaleLargeTimestamp4 != 0) && jScaleLargeTimestamp3 <= 2147483647L && jScaleLargeTimestamp4 <= 2147483647L) {
                            gaplessInfoHolder.encoderDelay = (int) jScaleLargeTimestamp3;
                            gaplessInfoHolder.encoderPadding = (int) jScaleLargeTimestamp4;
                            Util.scaleLargeTimestampsInPlace(jArr3, 1000000L, track.timescale);
                            return new TrackSampleTable(track, jArr2, iArr4, i20, jArr3, iArr3, jScaleLargeTimestamp);
                        }
                    }
                    i5 = i20;
                    iArr4 = iArr4;
                }
                int[] iArr9 = iArr3;
                long[] jArr13 = jArr2;
                long[] jArr14 = jArr3;
                long[] jArr15 = track.editListDurations;
                if (jArr15.length == 1 && jArr15[i2] == 0) {
                    long j7 = track.editListMediaTimes[i2];
                    for (int i21 = i2; i21 < jArr14.length; i21++) {
                        jArr14[i21] = Util.scaleLargeTimestamp(jArr14[i21] - j7, 1000000L, track.timescale);
                    }
                    return new TrackSampleTable(track, jArr13, iArr4, i5, jArr14, iArr9, Util.scaleLargeTimestamp(j - j7, 1000000L, track.timescale));
                }
                boolean z4 = track.type == 1 ? 1 : i2;
                int i22 = i2;
                int i23 = i22;
                int i24 = i23;
                int i25 = i24;
                while (true) {
                    long[] jArr16 = track.editListDurations;
                    if (i22 >= jArr16.length) {
                        break;
                    }
                    long j8 = track.editListMediaTimes[i22];
                    if (j8 != -1) {
                        long jScaleLargeTimestamp5 = Util.scaleLargeTimestamp(jArr16[i22], track.timescale, track.movieTimescale);
                        int iBinarySearchCeil = Util.binarySearchCeil(jArr14, j8, true, true);
                        int iBinarySearchCeil2 = Util.binarySearchCeil(jArr14, j8 + jScaleLargeTimestamp5, z4, (boolean) i2);
                        i23 += iBinarySearchCeil2 - iBinarySearchCeil;
                        i25 |= i24 != iBinarySearchCeil ? 1 : 0;
                        i24 = iBinarySearchCeil2;
                    }
                    i22++;
                    i5 = i5;
                    i2 = 0;
                }
                int i26 = i5;
                int i27 = (i23 != sampleCount ? 1 : 0) | i25;
                long[] jArr17 = i27 != 0 ? new long[i23] : jArr13;
                int[] iArr10 = i27 != 0 ? new int[i23] : iArr4;
                if (i27 != 0) {
                    i26 = 0;
                }
                int[] iArr11 = i27 != 0 ? new int[i23] : iArr9;
                long[] jArr18 = new long[i23];
                long j9 = 0;
                int i28 = 0;
                int i29 = 0;
                while (true) {
                    long[] jArr19 = track.editListDurations;
                    if (i28 >= jArr19.length) {
                        return new TrackSampleTable(track, jArr17, iArr10, i26, jArr18, iArr11, Util.scaleLargeTimestamp(j9, 1000000L, track.timescale));
                    }
                    long j10 = track.editListMediaTimes[i28];
                    long j11 = jArr19[i28];
                    if (j10 != -1) {
                        jArr4 = jArr18;
                        iArr5 = iArr11;
                        long jScaleLargeTimestamp6 = Util.scaleLargeTimestamp(j11, track.timescale, track.movieTimescale) + j10;
                        i6 = i27;
                        int iBinarySearchCeil3 = Util.binarySearchCeil(jArr14, j10, true, true);
                        int iBinarySearchCeil4 = Util.binarySearchCeil(jArr14, jScaleLargeTimestamp6, z4, false);
                        if (i6 != 0) {
                            int i30 = iBinarySearchCeil4 - iBinarySearchCeil3;
                            System.arraycopy(jArr13, iBinarySearchCeil3, jArr17, i29, i30);
                            System.arraycopy(iArr4, iBinarySearchCeil3, iArr10, i29, i30);
                            System.arraycopy(iArr9, iBinarySearchCeil3, iArr5, i29, i30);
                        }
                        if (iBinarySearchCeil3 < iBinarySearchCeil4 && (iArr5[i29] & 1) == 0) {
                            throw new UnhandledEditListException();
                        }
                        int i31 = i26;
                        while (iBinarySearchCeil3 < iBinarySearchCeil4) {
                            long[] jArr20 = jArr13;
                            int[] iArr12 = iArr4;
                            jArr4[i29] = Util.scaleLargeTimestamp(j9, 1000000L, track.movieTimescale) + Util.scaleLargeTimestamp(jArr14[iBinarySearchCeil3] - j10, 1000000L, track.timescale);
                            if (i6 != 0 && iArr10[i29] > i31) {
                                i31 = iArr12[iBinarySearchCeil3];
                            }
                            i29++;
                            iBinarySearchCeil3++;
                            iArr4 = iArr12;
                            jArr13 = jArr20;
                        }
                        i26 = i31;
                    } else {
                        i6 = i27;
                        jArr4 = jArr18;
                        iArr5 = iArr11;
                    }
                    j9 += j11;
                    i28++;
                    iArr11 = iArr5;
                    iArr4 = iArr4;
                    jArr18 = jArr4;
                    i27 = i6;
                    jArr13 = jArr13;
                }
            } else {
                i2 = 0;
            }
            i3 = i2;
            if (i3 == 0) {
                jArr5 = new long[sampleCount];
                iArr2 = new int[sampleCount];
                i4 = 1;
                jArr6 = new long[sampleCount];
                parsableByteArray = parsableByteArray8;
                iArr6 = new int[sampleCount];
                unsignedIntToInt3 = unsignedIntToInt8;
                parsableByteArray2 = parsableByteArray3;
                sampleSizeBox = stz2SampleSizeBox;
                i7 = i2;
                i8 = i7;
                i9 = i8;
                unsignedIntToInt4 = i9;
                i10 = unsignedIntToInt4;
                j2 = 0;
                j3 = 0;
                while (i7 < sampleCount) {
                    while (i10 == 0) {
                        Assertions.checkState(chunkIterator.moveNext());
                        j3 = chunkIterator.offset;
                        i10 = chunkIterator.numSamples;
                        jArr6 = jArr6;
                        unsignedIntToInt2 = unsignedIntToInt2;
                    }
                    i12 = unsignedIntToInt2;
                    long[] jArr21 = jArr6;
                    if (parsableByteArray != null) {
                        while (unsignedIntToInt4 == 0) {
                            unsignedIntToInt4 = parsableByteArray.readUnsignedIntToInt();
                            i8 = parsableByteArray.readInt();
                            unsignedIntToInt--;
                        }
                        unsignedIntToInt4--;
                    }
                    jArr5[i7] = j3;
                    nextSampleSize = sampleSizeBox.readNextSampleSize();
                    iArr2[i7] = nextSampleSize;
                    if (nextSampleSize > i9) {
                        i9 = nextSampleSize;
                    }
                    jArr21[i7] = j2 + ((long) i8);
                    if (parsableByteArray2 == null) {
                        i13 = 1;
                    } else {
                        i13 = i2;
                    }
                    iArr6[i7] = i13;
                    if (i7 == unsignedIntToInt3) {
                        iArr6[i7] = 1;
                        unsignedIntToInt2 = i12 - 1;
                        if (unsignedIntToInt2 > 0) {
                            unsignedIntToInt3 = parsableByteArray2.readUnsignedIntToInt() - 1;
                        }
                    } else {
                        unsignedIntToInt2 = i12;
                    }
                    j2 += (long) unsignedIntToInt7;
                    unsignedIntToInt6--;
                    if (unsignedIntToInt6 != 0) {
                    }
                    j3 += (long) iArr2[i7];
                    i10--;
                    i7++;
                    jArr6 = jArr21;
                    i8 = i8;
                }
                i11 = unsignedIntToInt2;
                long[] jArr22 = jArr6;
                long j12 = j2 + ((long) i8);
                if (unsignedIntToInt4 == 0) {
                    z2 = 1;
                } else {
                    z2 = i2;
                }
                Assertions.checkArgument(z2);
                while (unsignedIntToInt > 0) {
                    if (parsableByteArray.readUnsignedIntToInt() == 0) {
                        z3 = 1;
                    } else {
                        z3 = i2;
                    }
                    Assertions.checkArgument(z3);
                    parsableByteArray.readInt();
                    unsignedIntToInt--;
                }
                if (i11 == 0) {
                    int i110 = track.id;
                } else {
                    int i111 = track.id;
                }
                i5 = i9;
                iArr3 = iArr6;
                jArr2 = jArr5;
                j = j12;
                jArr3 = jArr22;
            } else {
                i4 = 1;
                int i112 = chunkIterator.length;
                jArr = new long[i112];
                iArr = new int[i112];
                while (chunkIterator.moveNext()) {
                    int i113 = chunkIterator.index;
                    jArr[i113] = chunkIterator.offset;
                    iArr[i113] = chunkIterator.numSamples;
                }
                Format format2 = track.format;
                FixedSampleSizeRechunker.Results resultsRechunk2 = FixedSampleSizeRechunker.rechunk(Util.getPcmFrameSize(format2.pcmEncoding, format2.channelCount), jArr, iArr, unsignedIntToInt7);
                jArr2 = resultsRechunk2.offsets;
                iArr2 = resultsRechunk2.sizes;
                int i114 = resultsRechunk2.maximumSize;
                long[] jArr23 = resultsRechunk2.timestamps;
                int[] iArr13 = resultsRechunk2.flags;
                long j13 = resultsRechunk2.duration;
                iArr3 = iArr13;
                jArr3 = jArr23;
                j = j13;
                i5 = i114;
            }
            iArr4 = iArr2;
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(j, 1000000L, track.timescale);
            if (track.editListDurations != null) {
            }
            int i115 = i5;
            long[] jArr110 = jArr2;
            long[] jArr111 = jArr3;
            int[] iArr14 = iArr3;
            Util.scaleLargeTimestampsInPlace(jArr111, 1000000L, track.timescale);
            return new TrackSampleTable(track, jArr110, iArr4, i115, jArr111, iArr14, jScaleLargeTimestamp);
        }
        unsignedIntToInt2 = 0;
        parsableByteArray3 = parsableByteArray7;
        if (stz2SampleSizeBox.isFixedSampleSize()) {
            i2 = 0;
            if (!MimeTypes.AUDIO_RAW.equals(track.format.sampleMimeType)) {
            }
            if (i3 == 0) {
                jArr5 = new long[sampleCount];
                iArr2 = new int[sampleCount];
                i4 = 1;
                jArr6 = new long[sampleCount];
                parsableByteArray = parsableByteArray8;
                iArr6 = new int[sampleCount];
                unsignedIntToInt3 = unsignedIntToInt8;
                parsableByteArray2 = parsableByteArray3;
                sampleSizeBox = stz2SampleSizeBox;
                i7 = i2;
                i8 = i7;
                i9 = i8;
                unsignedIntToInt4 = i9;
                i10 = unsignedIntToInt4;
                j2 = 0;
                j3 = 0;
                while (i7 < sampleCount) {
                    while (i10 == 0) {
                        Assertions.checkState(chunkIterator.moveNext());
                        j3 = chunkIterator.offset;
                        i10 = chunkIterator.numSamples;
                        jArr6 = jArr6;
                        unsignedIntToInt2 = unsignedIntToInt2;
                    }
                    i12 = unsignedIntToInt2;
                    long[] jArr24 = jArr6;
                    if (parsableByteArray != null) {
                        while (unsignedIntToInt4 == 0) {
                            unsignedIntToInt4 = parsableByteArray.readUnsignedIntToInt();
                            i8 = parsableByteArray.readInt();
                            unsignedIntToInt--;
                        }
                        unsignedIntToInt4--;
                    }
                    jArr5[i7] = j3;
                    nextSampleSize = sampleSizeBox.readNextSampleSize();
                    iArr2[i7] = nextSampleSize;
                    if (nextSampleSize > i9) {
                        i9 = nextSampleSize;
                    }
                    jArr24[i7] = j2 + ((long) i8);
                    if (parsableByteArray2 == null) {
                        i13 = 1;
                    } else {
                        i13 = i2;
                    }
                    iArr6[i7] = i13;
                    if (i7 == unsignedIntToInt3) {
                        iArr6[i7] = 1;
                        unsignedIntToInt2 = i12 - 1;
                        if (unsignedIntToInt2 > 0) {
                            unsignedIntToInt3 = parsableByteArray2.readUnsignedIntToInt() - 1;
                        }
                    } else {
                        unsignedIntToInt2 = i12;
                    }
                    j2 += (long) unsignedIntToInt7;
                    unsignedIntToInt6--;
                    if (unsignedIntToInt6 != 0) {
                    }
                    j3 += (long) iArr2[i7];
                    i10--;
                    i7++;
                    jArr6 = jArr24;
                    i8 = i8;
                }
                i11 = unsignedIntToInt2;
                long[] jArr25 = jArr6;
                long j14 = j2 + ((long) i8);
                if (unsignedIntToInt4 == 0) {
                    z2 = 1;
                } else {
                    z2 = i2;
                }
                Assertions.checkArgument(z2);
                while (unsignedIntToInt > 0) {
                    if (parsableByteArray.readUnsignedIntToInt() == 0) {
                        z3 = 1;
                    } else {
                        z3 = i2;
                    }
                    Assertions.checkArgument(z3);
                    parsableByteArray.readInt();
                    unsignedIntToInt--;
                }
                if (i11 == 0) {
                    int i116 = track.id;
                } else {
                    int i117 = track.id;
                }
                i5 = i9;
                iArr3 = iArr6;
                jArr2 = jArr5;
                j = j14;
                jArr3 = jArr25;
            } else {
                i4 = 1;
                int i118 = chunkIterator.length;
                jArr = new long[i118];
                iArr = new int[i118];
                while (chunkIterator.moveNext()) {
                    int i119 = chunkIterator.index;
                    jArr[i119] = chunkIterator.offset;
                    iArr[i119] = chunkIterator.numSamples;
                }
                Format format3 = track.format;
                FixedSampleSizeRechunker.Results resultsRechunk3 = FixedSampleSizeRechunker.rechunk(Util.getPcmFrameSize(format3.pcmEncoding, format3.channelCount), jArr, iArr, unsignedIntToInt7);
                jArr2 = resultsRechunk3.offsets;
                iArr2 = resultsRechunk3.sizes;
                int i1110 = resultsRechunk3.maximumSize;
                long[] jArr26 = resultsRechunk3.timestamps;
                int[] iArr15 = resultsRechunk3.flags;
                long j15 = resultsRechunk3.duration;
                iArr3 = iArr15;
                jArr3 = jArr26;
                j = j15;
                i5 = i1110;
            }
            iArr4 = iArr2;
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(j, 1000000L, track.timescale);
            if (track.editListDurations != null) {
            }
            int i1111 = i5;
            long[] jArr112 = jArr2;
            long[] jArr113 = jArr3;
            int[] iArr16 = iArr3;
            Util.scaleLargeTimestampsInPlace(jArr113, 1000000L, track.timescale);
            return new TrackSampleTable(track, jArr112, iArr4, i1111, jArr113, iArr16, jScaleLargeTimestamp);
        }
        i2 = 0;
        i3 = i2;
        if (i3 == 0) {
            jArr5 = new long[sampleCount];
            iArr2 = new int[sampleCount];
            i4 = 1;
            jArr6 = new long[sampleCount];
            parsableByteArray = parsableByteArray8;
            iArr6 = new int[sampleCount];
            unsignedIntToInt3 = unsignedIntToInt8;
            parsableByteArray2 = parsableByteArray3;
            sampleSizeBox = stz2SampleSizeBox;
            i7 = i2;
            i8 = i7;
            i9 = i8;
            unsignedIntToInt4 = i9;
            i10 = unsignedIntToInt4;
            j2 = 0;
            j3 = 0;
            while (i7 < sampleCount) {
                while (i10 == 0) {
                    Assertions.checkState(chunkIterator.moveNext());
                    j3 = chunkIterator.offset;
                    i10 = chunkIterator.numSamples;
                    jArr6 = jArr6;
                    unsignedIntToInt2 = unsignedIntToInt2;
                }
                i12 = unsignedIntToInt2;
                long[] jArr27 = jArr6;
                if (parsableByteArray != null) {
                    while (unsignedIntToInt4 == 0) {
                        unsignedIntToInt4 = parsableByteArray.readUnsignedIntToInt();
                        i8 = parsableByteArray.readInt();
                        unsignedIntToInt--;
                    }
                    unsignedIntToInt4--;
                }
                jArr5[i7] = j3;
                nextSampleSize = sampleSizeBox.readNextSampleSize();
                iArr2[i7] = nextSampleSize;
                if (nextSampleSize > i9) {
                    i9 = nextSampleSize;
                }
                jArr27[i7] = j2 + ((long) i8);
                if (parsableByteArray2 == null) {
                    i13 = 1;
                } else {
                    i13 = i2;
                }
                iArr6[i7] = i13;
                if (i7 == unsignedIntToInt3) {
                    iArr6[i7] = 1;
                    unsignedIntToInt2 = i12 - 1;
                    if (unsignedIntToInt2 > 0) {
                        unsignedIntToInt3 = parsableByteArray2.readUnsignedIntToInt() - 1;
                    }
                } else {
                    unsignedIntToInt2 = i12;
                }
                j2 += (long) unsignedIntToInt7;
                unsignedIntToInt6--;
                if (unsignedIntToInt6 != 0) {
                }
                j3 += (long) iArr2[i7];
                i10--;
                i7++;
                jArr6 = jArr27;
                i8 = i8;
            }
            i11 = unsignedIntToInt2;
            long[] jArr28 = jArr6;
            long j16 = j2 + ((long) i8);
            if (unsignedIntToInt4 == 0) {
                z2 = 1;
            } else {
                z2 = i2;
            }
            Assertions.checkArgument(z2);
            while (unsignedIntToInt > 0) {
                if (parsableByteArray.readUnsignedIntToInt() == 0) {
                    z3 = 1;
                } else {
                    z3 = i2;
                }
                Assertions.checkArgument(z3);
                parsableByteArray.readInt();
                unsignedIntToInt--;
            }
            if (i11 == 0) {
                int i1112 = track.id;
            } else {
                int i1113 = track.id;
            }
            i5 = i9;
            iArr3 = iArr6;
            jArr2 = jArr5;
            j = j16;
            jArr3 = jArr28;
        } else {
            i4 = 1;
            int i1114 = chunkIterator.length;
            jArr = new long[i1114];
            iArr = new int[i1114];
            while (chunkIterator.moveNext()) {
                int i1115 = chunkIterator.index;
                jArr[i1115] = chunkIterator.offset;
                iArr[i1115] = chunkIterator.numSamples;
            }
            Format format4 = track.format;
            FixedSampleSizeRechunker.Results resultsRechunk4 = FixedSampleSizeRechunker.rechunk(Util.getPcmFrameSize(format4.pcmEncoding, format4.channelCount), jArr, iArr, unsignedIntToInt7);
            jArr2 = resultsRechunk4.offsets;
            iArr2 = resultsRechunk4.sizes;
            int i1116 = resultsRechunk4.maximumSize;
            long[] jArr29 = resultsRechunk4.timestamps;
            int[] iArr17 = resultsRechunk4.flags;
            long j17 = resultsRechunk4.duration;
            iArr3 = iArr17;
            jArr3 = jArr29;
            j = j17;
            i5 = i1116;
        }
        iArr4 = iArr2;
        jScaleLargeTimestamp = Util.scaleLargeTimestamp(j, 1000000L, track.timescale);
        if (track.editListDurations != null) {
        }
        int i1117 = i5;
        long[] jArr114 = jArr2;
        long[] jArr115 = jArr3;
        int[] iArr18 = iArr3;
        Util.scaleLargeTimestampsInPlace(jArr115, 1000000L, track.timescale);
        return new TrackSampleTable(track, jArr114, iArr4, i1117, jArr115, iArr18, jScaleLargeTimestamp);
    }

    private static StsdData parseStsd(ParsableByteArray parsableByteArray, int i2, int i3, String str, DrmInitData drmInitData, boolean z) throws ParserException {
        parsableByteArray.setPosition(12);
        int i4 = parsableByteArray.readInt();
        StsdData stsdData = new StsdData(i4);
        int i5 = 0;
        while (i5 < i4) {
            int position = parsableByteArray.getPosition();
            int i6 = parsableByteArray.readInt();
            Assertions.checkArgument(i6 > 0, "childAtomSize should be positive");
            int i7 = parsableByteArray.readInt();
            if (i7 == Atom.TYPE_avc1 || i7 == Atom.TYPE_avc3 || i7 == Atom.TYPE_encv || i7 == Atom.TYPE_mp4v || i7 == Atom.TYPE_hvc1 || i7 == Atom.TYPE_hev1 || i7 == Atom.TYPE_s263 || i7 == Atom.TYPE_vp08 || i7 == Atom.TYPE_vp09) {
                StsdData stsdData2 = stsdData;
                int i8 = i5;
                parseVideoSampleEntry(parsableByteArray, i7, position, i6, i2, i3, drmInitData, stsdData2, i8);
                stsdData = stsdData2;
                i5 = i8;
            } else if (i7 == Atom.TYPE_mp4a || i7 == Atom.TYPE_enca || i7 == Atom.TYPE_ac_3 || i7 == Atom.TYPE_ec_3 || i7 == Atom.TYPE_dtsc || i7 == Atom.TYPE_dtse || i7 == Atom.TYPE_dtsh || i7 == Atom.TYPE_dtsl || i7 == Atom.TYPE_samr || i7 == Atom.TYPE_sawb || i7 == Atom.TYPE_lpcm || i7 == Atom.TYPE_sowt || i7 == Atom.TYPE__mp3 || i7 == Atom.TYPE_alac) {
                StsdData stsdData3 = stsdData;
                parseAudioSampleEntry(parsableByteArray, i7, position, i6, i2, str, z, drmInitData, stsdData3, i5);
                stsdData = stsdData3;
            } else if (i7 == Atom.TYPE_TTML || i7 == Atom.TYPE_tx3g || i7 == Atom.TYPE_wvtt || i7 == Atom.TYPE_stpp || i7 == Atom.TYPE_c608) {
                parseTextSampleEntry(parsableByteArray, i7, position, i6, i2, str, stsdData);
            } else if (i7 == Atom.TYPE_camm) {
                stsdData.format = Format.createSampleFormat(Integer.toString(i2), MimeTypes.APPLICATION_CAMERA_MOTION, null, -1, null);
            }
            parsableByteArray.setPosition(position + i6);
            i5++;
        }
        return stsdData;
    }

    private static void parseTextSampleEntry(ParsableByteArray parsableByteArray, int i2, int i3, int i4, int i5, String str, StsdData stsdData) throws ParserException {
        parsableByteArray.setPosition(i3 + 16);
        int i6 = Atom.TYPE_TTML;
        String str2 = MimeTypes.APPLICATION_TTML;
        List listSingletonList = null;
        long j = Long.MAX_VALUE;
        if (i2 != i6) {
            if (i2 == Atom.TYPE_tx3g) {
                int i7 = i4 - 16;
                byte[] bArr = new byte[i7];
                parsableByteArray.readBytes(bArr, 0, i7);
                listSingletonList = Collections.singletonList(bArr);
                str2 = MimeTypes.APPLICATION_TX3G;
            } else if (i2 == Atom.TYPE_wvtt) {
                str2 = MimeTypes.APPLICATION_MP4VTT;
            } else if (i2 == Atom.TYPE_stpp) {
                j = 0;
            } else if (i2 != Atom.TYPE_c608) {
                g0.e();
                return;
            } else {
                stsdData.requiredSampleTransformation = 1;
                str2 = MimeTypes.APPLICATION_MP4CEA608;
            }
        }
        stsdData.format = Format.createTextSampleFormat(Integer.toString(i5), str2, null, -1, 0, str, -1, null, j, listSingletonList);
    }

    private static TkhdData parseTkhd(ParsableByteArray parsableByteArray) {
        long j;
        parsableByteArray.setPosition(8);
        int fullAtomVersion = Atom.parseFullAtomVersion(parsableByteArray.readInt());
        parsableByteArray.skipBytes(fullAtomVersion == 0 ? 8 : 16);
        int i2 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int position = parsableByteArray.getPosition();
        int i3 = fullAtomVersion == 0 ? 4 : 8;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            j = C.TIME_UNSET;
            if (i5 >= i3) {
                parsableByteArray.skipBytes(i3);
                break;
            }
            if (parsableByteArray.data[position + i5] != -1) {
                long unsignedInt = fullAtomVersion == 0 ? parsableByteArray.readUnsignedInt() : parsableByteArray.readUnsignedLongToLong();
                if (unsignedInt == 0) {
                    break;
                }
                j = unsignedInt;
                break;
            }
            i5++;
        }
        parsableByteArray.skipBytes(16);
        int i6 = parsableByteArray.readInt();
        int i7 = parsableByteArray.readInt();
        parsableByteArray.skipBytes(4);
        int i8 = parsableByteArray.readInt();
        int i9 = parsableByteArray.readInt();
        if (i6 == 0 && i7 == 65536 && i8 == -65536 && i9 == 0) {
            i4 = 90;
        } else if (i6 == 0 && i7 == -65536 && i8 == 65536 && i9 == 0) {
            i4 = 270;
        } else if (i6 == -65536 && i7 == 0 && i8 == 0 && i9 == -65536) {
            i4 = 180;
        }
        return new TkhdData(i2, j, i4);
    }

    public static Track parseTrak(Atom.ContainerAtom containerAtom, Atom.LeafAtom leafAtom, long j, DrmInitData drmInitData, boolean z, boolean z2) throws ParserException {
        long[] jArr;
        long[] jArr2;
        Atom.ContainerAtom containerAtomOfType = containerAtom.getContainerAtomOfType(Atom.TYPE_mdia);
        int hdlr = parseHdlr(containerAtomOfType.getLeafAtomOfType(Atom.TYPE_hdlr).data);
        if (hdlr == -1) {
            return null;
        }
        TkhdData tkhd = parseTkhd(containerAtom.getLeafAtomOfType(Atom.TYPE_tkhd).data);
        long jScaleLargeTimestamp = C.TIME_UNSET;
        long j2 = j == C.TIME_UNSET ? tkhd.duration : j;
        long mvhd = parseMvhd(leafAtom.data);
        if (j2 != C.TIME_UNSET) {
            jScaleLargeTimestamp = Util.scaleLargeTimestamp(j2, 1000000L, mvhd);
        }
        long j3 = jScaleLargeTimestamp;
        Atom.ContainerAtom containerAtomOfType2 = containerAtomOfType.getContainerAtomOfType(Atom.TYPE_minf).getContainerAtomOfType(Atom.TYPE_stbl);
        Pair<Long, String> mdhd = parseMdhd(containerAtomOfType.getLeafAtomOfType(Atom.TYPE_mdhd).data);
        StsdData stsd = parseStsd(containerAtomOfType2.getLeafAtomOfType(Atom.TYPE_stsd).data, tkhd.id, tkhd.rotationDegrees, (String) mdhd.second, drmInitData, z2);
        if (z) {
            jArr = null;
            jArr2 = null;
        } else {
            Pair<long[], long[]> edts = parseEdts(containerAtom.getContainerAtomOfType(Atom.TYPE_edts));
            long[] jArr3 = (long[]) edts.first;
            jArr2 = (long[]) edts.second;
            jArr = jArr3;
        }
        if (stsd.format == null) {
            return null;
        }
        return new Track(tkhd.id, hdlr, ((Long) mdhd.first).longValue(), mvhd, j3, stsd.format, stsd.requiredSampleTransformation, stsd.trackEncryptionBoxes, stsd.nalUnitLengthFieldLength, jArr, jArr2);
    }

    public static Metadata parseUdta(Atom.LeafAtom leafAtom, boolean z) {
        if (z) {
            return null;
        }
        ParsableByteArray parsableByteArray = leafAtom.data;
        parsableByteArray.setPosition(8);
        while (parsableByteArray.bytesLeft() >= 8) {
            int position = parsableByteArray.getPosition();
            int i2 = parsableByteArray.readInt();
            if (parsableByteArray.readInt() == Atom.TYPE_meta) {
                parsableByteArray.setPosition(position);
                return parseMetaAtom(parsableByteArray, position + i2);
            }
            parsableByteArray.skipBytes(i2 - 8);
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x0142 A[PHI: r13
      0x0142: PHI (r13v2 int) = (r13v1 int), (r13v3 int) binds: [B:74:0x0137, B:76:0x013a] A[DONT_GENERATE, DONT_INLINE]] */
    private static void parseVideoSampleEntry(ParsableByteArray parsableByteArray, int i2, int i3, int i4, int i5, int i6, DrmInitData drmInitData, StsdData stsdData, int i7) throws ParserException {
        String str;
        List<byte[]> list;
        DrmInitData drmInitDataCopyWithSchemeType = drmInitData;
        parsableByteArray.setPosition(i3 + 16);
        parsableByteArray.skipBytes(16);
        int unsignedShort = parsableByteArray.readUnsignedShort();
        int unsignedShort2 = parsableByteArray.readUnsignedShort();
        parsableByteArray.skipBytes(50);
        int position = parsableByteArray.getPosition();
        String str2 = null;
        int iIntValue = i2;
        if (iIntValue == Atom.TYPE_encv) {
            Pair<Integer, TrackEncryptionBox> sampleEntryEncryptionData = parseSampleEntryEncryptionData(parsableByteArray, i3, i4);
            if (sampleEntryEncryptionData != null) {
                iIntValue = ((Integer) sampleEntryEncryptionData.first).intValue();
                drmInitDataCopyWithSchemeType = drmInitDataCopyWithSchemeType == null ? null : drmInitDataCopyWithSchemeType.copyWithSchemeType(((TrackEncryptionBox) sampleEntryEncryptionData.second).schemeType);
                stsdData.trackEncryptionBoxes[i7] = (TrackEncryptionBox) sampleEntryEncryptionData.second;
            }
            parsableByteArray.setPosition(position);
        }
        DrmInitData drmInitData2 = drmInitDataCopyWithSchemeType;
        float paspFromParent = 1.0f;
        List<byte[]> listSingletonList = null;
        byte[] projFromParent = null;
        int i8 = -1;
        boolean z = false;
        while (position - i3 < i4) {
            parsableByteArray.setPosition(position);
            int position2 = parsableByteArray.getPosition();
            int i9 = parsableByteArray.readInt();
            if (i9 == 0 && parsableByteArray.getPosition() - i3 == i4) {
                break;
            }
            int i10 = 1;
            Assertions.checkArgument(i9 > 0, "childAtomSize should be positive");
            int i11 = parsableByteArray.readInt();
            if (i11 == Atom.TYPE_avcC) {
                Assertions.checkState(str2 == null);
                parsableByteArray.setPosition(position2 + 8);
                AvcConfig avcConfig = AvcConfig.parse(parsableByteArray);
                list = avcConfig.initializationData;
                stsdData.nalUnitLengthFieldLength = avcConfig.nalUnitLengthFieldLength;
                if (!z) {
                    paspFromParent = avcConfig.pixelWidthAspectRatio;
                }
                str = "video/avc";
            } else {
                if (i11 == Atom.TYPE_hvcC) {
                    Assertions.checkState(str2 == null);
                    parsableByteArray.setPosition(position2 + 8);
                    HevcConfig hevcConfig = HevcConfig.parse(parsableByteArray);
                    list = hevcConfig.initializationData;
                    stsdData.nalUnitLengthFieldLength = hevcConfig.nalUnitLengthFieldLength;
                    str = "video/hevc";
                } else {
                    if (i11 == Atom.TYPE_vpcC) {
                        Assertions.checkState(str2 == null);
                        str = iIntValue == Atom.TYPE_vp08 ? MimeTypes.VIDEO_VP8 : MimeTypes.VIDEO_VP9;
                    } else if (i11 == Atom.TYPE_d263) {
                        Assertions.checkState(str2 == null);
                        str = MimeTypes.VIDEO_H263;
                    } else if (i11 == Atom.TYPE_esds) {
                        Assertions.checkState(str2 == null);
                        Pair<String, byte[]> esdsFromParent = parseEsdsFromParent(parsableByteArray, position2);
                        str2 = (String) esdsFromParent.first;
                        listSingletonList = Collections.singletonList((byte[]) esdsFromParent.second);
                    } else if (i11 == Atom.TYPE_pasp) {
                        paspFromParent = parsePaspFromParent(parsableByteArray, position2);
                        z = true;
                    } else if (i11 == Atom.TYPE_sv3d) {
                        projFromParent = parseProjFromParent(parsableByteArray, position2, i9);
                    } else if (i11 == Atom.TYPE_st3d) {
                        int unsignedByte = parsableByteArray.readUnsignedByte();
                        parsableByteArray.skipBytes(3);
                        if (unsignedByte == 0) {
                            int unsignedByte2 = parsableByteArray.readUnsignedByte();
                            if (unsignedByte2 == 0) {
                                i8 = 0;
                            } else if (unsignedByte2 != 1) {
                                i10 = 2;
                                if (unsignedByte2 == 2) {
                                    i8 = i10;
                                } else if (unsignedByte2 == 3) {
                                    i8 = 3;
                                }
                            } else {
                                i8 = i10;
                            }
                        }
                    }
                    str2 = str;
                }
                position += i9;
            }
            listSingletonList = list;
            str2 = str;
            position += i9;
        }
        if (str2 == null) {
            return;
        }
        stsdData.format = Format.createVideoSampleFormat(Integer.toString(i5), str2, null, -1, -1, unsignedShort, unsignedShort2, -1.0f, listSingletonList, i6, paspFromParent, projFromParent, i8, null, drmInitData2);
    }
}
