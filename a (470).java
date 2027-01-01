package com.facebook.login;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Parcelable.Creator {
    public final /* synthetic */ int a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.a) {
            case 0:
                parcel.getClass();
                return new CustomTabLoginMethodHandler(parcel);
            case 1:
                parcel.getClass();
                return new DeviceAuthMethodHandler(parcel);
            case 2:
                parcel.getClass();
                return new GetTokenLoginMethodHandler(parcel);
            case 3:
                parcel.getClass();
                return new InstagramAppLoginMethodHandler(parcel);
            case 4:
                parcel.getClass();
                return new KatanaProxyLoginMethodHandler(parcel);
            case 5:
                parcel.getClass();
                return new LoginClient(parcel);
            default:
                parcel.getClass();
                return new WebViewLoginMethodHandler(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i2) {
        switch (this.a) {
            case 0:
                return new CustomTabLoginMethodHandler[i2];
            case 1:
                return new DeviceAuthMethodHandler[i2];
            case 2:
                return new GetTokenLoginMethodHandler[i2];
            case 3:
                return new InstagramAppLoginMethodHandler[i2];
            case 4:
                return new KatanaProxyLoginMethodHandler[i2];
            case 5:
                return new LoginClient[i2];
            default:
                return new WebViewLoginMethodHandler[i2];
        }
    }
}
