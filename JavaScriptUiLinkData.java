package com.google.ads.interactivemedia.v3.impl.data.customui;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.internal.zzpa;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_JavaScriptUiLinkData.class)
public abstract class JavaScriptUiLinkData {
    @NonNull
    public abstract String clickUrl();

    @NonNull
    public abstract String id();

    public abstract boolean required();

    @NonNull
    public abstract String text();
}
