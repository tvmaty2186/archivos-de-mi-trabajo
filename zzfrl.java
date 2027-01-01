package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.IBinder;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfrl implements zzfrj {
    private final Context zza;
    private final int zzp;
    private long zzb = 0;
    private long zzc = -1;
    private boolean zzd = false;
    private int zzq = 2;
    private int zzr = 2;
    private int zze = 0;
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzi = "";
    private zzfry zzj = zzfry.SCAR_REQUEST_TYPE_UNSPECIFIED;
    private String zzk = "";
    private String zzl = "";
    private String zzm = "";
    private boolean zzn = false;
    private boolean zzo = false;

    public zzfrl(Context context, int i2) {
        this.zza = context;
        this.zzp = i2;
    }

    public final /* synthetic */ long zzA() {
        return this.zzb;
    }

    public final /* synthetic */ long zzB() {
        return this.zzc;
    }

    public final /* synthetic */ boolean zzC() {
        return this.zzd;
    }

    public final /* synthetic */ int zzD() {
        return this.zze;
    }

    public final /* synthetic */ String zzE() {
        return this.zzf;
    }

    public final /* synthetic */ String zzF() {
        return this.zzg;
    }

    public final /* synthetic */ String zzG() {
        return this.zzh;
    }

    public final /* synthetic */ String zzH() {
        return this.zzi;
    }

    public final /* synthetic */ zzfry zzI() {
        return this.zzj;
    }

    public final /* synthetic */ String zzJ() {
        return this.zzk;
    }

    public final /* synthetic */ String zzK() {
        return this.zzl;
    }

    public final /* synthetic */ String zzL() {
        return this.zzm;
    }

    public final synchronized zzfrl zzM(int i2) {
        this.zzq = i2;
        return this;
    }

    public final /* synthetic */ int zzN() {
        return this.zzp;
    }

    public final /* synthetic */ int zzO() {
        return this.zzq;
    }

    public final /* synthetic */ int zzP() {
        return this.zzr;
    }

    @Override // com.google.android.gms.internal.ads.zzfrj
    public final /* bridge */ /* synthetic */ zzfrj zza() {
        zzq();
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfrj
    public final synchronized boolean zzb() {
        return this.zzo;
    }

    @Override // com.google.android.gms.internal.ads.zzfrj
    public final /* bridge */ /* synthetic */ zzfrj zzc() {
        zzr();
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfrj
    public final /* bridge */ /* synthetic */ zzfrj zzd(boolean z) {
        zzs(z);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfrj
    public final /* bridge */ /* synthetic */ zzfrj zze(String str) {
        zzt(str);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfrj
    public final /* bridge */ /* synthetic */ zzfrj zzf(zzfry zzfryVar) {
        zzu(zzfryVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfrj
    public final /* bridge */ /* synthetic */ zzfrj zzg(zzfma zzfmaVar) {
        zzv(zzfmaVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfrj
    public final /* bridge */ /* synthetic */ zzfrj zzh(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzw(zzeVar);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfrj
    public final /* bridge */ /* synthetic */ zzfrj zzi(String str) {
        zzx(str);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfrj
    public final /* bridge */ /* synthetic */ zzfrj zzj(Throwable th) {
        zzy(th);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfrj
    public final /* bridge */ /* synthetic */ zzfrj zzk(String str) {
        zzz(str);
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzfrj
    public final boolean zzl() {
        return !TextUtils.isEmpty(this.zzh);
    }

    @Override // com.google.android.gms.internal.ads.zzfrj
    @Nullable
    public final synchronized zzfrm zzm() {
        try {
            if (this.zzn) {
                return null;
            }
            this.zzn = true;
            if (!this.zzo) {
                zzq();
            }
            if (this.zzc < 0) {
                zzr();
            }
            return new zzfrm(this, null);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfrj
    public final /* bridge */ /* synthetic */ zzfrj zzp(int i2) {
        zzM(i2);
        return this;
    }

    public final synchronized zzfrl zzq() {
        Configuration configuration;
        com.google.android.gms.ads.internal.util.zzz zzzVarZzf = com.google.android.gms.ads.internal.zzt.zzf();
        Context context = this.zza;
        this.zze = zzzVarZzf.zzk(context);
        Resources resources = context.getResources();
        int i2 = 2;
        if (resources != null && (configuration = resources.getConfiguration()) != null) {
            i2 = configuration.orientation == 2 ? 4 : 3;
        }
        this.zzr = i2;
        this.zzb = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime();
        this.zzo = true;
        return this;
    }

    public final synchronized zzfrl zzr() {
        this.zzc = com.google.android.gms.ads.internal.zzt.zzk().elapsedRealtime();
        return this;
    }

    public final synchronized zzfrl zzs(boolean z) {
        this.zzd = z;
        return this;
    }

    public final synchronized zzfrl zzt(String str) {
        this.zzi = str;
        return this;
    }

    public final synchronized zzfrl zzu(zzfry zzfryVar) {
        this.zzj = zzfryVar;
        return this;
    }

    public final synchronized zzfrl zzv(zzfma zzfmaVar) {
        try {
            String str = zzfmaVar.zzb.zzb;
            if (!TextUtils.isEmpty(str)) {
                this.zzf = str;
            }
            Iterator it = zzfmaVar.zza.iterator();
            while (it.hasNext()) {
                String str2 = ((zzflq) it.next()).zzab;
                if (!TextUtils.isEmpty(str2)) {
                    this.zzg = str2;
                    break;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public final synchronized zzfrl zzw(com.google.android.gms.ads.internal.client.zze zzeVar) {
        try {
            IBinder iBinder = zzeVar.zze;
            if (iBinder != null) {
                zzddv zzddvVar = (zzddv) iBinder;
                String strZzd = zzddvVar.zzd();
                if (!TextUtils.isEmpty(strZzd)) {
                    this.zzf = strZzd;
                }
                String strZzf = zzddvVar.zzf();
                if (!TextUtils.isEmpty(strZzf)) {
                    this.zzg = strZzf;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    public final synchronized zzfrl zzx(String str) {
        this.zzh = str;
        return this;
    }

    public final synchronized zzfrl zzy(Throwable th) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkq)).booleanValue()) {
            this.zzl = zzcbc.zzf(th);
            this.zzk = (String) zzgwo.zza(zzgvn.zzd('\n')).zzf(zzcbc.zze(th)).iterator().next();
        }
        return this;
    }

    public final synchronized zzfrl zzz(String str) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzkq)).booleanValue()) {
            this.zzm = str;
        }
        return this;
    }
}
