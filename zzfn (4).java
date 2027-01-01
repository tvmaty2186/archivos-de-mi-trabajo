package com.google.android.gms.internal.pal;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import defpackage.lp4;
import defpackage.vb7;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfn extends zzfq {
    private final zzcq zza;
    private final zzcs zzb;
    private final zzcv zzc;
    private boolean zzd = false;

    @Deprecated
    public zzfn(String str, Context context, boolean z) {
        zzcu zzcuVarZzl = zzcu.zzl("h.3.2.2/n.android.3.2.2", context, false);
        this.zza = zzcuVarZzl;
        this.zzc = new zzcv(zzcuVarZzl);
        this.zzb = zzcs.zzl(context);
    }

    @Deprecated
    private final lp4 zzs(lp4 lp4Var, lp4 lp4Var2, boolean z) {
        try {
            Uri uri = (Uri) vb7.G(lp4Var);
            Context context = (Context) vb7.G(lp4Var2);
            zzcv zzcvVar = this.zzc;
            return new vb7(z ? zzcvVar.zzb(uri, context) : zzcvVar.zza(uri, context, null, null));
        } catch (zzcw unused) {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final int zzb() {
        return this.zza instanceof zzcu ? 1 : -1;
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    @Deprecated
    public final lp4 zzc(lp4 lp4Var, lp4 lp4Var2) {
        return zzs(lp4Var, lp4Var2, false);
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    @Deprecated
    public final lp4 zzd(lp4 lp4Var, lp4 lp4Var2) {
        return zzs(lp4Var, lp4Var2, true);
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    @Deprecated
    public final String zze(lp4 lp4Var, String str) {
        return ((zzcr) this.zza).zza((Context) vb7.G(lp4Var), str, null, null);
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    @Deprecated
    public final String zzf(lp4 lp4Var) {
        return zzg(lp4Var, null);
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    @Deprecated
    public final String zzg(lp4 lp4Var, byte[] bArr) {
        Context context = (Context) vb7.G(lp4Var);
        String strZzc = this.zza.zzc(context, bArr);
        zzcs zzcsVar = this.zzb;
        if (zzcsVar == null || !this.zzd) {
            return strZzc;
        }
        String strZzm = this.zzb.zzm(strZzc, zzcsVar.zzc(context, bArr));
        this.zzd = false;
        return strZzm;
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final String zzh(lp4 lp4Var, lp4 lp4Var2, lp4 lp4Var3, lp4 lp4Var4) {
        return this.zza.zza((Context) vb7.G(lp4Var), (String) vb7.G(lp4Var2), (View) vb7.G(lp4Var3), (Activity) vb7.G(lp4Var4));
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final String zzi(lp4 lp4Var) {
        return this.zza.zzb((Context) vb7.G(lp4Var));
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final String zzj() {
        return "ms";
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final String zzk(lp4 lp4Var, lp4 lp4Var2, lp4 lp4Var3) {
        return this.zza.zzd((Context) vb7.G(lp4Var), (View) vb7.G(lp4Var2), (Activity) vb7.G(lp4Var3));
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final void zzl(lp4 lp4Var) {
        this.zzc.zzc((MotionEvent) vb7.G(lp4Var));
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    public final void zzm(lp4 lp4Var) {
        this.zza.zzf((View) vb7.G(lp4Var));
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    @Deprecated
    public final void zzn(String str, String str2) {
        this.zzc.zzd(str, str2);
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    @Deprecated
    public final void zzo(String str) {
        this.zzc.zze(str);
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    @Deprecated
    public final boolean zzp(lp4 lp4Var) {
        return this.zzc.zzg((Uri) vb7.G(lp4Var));
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    @Deprecated
    public final boolean zzq(lp4 lp4Var) {
        return this.zzc.zzf((Uri) vb7.G(lp4Var));
    }

    @Override // com.google.android.gms.internal.pal.zzfr
    @Deprecated
    public final boolean zzr(String str, boolean z) {
        if (this.zzb == null) {
            return false;
        }
        this.zzb.zzp(new AdvertisingIdClient.Info(str, z));
        this.zzd = true;
        return true;
    }
}
