package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import kotlin.time.Instant;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class lz4 {
    public static Instant a(int i2, long j) {
        long j2 = i2;
        long j3 = j2 / C.NANOS_PER_SECOND;
        if ((j2 ^ C.NANOS_PER_SECOND) < 0 && j3 * C.NANOS_PER_SECOND != j2) {
            j3--;
        }
        long j4 = j + j3;
        if ((j ^ j4) < 0 && (j3 ^ j) >= 0) {
            if (j > 0) {
                Instant.Companion.getClass();
                return Instant.MAX;
            }
            Instant.Companion.getClass();
            return Instant.MIN;
        }
        if (j4 < -31557014167219200L) {
            return Instant.MIN;
        }
        if (j4 > 31556889864403199L) {
            return Instant.MAX;
        }
        long j5 = j2 % C.NANOS_PER_SECOND;
        return new Instant(j4, (int) (j5 + ((((j5 ^ C.NANOS_PER_SECOND) & ((-j5) | j5)) >> 63) & C.NANOS_PER_SECOND)));
    }
}
