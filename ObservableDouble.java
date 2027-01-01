package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.bc7;
import defpackage.wf0;
import defpackage.ya6;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ObservableDouble extends wf0 implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableDouble> CREATOR = new ya6(13);
    static final long serialVersionUID = 1;
    private double mValue;

    public ObservableDouble(double d) {
        this.mValue = d;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double get() {
        return this.mValue;
    }

    public void set(double d) {
        if (d != this.mValue) {
            this.mValue = d;
            notifyChange();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeDouble(this.mValue);
    }

    public ObservableDouble() {
    }

    public ObservableDouble(bc7... bc7VarArr) {
        super(bc7VarArr);
    }
}
