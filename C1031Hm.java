package com.facebook.ads.redexgen.X;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1031Hm implements InterfaceC1702dY {
    public static byte[] A01;
    public static String[] A02 = {"aROWSCJTZ7USEA9NykDAgKPqU9Hz2yMC", "Zqbs868sBagHNlYScp55lXssWh10RIQa", "mbYc5GC1jhCg", "AuzesFDqytnerPl8cSxQvwaSTNgSXgGN", "J34OJh55Zf7CVcps1JZJSO0d6JwePACZ", "sgVYwbqUus7", "7dh0o4NaZc6u8WRc1KGfxvMUmypAWeMQ", "ZE0swazaf"};
    public final /* synthetic */ C1026Hh A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            byte b = bArrCopyOfRange[i5];
            if (A02[3].charAt(2) == 'x') {
                throw new RuntimeException();
            }
            A02[0] = "5v5qZEzKm5dZGLy7lyhruzHwv9U4ulwR";
            bArrCopyOfRange[i5] = (byte) ((b ^ i4) ^ 108);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{5, 1, 13, 11, 9};
    }

    static {
        A01();
    }

    public C1031Hm(C1026Hh c1026Hh) {
        this.A00 = c1026Hh;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1702dY
    public final void ABp(Throwable th) {
        this.A00.A08().ABz(A00(0, 5, 0), AbstractC2195lf.A1e, new C2196lg(th));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1702dY
    public final void AC6(Throwable th) {
        this.A00.A08().ABz(A00(0, 5, 0), AbstractC2195lf.A1g, new C2196lg(th));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1702dY
    public final void AIh(String str, int i2, String str2, Long l, Long l2, C1687dJ c1687dJ) {
        C2158l2.A05(this.A00, c1687dJ.A06, c1687dJ.A08, c1687dJ.A09, c1687dJ.A07, c1687dJ.A03, i2, str2, l, l2, null);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1702dY
    public final void AIi(String str, boolean z, C1687dJ c1687dJ) {
        C2158l2.A04(this.A00, new C2157l1(c1687dJ.A06, c1687dJ.A08, c1687dJ.A07, c1687dJ.A03, str), z);
    }
}
