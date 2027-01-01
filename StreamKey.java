package io.bidmachine.media3.common;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import defpackage.a78;
import defpackage.jya;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class StreamKey implements Comparable<StreamKey>, Parcelable {
    public static final Parcelable.Creator<StreamKey> CREATOR = new a78(26);
    private static final String FIELD_GROUP_INDEX;
    private static final String FIELD_PERIOD_INDEX;
    private static final String FIELD_STREAM_INDEX;
    public final int groupIndex;
    public final int periodIndex;
    public final int streamIndex;

    static {
        int i2 = jya.a;
        FIELD_PERIOD_INDEX = Integer.toString(0, 36);
        FIELD_GROUP_INDEX = Integer.toString(1, 36);
        FIELD_STREAM_INDEX = Integer.toString(2, 36);
    }

    public StreamKey(Parcel parcel) {
        this.periodIndex = parcel.readInt();
        this.groupIndex = parcel.readInt();
        this.streamIndex = parcel.readInt();
    }

    public static StreamKey fromBundle(Bundle bundle) {
        return new StreamKey(bundle.getInt(FIELD_PERIOD_INDEX, 0), bundle.getInt(FIELD_GROUP_INDEX, 0), bundle.getInt(FIELD_STREAM_INDEX, 0));
    }

    @Override // java.lang.Comparable
    public int compareTo(StreamKey streamKey) {
        int i2 = this.periodIndex - streamKey.periodIndex;
        return (i2 == 0 && (i2 = this.groupIndex - streamKey.groupIndex) == 0) ? this.streamIndex - streamKey.streamIndex : i2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && StreamKey.class == obj.getClass()) {
            StreamKey streamKey = (StreamKey) obj;
            if (this.periodIndex == streamKey.periodIndex && this.groupIndex == streamKey.groupIndex && this.streamIndex == streamKey.streamIndex) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.periodIndex * 31) + this.groupIndex) * 31) + this.streamIndex;
    }

    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        int i2 = this.periodIndex;
        if (i2 != 0) {
            bundle.putInt(FIELD_PERIOD_INDEX, i2);
        }
        int i3 = this.groupIndex;
        if (i3 != 0) {
            bundle.putInt(FIELD_GROUP_INDEX, i3);
        }
        int i4 = this.streamIndex;
        if (i4 != 0) {
            bundle.putInt(FIELD_STREAM_INDEX, i4);
        }
        return bundle;
    }

    public String toString() {
        return this.periodIndex + "." + this.groupIndex + "." + this.streamIndex;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.periodIndex);
        parcel.writeInt(this.groupIndex);
        parcel.writeInt(this.streamIndex);
    }

    public StreamKey(int i2, int i3, int i4) {
        this.periodIndex = i2;
        this.groupIndex = i3;
        this.streamIndex = i4;
    }

    public StreamKey(int i2, int i3) {
        this(0, i2, i3);
    }
}
