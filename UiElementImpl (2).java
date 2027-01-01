package com.google.ads.interactivemedia.v3.impl.data.customui;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.api.customui.UiElement;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class UiElementImpl implements UiElement {
    private String id;
    private boolean required;

    public UiElementImpl(@NonNull String str, boolean z) {
        this.id = str;
        this.required = z;
    }

    @NonNull
    public static UiElementImpl createFromJavaScriptMessage(@NonNull JavaScriptUiElementData javaScriptUiElementData) {
        return new UiElementImpl(javaScriptUiElementData.id(), javaScriptUiElementData.required());
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiElement
    @NonNull
    public String getId() {
        return this.id;
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiElement
    public boolean getRequired() {
        return this.required;
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiElement
    public void setId(@NonNull String str) {
        this.id = str;
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiElement
    public void setRequired(boolean z) {
        this.required = z;
    }
}
