package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.zg0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzaok implements zzaia {
    private final zzaia zza;
    private final zzaof zzb;

    @Nullable
    private zzaoh zzg;
    private zzv zzh;
    private boolean zzi;
    private int zzd = 0;
    private int zze = 0;
    private byte[] zzf = zzfq.zzb;
    private final zzey zzc = new zzey();

    public zzaok(zzaia zzaiaVar, zzaof zzaofVar) {
        this.zza = zzaiaVar;
        this.zzb = zzaofVar;
    }

    private final void zzi(int i2) {
        int length = this.zzf.length;
        int i3 = this.zze;
        if (length - i3 >= i2) {
            return;
        }
        int i4 = i3 - this.zzd;
        int iMax = Math.max(i4 + i4, i2 + i4);
        byte[] bArr = this.zzf;
        byte[] bArr2 = iMax <= bArr.length ? bArr : new byte[iMax];
        System.arraycopy(bArr, this.zzd, bArr2, 0, i4);
        this.zzd = 0;
        this.zze = i4;
        this.zzf = bArr2;
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zzD(zzv zzvVar) {
        String str = zzvVar.zzp;
        str.getClass();
        zzgvz.zza(zzas.zzf(str) == 3);
        if (!zzvVar.equals(this.zzh)) {
            this.zzh = zzvVar;
            zzaof zzaofVar = this.zzb;
            this.zzg = zzaofVar.zza(zzvVar) ? zzaofVar.zzc(zzvVar) : null;
        }
        zzaoh zzaohVar = this.zzg;
        zzaia zzaiaVar = this.zza;
        if (zzaohVar == null) {
            zzaiaVar.zzD(zzvVar);
            return;
        }
        zzt zztVarZza = zzvVar.zza();
        zztVarZza.zzo("application/x-media3-cues");
        zztVarZza.zzk(str);
        zztVarZza.zzt(Long.MAX_VALUE);
        zztVarZza.zzO(this.zzb.zzb(zzvVar));
        zzaiaVar.zzD(zztVarZza.zzQ());
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final int zzb(zzj zzjVar, int i2, boolean z, int i3) throws IOException {
        if (this.zzg == null) {
            return this.zza.zzb(zzjVar, i2, z, 0);
        }
        zzi(i2);
        int iZza = zzjVar.zza(this.zzf, this.zze, i2);
        if (iZza != -1) {
            this.zze += iZza;
            return iZza;
        }
        if (z) {
            return -1;
        }
        zg0.g();
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zzd(zzey zzeyVar, int i2, int i3) {
        if (this.zzg == null) {
            this.zza.zzd(zzeyVar, i2, i3);
            return;
        }
        zzi(i2);
        zzeyVar.zzm(this.zzf, this.zze, i2);
        this.zze += i2;
    }

    @Override // com.google.android.gms.internal.ads.zzaia
    public final void zze(final long j, final int i2, int i3, int i4, @Nullable zzahz zzahzVar) {
        int i5;
        if (this.zzg == null) {
            this.zza.zze(j, i2, i3, i4, zzahzVar);
            return;
        }
        zzgvz.zzb(zzahzVar == null, "DRM on subtitles is not supported");
        int i6 = (this.zze - i4) - i3;
        try {
            i5 = i6;
            try {
                this.zzg.zza(this.zzf, i5, i3, zzaog.zza(), new zzdu() { // from class: com.google.android.gms.internal.ads.zzaoj
                    @Override // com.google.android.gms.internal.ads.zzdu
                    public final /* synthetic */ void zza(Object obj) {
                        this.zza.zzg(j, i2, (zzanz) obj);
                    }
                });
            } catch (RuntimeException e) {
                e = e;
                RuntimeException runtimeException = e;
                if (!this.zzi) {
                    throw runtimeException;
                }
                zzeh.zzd("SubtitleTranscodingTO", "Parsing subtitles failed, ignoring sample.", runtimeException);
            }
        } catch (RuntimeException e2) {
            e = e2;
            i5 = i6;
        }
        int i7 = i5 + i3;
        this.zzd = i7;
        if (i7 == this.zze) {
            this.zzd = 0;
            this.zze = 0;
        }
    }

    public final void zzf(boolean z) {
        this.zzi = true;
    }

    public final /* synthetic */ void zzg(long j, int i2, zzanz zzanzVar) {
        this.zzh.getClass();
        zzgzb zzgzbVar = zzanzVar.zza;
        long j2 = zzanzVar.zzc;
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>(zzgzbVar.size());
        Iterator<E> it = zzgzbVar.iterator();
        while (it.hasNext()) {
            arrayList.add(((zzcy) it.next()).zzb());
        }
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("c", arrayList);
        bundle.putLong(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, j2);
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeBundle(bundle);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        zzey zzeyVar = this.zzc;
        int length = bArrMarshall.length;
        zzeyVar.zzb(bArrMarshall, length);
        zzaia zzaiaVar = this.zza;
        zzaiaVar.zzc(zzeyVar, length);
        long j3 = zzanzVar.zzb;
        zzv zzvVar = this.zzh;
        if (j3 == C.TIME_UNSET) {
            zzgvz.zzh(zzvVar.zzu == Long.MAX_VALUE);
        } else {
            long j4 = zzvVar.zzu;
            j = j4 == Long.MAX_VALUE ? j + j3 : j3 + j4;
        }
        zzaiaVar.zze(j, i2 | 1, length, 0, null);
    }
}
