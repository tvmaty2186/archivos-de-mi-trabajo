package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaid {
    public final List zza;
    public final int zzb;
    public final String zzc;
    public final int zzd;

    private zzaid(List list, int i2, String str, int i3) {
        this.zza = list;
        this.zzb = i2;
        this.zzc = str;
        this.zzd = i3;
    }

    public static zzaid zza(zzey zzeyVar) throws zzat {
        int iZzs;
        int iZzs2;
        int i2;
        int i3;
        int i4;
        try {
            if (zzeyVar.zzB() != 0) {
                throw zzat.zzb("Unsupported VVC version", null);
            }
            int iZzs3 = zzeyVar.zzs();
            int i5 = iZzs3 >> 1;
            int i6 = 1;
            String str = "L";
            if ((iZzs3 & 1) != 0) {
                zzeyVar.zzk(1);
                int iZzs4 = zzeyVar.zzs() >> 4;
                iZzs = zzeyVar.zzs() >> 5;
                int iZzs5 = zzeyVar.zzs() & 63;
                int iZzs6 = zzeyVar.zzs();
                i2 = iZzs6 >> 1;
                str = (iZzs6 & 1) != 0 ? "H" : "L";
                iZzs2 = zzeyVar.zzs();
                zzeyVar.zzk(iZzs5);
                int i7 = iZzs4 & 7;
                if (i7 > 1) {
                    int iZzs7 = zzeyVar.zzs();
                    for (int i8 = 0; i8 < i7 - 1; i8++) {
                        if (((iZzs7 >> (7 - i8)) & 1) != 0) {
                            zzeyVar.zzk(1);
                        }
                    }
                }
                zzeyVar.zzk(zzeyVar.zzs() * 4);
                zzeyVar.zzk(6);
            } else {
                iZzs = 0;
                iZzs2 = 0;
                i2 = 0;
            }
            int iZzs8 = zzeyVar.zzs();
            int iZzg = zzeyVar.zzg();
            int i9 = 0;
            int i10 = 0;
            while (true) {
                i3 = 12;
                i4 = 13;
                if (i9 >= iZzs8) {
                    break;
                }
                int iZzs9 = zzeyVar.zzs() & 31;
                int iZzt = (iZzs9 == 13 || iZzs9 == 12) ? 1 : zzeyVar.zzt();
                for (int i11 = 0; i11 < iZzt; i11++) {
                    int iZzt2 = zzeyVar.zzt();
                    i10 = iZzt2 + 4 + i10;
                    zzeyVar.zzk(iZzt2);
                }
                i9++;
            }
            zzeyVar.zzh(iZzg);
            byte[] bArr = new byte[i10];
            int i12 = 0;
            int i13 = 0;
            while (i12 < iZzs8) {
                int iZzs10 = zzeyVar.zzs() & 31;
                int iZzt3 = (iZzs10 == i4 || iZzs10 == i3) ? i6 : zzeyVar.zzt();
                int i14 = i6;
                for (int i15 = 0; i15 < iZzt3; i15++) {
                    int iZzt4 = zzeyVar.zzt();
                    System.arraycopy(zzgv.zza, 0, bArr, i13, 4);
                    int i16 = i13 + 4;
                    zzeyVar.zzm(bArr, i16, iZzt4);
                    i13 = i16 + iZzt4;
                }
                i12++;
                i6 = i14;
                i3 = 12;
                i4 = 13;
            }
            Locale locale = Locale.US;
            return new zzaid(zzgzb.zzj(bArr), (i5 & 3) + 1, "vvc1." + i2 + "." + str + iZzs2, iZzs + 8);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw zzat.zzb("Error parsing VVC configuration", e);
        }
    }
}
