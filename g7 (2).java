package io.adjoe.core.net;

import defpackage.ij6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g7 extends i1 {
    public String a;
    public String b;
    public String c;
    public long d;
    public boolean e;
    public String f;
    public String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f3051h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f3052i;
    public String j;
    public String k;
    public String l;
    public long m;
    public long n;
    public long o;
    public int p;
    public boolean q;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g7.class != obj.getClass()) {
            return false;
        }
        g7 g7Var = (g7) obj;
        if (this.d == g7Var.d && this.e == g7Var.e && this.m == g7Var.m && this.n == g7Var.n && this.a.equals(g7Var.a) && io.adjoe.sdk.internal.o.a(this.f, g7Var.f)) {
            return io.adjoe.sdk.internal.o.a(this.g, g7Var.g);
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        long j = this.d;
        int i2 = (((iHashCode + ((int) (j ^ (j >>> 32)))) * 31) + (this.e ? 1 : 0)) * 31;
        String str = this.f;
        int iHashCode2 = (i2 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.g;
        int iHashCode3 = str2 != null ? str2.hashCode() : 0;
        long j2 = this.m;
        int i3 = (((iHashCode2 + iHashCode3) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.n;
        return i3 + ((int) (j3 ^ (j3 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PartnerApp{packageName='");
        sb.append(this.a);
        sb.append("', installClicked=");
        sb.append(this.d);
        sb.append(", installed=");
        sb.append(this.e);
        sb.append(", clickUUID='");
        sb.append(this.f);
        sb.append("', viewUUID='");
        sb.append(this.g);
        sb.append("', creativeSetUUID='");
        sb.append(this.f3051h);
        sb.append("', targetingGroupUUID='");
        sb.append(this.f3052i);
        sb.append("', clickURL='");
        sb.append(this.j);
        sb.append("', viewURL='");
        sb.append(this.k);
        sb.append("', campaignUUID='");
        sb.append(this.l);
        sb.append("', usage=");
        sb.append(this.m);
        sb.append(", lastRewardTime=");
        sb.append(this.n);
        sb.append(", postInstallRewardCoins=");
        sb.append(this.p);
        sb.append(", CampaignType=");
        return ij6.i('}', this.c, sb);
    }
}
