package com.google.ads.interactivemedia.v3.impl.data;

import android.net.Uri;
import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.internal.zzpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class JavaScriptNativeBridgeUriComponent {
    public static JavaScriptNativeBridgeUriComponent create(Uri uri, String str, String str2, zzpl<TestingConfiguration> zzplVar) {
        return new AutoValue_JavaScriptNativeBridgeUriComponent(uri, str, str2, zzplVar);
    }

    @NonNull
    public abstract Uri baseUri();

    @NonNull
    public abstract String language();

    @NonNull
    public abstract String packageName();

    public abstract zzpl<TestingConfiguration> testingConfiguration();
}
