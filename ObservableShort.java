package androidx.databinding;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.bc7;
import defpackage.wf0;
import defpackage.ya6;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ObservableShort extends wf0 implements Parcelable, Serializable {
    public static final Parcelable.Creator<ObservableShort> CREATOR = new ya6(17);
    static final long serialVersionUID = 1;
    private short mValue;

    public ObservableShort(short s) {
        this.mValue = s;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public short get() {
        return this.mValue;
    }

    public void set(short s) {
        if (s != this.mValue) {
            this.mValue = s;
            notifyChange();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.mValue);
    }

    public ObservableShort() {
    }

    public ObservableShort(bc7... bc7VarArr) {
        super(bc7VarArr);
    }
}
