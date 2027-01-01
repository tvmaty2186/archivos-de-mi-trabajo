package com.google.android.gms.internal.ads;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJKeyValueStorageKt;
import defpackage.ij6;
import defpackage.jl5;
import defpackage.k5c;
import defpackage.zu5;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdty {
    private final zzher zza;
    private final zzdun zzb;
    private final zzdus zzc;
    private final zzear zzd;

    public zzdty(zzher zzherVar, zzdun zzdunVar, zzdus zzdusVar, zzear zzearVar) {
        this.zza = zzherVar;
        this.zzb = zzdunVar;
        this.zzc = zzdusVar;
        this.zzd = zzearVar;
    }

    private final zu5 zze(zu5 zu5Var, zzeaf zzeafVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdc)).booleanValue()) {
            zzheh.zzs(zu5Var, new zzdtv(this, zzeafVar), this.zza);
        }
        return zu5Var;
    }

    private static final boolean zzf(JSONObject jSONObject) {
        return jSONObject.optInt("template_id") == 3;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00f2  */
    public final zu5 zza(final zzfmb zzfmbVar, final zzflq zzflqVar, final JSONObject jSONObject, @Nullable com.google.android.gms.ads.internal.zzb zzbVar, @Nullable zzcer zzcerVar) {
        zu5 zu5VarZza;
        JSONArray jSONArrayOptJSONArray;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcX)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_NATIVE_ASSETS_LOADING_START.zza(), this.zzd);
        }
        final zu5 zu5VarSubmit = this.zza.submit(new Callable() { // from class: com.google.android.gms.internal.ads.zzdtx
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzb(zzfmbVar, zzflqVar, jSONObject);
            }
        });
        zze(zu5VarSubmit, zzeaf.NATIVE_ASSETS_LOADING_BASIC_END);
        zzdun zzdunVar = this.zzb;
        final zu5 zu5VarZzb = zzdunVar.zzb(jSONObject, "images", zzeaf.NATIVE_ASSETS_LOADING_IMAGE_START);
        zze(zu5VarZzb, zzeaf.NATIVE_ASSETS_LOADING_IMAGE_END);
        zzflt zzfltVar = zzfmbVar.zzb.zzb;
        final zu5 zu5VarZzc = zzdunVar.zzc(jSONObject, "images", zzflqVar, zzfltVar, zzbVar, zzcerVar);
        zze(zu5VarZzc, zzeaf.NATIVE_ASSETS_LOADING_IMAGE_COMPOSITION_END);
        final zu5 zu5VarZza2 = zzdunVar.zza(jSONObject, "secondary_image", zzeaf.NATIVE_ASSETS_LOADING_LOGO_START);
        zze(zu5VarZza2, zzeaf.NATIVE_ASSETS_LOADING_LOGO_END);
        final zu5 zu5VarZza3 = zzdunVar.zza(jSONObject, "app_icon", zzeaf.NATIVE_ASSETS_LOADING_ICON_START);
        zze(zu5VarZza3, zzeaf.NATIVE_ASSETS_LOADING_ICON_END);
        final zu5 zu5VarZzd = zzdunVar.zzd(jSONObject, "attribution", zzeaf.NATIVE_ASSETS_LOADING_ATTRIBUTION_START);
        zze(zu5VarZzd, zzeaf.NATIVE_ASSETS_LOADING_ATTRIBUTION_END);
        final zu5 zu5VarZzg = zzdunVar.zzg(jSONObject, zzflqVar, zzfltVar, zzbVar, zzcerVar);
        zze(zu5VarZzg, zzeaf.NATIVE_ASSETS_LOADING_VIDEO_END);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpb)).booleanValue() || !jSONObject.has("video")) {
            zu5VarZza = zzheh.zza(new Bundle());
            break;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject.has("flags") && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("flags")) != null) {
            int i2 = 0;
            while (true) {
                if (i2 < jSONArrayOptJSONArray.length()) {
                    JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i2);
                    if (jSONObjectOptJSONObject2 == null || !jSONObjectOptJSONObject2.optString(TJKeyValueStorageKt.KEY).equals("afma_video_player_type")) {
                        i2++;
                    } else {
                        try {
                            if (Integer.parseInt(jSONObjectOptJSONObject2.optString("value")) == 3) {
                                zu5VarZza = this.zzb.zzf(zu5VarZzg);
                                zze(zu5VarZza, zzeaf.NATIVE_ASSETS_LOADING_MEDIA_END);
                                break;
                            }
                        } catch (NumberFormatException unused) {
                        }
                    }
                }
                zu5VarZza = zzheh.zza(new Bundle());
                break;
            }
        }
        zu5VarZza = zzheh.zza(new Bundle());
        break;
        final zu5 zu5VarZza4 = this.zzc.zza(jSONObject, "custom_assets");
        zze(zu5VarZza4, zzeaf.NATIVE_ASSETS_LOADING_CUSTOM_END);
        final zu5 zu5VarZze = this.zzb.zze(jSONObject, zzbVar, zzcerVar);
        zze(zu5VarZze, zzeaf.NATIVE_ASSETS_LOADING_OMID_END);
        ArrayList arrayList = new ArrayList();
        arrayList.add(zu5VarSubmit);
        arrayList.add(zu5VarZzb);
        arrayList.add(zu5VarZzc);
        arrayList.add(zu5VarZza2);
        arrayList.add(zu5VarZza3);
        arrayList.add(zu5VarZzd);
        arrayList.add(zu5VarZzg);
        arrayList.add(zu5VarZza);
        arrayList.add(zu5VarZza4);
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgE)).booleanValue() || zzf(jSONObject)) {
            arrayList.add(zu5VarZze);
        }
        final zu5 zu5Var = zu5VarZza;
        return zzheh.zzn(arrayList).zza(new Callable() { // from class: com.google.android.gms.internal.ads.zzdtw
            @Override // java.util.concurrent.Callable
            public final /* synthetic */ Object call() {
                return this.zza.zzc(zu5VarSubmit, zu5VarZzb, zu5VarZza3, zu5VarZza2, zu5VarZzd, jSONObject, zu5VarZzg, zu5Var, zu5VarZzc, zu5VarZze, zu5VarZza4);
            }
        }, this.zza);
    }

    public final /* synthetic */ zzdre zzb(zzfmb zzfmbVar, zzflq zzflqVar, JSONObject jSONObject) throws zzeqs {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdc)).booleanValue()) {
            k5c.s(zzeaf.NATIVE_ASSETS_LOADING_BASIC_START.zza(), this.zzd);
        }
        zzdre zzdreVar = new zzdre();
        zzdreVar.zza(jSONObject.optInt("template_id", -1));
        zzdreVar.zzl(jSONObject.optString("custom_template_id"));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("omid_settings");
        zzdreVar.zzv(jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optString("omid_partner_name") : null);
        zzfmj zzfmjVar = zzfmbVar.zza.zza;
        if (!zzfmjVar.zzh.contains(Integer.toString(zzdreVar.zzx()))) {
            int iZzx = zzdreVar.zzx();
            throw new zzeqs(1, jl5.j(new StringBuilder(String.valueOf(iZzx).length() + 21), "Invalid template ID: ", iZzx));
        }
        if (zzdreVar.zzx() == 3) {
            if (zzdreVar.zzS() == null) {
                throw new zzeqs(1, "No custom template id for custom template ad response.");
            }
            if (!zzfmjVar.zzi.contains(zzdreVar.zzS())) {
                throw new zzeqs(1, "Unexpected custom template id in the response.");
            }
        }
        zzdreVar.zzi(jSONObject.optDouble(CampaignEx.JSON_KEY_STAR, -1.0d));
        String strOptString = jSONObject.optString("headline", null);
        if (zzflqVar.zzM) {
            com.google.android.gms.ads.internal.zzt.zzc();
            String strZzB = com.google.android.gms.ads.internal.util.zzs.zzB();
            strOptString = ij6.q(new StringBuilder(k5c.d(3, strZzB) + String.valueOf(strOptString).length()), strZzB, " : ", strOptString);
        }
        zzdreVar.zzs("headline", strOptString);
        zzdreVar.zzs(TtmlNode.TAG_BODY, jSONObject.optString(TtmlNode.TAG_BODY, null));
        zzdreVar.zzs("call_to_action", jSONObject.optString("call_to_action", null));
        zzdreVar.zzs("store", jSONObject.optString("store", null));
        zzdreVar.zzs("price", jSONObject.optString("price", null));
        zzdreVar.zzs("advertiser", jSONObject.optString("advertiser", null));
        return zzdreVar;
    }

    public final /* synthetic */ zzdre zzc(zu5 zu5Var, zu5 zu5Var2, zu5 zu5Var3, zu5 zu5Var4, zu5 zu5Var5, JSONObject jSONObject, zu5 zu5Var6, zu5 zu5Var7, zu5 zu5Var8, zu5 zu5Var9, zu5 zu5Var10) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcX)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_NATIVE_ASSETS_LOADING_END.zza(), this.zzd);
        }
        zzdre zzdreVar = (zzdre) zu5Var.get();
        zzdreVar.zzd((List) zu5Var2.get());
        zzdreVar.zzj((zzbng) zu5Var3.get());
        zzdreVar.zzk((zzbng) zu5Var4.get());
        zzdreVar.zzc((zzbmz) zu5Var5.get());
        zzdreVar.zze(zzdun.zzl(jSONObject));
        zzdreVar.zzf(zzdun.zzk(jSONObject));
        zzcly zzclyVar = (zzcly) zu5Var6.get();
        if (zzclyVar != null) {
            zzdreVar.zzm(zzclyVar);
            zzdreVar.zzg(zzclyVar.zzE());
            zzdreVar.zzb(zzclyVar.zzh());
        }
        zzdreVar.zzH().putAll((Bundle) zu5Var7.get());
        zzcly zzclyVar2 = (zzcly) zu5Var8.get();
        if (zzclyVar2 != null) {
            zzdreVar.zzn(zzclyVar2);
            zzdreVar.zzh(zzclyVar2.zzE());
        }
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgE)).booleanValue() || zzf(jSONObject)) {
            zzcly zzclyVar3 = (zzcly) zu5Var9.get();
            if (zzclyVar3 != null) {
                zzdreVar.zzo(zzclyVar3);
            }
        } else {
            zzdreVar.zzp(zu5Var9);
            zzdreVar.zzr(new zzcha());
        }
        for (zzdup zzdupVar : (List) zu5Var10.get()) {
            int i2 = zzdupVar.zza;
            String str = zzdupVar.zzb;
            if (i2 != 1) {
                zzdreVar.zzt(str, zzdupVar.zzd);
            } else {
                zzdreVar.zzs(str, zzdupVar.zzc);
            }
        }
        return zzdreVar;
    }

    public final /* synthetic */ zzear zzd() {
        return this.zzd;
    }
}
