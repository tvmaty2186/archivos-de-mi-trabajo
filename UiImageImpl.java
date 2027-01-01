package com.google.ads.interactivemedia.v3.impl.data.customui;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.api.customui.UiImage;
import com.google.ads.interactivemedia.v3.internal.zzpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class UiImageImpl implements UiImage {
    private zzpl<String> altText;
    private int height;
    private String url;
    private int width;

    public UiImageImpl(@NonNull String str, int i2, int i3, @Nullable String str2) {
        this.width = 0;
        this.height = 0;
        this.altText = zzpl.zzf();
        this.url = str;
        this.width = i2;
        this.height = i3;
        this.altText = zzpl.zzh(str2);
    }

    @NonNull
    public static UiImageImpl createFromJavaScriptMessage(@NonNull JavaScriptUiImageData javaScriptUiImageData) {
        return new UiImageImpl(javaScriptUiImageData.url(), javaScriptUiImageData.width(), javaScriptUiImageData.height(), javaScriptUiImageData.altText());
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiImage
    @Nullable
    public String getAltText() {
        return (String) this.altText.zzd();
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiImage
    public int getHeight() {
        return this.height;
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiImage
    @NonNull
    public String getUrl() {
        return this.url;
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiImage
    public int getWidth() {
        return this.width;
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiImage
    public void setAltText(@NonNull String str) {
        this.altText = zzpl.zzg(str);
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiImage
    public void setHeight(int i2) {
        this.height = i2;
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiImage
    public void setUrl(@NonNull String str) {
        this.url = str;
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiImage
    public void setWidth(int i2) {
        this.width = i2;
    }
}
