package com.google.android.gms.internal.ads;

import android.util.LongSparseArray;
import android.util.Pair;
import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzakz {
    public byte[] zzO;
    public zzaib zzV;
    public boolean zzX;
    public zzaia zzZ;
    public boolean zza;
    public zzv zzaa;
    public int zzab;
    private int zzac;
    private boolean zzad;
    private boolean zzae;
    public String zzb;
    public String zzc;
    public int zzd;
    public long zze;
    public int zzf;
    public int zzg;
    public int zzh;
    public boolean zzi;
    public byte[] zzj;
    public zzahz zzk;
    public byte[] zzl;
    public zzq zzm;
    public int zzn = -1;
    public int zzo = -1;
    public int zzp = -1;
    public int zzq = -1;
    public int zzr = -1;
    public int zzs = 0;
    public int zzt = -1;
    public float zzu = 0.0f;
    public float zzv = 0.0f;
    public float zzw = 0.0f;
    public byte[] zzx = null;
    public int zzy = -1;
    public int zzz = -1;
    public int zzA = -1;
    public int zzB = -1;
    public int zzC = 1000;
    public int zzD = 200;
    public float zzE = -1.0f;
    public float zzF = -1.0f;
    public float zzG = -1.0f;
    public float zzH = -1.0f;
    public float zzI = -1.0f;
    public float zzJ = -1.0f;
    public float zzK = -1.0f;
    public float zzL = -1.0f;
    public float zzM = -1.0f;
    public float zzN = -1.0f;
    public int zzP = 1;
    public int zzQ = -1;
    public int zzR = -1;
    public int zzS = 8000;
    public long zzT = 0;
    public long zzU = 0;
    public boolean zzW = false;
    public boolean zzY = true;
    private String zzaf = "eng";

    private static Pair zzh(zzey zzeyVar) throws zzat {
        try {
            zzeyVar.zzk(16);
            long jZzA = zzeyVar.zzA();
            if (jZzA == 1482049860) {
                return new Pair("video/divx", null);
            }
            if (jZzA == 859189832) {
                return new Pair(MimeTypes.VIDEO_H263, null);
            }
            if (jZzA != 826496599) {
                zzeh.zzc("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                return new Pair(MimeTypes.VIDEO_UNKNOWN, null);
            }
            int iZzg = zzeyVar.zzg() + 20;
            byte[] bArrZzi = zzeyVar.zzi();
            while (true) {
                int length = bArrZzi.length;
                if (iZzg >= length - 4) {
                    throw zzat.zzb("Failed to find FourCC VC1 initialization data", null);
                }
                int i2 = iZzg + 1;
                if (bArrZzi[iZzg] == 0 && bArrZzi[i2] == 0 && bArrZzi[iZzg + 2] == 1 && bArrZzi[iZzg + 3] == 15) {
                    return new Pair(MimeTypes.VIDEO_VC1, Collections.singletonList(Arrays.copyOfRange(bArrZzi, iZzg, length)));
                }
                iZzg = i2;
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzat.zzb("Error parsing FourCC private data", null);
        }
    }

    private static List zzi(byte[] bArr) throws zzat {
        int i2;
        int i3;
        try {
            if (bArr[0] != 2) {
                throw zzat.zzb("Error parsing vorbis codec private", null);
            }
            int i4 = 0;
            int i5 = 1;
            while (true) {
                int i6 = bArr[i5];
                i5++;
                i2 = i6 & 255;
                if (i2 != 255) {
                    break;
                }
                i4 += 255;
            }
            int i7 = i4 + i2;
            int i8 = 0;
            while (true) {
                int i9 = bArr[i5];
                i5++;
                i3 = i9 & 255;
                if (i3 != 255) {
                    break;
                }
                i8 += 255;
            }
            int i10 = i8 + i3;
            if (bArr[i5] != 1) {
                throw zzat.zzb("Error parsing vorbis codec private", null);
            }
            byte[] bArr2 = new byte[i7];
            System.arraycopy(bArr, i5, bArr2, 0, i7);
            int i11 = i5 + i7;
            if (bArr[i11] != 3) {
                throw zzat.zzb("Error parsing vorbis codec private", null);
            }
            int i12 = i11 + i10;
            if (bArr[i12] != 5) {
                throw zzat.zzb("Error parsing vorbis codec private", null);
            }
            int length = bArr.length - i12;
            byte[] bArr3 = new byte[length];
            System.arraycopy(bArr, i12, bArr3, 0, length);
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(bArr2);
            arrayList.add(bArr3);
            return arrayList;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzat.zzb("Error parsing vorbis codec private", null);
        }
    }

    private final boolean zzj(zzey zzeyVar) throws zzat {
        try {
            int iZzu = zzeyVar.zzu();
            if (iZzu == 1) {
                return true;
            }
            if (iZzu == 65534) {
                zzeyVar.zzh(20);
                int iZzI = zzeyVar.zzI();
                if (zzfx.zza(iZzI, this.zzP)) {
                    this.zzR = zzfx.zzb(iZzI);
                }
                if (zzeyVar.zzD() == zzala.zzf.getMostSignificantBits() && zzeyVar.zzD() == zzala.zzf.getLeastSignificantBits()) {
                    return true;
                }
            }
            return false;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw zzat.zzb("Error parsing MS/ACM codec private", null);
        }
    }

    private final byte[] zzk(String str) throws zzat {
        byte[] bArr = this.zzl;
        if (bArr != null) {
            return bArr;
        }
        throw zzat.zzb("Missing CodecPrivate for codec ".concat(String.valueOf(str)), null);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:110:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:195:0x0498  */
    /* JADX WARN: Code duplicated, block: B:198:0x04b0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:202:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:203:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:206:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:207:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:209:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:211:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:213:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:216:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:218:0x0503  */
    /* JADX WARN: Code duplicated, block: B:221:0x050a  */
    /* JADX WARN: Code duplicated, block: B:224:0x0518  */
    /* JADX WARN: Code duplicated, block: B:226:0x051b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:227:0x051d  */
    /* JADX WARN: Code duplicated, block: B:228:0x051f  */
    /* JADX WARN: Code duplicated, block: B:229:0x0521  */
    /* JADX WARN: Code duplicated, block: B:232:0x052a  */
    /* JADX WARN: Code duplicated, block: B:234:0x0532  */
    /* JADX WARN: Code duplicated, block: B:238:0x053a  */
    /* JADX WARN: Code duplicated, block: B:240:0x053e  */
    /* JADX WARN: Code duplicated, block: B:241:0x0541  */
    /* JADX WARN: Code duplicated, block: B:244:0x0548  */
    /* JADX WARN: Code duplicated, block: B:264:0x0608  */
    /* JADX WARN: Code duplicated, block: B:267:0x0629  */
    /* JADX WARN: Code duplicated, block: B:270:0x0644  */
    /* JADX WARN: Code duplicated, block: B:273:0x0649  */
    /* JADX WARN: Code duplicated, block: B:291:0x0695  */
    /* JADX WARN: Code duplicated, block: B:293:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:295:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:310:0x06e5  */
    /* JADX WARN: Code duplicated, block: B:315:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:316:0x0701  */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0300, code lost:
    
        if (r2 == 0) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0307, code lost:
    
        r4 = r1;
        r1 = r2;
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x031f, code lost:
    
        if (r2 == 0) goto L146;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void zza(int r25) throws com.google.android.gms.internal.ads.zzat {
        /*
            Method dump skipped, instruction units count: 2052
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzakz.zza(int):void");
    }

    public final /* synthetic */ void zzb(SparseArray sparseArray, long j, long j2, long j3) {
        char c;
        long j4;
        long jZza;
        long jZza2;
        long j5;
        zzap zzapVarZzg;
        if (this.zzf != 2) {
            return;
        }
        List list = (List) sparseArray.get(this.zzd);
        if (this.zzae || list == null || list.isEmpty()) {
            return;
        }
        if (list.isEmpty()) {
            c = 0;
            jZza = C.TIME_UNSET;
            j4 = C.TIME_UNSET;
        } else {
            int iMin = Math.min(list.size(), 20);
            double d = 0.0d;
            int i2 = -1;
            int i3 = 0;
            while (i3 < iMin) {
                zzakx zzakxVar = (zzakx) list.get(i3);
                if (zzakxVar.zza() > 10000000) {
                    break;
                }
                int i4 = i3 + 1;
                if (i3 < list.size() - 1) {
                    zzakx zzakxVar2 = (zzakx) list.get(i4);
                    long jZzb = zzakxVar2.zzb() + zzakxVar2.zzc();
                    long jZzb2 = zzakxVar.zzb() + zzakxVar.zzc();
                    jZza2 = zzakxVar2.zza() - zzakxVar.zza();
                    j5 = jZzb - jZzb2;
                } else {
                    long jZzb3 = zzakxVar.zzb() + zzakxVar.zzc();
                    jZza2 = j - zzakxVar.zza();
                    j5 = (j2 + j3) - jZzb3;
                }
                long j6 = jZza2;
                if (j6 > 0) {
                    double d2 = j5 / j6;
                    if (d2 > d) {
                        i2 = i3;
                        d = d2;
                    }
                }
                i3 = i4;
            }
            c = 0;
            j4 = C.TIME_UNSET;
            jZza = i2 == -1 ? -9223372036854775807L : ((zzakx) list.get(i2)).zza();
        }
        if (jZza != j4) {
            zzv zzvVar = this.zzaa;
            zzvVar.getClass();
            zzap zzapVar = zzvVar.zzl;
            zzajr zzajrVar = new zzajr(jZza);
            if (zzapVar == null) {
                zzao[] zzaoVarArr = new zzao[1];
                zzaoVarArr[c] = zzajrVar;
                zzapVarZzg = new zzap(j4, zzaoVarArr);
            } else {
                zzao[] zzaoVarArr2 = new zzao[1];
                zzaoVarArr2[c] = zzajrVar;
                zzapVarZzg = zzapVar.zzg(zzaoVarArr2);
            }
            zzt zztVarZza = this.zzaa.zza();
            zztVarZza.zzl(zzapVarZzg);
            this.zzaa = zztVarZza.zzQ();
            this.zzae = true;
        }
    }

    public final /* synthetic */ void zzc(LongSparseArray longSparseArray) {
        if (this.zzad || longSparseArray.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(longSparseArray.size());
        for (int i2 = 0; i2 < longSparseArray.size(); i2++) {
            zzaku zzakuVar = (zzaku) longSparseArray.valueAt(i2);
            long j = zzakuVar.zze;
            if (j == 0 || j == this.zze) {
                zzajm zzajmVar = new zzajm();
                zzajmVar.zza(zzfq.zzr(zzakuVar.zzb));
                zzajmVar.zzb(zzfq.zzr(zzakuVar.zzc));
                zzajmVar.zzc(zzakuVar.zzd);
                if (zzakuVar.zzf != null) {
                    zzajmVar.zzd(new zzx(zzakuVar.zzg, zzakuVar.zzf));
                }
                arrayList.add(zzajmVar.zze());
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        zzv zzvVar = this.zzaa;
        zzvVar.getClass();
        zzt zztVarZza = zzvVar.zza();
        zzap zzapVar = zzvVar.zzl;
        zztVarZza.zzl(zzapVar != null ? zzapVar.zzg((zzao[]) arrayList.toArray(new zzajn[0])) : new zzap(arrayList));
        this.zzaa = zztVarZza.zzQ();
        this.zzad = true;
    }

    public final /* synthetic */ void zzd() {
        this.zzZ.getClass();
    }

    public final /* synthetic */ int zze() {
        return this.zzac;
    }

    public final /* synthetic */ void zzf(int i2) {
        this.zzac = i2;
    }

    public final /* synthetic */ void zzg(String str) {
        this.zzaf = str;
    }
}
