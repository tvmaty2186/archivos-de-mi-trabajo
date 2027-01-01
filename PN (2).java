package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.extractor.mkv.MatroskaExtractor;
import java.io.IOException;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class PN implements InterfaceC1514aW {
    public final /* synthetic */ MatroskaExtractor A00;

    public PN(MatroskaExtractor matroskaExtractor) {
        this.A00 = matroskaExtractor;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1514aW
    public final void A5B(int i2, int i3, Q9 q9) throws IOException {
        this.A00.A0U(i2, i3, q9);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1514aW
    public final void A6w(int i2) throws L9 {
        this.A00.A0S(i2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1514aW
    public final void A7A(int i2, double d) throws L9 {
        this.A00.A0T(i2, d);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1514aW
    public final int A8V(int i2) {
        return this.A00.A0R(i2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1514aW
    public final void AAv(int i2, long j) throws L9 {
        this.A00.A0V(i2, j);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1514aW
    public final boolean ABE(int i2) {
        return this.A00.A0Y(i2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1514aW
    public final void ALS(int i2, long j, long j2) throws L9 {
        this.A00.A0W(i2, j, j2);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1514aW
    public final void ALd(int i2, String str) throws L9 {
        this.A00.A0X(i2, str);
    }
}
