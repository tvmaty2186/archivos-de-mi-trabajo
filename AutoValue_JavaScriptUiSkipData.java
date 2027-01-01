package com.google.ads.interactivemedia.v3.impl.data.customui;

import defpackage.dv9;
import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_JavaScriptUiSkipData extends JavaScriptUiSkipData {
    private final JavaScriptUiButtonData button;
    private final JavaScriptUiLabelData countdown;

    public AutoValue_JavaScriptUiSkipData(JavaScriptUiButtonData javaScriptUiButtonData, JavaScriptUiLabelData javaScriptUiLabelData) {
        if (javaScriptUiButtonData == null) {
            j2b.o("Null button");
            throw null;
        }
        this.button = javaScriptUiButtonData;
        if (javaScriptUiLabelData != null) {
            this.countdown = javaScriptUiLabelData;
        } else {
            j2b.o("Null countdown");
            throw null;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.customui.JavaScriptUiSkipData
    public JavaScriptUiButtonData button() {
        return this.button;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.customui.JavaScriptUiSkipData
    public JavaScriptUiLabelData countdown() {
        return this.countdown;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof JavaScriptUiSkipData) {
            JavaScriptUiSkipData javaScriptUiSkipData = (JavaScriptUiSkipData) obj;
            if (this.button.equals(javaScriptUiSkipData.button()) && this.countdown.equals(javaScriptUiSkipData.countdown())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = this.button.hashCode() ^ 1000003;
        return this.countdown.hashCode() ^ (iHashCode * 1000003);
    }

    public String toString() {
        JavaScriptUiLabelData javaScriptUiLabelData = this.countdown;
        String strValueOf = String.valueOf(this.button);
        String strValueOf2 = String.valueOf(javaScriptUiLabelData);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 40 + strValueOf2.length() + 1);
        dv9.x(sb, "JavaScriptUiSkipData{button=", strValueOf, ", countdown=", strValueOf2);
        sb.append("}");
        return sb.toString();
    }
}
