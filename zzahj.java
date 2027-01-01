package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.io.EOFException;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzahj {
    private final zzey zza = new zzey(10);

    private final boolean zzb(zzagp zzagpVar, int i2) throws IOException {
        int i3;
        int i4 = 0;
        do {
            int i5 = i4 % 10;
            if (i5 == 0) {
                if (i4 != 0) {
                    zzey zzeyVar = this.zza;
                    System.arraycopy(zzeyVar.zzi(), 10, zzeyVar.zzi(), 0, 9);
                }
                i3 = 0;
            } else {
                i3 = i5;
            }
            int i6 = i4 != 0 ? 1 : 10;
            try {
                zzey zzeyVar2 = this.zza;
                int i7 = i5 + 10;
                zzagpVar.zzi(zzeyVar2.zzi(), i7 - i6, i6);
                zzeyVar2.zzh(i3);
                zzeyVar2.zzf(i7);
                if (zzeyVar2.zzq() != 4801587) {
                    if (zzahm.zza(zzeyVar2.zzr()) == -1) {
                        break;
                    }
                    break;
                }
                zzeyVar2.zzk(3);
                if (zzakf.zza(zzeyVar2.zzs())) {
                    this.zza.zzh(i3);
                    return true;
                }
                if (i4 == 0) {
                    zzeyVar2.zzc(20);
                }
                i4++;
            } catch (EOFException unused) {
            }
        } while (i4 <= i2);
        return false;
    }

    @Nullable
    public final zzap zza(zzagp zzagpVar, @Nullable zzakc zzakcVar, int i2) throws IOException {
        zzap zzapVarZzb = null;
        int i3 = 0;
        while (zzb(zzagpVar, i2)) {
            zzey zzeyVar = this.zza;
            int iZzg = zzeyVar.zzg();
            zzeyVar.zzk(6);
            int iZzG = zzeyVar.zzG();
            int i4 = iZzG + 10;
            if (zzagpVar.zzo() != -1 && zzagpVar.zzm() + ((long) iZzG) > zzagpVar.zzo()) {
                long jZzo = zzagpVar.zzo();
                StringBuilder sb = new StringBuilder(String.valueOf(i4).length() + 59 + String.valueOf(jZzo).length());
                sb.append("Skipping ID3 tag with tagLength=");
                sb.append(i4);
                sb.append(" greater than input length=");
                sb.append(jZzo);
                zzeh.zzc("Id3Peeker", sb.toString());
                break;
            }
            if (zzapVarZzb == null) {
                byte[] bArr = new byte[i4];
                System.arraycopy(zzeyVar.zzi(), iZzg, bArr, 0, 10);
                zzagpVar.zzi(bArr, 10, iZzG);
                zzapVarZzb = zzakf.zzb(bArr, i4, zzakcVar, new zzajq());
            } else {
                zzagpVar.zzk(iZzG);
            }
            i3 += i4;
        }
        zzagpVar.zzl();
        zzagpVar.zzk(i3);
        return zzapVarZzb;
    }
}
