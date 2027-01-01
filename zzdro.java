package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.hl9;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdro {
    public static final zzdro zza = new zzdro(new zzdrn());

    @Nullable
    private final zzboe zzb;

    @Nullable
    private final zzbob zzc;

    @Nullable
    private final zzbor zzd;

    @Nullable
    private final zzboo zze;

    @Nullable
    private final zzbto zzf;
    private final hl9 zzg;
    private final hl9 zzh;

    private zzdro(zzdrn zzdrnVar) {
        this.zzb = zzdrnVar.zza;
        this.zzc = zzdrnVar.zzb;
        this.zzd = zzdrnVar.zzc;
        this.zzg = new hl9(zzdrnVar.zzf);
        this.zzh = new hl9(zzdrnVar.zzg);
        this.zze = zzdrnVar.zzd;
        this.zzf = zzdrnVar.zze;
    }

    @Nullable
    public final zzboe zza() {
        return this.zzb;
    }

    @Nullable
    public final zzbob zzb() {
        return this.zzc;
    }

    @Nullable
    public final zzbor zzc() {
        return this.zzd;
    }

    @Nullable
    public final zzboo zzd() {
        return this.zze;
    }

    @Nullable
    public final zzbto zze() {
        return this.zzf;
    }

    @Nullable
    public final zzbok zzf(@Nullable String str) {
        if (str == null) {
            return null;
        }
        return (zzbok) this.zzg.get(str);
    }

    @Nullable
    public final zzboh zzg(String str) {
        return (zzboh) this.zzh.get(str);
    }

    public final ArrayList zzh() {
        ArrayList arrayList = new ArrayList();
        if (this.zzd != null) {
            arrayList.add(Integer.toString(6));
        }
        if (this.zzb != null) {
            arrayList.add(Integer.toString(1));
        }
        if (this.zzc != null) {
            arrayList.add(Integer.toString(2));
        }
        if (!this.zzg.isEmpty()) {
            arrayList.add(Integer.toString(3));
        }
        if (this.zzf != null) {
            arrayList.add(Integer.toString(7));
        }
        return arrayList;
    }

    public final ArrayList zzi() {
        hl9 hl9Var = this.zzg;
        ArrayList arrayList = new ArrayList(hl9Var.c);
        for (int i2 = 0; i2 < hl9Var.c; i2++) {
            arrayList.add((String) hl9Var.f(i2));
        }
        return arrayList;
    }

    public /* synthetic */ zzdro(zzdrn zzdrnVar, byte[] bArr) {
        this(zzdrnVar);
    }
}
