package com.facebook.ads.redexgen.X;

import android.os.Parcel;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aJ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1501aJ {
    public final int A00;
    public final long A01;
    public final long A02;

    public C1501aJ(int i2, long j, long j2) {
        this.A00 = i2;
        this.A02 = j;
        this.A01 = j2;
    }

    public /* synthetic */ C1501aJ(int i2, long j, long j2, C1500aI c1500aI) {
        this(i2, j, j2);
    }

    public static C1501aJ A00(Parcel parcel) {
        return new C1501aJ(parcel.readInt(), parcel.readLong(), parcel.readLong());
    }

    public final void A01(Parcel parcel) {
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A02);
        parcel.writeLong(this.A01);
    }
}
