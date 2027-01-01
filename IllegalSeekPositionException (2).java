package androidx.media3.common;

import defpackage.mda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final mda timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(mda mdaVar, int i2, long j) {
        this.windowIndex = i2;
        this.positionMs = j;
    }
}
