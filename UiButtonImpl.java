package com.google.ads.interactivemedia.v3.impl.data.customui;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.api.customui.UiButton;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class UiButtonImpl extends UiLabelImpl implements UiButton {
    public UiButtonImpl(@NonNull String str, boolean z, @NonNull String str2) {
        super(str, z, str2);
    }

    @NonNull
    public static UiButtonImpl createFromJavaScriptMessage(@NonNull JavaScriptUiButtonData javaScriptUiButtonData) {
        return new UiButtonImpl(javaScriptUiButtonData.id(), javaScriptUiButtonData.required(), javaScriptUiButtonData.text());
    }
}
