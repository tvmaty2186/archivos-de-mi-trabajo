package com.google.ads.interactivemedia.v3.impl.data.customui;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.api.customui.UiFallbackImage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class UiFallbackImageImpl extends UiImageImpl implements UiFallbackImage {
    private String id;
    private String program;

    public UiFallbackImageImpl(@NonNull String str, @NonNull String str2, @NonNull String str3, int i2, int i3, @Nullable String str4) {
        super(str3, i2, i3, str4);
        this.id = str;
        this.program = str2;
    }

    @NonNull
    public static UiFallbackImageImpl createFromJavaScriptMessage(@NonNull JavaScriptUiFallbackImageData javaScriptUiFallbackImageData) {
        return new UiFallbackImageImpl(javaScriptUiFallbackImageData.id(), javaScriptUiFallbackImageData.program(), javaScriptUiFallbackImageData.url(), javaScriptUiFallbackImageData.width(), javaScriptUiFallbackImageData.height(), javaScriptUiFallbackImageData.altText());
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiFallbackImage
    @NonNull
    public String getId() {
        return this.id;
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiFallbackImage
    @NonNull
    public String getProgram() {
        return this.program;
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiFallbackImage
    public void setId(@NonNull String str) {
        this.id = str;
    }

    @Override // com.google.ads.interactivemedia.v3.api.customui.UiFallbackImage
    public void setProgram(@NonNull String str) {
        this.program = str;
    }
}
