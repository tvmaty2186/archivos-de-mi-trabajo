package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcon implements zzbbj {
    private final Context zza;
    private final zzgfs zzb;

    public zzcon(Context context, VersionInfoParcel versionInfoParcel) {
        this.zza = context;
        int iZzb = zzb(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdL)).intValue());
        zzggr zzggrVarZze = zzggs.zze();
        zzggrVarZze.zza(((Float) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdS)).floatValue());
        zzggs zzggsVar = (zzggs) zzggrVarZze.zzbu();
        zzggt zzggtVarZzi = zzggu.zzi();
        zzggtVarZzi.zza(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdT)).booleanValue());
        zzggtVarZzi.zzb(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdV)).longValue());
        zzggu zzgguVar = (zzggu) zzggtVarZzi.zzbu();
        zzgfv zzgfvVarZzz = zzgfx.zzz();
        zzgfvVarZzz.zzm(iZzb);
        zzgfvVarZzz.zzn(zzb(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdM)).intValue()));
        zzgfvVarZzz.zzd(versionInfoParcel.afmaVersion);
        zzgfvVarZzz.zzo(3);
        zzgfvVarZzz.zza(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzds)).booleanValue());
        zzgfvVarZzz.zzb(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdW)).booleanValue());
        zzgfvVarZzz.zzc(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdX)).booleanValue());
        zzgfvVarZzz.zzl(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdY)).booleanValue());
        zzgfvVarZzz.zzj(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdI)).intValue() == -1);
        zzgfvVarZzz.zzi(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdK)).intValue());
        zzgfvVarZzz.zzg(((Long) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdU)).longValue());
        zzgfvVarZzz.zzf(((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzdJ)).intValue());
        zzgfvVarZzz.zze(zzggsVar);
        zzgfvVarZzz.zzh(zzgguVar);
        zzgfvVarZzz.zzk(((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeB)).booleanValue());
        zzgfs zzgfsVarZza = zzgfs.zza(context, zzcgv.zza, (zzgfx) zzgfvVarZzz.zzbu());
        this.zzb = zzgfsVarZza;
        zzgfsVarZza.zzb();
    }

    private static int zzb(int i2) {
        if (i2 != 1) {
            return i2 != 3 ? 3 : 4;
        }
        return 2;
    }

    public final String zza() {
        int iZzh = this.zzb.zzh() - 1;
        if (iZzh == 1) {
            return "1.0";
        }
        if (iZzh != 2) {
            return iZzh != 3 ? "uns" : "3.0";
        }
        return MBridgeConstans.NATIVE_VIDEO_VERSION;
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final void zzd(@Nullable MotionEvent motionEvent) {
        if (motionEvent == null) {
            return;
        }
        this.zzb.zzg(motionEvent);
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    @Deprecated
    public final void zze(int i2, int i3, int i4) {
        com.google.android.gms.ads.internal.client.zzay.zza();
        Context context = this.zza;
        float fZzE = com.google.android.gms.ads.internal.util.client.zzf.zzE(context, i2);
        com.google.android.gms.ads.internal.client.zzay.zza();
        float fZzE2 = com.google.android.gms.ads.internal.util.client.zzf.zzE(context, i3);
        zzgfs zzgfsVar = this.zzb;
        long j = i4;
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, j, 0, fZzE, fZzE2, 0);
        zzgfsVar.zzg(motionEventObtain);
        motionEventObtain.recycle();
        com.google.android.gms.ads.internal.client.zzay.zza();
        float fZzE3 = com.google.android.gms.ads.internal.util.client.zzf.zzE(context, i2);
        com.google.android.gms.ads.internal.client.zzay.zza();
        MotionEvent motionEventObtain2 = MotionEvent.obtain(0L, j, 2, fZzE3, com.google.android.gms.ads.internal.util.client.zzf.zzE(context, i3), 0);
        zzgfsVar.zzg(motionEventObtain2);
        motionEventObtain2.recycle();
        com.google.android.gms.ads.internal.client.zzay.zza();
        float fZzE4 = com.google.android.gms.ads.internal.util.client.zzf.zzE(context, i2);
        com.google.android.gms.ads.internal.client.zzay.zza();
        MotionEvent motionEventObtain3 = MotionEvent.obtain(0L, j, 1, fZzE4, com.google.android.gms.ads.internal.util.client.zzf.zzE(context, i3), 0);
        zzgfsVar.zzg(motionEventObtain3);
        motionEventObtain3.recycle();
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzf(Context context, @Nullable String str, @Nullable View view, @Nullable Activity activity) {
        return this.zzb.zze(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzg(Context context, @Nullable String str, @Nullable View view) {
        return this.zzb.zze(context, str, view, null);
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final void zzi(StackTraceElement[] stackTraceElementArr) {
        this.zzb.zzf(Arrays.asList(stackTraceElementArr));
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzj(Context context, @Nullable View view, @Nullable Activity activity) {
        return this.zzb.zzd(context, null, view, activity);
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzk(Context context) {
        return this.zzb.zzc(context);
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final String zzl(Context context) {
        return this.zzb.zzc(context);
    }

    @Override // com.google.android.gms.internal.ads.zzbbj
    public final void zzh(@Nullable View view) {
    }
}
