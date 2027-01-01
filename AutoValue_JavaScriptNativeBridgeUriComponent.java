package com.google.ads.interactivemedia.v3.impl.data;

import android.net.Uri;
import com.google.ads.interactivemedia.v3.internal.zzpl;
import defpackage.dv9;
import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class AutoValue_JavaScriptNativeBridgeUriComponent extends JavaScriptNativeBridgeUriComponent {
    private final Uri baseUri;
    private final String language;
    private final String packageName;
    private final zzpl<TestingConfiguration> testingConfiguration;

    public AutoValue_JavaScriptNativeBridgeUriComponent(Uri uri, String str, String str2, zzpl<TestingConfiguration> zzplVar) {
        if (uri == null) {
            j2b.o("Null baseUri");
            throw null;
        }
        this.baseUri = uri;
        if (str == null) {
            j2b.o("Null language");
            throw null;
        }
        this.language = str;
        if (str2 == null) {
            j2b.o("Null packageName");
            throw null;
        }
        this.packageName = str2;
        if (zzplVar != null) {
            this.testingConfiguration = zzplVar;
        } else {
            j2b.o("Null testingConfiguration");
            throw null;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.JavaScriptNativeBridgeUriComponent
    public Uri baseUri() {
        return this.baseUri;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof JavaScriptNativeBridgeUriComponent) {
            JavaScriptNativeBridgeUriComponent javaScriptNativeBridgeUriComponent = (JavaScriptNativeBridgeUriComponent) obj;
            if (this.baseUri.equals(javaScriptNativeBridgeUriComponent.baseUri()) && this.language.equals(javaScriptNativeBridgeUriComponent.language()) && this.packageName.equals(javaScriptNativeBridgeUriComponent.packageName()) && this.testingConfiguration.equals(javaScriptNativeBridgeUriComponent.testingConfiguration())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = ((((this.baseUri.hashCode() ^ 1000003) * 1000003) ^ this.language.hashCode()) * 1000003) ^ this.packageName.hashCode();
        return this.testingConfiguration.hashCode() ^ (iHashCode * 1000003);
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.JavaScriptNativeBridgeUriComponent
    public String language() {
        return this.language;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.JavaScriptNativeBridgeUriComponent
    public String packageName() {
        return this.packageName;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.data.JavaScriptNativeBridgeUriComponent
    public zzpl<TestingConfiguration> testingConfiguration() {
        return this.testingConfiguration;
    }

    public String toString() {
        zzpl<TestingConfiguration> zzplVar = this.testingConfiguration;
        String strValueOf = String.valueOf(this.baseUri);
        String strValueOf2 = String.valueOf(zzplVar);
        int length = strValueOf.length();
        String str = this.language;
        int length2 = String.valueOf(str).length();
        String str2 = this.packageName;
        StringBuilder sb = new StringBuilder(length + 54 + length2 + 14 + String.valueOf(str2).length() + 23 + strValueOf2.length() + 1);
        dv9.x(sb, "JavaScriptNativeBridgeUriComponent{baseUri=", strValueOf, ", language=", str);
        dv9.x(sb, ", packageName=", str2, ", testingConfiguration=", strValueOf2);
        sb.append("}");
        return sb.toString();
    }
}
