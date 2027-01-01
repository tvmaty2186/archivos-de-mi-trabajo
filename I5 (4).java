package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import com.facebook.ads.NativeAd;
import com.facebook.ads.NativeAdBase;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class I5 implements InterfaceC1854g2 {
    public static byte[] A04;

    @Nullable
    public NativeAd.NativeOptions A00;
    public C2099k4 A01;
    public C1027Hi A02;
    public final NativeAdBase.MediaCacheFlag A03;

    static {
        A04();
    }

    public static String A03(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 87);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A04 = new byte[]{59, 52, 33, 60, 35, 48, 100, 127, 122, 127, 126, 102, 127};
    }

    public I5(@Nullable C2099k4 c2099k4, C1027Hi c1027Hi, NativeAdBase.MediaCacheFlag mediaCacheFlag, NativeAd.NativeOptions nativeOptions) {
        this.A00 = nativeOptions;
        this.A01 = c2099k4;
        this.A02 = c1027Hi;
        this.A03 = mediaCacheFlag;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1854g2
    public final void AEr(C2331nt c2331nt) {
        AbstractC2379oh.A00(new I8(this, c2331nt));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1854g2
    public final void AG2(List<C1125Lh> list) {
        C2155kz manager = new C2155kz(this.A02);
        String firstRequestId = A03(6, 7, 70);
        for (C1125Lh c1125Lh : list) {
            if (A03(6, 7, 70).equals(firstRequestId)) {
                firstRequestId = c1125Lh.A0G();
            }
            if (this.A03.equals(NativeAdBase.MediaCacheFlag.ALL)) {
                if (c1125Lh.A0E().A0I() != null) {
                    manager.A0c(new C2153kx(c1125Lh.A0E().A0I().getUrl(), c1125Lh.A0E().A0I().getHeight(), c1125Lh.A0E().A0I().getWidth(), c1125Lh.A0G(), A03(0, 6, 2)));
                }
                if (c1125Lh.A0E().A0H() != null) {
                    manager.A0c(new C2153kx(c1125Lh.A0E().A0H().getUrl(), c1125Lh.A0E().A0H().getHeight(), c1125Lh.A0E().A0H().getWidth(), c1125Lh.A0G(), A03(0, 6, 2)));
                }
                if (!TextUtils.isEmpty(c1125Lh.A0E().A0e())) {
                    manager.A0b(new C2151kv(c1125Lh.A0E().A0e(), c1125Lh.A0G(), A03(0, 6, 2), c1125Lh.A0E().A0D()));
                }
            }
        }
        manager.A0X(new I6(this, list), new C2148ks(firstRequestId, A03(0, 6, 2)));
    }
}
