package androidx.recyclerview.widget;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f0 implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        StaggeredGridLayoutManager.SavedState savedState = new StaggeredGridLayoutManager.SavedState();
        savedState.a = parcel.readInt();
        savedState.b = parcel.readInt();
        int i2 = parcel.readInt();
        savedState.c = i2;
        if (i2 > 0) {
            int[] iArr = new int[i2];
            savedState.d = iArr;
            parcel.readIntArray(iArr);
        }
        int i3 = parcel.readInt();
        savedState.e = i3;
        if (i3 > 0) {
            int[] iArr2 = new int[i3];
            savedState.f = iArr2;
            parcel.readIntArray(iArr2);
        }
        savedState.f254h = parcel.readInt() == 1;
        savedState.f255i = parcel.readInt() == 1;
        savedState.j = parcel.readInt() == 1;
        savedState.g = parcel.readArrayList(StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem.class.getClassLoader());
        return savedState;
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        return new StaggeredGridLayoutManager.SavedState[i2];
    }
}
