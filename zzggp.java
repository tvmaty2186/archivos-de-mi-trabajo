package com.google.android.gms.internal.ads;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzggp implements zzgjs {
    private final zzgge zza;
    private final zzggk zzb;
    private Context zzc;
    private View zzd;
    private Activity zze;
    private String zzf;
    private Map zzg;
    private zzayj zzh;
    private zzggx zzi;

    public /* synthetic */ zzggp(zzgge zzggeVar, zzggk zzggkVar, byte[] bArr) {
        this.zza = zzggeVar;
        this.zzb = zzggkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgjs
    public final zzgjt zza() {
        zzipn.zzc(this.zzc, Context.class);
        zzipn.zzc(this.zzg, Map.class);
        zzipn.zzc(this.zzh, zzayj.class);
        zzipn.zzc(this.zzi, zzggx.class);
        return new zzggq(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, this.zzi);
    }

    @Override // com.google.android.gms.internal.ads.zzgjs
    public final /* bridge */ /* synthetic */ zzgjs zzb(zzggx zzggxVar) {
        this.zzi = zzggxVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgjs
    public final /* bridge */ /* synthetic */ zzgjs zzc(zzayj zzayjVar) {
        zzayjVar.getClass();
        this.zzh = zzayjVar;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgjs
    public final /* bridge */ /* synthetic */ zzgjs zzd(Map map) {
        this.zzg = map;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgjs
    public final /* synthetic */ zzgjs zze(String str) {
        this.zzf = str;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgjs
    public final /* synthetic */ zzgjs zzf(Activity activity) {
        this.zze = activity;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgjs
    public final /* synthetic */ zzgjs zzg(View view) {
        this.zzd = view;
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzgjs
    public final /* bridge */ /* synthetic */ zzgjs zzh(Context context) {
        context.getClass();
        this.zzc = context;
        return this;
    }
}
