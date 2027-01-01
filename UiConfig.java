package com.google.ads.interactivemedia.v3.api.customui;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public interface UiConfig {
    @Nullable
    @KeepForSdk
    UiLink getAdTitle();

    @Nullable
    @KeepForSdk
    UiLabel getAttribution();

    @Nullable
    @KeepForSdk
    UiIcon getAuthorIcon();

    @Nullable
    @KeepForSdk
    UiLink getAuthorName();

    @Nullable
    @KeepForSdk
    UiButton getCallToAction();

    @Nullable
    @KeepForSdk
    List<UiVastIcon> getIcons();

    @Nullable
    @KeepForSdk
    UiSkip getSkip();

    @Nullable
    @KeepForSdk
    UiElement getVideoOverlay();

    @KeepForSdk
    void setAdTitle(@NonNull UiLink uiLink);

    @KeepForSdk
    void setAttribution(@NonNull UiLabel uiLabel);

    @KeepForSdk
    void setAuthorIcon(@NonNull UiIcon uiIcon);

    @KeepForSdk
    void setAuthorName(@NonNull UiLink uiLink);

    @KeepForSdk
    void setCallToAction(@NonNull UiButton uiButton);

    @KeepForSdk
    void setIcons(@NonNull List<UiVastIcon> list);

    @KeepForSdk
    void setSkip(@NonNull UiSkip uiSkip);

    @KeepForSdk
    void setVideoOverlay(@NonNull UiElement uiElement);
}
