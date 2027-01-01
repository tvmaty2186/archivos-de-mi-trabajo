package androidx.fragment.app;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b implements Parcelable.Creator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                return new BackStackRecordState(parcel);
            case 1:
                return new BackStackState(parcel);
            case 2:
                FragmentManager$LaunchedFragmentInfo fragmentManager$LaunchedFragmentInfo = new FragmentManager$LaunchedFragmentInfo();
                fragmentManager$LaunchedFragmentInfo.a = parcel.readString();
                fragmentManager$LaunchedFragmentInfo.b = parcel.readInt();
                return fragmentManager$LaunchedFragmentInfo;
            case 3:
                return new FragmentManagerState(parcel);
            default:
                return new FragmentState(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.a) {
            case 0:
                return new BackStackRecordState[i2];
            case 1:
                return new BackStackState[i2];
            case 2:
                return new FragmentManager$LaunchedFragmentInfo[i2];
            case 3:
                return new FragmentManagerState[i2];
            default:
                return new FragmentState[i2];
        }
    }
}
