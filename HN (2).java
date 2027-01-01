package com.facebook.ads.redexgen.X;

import com.applovin.shadow.okio.Utf8;
import com.facebook.ads.internal.settings.AdInternalSettings;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class HN implements InterfaceC2180lQ {
    public static byte[] A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 62);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A00 = new byte[]{0, 5, 16, 5, 27, 20, 22, 11, 7, 1, 23, 23, 13, 10, 3, 27, 11, 20, 16, 13, 11, 10, 23, 27, 7, 11, 17, 10, 16, 22, 29, 27, 15, 1, 29, 39, 34, 55, 34, 60, 51, 49, 44, 32, 38, 48, 48, 42, 45, 36, 60, 44, 51, 55, 42, 44, 45, 48, 60, 40, 38, 58, 36, 33, 52, 33, Utf8.REPLACEMENT_BYTE, 48, 50, 47, 35, 37, 51, 51, 41, 46, 39, Utf8.REPLACEMENT_BYTE, 47, 48, 52, 41, 47, 46, 51, Utf8.REPLACEMENT_BYTE, 51, 52, 33, 52, 37, Utf8.REPLACEMENT_BYTE, 43, 37, 57};
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2180lQ
    public final void ADM(InterfaceC2179lP interfaceC2179lP) {
        String[] stringArray;
        Integer integer;
        Integer integer2;
        if (!AdInternalSettings.sDataProcessingOptionsUpdate.getAndSet(false)) {
            return;
        }
        synchronized (AdInternalSettings.sSettingsBundle) {
            stringArray = AdInternalSettings.sSettingsBundle.getStringArray(A00(35, 27, 93));
            integer = AdInternalSettings.sSettingsBundle.getInteger(A00(0, 35, Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE));
            integer2 = AdInternalSettings.sSettingsBundle.getInteger(A00(62, 33, 94));
        }
        interfaceC2179lP.AH1(stringArray, integer, integer2);
    }
}
