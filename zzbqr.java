package com.google.android.gms.internal.ads;

import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import defpackage.zu5;
import java.net.URISyntaxException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbqr {
    public static final zzbqs zza = zzbqq.zza;
    public static final zzbqs zzb = zzbqh.zza;
    public static final zzbqs zzc = zzbqi.zza;
    public static final zzbqs zzd = new zzbpz();
    public static final zzbqs zze = new zzbqa();
    public static final zzbqs zzf = zzbqn.zza;
    public static final zzbqs zzg = new zzbqb();
    public static final zzbqs zzh = new zzbqc();
    public static final zzbqs zzi = zzbqo.zza;
    public static final zzbqs zzj = new zzbqd();
    public static final zzbqs zzk = new zzbqe();
    public static final zzbqs zzl = new zzcjs();
    public static final zzbqs zzm = new zzcjt();
    public static final zzbqs zzn = new zzbpl();
    public static final zzbrl zzo = new zzbrl();
    public static final zzbqs zzp = new zzbqf();
    public static final zzbqs zzq = new zzbqg();
    public static final zzbqs zzr = new zzbpm();
    public static final zzbqs zzs = new zzbpn();
    public static final zzbqs zzt = new zzbpo();
    public static final zzbqs zzu = new zzbpp();
    public static final zzbqs zzv = new zzbpq();
    public static final zzbqs zzw = new zzbpr();
    public static final zzbqs zzx = new zzbps();
    public static final zzbqs zzy = new zzbpt();
    public static final zzbqs zzz = new zzbpu();
    public static final zzbqs zzA = new zzbpv();
    public static final zzbqs zzB = new zzbpx();
    public static final zzbqs zzC = new zzbpy();

    public static zu5 zza(zzcly zzclyVar, String str) {
        Uri uriZzd = Uri.parse(str);
        try {
            zzbbo zzbboVarZzS = zzclyVar.zzS();
            zzfmn zzfmnVarZzT = zzclyVar.zzT();
            if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznR)).booleanValue() || zzfmnVarZzT == null) {
                if (zzbboVarZzS != null && zzbboVarZzS.zza(uriZzd)) {
                    uriZzd = zzbboVarZzS.zzd(uriZzd, zzclyVar.getContext(), zzclyVar.zzE(), zzclyVar.zzj());
                }
            } else if (zzbboVarZzS != null && zzbboVarZzS.zza(uriZzd)) {
                uriZzd = zzfmnVarZzT.zza(uriZzd, zzclyVar.getContext(), zzclyVar.zzE(), zzclyVar.zzj());
            }
        } catch (zzbbp unused) {
            String strConcat = "Unable to append parameter to URL: ".concat(str);
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi(strConcat);
        }
        Map map = new HashMap();
        if (zzclyVar.zzC() != null) {
            map = zzclyVar.zzC().zzaw;
        }
        final String strZzb = zzcff.zzb(uriZzd, zzclyVar.getContext(), map);
        long jLongValue = ((Long) zzblr.zze.zze()).longValue();
        if (jLongValue <= 0 || jLongValue > 263305000) {
            return zzheh.zza(strZzb);
        }
        zzhdy zzhdyVarZzw = zzhdy.zzw(zzclyVar.zzaF());
        zzbqj zzbqjVar = zzbqj.zza;
        zzher zzherVar = zzcgv.zzh;
        return (zzhdy) zzheh.zzg((zzhdy) zzheh.zzk((zzhdy) zzheh.zzg(zzhdyVarZzw, Throwable.class, zzbqjVar, zzherVar), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzbqk
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                String str2 = (String) obj;
                zzbqs zzbqsVar = zzbqr.zza;
                String strReplace = strZzb;
                if (str2 == null) {
                    return strReplace;
                }
                if (((Boolean) zzblr.zzf.zze()).booleanValue()) {
                    String[] strArr = {".doubleclick.net", ".googleadservices.com", ".googlesyndication.com"};
                    String host = Uri.parse(strReplace).getHost();
                    for (int i3 = 0; i3 < 3; i3++) {
                        if (!host.endsWith(strArr[i3])) {
                        }
                    }
                    return strReplace;
                }
                String str3 = (String) zzblr.zza.zze();
                String str4 = (String) zzblr.zzb.zze();
                if (!TextUtils.isEmpty(str3)) {
                    strReplace = strReplace.replace(str3, str2);
                }
                if (TextUtils.isEmpty(str4)) {
                    return strReplace;
                }
                Uri uri = Uri.parse(strReplace);
                return TextUtils.isEmpty(uri.getQueryParameter(str4)) ? uri.buildUpon().appendQueryParameter(str4, str2).toString() : strReplace;
            }
        }, zzherVar), Throwable.class, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzbql
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                Throwable th = (Throwable) obj;
                zzbqs zzbqsVar = zzbqr.zza;
                if (((Boolean) zzblr.zzi.zze()).booleanValue()) {
                    com.google.android.gms.ads.internal.zzt.zzh().zzh(th, "prepareClickUrl.attestation2");
                }
                return strZzb;
            }
        }, zzherVar);
    }

    public static zzbqs zzb(final zzdmj zzdmjVar, final zzcuo zzcuoVar) {
        return new zzbqs() { // from class: com.google.android.gms.internal.ads.zzbqm
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                zzcly zzclyVar = (zzcly) obj;
                zzbqr.zzc(map, zzdmjVar);
                final String str = (String) map.get("u");
                if (str == null) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("URL missing from click GMSG.");
                    return;
                }
                final zzcuo zzcuoVar2 = zzcuoVar;
                zzhdy zzhdyVarZzw = zzhdy.zzw(zzbqr.zza(zzclyVar, str));
                zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzbqp
                    @Override // com.google.android.gms.internal.ads.zzhdo
                    public final /* synthetic */ zu5 zza(Object obj2) {
                        zzcuo zzcuoVar3;
                        String str2 = (String) obj2;
                        zzbqs zzbqsVar = zzbqr.zza;
                        return (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlO)).booleanValue() && (zzcuoVar3 = zzcuoVar2) != null && zzcuo.zzc(str)) ? zzcuoVar3.zzb(str2, com.google.android.gms.ads.internal.client.zzay.zzh()) : zzheh.zza(str2);
                    }
                };
                zzher zzherVar = zzcgv.zza;
                zzheh.zzs((zzhdy) zzheh.zzj(zzhdyVarZzw, zzhdoVar, zzherVar), new zzbpw(zzclyVar), zzherVar);
            }
        };
    }

    public static void zzc(Map map, zzdmj zzdmjVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmy)).booleanValue() && map.containsKey("sc") && ((String) map.get("sc")).equals("1") && zzdmjVar != null) {
            zzdmjVar.zzdv();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void zze(zzcnl zzcnlVar, Map map) {
        Intent uri;
        PackageManager packageManager = zzcnlVar.getContext().getPackageManager();
        try {
            try {
                JSONArray jSONArray = new JSONObject((String) map.get("data")).getJSONArray("intents");
                JSONObject jSONObject = new JSONObject();
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    try {
                        JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                        String strOptString = jSONObject2.optString("id");
                        String strOptString2 = jSONObject2.optString("u");
                        String strOptString3 = jSONObject2.optString("i");
                        String strOptString4 = jSONObject2.optString("m");
                        String strOptString5 = jSONObject2.optString("p");
                        String strOptString6 = jSONObject2.optString("c");
                        String strOptString7 = jSONObject2.optString("intent_url");
                        ResolveInfo resolveInfoResolveActivity = null;
                        if (TextUtils.isEmpty(strOptString7)) {
                            uri = null;
                        } else {
                            try {
                                uri = Intent.parseUri(strOptString7, 0);
                            } catch (URISyntaxException e) {
                                String strValueOf = String.valueOf(strOptString7);
                                int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                                com.google.android.gms.ads.internal.util.client.zzo.zzg("Error parsing the url: ".concat(strValueOf), e);
                                uri = null;
                            }
                        }
                        if (uri == null) {
                            uri = new Intent();
                            if (!TextUtils.isEmpty(strOptString2)) {
                                uri.setData(Uri.parse(strOptString2));
                            }
                            if (!TextUtils.isEmpty(strOptString3)) {
                                uri.setAction(strOptString3);
                            }
                            if (!TextUtils.isEmpty(strOptString4)) {
                                uri.setType(strOptString4);
                            }
                            if (!TextUtils.isEmpty(strOptString5)) {
                                uri.setPackage(strOptString5);
                            }
                            if (!TextUtils.isEmpty(strOptString6)) {
                                String[] strArrSplit = strOptString6.split("/", 2);
                                if (strArrSplit.length == 2) {
                                    uri.setComponent(new ComponentName(strArrSplit[0], strArrSplit[1]));
                                }
                            }
                        }
                        Intent intent = uri;
                        try {
                            resolveInfoResolveActivity = packageManager.resolveActivity(intent, 65536);
                        } catch (NullPointerException e2) {
                            com.google.android.gms.ads.internal.zzt.zzh().zzh(e2, intent.toString());
                        }
                        try {
                            jSONObject.put(strOptString, resolveInfoResolveActivity != null);
                        } catch (JSONException e3) {
                            int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                            com.google.android.gms.ads.internal.util.client.zzo.zzg("Error constructing openable urls response.", e3);
                        }
                    } catch (JSONException e4) {
                        int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                        com.google.android.gms.ads.internal.util.client.zzo.zzg("Error parsing the intent data.", e4);
                    }
                }
                ((zzbtq) zzcnlVar).zzd("openableIntents", jSONObject);
            } catch (JSONException unused) {
                ((zzbtq) zzcnlVar).zzd("openableIntents", new JSONObject());
            }
        } catch (JSONException unused2) {
            ((zzbtq) zzcnlVar).zzd("openableIntents", new JSONObject());
        }
    }
}
