package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.google.android.gms.ads.nativead.NativeAd;
import defpackage.lp4;
import defpackage.vb7;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbzo extends NativeAd.Image {
    private final zzbng zzb;

    @Nullable
    private final Drawable zzc;

    @Nullable
    private final Uri zzd;
    private final double zze;
    private final int zzf;
    private final int zzg;

    public zzbzo(zzbng zzbngVar) {
        Drawable drawable;
        Uri uriZzb;
        double dZzc;
        int iZzd;
        this.zzb = zzbngVar;
        Map mapZzf = null;
        try {
            lp4 lp4VarZza = zzbngVar.zza();
            drawable = lp4VarZza != null ? (Drawable) vb7.G(lp4VarZza) : null;
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("", e);
        }
        this.zzc = drawable;
        try {
            uriZzb = this.zzb.zzb();
        } catch (RemoteException e2) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("", e2);
            uriZzb = null;
        }
        this.zzd = uriZzb;
        try {
            dZzc = this.zzb.zzc();
        } catch (RemoteException e3) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("", e3);
            dZzc = 1.0d;
        }
        this.zze = dZzc;
        int iZze = -1;
        try {
            iZzd = this.zzb.zzd();
        } catch (RemoteException e4) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("", e4);
            iZzd = -1;
        }
        this.zzf = iZzd;
        try {
            iZze = this.zzb.zze();
        } catch (RemoteException e5) {
            com.google.android.gms.ads.internal.util.client.zzo.zzg("", e5);
        }
        this.zzg = iZze;
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzfe)).booleanValue()) {
            try {
                mapZzf = this.zzb.zzf();
            } catch (RemoteException unused) {
            }
        }
        this.zza = mapZzf;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.Image
    @Nullable
    public final Drawable getDrawable() {
        return this.zzc;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.Image
    public final double getScale() {
        return this.zze;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.Image
    @Nullable
    public final Uri getUri() {
        return this.zzd;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.Image
    public final int zza() {
        return this.zzf;
    }

    @Override // com.google.android.gms.ads.nativead.NativeAd.Image
    public final int zzb() {
        return this.zzg;
    }
}
