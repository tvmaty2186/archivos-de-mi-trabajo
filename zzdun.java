package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tapjoy.TJAdUnitConstants;
import defpackage.dv9;
import defpackage.k5c;
import defpackage.v10;
import defpackage.zu5;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdun {
    private final Context zza;
    private final zzdtt zzb;
    private final zzbbo zzc;
    private final VersionInfoParcel zzd;
    private final com.google.android.gms.ads.internal.zza zze;
    private final zzbiq zzf;
    private final Executor zzg;
    private final zzbmv zzh;
    private final zzdvf zzi;
    private final zzdxt zzj;
    private final ScheduledExecutorService zzk;
    private final zzdwo zzl;
    private final zzeaw zzm;
    private final zzftx zzn;
    private final zzelr zzo;
    private final zzemc zzp;
    private final zzfmn zzq;
    private final zzear zzr;
    private final zzebz zzs;
    private final zzdct zzt;

    public zzdun(Context context, zzdtt zzdttVar, zzbbo zzbboVar, VersionInfoParcel versionInfoParcel, com.google.android.gms.ads.internal.zza zzaVar, zzbiq zzbiqVar, Executor executor, zzfmj zzfmjVar, zzdvf zzdvfVar, zzdxt zzdxtVar, ScheduledExecutorService scheduledExecutorService, zzeaw zzeawVar, zzftx zzftxVar, zzelr zzelrVar, zzdwo zzdwoVar, zzemc zzemcVar, zzfmn zzfmnVar, zzear zzearVar, zzebz zzebzVar, zzdct zzdctVar) {
        this.zza = context;
        this.zzb = zzdttVar;
        this.zzc = zzbboVar;
        this.zzd = versionInfoParcel;
        this.zze = zzaVar;
        this.zzf = zzbiqVar;
        this.zzg = executor;
        this.zzh = zzfmjVar.zzj;
        this.zzi = zzdvfVar;
        this.zzj = zzdxtVar;
        this.zzk = scheduledExecutorService;
        this.zzm = zzeawVar;
        this.zzn = zzftxVar;
        this.zzo = zzelrVar;
        this.zzl = zzdwoVar;
        this.zzp = zzemcVar;
        this.zzq = zzfmnVar;
        this.zzr = zzearVar;
        this.zzs = zzebzVar;
        this.zzt = zzdctVar;
    }

    @Nullable
    public static final com.google.android.gms.ads.internal.client.zzew zzk(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(CampaignEx.JSON_NATIVE_VIDEO_MUTE);
        if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("default_reason")) == null) {
            return null;
        }
        return zzs(jSONObjectOptJSONObject);
    }

    public static final List zzl(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(CampaignEx.JSON_NATIVE_VIDEO_MUTE);
        if (jSONObjectOptJSONObject == null) {
            return zzgzb.zzi();
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("reasons");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return zzgzb.zzi();
        }
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
            com.google.android.gms.ads.internal.client.zzew zzewVarZzs = zzs(jSONArrayOptJSONArray.optJSONObject(i2));
            if (zzewVarZzs != null) {
                arrayList.add(zzewVarZzs);
            }
        }
        return zzgzb.zzp(arrayList);
    }

    private final zu5 zzm(@Nullable JSONArray jSONArray, boolean z, boolean z2, zzeaf zzeafVar) {
        if (jSONArray == null || jSONArray.length() <= 0) {
            return zzheh.zza(Collections.EMPTY_LIST);
        }
        ArrayList arrayList = new ArrayList();
        int length = z2 ? jSONArray.length() : 1;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdc)).booleanValue()) {
            k5c.s(zzeafVar.zza(), this.zzr);
        }
        for (int i2 = 0; i2 < length; i2++) {
            arrayList.add(zzn(jSONArray.optJSONObject(i2), z, null));
        }
        return zzheh.zzk(zzheh.zzm(arrayList), zzdum.zza, this.zzg);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0055  */
    private final zu5 zzn(@Nullable JSONObject jSONObject, boolean z, @Nullable zzeaf zzeafVar) {
        HashMap map;
        if (jSONObject == null) {
            return zzheh.zza(null);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfe)).booleanValue()) {
            if (jSONObject.has((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzff))) {
                HashMap map2 = new HashMap();
                for (String str : ((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfg)).split(",")) {
                    try {
                        map2.put(str, jSONObject.getString(str));
                    } catch (JSONException unused) {
                    }
                }
                map = map2;
            } else {
                map = null;
            }
        } else {
            map = null;
        }
        final String strOptString = jSONObject.optString("url");
        if (TextUtils.isEmpty(strOptString) && map == null) {
            return zzheh.zza(null);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdc)).booleanValue() && zzeafVar != null) {
            k5c.s(zzeafVar.zza(), this.zzr);
        }
        final double dOptDouble = jSONObject.optDouble("scale", 1.0d);
        boolean zOptBoolean = jSONObject.optBoolean("is_transparent", true);
        final int iOptInt = jSONObject.optInt(TJAdUnitConstants.String.WIDTH, -1);
        final int iOptInt2 = jSONObject.optInt(TJAdUnitConstants.String.HEIGHT, -1);
        if (z || map != null) {
            return zzheh.zza(new zzbmr(null, Uri.parse(strOptString), dOptDouble, iOptInt, iOptInt2, map));
        }
        return zzq("NativeAssetsLoader.loadImage", jSONObject.optBoolean("require"), zzheh.zzk(this.zzb.zza(strOptString, dOptDouble, zOptBoolean), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzduc
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return new zzbmr(new BitmapDrawable(Resources.getSystem(), (Bitmap) obj), Uri.parse(strOptString), dOptDouble, iOptInt, iOptInt2, null);
            }
        }, this.zzg), null);
    }

    @Nullable
    private static Integer zzo(JSONObject jSONObject, String str) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            return Integer.valueOf(Color.rgb(jSONObject2.getInt("r"), jSONObject2.getInt("g"), jSONObject2.getInt("b")));
        } catch (JSONException unused) {
            return null;
        }
    }

    private final zu5 zzp(JSONObject jSONObject, zzflq zzflqVar, zzflt zzfltVar, @Nullable com.google.android.gms.ads.internal.zzb zzbVar, @Nullable zzcer zzcerVar) {
        final zu5 zu5VarZzb = this.zzi.zzb(jSONObject.optString("base_url"), jSONObject.optString(TJAdUnitConstants.String.HTML), zzflqVar, zzfltVar, zzr(jSONObject.optInt(TJAdUnitConstants.String.WIDTH, 0), jSONObject.optInt(TJAdUnitConstants.String.HEIGHT, 0)), zzbVar, zzcerVar);
        return zzheh.zzj(zu5VarZzb, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzduh
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) throws zzeqs {
                zzcly zzclyVar = (zzcly) obj;
                if (zzclyVar != null) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfa)).booleanValue() || zzclyVar.zzh() != null) {
                        return zu5VarZzb;
                    }
                }
                throw new zzeqs(1, "Retrieve video view in html5 ad response failed.");
            }
        }, zzcgv.zzh);
    }

    private final zu5 zzq(String str, boolean z, final zu5 zu5Var, Object obj) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdd)).booleanValue()) {
            zzcgy.zza(zu5Var, str, this.zzg);
        }
        if (z) {
            return zzheh.zzj(zu5Var, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzduj
                @Override // com.google.android.gms.internal.ads.zzhdo
                public final /* synthetic */ zu5 zza(Object obj2) {
                    return obj2 != null ? zu5Var : zzheh.zzc(new zzeqs(1, "Retrieve required value in native ad response failed."));
                }
            }, zzcgv.zzh);
        }
        final Object obj2 = null;
        return zzheh.zzh(zu5Var, Exception.class, new zzhdo(obj2) { // from class: com.google.android.gms.internal.ads.zzdui
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj3) {
                com.google.android.gms.ads.internal.util.zze.zzb("Error during loading assets.", (Exception) obj3);
                return zzheh.zza(null);
            }
        }, zzcgv.zzh);
    }

    private final com.google.android.gms.ads.internal.client.zzr zzr(int i2, int i3) {
        if (i2 == 0) {
            if (i3 == 0) {
                return com.google.android.gms.ads.internal.client.zzr.zzb();
            }
            i2 = 0;
        }
        return new com.google.android.gms.ads.internal.client.zzr(this.zza, new AdSize(i2, i3));
    }

    @Nullable
    private static final com.google.android.gms.ads.internal.client.zzew zzs(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String strOptString = jSONObject.optString("reason");
        String strOptString2 = jSONObject.optString("ping_url");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            return null;
        }
        return new com.google.android.gms.ads.internal.client.zzew(strOptString, strOptString2);
    }

    public final zu5 zza(JSONObject jSONObject, String str, @Nullable zzeaf zzeafVar) {
        return zzn(jSONObject.optJSONObject(str), this.zzh.zzb, zzeafVar);
    }

    public final zu5 zzb(JSONObject jSONObject, String str, zzeaf zzeafVar) {
        zzbmv zzbmvVar = this.zzh;
        return zzm(jSONObject.optJSONArray("images"), zzbmvVar.zzb, zzbmvVar.zzd, zzeafVar);
    }

    public final zu5 zzc(JSONObject jSONObject, String str, final zzflq zzflqVar, final zzflt zzfltVar, @Nullable final com.google.android.gms.ads.internal.zzb zzbVar, @Nullable final zzcer zzcerVar) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlN)).booleanValue()) {
            return zzheh.zza(null);
        }
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("images");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return zzheh.zza(null);
        }
        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
        if (jSONObjectOptJSONObject == null) {
            return zzheh.zza(null);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfe)).booleanValue()) {
            if (jSONObjectOptJSONObject.has((String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzff))) {
                return zzheh.zza(null);
            }
        }
        final String strOptString = jSONObjectOptJSONObject.optString("base_url");
        final String strOptString2 = jSONObjectOptJSONObject.optString(TJAdUnitConstants.String.HTML);
        final com.google.android.gms.ads.internal.client.zzr zzrVarZzr = zzr(jSONObjectOptJSONObject.optInt(TJAdUnitConstants.String.WIDTH, 0), jSONObjectOptJSONObject.optInt(TJAdUnitConstants.String.HEIGHT, 0));
        if (TextUtils.isEmpty(strOptString2)) {
            return zzheh.zza(null);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdc)).booleanValue()) {
            k5c.s(zzeaf.NATIVE_ASSETS_LOADING_IMAGE_COMPOSITION_START.zza(), this.zzr);
        }
        final zu5 zu5VarZzj = zzheh.zzj(zzheh.zza(null), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzdud
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzh(zzrVarZzr, zzflqVar, zzfltVar, zzbVar, zzcerVar, strOptString, strOptString2, obj);
            }
        }, zzcgv.zzf);
        zu5 zu5VarZzj2 = zzheh.zzj(zu5VarZzj, new zzhdo() { // from class: com.google.android.gms.internal.ads.zzdue
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) throws zzeqs {
                if (((zzcly) obj) != null) {
                    return zu5VarZzj;
                }
                throw new zzeqs(1, "Retrieve Web View from image ad response failed.");
            }
        }, zzcgv.zzh);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdd)).booleanValue()) {
            zzcgy.zza(zu5VarZzj2, "NativeAssetsLoader.loadImageHtml", this.zzg);
        }
        return zu5VarZzj2;
    }

    public final zu5 zzd(JSONObject jSONObject, String str, zzeaf zzeafVar) {
        final JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("attribution");
        if (jSONObjectOptJSONObject == null) {
            return zzheh.zza(null);
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("images");
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("image");
        if (jSONArrayOptJSONArray == null && jSONObjectOptJSONObject2 != null) {
            jSONArrayOptJSONArray = new JSONArray();
            jSONArrayOptJSONArray.put(jSONObjectOptJSONObject2);
        }
        return zzq("NativeAssetsLoader.loadAttributionInfo", jSONObjectOptJSONObject.optBoolean("require"), zzheh.zzk(zzm(jSONArrayOptJSONArray, false, true, zzeafVar), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzduf
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzi(jSONObjectOptJSONObject, (List) obj);
            }
        }, this.zzg), null);
    }

    public final zu5 zze(JSONObject jSONObject, @Nullable final com.google.android.gms.ads.internal.zzb zzbVar, @Nullable final zzcer zzcerVar) {
        if (!jSONObject.optBoolean("enable_omid")) {
            return zzheh.zza(null);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("omid_settings");
        if (jSONObjectOptJSONObject == null) {
            return zzheh.zza(null);
        }
        final String strOptString = jSONObjectOptJSONObject.optString("omid_html");
        if (TextUtils.isEmpty(strOptString)) {
            return zzheh.zza(null);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdc)).booleanValue()) {
            k5c.s(zzeaf.NATIVE_ASSETS_LOADING_OMID_START.zza(), this.zzr);
        }
        zu5 zu5VarZzj = zzheh.zzj(zzheh.zza(null), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzdug
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzj(strOptString, zzcerVar, zzbVar, obj);
            }
        }, zzcgv.zzf);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdd)).booleanValue()) {
            zzcgy.zza(zu5VarZzj, "NativeAssetsLoader.omidWebView", this.zzg);
        }
        return zu5VarZzj;
    }

    public final zu5 zzf(zu5 zu5Var) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdc)).booleanValue()) {
            k5c.s(zzeaf.NATIVE_ASSETS_LOADING_MEDIA_START.zza(), this.zzr);
        }
        zzcha zzchaVar = new zzcha();
        zzheh.zzs(zu5Var, new zzdub(this, zzchaVar), zzcgv.zzf);
        return zzchaVar;
    }

    public final zu5 zzg(JSONObject jSONObject, zzflq zzflqVar, zzflt zzfltVar, @Nullable com.google.android.gms.ads.internal.zzb zzbVar, @Nullable zzcer zzcerVar) {
        JSONObject jSONObjectZzi = com.google.android.gms.ads.internal.util.zzbp.zzi(jSONObject, "html_containers", "instream");
        if (jSONObjectZzi != null) {
            return zzp(jSONObjectZzi, zzflqVar, zzfltVar, zzbVar, zzcerVar);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject == null) {
            return zzheh.zza(null);
        }
        String strOptString = jSONObjectOptJSONObject.optString("vast_xml");
        boolean z = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlM)).booleanValue() && jSONObjectOptJSONObject.has(TJAdUnitConstants.String.HTML);
        if (!TextUtils.isEmpty(strOptString) || z) {
            return zzq(true != z ? "NativeAssetsLoader.loadVideoView" : "NativeAssetsLoader.loadVideoHtml", false, zzheh.zzi(z ? zzp(jSONObjectOptJSONObject, zzflqVar, zzfltVar, zzbVar, zzcerVar) : this.zzi.zza(jSONObjectOptJSONObject, zzbVar, zzcerVar), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeV)).intValue(), TimeUnit.SECONDS, this.zzk), null);
        }
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzi("Required field 'vast_xml' or 'html' is missing");
        return zzheh.zza(null);
    }

    public final /* synthetic */ zu5 zzh(com.google.android.gms.ads.internal.client.zzr zzrVar, zzflq zzflqVar, zzflt zzfltVar, com.google.android.gms.ads.internal.zzb zzbVar, zzcer zzcerVar, String str, String str2, Object obj) throws zzcmn {
        zzebz zzebzVar;
        zzcly zzclyVarZza = this.zzj.zza(zzrVar, zzflqVar, zzfltVar);
        final zzcgz zzcgzVarZza = zzcgz.zza(zzclyVarZza);
        zzdwl zzdwlVarZza = this.zzl.zza();
        zzcnx zzcnxVarZzP = zzclyVarZza.zzP();
        zzbji zzbjiVar = zzbjr.zzpJ;
        zzcnxVarZzP.zzab(zzdwlVarZza, zzdwlVarZza, zzdwlVarZza, zzdwlVarZza, zzdwlVarZza, false, null, !((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue() ? new com.google.android.gms.ads.internal.zzb(this.zza, null, null) : zzbVar, null, true != ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue() ? null : zzcerVar, this.zzo, this.zzn, this.zzm, null, zzdwlVarZza, null, null, null, null, null, null, null, this.zzt);
        zzclyVarZza.zzab("/getNativeAdViewSignals", zzbqr.zzs);
        zzclyVarZza.zzab("/getNativeClickMeta", zzbqr.zzt);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziX)).booleanValue()) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziZ)).booleanValue() && (zzebzVar = this.zzs) != null) {
                zzclyVarZza.zzab("/onDeviceStorageEvent", new zzbra(zzebzVar));
            }
        }
        zzclyVarZza.zzP().zzS(true);
        zzclyVarZza.zzP().zzG(new zzcnv() { // from class: com.google.android.gms.internal.ads.zzdul
            @Override // com.google.android.gms.internal.ads.zzcnv
            public final /* synthetic */ void zza(boolean z, int i2, String str3, String str4) {
                zzcgz zzcgzVar = zzcgzVarZza;
                if (z) {
                    zzcgzVar.zzb();
                    return;
                }
                int length = String.valueOf(i2).length();
                StringBuilder sb = new StringBuilder(length + 58 + String.valueOf(str3).length() + 15 + String.valueOf(str4).length());
                v10.r(i2, "Image Web View failed to load. Error code: ", ", Description: ", str3, sb);
                zzcgzVar.zzd(new zzeqs(1, dv9.l(sb, ", Failing URL: ", str4)));
            }
        });
        zzclyVarZza.zzau(str, str2, null);
        return zzcgzVarZza;
    }

    public final /* synthetic */ zzbmo zzi(JSONObject jSONObject, List list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        String strOptString = jSONObject.optString("text");
        Integer numZzo = zzo(jSONObject, "bg_color");
        Integer numZzo2 = zzo(jSONObject, "text_color");
        int iOptInt = jSONObject.optInt("text_size", -1);
        boolean zOptBoolean = jSONObject.optBoolean("allow_pub_rendering");
        int iOptInt2 = jSONObject.optInt("animation_ms", 1000);
        return new zzbmo(strOptString, list, numZzo, numZzo2, iOptInt > 0 ? Integer.valueOf(iOptInt) : null, jSONObject.optInt("presentation_ms", 4000) + iOptInt2, this.zzh.zze, zOptBoolean);
    }

    public final /* synthetic */ zu5 zzj(String str, zzcer zzcerVar, com.google.android.gms.ads.internal.zzb zzbVar, Object obj) throws zzcmn {
        com.google.android.gms.ads.internal.zzt.zzd();
        Context context = this.zza;
        zzemc zzemcVar = this.zzp;
        zzcly zzclyVarZza = zzcmo.zza(context, zzcoj.zzb(), "native-omid", false, false, this.zzc, null, this.zzd, null, null, this.zze, this.zzf, null, null, zzemcVar, this.zzq, this.zzm);
        final zzcgz zzcgzVarZza = zzcgz.zza(zzclyVarZza);
        zzclyVarZza.zzP().zzG(new zzcnv() { // from class: com.google.android.gms.internal.ads.zzduk
            @Override // com.google.android.gms.internal.ads.zzcnv
            public final /* synthetic */ void zza(boolean z, int i2, String str2, String str3) {
                zzcgzVarZza.zzb();
            }
        });
        zzclyVarZza.loadData(Base64.encodeToString(str.getBytes(), 1), "text/html", "base64");
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpJ)).booleanValue()) {
            if (zzcerVar != null) {
                zzclyVarZza.zzP().zzj(zzcerVar);
            }
            zzclyVarZza.zzP().zzi(zzbVar);
        }
        return zzcgzVarZza;
    }
}
