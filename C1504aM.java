package com.facebook.ads.redexgen.X;

import android.os.Parcel;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.aM, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1504aM {
    public final int A00;
    public final long A01;

    public C1504aM(int i2, long j) {
        this.A00 = i2;
        this.A01 = j;
    }

    public /* synthetic */ C1504aM(int i2, long j, C1503aL c1503aL) {
        this(i2, j);
    }

    public static C1504aM A00(Parcel parcel) {
        return new C1504aM(parcel.readInt(), parcel.readLong());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A02(Parcel parcel) {
        parcel.writeInt(this.A00);
        parcel.writeLong(this.A01);
    }
}
