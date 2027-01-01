package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import defpackage.v10;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgb implements zzao {
    public final String zza;
    public final byte[] zzb;
    public final int zzc;
    public final int zzd;

    /* JADX WARN: Code duplicated, block: B:16:0x0030  */
    /* JADX WARN: Code duplicated, block: B:18:0x0034  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    /* JADX WARN: Code duplicated, block: B:21:0x003b  */
    /* JADX WARN: Code duplicated, block: B:22:0x003c A[PHI: r8
      0x003c: PHI (r8v13 int) = (r8v0 int), (r8v16 int) binds: [B:17:0x0032, B:21:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public zzgb(String str, byte[] bArr, int i2, int i3) {
        byte b;
        boolean z = true;
        switch (str.hashCode()) {
            case -1949883051:
                if (str.equals(MdtaMetadataEntry.KEY_ANDROID_CAPTURE_FPS)) {
                    if (i3 != 23) {
                        z = false;
                    } else if (bArr.length == 4) {
                        i3 = 23;
                    } else {
                        i3 = 23;
                        z = false;
                    }
                    zzgvz.zza(z);
                }
                break;
            case -269399509:
                if (str.equals("auxiliary.tracks.interleaved")) {
                    if (i3 != 75) {
                        z = false;
                    } else if (bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                        i3 = 75;
                    } else {
                        i3 = 75;
                        z = false;
                    }
                    zzgvz.zza(z);
                }
                break;
            case 1011693540:
                if (str.equals("auxiliary.tracks.length")) {
                    if (i3 != 78) {
                        z = false;
                    } else if (bArr.length == 8) {
                        i3 = 78;
                    } else {
                        i3 = 78;
                        z = false;
                    }
                    zzgvz.zza(z);
                }
                break;
            case 1098277265:
                if (str.equals("auxiliary.tracks.offset")) {
                    if (i3 != 78) {
                        z = false;
                    } else if (bArr.length == 8) {
                        i3 = 78;
                    } else {
                        i3 = 78;
                        z = false;
                    }
                    zzgvz.zza(z);
                }
                break;
            case 2002123038:
                if (str.equals("auxiliary.tracks.map")) {
                    zzgvz.zza(i3 == 0);
                }
                break;
        }
        this.zza = str;
        this.zzb = bArr;
        this.zzc = i2;
        this.zzd = i3;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzgb.class == obj.getClass()) {
            zzgb zzgbVar = (zzgb) obj;
            if (this.zza.equals(zzgbVar.zza) && Arrays.equals(this.zzb, zzgbVar.zzb) && this.zzc == zzgbVar.zzc && this.zzd == zzgbVar.zzd) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() + 527;
        return ((((Arrays.hashCode(this.zzb) + (iHashCode * 31)) * 31) + this.zzc) * 31) + this.zzd;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0077  */
    public final String toString() {
        String string;
        int i2 = this.zzd;
        if (i2 != 0) {
            if (i2 == 1) {
                string = zzfq.zzj(this.zzb);
            } else if (i2 == 23) {
                string = String.valueOf(Float.intBitsToFloat(zzhcr.zzd(this.zzb)));
            } else if (i2 == 67) {
                string = String.valueOf(zzhcr.zzd(this.zzb));
            } else if (i2 == 75) {
                string = String.valueOf(this.zzb[0] & 255);
            } else if (i2 != 78) {
                byte[] bArr = this.zzb;
                String str = zzfq.zza;
                string = zzhbw.zzn().zzi().zzj(bArr, 0, bArr.length);
            } else {
                string = String.valueOf(new zzey(this.zzb).zzJ());
            }
        } else if (this.zza.equals("auxiliary.tracks.map")) {
            List listZzb = zzb();
            StringBuilder sb = new StringBuilder();
            sb.append("track types = ");
            zzgvt.zzb(sb, listZzb, ",");
            string = sb.toString();
        } else {
            byte[] bArr2 = this.zzb;
            String str2 = zzfq.zza;
            string = zzhbw.zzn().zzi().zzj(bArr2, 0, bArr2.length);
        }
        String str3 = this.zza;
        return v10.j(new StringBuilder(String.valueOf(str3).length() + 18 + String.valueOf(string).length()), "mdta: key=", str3, ", value=", string);
    }

    public final List zzb() {
        zzgvz.zzi(this.zza.equals("auxiliary.tracks.map"), "Metadata is not an auxiliary tracks map");
        byte[] bArr = this.zzb;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < b; i2++) {
            arrayList.add(Integer.valueOf(bArr[i2 + 2] & 255));
        }
        return arrayList;
    }
}
