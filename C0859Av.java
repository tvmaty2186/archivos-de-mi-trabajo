package com.facebook.ads.redexgen.X;

import android.widget.TextView;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Av, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0859Av extends TextView implements InterfaceC1732e3 {
    public static byte[] A02;
    public static final int A03;
    public C0868Be A00;
    public final AbstractC2241mQ<C5V> A01;

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 96);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A02 = new byte[]{-51, -40, -38, 12, -30, -51, -40, -38, 12, -59, -59, -49, -59, -59};
    }

    static {
        A04();
        A03 = (int) (AbstractC2454px.A02 * 6.0f);
    }

    public C0859Av(C1027Hi c1027Hi) {
        super(c1027Hi);
        this.A01 = new C0860Aw(this);
        AbstractC2495qc.A0W(this, AbstractC2495qc.A06(855638016, A03));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String A02(long j) {
        if (j <= 0) {
            return A01(9, 5, 53);
        }
        long minutes = TimeUnit.MILLISECONDS.toMinutes(j);
        long minutes2 = TimeUnit.MILLISECONDS.toSeconds(j % ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
        return String.format(Locale.US, A01(0, 9, 72), Long.valueOf(minutes), Long.valueOf(minutes2));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1732e3
    public final void ABd(C0868Be c0868Be) {
        this.A00 = c0868Be;
        if (this.A00 != null) {
            this.A00.getEventBus().A05(this.A01);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1732e3
    public final void ALp(C0868Be c0868Be) {
        this.A00 = c0868Be;
        if (this.A00 != null) {
            this.A00.getEventBus().A06(this.A01);
        }
    }
}
