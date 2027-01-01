package defpackage;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.internal.ParcelableSparseArray;
import com.google.android.material.stateful.ExtendableSavedState;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class dl7 implements Parcelable.ClassLoaderCreator {
    public final /* synthetic */ int a;

    public /* synthetic */ dl7(int i2) {
        this.a = i2;
    }

    public static ParcelableSnapshotMutableState a(Parcel parcel, ClassLoader classLoader) {
        gp9 gp9Var;
        if (classLoader == null) {
            classLoader = dl7.class.getClassLoader();
        }
        Object value = parcel.readValue(classLoader);
        int i2 = parcel.readInt();
        if (i2 == 0) {
            gp9Var = s62.c;
        } else if (i2 == 1) {
            gp9Var = ck6.e;
        } else {
            if (i2 != 2) {
                j2b.h(ij6.k(i2, "Unsupported MutableState policy ", " was restored"));
                return null;
            }
            gp9Var = s57.d;
        }
        return new ParcelableSnapshotMutableState(value, gp9Var);
    }

    @Override // android.os.Parcelable.ClassLoaderCreator
    public final Object createFromParcel(Parcel parcel, ClassLoader classLoader) {
        switch (this.a) {
            case 0:
                return a(parcel, classLoader);
            case 1:
                if (parcel.readParcelable(classLoader) == null) {
                    return AbsSavedState.EMPTY_STATE;
                }
                j2b.h("superState must be null");
                return null;
            case 2:
                return new ExtendableSavedState(parcel, classLoader, 0);
            default:
                return new ParcelableSparseArray(parcel, classLoader);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.a) {
            case 0:
                return new ParcelableSnapshotMutableState[i2];
            case 1:
                return new AbsSavedState[i2];
            case 2:
                return new ExtendableSavedState[i2];
            default:
                return new ParcelableSparseArray[i2];
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        ClassLoader classLoader = null;
        switch (this.a) {
            case 0:
                return a(parcel, null);
            case 1:
                if (parcel.readParcelable(null) == null) {
                    return AbsSavedState.EMPTY_STATE;
                }
                j2b.h("superState must be null");
                return null;
            case 2:
                return new ExtendableSavedState(parcel, classLoader, 0);
            default:
                return new ParcelableSparseArray(parcel, null);
        }
    }
}
