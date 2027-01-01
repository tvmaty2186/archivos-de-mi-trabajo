package com.google.ads.interactivemedia.v3.api.customui;

import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public interface CustomUi {
    @NonNull
    @KeepForSdk
    UiConfig getConfig();

    @KeepForSdk
    void onClick(@NonNull String str, @NonNull MotionEvent motionEvent);

    @KeepForSdk
    void setVisibleElements(@NonNull Map<String, View> map);
}
