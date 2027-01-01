package com.google.android.gms.internal.ads;

import android.media.AudioDeviceInfo;
import androidx.annotation.Nullable;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public interface zzsm {
    void zzA(float f);

    void zzB();

    void zzC();

    void zzD();

    void zza(zzsj zzsjVar);

    boolean zzd(zzv zzvVar);

    int zze(zzv zzvVar);

    default zzra zzf(zzv zzvVar) {
        throw null;
    }

    long zzg(boolean z);

    default void zzh(zzsf zzsfVar) throws zzsh {
        throw null;
    }

    void zzi();

    void zzj();

    boolean zzk(ByteBuffer byteBuffer, long j, int i2) throws zzsl, zzsi;

    void zzl() throws zzsl;

    boolean zzm();

    boolean zzn();

    void zzo(zzav zzavVar);

    zzav zzp();

    void zzq(boolean z);

    void zzr(zzd zzdVar);

    @Nullable
    default zzqp zzs() {
        throw null;
    }

    void zzt(int i2);

    void zzu(zze zzeVar);

    long zzy();

    default void zzE() {
    }

    default void zzb(@Nullable zzqn zzqnVar) {
    }

    default void zzc(zzdp zzdpVar) {
    }

    default void zzv(@Nullable AudioDeviceInfo audioDeviceInfo) {
    }

    default void zzw(int i2) {
    }

    default void zzx(long j) {
    }

    default void zzz(int i2, int i3) {
    }
}
