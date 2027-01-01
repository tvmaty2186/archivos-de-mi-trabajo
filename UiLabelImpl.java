package com.google.ads.interactivemedia.v3.impl.data.customui;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.api.customui.UiLabel;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class UiLabelImpl extends UiElementImpl implements UiLabel {
    private String text;

    public UiLabelImpl(@NonNull String str, boolean z, @NonNull String str2) {
        super(str, z);
        this.text = str2;
    }

    @NonNull
    public static UiLabelImpl createFromJavaScriptMessage(@NonNull JavaScriptUiLabelData javaScriptUiLabelData) {
        return new UiLabelImpl(javaScriptUiLabelData.id(), javaScriptUiLabelData.required(), javaScriptUiLabelData.text());
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiLabel
    @NonNull
    public String getText() {
        return this.text;
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiLabel
    public void setText(@NonNull String str) {
        this.text = str;
    }
}
