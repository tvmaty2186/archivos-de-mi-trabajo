package com.google.ads.interactivemedia.v3.internal;

import android.content.ContentResolver;
import android.content.Context;
import android.provider.Settings;
import com.google.ads.interactivemedia.v3.api.BaseRequest;
import com.google.ads.interactivemedia.v3.api.ImaSdkSettings;
import com.google.ads.interactivemedia.v3.impl.data.IdentifierInfo;
import com.google.ads.interactivemedia.v3.impl.data.InstrumentationData;
import com.google.ads.interactivemedia.v3.impl.data.TestingConfiguration;
import com.google.ads.interactivemedia.v3.impl.data.WebViewInitData;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.Tasks;
import defpackage.zu5;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzep {
    private final Context zza;
    private final TestingConfiguration zzb;
    private final zzet zzc;
    private final ImaSdkSettings zzd;
    private final zzub zze;
    private final zu5 zzf;
    private final zzdw zzg;

    public zzep(Context context, zzub zzubVar, zzet zzetVar, ImaSdkSettings imaSdkSettings, TestingConfiguration testingConfiguration, zu5 zu5Var) {
        this.zza = context;
        this.zzb = testingConfiguration;
        this.zzc = zzetVar;
        this.zzg = new zzdw(context, zzetVar);
        this.zzd = imaSdkSettings;
        this.zze = zzubVar;
        this.zzf = zu5Var;
    }

    public static boolean zzb(Map map) {
        String str = (String) map.get("ltd");
        return str != null && str.equals("1");
    }

    private final Boolean zzd(zzej zzejVar) {
        try {
            return (Boolean) zzejVar.zzb().get();
        } catch (InterruptedException | CancellationException | ExecutionException e) {
            this.zzc.zzh(InstrumentationData.Component.IDENTIFIER_INFO_FACTORY, InstrumentationData.Method.SAFE_BLOCKING_GET_IDLESS, e);
            return Boolean.TRUE;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    private final zzpl zze(BaseRequest baseRequest, zzej zzejVar, String str, zzem zzemVar) {
        String str2;
        boolean zIsLimitAdTrackingEnabled;
        String string;
        String str3;
        String id;
        int scope;
        String str4;
        String strZza = "";
        zzen zzenVarZza = baseRequest.zza();
        if (zzd(zzejVar).booleanValue() || zzenVarZza.zzb()) {
            return zzpl.zzf();
        }
        int i2 = 0;
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.zza);
            String id2 = advertisingIdInfo.getId();
            str3 = "adid";
            zIsLimitAdTrackingEnabled = advertisingIdInfo.isLimitAdTrackingEnabled();
            string = id2;
        } catch (Exception | NoClassDefFoundError unused) {
            try {
                ContentResolver contentResolver = this.zza.getContentResolver();
                string = Settings.Secure.getString(contentResolver, "advertising_id");
                boolean z = Settings.Secure.getInt(contentResolver, "limit_ad_tracking") == 1;
                str3 = "afai";
                zIsLimitAdTrackingEnabled = z;
            } catch (Settings.SettingNotFoundException unused2) {
                zzfc.zzb("Failed to get advertising ID.");
                str2 = "";
                zIsLimitAdTrackingEnabled = false;
                string = "";
            }
        }
        str2 = str3;
        zzpl zzplVar = zzemVar.zza;
        if (zzplVar.zza() && ((Boolean) zzplVar.zzb()).booleanValue()) {
            scope = 0;
            str4 = "";
        } else {
            try {
                zzpl zzplVar2 = zzemVar.zzb;
                long jLongValue = 150;
                if (zzplVar2.zza() && ((Long) zzplVar2.zzb()).longValue() > 0) {
                    jLongValue = ((Long) zzplVar2.zzb()).longValue();
                }
                AppSetIdInfo appSetIdInfo = (AppSetIdInfo) Tasks.await(AppSet.getClient(this.zza).getAppSetIdInfo(), jLongValue, TimeUnit.MILLISECONDS);
                id = appSetIdInfo.getId();
                try {
                    scope = appSetIdInfo.getScope();
                } catch (InterruptedException | ExecutionException | TimeoutException unused3) {
                    zzfc.zzb("Timeout getting AppSet ID.");
                    scope = 0;
                } catch (Exception | NoClassDefFoundError | NoSuchMethodError unused4) {
                    zzfc.zzb("Unable to contact the App Set SDK.");
                    scope = 0;
                }
            } catch (InterruptedException | ExecutionException | TimeoutException unused5) {
                id = "";
            } catch (Exception | NoClassDefFoundError | NoSuchMethodError unused6) {
                id = "";
            }
            str4 = id;
        }
        Context context = this.zza;
        boolean zZzb = zzdy.zzb(context, this.zzb);
        if (zzenVarZza.zza(zzemVar, context, zIsLimitAdTrackingEnabled, zZzb)) {
            zzpl zzplVarZzg = zzemVar.zze;
            Map<String, String> featureFlags = this.zzd.getFeatureFlags();
            if (featureFlags != null) {
                try {
                    i2 = Integer.parseInt(featureFlags.get("IDENTITY_TOKEN_CUSTOM_TIMEOUT_AND_MEASUREMENT"));
                } catch (NumberFormatException unused7) {
                }
                if (i2 > 0) {
                    zzplVarZzg = zzpl.zzg(Integer.valueOf(i2));
                }
            }
            strZza = this.zzg.zza(zZzb ? com.google.ads.interactivemedia.v3.impl.zzbr.GTV : null, str, zzplVarZzg);
        }
        return zzpl.zzg(IdentifierInfo.create(string, str2, zIsLimitAdTrackingEnabled, str4, scope, strZza));
    }

    public final zu5 zza(final BaseRequest baseRequest, final zzej zzejVar, final String str) {
        return zzts.zzg(this.zzf, new zzpg() { // from class: com.google.ads.interactivemedia.v3.internal.zzel
            @Override // com.google.ads.interactivemedia.v3.internal.zzpg
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzc(baseRequest, zzejVar, str, (WebViewInitData) obj);
            }
        }, this.zze);
    }

    public final /* synthetic */ zzpl zzc(BaseRequest baseRequest, zzej zzejVar, String str, WebViewInitData webViewInitData) {
        return zze(baseRequest, zzejVar, str, new zzem(webViewInitData));
    }
}
