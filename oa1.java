package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class oa1 extends oy3 {
    public final long c;
    public final long d;
    public final long e;
    public final boolean f;

    public oa1(kda kdaVar, long j, long j2) throws IOException {
        super(kdaVar);
        boolean z = false;
        z = false;
        z = false;
        final int i2 = 1;
        if (kdaVar.h() != 1) {
            final int i3 = z ? 1 : 0;
            throw new IOException(i3) { // from class: com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException
                public static final int REASON_INVALID_PERIOD_COUNT = 0;
                public static final int REASON_NOT_SEEKABLE_TO_START = 1;
                public static final int REASON_START_EXCEEDS_END = 2;
                public final int reason;

                {
                    super("Illegal clipping: " + getReasonDescription(i3));
                    this.reason = i3;
                }

                private static String getReasonDescription(int i4) {
                    if (i4 == 0) {
                        return "invalid period count";
                    }
                    if (i4 != 1) {
                        return i4 != 2 ? "unknown" : "start exceeds end";
                    }
                    return "not seekable to start";
                }
            };
        }
        jda jdaVarM = kdaVar.m(0, new jda(), 0L);
        long jMax = Math.max(0L, j);
        if (!jdaVarM.k && jMax != 0 && !jdaVarM.g) {
            throw new IOException(i2) { // from class: com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException
                public static final int REASON_INVALID_PERIOD_COUNT = 0;
                public static final int REASON_NOT_SEEKABLE_TO_START = 1;
                public static final int REASON_START_EXCEEDS_END = 2;
                public final int reason;

                {
                    super("Illegal clipping: " + getReasonDescription(i2));
                    this.reason = i2;
                }

                private static String getReasonDescription(int i4) {
                    if (i4 == 0) {
                        return "invalid period count";
                    }
                    if (i4 != 1) {
                        return i4 != 2 ? "unknown" : "start exceeds end";
                    }
                    return "not seekable to start";
                }
            };
        }
        long jMax2 = j2 == Long.MIN_VALUE ? jdaVarM.m : Math.max(0L, j2);
        long j3 = jdaVarM.m;
        if (j3 != C.TIME_UNSET) {
            jMax2 = jMax2 > j3 ? j3 : jMax2;
            if (jMax > jMax2) {
                final int i4 = 2;
                throw new IOException(i4) { // from class: com.google.android.exoplayer2.source.ClippingMediaSource$IllegalClippingException
                    public static final int REASON_INVALID_PERIOD_COUNT = 0;
                    public static final int REASON_NOT_SEEKABLE_TO_START = 1;
                    public static final int REASON_START_EXCEEDS_END = 2;
                    public final int reason;

                    {
                        super("Illegal clipping: " + getReasonDescription(i4));
                        this.reason = i4;
                    }

                    private static String getReasonDescription(int i5) {
                        if (i5 == 0) {
                            return "invalid period count";
                        }
                        if (i5 != 1) {
                            return i5 != 2 ? "unknown" : "start exceeds end";
                        }
                        return "not seekable to start";
                    }
                };
            }
        }
        this.c = jMax;
        this.d = jMax2;
        this.e = jMax2 == C.TIME_UNSET ? -9223372036854775807L : jMax2 - jMax;
        if (jdaVarM.f3400h && (jMax2 == C.TIME_UNSET || (j3 != C.TIME_UNSET && jMax2 == j3))) {
            z = true;
        }
        this.f = z;
    }

    @Override // defpackage.oy3, defpackage.kda
    public final hda f(int i2, hda hdaVar, boolean z) {
        this.b.f(0, hdaVar, z);
        long j = hdaVar.e - this.c;
        long j2 = this.e;
        long j3 = C.TIME_UNSET;
        if (j2 != C.TIME_UNSET) {
            j3 = j2 - j;
        }
        hdaVar.h(hdaVar.a, hdaVar.b, 0, j3, j, sd.f, false);
        return hdaVar;
    }

    @Override // defpackage.oy3, defpackage.kda
    public final jda m(int i2, jda jdaVar, long j) {
        this.b.m(0, jdaVar, 0L);
        long j2 = jdaVar.p;
        long j3 = this.c;
        jdaVar.p = j2 + j3;
        jdaVar.m = this.e;
        jdaVar.f3400h = this.f;
        long j4 = jdaVar.l;
        if (j4 != C.TIME_UNSET) {
            long jMax = Math.max(j4, j3);
            jdaVar.l = jMax;
            long j5 = this.d;
            if (j5 != C.TIME_UNSET) {
                jMax = Math.min(jMax, j5);
            }
            jdaVar.l = jMax - j3;
        }
        long jG = iya.G(j3);
        long j6 = jdaVar.d;
        if (j6 != C.TIME_UNSET) {
            jdaVar.d = j6 + jG;
        }
        long j7 = jdaVar.e;
        if (j7 != C.TIME_UNSET) {
            jdaVar.e = j7 + jG;
        }
        return jdaVar;
    }
}
