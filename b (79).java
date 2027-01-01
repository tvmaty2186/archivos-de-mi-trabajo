package io.bidmachine.iab.vast.activity;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        VastView.C c = new VastView.C();
        c.a = null;
        c.b = 5.0f;
        c.c = 0;
        c.d = 0;
        c.e = true;
        c.f = false;
        c.g = false;
        c.f3175h = false;
        c.f3176i = false;
        c.j = false;
        c.k = false;
        c.l = false;
        c.m = true;
        c.n = false;
        c.a = parcel.readString();
        c.b = parcel.readFloat();
        c.c = parcel.readInt();
        c.d = parcel.readInt();
        c.e = parcel.readByte() != 0;
        c.f = parcel.readByte() != 0;
        c.g = parcel.readByte() != 0;
        c.f3175h = parcel.readByte() != 0;
        c.f3176i = parcel.readByte() != 0;
        c.j = parcel.readByte() != 0;
        c.k = parcel.readByte() != 0;
        c.l = parcel.readByte() != 0;
        c.m = parcel.readByte() != 0;
        c.n = parcel.readByte() != 0;
        return c;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new VastView.C[i2];
    }
}
