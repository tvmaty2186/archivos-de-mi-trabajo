package com.facebook.ads.redexgen.X;

import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1442Yl {
    public static final C1442Yl A03 = new C1442Yl(-3, C.TIME_UNSET, -1);
    public final int A00;
    public final long A01;
    public final long A02;

    public C1442Yl(int i2, long j, long j2) {
        this.A00 = i2;
        this.A02 = j;
        this.A01 = j2;
    }

    public static C1442Yl A03(long j) {
        return new C1442Yl(0, C.TIME_UNSET, j);
    }

    public static C1442Yl A04(long j, long j2) {
        return new C1442Yl(-1, j, j2);
    }

    public static C1442Yl A05(long j, long j2) {
        return new C1442Yl(-2, j, j2);
    }
}
