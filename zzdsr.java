package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import android.view.View;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.qub;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdsr {
    private final zzdxt zza;
    private final zzdwi zzb;
    private final zzcvv zzc;
    private final zzdrm zzd;

    public zzdsr(zzdxt zzdxtVar, zzdwi zzdwiVar, zzcvv zzcvvVar, zzdrm zzdrmVar) {
        this.zza = zzdxtVar;
        this.zzb = zzdwiVar;
        this.zzc = zzcvvVar;
        this.zzd = zzdrmVar;
    }

    public final View zza() throws zzcmn {
        zzcly zzclyVarZza = this.zza.zza(com.google.android.gms.ads.internal.client.zzr.zzb(), null, null);
        zzclyVarZza.zzE().setVisibility(8);
        zzclyVarZza.zzab("/sendMessageToSdk", new zzbqs() { // from class: com.google.android.gms.internal.ads.zzdsq
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                this.zza.zzb((zzcly) obj, map);
            }
        });
        zzclyVarZza.zzab("/adMuted", new zzbqs() { // from class: com.google.android.gms.internal.ads.zzdsl
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                this.zza.zzc((zzcly) obj, map);
            }
        });
        WeakReference weakReference = new WeakReference(zzclyVarZza);
        zzbqs zzbqsVar = new zzbqs() { // from class: com.google.android.gms.internal.ads.zzdsm
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, final Map map) {
                zzcly zzclyVar = (zzcly) obj;
                zzcnx zzcnxVarZzP = zzclyVar.zzP();
                final zzdsr zzdsrVar = this.zza;
                zzcnxVarZzP.zzG(new zzcnv() { // from class: com.google.android.gms.internal.ads.zzdsp
                    @Override // com.google.android.gms.internal.ads.zzcnv
                    public final /* synthetic */ void zza(boolean z, int i2, String str, String str2) {
                        zzdsrVar.zzf(map, z, i2, str, str2);
                    }
                });
                String str = (String) map.get("overlayHtml");
                String str2 = (String) map.get("baseUrl");
                if (TextUtils.isEmpty(str2)) {
                    zzclyVar.loadData(str, "text/html", C.UTF8_NAME);
                } else {
                    zzclyVar.loadDataWithBaseURL(str2, str, "text/html", C.UTF8_NAME, null);
                }
            }
        };
        zzdwi zzdwiVar = this.zzb;
        zzdwiVar.zzh(weakReference, "/loadHtml", zzbqsVar);
        zzdwiVar.zzh(new WeakReference(zzclyVarZza), "/showOverlay", new zzbqs() { // from class: com.google.android.gms.internal.ads.zzdsn
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                this.zza.zzd((zzcly) obj, map);
            }
        });
        zzdwiVar.zzh(new WeakReference(zzclyVarZza), "/hideOverlay", new zzbqs() { // from class: com.google.android.gms.internal.ads.zzdso
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                this.zza.zze((zzcly) obj, map);
            }
        });
        return zzclyVarZza.zzE();
    }

    public final /* synthetic */ void zzb(zzcly zzclyVar, Map map) {
        this.zzb.zzf("sendMessageToNativeJs", map);
    }

    public final /* synthetic */ void zzc(zzcly zzclyVar, Map map) {
        this.zzd.zzt();
    }

    public final /* synthetic */ void zzd(zzcly zzclyVar, Map map) {
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzh("Showing native ads overlay.");
        zzclyVar.zzE().setVisibility(0);
        this.zzc.zze(true);
    }

    public final /* synthetic */ void zze(zzcly zzclyVar, Map map) {
        int i2 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzh("Hiding native ads overlay.");
        zzclyVar.zzE().setVisibility(8);
        this.zzc.zze(false);
    }

    public final /* synthetic */ void zzf(Map map, boolean z, int i2, String str, String str2) {
        HashMap mapL = qub.l("messageType", "htmlLoaded");
        mapL.put("id", (String) map.get("id"));
        this.zzb.zzf("sendMessageToNativeJs", mapL);
    }
}
