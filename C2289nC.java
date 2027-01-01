package com.facebook.ads.redexgen.X;

import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nC, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2289nC {
    public double A00;
    public EnumC2295nI A01;
    public EnumC2296nJ A02;
    public String A03;
    public String A04;
    public Map<String, String> A05;
    public boolean A06;

    public final C2289nC A00(double d) {
        this.A00 = d;
        return this;
    }

    public final C2289nC A01(EnumC2295nI enumC2295nI) {
        this.A01 = enumC2295nI;
        return this;
    }

    public final C2289nC A02(EnumC2296nJ enumC2296nJ) {
        this.A02 = enumC2296nJ;
        return this;
    }

    public final C2289nC A03(String str) {
        this.A03 = str;
        return this;
    }

    public final C2289nC A04(String str) {
        this.A04 = str;
        return this;
    }

    public final C2289nC A05(Map<String, String> mData) {
        this.A05 = mData;
        return this;
    }

    public final C2289nC A06(boolean z) {
        this.A06 = z;
        return this;
    }

    public final C2290nD A07(C2164lA c2164lA) {
        return new C2290nD(c2164lA, this.A04, this.A00, this.A03, this.A05, this.A01, this.A02, this.A06);
    }
}
