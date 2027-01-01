package com.mbridge.msdk.playercommon.exoplayer2.extractor.mp4;

import android.support.v4.media.session.PlaybackStateCompat;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
final class Sniffer {
    private static final int[] COMPATIBLE_BRANDS = {Util.getIntegerCodeForString("isom"), Util.getIntegerCodeForString("iso2"), Util.getIntegerCodeForString("iso3"), Util.getIntegerCodeForString("iso4"), Util.getIntegerCodeForString("iso5"), Util.getIntegerCodeForString("iso6"), Util.getIntegerCodeForString("avc1"), Util.getIntegerCodeForString("hvc1"), Util.getIntegerCodeForString("hev1"), Util.getIntegerCodeForString("mp41"), Util.getIntegerCodeForString("mp42"), Util.getIntegerCodeForString("3g2a"), Util.getIntegerCodeForString("3g2b"), Util.getIntegerCodeForString("3gr6"), Util.getIntegerCodeForString("3gs6"), Util.getIntegerCodeForString("3ge6"), Util.getIntegerCodeForString("3gg6"), Util.getIntegerCodeForString("M4V "), Util.getIntegerCodeForString("M4A "), Util.getIntegerCodeForString("f4v "), Util.getIntegerCodeForString("kddi"), Util.getIntegerCodeForString("M4VP"), Util.getIntegerCodeForString("qt  "), Util.getIntegerCodeForString("MSNV")};
    private static final int SEARCH_LENGTH = 4096;

    private Sniffer() {
    }

    private static boolean isCompatibleBrand(int i2) {
        if ((i2 >>> 8) == Util.getIntegerCodeForString("3gp")) {
            return true;
        }
        for (int i3 : COMPATIBLE_BRANDS) {
            if (i3 == i2) {
                return true;
            }
        }
        return false;
    }

    public static boolean sniffFragmented(ExtractorInput extractorInput) throws InterruptedException, IOException {
        return sniffInternal(extractorInput, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static boolean sniffInternal(ExtractorInput extractorInput, boolean z) throws InterruptedException, IOException {
        boolean z2;
        int i2;
        long length = extractorInput.getLength();
        long j = -1;
        if (length == -1 || length > PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM) {
            length = 4096;
        }
        int i3 = (int) length;
        ParsableByteArray parsableByteArray = new ParsableByteArray(64);
        boolean z3 = false;
        int i4 = 0;
        Object[] objArr = false;
        while (true) {
            if (i4 < i3) {
                parsableByteArray.reset(8);
                extractorInput.peekFully(parsableByteArray.data, z3 ? 1 : 0, 8);
                long unsignedInt = parsableByteArray.readUnsignedInt();
                int i5 = parsableByteArray.readInt();
                if (unsignedInt == 1) {
                    extractorInput.peekFully(parsableByteArray.data, 8, 8);
                    parsableByteArray.setLimit(16);
                    i2 = 16;
                    unsignedInt = parsableByteArray.readUnsignedLongToLong();
                } else {
                    if (unsignedInt == 0) {
                        long length2 = extractorInput.getLength();
                        if (length2 != j) {
                            unsignedInt = 8 + (length2 - extractorInput.getPosition());
                        }
                    }
                    i2 = 8;
                }
                long j2 = i2;
                if (unsignedInt < j2) {
                    return z3;
                }
                i4 += i2;
                if (i5 != Atom.TYPE_moov) {
                    if (i5 == Atom.TYPE_moof || i5 == Atom.TYPE_mvex) {
                        z2 = true;
                        return objArr == true && z == z2;
                    }
                    long j3 = (((long) i4) + unsignedInt) - j2;
                    boolean z4 = z3 ? 1 : 0;
                    if (j3 < i3) {
                        int i6 = (int) (unsignedInt - j2);
                        i4 += i6;
                        if (i5 == Atom.TYPE_ftyp) {
                            if (i6 < 8) {
                                return z4;
                            }
                            parsableByteArray.reset(i6);
                            extractorInput.peekFully(parsableByteArray.data, z4 ? 1 : 0, i6);
                            int i7 = i6 / 4;
                            for (int i8 = 0; i8 < i7; i8++) {
                                if (i8 != 1) {
                                    if (isCompatibleBrand(parsableByteArray.readInt())) {
                                        objArr = true;
                                        break;
                                    }
                                } else {
                                    parsableByteArray.skipBytes(4);
                                }
                            }
                            if (objArr == false) {
                                return false;
                            }
                        } else if (i6 != 0) {
                            extractorInput.advancePeekPosition(i6);
                        }
                        j = -1;
                        z3 = false;
                    }
                }
            }
            z2 = false;
            if (objArr == true) {
                return false;
            }
        }
    }

    public static boolean sniffUnfragmented(ExtractorInput extractorInput) throws InterruptedException, IOException {
        return sniffInternal(extractorInput, false);
    }
}
