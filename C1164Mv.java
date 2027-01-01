package com.facebook.ads.redexgen.X;

import com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSink;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Mv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1164Mv implements NK {
    public InterfaceC1740eB A02;
    public long A01 = 5242880;
    public int A00 = CacheDataSink.DEFAULT_BUFFER_SIZE;

    public final C1164Mv A00(InterfaceC1740eB interfaceC1740eB) {
        this.A02 = interfaceC1740eB;
        return this;
    }

    @Override // com.facebook.ads.redexgen.X.NK
    public final C1163Mu A5q() {
        return new C1163Mu((InterfaceC1740eB) AbstractC1131Ln.A01(this.A02), this.A01, this.A00);
    }
}
