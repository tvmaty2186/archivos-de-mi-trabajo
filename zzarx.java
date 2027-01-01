package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseIntArray;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzarx implements zzarp {
    final /* synthetic */ zzarz zza;
    private final zzet zzb;
    private final SparseArray zzc;
    private final SparseIntArray zzd;
    private final int zze;

    public zzarx(zzarz zzarzVar, int i2) {
        Objects.requireNonNull(zzarzVar);
        this.zza = zzarzVar;
        this.zzb = new zzet(new byte[5], 5);
        this.zzc = new SparseArray();
        this.zzd = new SparseIntArray();
        this.zze = i2;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:23:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:26:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:32:0x0102  */
    @Override // com.google.android.gms.internal.ads.zzarp
    public final void zzb(zzey zzeyVar) {
        int i2;
        if (zzeyVar.zzs() != 2) {
            return;
        }
        zzarz zzarzVar = this.zza;
        zzfn zzfnVar = (zzfn) zzarzVar.zzh().get(0);
        if ((zzeyVar.zzs() & 128) != 0) {
            zzeyVar.zzk(1);
            int iZzt = zzeyVar.zzt();
            int i3 = 3;
            zzeyVar.zzk(3);
            zzet zzetVar = this.zzb;
            zzeyVar.zzl(zzetVar, 2);
            zzetVar.zzh(3);
            int i4 = 13;
            zzarzVar.zzq(zzetVar.zzj(13));
            zzeyVar.zzl(zzetVar, 2);
            int i5 = 4;
            zzetVar.zzh(4);
            int i6 = 12;
            zzeyVar.zzk(zzetVar.zzj(12));
            SparseArray sparseArray = this.zzc;
            sparseArray.clear();
            SparseIntArray sparseIntArray = this.zzd;
            sparseIntArray.clear();
            int iZzd = zzeyVar.zzd();
            while (iZzd > 0) {
                int i7 = 5;
                zzeyVar.zzl(zzetVar, 5);
                int iZzj = zzetVar.zzj(8);
                zzetVar.zzh(i3);
                int iZzj2 = zzetVar.zzj(i4);
                zzetVar.zzh(i5);
                int iZzj3 = zzetVar.zzj(i6);
                int iZzg = zzeyVar.zzg();
                int i8 = iZzg + iZzj3;
                String str = null;
                ArrayList arrayList = null;
                int i9 = -1;
                int iZzs = 0;
                while (zzeyVar.zzg() < i8) {
                    int iZzs2 = zzeyVar.zzs();
                    int iZzg2 = zzeyVar.zzg() + zzeyVar.zzs();
                    if (iZzg2 > i8) {
                        break;
                    }
                    if (iZzs2 == i7) {
                        long jZzz = zzeyVar.zzz();
                        if (jZzz == 1094921523) {
                            zzarzVar = zzarzVar;
                            i9 = 129;
                        } else if (jZzz == 1161904947) {
                            zzarzVar = zzarzVar;
                            zzetVar = zzetVar;
                            iZzd = iZzd;
                            i9 = 135;
                            iZzg2 = iZzg2;
                        } else if (jZzz == 1094921524) {
                            zzarzVar = zzarzVar;
                            i9 = 172;
                        } else if (jZzz == 1212503619) {
                            i2 = 36;
                            i9 = i2;
                        }
                    } else if (iZzs2 == 106) {
                        zzarzVar = zzarzVar;
                        i9 = 129;
                    } else if (iZzs2 == 122) {
                        zzarzVar = zzarzVar;
                        zzetVar = zzetVar;
                        iZzd = iZzd;
                        i9 = 135;
                        iZzg2 = iZzg2;
                    } else {
                        if (iZzs2 == 127) {
                            int iZzs3 = zzeyVar.zzs();
                            if (iZzs3 == 21) {
                                zzarzVar = zzarzVar;
                                i9 = 172;
                            } else if (iZzs3 == 14) {
                                i2 = 136;
                            } else if (iZzs3 == 33) {
                                i2 = 139;
                            }
                        } else if (iZzs2 == 123) {
                            i2 = 138;
                        } else if (iZzs2 == 10) {
                            String strTrim = zzeyVar.zzK(3, StandardCharsets.UTF_8).trim();
                            iZzs = zzeyVar.zzs();
                            str = strTrim;
                        } else if (iZzs2 == 89) {
                            ArrayList arrayList2 = new ArrayList();
                            while (zzeyVar.zzg() < iZzg2) {
                                int i10 = iZzg2;
                                String strTrim2 = zzeyVar.zzK(3, StandardCharsets.UTF_8).trim();
                                int iZzs4 = zzeyVar.zzs();
                                int i11 = iZzd;
                                byte[] bArr = new byte[4];
                                zzeyVar.zzm(bArr, 0, 4);
                                arrayList2.add(new zzasa(strTrim2, iZzs4, bArr));
                                iZzd = i11;
                                iZzg2 = i10;
                                zzetVar = zzetVar;
                                zzarzVar = zzarzVar;
                            }
                            zzarzVar = zzarzVar;
                            iZzg2 = iZzg2;
                            zzetVar = zzetVar;
                            iZzd = iZzd;
                            arrayList = arrayList2;
                            i9 = 89;
                        } else {
                            zzarzVar = zzarzVar;
                            iZzg2 = iZzg2;
                            zzetVar = zzetVar;
                            iZzd = iZzd;
                            if (iZzs2 == 111) {
                                i9 = 257;
                            }
                        }
                        i9 = i2;
                    }
                    zzeyVar.zzk(iZzg2 - zzeyVar.zzg());
                    iZzd = iZzd;
                    zzetVar = zzetVar;
                    zzarzVar = zzarzVar;
                    i7 = 5;
                }
                zzarz zzarzVar2 = zzarzVar;
                zzet zzetVar2 = zzetVar;
                int i12 = iZzd;
                zzeyVar.zzh(i8);
                zzasb zzasbVar = new zzasb(i9, str, iZzs, arrayList, Arrays.copyOfRange(zzeyVar.zzi(), iZzg, i8));
                if (iZzj == 6 || iZzj == 5) {
                    iZzj = zzasbVar.zza;
                }
                iZzd = i12 - (iZzj3 + 5);
                if (!zzarzVar2.zzk().get(iZzj2)) {
                    zzase zzaseVarZzb = zzarzVar2.zzi().zzb(iZzj, zzasbVar);
                    sparseIntArray.put(iZzj2, iZzj2);
                    sparseArray.put(iZzj2, zzaseVarZzb);
                }
                i5 = 4;
                zzetVar = zzetVar2;
                zzarzVar = zzarzVar2;
                i3 = 3;
                i4 = 13;
                i6 = 12;
            }
            zzarz zzarzVar3 = zzarzVar;
            int size = sparseIntArray.size();
            for (int i13 = 0; i13 < size; i13++) {
                int iKeyAt = sparseIntArray.keyAt(i13);
                int iValueAt = sparseIntArray.valueAt(i13);
                zzarzVar3.zzk().put(iKeyAt, true);
                zzarzVar3.zzl().put(iValueAt, true);
                zzase zzaseVar = (zzase) sparseArray.valueAt(i13);
                if (zzaseVar != null) {
                    zzaseVar.zza(zzfnVar, zzarzVar3.zzm(), new zzasd(iZzt, iKeyAt, 8192));
                    zzarzVar3.zzj().put(iValueAt, zzaseVar);
                }
            }
            zzarzVar3.zzj().remove(this.zze);
            zzarzVar3.zzo(0);
            if (zzarzVar3.zzn() == 0) {
                zzarzVar3.zzm().zzw();
                zzarzVar3.zzp(true);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzarp
    public final void zza(zzfn zzfnVar, zzagr zzagrVar, zzasd zzasdVar) {
    }
}
