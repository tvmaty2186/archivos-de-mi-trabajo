package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.common.Metadata;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.util.Arrays;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.On, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1208On extends AbstractC1567bN {
    public static byte[] A01;
    public static final byte[] A02;
    public static final byte[] A03;
    public boolean A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 1);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{-46, -26, -43, -38, -32, -96, -32, -31, -26, -28};
    }

    static {
        A01();
        A03 = new byte[]{79, 112, 117, 115, 72, 101, 97, 100};
        A02 = new byte[]{79, 112, 117, 115, 84, 97, 103, 115};
    }

    public static boolean A02(C1153Mk c1153Mk) {
        return A03(c1153Mk, A03);
    }

    public static boolean A03(C1153Mk c1153Mk, byte[] bArr) {
        if (c1153Mk.A07() < bArr.length) {
            return false;
        }
        int iA09 = c1153Mk.A09();
        int startPosition = bArr.length;
        byte[] header = new byte[startPosition];
        int startPosition2 = bArr.length;
        c1153Mk.A0k(header, 0, startPosition2);
        c1153Mk.A0f(iA09);
        return Arrays.equals(header, bArr);
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1567bN
    public final long A0E(C1153Mk c1153Mk) {
        return A0D(ZF.A05(c1153Mk.A0l()));
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1567bN
    public final void A0I(boolean z) {
        super.A0I(z);
        if (z) {
            this.A00 = false;
        }
    }

    @Override // com.facebook.ads.redexgen.X.AbstractC1567bN
    @EnsuresNonNullIf
    @MetaExoPlayerCustomization
    public final boolean A0J(C1153Mk c1153Mk, long j, C1566bM c1566bM) throws L9 {
        if (A03(c1153Mk, A03)) {
            byte[] headerBytes = Arrays.copyOf(c1153Mk.A0l(), c1153Mk.A0A());
            int iA01 = ZF.A01(headerBytes);
            List<byte[]> listA06 = ZF.A06(headerBytes);
            if (c1566bM.A00 != null) {
                return true;
            }
            c1566bM.A00 = new C1098Ke().A11(A00(0, 10, 112)).A0b(iA01).A0m(48000).A12(listA06).A14();
            return true;
        }
        if (A03(c1153Mk, A02)) {
            AbstractC1131Ln.A02(c1566bM.A00);
            if (this.A00) {
                return true;
            }
            this.A00 = true;
            c1153Mk.A0g(A02.length);
            ZT commentHeader = ZW.A05(c1153Mk, false, false);
            Metadata vorbisMetadata = ZW.A02(XR.A02(commentHeader.A02));
            if (vorbisMetadata == null) {
                return true;
            }
            c1566bM.A00 = c1566bM.A00.A07().A0v(vorbisMetadata.A04(c1566bM.A00.A0P)).A14();
            return true;
        }
        AbstractC1131Ln.A02(c1566bM.A00);
        return false;
    }
}
