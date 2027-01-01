package com.google.android.gms.internal.ads;

import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.k5c;
import defpackage.zu5;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzehd {
    private static final Pattern zza = Pattern.compile("\\?");
    private final zzcoo zzb;
    private final Context zzc;
    private final VersionInfoParcel zzd;
    private final zzfmj zze;
    private final Executor zzf;
    private final ScheduledExecutorService zzg;
    private final String zzh;
    private final zzfrt zzi;
    private final zzear zzj;
    private final zzftx zzk;
    private final zzdhg zzl;
    private final Object zzm = new Object();
    private String zzn;
    private List zzo;

    @Nullable
    private Bundle zzp;
    private final zzccp zzq;

    public zzehd(zzcoo zzcooVar, Context context, VersionInfoParcel versionInfoParcel, zzfmj zzfmjVar, Executor executor, String str, zzfrt zzfrtVar, zzear zzearVar, zzccp zzccpVar, zzejy zzejyVar, ScheduledExecutorService scheduledExecutorService, zzftx zzftxVar, zzdhg zzdhgVar) {
        this.zzb = zzcooVar;
        this.zzc = context;
        this.zzd = versionInfoParcel;
        this.zze = zzfmjVar;
        this.zzf = executor;
        this.zzh = str;
        this.zzi = zzfrtVar;
        zzcooVar.zzB();
        this.zzj = zzearVar;
        this.zzq = zzccpVar;
        this.zzg = scheduledExecutorService;
        this.zzk = zzftxVar;
        this.zzl = zzdhgVar;
    }

    private final zu5 zzg(@Nullable String str, final String str2) {
        zu5 zu5VarZza;
        String str3;
        String str4 = "";
        if (TextUtils.isEmpty(str)) {
            return zzheh.zzc(new zzeqs(15, "Invalid ad string."));
        }
        Context context = this.zzc;
        zzfrj zzfrjVarZzn = zzfrj.zzn(context, 11);
        zzfrjVarZzn.zza();
        zzbvm zzbvmVarZzb = com.google.android.gms.ads.internal.zzt.zzr().zzb(context, this.zzd, this.zzb.zzx());
        zzbvg zzbvgVar = zzbvj.zza;
        final zzbvc zzbvcVarZza = zzbvmVarZzb.zza("google.afma.response.normalize", zzbvgVar, zzbvgVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzip)).booleanValue()) {
            try {
                str3 = str;
                try {
                    JSONObject jSONObject = new JSONObject(str3);
                    this.zzn = jSONObject.optString("fetch_url", "");
                    this.zzo = com.google.android.gms.ads.internal.util.zzbp.zza(new JSONObject(jSONObject.optString("settings", "")).getJSONArray("nofill_urls"), null);
                } catch (JSONException unused) {
                    int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Invalid ad response.");
                }
            } catch (JSONException unused2) {
                str3 = str;
            }
            String string = this.zzn;
            final List list = this.zzo;
            if (TextUtils.isEmpty(string)) {
                zu5VarZza = zzheh.zza(str3);
                this.zzj.zzd("sst", "1");
            } else {
                this.zzj.zzd("sst", "2");
                String str5 = (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzir);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziq)).booleanValue()) {
                    List listZzg = zzgwo.zzb(zza).zzg(string);
                    if (listZzg.size() < 2) {
                        zu5VarZza = zzheh.zzc(new zzeqs(1, "Invalid fetch URL."));
                    } else {
                        str4 = (String) listZzg.get(1);
                        com.google.android.gms.ads.internal.zzt.zzc();
                        string = Uri.parse(string).buildUpon().query(null).build().toString();
                        final zzejv zzejvVar = new zzejv(string, 60000, new HashMap(), str4.getBytes(StandardCharsets.UTF_8), str5, false);
                        zu5VarZza = (zzhdy) zzheh.zzh((zzhdy) zzheh.zzi(zzhdy.zzw(zzcgv.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzeha
                            @Override // java.util.concurrent.Callable
                            public final /* synthetic */ Object call() {
                                return this.zza.zzd(zzejvVar);
                            }
                        })), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzis)).intValue(), TimeUnit.MILLISECONDS, this.zzg), Exception.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzehb
                            @Override // com.google.android.gms.internal.ads.zzhdo
                            public final /* synthetic */ zu5 zza(Object obj) {
                                return this.zza.zze(list, (Exception) obj);
                            }
                        }, this.zzf);
                    }
                } else {
                    final zzejv zzejvVar2 = new zzejv(string, 60000, new HashMap(), str4.getBytes(StandardCharsets.UTF_8), str5, false);
                    zu5VarZza = (zzhdy) zzheh.zzh((zzhdy) zzheh.zzi(zzhdy.zzw(zzcgv.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzeha
                        @Override // java.util.concurrent.Callable
                        public final /* synthetic */ Object call() {
                            return this.zza.zzd(zzejvVar2);
                        }
                    })), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzis)).intValue(), TimeUnit.MILLISECONDS, this.zzg), Exception.class, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzehb
                        @Override // com.google.android.gms.internal.ads.zzhdo
                        public final /* synthetic */ zu5 zza(Object obj) {
                            return this.zza.zze(list, (Exception) obj);
                        }
                    }, this.zzf);
                }
            }
        } else {
            zu5VarZza = zzheh.zza(str);
            this.zzj.zzd("sst", "1");
        }
        zzhdo zzhdoVar = new zzhdo(this) { // from class: com.google.android.gms.internal.ads.zzehc
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) throws JSONException {
                String str6 = (String) obj;
                JSONObject jSONObject2 = new JSONObject();
                JSONObject jSONObject3 = new JSONObject();
                JSONObject jSONObject4 = new JSONObject();
                String str7 = str2;
                try {
                    jSONObject4.put("headers", new JSONObject());
                    jSONObject4.put(TtmlNode.TAG_BODY, str6);
                    jSONObject3.put("base_url", "");
                    jSONObject3.put("signals", new JSONObject(str7));
                    jSONObject2.put("request", jSONObject3);
                    jSONObject2.put("response", jSONObject4);
                    jSONObject2.put("flags", new JSONObject());
                    return zzheh.zza(jSONObject2);
                } catch (JSONException e) {
                    throw new JSONException("Preloaded loader: ".concat(String.valueOf(e.getCause())));
                }
            }
        };
        Executor executor = this.zzf;
        zu5 zu5VarZzj = zzheh.zzj(zzheh.zzj(zzheh.zzj(zu5VarZza, zzhdoVar, executor), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzegy
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzb(zzbvcVarZza, (JSONObject) obj);
            }
        }, executor), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzegz
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzc((JSONObject) obj);
            }
        }, executor);
        zzfrs.zzd(zu5VarZzj, this.zzi, zzfrjVarZzn);
        zzheh.zzs(zu5VarZzj, new zzegx(this), zzcgv.zzh);
        return zu5VarZzj;
    }

    private final void zzh(zzeaf zzeafVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziu)).booleanValue()) {
            k5c.s(zzeafVar.zza(), this.zzj);
        }
    }

    private final String zzi(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray("ad_types");
            if (jSONArray != null && "unknown".equals(jSONArray.getString(0))) {
                jSONObject.put("ad_types", new JSONArray().put(this.zzh));
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            String strConcat = "Failed to update the ad types for rendering. ".concat(e.toString());
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzi(strConcat);
            return str;
        }
    }

    private static final String zzj(String str) {
        try {
            return new JSONObject(str).optString("request_id", "");
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0226 A[Catch: all -> 0x00d8, TryCatch #3 {all -> 0x00d8, blocks: (B:21:0x0074, B:23:0x0092, B:25:0x009a, B:27:0x00a7, B:29:0x00c1, B:33:0x00f1, B:36:0x00fd, B:38:0x0105, B:40:0x010b, B:44:0x0114, B:53:0x014c, B:47:0x0128, B:52:0x0137, B:55:0x0151, B:32:0x00db, B:56:0x0165, B:63:0x0182, B:66:0x018a, B:70:0x01ac, B:72:0x01c1, B:76:0x01e2, B:78:0x01f7, B:81:0x020b, B:83:0x0211, B:84:0x021e, B:86:0x0220, B:89:0x0229, B:88:0x0226, B:77:0x01ec, B:73:0x01d4, B:69:0x0198, B:60:0x0172, B:61:0x0177), top: B:118:0x0074, inners: #0, #4 }] */
    public final zu5 zza() {
        String strOptString;
        int i2;
        List listAsList;
        String string;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcX)).booleanValue()) {
            this.zzp = this.zze.zzt;
            k5c.s(zzeaf.SCAR_PRELOADER_READY.zza(), this.zzj);
        }
        String strZzb = this.zze.zzd.zzx;
        if (!TextUtils.isEmpty(strZzb)) {
            String strZzj = zzj(strZzb);
            zzbji zzbjiVar = zzbjr.zzil;
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue() && strZzj.isEmpty()) {
                int iLastIndexOf = strZzb.lastIndexOf("&request_id=");
                strZzj = iLastIndexOf != -1 ? strZzb.substring(iLastIndexOf + 12) : "";
            }
            if (TextUtils.isEmpty(strZzj)) {
                return zzheh.zzc(new zzeqs(15, "Invalid ad string."));
            }
            synchronized (this.zzm) {
                try {
                    com.google.android.gms.ads.nonagon.signalgeneration.zzq zzqVarZzt = this.zzb.zzt();
                    zzear zzearVar = this.zzj;
                    String strZzb2 = zzqVarZzt.zzb(strZzj, zzearVar);
                    String str = null;
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue() && !TextUtils.isEmpty(strZzb2)) {
                        try {
                            JSONObject jSONObjectOptJSONObject = new JSONObject(strZzb2).optJSONObject(HandleInvocationsFromAdViewer.KEY_EXTRAS);
                            if (jSONObjectOptJSONObject != null) {
                                String strOptString2 = jSONObjectOptJSONObject.optString("query_info_type", "");
                                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzin)).booleanValue()) {
                                    listAsList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzio)).split(","));
                                } else {
                                    listAsList = Arrays.asList(((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzim)).split(","));
                                }
                                if (listAsList.contains(com.google.android.gms.ads.nonagon.signalgeneration.zzv.zzb(strOptString2))) {
                                    int iLastIndexOf2 = strZzb.lastIndexOf("&");
                                    String strSubstring = iLastIndexOf2 != -1 ? strZzb.substring(0, iLastIndexOf2) : null;
                                    if (!TextUtils.isEmpty(strSubstring)) {
                                        try {
                                            byte[] bArrDecode = Base64.decode(strSubstring, 11);
                                            byte[] bytes = strZzj.getBytes(StandardCharsets.UTF_8);
                                            if (TextUtils.isEmpty(strZzb2)) {
                                                string = null;
                                            } else {
                                                try {
                                                    string = new JSONObject(strZzb2).getString("arek");
                                                } catch (JSONException e) {
                                                    com.google.android.gms.ads.internal.util.zze.zza("Failed to get key from QueryJSONMap".concat(e.toString()));
                                                    com.google.android.gms.ads.internal.zzt.zzh().zzh(e, "CryptoUtils.getKeyFromQueryJsonMap");
                                                    string = null;
                                                }
                                            }
                                            strZzb = zzfmz.zzb(bArrDecode, bytes, string, zzearVar);
                                        } catch (IllegalArgumentException e2) {
                                            com.google.android.gms.ads.internal.util.zze.zza("Failed to decode the adResponse. ".concat(e2.toString()));
                                            com.google.android.gms.ads.internal.zzt.zzh().zzh(e2, "PreloadedLoader.decryptAdResponseIfNecessary");
                                        }
                                    }
                                }
                            }
                        } catch (JSONException unused) {
                        }
                    }
                    if (TextUtils.isEmpty(strZzb)) {
                        strOptString = "";
                    } else {
                        try {
                            strOptString = new JSONObject(strZzb).optString("render_id", "");
                        } catch (JSONException unused2) {
                            strOptString = "";
                        }
                    }
                    if (TextUtils.isEmpty(strOptString)) {
                        i2 = 0;
                    } else {
                        String str2 = "";
                        try {
                            str2 = new String(Base64.decode(strOptString, 0), StandardCharsets.UTF_8);
                        } catch (IllegalArgumentException e3) {
                            com.google.android.gms.ads.internal.util.zze.zza("Ad grouping: Has render_id, but not base64 encoded: ".concat(String.valueOf(strOptString)));
                            com.google.android.gms.ads.internal.zzt.zzh().zzh(e3, "PreloadedLoader.decodeRenderId");
                        }
                        List listZzg = zzgwo.zza(zzgvn.zzd(':')).zzg(str2);
                        if (listZzg.size() == 2) {
                            str = (String) listZzg.get(0);
                            i2 = Integer.parseInt((String) listZzg.get(1));
                        } else {
                            com.google.android.gms.ads.internal.util.zze.zza("Ad grouping: Has render_id, but invalid format: ".concat(String.valueOf(strOptString)));
                            i2 = 0;
                        }
                    }
                    Pair pair = str != null ? new Pair(str, Integer.valueOf(i2)) : new Pair("", 0);
                    String str3 = (String) pair.first;
                    int iIntValue = ((Integer) pair.second).intValue();
                    if (TextUtils.isEmpty(str3) || iIntValue <= 0) {
                        zzqVarZzt.zzc(strZzj);
                    } else {
                        if (zzqVarZzt.zzd(strZzj, str3)) {
                            return zzheh.zzc(new zzeqs(10, "The ad has already been shown."));
                        }
                        if (!zzqVarZzt.zze(strZzj, str3, iIntValue)) {
                            zzqVarZzt.zzc(strZzj);
                        }
                    }
                    if (!TextUtils.isEmpty(strZzb2)) {
                        return zzg(strZzb, zzi(strZzb2));
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        com.google.android.gms.ads.internal.client.zzc zzcVar = this.zze.zzd.zzs;
        if (zzcVar != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzid)).booleanValue()) {
                String str4 = zzcVar.zza;
                String str5 = zzcVar.zzb;
                String strZzj2 = zzj(str4);
                String strZzj3 = zzj(str5);
                if (TextUtils.isEmpty(strZzj3) || !strZzj2.equals(strZzj3)) {
                    this.zzj.zzc().put("ridmm", "true");
                } else {
                    this.zzb.zzt().zzc(strZzj2);
                    this.zzj.zzc().put("request_id", strZzj2);
                }
            }
            return zzg(zzcVar.zza, zzi(zzcVar.zzb));
        }
        return zzheh.zzc(new zzeqs(14, "Mismatch request IDs."));
    }

    public final /* synthetic */ zu5 zzb(zzbvc zzbvcVar, JSONObject jSONObject) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcX)).booleanValue()) {
            k5c.s(zzeaf.SCAR_PRELOADER_PROCESSING_DONE.zza(), this.zzj);
        }
        return zzbvcVar.zzb(jSONObject);
    }

    public final /* synthetic */ zu5 zzc(JSONObject jSONObject) {
        zzfly zzflyVar = new zzfly(this.zze);
        String string = jSONObject.toString();
        return zzheh.zza(new zzfmb(zzflyVar, zzfma.zza(new StringReader(string), this.zzp)));
    }

    public final /* synthetic */ String zzd(zzejv zzejvVar) throws zzeqs {
        zzh(zzeaf.RENDERING_ADSTRING_TYPE2_FETCH_START);
        int i2 = 0;
        int i3 = -1;
        while (true) {
            try {
                if (i2 >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzit)).intValue()) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 40);
                    sb.append("Received HTTP error code from ad server:");
                    sb.append(i3);
                    throw new zzeqs(1, sb.toString());
                }
                zzejw zzejwVarZzb = new zzejx(this.zzc, this.zzd.afmaVersion, this.zzq, Binder.getCallingUid(), null).zza(zzejvVar);
                int i4 = zzejwVarZzb.zza;
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziu)).booleanValue()) {
                    this.zzj.zzd("fr", String.valueOf(i2));
                }
                if (i4 == 200) {
                    zzh(zzeaf.RENDERING_ADSTRING_TYPE2_FETCH_END);
                    return zzejwVarZzb.zzc;
                }
                i2++;
                i3 = i4;
            } catch (Exception e) {
                throw new zzeqs(1, e.getMessage() == null ? "Fetch failed." : e.getMessage(), e);
            }
        }
    }

    public final /* synthetic */ zu5 zze(List list, Exception exc) {
        zzeqs zzeqsVar;
        com.google.android.gms.ads.internal.zzt.zzh().zzi(exc, "PreloadedLoader.getTypeTwoAdResponseString");
        if (exc instanceof TimeoutException) {
            zzeqsVar = new zzeqs(1, "Timed out waiting for ad response.");
        } else if (exc instanceof zzeqs) {
            zzeqsVar = (zzeqs) exc;
        } else {
            zzeqsVar = new zzeqs(1, exc.getMessage() == null ? "Fetch failed." : exc.getMessage());
        }
        String message = zzeqsVar.getMessage() == null ? "" : zzeqsVar.getMessage();
        if (list != null && !list.isEmpty()) {
            String str = "0.6.0.0";
            if (!TextUtils.isEmpty(message)) {
                if (message.contains("Timed out waiting for ad response.")) {
                    message = "timeout";
                    str = "0.2.0.0";
                } else if (message.contains("Received HTTP error code from ad server:")) {
                    List listZzg = zzgwo.zza(zzgvn.zzd(':')).zzg(message);
                    if (listZzg.size() == 2) {
                        message = (String) listZzg.get(1);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(zzftt.zzc(zzftt.zzc((String) it.next(), "@gw_adnetstatus@", str), "@error_code@", message));
            }
            this.zzk.zza(arrayList, null);
        }
        return zzheh.zzc(zzeqsVar);
    }

    public final /* synthetic */ zzdhg zzf() {
        return this.zzl;
    }
}
