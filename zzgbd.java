package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import defpackage.gha;
import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
@SafeParcelable.Class(creator = "GassResponseParcelCreator")
public final class zzgbd extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzgbd> CREATOR = new zzgbe();

    @SafeParcelable.VersionField(id = 1)
    public final int zza;

    @SafeParcelable.Field(getter = "getAfmaSignalsAsBytes", id = 2, type = "byte[]")
    private zzazk zzb = null;
    private byte[] zzc;

    @SafeParcelable.Constructor
    public zzgbd(@SafeParcelable.Param(id = 1) int i2, @SafeParcelable.Param(id = 2) byte[] bArr) {
        this.zza = i2;
        this.zzc = bArr;
        zzb();
    }

    private final void zzb() {
        zzazk zzazkVar = this.zzb;
        if (zzazkVar != null || this.zzc == null) {
            if (zzazkVar == null || this.zzc != null) {
                if (zzazkVar != null && this.zzc != null) {
                    j2b.h("Invalid internal representation - full");
                } else if (zzazkVar == null && this.zzc == null) {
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
        byte[] bArrZzaN = this.zzc;
        if (bArrZzaN == null) {
            bArrZzaN = this.zzb.zzaN();
        }
        SafeParcelWriter.writeByteArray(parcel, 2, bArrZzaN, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public final zzazk zza() {
        if (this.zzb == null) {
            try {
                this.zzb = zzazk.zzk(this.zzc, zzigm.zzb());
                this.zzc = null;
            } catch (zzihu | NullPointerException e) {
                gha.q(e);
                return null;
            }
        }
        zzb();
        return this.zzb;
    }
}
