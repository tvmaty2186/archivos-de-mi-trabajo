package com.facebook.ads.redexgen.X;

import android.app.Activity;
import android.os.Bundle;
import com.facebook.ads.internal.api.AudienceNetworkExportedActivityApi;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.n9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2286n9 implements AudienceNetworkExportedActivityApi {
    public static byte[] A01;
    public static String[] A02 = {"lqcZKkXS6TgOyt76sZ5yjVO68Nd1QdQN", "bQWyI3suGbnh3U5StjCALiPIzXDV3Wa6", "hqk98641WxUvYLytASVEQqAqBzewRvKz", "WJUhx8cI8X6XmYecnMlLMKWkuLUkkXH9", "MP1e4gCZR", "1EPuqCSCyQ9J2YoomIIpPWX0Nb9xTOcz", "0suERcaSwAa0E2CxcbYZCTLc9cS16", "2TigNonfP4HCMPOeSAXXuXDynNOGBzuQ"};
    public final Activity A00;

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 97);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        byte[] bArr = {126, 121, 99, 104, 101, 97, 104, 118, 103, 103, 104, 120, 101, 126, 114, 121, 99, 118, 99, 126, 120, 121, 104, 124, 114, 110, 61, 58, 60, 49, 47, 42, 49, 39, 42, 49, 37, 43, 55};
        if (A02[2].charAt(23) != 'q') {
            throw new RuntimeException();
        }
        A02[2] = "wLiEtUSufX2SvKxRiuuw2ghqe6rTYyXA";
        A01 = bArr;
    }

    static {
        A01();
    }

    public C2286n9(Activity activity) {
        this.A00 = activity;
    }

    private void A02(int i2) {
        this.A00.setResult(i2);
        this.A00.finish();
    }

    private boolean A03(C2285n8 c2285n8) {
        String callingPackage = this.A00.getCallingPackage();
        if (callingPackage != null) {
            String callingPackage2 = c2285n8.A04;
            if (callingPackage.equals(callingPackage2)) {
                return true;
            }
        }
        A02(12);
        if (c2285n8.A00 instanceof C1093Jz) {
            ((C1093Jz) c2285n8.A00).A0F().A0F().AJ8();
        }
        if (c2285n8.A00 instanceof C1090Jw) {
            ((C1090Jw) c2285n8.A00).A0H().A0F().AJ8();
            return false;
        }
        return false;
    }

    @Override // com.facebook.ads.internal.api.AudienceNetworkExportedActivityApi
    public final void onCreate(Bundle bundle) {
        C1027Hi c1027HiA05 = C2082jn.A05(this.A00, UUID.randomUUID().toString());
        if (this.A00.isTaskRoot()) {
            c1027HiA05.A0F().AJ0();
            A02(10);
            return;
        }
        String adId = this.A00.getIntent().getStringExtra(A00(26, 13, 15));
        if (adId == null) {
            c1027HiA05.A0F().AJ4();
            A02(11);
            return;
        }
        C2285n8 c2285n8A04 = C1018Gz.A00().A04(adId);
        InterfaceC1859g7 interfaceC1859g7 = c2285n8A04 != null ? c2285n8A04.A00 : null;
        if (A02[6].length() == 29) {
            A02[6] = "3hvfYctBGPg0BeMvR8jiqRXkEjCpv";
            if (c2285n8A04 != null && (interfaceC1859g7 instanceof C1090Jw)) {
                if (!A03(c2285n8A04)) {
                    return;
                }
                C1090Jw c1090Jw = (C1090Jw) interfaceC1859g7;
                c1090Jw.A0G().A01().A0J(this.A00);
                c1090Jw.A0M(this.A00.getIntent().getIntExtra(A00(0, 26, 86), -1), 0L);
            } else {
                if (c2285n8A04 != null) {
                    boolean z = interfaceC1859g7 instanceof C1093Jz;
                    if (A02[1].charAt(21) == 'i') {
                        A02[2] = "XUW1n7Q8abvbP2RLETYRfIyqCZkI4d7q";
                        if (z) {
                            if (!A03(c2285n8A04)) {
                                return;
                            }
                            C1093Jz c1093Jz = (C1093Jz) interfaceC1859g7;
                            c1093Jz.A0E().A05().A0J(this.A00);
                            c1093Jz.A0J();
                        }
                    }
                }
                c1027HiA05.A0F().AJW();
                A02(13);
                return;
            }
            this.A00.setResult(-1);
            this.A00.finish();
            return;
        }
        throw new RuntimeException();
    }
}
