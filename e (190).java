package com.mbridge.msdk.tracker.network;

import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public class e implements x {
    private int a;
    private long b;
    private int c;
    private final int d;

    public e(int i2, long j, int i3) {
        this.b = j;
        this.a = i2;
        this.d = i3;
    }

    @Override // com.mbridge.msdk.tracker.network.x
    public boolean a(b0 b0Var) {
        int i2 = this.c + 1;
        this.c = i2;
        return i2 <= this.d;
    }

    @Override // com.mbridge.msdk.tracker.network.x
    public int b() {
        return this.a;
    }

    @Override // com.mbridge.msdk.tracker.network.x
    public int c() {
        return this.c;
    }

    public e(int i2, int i3) {
        this(i2, ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS, i3);
    }

    public e() {
        this(2500, 1);
    }

    @Override // com.mbridge.msdk.tracker.network.x
    public long a() {
        return this.b;
    }
}
