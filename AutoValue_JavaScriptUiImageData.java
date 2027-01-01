package com.google.ads.interactivemedia.v3.impl.data.customui;

import defpackage.dv9;
import defpackage.j2b;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_JavaScriptUiImageData extends JavaScriptUiImageData {
    private final String altText;
    private final int height;
    private final String url;
    private final int width;

    public AutoValue_JavaScriptUiImageData(String str, String str2, int i2, int i3) {
        if (str == null) {
            j2b.o("Null url");
            throw null;
        }
        this.url = str;
        if (str2 == null) {
            j2b.o("Null altText");
            throw null;
        }
        this.altText = str2;
        this.width = i2;
        this.height = i3;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.customui.JavaScriptUiImageData
    public String altText() {
        return this.altText;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof JavaScriptUiImageData) {
            JavaScriptUiImageData javaScriptUiImageData = (JavaScriptUiImageData) obj;
            if (this.url.equals(javaScriptUiImageData.url()) && this.altText.equals(javaScriptUiImageData.altText()) && this.width == javaScriptUiImageData.width() && this.height == javaScriptUiImageData.height()) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.height ^ ((((((this.url.hashCode() ^ 1000003) * 1000003) ^ this.altText.hashCode()) * 1000003) ^ this.width) * 1000003);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.customui.JavaScriptUiImageData
    public int height() {
        return this.height;
    }

    public String toString() {
        String str = this.url;
        int length = String.valueOf(str).length();
        String str2 = this.altText;
        int length2 = String.valueOf(str2).length();
        int i2 = this.width;
        int length3 = String.valueOf(i2).length();
        int i3 = this.height;
        StringBuilder sb = new StringBuilder(length + 36 + length2 + 8 + length3 + 9 + String.valueOf(i3).length() + 1);
        dv9.x(sb, "JavaScriptUiImageData{url=", str, ", altText=", str2);
        v10.p(i2, i3, ", width=", ", height=", sb);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.customui.JavaScriptUiImageData
    public String url() {
        return this.url;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.customui.JavaScriptUiImageData
    public int width() {
        return this.width;
    }
}
