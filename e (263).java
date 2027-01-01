package com.fingerprintjs.android.fingerprint.info_providers;

import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.media.RingtoneManager;
import android.net.Uri;
import defpackage.gf8;
import java.util.ArrayList;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class e {
    public final RingtoneManager a;
    public final AssetManager b;
    public final Configuration c;

    public e(RingtoneManager ringtoneManager, AssetManager assetManager, Configuration configuration) {
        this.a = ringtoneManager;
        this.b = assetManager;
        this.c = configuration;
    }

    public final String[] a() {
        Object objR = gf8.R(1000L, new Function0<String[]>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.DevicePersonalizationInfoProviderImpl$availableLocales$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String[] invoke() {
                AssetManager assetManager = this.this$0.b;
                assetManager.getClass();
                String[] locales = assetManager.getLocales();
                locales.getClass();
                ArrayList arrayList = new ArrayList(locales.length);
                for (String str : locales) {
                    arrayList.add(String.valueOf(str));
                }
                return (String[]) arrayList.toArray(new String[0]);
            }
        });
        String[] strArr = new String[0];
        if (Result.m812isFailureimpl(objR)) {
            objR = strArr;
        }
        return (String[]) objR;
    }

    public final String b() {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.DevicePersonalizationInfoProviderImpl$defaultLanguage$1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                Locale locale = Locale.getDefault();
                locale.getClass();
                String language = locale.getLanguage();
                language.getClass();
                return language;
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }

    public final String c() {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.DevicePersonalizationInfoProviderImpl$regionCountry$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                Configuration configuration = this.this$0.c;
                configuration.getClass();
                Locale locale = configuration.locale;
                locale.getClass();
                String country = locale.getCountry();
                country.getClass();
                return country;
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }

    public final String d() {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.DevicePersonalizationInfoProviderImpl$ringtoneSource$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                RingtoneManager ringtoneManager = this.this$0.a;
                ringtoneManager.getClass();
                Uri ringtoneUri = ringtoneManager.getRingtoneUri(0);
                ringtoneUri.getClass();
                String string = ringtoneUri.toString();
                string.getClass();
                return string;
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }

    public final String e() {
        Object objR = gf8.R(1000L, new Function0<String>() { // from class: com.fingerprintjs.android.fingerprint.info_providers.DevicePersonalizationInfoProviderImpl$timezone$1
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                TimeZone timeZone = TimeZone.getDefault();
                timeZone.getClass();
                String displayName = timeZone.getDisplayName();
                displayName.getClass();
                return displayName;
            }
        });
        if (Result.m812isFailureimpl(objR)) {
            objR = "";
        }
        return (String) objR;
    }
}
