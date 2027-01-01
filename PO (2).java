package com.facebook.ads.redexgen.X;

import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class PO {
    public static final C1271Rk A0E = new C1271Rk(new Object());
    public final int A00;
    public final long A01;
    public final long A02;
    public final Timeline A03;
    public final C1271Rk A04;
    public final C1271Rk A05;
    public final RY A06;
    public final C1393Wj A07;

    @MetaExoPlayerCustomization
    public final EnumC1431Xz A08;

    @MetaExoPlayerCustomization
    public final boolean A09;
    public final boolean A0A;
    public volatile long A0B;
    public volatile long A0C;
    public volatile long A0D;

    public PO(Timeline timeline, long j, RY ry, C1393Wj c1393Wj) {
        this(timeline, A0E, j, C.TIME_UNSET, 1, false, ry, c1393Wj, A0E, j, j, j, EnumC1431Xz.A09, false);
    }

    @MetaExoPlayerCustomization
    public PO(Timeline timeline, C1271Rk c1271Rk, long j, long j2, int i2, boolean z, RY ry, C1393Wj c1393Wj, C1271Rk c1271Rk2, long j3, long j4, long j5) {
        this(timeline, c1271Rk, j, j2, i2, z, ry, c1393Wj, c1271Rk2, j3, j4, j5, EnumC1431Xz.A09, false);
    }

    @MetaExoPlayerCustomization
    public PO(@MetaExoPlayerCustomization(type = {"NEW_METHOD_ARGS"}) Timeline timeline, @MetaExoPlayerCustomization(type = {"NEW_METHOD_ARGS"}) C1271Rk c1271Rk, long j, long j2, int i2, boolean z, RY ry, C1393Wj c1393Wj, C1271Rk c1271Rk2, long j3, long j4, long j5, EnumC1431Xz enumC1431Xz, boolean z2) {
        this.A03 = timeline;
        this.A05 = c1271Rk;
        this.A02 = j;
        this.A01 = j2;
        this.A0C = j;
        this.A00 = i2;
        this.A0A = z;
        this.A06 = ry;
        this.A07 = c1393Wj;
        this.A04 = c1271Rk2;
        this.A0B = j3;
        this.A0D = j4;
        this.A0C = j5;
        this.A08 = enumC1431Xz;
        this.A09 = z2;
    }

    public static void A00(PO po, PO po2) {
        po2.A0C = po.A0C;
        po2.A0B = po.A0B;
        po2.A0D = po.A0D;
    }

    public final PO A01(int i2) {
        PO po = new PO(this.A03, this.A05, this.A02, this.A01, i2, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, po);
        return po;
    }

    @MetaExoPlayerCustomization
    public final PO A02(int i2, EnumC1431Xz enumC1431Xz, boolean z) {
        PO po = new PO(this.A03, this.A05, this.A02, this.A01, i2, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, enumC1431Xz, z);
        A00(this, po);
        return po;
    }

    @MetaExoPlayerCustomization
    public final PO A03(int i2, boolean z) {
        PO po = new PO(this.A03, this.A05, this.A02, this.A01, i2, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, z);
        A00(this, po);
        return po;
    }

    public final PO A04(Timeline timeline) {
        PO po = new PO(timeline, this.A05, this.A02, this.A01, this.A00, this.A0A, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, po);
        return po;
    }

    public final PO A05(C1271Rk c1271Rk) {
        return new PO(this.A03, this.A05, this.A02, this.A01, this.A00, this.A0A, this.A06, this.A07, c1271Rk, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
    }

    public final PO A06(C1271Rk c1271Rk, long j, long j2, long j3) {
        long j4 = j2;
        Timeline timeline = this.A03;
        if (!c1271Rk.A00()) {
            j4 = C.TIME_UNSET;
        }
        return new PO(timeline, c1271Rk, j, j4, this.A00, this.A0A, this.A06, this.A07, this.A04, this.A0B, j3, j);
    }

    public final PO A07(RY ry, C1393Wj c1393Wj) {
        PO po = new PO(this.A03, this.A05, this.A02, this.A01, this.A00, this.A0A, ry, c1393Wj, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, po);
        return po;
    }

    public final PO A08(boolean z) {
        PO po = new PO(this.A03, this.A05, this.A02, this.A01, this.A00, z, this.A06, this.A07, this.A04, this.A0B, this.A0D, this.A0C, this.A08, this.A09);
        A00(this, po);
        return po;
    }
}
