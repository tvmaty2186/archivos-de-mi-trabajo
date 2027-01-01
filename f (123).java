package com.newleaf.app.android.victor.manager;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        HallRollShelfLayoutManager.SavedState savedState = new HallRollShelfLayoutManager.SavedState();
        savedState.a = parcel.readInt();
        savedState.b = parcel.readFloat();
        savedState.c = parcel.readInt() == 1;
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new HallRollShelfLayoutManager.SavedState[i2];
    }
}
