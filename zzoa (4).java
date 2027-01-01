package com.google.ads.interactivemedia.v3.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import defpackage.gha;
import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@SafeParcelable.Class(creator = "GassResponseParcelCreator")
public final class zzoa extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzoa> CREATOR = new zzob();

    @SafeParcelable.VersionField(id = 1)
    public final int zza;

    @SafeParcelable.Field(getter = "getAfmaSignalsAsBytes", id = 2, type = "byte[]")
    private zzba zzb = null;
    private byte[] zzc;

    @SafeParcelable.Constructor
    public zzoa(@SafeParcelable.Param(id = 1) int i2, @SafeParcelable.Param(id = 2) byte[] bArr) {
        this.zza = i2;
        this.zzc = bArr;
        zzb();
    }

    private final void zzb() {
        zzba zzbaVar = this.zzb;
        if (zzbaVar != null || this.zzc == null) {
            if (zzbaVar == null || this.zzc != null) {
                if (zzbaVar != null && this.zzc != null) {
                    j2b.h("Invalid internal representation - full");
                } else if (zzbaVar == null && this.zzc == null) {
                    j2b.h("Invalid internal representation - empty");
                } else {
                    j2b.h("Impossible");
                }
            }
        }
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i2) {
        int i3 = this.zza;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i3);
        byte[] bArrZzaq = this.zzc;
        if (bArrZzaq == null) {
            bArrZzaq = this.zzb.zzaq();
        }
        SafeParcelWriter.writeByteArray(parcel, 2, bArrZzaq, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public final zzba zza() {
        if (this.zzb == null) {
            try {
                this.zzb = zzba.zzf(this.zzc, zzace.zza());
                this.zzc = null;
            } catch (zzadd | NullPointerException e) {
                gha.q(e);
                return null;
            }
        }
        zzb();
        return this.zzb;
    }
}
