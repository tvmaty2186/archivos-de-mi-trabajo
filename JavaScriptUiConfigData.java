package com.google.ads.interactivemedia.v3.impl.data.customui;

import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.internal.zzpa;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_JavaScriptUiConfigData.class)
public abstract class JavaScriptUiConfigData {
    @Nullable
    public abstract JavaScriptUiLinkData adTitle();

    @Nullable
    public abstract JavaScriptUiLabelData attribution();

    @Nullable
    public abstract JavaScriptUiIconData authorIcon();

    @Nullable
    public abstract JavaScriptUiLinkData authorName();

    @Nullable
    public abstract JavaScriptUiButtonData callToAction();

    @Nullable
    public abstract List<JavaScriptUiVastIconData> icons();

    @Nullable
    public abstract JavaScriptUiSkipData skip();

    @Nullable
    public abstract JavaScriptUiElementData videoOverlay();
}
