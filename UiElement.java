package com.google.ads.interactivemedia.v3.api;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.impl.data.UiElementImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface UiElement {

    @NonNull
    public static final UiElement AD_ATTRIBUTION = new UiElementImpl("adAttribution");

    @NonNull
    public static final UiElement COUNTDOWN = new UiElementImpl("countdown");

    @NonNull
    String getName();
}
