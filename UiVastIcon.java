package com.google.ads.interactivemedia.v3.api.customui;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public interface UiVastIcon extends UiIcon {
    @NonNull
    @KeepForSdk
    List<UiFallbackImage> getFallbackImages();

    @NonNull
    @KeepForSdk
    String getProgram();

    @Nullable
    @KeepForSdk
    String getXPosition();

    @Nullable
    @KeepForSdk
    String getYPosition();

    @KeepForSdk
    void setFallbackImages(@NonNull List<UiFallbackImage> list);

    @KeepForSdk
    void setProgram(@NonNull String str);

    @KeepForSdk
    void setXPosition(@NonNull String str);

    @KeepForSdk
    void setYPosition(@NonNull String str);
}
