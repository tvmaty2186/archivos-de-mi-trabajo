package com.google.ads.interactivemedia.v3.internal;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import defpackage.lp4;
import defpackage.vb7;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzkv extends zzky {
    private final zzhj zza;
    private final zzhs zzb;

    public zzkv(Context context, Executor executor, zzk zzkVar) {
        zzho zzhoVar = new zzho(context, executor, zzkVar);
        this.zza = zzhoVar;
        this.zzb = new zzhs(zzhoVar);
    }

    @Deprecated
    private final lp4 zzt(lp4 lp4Var, lp4 lp4Var2, boolean z) {
        try {
            Uri uri = (Uri) vb7.G(lp4Var);
            Context context = (Context) vb7.G(lp4Var2);
            zzhs zzhsVar = this.zzb;
            return new vb7(z ? zzhsVar.zze(uri, context) : zzhsVar.zzg(uri, context, null, null));
        } catch (zzht unused) {
            return null;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkz
    public final boolean zzb() {
        return this.zza.zze();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkz
    public final boolean zzc() {
        return this.zza.zzf();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkz
    public final int zzd() {
        zzhj zzhjVar = this.zza;
        if (zzhjVar instanceof zzho) {
            zzhj zzhjVarZza = ((zzho) zzhjVar).zza();
            if (zzhjVarZza instanceof zzhr) {
                return 1;
            }
            if (zzhjVarZza instanceof zzhg) {
                return 2;
            }
        }
        return -1;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkz
    public final String zze(lp4 lp4Var) {
        return this.zza.zzl((Context) vb7.G(lp4Var));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkz
    public final String zzf(lp4 lp4Var, lp4 lp4Var2, lp4 lp4Var3) {
        return this.zza.zzk((Context) vb7.G(lp4Var), (View) vb7.G(lp4Var2), (Activity) vb7.G(lp4Var3));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkz
    public final void zzg(lp4 lp4Var) {
        this.zza.zzj((View) vb7.G(lp4Var));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkz
    public final void zzh(lp4 lp4Var) {
        this.zzb.zzf((MotionEvent) vb7.G(lp4Var));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkz
    public final String zzi(lp4 lp4Var, lp4 lp4Var2, lp4 lp4Var3, lp4 lp4Var4) {
        return this.zza.zzi((Context) vb7.G(lp4Var), (String) vb7.G(lp4Var2), (View) vb7.G(lp4Var3), (Activity) vb7.G(lp4Var4));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkz
    public final String zzj() {
        return "ms";
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkz
    @Deprecated
    public final void zzk(String str, String str2) {
        this.zzb.zza(str, str2);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkz
    @Deprecated
    public final boolean zzl(lp4 lp4Var) {
        return this.zzb.zzb((Uri) vb7.G(lp4Var));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkz
    @Deprecated
    public final boolean zzm(lp4 lp4Var) {
        return this.zzb.zzc((Uri) vb7.G(lp4Var));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkz
    @Deprecated
    public final void zzn(String str) {
        this.zzb.zzd(str);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkz
    @Deprecated
    public final lp4 zzo(lp4 lp4Var, lp4 lp4Var2) {
        return zzt(lp4Var, lp4Var2, true);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkz
    @Deprecated
    public final String zzp(lp4 lp4Var) {
        return zzq(lp4Var, null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkz
    @Deprecated
    public final String zzq(lp4 lp4Var, byte[] bArr) {
        return this.zza.zzm((Context) vb7.G(lp4Var), bArr);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkz
    @Deprecated
    public final String zzr(lp4 lp4Var, String str) {
        return ((zzho) this.zza).zzi((Context) vb7.G(lp4Var), str, null, null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzkz
    @Deprecated
    public final lp4 zzs(lp4 lp4Var, lp4 lp4Var2) {
        return zzt(lp4Var, lp4Var2, false);
    }
}
