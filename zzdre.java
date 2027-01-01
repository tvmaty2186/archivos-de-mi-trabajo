package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.View;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.hl9;
import defpackage.lp4;
import defpackage.vb7;
import defpackage.zu5;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdre {
    private int zza;

    @Nullable
    private com.google.android.gms.ads.internal.client.zzea zzb;

    @Nullable
    private zzbmz zzc;

    @Nullable
    private View zzd;

    @Nullable
    private List zze;

    @Nullable
    private com.google.android.gms.ads.internal.client.zzew zzg;

    @Nullable
    private Bundle zzh;

    @Nullable
    private zzcly zzi;

    @Nullable
    private zzcly zzj;

    @Nullable
    private zzcly zzk;

    @Nullable
    private zzemy zzl;

    @Nullable
    private zu5 zzm;

    @Nullable
    private zzcha zzn;

    @Nullable
    private View zzo;

    @Nullable
    private View zzp;

    @Nullable
    private lp4 zzq;
    private double zzr;

    @Nullable
    private zzbng zzs;

    @Nullable
    private zzbng zzt;

    @Nullable
    private String zzu;
    private float zzx;

    @Nullable
    private String zzy;
    private final hl9 zzv = new hl9(0);
    private final hl9 zzw = new hl9(0);
    private List zzf = Collections.EMPTY_LIST;

    @Nullable
    public static zzdre zzaf(zzbwv zzbwvVar) {
        try {
            return zzak(zzam(zzbwvVar.zzn(), zzbwvVar), zzbwvVar.zzo(), (View) zzal(zzbwvVar.zzp()), zzbwvVar.zze(), zzbwvVar.zzf(), zzbwvVar.zzg(), zzbwvVar.zzs(), zzbwvVar.zzi(), (View) zzal(zzbwvVar.zzq()), zzbwvVar.zzr(), zzbwvVar.zzl(), zzbwvVar.zzm(), zzbwvVar.zzk(), zzbwvVar.zzh(), zzbwvVar.zzj(), zzbwvVar.zzz());
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to get native ad assets from unified ad mapper", e);
            return null;
        }
    }

    @Nullable
    public static zzdre zzag(zzbws zzbwsVar) {
        try {
            zzdrd zzdrdVarZzam = zzam(zzbwsVar.zzs(), null);
            zzbmz zzbmzVarZzt = zzbwsVar.zzt();
            View view = (View) zzal(zzbwsVar.zzr());
            String strZze = zzbwsVar.zze();
            List listZzf = zzbwsVar.zzf();
            String strZzg = zzbwsVar.zzg();
            Bundle bundleZzp = zzbwsVar.zzp();
            String strZzi = zzbwsVar.zzi();
            View view2 = (View) zzal(zzbwsVar.zzu());
            lp4 lp4VarZzv = zzbwsVar.zzv();
            String strZzj = zzbwsVar.zzj();
            zzbng zzbngVarZzh = zzbwsVar.zzh();
            zzdre zzdreVar = new zzdre();
            zzdreVar.zza = 1;
            zzdreVar.zzb = zzdrdVarZzam;
            zzdreVar.zzc = zzbmzVarZzt;
            zzdreVar.zzd = view;
            zzdreVar.zzs("headline", strZze);
            zzdreVar.zze = listZzf;
            zzdreVar.zzs(TtmlNode.TAG_BODY, strZzg);
            zzdreVar.zzh = bundleZzp;
            zzdreVar.zzs("call_to_action", strZzi);
            zzdreVar.zzo = view2;
            zzdreVar.zzq = lp4VarZzv;
            zzdreVar.zzs("advertiser", strZzj);
            zzdreVar.zzt = zzbngVarZzh;
            return zzdreVar;
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to get native ad from content ad mapper", e);
            return null;
        }
    }

    @Nullable
    public static zzdre zzah(zzbwr zzbwrVar) {
        try {
            zzdrd zzdrdVarZzam = zzam(zzbwrVar.zzt(), null);
            zzbmz zzbmzVarZzv = zzbwrVar.zzv();
            View view = (View) zzal(zzbwrVar.zzu());
            String strZze = zzbwrVar.zze();
            List listZzf = zzbwrVar.zzf();
            String strZzg = zzbwrVar.zzg();
            Bundle bundleZzr = zzbwrVar.zzr();
            String strZzi = zzbwrVar.zzi();
            View view2 = (View) zzal(zzbwrVar.zzw());
            lp4 lp4VarZzx = zzbwrVar.zzx();
            String strZzk = zzbwrVar.zzk();
            String strZzl = zzbwrVar.zzl();
            double dZzj = zzbwrVar.zzj();
            zzbng zzbngVarZzh = zzbwrVar.zzh();
            try {
                zzdre zzdreVar = new zzdre();
                zzdreVar.zza = 2;
                zzdreVar.zzb = zzdrdVarZzam;
                zzdreVar.zzc = zzbmzVarZzv;
                zzdreVar.zzd = view;
                zzdreVar.zzs("headline", strZze);
                zzdreVar.zze = listZzf;
                zzdreVar.zzs(TtmlNode.TAG_BODY, strZzg);
                zzdreVar.zzh = bundleZzr;
                zzdreVar.zzs("call_to_action", strZzi);
                zzdreVar.zzo = view2;
                zzdreVar.zzq = lp4VarZzx;
                zzdreVar.zzs("store", strZzk);
                zzdreVar.zzs("price", strZzl);
                zzdreVar.zzr = dZzj;
                zzdreVar.zzs = zzbngVarZzh;
                return zzdreVar;
            } catch (RemoteException e) {
                e = e;
                int i2 = com.google.android.gms.ads.internal.util.zze.zza;
                com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to get native ad from app install ad mapper", e);
                return 0;
            }
        } catch (RemoteException e2) {
            e = e2;
        }
    }

    @Nullable
    public static zzdre zzai(zzbwr zzbwrVar) {
        try {
            return zzak(zzam(zzbwrVar.zzt(), null), zzbwrVar.zzv(), (View) zzal(zzbwrVar.zzu()), zzbwrVar.zze(), zzbwrVar.zzf(), zzbwrVar.zzg(), zzbwrVar.zzr(), zzbwrVar.zzi(), (View) zzal(zzbwrVar.zzw()), zzbwrVar.zzx(), zzbwrVar.zzk(), zzbwrVar.zzl(), zzbwrVar.zzj(), zzbwrVar.zzh(), null, 0.0f);
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to get native ad assets from app install ad mapper", e);
            return null;
        }
    }

    @Nullable
    public static zzdre zzaj(zzbws zzbwsVar) {
        try {
            return zzak(zzam(zzbwsVar.zzs(), null), zzbwsVar.zzt(), (View) zzal(zzbwsVar.zzr()), zzbwsVar.zze(), zzbwsVar.zzf(), zzbwsVar.zzg(), zzbwsVar.zzp(), zzbwsVar.zzi(), (View) zzal(zzbwsVar.zzu()), zzbwsVar.zzv(), null, null, -1.0d, zzbwsVar.zzh(), zzbwsVar.zzj(), 0.0f);
        } catch (RemoteException e) {
            int i2 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Failed to get native ad assets from content ad mapper", e);
            return null;
        }
    }

    private static zzdre zzak(@Nullable com.google.android.gms.ads.internal.client.zzea zzeaVar, zzbmz zzbmzVar, @Nullable View view, String str, List list, String str2, Bundle bundle, String str3, @Nullable View view2, lp4 lp4Var, @Nullable String str4, @Nullable String str5, double d, zzbng zzbngVar, @Nullable String str6, float f) {
        zzdre zzdreVar = new zzdre();
        zzdreVar.zza = 6;
        zzdreVar.zzb = zzeaVar;
        zzdreVar.zzc = zzbmzVar;
        zzdreVar.zzd = view;
        zzdreVar.zzs("headline", str);
        zzdreVar.zze = list;
        zzdreVar.zzs(TtmlNode.TAG_BODY, str2);
        zzdreVar.zzh = bundle;
        zzdreVar.zzs("call_to_action", str3);
        zzdreVar.zzo = view2;
        zzdreVar.zzq = lp4Var;
        zzdreVar.zzs("store", str4);
        zzdreVar.zzs("price", str5);
        zzdreVar.zzr = d;
        zzdreVar.zzs = zzbngVar;
        zzdreVar.zzs("advertiser", str6);
        zzdreVar.zzu(f);
        return zzdreVar;
    }

    @Nullable
    private static Object zzal(@Nullable lp4 lp4Var) {
        if (lp4Var == null) {
            return null;
        }
        return vb7.G(lp4Var);
    }

    @Nullable
    private static zzdrd zzam(@Nullable com.google.android.gms.ads.internal.client.zzea zzeaVar, @Nullable zzbwv zzbwvVar) {
        if (zzeaVar == null) {
            return null;
        }
        return new zzdrd(zzeaVar, zzbwvVar);
    }

    @Nullable
    public final synchronized View zzA() {
        return this.zzd;
    }

    @Nullable
    public final synchronized String zzB() {
        return zzw("headline");
    }

    @Nullable
    public final synchronized List zzC() {
        return this.zze;
    }

    @Nullable
    public final zzbng zzD() {
        List list = this.zze;
        if (list == null || list.isEmpty()) {
            return null;
        }
        Object obj = this.zze.get(0);
        if (obj instanceof IBinder) {
            return zzbnf.zzg((IBinder) obj);
        }
        return null;
    }

    public final synchronized List zzE() {
        return this.zzf;
    }

    @Nullable
    public final synchronized com.google.android.gms.ads.internal.client.zzew zzF() {
        return this.zzg;
    }

    @Nullable
    public final synchronized String zzG() {
        return zzw(TtmlNode.TAG_BODY);
    }

    public final synchronized Bundle zzH() {
        try {
            if (this.zzh == null) {
                this.zzh = new Bundle();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.zzh;
    }

    @Nullable
    public final synchronized String zzI() {
        return zzw("call_to_action");
    }

    @Nullable
    public final synchronized View zzJ() {
        return this.zzo;
    }

    @Nullable
    public final synchronized View zzK() {
        return this.zzp;
    }

    @Nullable
    public final synchronized lp4 zzL() {
        return this.zzq;
    }

    @Nullable
    public final synchronized String zzM() {
        return zzw("store");
    }

    @Nullable
    public final synchronized String zzN() {
        return zzw("price");
    }

    public final synchronized double zzO() {
        return this.zzr;
    }

    @Nullable
    public final synchronized zzbng zzP() {
        return this.zzs;
    }

    @Nullable
    public final synchronized String zzQ() {
        return zzw("advertiser");
    }

    @Nullable
    public final synchronized zzbng zzR() {
        return this.zzt;
    }

    @Nullable
    public final synchronized String zzS() {
        return this.zzu;
    }

    @Nullable
    public final synchronized zzcly zzT() {
        return this.zzi;
    }

    @Nullable
    public final synchronized zzcly zzU() {
        return this.zzj;
    }

    public final synchronized boolean zzV() {
        return this.zzj != null;
    }

    @Nullable
    public final synchronized zzcly zzW() {
        return this.zzk;
    }

    @Nullable
    public final synchronized zu5 zzX() {
        return this.zzm;
    }

    @Nullable
    public final synchronized zzcha zzY() {
        return this.zzn;
    }

    @Nullable
    public final synchronized zzemy zzZ() {
        return this.zzl;
    }

    public final synchronized void zza(int i2) {
        this.zza = i2;
    }

    @Nullable
    public final synchronized hl9 zzaa() {
        return this.zzv;
    }

    public final synchronized float zzab() {
        return this.zzx;
    }

    @Nullable
    public final synchronized String zzac() {
        return this.zzy;
    }

    public final synchronized hl9 zzad() {
        return this.zzw;
    }

    public final synchronized void zzae() {
        try {
            zzcly zzclyVar = this.zzi;
            if (zzclyVar != null) {
                zzclyVar.destroy();
                this.zzi = null;
            }
            zzcly zzclyVar2 = this.zzj;
            if (zzclyVar2 != null) {
                zzclyVar2.destroy();
                this.zzj = null;
            }
            zzcly zzclyVar3 = this.zzk;
            if (zzclyVar3 != null) {
                zzclyVar3.destroy();
                this.zzk = null;
            }
            zu5 zu5Var = this.zzm;
            if (zu5Var != null) {
                zu5Var.cancel(false);
                this.zzm = null;
            }
            zzcha zzchaVar = this.zzn;
            if (zzchaVar != null) {
                zzchaVar.cancel(false);
                this.zzn = null;
            }
            this.zzl = null;
            this.zzv.clear();
            this.zzw.clear();
            this.zzb = null;
            this.zzc = null;
            this.zzd = null;
            this.zze = null;
            this.zzh = null;
            this.zzo = null;
            this.zzp = null;
            this.zzq = null;
            this.zzs = null;
            this.zzt = null;
            this.zzu = null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzb(com.google.android.gms.ads.internal.client.zzea zzeaVar) {
        this.zzb = zzeaVar;
    }

    public final synchronized void zzc(zzbmz zzbmzVar) {
        this.zzc = zzbmzVar;
    }

    public final synchronized void zzd(List list) {
        this.zze = list;
    }

    public final synchronized void zze(List list) {
        this.zzf = list;
    }

    public final synchronized void zzf(@Nullable com.google.android.gms.ads.internal.client.zzew zzewVar) {
        this.zzg = zzewVar;
    }

    public final synchronized void zzg(View view) {
        this.zzo = view;
    }

    public final synchronized void zzh(View view) {
        this.zzp = view;
    }

    public final synchronized void zzi(double d) {
        this.zzr = d;
    }

    public final synchronized void zzj(zzbng zzbngVar) {
        this.zzs = zzbngVar;
    }

    public final synchronized void zzk(zzbng zzbngVar) {
        this.zzt = zzbngVar;
    }

    public final synchronized void zzl(String str) {
        this.zzu = str;
    }

    public final synchronized void zzm(zzcly zzclyVar) {
        this.zzi = zzclyVar;
    }

    public final synchronized void zzn(zzcly zzclyVar) {
        this.zzj = zzclyVar;
    }

    public final synchronized void zzo(zzcly zzclyVar) {
        this.zzk = zzclyVar;
    }

    public final synchronized void zzp(zu5 zu5Var) {
        this.zzm = zu5Var;
    }

    public final synchronized void zzq(zzemy zzemyVar) {
        this.zzl = zzemyVar;
    }

    public final synchronized void zzr(zzcha zzchaVar) {
        this.zzn = zzchaVar;
    }

    public final synchronized void zzs(String str, @Nullable String str2) {
        hl9 hl9Var = this.zzw;
        try {
            if (str2 == null) {
                hl9Var.remove(str);
            } else {
                hl9Var.put(str, str2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzt(String str, zzbmr zzbmrVar) {
        hl9 hl9Var = this.zzv;
        try {
            if (zzbmrVar == null) {
                hl9Var.remove(str);
            } else {
                hl9Var.put(str, zzbmrVar);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void zzu(float f) {
        this.zzx = f;
    }

    public final synchronized void zzv(@Nullable String str) {
        this.zzy = str;
    }

    @Nullable
    public final synchronized String zzw(String str) {
        return (String) this.zzw.get(str);
    }

    public final synchronized int zzx() {
        return this.zza;
    }

    @Nullable
    public final synchronized com.google.android.gms.ads.internal.client.zzea zzy() {
        return this.zzb;
    }

    @Nullable
    public final synchronized zzbmz zzz() {
        return this.zzc;
    }
}
