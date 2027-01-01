package com.google.ads.interactivemedia.v3.impl.data.customui;

import defpackage.ij6;
import defpackage.j2b;
import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_JavaScriptUiButtonData extends JavaScriptUiButtonData {
    private final String id;
    private final boolean required;
    private final String text;

    public AutoValue_JavaScriptUiButtonData(String str, boolean z, String str2) {
        if (str == null) {
            j2b.o("Null id");
            throw null;
        }
        this.id = str;
        this.required = z;
        if (str2 != null) {
            this.text = str2;
        } else {
            j2b.o("Null text");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof JavaScriptUiButtonData) {
            JavaScriptUiButtonData javaScriptUiButtonData = (JavaScriptUiButtonData) obj;
            if (this.id.equals(javaScriptUiButtonData.id()) && this.required == javaScriptUiButtonData.required() && this.text.equals(javaScriptUiButtonData.text())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() ^ 1000003;
        return this.text.hashCode() ^ (((iHashCode * 1000003) ^ (true != this.required ? 1237 : 1231)) * 1000003);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.customui.JavaScriptUiButtonData
    public String id() {
        return this.id;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.customui.JavaScriptUiButtonData
    public boolean required() {
        return this.required;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.customui.JavaScriptUiButtonData
    public String text() {
        return this.text;
    }

    public String toString() {
        String str = this.id;
        int length = String.valueOf(str).length();
        boolean z = this.required;
        int length2 = String.valueOf(z).length();
        String str2 = this.text;
        StringBuilder sb = new StringBuilder(js1.c(length, 37, length2, 7, String.valueOf(str2).length()) + 1);
        sb.append("JavaScriptUiButtonData{id=");
        sb.append(str);
        sb.append(", required=");
        sb.append(z);
        return ij6.q(sb, ", text=", str2, "}");
    }
}
