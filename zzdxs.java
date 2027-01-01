package com.google.android.gms.internal.ads;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import defpackage.dv9;
import defpackage.k5c;
import defpackage.v10;
import defpackage.zu5;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdxs {
    private final zzdea zza;
    private final zzdmh zzb;
    private final zzdfj zzc;
    private final zzdfw zzd;
    private final zzdgn zze;
    private final zzdjg zzf;
    private final Executor zzg;
    private final zzdmd zzh;
    private final zzcvl zzi;
    private final com.google.android.gms.ads.internal.zzb zzj;
    private final zzcer zzk;
    private final zzbbo zzl;
    private final zzdix zzm;
    private final zzelr zzn;
    private final zzftx zzo;
    private final zzeaw zzp;
    private final zzcuo zzq;
    private final zzdxy zzr;
    private final zzebz zzs;
    private final zzddd zzt;
    private final zzdcx zzu;
    private final zzdct zzv;

    public zzdxs(zzdea zzdeaVar, zzdfj zzdfjVar, zzdfw zzdfwVar, zzdgn zzdgnVar, zzdjg zzdjgVar, Executor executor, zzdmd zzdmdVar, zzcvl zzcvlVar, com.google.android.gms.ads.internal.zzb zzbVar, @Nullable zzcer zzcerVar, zzbbo zzbboVar, zzdix zzdixVar, zzelr zzelrVar, zzftx zzftxVar, zzeaw zzeawVar, zzdmh zzdmhVar, zzcuo zzcuoVar, zzdxy zzdxyVar, zzebz zzebzVar, zzddd zzdddVar, zzdcx zzdcxVar, zzdct zzdctVar) {
        this.zza = zzdeaVar;
        this.zzc = zzdfjVar;
        this.zzd = zzdfwVar;
        this.zze = zzdgnVar;
        this.zzf = zzdjgVar;
        this.zzg = executor;
        this.zzh = zzdmdVar;
        this.zzi = zzcvlVar;
        this.zzj = zzbVar;
        this.zzk = zzcerVar;
        this.zzl = zzbboVar;
        this.zzm = zzdixVar;
        this.zzn = zzelrVar;
        this.zzo = zzftxVar;
        this.zzp = zzeawVar;
        this.zzb = zzdmhVar;
        this.zzq = zzcuoVar;
        this.zzr = zzdxyVar;
        this.zzs = zzebzVar;
        this.zzt = zzdddVar;
        this.zzu = zzdcxVar;
        this.zzv = zzdctVar;
    }

    public static final zu5 zzj(zzcly zzclyVar, String str, String str2, final zzear zzearVar, zzfrt zzfrtVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcY)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_WEBVIEW_LOAD_HTML_START.zza(), zzearVar);
        }
        final zzcha zzchaVar = new zzcha();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkx)).booleanValue()) {
            zzfrj zzfrjVarZzn = zzfrj.zzn(zzclyVar.getContext(), 112);
            zzfrjVarZzn.zza();
            zzfrs.zzd(zzchaVar, zzfrtVar, zzfrjVarZzn);
        }
        zzclyVar.zzP().zzG(new zzcnv() { // from class: com.google.android.gms.internal.ads.zzdxq
            @Override // com.google.android.gms.internal.ads.zzcnv
            public final /* synthetic */ void zza(boolean z, int i2, String str3, String str4) {
                zzcha zzchaVar2 = zzchaVar;
                if (z) {
                    if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcY)).booleanValue()) {
                        k5c.s(zzeaf.RENDERING_WEBVIEW_LOAD_HTML_END.zza(), zzearVar);
                    }
                    zzchaVar2.zzc(null);
                    return;
                }
                int length = String.valueOf(i2).length();
                StringBuilder sb = new StringBuilder(length + 55 + String.valueOf(str3).length() + 15 + String.valueOf(str4).length());
                v10.r(i2, "Ad Web View failed to load. Error code: ", ", Description: ", str3, sb);
                zzchaVar2.zzd(new Exception(dv9.l(sb, ", Failing URL: ", str4)));
            }
        });
        zzclyVar.zzau(str, str2, null);
        return zzchaVar;
    }

    public final /* synthetic */ void zza() {
        this.zza.onAdClicked();
    }

    public final /* synthetic */ void zzb(String str, String str2) {
        this.zzf.zzb(str, str2);
    }

    public final /* synthetic */ void zzc() {
        this.zzc.zzb();
    }

    public final /* synthetic */ boolean zzd(View view, MotionEvent motionEvent) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzlO)).booleanValue() && motionEvent != null && motionEvent.getAction() == 0) {
            this.zzr.zza(motionEvent);
        }
        this.zzj.zza();
        if (view == null) {
            return false;
        }
        view.performClick();
        return false;
    }

    public final /* synthetic */ void zze(View view) {
        this.zzj.zza();
    }

    public final /* synthetic */ void zzf(zzcly zzclyVar, zzcly zzclyVar2, Map map) {
        this.zzi.zzn(zzclyVar);
    }

    public final /* synthetic */ zzdfj zzg() {
        return this.zzc;
    }

    public final /* synthetic */ zzdix zzh() {
        return this.zzm;
    }

    public final void zzi(final zzcly zzclyVar, boolean z, zzbqv zzbqvVar, zzear zzearVar) {
        zzbbj zzbbjVarZzb;
        zzbji zzbjiVar = zzbjr.zzcY;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_CONFIGURE_WEBVIEW_START.zza(), zzearVar);
        }
        zzclyVar.zzP().zzab(new com.google.android.gms.ads.internal.client.zza() { // from class: com.google.android.gms.internal.ads.zzdxr
            @Override // com.google.android.gms.ads.internal.client.zza
            public final /* synthetic */ void onAdClicked() {
                this.zza.zza();
            }
        }, this.zzd, this.zze, new zzbpk() { // from class: com.google.android.gms.internal.ads.zzdxk
            @Override // com.google.android.gms.internal.ads.zzbpk
            public final /* synthetic */ void zzb(String str, String str2) {
                this.zza.zzb(str, str2);
            }
        }, new com.google.android.gms.ads.internal.overlay.zzad() { // from class: com.google.android.gms.internal.ads.zzdxl
            @Override // com.google.android.gms.ads.internal.overlay.zzad
            public final /* synthetic */ void zzl() {
                this.zza.zzc();
            }
        }, z, zzbqvVar, this.zzj, new zzdxj(this), this.zzk, this.zzn, this.zzo, this.zzp, null, this.zzb, null, null, null, this.zzq, this.zzs, this.zzt, this.zzu, this.zzv);
        zzclyVar.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.gms.internal.ads.zzdxm
            @Override // android.view.View.OnTouchListener
            public final /* synthetic */ boolean onTouch(View view, MotionEvent motionEvent) {
                this.zza.zzd(view, motionEvent);
                return false;
            }
        });
        zzclyVar.setOnClickListener(new View.OnClickListener() { // from class: com.google.android.gms.internal.ads.zzdxn
            @Override // android.view.View.OnClickListener
            public final /* synthetic */ void onClick(View view) {
                this.zza.zze(view);
            }
        });
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdH)).booleanValue() && (zzbbjVarZzb = this.zzl.zzb()) != null) {
            zzbbjVarZzb.zzh(zzclyVar.zzE());
        }
        zzdmd zzdmdVar = this.zzh;
        Executor executor = this.zzg;
        zzdmdVar.zzq(zzclyVar, executor);
        zzdmdVar.zzq(new zzbfr() { // from class: com.google.android.gms.internal.ads.zzdxo
            @Override // com.google.android.gms.internal.ads.zzbfr
            public final /* synthetic */ void zzdk(zzbfq zzbfqVar) {
                Rect rect = zzbfqVar.zzd;
                zzclyVar.zzP().zza(rect.left, rect.top, false);
            }
        }, executor);
        zzdmdVar.zza(zzclyVar.zzE());
        zzclyVar.zzab("/trackActiveViewUnit", new zzbqs() { // from class: com.google.android.gms.internal.ads.zzdxp
            @Override // com.google.android.gms.internal.ads.zzbqs
            public final /* synthetic */ void zza(Object obj, Map map) {
                this.zza.zzf(zzclyVar, (zzcly) obj, map);
            }
        });
        this.zzi.zzo(zzclyVar);
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).booleanValue()) {
            k5c.s(zzeaf.RENDERING_CONFIGURE_WEBVIEW_END.zza(), zzearVar);
        }
    }
}
