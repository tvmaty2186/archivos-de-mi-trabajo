package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.google.android.gms.common.internal.Preconditions;
import com.mbridge.msdk.foundation.entity.b;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.util.TTConst;
import defpackage.wy4;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzewh implements zzfdt {
    public final com.google.android.gms.ads.internal.client.zzr zza;

    @Nullable
    public final String zzb;
    public final boolean zzc;
    public final String zzd;
    public final float zze;
    public final int zzf;
    public final int zzg;

    @Nullable
    public final String zzh;
    public final int zzi;
    public final boolean zzj;

    @Nullable
    public final wy4 zzk;

    @Nullable
    public final zzewe zzl;

    public zzewh(com.google.android.gms.ads.internal.client.zzr zzrVar, @Nullable String str, boolean z, String str2, float f, int i2, int i3, @Nullable String str3, int i4, boolean z2, @Nullable wy4 wy4Var, @Nullable zzewe zzeweVar) {
        Preconditions.checkNotNull(zzrVar, "the adSize must not be null");
        this.zza = zzrVar;
        this.zzb = str;
        this.zzc = z;
        this.zzd = str2;
        this.zze = f;
        this.zzf = i2;
        this.zzg = i3;
        this.zzh = str3;
        this.zzi = i4;
        this.zzj = z2;
        this.zzk = wy4Var;
        this.zzl = zzeweVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfdt
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        com.google.android.gms.ads.internal.client.zzr zzrVar = this.zza;
        Bundle bundle = (Bundle) obj;
        int i2 = zzrVar.zze;
        zzfmy.zzb(bundle, "smart_w", "full", i2 == -1);
        int i3 = zzrVar.zzb;
        zzfmy.zzb(bundle, "smart_h", TTConst.TRACK_TYPE_AUTO, i3 == -2);
        zzfmy.zzd(bundle, "ene", true, zzrVar.zzj);
        zzfmy.zzb(bundle, "rafmt", "102", zzrVar.zzm);
        zzfmy.zzb(bundle, "rafmt", "108", zzrVar.zzp);
        zzfmy.zzb(bundle, "rafmt", "103", zzrVar.zzn);
        zzfmy.zzb(bundle, "rafmt", "105", zzrVar.zzo);
        zzfmy.zzd(bundle, "inline_adaptive_slot", true, this.zzj);
        zzfmy.zzd(bundle, "interscroller_slot", true, zzrVar.zzo);
        zzfmy.zze(bundle, "format", this.zzb);
        zzfmy.zzb(bundle, "fluid", TJAdUnitConstants.String.HEIGHT, this.zzc);
        String str = this.zzd;
        zzfmy.zzb(bundle, "sz", str, !TextUtils.isEmpty(str));
        bundle.putFloat("u_sd", this.zze);
        bundle.putInt("sw", this.zzf);
        bundle.putInt(b.JSON_KEY_SH, this.zzg);
        String str2 = this.zzh;
        zzfmy.zzb(bundle, "sc", str2, true ^ TextUtils.isEmpty(str2));
        int i4 = this.zzi;
        if (i4 != -1) {
            bundle.putInt("u_mso", i4);
        }
        wy4 wy4Var = this.zzk;
        if (wy4Var != null) {
            bundle.putInt("sam_t", wy4Var.b);
            bundle.putInt("sam_b", wy4Var.d);
            bundle.putInt("sam_l", wy4Var.a);
            bundle.putInt("sam_r", wy4Var.c);
        }
        zzewe zzeweVar = this.zzl;
        if (zzeweVar != null) {
            bundle.putInt("rc_tl", zzeweVar.zza);
            bundle.putInt("rc_tr", zzeweVar.zzb);
            bundle.putInt("rc_bl", zzeweVar.zzc);
            bundle.putInt("rc_br", zzeweVar.zzd);
        }
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        com.google.android.gms.ads.internal.client.zzr[] zzrVarArr = zzrVar.zzg;
        if (zzrVarArr == null) {
            Bundle bundle2 = new Bundle();
            bundle2.putInt(TJAdUnitConstants.String.HEIGHT, i3);
            bundle2.putInt(TJAdUnitConstants.String.WIDTH, i2);
            bundle2.putBoolean("is_fluid_height", zzrVar.zzi);
            arrayList.add(bundle2);
        } else {
            for (com.google.android.gms.ads.internal.client.zzr zzrVar2 : zzrVarArr) {
                Bundle bundle3 = new Bundle();
                bundle3.putBoolean("is_fluid_height", zzrVar2.zzi);
                bundle3.putInt(TJAdUnitConstants.String.HEIGHT, zzrVar2.zzb);
                bundle3.putInt(TJAdUnitConstants.String.WIDTH, zzrVar2.zze);
                arrayList.add(bundle3);
            }
        }
        bundle.putParcelableArrayList("valid_ad_sizes", arrayList);
    }
}
