package com.facebook.ads.redexgen.X;

import android.net.TrafficStats;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.kw, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class CallableC2152kw implements Callable<Boolean> {
    public static byte[] A02;
    public static String[] A03 = {"4L70rbdc", "PBHhMXx0npnpwTY", "91GJPzFmEyeOW3DYeKz29HPCrWXW0gNC", "umTRidE45okZulrVlJrHIV8", "kRbho3HgdeG0CdJ8rA209tRImftPXEnI", "60YY30c8MY", "ZuHjaYDngPTOcLYvMZdLe8TI8ruUn8GD", "lL0vcWHD5F"};
    public final C2151kv A00;
    public final /* synthetic */ C2155kz A01;

    public static String A01(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i2, i2 + i3);
        for (int i5 = 0; i5 < bArrCopyOfRange.length; i5++) {
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] ^ i4) ^ 32);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A02 = new byte[]{114, 126, 109, 116, 106, 111, 43, 52, 57, 56, 50};
        if (A03[1].length() != 15) {
            throw new RuntimeException();
        }
        String[] strArr = A03;
        strArr[7] = "XFV0lH04tD";
        strArr[5] = "8rdCtS3Igw";
    }

    static {
        A02();
    }

    public CallableC2152kw(C2155kz c2155kz, C2151kv c2151kv) {
        this.A01 = c2155kz;
        this.A00 = c2151kv;
    }

    private final Boolean A00() throws Throwable {
        String strA01;
        if (AbstractC2380oi.A02(this)) {
            return null;
        }
        try {
            TrafficStats.setThreadStatsTag(61453);
            if (this.A00.A04) {
                strA01 = A01(0, 6, 63);
            } else {
                strA01 = A01(6, 5, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE);
            }
            String str = this.A00.A08;
            String creativeType = this.A00.A07;
            C1687dJ c1687dJ = new C1687dJ(str, creativeType, this.A00.A06, strA01, this.A00.A02, this.A00.A05);
            c1687dJ.A04 = this.A00.A03;
            c1687dJ.A02 = this.A00.A01;
            c1687dJ.A05 = this.A00.A04;
            if (C2158l2.A06(this.A01.A04)) {
                C2155kz.A0F.put(this.A00.A08, c1687dJ);
            }
            return Boolean.valueOf(C2155kz.A03(this.A01.A04.A02()).AJy(c1687dJ) != null);
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
            return null;
        }
    }

    @Override // java.util.concurrent.Callable
    public final /* bridge */ /* synthetic */ Boolean call() throws Exception {
        if (AbstractC2380oi.A02(this)) {
            return null;
        }
        try {
            return A00();
        } catch (Throwable th) {
            AbstractC2380oi.A00(th, this);
            return null;
        }
    }
}
