package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class I0 extends AbstractRunnableC2388oq {
    public static byte[] A01;
    public final /* synthetic */ C2120kP A00;

    static {
        A01();
    }

    public static String A00(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 18);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{62, 44, 44, 58, 43, 44};
    }

    public I0(C2120kP c2120kP) {
        this.A00 = c2120kP;
    }

    @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
    public final void A07() {
        try {
            JSONArray jSONArray = this.A00.A05.getJSONArray(A00(0, 6, 77));
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                C2118kN assetData = C2118kN.A00(jSONArray.getJSONObject(i2));
                this.A00.A09(assetData.A04, assetData);
            }
            this.A00.A02.A0X(new I2(this), new C2148ks(this.A00.A04, this.A00.A03));
        } catch (JSONException unused) {
            this.A00.A00.post(new I1(this));
        }
    }
}
