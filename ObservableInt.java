package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.bc7;
import defpackage.wf0;
import defpackage.ya6;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ObservableInt extends wf0 implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableInt> CREATOR = new ya6(15);
    static final long serialVersionUID = 1;
    private int mValue;

    public ObservableInt(int i2) {
        this.mValue = i2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int get() {
        return this.mValue;
    }

    public void set(int i2) {
        if (i2 != this.mValue) {
            this.mValue = i2;
            notifyChange();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.mValue);
    }

    public ObservableInt() {
    }

    public ObservableInt(bc7... bc7VarArr) {
        super(bc7VarArr);
    }
}
