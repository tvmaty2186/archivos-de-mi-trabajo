package com.google.android.play.core.hsdp.protocol;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import defpackage.ffc;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ReportRequest implements Parcelable {

    @NonNull
    public static final Parcelable.Creator<ReportRequest> CREATOR = new ffc(11);
    private final String zza;
    private final int zzb;
    private final int zzc;
    private final String zzd;
    private final long zze;

    public /* synthetic */ ReportRequest(Parcel parcel) {
        String string = parcel.readString();
        Objects.requireNonNull(string);
        this.zza = string;
        this.zzb = parcel.readInt();
        this.zzc = parcel.readInt();
        String string2 = parcel.readString();
        Objects.requireNonNull(string2);
        this.zzd = string2;
        this.zze = parcel.readLong();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getOperation() {
        return this.zzb;
    }

    public int getReportCode() {
        return this.zzc;
    }

    public long getRequestTimestampMs() {
        return this.zze;
    }

    @NonNull
    public String getSdkVersion() {
        return this.zzd;
    }

    @NonNull
    public String getTargetPackage() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i2) {
        parcel.writeString(this.zza);
        parcel.writeInt(this.zzb);
        parcel.writeInt(this.zzc);
        parcel.writeString(this.zzd);
        parcel.writeLong(this.zze);
    }

    public ReportRequest(@NonNull String str, int i2, int i3, @NonNull String str2, long j) {
        Objects.requireNonNull(str, "targetPackage cannot be null");
        this.zza = str;
        this.zzb = i2;
        this.zzc = i3;
        Objects.requireNonNull(str2, "sdkVersion cannot be null");
        this.zzd = str2;
        this.zze = j;
    }
}
