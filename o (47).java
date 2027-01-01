package com.facebook;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements Parcelable.Creator {
    public final /* synthetic */ int a;

    public /* synthetic */ o(int i2) {
        this.a = i2;
    }

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        DefaultConstructorMarker defaultConstructorMarker = null;
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new AuthenticationToken(parcel);
            case 1:
                parcel.getClass();
                return new AuthenticationTokenClaims(parcel);
            case 2:
                parcel.getClass();
                return new AuthenticationTokenHeader(parcel);
            case 3:
                parcel.getClass();
                return new FacebookRequestError(parcel, defaultConstructorMarker);
            case 4:
                parcel.getClass();
                return new GraphRequest$ParcelableResourceWithMimeType(parcel, defaultConstructorMarker);
            default:
                parcel.getClass();
                return new Profile(parcel, defaultConstructorMarker);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.a) {
            case 0:
                return new AuthenticationToken[i2];
            case 1:
                return new AuthenticationTokenClaims[i2];
            case 2:
                return new AuthenticationTokenHeader[i2];
            case 3:
                return new FacebookRequestError[i2];
            case 4:
                return new GraphRequest$ParcelableResourceWithMimeType[i2];
            default:
                return new Profile[i2];
        }
    }
}
