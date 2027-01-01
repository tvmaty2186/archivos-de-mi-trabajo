package com.google.ads.interactivemedia.v3.impl.data.customui;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.api.customui.UiLink;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class UiLinkImpl extends UiLabelImpl implements UiLink {
    private String clickUrl;

    public UiLinkImpl(@NonNull String str, boolean z, @NonNull String str2, @NonNull String str3) {
        super(str, z, str2);
        this.clickUrl = str3;
    }

    @NonNull
    public static UiLinkImpl createFromJavaScriptMessage(@NonNull JavaScriptUiLinkData javaScriptUiLinkData) {
        return new UiLinkImpl(javaScriptUiLinkData.id(), javaScriptUiLinkData.required(), javaScriptUiLinkData.text(), javaScriptUiLinkData.clickUrl());
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiLink
    @NonNull
    public String getClickUrl() {
        return this.clickUrl;
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiLink
    public void setClickUrl(@NonNull String str) {
        this.clickUrl = str;
    }
}
