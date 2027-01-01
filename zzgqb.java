package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import defpackage.zu5;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgqb implements zzgpm {
    private final Context zza;
    private final ExecutorService zzb;
    private final zzggz zzc;
    private final String zzd;
    private final String zze;
    private final zzgsw zzf;
    private final zzgqd zzg;
    private final int zzh;

    public zzgqb(Context context, ExecutorService executorService, zzgfx zzgfxVar, zzggz zzggzVar, zzgsw zzgswVar, zzgqd zzgqdVar) {
        this.zza = context;
        this.zzb = executorService;
        this.zzc = zzggzVar;
        this.zzf = zzgswVar;
        this.zzg = zzgqdVar;
        this.zzd = zzgfxVar.zzd();
        this.zzh = zzbew.zzb(zzgfw.zza(zzgfxVar.zzP()));
        this.zze = zzgfxVar.zzk().zzc();
    }

    private static zzgij zze(int i2) {
        zzgii zzgiiVarZzd = zzgij.zzd();
        zzgiiVarZzd.zzd(i2);
        return (zzgij) zzgiiVarZzd.zzbu();
    }

    @Override // com.google.android.gms.internal.ads.zzgpm
    public final zu5 zza() {
        int i2;
        zzbek zzbekVarZza = zzbel.zza();
        byte[] bArrZza = zzavx.zza();
        zzifx zzifxVar = zzifx.zza;
        zzbekVarZza.zza(zzifx.zzt(bArrZza, 0, bArrZza.length));
        zzbekVarZza.zzb(Build.VERSION.SDK_INT);
        zzbekVarZza.zzc(Build.MODEL);
        Context context = this.zza;
        zzbekVarZza.zzd(context.getPackageName());
        try {
            i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            i2 = -1;
        }
        zzggz zzggzVar = this.zzc;
        zzgsw zzgswVar = this.zzf;
        zzbekVarZza.zze(i2);
        zzbekVarZza.zzf(this.zzd);
        zzbekVarZza.zzg(3);
        zzbekVarZza.zzh(this.zzh);
        zzhdy zzhdyVar = (zzhdy) zzheh.zzg((zzhdy) zzheh.zzg((zzhdy) zzheh.zzk(zzhdy.zzw(zzggzVar.zza(Uri.parse(this.zze).buildUpon().appendQueryParameter("aspq", zzggv.zza(((zzbel) zzbekVarZza.zzbu()).zzaN(), true)).build().toString())), new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgqa
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzb((zzggy) obj);
            }
        }, this.zzb), UnknownHostException.class, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgpy
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzc((UnknownHostException) obj);
            }
        }, zzhey.zza()), SocketException.class, new zzgvq() { // from class: com.google.android.gms.internal.ads.zzgpz
            @Override // com.google.android.gms.internal.ads.zzgvq
            public final /* synthetic */ Object apply(Object obj) {
                return this.zza.zzd((SocketException) obj);
            }
        }, zzhey.zza());
        zzgswVar.zze(20002, zzhdyVar);
        return zzhdyVar;
    }

    public final /* synthetic */ zzgij zzb(zzggy zzggyVar) {
        if (zzggyVar.zza() != 200) {
            this.zzf.zzc(20003, new String(zzavx.zza(), StandardCharsets.UTF_8));
            return zze(7);
        }
        try {
            String strZzb = zzggyVar.zzb();
            if (TextUtils.isEmpty(strZzb)) {
                this.zzf.zzb(20004);
                return zze(8);
            }
            zzben zzbenVarZzc = zzben.zzc(zzggv.zzb(strZzb, true), zzigm.zzc());
            if (zzbenVarZzc.zza().zzc() && zzbenVarZzc.zza().zza()) {
                if (!this.zzg.zza(zzbenVarZzc)) {
                    this.zzf.zzb(20006);
                    return zze(12);
                }
                zzgii zzgiiVarZzd = zzgij.zzd();
                zzgik zzgikVarZzh = zzgil.zzh();
                zzgikVarZzh.zzb(zzbenVarZzc.zza().zzb());
                zzgikVarZzh.zzd(zzbenVarZzc.zzb());
                zzgiiVarZzd.zza((zzgil) zzgikVarZzh.zzbu());
                zzgiiVarZzd.zzb(zzbenVarZzc.zza().zzd());
                zzgiiVarZzd.zzd(2);
                return (zzgij) zzgiiVarZzd.zzbu();
            }
            this.zzf.zzb(20004);
            return zze(8);
        } catch (Throwable th) {
            this.zzf.zzd(20005, th);
            return zze(6);
        }
    }

    public final /* synthetic */ zzgij zzc(UnknownHostException unknownHostException) {
        this.zzf.zzb(20007);
        return zze(13);
    }

    public final /* synthetic */ zzgij zzd(SocketException socketException) {
        this.zzf.zzb(20008);
        return zze(13);
    }
}
