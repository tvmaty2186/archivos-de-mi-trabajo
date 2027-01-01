package com.google.ads.interactivemedia.v3.api.customui;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public interface UiImage {
    @Nullable
    @KeepForSdk
    String getAltText();

    @KeepForSdk
    int getHeight();

    @NonNull
    @KeepForSdk
    String getUrl();

    @KeepForSdk
    int getWidth();

    @KeepForSdk
    void setAltText(@NonNull String str);

    @KeepForSdk
    void setHeight(int i2);

    @KeepForSdk
    void setUrl(@NonNull String str);

    @KeepForSdk
    void setWidth(int i2);
}
