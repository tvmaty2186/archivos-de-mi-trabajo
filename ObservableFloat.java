package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.bc7;
import defpackage.wf0;
import defpackage.ya6;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ObservableFloat extends wf0 implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableFloat> CREATOR = new ya6(14);
    static final long serialVersionUID = 1;
    private float mValue;

    public ObservableFloat(float f) {
        this.mValue = f;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public float get() {
        return this.mValue;
    }

    public void set(float f) {
        if (f != this.mValue) {
            this.mValue = f;
            notifyChange();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeFloat(this.mValue);
    }

    public ObservableFloat() {
    }

    public ObservableFloat(bc7... bc7VarArr) {
        super(bc7VarArr);
    }
}
