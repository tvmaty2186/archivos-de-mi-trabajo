package com.facebook.ads.redexgen.X;

import android.os.Handler;
import com.applovin.shadow.okio.Utf8;
import com.facebook.ads.AdSize;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.ads.internal.protocol.AdErrorType;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class KC implements InterfaceC2356oJ {
    public static byte[] A0E;
    public static String[] A0F = {"Um", "5O6Pi5UhekEiJBNtL2", "ByBiFstlzS", "VNZICTTmM6bBZ", "I3ykA2cHAONkN", "xnUs6VMzToWHuFoC", "Qkjm3fg24P6DD7pmZ7L4neN1zLjqdukp", "LFB8Dcv49A6aPeUL"};
    public InterfaceC1854g2 A00;
    public C2214ly A01;
    public String A02;
    public boolean A03;
    public final int A04;
    public final Handler A05;
    public final AdSize A06;
    public final C1782es A07;
    public final C1027Hi A08;
    public final InterfaceC2293nG A09;
    public final EnumC2334nx A0A;
    public final C2357oK A0B;
    public final Runnable A0C;
    public final String A0D;

    public static String A03(int i2, int i3, int i4) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i2, i2 + i3);
        int i5 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A0F[2].length() != 10) {
                throw new RuntimeException();
            }
            A0F[1] = "uoxYJqIRleds8fPMMv";
            if (i5 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i5] = (byte) ((bArrCopyOfRange[i5] - i4) - 87);
            i5++;
        }
    }

    public static void A05() {
        byte[] bArr = {64, 65, -14, 66, 62, 51, 53, 55, Utf8.REPLACEMENT_BYTE, 55, 64, 70, -14, 59, 64, -14, 68, 55, 69, 66, 65, 64, 69, 55};
        if (A0F[0].length() != 2) {
            throw new RuntimeException();
        }
        A0F[1] = "dKV76OJFyRmVPWeRzZ";
        A0E = bArr;
    }

    static {
        A05();
        AbstractC2497qe.A02();
    }

    public KC(C1027Hi c1027Hi, String str, EnumC2334nx enumC2334nx, AdSize adSize, int i2) {
        this.A08 = c1027Hi;
        this.A0D = str;
        this.A0A = enumC2334nx;
        this.A06 = adSize;
        this.A04 = i2;
        this.A0B = new C2357oK(this.A08);
        this.A0B.A0R(this);
        this.A07 = new C1782es();
        this.A03 = true;
        this.A05 = new Handler();
        this.A0C = new G2<KC>(this) { // from class: com.facebook.ads.redexgen.X.7b
            public static String[] A00 = {"ByMq6MLqhjUJsdWB3RBIp", "zuOr3", "msyHKBX3wHVeYE5obxbctQprcgEzI02t", "I3sOgeRwcNYGF4oixOV5Q17", "dcB", "ibtCqc8qysdz0E5AMIDmPhuL1XZA", "mNtKCg4kzaH6sXUtb2oDuqx2", "ObFvkEusatMYzjWaq72f4FkWXHrQjerH"};

            {
                super(this);
            }

            @Override // com.facebook.ads.redexgen.X.AbstractRunnableC2388oq
            public final void A07() {
                KC kcA08 = A08();
                if (kcA08 == null) {
                    return;
                }
                C1027Hi c1027Hi2 = kcA08.A08;
                String[] strArr = A00;
                if (strArr[3].length() == strArr[4].length()) {
                    throw new RuntimeException();
                }
                A00[5] = "SiVLKh";
                if (C2515qw.A02(c1027Hi2)) {
                    kcA08.A07();
                } else {
                    kcA08.A05.postDelayed(kcA08.A0C, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
                }
            }
        };
        this.A09 = c1027Hi.A0A();
        DynamicLoaderFactory.makeLoader(this.A08).getInitApi().onAdLoadInvoked(this.A08);
    }

    private List<C1125Lh> A04() {
        C2214ly c2214ly = this.A01;
        final ArrayList arrayList = new ArrayList(c2214ly.A02());
        for (C2212lw c2212lwA04 = c2214ly.A04(); c2212lwA04 != null; c2212lwA04 = c2214ly.A04()) {
            InterfaceC1777en interfaceC1777enA00 = this.A07.A00(this.A08, AdPlacementType.NATIVE);
            if (interfaceC1777enA00 != null && interfaceC1777enA00.A9N() == AdPlacementType.NATIVE) {
                final C1125Lh nativeAdapter = (C1125Lh) interfaceC1777enA00;
                nativeAdapter.A0L(this.A08, new KD() { // from class: com.facebook.ads.redexgen.X.7c
                    @Override // com.facebook.ads.redexgen.X.InterfaceC1792f2
                    public final void AG0(C1125Lh c1125Lh) {
                        arrayList.add(nativeAdapter);
                    }
                }, this.A09, new C1851fz(c2212lwA04.A04(), c2214ly.A05(), this.A0D, c2214ly.A05().A0C()), GT.A0K());
            }
        }
        return arrayList;
    }

    public final void A06() {
        this.A03 = false;
        this.A05.removeCallbacks(this.A0C);
    }

    public final void A07() {
        try {
            this.A0B.A0Q(new C2354oH(this.A08, this.A0D, this.A06 != null ? new C2471qE(this.A06.getWidth(), this.A06.getHeight()) : null, this.A0A, this.A04, new C2338o1(this.A08, null, null, null), AbstractC2477qK.A01(C2272mv.A0L(this.A08)), this.A02, null, new K5()));
        } catch (C2332nu e) {
            AEr(C2331nt.A02(e));
        }
    }

    public final void A08(InterfaceC1854g2 interfaceC1854g2) {
        this.A00 = interfaceC1854g2;
    }

    public final void A09(String str) {
        this.A02 = str;
    }

    public final boolean A0A() {
        return this.A01 == null || this.A01.A0H();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2356oJ
    public final void AEr(C2331nt c2331nt) {
        if (this.A03) {
            this.A05.postDelayed(this.A0C, 1800000L);
        }
        InterfaceC1854g2 interfaceC1854g2 = this.A00;
        if (A0F[2].length() != 10) {
            throw new RuntimeException();
        }
        A0F[2] = "yGn7NPCZVX";
        if (interfaceC1854g2 != null) {
            this.A00.AEr(c2331nt);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2356oJ
    public final void AHE(GG gg) {
        C2214ly c2214lyA00 = gg.A00();
        if (c2214lyA00 != null) {
            if (this.A03) {
                long jA0A = c2214lyA00.A05().A0A();
                if (jA0A == 0) {
                    jA0A = 1800000;
                }
                this.A05.postDelayed(this.A0C, jA0A);
            }
            this.A01 = c2214lyA00;
            List<C1125Lh> listA04 = A04();
            if (this.A00 != null) {
                if (listA04.isEmpty()) {
                    this.A00.AEr(C2331nt.A01(AdErrorType.NO_FILL, A03(0, 0, 68)));
                    return;
                } else {
                    this.A00.AG2(listA04);
                    return;
                }
            }
            return;
        }
        throw new IllegalStateException(A03(0, 24, Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE));
    }
}
