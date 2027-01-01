package com.facebook.ads.redexgen.X;

import com.facebook.ads.AdExperienceType;
import com.facebook.ads.CacheFlag;
import com.facebook.ads.RewardData;
import com.facebook.ads.internal.protocol.AdPlacementType;
import java.util.EnumSet;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.fy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1850fy {
    public static String[] A0E = {"erlsxJKV5RGKo0fyhsjft4C8myFkBTFD", "xxCOSS58nTJL4g358MAx2boWparhVsnt", "50HA7KO7TX73z1", "kwTSvTyvqMkAeNvnsZNufhK8xoNKpC5A", "CvvJJ5wn5WoPjh", "PJeUG8MSArG13FCqdbuWaTyquTMQa3YW", "KbVXHt7uQSAfPtAdYM2eE220TAgmiqZ3", "QWgxf2msfb1fWKXeTjGnwNJbVHOPLzwf"};
    public int A00;
    public long A01;
    public RewardData A02;
    public EnumC2315nc A03;
    public String A04;
    public String A05;
    public boolean A06;
    public final InterfaceC2220m5 A07;
    public final EnumC2333nw A08;
    public final EnumC2334nx A09;
    public final String A0A;
    public final EnumSet<CacheFlag> A0B;
    public final int A0C;
    public final AdPlacementType A0D;

    public C1850fy(String str, EnumC2334nx enumC2334nx, AdPlacementType adPlacementType, EnumC2333nw enumC2333nw, int i2, InterfaceC2220m5 interfaceC2220m5) {
        this(str, enumC2334nx, adPlacementType, enumC2333nw, i2, EnumSet.of(CacheFlag.NONE), interfaceC2220m5);
    }

    public C1850fy(String str, EnumC2334nx enumC2334nx, AdPlacementType adPlacementType, EnumC2333nw enumC2333nw, int i2, EnumSet<CacheFlag> cacheFlags, InterfaceC2220m5 interfaceC2220m5) {
        this.A0A = str;
        this.A0D = adPlacementType;
        this.A08 = enumC2333nw;
        this.A0C = i2;
        this.A0B = cacheFlags;
        this.A09 = enumC2334nx;
        this.A00 = -1;
        this.A07 = interfaceC2220m5;
    }

    public final C2354oH A00(C1027Hi c1027Hi, C2338o1 c2338o1, AdExperienceType adExperienceType) {
        return new C2354oH(c1027Hi, this.A0A, this.A08 != null ? new C2471qE(this.A08.A04(), this.A08.A03()) : null, this.A09, this.A0C, c2338o1, AbstractC2477qK.A01(C2272mv.A0L(c1027Hi)), this.A04, adExperienceType != null ? adExperienceType.getAdExperienceType() : null, this.A07);
    }

    public final Set<AdPlacementType> A01() {
        LinkedHashSet linkedHashSet = new LinkedHashSet(2);
        if (this.A0D == AdPlacementType.BANNER && this.A09 == EnumC2334nx.A0C) {
            linkedHashSet.add(AdPlacementType.BANNER);
            linkedHashSet.add(AdPlacementType.MEDIUM_RECTANGLE);
            return linkedHashSet;
        }
        AdPlacementType adPlacementType = this.A0D;
        String[] strArr = A0E;
        if (strArr[1].charAt(17) != strArr[6].charAt(17)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0E;
        strArr2[1] = "zbxk3g2hc91z08wwyMRddWTvjbNPPYOq";
        strArr2[6] = "pRmd8QufQxWOhwmR0MzBqVe9WVYKkaUX";
        if (adPlacementType != null) {
            linkedHashSet.add(this.A0D);
            return linkedHashSet;
        }
        if (this.A08 == null) {
            linkedHashSet.add(AdPlacementType.NATIVE);
            return linkedHashSet;
        }
        if (this.A08 == EnumC2333nw.A07) {
            linkedHashSet.add(AdPlacementType.INTERSTITIAL);
            return linkedHashSet;
        }
        linkedHashSet.add(AdPlacementType.BANNER);
        return linkedHashSet;
    }

    public final void A02(int i2) {
        this.A00 = i2;
    }

    public final void A03(long j) {
        this.A01 = j;
    }

    public final void A04(RewardData rewardData) {
        this.A02 = rewardData;
    }

    public final void A05(EnumC2315nc enumC2315nc) {
        this.A03 = enumC2315nc;
    }

    public final void A06(String str) {
        this.A04 = str;
    }

    public final void A07(String str) {
        this.A05 = str;
    }

    public final void A08(boolean z) {
        this.A06 = z;
    }
}
