package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kP, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2120kP {
    public static byte[] A07;
    public static String[] A08 = {"QC6ROF3GbFPL6U2BchtfuOIlWA", "mAXyphBg0ZoA2", "nmk1i7vNQUMlLTVPnMJLcVhB6M", "xf2dPS9SncVtV17kxTxgHOfrSuJpis3", "Y24xgR3", "pU5dMF2zEzzc2yzou8JPWDE5BQxzeO1x", "dnQEZ1usH0f6s5VsA3sVBX2XHmBfQenJ", "5qnsTvKOcggfe9NlhRnI8aAzom1PIzJ"};
    public final Handler A00;
    public final InterfaceC2119kO A01;
    public final C2155kz A02;
    public final String A03;
    public final String A04;
    public final JSONObject A05;
    public final boolean A06;

    public static String A03(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 52);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A07() {
        A07 = new byte[]{72, 90, 90, 76, 93, 90, 78, 65, 68, 77, 105, 109, 97, 103, 101, 0, 31, 18, 19, 25};
    }

    static {
        A07();
    }

    public C2120kP(C2155kz c2155kz, JSONObject jSONObject, String str, String str2, boolean z, InterfaceC2119kO interfaceC2119kO) {
        this.A02 = c2155kz;
        this.A05 = jSONObject;
        this.A03 = str;
        this.A04 = str2;
        this.A06 = z && A0A(this.A05);
        this.A01 = interfaceC2119kO;
        this.A00 = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A09(boolean z, C2118kN c2118kN) {
        String strA03 = A03(6, 4, 28);
        String strA04 = A03(15, 5, 66);
        String strA05 = A03(10, 5, 52);
        if (z) {
            boolean zEquals = strA05.equals(c2118kN.A02);
            if (A08[6].charAt(22) == 'q') {
                throw new RuntimeException();
            }
            String[] strArr = A08;
            strArr[3] = "Ngd5gA2SMQ4Pqx2mjoy1oHjbJUKCicI";
            strArr[7] = "LorLYeRbgteEMpgZiQ82pTGbH7n24yI";
            if (zEquals) {
                this.A02.A0d(new C2153kx(c2118kN.A03, -1, -1, this.A04, this.A03));
                return;
            } else if (strA04.equals(c2118kN.A02)) {
                this.A02.A0a(new C2151kv(c2118kN.A03, this.A04, this.A03));
                return;
            } else {
                if (!strA03.equals(c2118kN.A02)) {
                    return;
                }
                this.A02.A0Z(new C2151kv(c2118kN.A03, this.A04, this.A03));
                return;
            }
        }
        if (strA05.equals(c2118kN.A02)) {
            this.A02.A0c(new C2153kx(c2118kN.A03, -1, -1, this.A04, this.A03));
        } else if (strA04.equals(c2118kN.A02)) {
            this.A02.A0b(new C2151kv(c2118kN.A03, this.A04, this.A03));
        } else {
            if (!strA03.equals(c2118kN.A02)) {
                return;
            }
            this.A02.A0Y(new C2151kv(c2118kN.A03, this.A04, this.A03));
        }
    }

    public static boolean A0A(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.has(A03(0, 6, 29));
    }

    public final void A0B() {
        if (!this.A06) {
            this.A01.ADu();
        }
        ExecutorC2500qh.A06.execute(new I0(this));
    }
}
