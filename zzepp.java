package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.google.android.gms.common.util.PlatformVersion;
import com.mbridge.msdk.foundation.entity.b;
import defpackage.k5c;
import defpackage.zu5;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzepp implements zzepj {
    private final zzdpn zza;
    private final zzher zzb;
    private final zzdty zzc;
    private final zzfni zzd;
    private final zzdwo zze;
    private final zzear zzf;
    private final VersionInfoParcel zzg;
    private final Context zzh;
    private final zzcen zzi;

    public zzepp(zzdpn zzdpnVar, zzher zzherVar, zzdty zzdtyVar, zzfni zzfniVar, zzdwo zzdwoVar, zzear zzearVar, VersionInfoParcel versionInfoParcel, Context context, zzcen zzcenVar) {
        this.zzg = versionInfoParcel;
        this.zzh = context;
        this.zzi = zzcenVar;
        this.zza = zzdpnVar;
        this.zzb = zzherVar;
        this.zzc = zzdtyVar;
        this.zzd = zzfniVar;
        this.zze = zzdwoVar;
        this.zzf = zzearVar;
    }

    private final zu5 zzg(final zzfmb zzfmbVar, final zzflq zzflqVar, final JSONObject jSONObject) {
        com.google.android.gms.ads.internal.zzb zzbVar;
        zzcer zzcerVar;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcY)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_WEBVIEW_CREATION_START.zza(), this.zzf);
        }
        final zu5 zu5VarZzb = this.zzd.zzb();
        boolean zBooleanValue = ((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpJ)).booleanValue();
        Context context = this.zzh;
        if (zBooleanValue) {
            zzcer zzcerVarZza = zzddx.zza(context, this.zzg, zzflqVar, this.zzi);
            zzbVar = new com.google.android.gms.ads.internal.zzb(context, zzcerVarZza, null);
            zzcerVar = zzcerVarZza;
        } else {
            zzbVar = new com.google.android.gms.ads.internal.zzb(context, null, null);
            zzcerVar = null;
        }
        final com.google.android.gms.ads.internal.zzb zzbVar2 = zzbVar;
        final zzcer zzcerVar2 = zzcerVar;
        final zu5 zu5VarZza = this.zzc.zza(zzfmbVar, zzflqVar, jSONObject, zzbVar2, zzcerVar2);
        return zzheh.zzo(zu5VarZzb, zu5VarZza).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzepn
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzf(zu5VarZza, zu5VarZzb, zzfmbVar, zzflqVar, jSONObject, zzbVar2, zzcerVar2);
            }
        }, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final boolean zza(zzfmb zzfmbVar, zzflq zzflqVar) {
        zzflv zzflvVar = zzflqVar.zzs;
        return (zzflvVar == null || zzflvVar.zzc == null) ? false : true;
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final zu5 zzb(final zzfmb zzfmbVar, final zzflq zzflqVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcX)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_NATIVE_ADS_NATIVE_JS_WEBVIEW_START.zza(), this.zzf);
        }
        zu5 zu5VarZzb = this.zzd.zzb();
        zzhdo zzhdoVar = new zzhdo() { // from class: com.google.android.gms.internal.ads.zzepo
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzc(zzflqVar, (zzdwi) obj);
            }
        };
        zzher zzherVar = this.zzb;
        return zzheh.zzj(zzheh.zzj(zu5VarZzb, zzhdoVar, zzherVar), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzepk
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zzd(zzfmbVar, zzflqVar, (JSONArray) obj);
            }
        }, zzherVar);
    }

    public final /* synthetic */ zu5 zzc(zzflq zzflqVar, final zzdwi zzdwiVar) throws JSONException {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcX)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_NATIVE_ADS_PREPROCESS_START.zza(), this.zzf);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isNonagon", true);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzki)).booleanValue() && PlatformVersion.isAtLeastR()) {
            jSONObject.put("skipDeepLinkValidation", true);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("response", zzflqVar.zzs.zzc);
        jSONObject2.put("sdk_params", jSONObject);
        return zzheh.zzj(zzdwiVar.zzc("google.afma.nativeAds.preProcessJson", jSONObject2), new zzhdo() { // from class: com.google.android.gms.internal.ads.zzepl
            @Override // com.google.android.gms.internal.ads.zzhdo
            public final /* synthetic */ zu5 zza(Object obj) {
                return this.zza.zze(zzdwiVar, (JSONObject) obj);
            }
        }, this.zzb);
    }

    public final /* synthetic */ zu5 zzd(zzfmb zzfmbVar, zzflq zzflqVar, JSONArray jSONArray) {
        if (jSONArray.length() == 0) {
            return zzheh.zzc(new zzefo(3));
        }
        int i2 = zzfmbVar.zza.zza.zzl;
        if (i2 <= 1) {
            return zzheh.zzk(zzg(zzfmbVar, zzflqVar, jSONArray.getJSONObject(0)), zzepm.zza, this.zzb);
        }
        int length = jSONArray.length();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcZ)).booleanValue()) {
            this.zzf.zzd("nsl", String.valueOf(length));
        }
        this.zzd.zza(Math.min(length, i2));
        ArrayList arrayList = new ArrayList(i2);
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 < length) {
                arrayList.add(zzg(zzfmbVar, zzflqVar, jSONArray.getJSONObject(i3)));
            } else {
                arrayList.add(zzheh.zzc(new zzefo(3)));
            }
        }
        return zzheh.zza(arrayList);
    }

    public final /* synthetic */ zu5 zze(zzdwi zzdwiVar, JSONObject jSONObject) throws zzbvb {
        this.zzd.zzc(zzheh.zza(zzdwiVar));
        if (!jSONObject.optBoolean("success")) {
            throw new zzbvb("process json failed");
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcX)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_NATIVE_ADS_PREPROCESS_END.zza(), this.zzf);
        }
        return zzheh.zza(jSONObject.getJSONObject("json").getJSONArray(b.JSON_KEY_ADS));
    }

    public final /* synthetic */ zzdqz zzf(zu5 zu5Var, zu5 zu5Var2, zzfmb zzfmbVar, zzflq zzflqVar, JSONObject jSONObject, com.google.android.gms.ads.internal.zzb zzbVar, zzcer zzcerVar) {
        zzdre zzdreVar = (zzdre) zu5Var.get();
        zzdwi zzdwiVar = (zzdwi) zu5Var2.get();
        zzbji zzbjiVar = zzbjr.zzcY;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_WEBVIEW_CREATION_END.zza(), this.zzf);
        }
        zzdrf zzdrfVarZzd = this.zza.zzd(new zzczo(zzfmbVar, zzflqVar, null), new zzdrp(zzdreVar), new zzdqa(jSONObject, zzdwiVar, zzbVar, zzcerVar));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            long jCurrentTimeMillis = com.google.android.gms.ads.internal.zzt.zzk().currentTimeMillis();
            zzear zzearVar = this.zzf;
            zzearVar.zzf(zzeaf.RENDERING_AD_COMPONENT_CREATION_END.zza(), jCurrentTimeMillis);
            zzearVar.zzf(zzeaf.RENDERING_CONFIGURE_WEBVIEW_START.zza(), jCurrentTimeMillis);
        }
        zzdrfVarZzd.zzi().zzb();
        zzdrfVarZzd.zzj().zza(zzdwiVar);
        zzdrfVarZzd.zzk().zza(zzdreVar.zzT());
        zzdrfVarZzd.zzl().zza(this.zze, zzdreVar.zzU());
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_CONFIGURE_WEBVIEW_END.zza(), this.zzf);
        }
        return zzdrfVarZzd.zzh();
    }
}
