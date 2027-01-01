package com.google.ads.interactivemedia.v3.impl.data.customui;

import defpackage.ij6;
import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_JavaScriptUiIconData extends JavaScriptUiIconData {
    private final String clickUrl;
    private final boolean clickable;
    private final String id;
    private final JavaScriptUiImageData image;
    private final boolean required;

    public AutoValue_JavaScriptUiIconData(String str, boolean z, String str2, boolean z2, JavaScriptUiImageData javaScriptUiImageData) {
        if (str == null) {
            j2b.o("Null id");
            throw null;
        }
        this.id = str;
        this.required = z;
        if (str2 == null) {
            j2b.o("Null clickUrl");
            throw null;
        }
        this.clickUrl = str2;
        this.clickable = z2;
        if (javaScriptUiImageData != null) {
            this.image = javaScriptUiImageData;
        } else {
            j2b.o("Null image");
            throw null;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.customui.JavaScriptUiIconData
    public String clickUrl() {
        return this.clickUrl;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.customui.JavaScriptUiIconData
    public boolean clickable() {
        return this.clickable;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof JavaScriptUiIconData) {
            JavaScriptUiIconData javaScriptUiIconData = (JavaScriptUiIconData) obj;
            if (this.id.equals(javaScriptUiIconData.id()) && this.required == javaScriptUiIconData.required() && this.clickUrl.equals(javaScriptUiIconData.clickUrl()) && this.clickable == javaScriptUiIconData.clickable() && this.image.equals(javaScriptUiIconData.image())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.image.hashCode() ^ ((((((((this.id.hashCode() ^ 1000003) * 1000003) ^ (true != this.required ? 1237 : 1231)) * 1000003) ^ this.clickUrl.hashCode()) * 1000003) ^ (true != this.clickable ? 1237 : 1231)) * 1000003);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.customui.JavaScriptUiIconData
    public String id() {
        return this.id;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.customui.JavaScriptUiIconData
    public JavaScriptUiImageData image() {
        return this.image;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.customui.JavaScriptUiIconData
    public boolean required() {
        return this.required;
    }

    public String toString() {
        String strValueOf = String.valueOf(this.image);
        String str = this.id;
        int length = String.valueOf(str).length();
        boolean z = this.required;
        int length2 = String.valueOf(z).length();
        String str2 = this.clickUrl;
        int length3 = String.valueOf(str2).length();
        boolean z2 = this.clickable;
        StringBuilder sb = new StringBuilder(length + 35 + length2 + 11 + length3 + 12 + String.valueOf(z2).length() + 8 + strValueOf.length() + 1);
        sb.append("JavaScriptUiIconData{id=");
        sb.append(str);
        sb.append(", required=");
        sb.append(z);
        sb.append(", clickUrl=");
        sb.append(str2);
        sb.append(", clickable=");
        sb.append(z2);
        return ij6.q(sb, ", image=", strValueOf, "}");
    }
}
