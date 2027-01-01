package com.bytedance.adsdk.ugeno.jw;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.j2b;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ycx implements Parcelable {
    private final Parcelable zb;
    public static final ycx ycx = new ycx() { // from class: com.bytedance.adsdk.ugeno.jw.ycx.1
    };
    public static final Parcelable.Creator<ycx> CREATOR = new Parcelable.ClassLoaderCreator<ycx>() { // from class: com.bytedance.adsdk.ugeno.jw.ycx.2
        @Override // android.os.Parcelable.ClassLoaderCreator
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public ycx createFromParcel(Parcel parcel, ClassLoader classLoader) {
            if (parcel.readParcelable(classLoader) == null) {
                return ycx.ycx;
            }
            j2b.h("superState must be null");
            return null;
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public ycx createFromParcel(Parcel parcel) {
            return createFromParcel(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public ycx[] newArray(int i2) {
            return new ycx[i2];
        }
    };

    public ycx(Parcelable parcelable) {
        if (parcelable != null) {
            this.zb = parcelable == ycx ? null : parcelable;
        } else {
            zg0.p("superState must not be null");
            throw null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeParcelable(this.zb, i2);
    }

    public final Parcelable ycx() {
        return this.zb;
    }

    private ycx() {
        this.zb = null;
    }

    public ycx(Parcel parcel, ClassLoader classLoader) {
        Parcelable parcelable = parcel.readParcelable(classLoader);
        this.zb = parcelable == null ? ycx : parcelable;
    }
}
