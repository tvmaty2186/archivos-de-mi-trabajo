package com.google.ads.interactivemedia.v3.api.customui;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public interface UiIcon extends UiElement {
    @Nullable
    @KeepForSdk
    String getClickUrl();

    @KeepForSdk
    boolean getClickable();

    @NonNull
    @KeepForSdk
    UiImage getImage();

    @KeepForSdk
    void setClickUrl(@NonNull String str);

    @KeepForSdk
    void setClickable(boolean z);

    @KeepForSdk
    void setImage(@NonNull UiImage uiImage);
}
