package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@SafeParcelable.Class(creator = "PoolConfigurationCreator")
public final class zzfof extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzfof> CREATOR = new zzfog();
    public final Context zza;
    public final zzfoc zzb;

    @SafeParcelable.Field(id = 2)
    public final int zzc;

    @SafeParcelable.Field(id = 3)
    public final int zzd;

    @SafeParcelable.Field(id = 4)
    public final int zze;

    @SafeParcelable.Field(id = 5)
    public final String zzf;
    public final int zzg;
    private final zzfoc[] zzh;

    @SafeParcelable.Field(getter = "getFormatInt", id = 1)
    private final int zzi;

    @SafeParcelable.Field(getter = "getPoolDiscardStrategyInt", id = 6)
    private final int zzj;

    @SafeParcelable.Field(getter = "getPrecacheStartTriggerInt", id = 7)
    private final int zzk;
    private final int[] zzl;
    private final int[] zzm;

    private zzfof(Context context, zzfoc zzfocVar, int i2, int i3, int i4, String str, String str2, String str3) {
        this.zzh = zzfoc.values();
        this.zzl = zzfod.zza();
        this.zzm = zzfoe.zza();
        this.zza = context;
        this.zzi = zzfocVar.ordinal();
        this.zzb = zzfocVar;
        this.zzc = i2;
        this.zzd = i3;
        this.zze = i4;
        this.zzf = str;
        int i5 = "oldest".equals(str2) ? 1 : (!"lru".equals(str2) && "lfu".equals(str2)) ? 3 : 2;
        this.zzg = i5;
        this.zzj = i5 - 1;
        this.zzk = 0;
    }

    public static zzfof zza(zzfoc zzfocVar, Context context) {
        if (zzfocVar == zzfoc.Rewarded) {
            return new zzfof(context, zzfocVar, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhB)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhH)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhJ)).intValue(), (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhL), (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhD), (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhF));
        }
        if (zzfocVar == zzfoc.Interstitial) {
            return new zzfof(context, zzfocVar, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhC)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhI)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhK)).intValue(), (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhM), (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhE), (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhG));
        }
        if (zzfocVar != zzfoc.AppOpen) {
            return null;
        }
        return new zzfof(context, zzfocVar, ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhP)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhR)).intValue(), ((Integer) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhS)).intValue(), (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhN), (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhO), (String) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzhQ));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int i3 = this.zzi;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i3);
        SafeParcelWriter.writeInt(parcel, 2, this.zzc);
        SafeParcelWriter.writeInt(parcel, 3, this.zzd);
        SafeParcelWriter.writeInt(parcel, 4, this.zze);
        SafeParcelWriter.writeString(parcel, 5, this.zzf, false);
        SafeParcelWriter.writeInt(parcel, 6, this.zzj);
        SafeParcelWriter.writeInt(parcel, 7, this.zzk);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @SafeParcelable.Constructor
    public zzfof(@SafeParcelable.Param(id = 1) int i2, @SafeParcelable.Param(id = 2) int i3, @SafeParcelable.Param(id = 3) int i4, @SafeParcelable.Param(id = 4) int i5, @SafeParcelable.Param(id = 5) String str, @SafeParcelable.Param(id = 6) int i6, @SafeParcelable.Param(id = 7) int i7) {
        zzfoc[] zzfocVarArrValues = zzfoc.values();
        this.zzh = zzfocVarArrValues;
        int[] iArrZza = zzfod.zza();
        this.zzl = iArrZza;
        int[] iArrZza2 = zzfoe.zza();
        this.zzm = iArrZza2;
        this.zza = null;
        this.zzi = i2;
        this.zzb = zzfocVarArrValues[i2];
        this.zzc = i3;
        this.zzd = i4;
        this.zze = i5;
        this.zzf = str;
        this.zzj = i6;
        this.zzg = iArrZza[i6];
        this.zzk = i7;
        int i8 = iArrZza2[i7];
    }
}
