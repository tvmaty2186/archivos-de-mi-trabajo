package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import defpackage.v10;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzanx extends zzanv {

    @Nullable
    private zzanw zza;
    private int zzb;
    private boolean zzc;

    @Nullable
    private zzhk zzd;

    @Nullable
    private zzhi zze;

    @Override // com.google.android.gms.internal.ads.zzanv
    public final void zza(boolean z) {
        super.zza(z);
        if (z) {
            this.zza = null;
            this.zzd = null;
            this.zze = null;
        }
        this.zzb = 0;
        this.zzc = false;
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final long zzb(zzey zzeyVar) {
        if ((zzeyVar.zzi()[0] & 1) == 1) {
            return -1L;
        }
        zzanw zzanwVar = this.zza;
        zzanwVar.getClass();
        byte b = zzeyVar.zzi()[0];
        zzhk zzhkVar = zzanwVar.zza;
        zzhj[] zzhjVarArr = zzanwVar.zzd;
        int i2 = zzhjVarArr[(b >> 1) & (255 >>> (8 - zzhl.zza(zzhjVarArr.length + (-1))))].zza ? zzhkVar.zzf : zzhkVar.zze;
        int i3 = this.zzc ? (this.zzb + i2) / 4 : 0;
        if (zzeyVar.zzj() < zzeyVar.zze() + 4) {
            byte[] bArrCopyOf = Arrays.copyOf(zzeyVar.zzi(), zzeyVar.zze() + 4);
            zzeyVar.zzb(bArrCopyOf, bArrCopyOf.length);
        } else {
            zzeyVar.zzf(zzeyVar.zze() + 4);
        }
        long j = i3;
        byte[] bArrZzi = zzeyVar.zzi();
        bArrZzi[zzeyVar.zze() - 4] = (byte) (j & 255);
        bArrZzi[zzeyVar.zze() - 3] = (byte) ((j >>> 8) & 255);
        bArrZzi[zzeyVar.zze() - 2] = (byte) ((j >>> 16) & 255);
        bArrZzi[zzeyVar.zze() - 1] = (byte) ((j >>> 24) & 255);
        this.zzc = true;
        this.zzb = i2;
        return j;
    }

    /* JADX WARN: Code duplicated, block: B:169:0x03d8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:171:0x03da  */
    @Override // com.google.android.gms.internal.ads.zzanv
    public final boolean zzc(zzey zzeyVar, long j, zzant zzantVar) throws IOException {
        zzanw zzanwVar;
        int i2;
        int iZzb;
        int i3;
        if (this.zza != null) {
            zzantVar.zza.getClass();
            return false;
        }
        zzhk zzhkVar = this.zzd;
        int i4 = 1;
        if (zzhkVar != null) {
            int i5 = 4;
            zzhi zzhiVar = this.zze;
            if (zzhiVar == null) {
                this.zze = zzhl.zzb(zzeyVar, true, true);
            } else {
                byte[] bArr = new byte[zzeyVar.zze()];
                System.arraycopy(zzeyVar.zzi(), 0, bArr, 0, zzeyVar.zze());
                int i6 = zzhkVar.zza;
                int i7 = 5;
                zzhl.zzc(5, zzeyVar, false);
                int iZzs = zzeyVar.zzs() + 1;
                zzhh zzhhVar = new zzhh(zzeyVar.zzi());
                zzhhVar.zzc(zzeyVar.zzg() * 8);
                int i8 = 0;
                while (true) {
                    int i9 = 2;
                    int i10 = 16;
                    if (i8 >= iZzs) {
                        int i11 = i4;
                        int i12 = 6;
                        int iZzb2 = zzhhVar.zzb(6) + i11;
                        for (int i13 = 0; i13 < iZzb2; i13++) {
                            if (zzhhVar.zzb(16) != 0) {
                                throw zzat.zzb("placeholder of time domain transforms not zeroed out", null);
                            }
                        }
                        int iZzb3 = zzhhVar.zzb(6) + i11;
                        int i14 = 0;
                        while (true) {
                            int i15 = 3;
                            if (i14 >= iZzb3) {
                                int i16 = 1;
                                int iZzb4 = zzhhVar.zzb(i12) + 1;
                                int i17 = 0;
                                while (i17 < iZzb4) {
                                    if (zzhhVar.zzb(16) > 2) {
                                        throw zzat.zzb("residueType greater than 2 is not decodable", null);
                                    }
                                    zzhhVar.zzc(24);
                                    zzhhVar.zzc(24);
                                    zzhhVar.zzc(24);
                                    int iZzb5 = zzhhVar.zzb(i12) + i16;
                                    int i18 = 8;
                                    zzhhVar.zzc(8);
                                    int[] iArr = new int[iZzb5];
                                    for (int i19 = 0; i19 < iZzb5; i19++) {
                                        iArr[i19] = ((zzhhVar.zza() ? zzhhVar.zzb(5) : 0) * 8) + zzhhVar.zzb(3);
                                    }
                                    int i20 = 0;
                                    while (i20 < iZzb5) {
                                        int i21 = 0;
                                        while (i21 < i18) {
                                            if ((iArr[i20] & (1 << i21)) != 0) {
                                                zzhhVar.zzc(i18);
                                            }
                                            i21++;
                                            i18 = 8;
                                        }
                                        i20++;
                                        i18 = 8;
                                    }
                                    i17++;
                                    i12 = 6;
                                    i16 = 1;
                                }
                                int iZzb6 = zzhhVar.zzb(i12) + 1;
                                for (int i22 = 0; i22 < iZzb6; i22++) {
                                    int iZzb7 = zzhhVar.zzb(16);
                                    if (iZzb7 != 0) {
                                        StringBuilder sb = new StringBuilder(v10.a(iZzb7, 41));
                                        sb.append("mapping type other than 0 not supported: ");
                                        sb.append(iZzb7);
                                        zzeh.zze("VorbisUtil", sb.toString());
                                    } else {
                                        if (zzhhVar.zza()) {
                                            i2 = 1;
                                            iZzb = zzhhVar.zzb(4) + 1;
                                        } else {
                                            i2 = 1;
                                            iZzb = 1;
                                        }
                                        if (zzhhVar.zza()) {
                                            int iZzb8 = zzhhVar.zzb(8) + i2;
                                            for (int i23 = 0; i23 < iZzb8; i23++) {
                                                int i24 = i6 - 1;
                                                zzhhVar.zzc(zzhl.zza(i24));
                                                zzhhVar.zzc(zzhl.zza(i24));
                                            }
                                        }
                                        if (zzhhVar.zzb(2) != 0) {
                                            throw zzat.zzb("to reserved bits must be zero after mapping coupling steps", null);
                                        }
                                        if (iZzb > 1) {
                                            for (int i25 = 0; i25 < i6; i25++) {
                                                zzhhVar.zzc(4);
                                            }
                                        }
                                        for (int i26 = 0; i26 < iZzb; i26++) {
                                            zzhhVar.zzc(8);
                                            zzhhVar.zzc(8);
                                            zzhhVar.zzc(8);
                                        }
                                    }
                                }
                                int iZzb9 = zzhhVar.zzb(6);
                                int i27 = iZzb9 + 1;
                                zzhj[] zzhjVarArr = new zzhj[i27];
                                for (int i28 = 0; i28 < i27; i28++) {
                                    zzhjVarArr[i28] = new zzhj(zzhhVar.zza(), zzhhVar.zzb(16), zzhhVar.zzb(16), zzhhVar.zzb(8));
                                }
                                if (!zzhhVar.zza()) {
                                    throw zzat.zzb("framing bit after modes not set as expected", null);
                                }
                                zzanwVar = new zzanw(zzhkVar, zzhiVar, bArr, zzhjVarArr, zzhl.zza(iZzb9));
                                break;
                            }
                            int iZzb10 = zzhhVar.zzb(i10);
                            if (iZzb10 == 0) {
                                int i29 = 8;
                                zzhhVar.zzc(8);
                                zzhhVar.zzc(16);
                                zzhhVar.zzc(16);
                                zzhhVar.zzc(6);
                                zzhhVar.zzc(8);
                                int iZzb11 = zzhhVar.zzb(4) + 1;
                                int i30 = 0;
                                while (i30 < iZzb11) {
                                    zzhhVar.zzc(i29);
                                    i30++;
                                    i29 = 8;
                                }
                            } else {
                                if (iZzb10 != 1) {
                                    StringBuilder sb2 = new StringBuilder(v10.a(iZzb10, 41));
                                    sb2.append("floor type greater than 1 not decodable: ");
                                    sb2.append(iZzb10);
                                    throw zzat.zzb(sb2.toString(), null);
                                }
                                int iZzb12 = zzhhVar.zzb(5);
                                int[] iArr2 = new int[iZzb12];
                                int i31 = -1;
                                for (int i32 = 0; i32 < iZzb12; i32++) {
                                    int iZzb13 = zzhhVar.zzb(4);
                                    iArr2[i32] = iZzb13;
                                    if (iZzb13 > i31) {
                                        i31 = iZzb13;
                                    }
                                }
                                int i33 = i31 + 1;
                                int[] iArr3 = new int[i33];
                                int i34 = 0;
                                while (i34 < i33) {
                                    iArr3[i34] = zzhhVar.zzb(i15) + 1;
                                    int iZzb14 = zzhhVar.zzb(2);
                                    if (iZzb14 > 0) {
                                        i3 = 8;
                                        zzhhVar.zzc(8);
                                    } else {
                                        i3 = 8;
                                    }
                                    int i35 = i33;
                                    int i36 = 0;
                                    for (int i37 = 1; i36 < (i37 << iZzb14); i37 = 1) {
                                        zzhhVar.zzc(i3);
                                        i36++;
                                        i3 = 8;
                                    }
                                    i34++;
                                    i33 = i35;
                                    i15 = 3;
                                }
                                zzhhVar.zzc(2);
                                int iZzb15 = zzhhVar.zzb(4);
                                int i38 = 0;
                                int i39 = 0;
                                for (int i40 = 0; i40 < iZzb12; i40++) {
                                    i38 += iArr3[iArr2[i40]];
                                    while (i39 < i38) {
                                        zzhhVar.zzc(iZzb15);
                                        i39++;
                                    }
                                }
                            }
                            i14++;
                            i12 = 6;
                            i10 = 16;
                        }
                    } else {
                        if (zzhhVar.zzb(24) != 5653314) {
                            int iZzd = zzhhVar.zzd();
                            StringBuilder sb3 = new StringBuilder(String.valueOf(iZzd).length() + 55);
                            sb3.append("expected code book to start with [0x56, 0x43, 0x42] at ");
                            sb3.append(iZzd);
                            throw zzat.zzb(sb3.toString(), null);
                        }
                        int iZzb16 = zzhhVar.zzb(16);
                        int iZzb17 = zzhhVar.zzb(24);
                        if (zzhhVar.zza()) {
                            zzhhVar.zzc(i7);
                            for (int iZzb18 = 0; iZzb18 < iZzb17; iZzb18 += zzhhVar.zzb(zzhl.zza(iZzb17 - iZzb18))) {
                            }
                        } else {
                            boolean zZza = zzhhVar.zza();
                            for (int i41 = 0; i41 < iZzb17; i41++) {
                                if (!zZza) {
                                    zzhhVar.zzc(i7);
                                } else if (zzhhVar.zza()) {
                                    zzhhVar.zzc(i7);
                                }
                            }
                        }
                        int i42 = i5;
                        int iZzb19 = zzhhVar.zzb(i42);
                        if (iZzb19 > 2) {
                            StringBuilder sb4 = new StringBuilder(String.valueOf(iZzb19).length() + 42);
                            sb4.append("lookup type greater than 2 not decodable: ");
                            sb4.append(iZzb19);
                            throw zzat.zzb(sb4.toString(), null);
                        }
                        if (iZzb19 != i4) {
                            if (iZzb19 != 2) {
                                i4 = i4;
                            }
                            i8++;
                            i4 = i4;
                            i5 = 4;
                            i7 = 5;
                        } else {
                            i9 = iZzb19;
                        }
                        zzhhVar.zzc(32);
                        zzhhVar.zzc(32);
                        int iZzb20 = zzhhVar.zzb(i42) + i4;
                        zzhhVar.zzc(i4);
                        zzhhVar.zzc((int) ((i9 == i4 ? iZzb16 != 0 ? (long) Math.floor(Math.pow(iZzb17, 1.0d / ((double) iZzb16))) : 0L : ((long) iZzb16) * ((long) iZzb17)) * ((long) iZzb20)));
                        i8++;
                        i4 = i4;
                        i5 = 4;
                        i7 = 5;
                    }
                }
            }
            this.zza = zzanwVar;
            if (zzanwVar == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            zzhk zzhkVar2 = zzanwVar.zza;
            arrayList.add(zzhkVar2.zzg);
            arrayList.add(zzanwVar.zzc);
            zzap zzapVarZzb = zzaic.zzb(zzgzb.zzq(zzanwVar.zzb.zza));
            zzt zztVar = new zzt();
            zztVar.zzn("audio/ogg");
            zztVar.zzo(MimeTypes.AUDIO_VORBIS);
            zztVar.zzi(zzhkVar2.zzd);
            zztVar.zzj(zzhkVar2.zzc);
            zztVar.zzH(zzhkVar2.zza);
            zztVar.zzJ(zzhkVar2.zzb);
            zztVar.zzr(arrayList);
            zztVar.zzl(zzapVarZzb);
            zzantVar.zza = zztVar.zzQ();
            return true;
        }
        zzhl.zzc(1, zzeyVar, false);
        int iZzI = zzeyVar.zzI();
        int iZzs2 = zzeyVar.zzs();
        int iZzI2 = zzeyVar.zzI();
        int iZzC = zzeyVar.zzC();
        int i43 = iZzC <= 0 ? -1 : iZzC;
        int iZzC2 = zzeyVar.zzC();
        int i44 = iZzC2 <= 0 ? -1 : iZzC2;
        int iZzC3 = zzeyVar.zzC();
        int i45 = iZzC3 <= 0 ? -1 : iZzC3;
        int iZzs3 = zzeyVar.zzs();
        this.zzd = new zzhk(iZzI, iZzs2, iZzI2, i43, i44, i45, (int) Math.pow(2.0d, iZzs3 & 15), (int) Math.pow(2.0d, (iZzs3 & PsExtractor.VIDEO_STREAM_MASK) >> 4), 1 == (zzeyVar.zzs() & 1), Arrays.copyOf(zzeyVar.zzi(), zzeyVar.zze()));
        zzanwVar = null;
        this.zza = zzanwVar;
        if (zzanwVar == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        zzhk zzhkVar3 = zzanwVar.zza;
        arrayList2.add(zzhkVar3.zzg);
        arrayList2.add(zzanwVar.zzc);
        zzap zzapVarZzb2 = zzaic.zzb(zzgzb.zzq(zzanwVar.zzb.zza));
        zzt zztVar2 = new zzt();
        zztVar2.zzn("audio/ogg");
        zztVar2.zzo(MimeTypes.AUDIO_VORBIS);
        zztVar2.zzi(zzhkVar3.zzd);
        zztVar2.zzj(zzhkVar3.zzc);
        zztVar2.zzH(zzhkVar3.zza);
        zztVar2.zzJ(zzhkVar3.zzb);
        zztVar2.zzr(arrayList2);
        zztVar2.zzl(zzapVarZzb2);
        zzantVar.zza = zztVar2.zzQ();
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzanv
    public final void zzj(long j) {
        super.zzj(j);
        this.zzc = j != 0;
        zzhk zzhkVar = this.zzd;
        this.zzb = zzhkVar != null ? zzhkVar.zze : 0;
    }
}
