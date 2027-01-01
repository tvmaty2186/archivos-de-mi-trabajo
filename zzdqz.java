package com.google.android.gms.internal.ads;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import defpackage.ij6;
import defpackage.lp4;
import defpackage.uy;
import defpackage.v10;
import defpackage.vb7;
import defpackage.zu5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdqz extends zzcyy {
    public static final zzgzb zzc = zzgzb.zzn("3010", "3008", "1005", "1009", "2011", "2007");
    private final List zzA;
    private final Executor zzd;
    private final zzdre zze;
    private final zzdrm zzf;
    private final zzdsd zzg;
    private final zzdrj zzh;
    private final zzdro zzi;
    private final zzioz zzj;
    private final zzioz zzk;
    private final zzioz zzl;
    private final zzioz zzm;
    private final zzioz zzn;

    @Nullable
    private zzdtb zzo;
    private boolean zzp;
    private boolean zzq;
    private boolean zzr;
    private boolean zzs;
    private final zzcfa zzt;
    private final zzbbo zzu;
    private final VersionInfoParcel zzv;
    private final Context zzw;
    private final zzdrb zzx;
    private final zzeuq zzy;
    private final Map zzz;

    public zzdqz(zzcyx zzcyxVar, Executor executor, zzdre zzdreVar, zzdrm zzdrmVar, zzdsd zzdsdVar, zzdrj zzdrjVar, zzdro zzdroVar, zzioz zziozVar, zzioz zziozVar2, zzioz zziozVar3, zzioz zziozVar4, zzioz zziozVar5, zzcfa zzcfaVar, zzbbo zzbboVar, VersionInfoParcel versionInfoParcel, Context context, zzdrb zzdrbVar, zzeuq zzeuqVar, zzbfu zzbfuVar) {
        super(zzcyxVar);
        this.zzd = executor;
        this.zze = zzdreVar;
        this.zzf = zzdrmVar;
        this.zzg = zzdsdVar;
        this.zzh = zzdrjVar;
        this.zzi = zzdroVar;
        this.zzj = zziozVar;
        this.zzk = zziozVar2;
        this.zzl = zziozVar3;
        this.zzm = zziozVar4;
        this.zzn = zziozVar5;
        this.zzt = zzcfaVar;
        this.zzu = zzbboVar;
        this.zzv = versionInfoParcel;
        this.zzw = context;
        this.zzx = zzdrbVar;
        this.zzy = zzeuqVar;
        this.zzz = new HashMap();
        this.zzA = new ArrayList();
    }

    public static boolean zzI(View view) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzmr)).booleanValue()) {
            return view.isShown() && view.getGlobalVisibleRect(new Rect(), new Point());
        }
        com.google.android.gms.ads.internal.zzt.zzc();
        long jZzy = com.google.android.gms.ads.internal.util.zzs.zzy(view);
        if (view.isShown() && view.getGlobalVisibleRect(new Rect(), new Point())) {
            if (jZzy >= ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzms)).intValue()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzac, reason: merged with bridge method [inline-methods] */
    public final synchronized void zzU(zzdtb zzdtbVar) {
        Iterator<String> itKeys;
        View view;
        zzbbj zzbbjVarZzb;
        try {
            if (!this.zzp) {
                this.zzo = zzdtbVar;
                this.zzg.zza(zzdtbVar);
                this.zzf.zza(zzdtbVar.zzdG(), zzdtbVar.zzi(), zzdtbVar.zzj(), zzdtbVar, zzdtbVar);
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdH)).booleanValue() && (zzbbjVarZzb = this.zzu.zzb()) != null) {
                    zzbbjVarZzb.zzh(zzdtbVar.zzdG());
                }
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcD)).booleanValue()) {
                    zzflq zzflqVar = this.zzb;
                    if (zzflqVar.zzak && (itKeys = zzflqVar.zzaj.keys()) != null) {
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            zzdtb zzdtbVar2 = this.zzo;
                            WeakReference weakReference = zzdtbVar2 == null ? null : (WeakReference) zzdtbVar2.zzh().get(next);
                            this.zzz.put(next, Boolean.FALSE);
                            if (weakReference != null && (view = (View) weakReference.get()) != null) {
                                zzbft zzbftVar = new zzbft(this.zzw, view);
                                this.zzA.add(zzbftVar);
                                zzbftVar.zza(new zzdqo(this, next));
                            }
                        }
                    }
                }
                if (zzdtbVar.zzf() != null) {
                    zzdtbVar.zzf().zza(this.zzt);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzad, reason: merged with bridge method [inline-methods] */
    public final void zzV(zzdtb zzdtbVar) {
        this.zzf.zzb(zzdtbVar.zzdG(), zzdtbVar.zzh());
        if (zzdtbVar.zzdB() != null) {
            zzdtbVar.zzdB().setClickable(false);
            zzdtbVar.zzdB().removeAllViews();
        }
        if (zzdtbVar.zzf() != null) {
            zzdtbVar.zzf().zzb(this.zzt);
        }
        this.zzo = null;
    }

    private final synchronized void zzae(View view, Map map, Map map2) {
        this.zzg.zzc(this.zzo);
        this.zzf.zzw(view, map, map2, zzah());
        this.zzq = true;
    }

    private final synchronized void zzaf(View view, Map map, Map map2) {
        View viewZzag;
        if (!this.zzr && (viewZzag = zzag(map)) != null) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpG)).booleanValue()) {
                Rect rect = new Rect();
                if (viewZzag.getGlobalVisibleRect(rect, new Point()) && viewZzag.getHeight() == rect.height() && viewZzag.getWidth() == rect.width()) {
                    this.zzf.zzx(view, map, map2, zzah());
                    this.zzr = true;
                }
            } else if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzpH)).booleanValue()) {
                zzbji zzbjiVar = zzbjr.zzpI;
                if (((Float) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).floatValue() > 0.0d) {
                    double dFloatValue = ((Float) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjiVar)).floatValue();
                    Rect rect2 = new Rect();
                    if (viewZzag.getGlobalVisibleRect(rect2, new Point())) {
                        if (rect2.height() * rect2.width() >= ((double) (viewZzag.getHeight() * viewZzag.getWidth())) * (dFloatValue / 100.0d)) {
                            this.zzf.zzx(view, map, map2, zzah());
                            this.zzr = true;
                        }
                    }
                }
            } else if (zzI(viewZzag)) {
                this.zzf.zzx(view, map, map2, zzah());
                this.zzr = true;
            }
        }
    }

    @Nullable
    private final synchronized View zzag(Map map) {
        if (map != null) {
            zzgzb zzgzbVar = zzc;
            int size = zzgzbVar.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                WeakReference weakReference = (WeakReference) map.get((String) zzgzbVar.get(i2));
                i2++;
                if (weakReference != null) {
                    return (View) weakReference.get();
                }
            }
        }
        return null;
    }

    @Nullable
    private final synchronized ImageView.ScaleType zzah() {
        zzdtb zzdtbVar = this.zzo;
        if (zzdtbVar == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd("Ad should be associated with an ad view before calling getMediaviewScaleType()");
            return null;
        }
        lp4 lp4VarZzm = zzdtbVar.zzm();
        if (lp4VarZzm != null) {
            return (ImageView.ScaleType) vb7.G(lp4VarZzm);
        }
        return zzdsd.zza;
    }

    private final void zzai(String str, boolean z) {
        if (!((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgE)).booleanValue()) {
            zzL("Google", true);
            return;
        }
        zu5 zu5VarZzX = this.zze.zzX();
        if (zu5VarZzX == null) {
            return;
        }
        zzheh.zzs(zu5VarZzX, new zzdqp(this, "Google", true), this.zzd);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzaj, reason: merged with bridge method [inline-methods] */
    public final void zzY(View view, @Nullable zzemy zzemyVar) {
        zzcly zzclyVarZzW = this.zze.zzW();
        if (!this.zzh.zzd() || zzemyVar == null || zzclyVarZzW == null || view == null) {
            return;
        }
        com.google.android.gms.ads.internal.zzt.zzu().zzg(zzemyVar.zza(), view);
    }

    public final synchronized void zzA(@Nullable com.google.android.gms.ads.internal.client.zzdg zzdgVar) {
        this.zzf.zzr(zzdgVar);
    }

    public final synchronized void zzB(com.google.android.gms.ads.internal.client.zzdc zzdcVar) {
        this.zzf.zzs(zzdcVar);
    }

    public final synchronized void zzC() {
        this.zzf.zzg();
    }

    public final synchronized void zzD() {
        zzdtb zzdtbVar = this.zzo;
        if (zzdtbVar == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd("Ad should be associated with an ad view before calling recordCustomClickGesture()");
        } else {
            final boolean z = zzdtbVar instanceof zzdrx;
            this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqu
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzW(z);
                }
            });
        }
    }

    public final synchronized void zzE(@Nullable final View view, final int i2) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zznt)).booleanValue()) {
            zzdtb zzdtbVar = this.zzo;
            if (zzdtbVar == null) {
                int i3 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzd("Ad should be associated with an ad view before calling performClickForCustomGesture()");
            } else {
                final boolean z = zzdtbVar instanceof zzdrx;
                this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqv
                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.zza.zzX(view, z, i2);
                    }
                });
            }
        }
    }

    public final synchronized boolean zzF() {
        return this.zzf.zzh();
    }

    public final synchronized int zzG() {
        return this.zzf.zzu();
    }

    public final synchronized boolean zzH() {
        return this.zzf.zzv();
    }

    public final boolean zzJ() {
        return this.zzh.zzc();
    }

    public final String zzK() {
        return this.zzh.zzf();
    }

    @Nullable
    public final zzemy zzL(String str, boolean z) {
        boolean z2;
        boolean z3;
        String str2;
        zzemu zzemuVar;
        zzemv zzemvVar;
        String str3;
        zzdrj zzdrjVar = this.zzh;
        if (zzdrjVar.zzd() && !TextUtils.isEmpty(str)) {
            zzdre zzdreVar = this.zze;
            zzcly zzclyVarZzW = zzdreVar.zzW();
            zzcly zzclyVarZzT = zzdreVar.zzT();
            if (zzclyVarZzW == null && zzclyVarZzT == null) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Omid display and video webview are null. Skipping initialization.");
                return null;
            }
            zzdrjVar.zzg();
            int iZzc = zzdrjVar.zzg().zzc();
            int i3 = iZzc - 1;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (iZzc != 1) {
                        str3 = iZzc != 2 ? "UNKNOWN" : "DISPLAY";
                    } else {
                        str3 = "VIDEO";
                    }
                    String strQ = ij6.q(new StringBuilder(str3.length() + 49), "Unknown omid media type: ", str3, ". Not initializing Omid.");
                    int i4 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi(strQ);
                    return null;
                }
                if (zzclyVarZzW == null) {
                    int i5 = com.google.android.gms.ads.internal.util.zze.zza;
                    com.google.android.gms.ads.internal.util.client.zzo.zzi("Omid media type was display but there was no display webview.");
                    return null;
                }
                z3 = false;
                z2 = true;
            } else if (zzclyVarZzT != null) {
                z2 = false;
                z3 = true;
            } else {
                int i6 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Omid media type was video but there was no video webview.");
            }
            if (z2) {
                str2 = null;
            } else if (z3) {
                str2 = "javascript";
                zzclyVarZzW = zzclyVarZzT;
            } else {
                zzclyVarZzW = null;
                str2 = null;
            }
            if (zzclyVarZzW == null) {
                int i7 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Webview is null in InternalNativeAd");
                return null;
            }
            if (!com.google.android.gms.ads.internal.zzt.zzu().zza(this.zzw)) {
                int i8 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Failed to initialize omid in InternalNativeAd");
                return null;
            }
            VersionInfoParcel versionInfoParcel = this.zzv;
            int i9 = versionInfoParcel.buddyApkVersion;
            int i10 = versionInfoParcel.clientJarVersion;
            String strD = v10.d(i9, i10, ".", new StringBuilder(v10.a(i9, 1) + String.valueOf(i10).length()));
            if (z3) {
                zzemuVar = zzemu.VIDEO;
                zzemvVar = zzemv.DEFINED_BY_JAVASCRIPT;
            } else {
                zzemuVar = zzemu.NATIVE_DISPLAY;
                zzemvVar = zzdreVar.zzx() == 3 ? zzemv.UNSPECIFIED : zzemv.ONE_PIXEL;
            }
            zzemy zzemyVarZzc = com.google.android.gms.ads.internal.zzt.zzu().zzc(strD, zzclyVarZzW.zzD(), "", "javascript", str2, str, zzemvVar, zzemuVar, this.zzb.zzal);
            if (zzemyVarZzc == null) {
                int i11 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzi("Failed to create omid session in InternalNativeAd");
                return null;
            }
            zzdreVar.zzq(zzemyVarZzc);
            zzclyVarZzW.zzak(zzemyVarZzc);
            if (z3) {
                zzfwg zzfwgVarZza = zzemyVarZzc.zza();
                if (zzclyVarZzT != null) {
                    com.google.android.gms.ads.internal.zzt.zzu().zzg(zzfwgVarZza, zzclyVarZzT.zzE());
                }
                this.zzs = true;
            }
            if (z) {
                com.google.android.gms.ads.internal.zzt.zzu().zzd(zzemyVarZzc.zza());
                zzclyVarZzW.zze("onSdkLoaded", new uy(0));
            }
            return zzemyVarZzc;
        }
        return null;
    }

    public final boolean zzM() {
        return this.zzh.zzd();
    }

    public final void zzN(View view) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzgE)).booleanValue()) {
            zzdre zzdreVar = this.zze;
            if (zzdreVar.zzx() != 3) {
                zzcha zzchaVarZzY = zzdreVar.zzY();
                if (zzchaVarZzY == null) {
                    return;
                }
                zzheh.zzs(zzchaVarZzY, new zzdqq(this, view), this.zzd);
                return;
            }
        }
        zzY(view, this.zze.zzZ());
    }

    public final void zzO(View view) {
        zzemy zzemyVarZzZ = this.zze.zzZ();
        if (!this.zzh.zzd() || zzemyVarZzZ == null || view == null) {
            return;
        }
        com.google.android.gms.ads.internal.zzt.zzu().zzf(zzemyVarZzZ.zza(), view);
    }

    public final zzdrb zzP() {
        return this.zzx;
    }

    public final synchronized void zzQ(com.google.android.gms.ads.internal.client.zzdq zzdqVar) {
        this.zzy.zza(zzdqVar);
    }

    public final void zzR(Bundle bundle) {
        final zzcly zzclyVarZzT = this.zze.zzT();
        if (zzclyVarZzT == null) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzf("Video webview is null");
            return;
        }
        try {
            final JSONObject jSONObject = new JSONObject();
            for (String str : bundle.keySet()) {
                jSONObject.put(str, bundle.get(str));
            }
            this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqw
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzgzb zzgzbVar = zzdqz.zzc;
                    zzclyVarZzT.zzd("onVideoEvent", jSONObject);
                }
            });
        } catch (JSONException e) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Error reading event signals", e);
        }
    }

    public final /* synthetic */ void zzS() {
        try {
            zzdre zzdreVar = this.zze;
            int iZzx = zzdreVar.zzx();
            if (iZzx == 1) {
                zzboe zzboeVarZza = this.zzi.zza();
                if (zzboeVarZza != null) {
                    zzai("Google", true);
                    zzboeVarZza.zze((zzbnu) this.zzj.zzb());
                    return;
                }
                return;
            }
            if (iZzx == 2) {
                zzbob zzbobVarZzb = this.zzi.zzb();
                if (zzbobVarZzb != null) {
                    zzai("Google", true);
                    zzbobVarZzb.zze((zzbns) this.zzk.zzb());
                    return;
                }
                return;
            }
            if (iZzx == 3) {
                zzbok zzbokVarZzf = this.zzi.zzf(zzdreVar.zzS());
                if (zzbokVarZzf != null) {
                    if (zzdreVar.zzT() != null) {
                        zzL("Google", true);
                    }
                    zzbokVarZzf.zze((zzbnx) this.zzn.zzb());
                    return;
                }
                return;
            }
            if (iZzx == 6) {
                zzbor zzborVarZzc = this.zzi.zzc();
                if (zzborVarZzc != null) {
                    zzai("Google", true);
                    zzborVarZzc.zze((zzbox) this.zzl.zzb());
                    return;
                }
                return;
            }
            if (iZzx != 7) {
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzf("Wrong native template id!");
            } else {
                zzbto zzbtoVarZze = this.zzi.zze();
                if (zzbtoVarZze != null) {
                    zzbtoVarZze.zze((zzbti) this.zzm.zzb());
                }
            }
        } catch (RemoteException e) {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("RemoteException when notifyAdLoad is called", e);
        }
    }

    public final /* synthetic */ void zzT() {
        this.zzf.zzA();
        this.zze.zzae();
    }

    public final /* synthetic */ void zzW(boolean z) {
        zzdtb zzdtbVar = this.zzo;
        if (zzdtbVar != null) {
            this.zzf.zzf(null, zzdtbVar.zzdG(), this.zzo.zzh(), this.zzo.zzi(), z, zzah(), 0);
        } else {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd("Ad should be associated with an ad view before calling recordCustomClickGesture()");
        }
    }

    public final /* synthetic */ void zzX(View view, boolean z, int i2) {
        zzdtb zzdtbVar = this.zzo;
        if (zzdtbVar != null) {
            this.zzf.zzf(view, zzdtbVar.zzdG(), this.zzo.zzh(), this.zzo.zzi(), z, zzah(), i2);
        } else {
            int i3 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzd("Ad should be associated with an ad view before calling performClickForCustomGesture()");
        }
    }

    public final /* synthetic */ zzdre zzZ() {
        return this.zze;
    }

    public final synchronized void zza(String str) {
        this.zzf.zzd(str);
    }

    public final /* synthetic */ zzdtb zzaa() {
        return this.zzo;
    }

    public final /* synthetic */ Map zzab() {
        return this.zzz;
    }

    public final synchronized void zzb() {
        if (this.zzq) {
            return;
        }
        this.zzf.zzn();
    }

    public final synchronized void zzc(Bundle bundle) {
        this.zzf.zze(bundle);
    }

    @Override // com.google.android.gms.internal.ads.zzcyy
    public final synchronized void zzd() {
        this.zzp = true;
        this.zzd.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqr
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzT();
            }
        });
        super.zzd();
    }

    public final synchronized boolean zze(Bundle bundle) {
        if (this.zzq) {
            return true;
        }
        boolean zZzz = this.zzf.zzz(bundle);
        this.zzq = zZzz;
        return zZzz;
    }

    public final synchronized void zzf(Bundle bundle) {
        this.zzf.zzk(bundle);
    }

    public final synchronized void zzg(final zzdtb zzdtbVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcB)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqs
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzU(zzdtbVar);
                }
            });
        } else {
            zzU(zzdtbVar);
        }
    }

    public final synchronized void zzh(final zzdtb zzdtbVar) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcB)).booleanValue()) {
            com.google.android.gms.ads.internal.util.zzs.zza.post(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqt
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.zza.zzV(zzdtbVar);
                }
            });
        } else {
            zzV(zzdtbVar);
        }
    }

    public final synchronized void zzi(View view, View view2, Map map, Map map2, boolean z) {
        zzcly zzclyVarZzT;
        this.zzg.zzb(this.zzo);
        this.zzf.zzc(view, view2, map, map2, z, zzah());
        if (this.zzs) {
            zzdre zzdreVar = this.zze;
            if (zzdreVar.zzT() != null && (zzclyVarZzT = zzdreVar.zzT()) != null) {
                zzclyVarZzT.zze("onSdkAdUserInteractionClick", new uy(0));
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcyy
    public final void zzj() {
        Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqx
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.zza.zzS();
            }
        };
        Executor executor = this.zzd;
        executor.execute(runnable);
        if (this.zze.zzx() != 7) {
            final zzdrm zzdrmVar = this.zzf;
            Objects.requireNonNull(zzdrmVar);
            executor.execute(new Runnable() { // from class: com.google.android.gms.internal.ads.zzdqy
                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    zzdrmVar.zzy();
                }
            });
        }
        super.zzj();
    }

    public final synchronized void zzk(View view, MotionEvent motionEvent, View view2) {
        this.zzf.zzj(view, motionEvent, view2);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004a A[Catch: all -> 0x000a, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x000d, B:12:0x001f, B:14:0x0025, B:15:0x002f, B:17:0x0035, B:21:0x004a, B:24:0x005e, B:25:0x0066, B:27:0x006c, B:29:0x0080, B:31:0x0086, B:36:0x008d), top: B:41:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x006c A[Catch: all -> 0x000a, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x000d, B:12:0x001f, B:14:0x0025, B:15:0x002f, B:17:0x0035, B:21:0x004a, B:24:0x005e, B:25:0x0066, B:27:0x006c, B:29:0x0080, B:31:0x0086, B:36:0x008d), top: B:41:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x008d A[Catch: all -> 0x000a, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:10:0x000d, B:12:0x001f, B:14:0x0025, B:15:0x002f, B:17:0x0035, B:21:0x004a, B:24:0x005e, B:25:0x0066, B:27:0x006c, B:29:0x0080, B:31:0x0086, B:36:0x008d), top: B:41:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x008b A[EDGE_INSN: B:45:0x008b->B:34:0x008b BREAK  A[LOOP:1: B:25:0x0066->B:48:0x0066], SYNTHETIC] */
    public final synchronized void zzu(View view, Map map, Map map2, boolean z) {
        Iterator it;
        View view2;
        if (this.zzq) {
            zzaf(view, map, map2);
            return;
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzcD)).booleanValue() && this.zzb.zzak) {
            Map map3 = this.zzz;
            Iterator it2 = map3.keySet().iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                } else if (!((Boolean) map3.get((String) it2.next())).booleanValue()) {
                }
            }
            if (z) {
                if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfb)).booleanValue()) {
                    it = map.entrySet().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            break;
                            break;
                        } else {
                            view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                            if (view2 == null) {
                            }
                        }
                    }
                }
            } else {
                zzae(view, map, map2);
                zzaf(view, map, map2);
            }
        } else {
            if (z) {
                zzae(view, map, map2);
                zzaf(view, map, map2);
            }
            if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfb)).booleanValue() && map != null) {
                it = map.entrySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        break;
                    }
                    view2 = (View) ((WeakReference) ((Map.Entry) it.next()).getValue()).get();
                    if (view2 == null && zzI(view2)) {
                        zzae(view, map, map2);
                        return;
                    }
                }
            }
        }
    }

    public final synchronized JSONObject zzv(View view, Map map, Map map2) {
        return this.zzf.zzl(view, map, map2, zzah());
    }

    public final synchronized JSONObject zzw(View view, Map map, Map map2) {
        return this.zzf.zzm(view, map, map2, zzah());
    }

    public final synchronized void zzx(View view) {
        this.zzf.zzo(view);
    }

    public final synchronized void zzy(zzbou zzbouVar) {
        this.zzf.zzp(zzbouVar);
    }

    public final synchronized void zzz() {
        this.zzf.zzq();
    }
}
