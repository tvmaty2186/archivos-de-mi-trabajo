package com.google.android.gms.internal.ads;

import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.Build;
import androidx.annotation.Nullable;
import defpackage.ij6;
import defpackage.js1;
import defpackage.v10;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzqo {
    public static final zzqo zza;
    public final int zzb;
    public final int zzc;

    @Nullable
    private final zzgzl zzd;

    static {
        zzqo zzqoVar;
        if (Build.VERSION.SDK_INT >= 33) {
            zzgzk zzgzkVar = new zzgzk();
            for (int i2 = 1; i2 <= 10; i2++) {
                zzgzkVar.zzf(Integer.valueOf(zzfq.zzG(i2)));
            }
            zzqoVar = new zzqo(2, zzgzkVar.zzh());
        } else {
            zzqoVar = new zzqo(2, 10);
        }
        zza = zzqoVar;
    }

    public zzqo(int i2, Set set) {
        this.zzb = i2;
        zzgzl zzgzlVarZzp = zzgzl.zzp(set);
        this.zzd = zzgzlVarZzp;
        zzhbp it = zzgzlVarZzp.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, Integer.bitCount(((Integer) it.next()).intValue()));
        }
        this.zzc = iMax;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzqo)) {
            return false;
        }
        zzqo zzqoVar = (zzqo) obj;
        return this.zzb == zzqoVar.zzb && this.zzc == zzqoVar.zzc && Objects.equals(this.zzd, zzqoVar.zzd);
    }

    public final int hashCode() {
        zzgzl zzgzlVar = this.zzd;
        return (((this.zzb * 31) + this.zzc) * 31) + (zzgzlVar == null ? 0 : zzgzlVar.hashCode());
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.zzd);
        int i2 = this.zzb;
        int length = String.valueOf(i2).length();
        int i3 = this.zzc;
        StringBuilder sb = new StringBuilder(js1.c(length, 38, String.valueOf(i3).length(), 15, strValueOf.length()) + 1);
        v10.p(i2, i3, "AudioProfile[format=", ", maxChannelCount=", sb);
        return ij6.q(sb, ", channelMasks=", strValueOf, "]");
    }

    public final int zza(int i2, zzd zzdVar) {
        if (this.zzd != null) {
            return this.zzc;
        }
        int i3 = Build.VERSION.SDK_INT;
        int i4 = this.zzb;
        if (i3 < 29) {
            Integer num = (Integer) zzqp.zzb.getOrDefault(Integer.valueOf(i4), 0);
            num.getClass();
            return num.intValue();
        }
        for (int i5 = 10; i5 > 0; i5--) {
            int iZzG = zzfq.zzG(i5);
            if (iZzG != 0 && AudioTrack.isDirectPlaybackSupported(new AudioFormat.Builder().setEncoding(i4).setSampleRate(i2).setChannelMask(iZzG).build(), zzdVar.zza())) {
                return i5;
            }
        }
        return 0;
    }

    public final /* synthetic */ boolean zzb(int i2, zzv zzvVar) {
        zzgzl zzgzlVar = this.zzd;
        if (zzgzlVar == null) {
            return i2 <= this.zzc;
        }
        int iZzG = zzvVar.zzJ;
        if (iZzG == -1 || zzvVar.zzI != i2) {
            iZzG = zzfq.zzG(i2);
        }
        if (iZzG != 0) {
            return zzgzlVar.contains(Integer.valueOf(iZzG));
        }
        return false;
    }

    public zzqo(int i2, int i3) {
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = null;
    }
}
