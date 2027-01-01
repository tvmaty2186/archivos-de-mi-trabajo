package com.fingerprintjs.android.fingerprint.info_providers;

import android.content.ContentResolver;
import android.provider.Settings;
import defpackage.gf8;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class n {
    public final ContentResolver a;

    public n(ContentResolver contentResolver) {
        this.a = contentResolver;
    }

    public final String a(final String str) {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSourceImpl$extractGlobalSettingsParam$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                ContentResolver contentResolver = this.this$0.a;
                contentResolver.getClass();
                String string = Settings.Global.getString(contentResolver, str);
                string.getClass();
                return string;
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }

    public final String b(final String str) {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSourceImpl$extractSecureSettingsParam$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                ContentResolver contentResolver = this.this$0.a;
                contentResolver.getClass();
                String string = Settings.Secure.getString(contentResolver, str);
                string.getClass();
                return string;
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }

    public final String c(final String str) {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.SettingsDataSourceImpl$extractSystemSettingsParam$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                ContentResolver contentResolver = this.this$0.a;
                contentResolver.getClass();
                String string = Settings.System.getString(contentResolver, str);
                string.getClass();
                return string;
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }
}
