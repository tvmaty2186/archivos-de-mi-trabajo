package com.mbridge.msdk.playercommon.exoplayer2.extractor.mkv;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.ExtractorInput;
import com.mbridge.msdk.playercommon.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
final class Sniffer {
    private static final int ID_EBML = 440786851;
    private static final int SEARCH_LENGTH = 1024;
    private int peekLength;
    private final ParsableByteArray scratch = new ParsableByteArray(8);

    private long readUint(ExtractorInput extractorInput) throws InterruptedException, IOException {
        int i2 = 0;
        extractorInput.peekFully(this.scratch.data, 0, 1);
        int i3 = this.scratch.data[0] & 255;
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        int i4 = 128;
        int i5 = 0;
        while ((i3 & i4) == 0) {
            i4 >>= 1;
            i5++;
        }
        int i6 = i3 & (~i4);
        extractorInput.peekFully(this.scratch.data, 1, i5);
        while (i2 < i5) {
            i2++;
            i6 = (this.scratch.data[i2] & 255) + (i6 << 8);
        }
        this.peekLength = i5 + 1 + this.peekLength;
        return i6;
    }

    public boolean sniff(ExtractorInput extractorInput) throws InterruptedException, IOException {
        long length = extractorInput.getLength();
        long j = 1024;
        if (length != -1 && length <= 1024) {
            j = length;
        }
        int i2 = (int) j;
        extractorInput.peekFully(this.scratch.data, 0, 4);
        long unsignedInt = this.scratch.readUnsignedInt();
        this.peekLength = 4;
        while (unsignedInt != 440786851) {
            int i3 = this.peekLength + 1;
            this.peekLength = i3;
            if (i3 == i2) {
                return false;
            }
            extractorInput.peekFully(this.scratch.data, 0, 1);
            unsignedInt = ((unsignedInt << 8) & (-256)) | ((long) (this.scratch.data[0] & 255));
        }
        long uint = readUint(extractorInput);
        long j2 = this.peekLength;
        if (uint != Long.MIN_VALUE && (length == -1 || j2 + uint < length)) {
            while (true) {
                long j3 = this.peekLength;
                long j4 = j2 + uint;
                if (j3 < j4) {
                    if (readUint(extractorInput) == Long.MIN_VALUE) {
                        return false;
                    }
                    long uint2 = readUint(extractorInput);
                    if (uint2 < 0 || uint2 > 2147483647L) {
                        return false;
                    }
                    if (uint2 != 0) {
                        int i4 = (int) uint2;
                        extractorInput.advancePeekPosition(i4);
                        this.peekLength += i4;
                    }
                } else if (j3 == j4) {
                    return true;
                }
            }
        }
        return false;
    }
}
