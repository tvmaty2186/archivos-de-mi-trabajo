package com.google.android.gms.ads.internal.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.internal.ads.zzbkr;
import com.google.android.gms.internal.ads.zzbks;
import com.google.android.gms.internal.ads.zzipv;
import defpackage.xy1;
import defpackage.yy1;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzk implements zzbkr {
    final /* synthetic */ zzbks zza;
    final /* synthetic */ Bundle zzb;
    final /* synthetic */ Context zzc;
    final /* synthetic */ Uri zzd;

    public zzk(zzs zzsVar, zzbks zzbksVar, Bundle bundle, Context context, Uri uri) {
        this.zza = zzbksVar;
        this.zzb = bundle;
        this.zzc = context;
        this.zzd = uri;
        Objects.requireNonNull(zzsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzbkr
    public final void zza() {
        zzbks zzbksVar = this.zza;
        xy1 xy1Var = new xy1(zzbksVar.zzc());
        zzs.zzai(xy1Var, this.zzb);
        yy1 yy1VarA = xy1Var.a();
        Intent intent = yy1VarA.a;
        Context context = this.zzc;
        intent.setPackage(zzipv.zza(context));
        yy1VarA.a(context, this.zzd);
        zzbksVar.zzb((Activity) context);
    }
}
