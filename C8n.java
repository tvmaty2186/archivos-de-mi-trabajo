package com.facebook.ads.redexgen.X;

import android.net.Uri;
import android.os.Looper;
import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8n, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C8n extends AbstractC1282Rv implements V4 {
    public static String[] A0D = {"aCCKp74F07xhks0wjUvUAOmke7ahumy3", "9yAdGChhzOrYvLlK7jxyWzYr2hB00EYR", "AU2N5WlA62GLL7yzjoonUPMRJtI3OVuj", "X4V0lMVEaRTDuPih5Dhtu8vWV1OA2igf", "peOHYqBZE6", "uU4ndoabaB4ymOQNkB8SKkaAeZXx9A8F", "bUyNtGoxVfGpgtNWB6WaPvyYmlQ53Sfo", "OkgGnovhzwhyAaFDcd6UqCls"};
    public long A00;
    public InterfaceC1177Ni A01;
    public InterfaceC1386Wb<XN> A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public final int A06;
    public final C1111Kr A07;
    public final C1342Ug A08;
    public final NN A09;
    public final InterfaceC1281Ru A0A;
    public final InterfaceC1360Uy A0B;
    public final X1 A0C;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wb != com.google.common.base.Supplier<com.facebook.ads.androidx.media3.exoplayer.util.ReleasableExecutor> */
    @MetaExoPlayerCustomization
    public C8n(C1342Ug c1342Ug, NN nn, InterfaceC1360Uy interfaceC1360Uy, InterfaceC1281Ru interfaceC1281Ru, X1 x1, int i2, InterfaceC1386Wb<XN> interfaceC1386Wb) {
        this.A07 = (C1111Kr) AbstractC1131Ln.A01(c1342Ug.A03);
        this.A08 = c1342Ug;
        this.A09 = nn;
        this.A0B = interfaceC1360Uy;
        this.A0A = interfaceC1281Ru == null ? InterfaceC1281Ru.A00 : interfaceC1281Ru;
        this.A0C = x1;
        this.A06 = i2;
        this.A04 = true;
        this.A00 = C.TIME_UNSET;
        this.A02 = interfaceC1386Wb;
    }

    private void A00() {
        final Timeline c8m = new C8m(this.A00, this.A05, false, this.A03, null, this.A08);
        if (this.A04) {
            Timeline timeline = new C8r(c8m) { // from class: com.facebook.ads.redexgen.X.4F
                @Override // com.facebook.ads.redexgen.X.C8r, com.facebook.ads.androidx.media3.common.Timeline
                public final UM A0I(int i2, UM um, boolean z) {
                    super.A0I(i2, um, z);
                    um.A05 = true;
                    return um;
                }

                @Override // com.facebook.ads.redexgen.X.C8r, com.facebook.ads.androidx.media3.common.Timeline
                public final UK A0L(int i2, UK uk, long j) {
                    super.A0L(i2, uk, j);
                    uk.A0F = true;
                    return uk;
                }
            };
            c8m = timeline;
        }
        A05(c8m);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1282Rv
    public final void A09() {
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1282Rv
    public final void A0A(InterfaceC1177Ni interfaceC1177Ni) {
        this.A01 = interfaceC1177Ni;
        this.A0A.AIH();
        this.A0A.AKw((Looper) AbstractC1131Ln.A01(Looper.myLooper()), A00());
        A00();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1345Uj
    @MetaExoPlayerCustomization
    public final InterfaceC1272Rl A65(C1271Rk c1271Rk, InterfaceC1396Wm interfaceC1396Wm, long j) {
        TE teA5r = this.A09.A5r();
        if (this.A01 != null) {
            teA5r.A4T(this.A01);
        }
        Uri uri = this.A07.A00;
        InterfaceC1361Uz interfaceC1361UzA66 = this.A0B.A66(QD.A03);
        InterfaceC1281Ru interfaceC1281Ru = this.A0A;
        C1276Rp c1276RpA01 = A01(c1271Rk);
        X1 x1 = this.A0C;
        C1356Uu c1356UuA02 = A02(c1271Rk);
        String str = this.A07.A04;
        int i2 = this.A06;
        XN xn = this.A02 != null ? this.A02.get() : null;
        if (A0D[3].charAt(15) != 'h') {
            throw new RuntimeException();
        }
        String[] strArr = A0D;
        strArr[7] = "mg70WGikq5hXOPBSzr51jpiB";
        strArr[4] = "U6N8G9lzc0";
        return new C8p(uri, teA5r, interfaceC1361UzA66, interfaceC1281Ru, c1276RpA01, x1, c1356UuA02, this, interfaceC1396Wm, str, i2, xn);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1345Uj
    public final void ADK() {
    }

    @Override // com.facebook.ads.redexgen.X.V4
    public final void AH7(long j, boolean z, boolean z2) {
        if (j == C.TIME_UNSET) {
            j = this.A00;
        }
        if (!this.A04 && this.A00 == j && this.A05 == z && this.A03 == z2) {
            return;
        }
        this.A00 = j;
        this.A05 = z;
        this.A03 = z2;
        this.A04 = false;
        A00();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1345Uj
    public final void AIy(InterfaceC1272Rl interfaceC1272Rl) {
        ((C8p) interfaceC1272Rl).A0a();
    }
}
