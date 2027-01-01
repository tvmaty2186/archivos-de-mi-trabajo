package com.google.android.gms.internal.ads;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import defpackage.lp4;
import defpackage.vb7;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbmr extends zzbnf {
    private final Drawable zza;
    private final Uri zzb;
    private final double zzc;
    private final int zzd;
    private final int zze;

    @Nullable
    private final Map zzf;

    public zzbmr(Drawable drawable, Uri uri, double d, int i2, int i3, @Nullable Map map) {
        this.zza = drawable;
        this.zzb = uri;
        this.zzc = d;
        this.zzd = i2;
        this.zze = i3;
        this.zzf = map;
    }

    @Override // com.google.android.gms.internal.ads.zzbng
    public final lp4 zza() throws RemoteException {
        return new vb7(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbng
    public final Uri zzb() throws RemoteException {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbng
    public final double zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzbng
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzbng
    public final int zze() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.ads.zzbng
    @Nullable
    public final Map zzf() {
        return this.zzf;
    }
}
