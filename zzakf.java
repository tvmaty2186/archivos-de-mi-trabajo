package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import defpackage.k5c;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzakf {
    public static final zzakc zza = zzakd.zza;

    public static boolean zza(int i2) {
        return i2 >= 2 && i2 <= 4;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:55:0x0109  */
    /* JADX WARN: Code duplicated, block: B:61:0x0113 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:0x0103 A[SYNTHETIC] */
    @Nullable
    public static final zzap zzb(byte[] bArr, int i2, zzakc zzakcVar, zzajq zzajqVar) {
        zzake zzakeVar;
        int i3;
        boolean zZzb;
        int iZzc;
        zzakg zzakgVarZzd;
        ArrayList arrayList = new ArrayList();
        zzey zzeyVar = new zzey(bArr, i2);
        boolean z = false;
        if (zzeyVar.zzd() < 10) {
            zzeh.zzc("Id3Decoder", "Data too short to be an ID3 tag");
        } else {
            int iZzx = zzeyVar.zzx();
            if (iZzx != 4801587) {
                zzeh.zzc("Id3Decoder", "Unexpected first three bytes of ID3 tag header: 0x".concat(String.format("%06X", Integer.valueOf(iZzx))));
            } else {
                int iZzs = zzeyVar.zzs();
                if (zza(iZzs)) {
                    zzeyVar.zzk(1);
                    int iZzs2 = zzeyVar.zzs();
                    int iZzG = zzeyVar.zzG();
                    if (iZzs == 2) {
                        if ((iZzs2 & 64) != 0) {
                            zzeh.zzc("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                        }
                        if (zzakeVar == null) {
                            return null;
                        }
                        int iZzg = zzeyVar.zzg();
                        i3 = zzakeVar.zza() == 2 ? 6 : 10;
                        zZzb = zzakeVar.zzb();
                        iZzc = zzakeVar.zzc();
                        if (zZzb) {
                            iZzc = zzf(zzeyVar, zzakeVar.zzc());
                        }
                        zzeyVar.zzf(iZzg + iZzc);
                        if (!zzc(zzeyVar, zzakeVar.zza(), i3, false)) {
                            if (zzakeVar.zza() == 4 || !zzc(zzeyVar, 4, i3, true)) {
                                int iZza = zzakeVar.zza();
                                k5c.v(new StringBuilder(String.valueOf(iZza).length() + 45), "Failed to validate ID3 tag with majorVersion=", iZza, "Id3Decoder");
                                return null;
                            }
                            z = true;
                        }
                        while (zzeyVar.zzd() >= i3) {
                            zzakgVarZzd = zzd(zzakeVar.zza(), zzeyVar, z, i3, zzakcVar);
                            if (zzakgVarZzd != null) {
                                arrayList.add(zzakgVarZzd);
                            }
                        }
                        return new zzap(arrayList);
                    }
                    if (iZzs == 3) {
                        if ((iZzs2 & 64) != 0) {
                            int iZzB = zzeyVar.zzB();
                            zzeyVar.zzk(iZzB);
                            iZzG -= iZzB + 4;
                        }
                    } else if (iZzs == 4) {
                        if ((iZzs2 & 64) != 0) {
                            int iZzG2 = zzeyVar.zzG();
                            zzeyVar.zzk(iZzG2 - 4);
                            iZzG -= iZzG2;
                        }
                        if ((iZzs2 & 16) != 0) {
                            iZzG -= 10;
                        }
                        iZzs = 4;
                    }
                    zzakeVar = new zzake(iZzs, iZzs < 4 && (iZzs2 & 128) != 0, iZzG);
                    if (zzakeVar == null) {
                        return null;
                    }
                    int iZzg2 = zzeyVar.zzg();
                    if (zzakeVar.zza() == 2) {
                    }
                    zZzb = zzakeVar.zzb();
                    iZzc = zzakeVar.zzc();
                    if (zZzb) {
                        iZzc = zzf(zzeyVar, zzakeVar.zzc());
                    }
                    zzeyVar.zzf(iZzg2 + iZzc);
                    if (!zzc(zzeyVar, zzakeVar.zza(), i3, false)) {
                        if (zzakeVar.zza() == 4) {
                        }
                        int iZza2 = zzakeVar.zza();
                        k5c.v(new StringBuilder(String.valueOf(iZza2).length() + 45), "Failed to validate ID3 tag with majorVersion=", iZza2, "Id3Decoder");
                        return null;
                    }
                    while (zzeyVar.zzd() >= i3) {
                        zzakgVarZzd = zzd(zzakeVar.zza(), zzeyVar, z, i3, zzakcVar);
                        if (zzakgVarZzd != null) {
                            arrayList.add(zzakgVarZzd);
                        }
                    }
                    return new zzap(arrayList);
                }
                k5c.v(new StringBuilder(String.valueOf(iZzs).length() + 46), "Skipped ID3 tag with unsupported majorVersion=", iZzs, "Id3Decoder");
            }
        }
        zzakeVar = null;
        if (zzakeVar == null) {
            return null;
        }
        int iZzg3 = zzeyVar.zzg();
        if (zzakeVar.zza() == 2) {
        }
        zZzb = zzakeVar.zzb();
        iZzc = zzakeVar.zzc();
        if (zZzb) {
            iZzc = zzf(zzeyVar, zzakeVar.zzc());
        }
        zzeyVar.zzf(iZzg3 + iZzc);
        if (!zzc(zzeyVar, zzakeVar.zza(), i3, false)) {
            if (zzakeVar.zza() == 4) {
            }
            int iZza3 = zzakeVar.zza();
            k5c.v(new StringBuilder(String.valueOf(iZza3).length() + 45), "Failed to validate ID3 tag with majorVersion=", iZza3, "Id3Decoder");
            return null;
        }
        while (zzeyVar.zzd() >= i3) {
            zzakgVarZzd = zzd(zzakeVar.zza(), zzeyVar, z, i3, zzakcVar);
            if (zzakgVarZzd != null) {
                arrayList.add(zzakgVarZzd);
            }
        }
        return new zzap(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x006d A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:3:0x0008, B:7:0x0015, B:20:0x0040, B:23:0x004b, B:25:0x006d, B:29:0x0073, B:41:0x008f, B:42:0x0091, B:45:0x0097, B:48:0x00a1, B:31:0x007d, B:35:0x0084, B:10:0x0025), top: B:54:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x0071  */
    /* JADX WARN: Code duplicated, block: B:28:0x0072  */
    /* JADX WARN: Code duplicated, block: B:30:0x007b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x007d A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:3:0x0008, B:7:0x0015, B:20:0x0040, B:23:0x004b, B:25:0x006d, B:29:0x0073, B:41:0x008f, B:42:0x0091, B:45:0x0097, B:48:0x00a1, B:31:0x007d, B:35:0x0084, B:10:0x0025), top: B:54:0x0008 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0081  */
    /* JADX WARN: Code duplicated, block: B:34:0x0083  */
    /* JADX WARN: Code duplicated, block: B:37:0x0088  */
    /* JADX WARN: Code duplicated, block: B:38:0x0089  */
    /* JADX WARN: Code duplicated, block: B:39:0x008b  */
    /* JADX WARN: Code duplicated, block: B:41:0x008f A[Catch: all -> 0x0022, TryCatch #0 {all -> 0x0022, blocks: (B:3:0x0008, B:7:0x0015, B:20:0x0040, B:23:0x004b, B:25:0x006d, B:29:0x0073, B:41:0x008f, B:42:0x0091, B:45:0x0097, B:48:0x00a1, B:31:0x007d, B:35:0x0084, B:10:0x0025), top: B:54:0x0008 }] */
    private static boolean zzc(zzey zzeyVar, int i2, int i3, boolean z) {
        boolean z2;
        int iZzx;
        long jZzx;
        int iZzt;
        int i4;
        int iZzg = zzeyVar.zzg();
        while (true) {
            try {
                z2 = true;
                z2 = true;
                int i5 = 1;
                int i6 = 1;
                if (zzeyVar.zzd() >= i3) {
                    if (i2 >= 3) {
                        iZzx = zzeyVar.zzB();
                        jZzx = zzeyVar.zzz();
                        iZzt = zzeyVar.zzt();
                    } else {
                        iZzx = zzeyVar.zzx();
                        jZzx = zzeyVar.zzx();
                        iZzt = 0;
                    }
                    if (iZzx != 0 || jZzx != 0 || iZzt != 0) {
                        if (i2 != 4 || z) {
                            if (i2 == 4) {
                                if ((iZzt & 64) != 0) {
                                    i5 = 0;
                                }
                                int i7 = i5;
                                i6 = iZzt & 1;
                                i4 = i7;
                            } else if (i2 == 3) {
                                if ((iZzt & 32) != 0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                if ((iZzt & 128) != 0) {
                                    i6 = 0;
                                }
                            } else {
                                i4 = 0;
                                i6 = 0;
                            }
                            if (i6 != 0) {
                                i4 += 4;
                            }
                            if (jZzx >= i4 && zzeyVar.zzd() >= jZzx) {
                                zzeyVar.zzk((int) jZzx);
                            }
                        } else if ((8421504 & jZzx) == 0) {
                            long j = ((jZzx >> 16) & 255) << 14;
                            jZzx = ((jZzx >> 24) << 21) | j | (jZzx & 255) | (((jZzx >> 8) & 255) << 7);
                            if (i2 == 4) {
                                if ((iZzt & 64) != 0) {
                                    i5 = 0;
                                }
                                int i8 = i5;
                                i6 = iZzt & 1;
                                i4 = i8;
                            } else if (i2 == 3) {
                                if ((iZzt & 32) != 0) {
                                    i4 = 1;
                                } else {
                                    i4 = 0;
                                }
                                if ((iZzt & 128) != 0) {
                                    i6 = 0;
                                }
                            } else {
                                i4 = 0;
                                i6 = 0;
                            }
                            if (i6 != 0) {
                                i4 += 4;
                            }
                            if (jZzx >= i4) {
                                zzeyVar.zzk((int) jZzx);
                            }
                        }
                        z2 = false;
                        break;
                    }
                    break;
                }
                break;
            } catch (Throwable th) {
                zzeyVar.zzh(iZzg);
                throw th;
            }
        }
        zzeyVar.zzh(iZzg);
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:146:0x0278  */
    /* JADX WARN: Code duplicated, block: B:148:0x027c  */
    /* JADX WARN: Code duplicated, block: B:152:0x0283  */
    /* JADX WARN: Code duplicated, block: B:153:0x0287  */
    /* JADX WARN: Code duplicated, block: B:155:0x028d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x02a7 A[Catch: all -> 0x013e, Exception -> 0x0262, OutOfMemoryError -> 0x0267, TRY_LEAVE, TryCatch #7 {all -> 0x013e, blocks: (B:82:0x0110, B:92:0x014c, B:95:0x0153, B:107:0x0185, B:110:0x01b7, B:118:0x01e3, B:132:0x0218, B:134:0x022f, B:158:0x0293, B:160:0x02a7, B:162:0x02ae, B:174:0x02ef, B:170:0x02cf, B:172:0x02e9, B:187:0x032b, B:194:0x036e, B:197:0x0397, B:201:0x03ab, B:205:0x03b8, B:206:0x03be, B:208:0x03c4, B:210:0x03cb, B:212:0x03d0, B:220:0x03f6, B:224:0x0421, B:226:0x042c, B:227:0x0461, B:228:0x046e, B:230:0x0474, B:232:0x047b, B:233:0x047f, B:237:0x0495, B:244:0x04a6, B:246:0x04d0, B:247:0x04df, B:248:0x04ea), top: B:261:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:164:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:170:0x02cf A[Catch: all -> 0x013e, Exception -> 0x02c9, OutOfMemoryError -> 0x02cc, TryCatch #7 {all -> 0x013e, blocks: (B:82:0x0110, B:92:0x014c, B:95:0x0153, B:107:0x0185, B:110:0x01b7, B:118:0x01e3, B:132:0x0218, B:134:0x022f, B:158:0x0293, B:160:0x02a7, B:162:0x02ae, B:174:0x02ef, B:170:0x02cf, B:172:0x02e9, B:187:0x032b, B:194:0x036e, B:197:0x0397, B:201:0x03ab, B:205:0x03b8, B:206:0x03be, B:208:0x03c4, B:210:0x03cb, B:212:0x03d0, B:220:0x03f6, B:224:0x0421, B:226:0x042c, B:227:0x0461, B:228:0x046e, B:230:0x0474, B:232:0x047b, B:233:0x047f, B:237:0x0495, B:244:0x04a6, B:246:0x04d0, B:247:0x04df, B:248:0x04ea), top: B:261:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:172:0x02e9 A[Catch: all -> 0x013e, Exception -> 0x02c9, OutOfMemoryError -> 0x02cc, TryCatch #7 {all -> 0x013e, blocks: (B:82:0x0110, B:92:0x014c, B:95:0x0153, B:107:0x0185, B:110:0x01b7, B:118:0x01e3, B:132:0x0218, B:134:0x022f, B:158:0x0293, B:160:0x02a7, B:162:0x02ae, B:174:0x02ef, B:170:0x02cf, B:172:0x02e9, B:187:0x032b, B:194:0x036e, B:197:0x0397, B:201:0x03ab, B:205:0x03b8, B:206:0x03be, B:208:0x03c4, B:210:0x03cb, B:212:0x03d0, B:220:0x03f6, B:224:0x0421, B:226:0x042c, B:227:0x0461, B:228:0x046e, B:230:0x0474, B:232:0x047b, B:233:0x047f, B:237:0x0495, B:244:0x04a6, B:246:0x04d0, B:247:0x04df, B:248:0x04ea), top: B:261:0x00fc }] */
    /* JADX WARN: Code duplicated, block: B:173:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:178:0x031b  */
    /* JADX WARN: Code duplicated, block: B:188:0x0362 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:189:0x0364  */
    /* JADX WARN: Code duplicated, block: B:214:0x03ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:215:0x03ec  */
    /* JADX WARN: Code duplicated, block: B:238:0x049a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:239:0x049c  */
    /* JADX WARN: Code duplicated, block: B:255:0x050b  */
    @Nullable
    private static zzakg zzd(int i2, zzey zzeyVar, boolean z, int i3, @Nullable zzakc zzakcVar) {
        int iZzH;
        int i4;
        int i5;
        boolean z2;
        boolean z3;
        zzakg zzakgVar;
        int i6;
        zzakg zzajxVar;
        zzakg zzakjVar;
        zzakg zzakaVar;
        byte[] bArr;
        int iZzj;
        String strZza;
        String strConcat;
        int iZzs = zzeyVar.zzs();
        int iZzs2 = zzeyVar.zzs();
        int iZzs3 = zzeyVar.zzs();
        int i7 = 0;
        int iZzs4 = i2 >= 3 ? zzeyVar.zzs() : 0;
        if (i2 == 4) {
            iZzH = zzeyVar.zzH();
            if (!z) {
                iZzH = ((iZzH >> 24) << 21) | (iZzH & 255) | (((iZzH >> 8) & 255) << 7) | (((iZzH >> 16) & 255) << 14);
            }
        } else {
            iZzH = i2 == 3 ? zzeyVar.zzH() : zzeyVar.zzx();
        }
        int iZzt = i2 >= 3 ? zzeyVar.zzt() : 0;
        if (iZzs == 0 && iZzs2 == 0 && iZzs3 == 0 && iZzs4 == 0 && iZzH == 0 && iZzt == 0) {
            zzeyVar.zzh(zzeyVar.zze());
            return null;
        }
        int iZzg = zzeyVar.zzg() + iZzH;
        String str = "Id3Decoder";
        if (iZzg > zzeyVar.zze()) {
            zzeh.zzc("Id3Decoder", "Frame size exceeds remaining tag data");
            zzeyVar.zzh(zzeyVar.zze());
            return null;
        }
        if (zzakcVar != null) {
            zzeyVar.zzh(iZzg);
            return null;
        }
        if (i2 == 3) {
            int i8 = iZzt & 64;
            i4 = (iZzt & 128) != 0 ? 1 : 0;
            iZzs = 0;
            z3 = i8 != 0;
            z2 = (iZzt & 32) != 0;
            i5 = i4;
        } else if (i2 == 4) {
            boolean z4 = (iZzt & 64) != 0;
            int i9 = (iZzt & 8) != 0 ? 1 : 0;
            z3 = (iZzt & 4) != 0;
            iZzs = (iZzt & 2) != 0 ? 1 : 0;
            i5 = iZzt & 1;
            int i10 = i9;
            z2 = z4;
            i4 = i10;
        } else {
            i4 = 0;
            i5 = 0;
            z2 = false;
            z3 = false;
            iZzs = 0;
        }
        if (i4 != 0 || z3) {
            zzeh.zzc("Id3Decoder", "Skipping unsupported compressed or encrypted frame");
            zzeyVar.zzh(iZzg);
            return null;
        }
        if (z2) {
            zzeyVar.zzk(1);
            iZzH--;
        }
        if (i5 != 0) {
            zzeyVar.zzk(4);
            iZzH -= 4;
        }
        if (iZzs != 0) {
            iZzH = zzf(zzeyVar, iZzH);
        }
        try {
            try {
                if (iZzs == 84 && iZzs2 == 88 && iZzs3 == 88 && (i2 == 2 || iZzs4 == 88)) {
                    if (iZzH <= 0) {
                        iZzs = iZzs;
                        str = "Id3Decoder";
                        zzakaVar = null;
                    } else {
                        int iZzs5 = zzeyVar.zzs();
                        int i11 = iZzH - 1;
                        byte[] bArr2 = new byte[i11];
                        zzeyVar.zzm(bArr2, 0, i11);
                        int iZzi = zzi(bArr2, 0, iZzs5);
                        zzakaVar = new zzakl("TXXX", new String(bArr2, 0, iZzi, zzg(iZzs5)), zze(bArr2, iZzs5, iZzi + zzk(iZzs5)));
                        str = "Id3Decoder";
                    }
                } else if (iZzs == 84) {
                    String strZzh = zzh(i2, 84, iZzs2, iZzs3, iZzs4);
                    if (iZzH <= 0) {
                        iZzs = iZzs;
                        str = "Id3Decoder";
                        zzakaVar = null;
                    } else {
                        int iZzs6 = zzeyVar.zzs();
                        int i12 = iZzH - 1;
                        byte[] bArr3 = new byte[i12];
                        zzeyVar.zzm(bArr3, 0, i12);
                        zzakaVar = new zzakl(strZzh, null, zze(bArr3, iZzs6, 0));
                        str = "Id3Decoder";
                    }
                } else {
                    if (iZzs == 87) {
                        if (iZzs2 != 88 || iZzs3 != 88 || (i2 != 2 && iZzs4 != 88)) {
                            i6 = 87;
                        }
                        if (iZzH <= 0) {
                            iZzs = iZzs;
                            str = "Id3Decoder";
                            zzakaVar = null;
                        } else {
                            int iZzs7 = zzeyVar.zzs();
                            int i13 = iZzH - 1;
                            byte[] bArr4 = new byte[i13];
                            zzeyVar.zzm(bArr4, 0, i13);
                            int iZzi2 = zzi(bArr4, 0, iZzs7);
                            String str2 = new String(bArr4, 0, iZzi2, zzg(iZzs7));
                            int iZzk = iZzi2 + zzk(iZzs7);
                            zzakaVar = new zzakm("WXXX", str2, zzm(bArr4, iZzk, zzj(bArr4, iZzk), StandardCharsets.ISO_8859_1));
                            str = "Id3Decoder";
                        }
                    } else {
                        i6 = iZzs;
                    }
                    if (i6 == 87) {
                        String strZzh2 = zzh(i2, 87, iZzs2, iZzs3, iZzs4);
                        byte[] bArr5 = new byte[iZzH];
                        zzeyVar.zzm(bArr5, 0, iZzH);
                        zzakaVar = new zzakm(strZzh2, null, new String(bArr5, 0, zzj(bArr5, 0), StandardCharsets.ISO_8859_1));
                    } else {
                        if (i6 == 80) {
                            if (iZzs2 == 82 && iZzs3 == 73 && iZzs4 == 86) {
                                byte[] bArr6 = new byte[iZzH];
                                zzeyVar.zzm(bArr6, 0, iZzH);
                                int iZzj2 = zzj(bArr6, 0);
                                zzakaVar = new zzakk(new String(bArr6, 0, iZzj2, StandardCharsets.ISO_8859_1), zzl(bArr6, iZzj2 + 1, iZzH));
                            } else {
                                i6 = 80;
                            }
                        }
                        try {
                            if (i6 != 71) {
                                try {
                                    if (i2 != 2) {
                                        if (i6 != 65 && iZzs2 == 80 && iZzs3 == 73 && iZzs4 == 67) {
                                            int iZzs8 = zzeyVar.zzs();
                                            Charset charsetZzg = zzg(iZzs8);
                                            int i14 = iZzH - 1;
                                            bArr = new byte[i14];
                                            zzeyVar.zzm(bArr, 0, i14);
                                            if (i2 == 2) {
                                                iZzs = iZzs;
                                                strConcat = "image/".concat(String.valueOf(zzgvh.zza(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1))));
                                                if ("image/jpg".equals(strConcat)) {
                                                    strConcat = "image/jpeg";
                                                }
                                                iZzj = 2;
                                            } else {
                                                iZzs = iZzs;
                                                iZzj = zzj(bArr, 0);
                                                strZza = zzgvh.zza(new String(bArr, 0, iZzj, StandardCharsets.ISO_8859_1));
                                                if (strZza.indexOf(47) == -1) {
                                                    strConcat = "image/".concat(strZza);
                                                } else {
                                                    strConcat = strZza;
                                                }
                                            }
                                            int i15 = bArr[iZzj + 1] & 255;
                                            int i16 = iZzj + 2;
                                            int iZzi3 = zzi(bArr, i16, iZzs8);
                                            zzajxVar = new zzajw(strConcat, new String(bArr, i16, iZzi3 - i16, charsetZzg), i15, zzl(bArr, iZzi3 + zzk(iZzs8), i14));
                                        } else {
                                            iZzs = iZzs;
                                            if (i6 == 67) {
                                                if (i6 != 67) {
                                                    if (i6 != 67) {
                                                        if (i6 != 77) {
                                                        }
                                                        String strZzh3 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                        byte[] bArr7 = new byte[iZzH];
                                                        zzeyVar.zzm(bArr7, 0, iZzH);
                                                        zzajxVar = new zzajx(strZzh3, bArr7);
                                                    } else {
                                                        if (i6 != 77) {
                                                        }
                                                        String strZzh4 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                        byte[] bArr8 = new byte[iZzH];
                                                        zzeyVar.zzm(bArr8, 0, iZzH);
                                                        zzajxVar = new zzajx(strZzh4, bArr8);
                                                    }
                                                } else if (i6 != 67) {
                                                    if (i6 != 77) {
                                                    }
                                                    String strZzh5 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                    byte[] bArr9 = new byte[iZzH];
                                                    zzeyVar.zzm(bArr9, 0, iZzH);
                                                    zzajxVar = new zzajx(strZzh5, bArr9);
                                                } else {
                                                    if (i6 != 77) {
                                                    }
                                                    String strZzh6 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                    byte[] bArr10 = new byte[iZzH];
                                                    zzeyVar.zzm(bArr10, 0, iZzH);
                                                    zzajxVar = new zzajx(strZzh6, bArr10);
                                                }
                                                zzakaVar = zzakjVar;
                                            } else {
                                                if (i6 != 67) {
                                                    if (i6 != 67) {
                                                        if (i6 != 77) {
                                                        }
                                                        String strZzh7 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                        byte[] bArr11 = new byte[iZzH];
                                                        zzeyVar.zzm(bArr11, 0, iZzH);
                                                        zzajxVar = new zzajx(strZzh7, bArr11);
                                                    } else {
                                                        if (i6 != 77) {
                                                        }
                                                        String strZzh8 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                        byte[] bArr12 = new byte[iZzH];
                                                        zzeyVar.zzm(bArr12, 0, iZzH);
                                                        zzajxVar = new zzajx(strZzh8, bArr12);
                                                    }
                                                } else if (i6 != 67) {
                                                    if (i6 != 77) {
                                                    }
                                                    String strZzh9 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                    byte[] bArr13 = new byte[iZzH];
                                                    zzeyVar.zzm(bArr13, 0, iZzH);
                                                    zzajxVar = new zzajx(strZzh9, bArr13);
                                                } else {
                                                    if (i6 != 77) {
                                                    }
                                                    String strZzh10 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                    byte[] bArr14 = new byte[iZzH];
                                                    zzeyVar.zzm(bArr14, 0, iZzH);
                                                    zzajxVar = new zzajx(strZzh10, bArr14);
                                                }
                                                zzakaVar = zzakjVar;
                                            }
                                        }
                                        zzakaVar = zzajxVar;
                                    } else if (i6 != 80 && iZzs2 == 73 && iZzs3 == 67) {
                                        int iZzs9 = zzeyVar.zzs();
                                        Charset charsetZzg2 = zzg(iZzs9);
                                        int i17 = iZzH - 1;
                                        bArr = new byte[i17];
                                        zzeyVar.zzm(bArr, 0, i17);
                                        if (i2 == 2) {
                                            iZzs = iZzs;
                                            strConcat = "image/".concat(String.valueOf(zzgvh.zza(new String(bArr, 0, 3, StandardCharsets.ISO_8859_1))));
                                            if ("image/jpg".equals(strConcat)) {
                                                strConcat = "image/jpeg";
                                            }
                                            iZzj = 2;
                                        } else {
                                            iZzs = iZzs;
                                            iZzj = zzj(bArr, 0);
                                            strZza = zzgvh.zza(new String(bArr, 0, iZzj, StandardCharsets.ISO_8859_1));
                                            if (strZza.indexOf(47) == -1) {
                                                strConcat = "image/".concat(strZza);
                                            } else {
                                                strConcat = strZza;
                                            }
                                        }
                                        int i18 = bArr[iZzj + 1] & 255;
                                        int i19 = iZzj + 2;
                                        int iZzi4 = zzi(bArr, i19, iZzs9);
                                        zzajxVar = new zzajw(strConcat, new String(bArr, i19, iZzi4 - i19, charsetZzg2), i18, zzl(bArr, iZzi4 + zzk(iZzs9), i17));
                                        zzakaVar = zzajxVar;
                                    } else {
                                        iZzs = iZzs;
                                        if (i6 == 67 || iZzs2 != 79 || iZzs3 != 77 || (iZzs4 != 77 && i2 != 2)) {
                                            if (i6 != 67 && iZzs2 == 72 && iZzs3 == 65 && iZzs4 == 80) {
                                                int iZzg2 = zzeyVar.zzg();
                                                int iZzj3 = zzj(zzeyVar.zzi(), iZzg2);
                                                String str3 = new String(zzeyVar.zzi(), iZzg2, iZzj3 - iZzg2, StandardCharsets.ISO_8859_1);
                                                zzeyVar.zzh(iZzj3 + 1);
                                                int iZzB = zzeyVar.zzB();
                                                int iZzB2 = zzeyVar.zzB();
                                                if (iZzB > iZzB2) {
                                                    zzakaVar = null;
                                                } else {
                                                    long jZzz = zzeyVar.zzz();
                                                    long j = jZzz == 4294967295L ? -1L : jZzz;
                                                    long jZzz2 = zzeyVar.zzz();
                                                    long j2 = jZzz2 == 4294967295L ? -1L : jZzz2;
                                                    ArrayList arrayList = new ArrayList();
                                                    int i20 = iZzg2 + iZzH;
                                                    while (zzeyVar.zzg() < i20) {
                                                        zzakg zzakgVarZzd = zzd(i2, zzeyVar, z, i3, null);
                                                        if (zzakgVarZzd != null) {
                                                            arrayList.add(zzakgVarZzd);
                                                        }
                                                        i7 = 0;
                                                    }
                                                    zzakjVar = new zzajy(str3, iZzB, iZzB2, j, j2, (zzakg[]) arrayList.toArray(new zzakg[i7]));
                                                }
                                            } else if (i6 != 67 && iZzs2 == 84 && iZzs3 == 79 && iZzs4 == 67) {
                                                int iZzg3 = zzeyVar.zzg();
                                                int iZzj4 = zzj(zzeyVar.zzi(), iZzg3);
                                                String str4 = new String(zzeyVar.zzi(), iZzg3, iZzj4 - iZzg3, StandardCharsets.ISO_8859_1);
                                                zzeyVar.zzh(iZzj4 + 1);
                                                int iZzs10 = zzeyVar.zzs();
                                                boolean z5 = (iZzs10 & 2) != 0;
                                                int i21 = iZzs10 & 1;
                                                int iZzs11 = zzeyVar.zzs();
                                                String[] strArr = new String[iZzs11];
                                                int i22 = 0;
                                                while (i22 < iZzs11) {
                                                    int iZzg4 = zzeyVar.zzg();
                                                    int i23 = iZzg3;
                                                    int iZzj5 = zzj(zzeyVar.zzi(), iZzg4);
                                                    String[] strArr2 = strArr;
                                                    strArr2[i22] = new String(zzeyVar.zzi(), iZzg4, iZzj5 - iZzg4, StandardCharsets.ISO_8859_1);
                                                    zzeyVar.zzh(iZzj5 + 1);
                                                    i22++;
                                                    iZzg3 = i23;
                                                    iZzs11 = iZzs11;
                                                    str4 = str4;
                                                    strArr = strArr2;
                                                }
                                                int i24 = iZzg3;
                                                String str5 = str4;
                                                String[] strArr3 = strArr;
                                                ArrayList arrayList2 = new ArrayList();
                                                int i25 = i24 + iZzH;
                                                while (zzeyVar.zzg() < i25) {
                                                    zzakg zzakgVarZzd2 = zzd(i2, zzeyVar, z, i3, null);
                                                    if (zzakgVarZzd2 != null) {
                                                        arrayList2.add(zzakgVarZzd2);
                                                    }
                                                }
                                                zzakjVar = new zzajz(str5, z5, 1 == i21, strArr3, (zzakg[]) arrayList2.toArray(new zzakg[0]));
                                            } else if (i6 != 77 && iZzs2 == 76 && iZzs3 == 76 && iZzs4 == 84) {
                                                int iZzt2 = zzeyVar.zzt();
                                                int iZzx = zzeyVar.zzx();
                                                int iZzx2 = zzeyVar.zzx();
                                                int iZzs12 = zzeyVar.zzs();
                                                int iZzs13 = zzeyVar.zzs();
                                                zzet zzetVar = new zzet();
                                                zzetVar.zza(zzeyVar);
                                                int i26 = ((iZzH - 10) * 8) / (iZzs12 + iZzs13);
                                                int[] iArr = new int[i26];
                                                int[] iArr2 = new int[i26];
                                                for (int i27 = 0; i27 < i26; i27++) {
                                                    int iZzj6 = zzetVar.zzj(iZzs12);
                                                    int iZzj7 = zzetVar.zzj(iZzs13);
                                                    iArr[i27] = iZzj6;
                                                    iArr2[i27] = iZzj7;
                                                }
                                                zzakjVar = new zzakj(iZzt2, iZzx, iZzx2, iArr, iArr2);
                                            } else {
                                                String strZzh11 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                byte[] bArr15 = new byte[iZzH];
                                                zzeyVar.zzm(bArr15, 0, iZzH);
                                                zzajxVar = new zzajx(strZzh11, bArr15);
                                                zzakaVar = zzajxVar;
                                            }
                                            zzakaVar = zzakjVar;
                                        } else if (iZzH < 4) {
                                            zzakaVar = null;
                                        } else {
                                            int iZzs14 = zzeyVar.zzs();
                                            Charset charsetZzg3 = zzg(iZzs14);
                                            byte[] bArr16 = new byte[3];
                                            zzeyVar.zzm(bArr16, 0, 3);
                                            String str6 = new String(bArr16, 0, 3);
                                            int i28 = iZzH - 4;
                                            byte[] bArr17 = new byte[i28];
                                            zzeyVar.zzm(bArr17, 0, i28);
                                            int iZzi5 = zzi(bArr17, 0, iZzs14);
                                            String str7 = new String(bArr17, 0, iZzi5, charsetZzg3);
                                            int iZzk2 = iZzi5 + zzk(iZzs14);
                                            zzakaVar = new zzaka(str6, str7, zzm(bArr17, iZzk2, zzi(bArr17, iZzk2, iZzs14), charsetZzg3));
                                        }
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    zzeyVar.zzh(iZzg);
                                    zzakgVar = null;
                                } catch (OutOfMemoryError e2) {
                                    e = e2;
                                    zzeyVar.zzh(iZzg);
                                    zzakgVar = null;
                                }
                                if (zzakgVar == null) {
                                    String strZzh12 = zzh(i2, iZzs, iZzs2, iZzs3, iZzs4);
                                    StringBuilder sb = new StringBuilder(String.valueOf(strZzh12).length() + 39 + String.valueOf(iZzH).length());
                                    sb.append("Failed to decode frame: id=");
                                    sb.append(strZzh12);
                                    sb.append(", frameSize=");
                                    sb.append(iZzH);
                                    zzeh.zzd(str, sb.toString(), e);
                                }
                                return zzakgVar;
                            }
                            if (iZzs2 != 69 || iZzs3 != 79) {
                                i6 = 71;
                                if (i2 != 2) {
                                    if (i6 != 80) {
                                    }
                                    iZzs = iZzs;
                                    if (i6 == 67) {
                                        if (i6 != 67) {
                                            if (i6 != 67) {
                                                if (i6 != 77) {
                                                }
                                                String strZzh13 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                byte[] bArr18 = new byte[iZzH];
                                                zzeyVar.zzm(bArr18, 0, iZzH);
                                                zzajxVar = new zzajx(strZzh13, bArr18);
                                                zzakaVar = zzajxVar;
                                            } else {
                                                if (i6 != 77) {
                                                }
                                                String strZzh14 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                byte[] bArr19 = new byte[iZzH];
                                                zzeyVar.zzm(bArr19, 0, iZzH);
                                                zzajxVar = new zzajx(strZzh14, bArr19);
                                                zzakaVar = zzajxVar;
                                            }
                                        } else if (i6 != 67) {
                                            if (i6 != 77) {
                                            }
                                            String strZzh15 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                            byte[] bArr110 = new byte[iZzH];
                                            zzeyVar.zzm(bArr110, 0, iZzH);
                                            zzajxVar = new zzajx(strZzh15, bArr110);
                                            zzakaVar = zzajxVar;
                                        } else {
                                            if (i6 != 77) {
                                            }
                                            String strZzh16 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                            byte[] bArr111 = new byte[iZzH];
                                            zzeyVar.zzm(bArr111, 0, iZzH);
                                            zzajxVar = new zzajx(strZzh16, bArr111);
                                            zzakaVar = zzajxVar;
                                        }
                                        zzakaVar = zzakjVar;
                                    } else {
                                        if (i6 != 67) {
                                            if (i6 != 67) {
                                                if (i6 != 77) {
                                                }
                                                String strZzh17 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                byte[] bArr112 = new byte[iZzH];
                                                zzeyVar.zzm(bArr112, 0, iZzH);
                                                zzajxVar = new zzajx(strZzh17, bArr112);
                                                zzakaVar = zzajxVar;
                                            } else {
                                                if (i6 != 77) {
                                                }
                                                String strZzh18 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                byte[] bArr113 = new byte[iZzH];
                                                zzeyVar.zzm(bArr113, 0, iZzH);
                                                zzajxVar = new zzajx(strZzh18, bArr113);
                                                zzakaVar = zzajxVar;
                                            }
                                        } else if (i6 != 67) {
                                            if (i6 != 77) {
                                            }
                                            String strZzh19 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                            byte[] bArr114 = new byte[iZzH];
                                            zzeyVar.zzm(bArr114, 0, iZzH);
                                            zzajxVar = new zzajx(strZzh19, bArr114);
                                            zzakaVar = zzajxVar;
                                        } else {
                                            if (i6 != 77) {
                                            }
                                            String strZzh110 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                            byte[] bArr115 = new byte[iZzH];
                                            zzeyVar.zzm(bArr115, 0, iZzH);
                                            zzajxVar = new zzajx(strZzh110, bArr115);
                                            zzakaVar = zzajxVar;
                                        }
                                        zzakaVar = zzakjVar;
                                    }
                                } else {
                                    if (i6 != 65) {
                                    }
                                    iZzs = iZzs;
                                    if (i6 == 67) {
                                        if (i6 != 67) {
                                            if (i6 != 67) {
                                                if (i6 != 77) {
                                                }
                                                String strZzh111 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                byte[] bArr116 = new byte[iZzH];
                                                zzeyVar.zzm(bArr116, 0, iZzH);
                                                zzajxVar = new zzajx(strZzh111, bArr116);
                                                zzakaVar = zzajxVar;
                                            } else {
                                                if (i6 != 77) {
                                                }
                                                String strZzh112 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                byte[] bArr117 = new byte[iZzH];
                                                zzeyVar.zzm(bArr117, 0, iZzH);
                                                zzajxVar = new zzajx(strZzh112, bArr117);
                                                zzakaVar = zzajxVar;
                                            }
                                        } else if (i6 != 67) {
                                            if (i6 != 77) {
                                            }
                                            String strZzh113 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                            byte[] bArr118 = new byte[iZzH];
                                            zzeyVar.zzm(bArr118, 0, iZzH);
                                            zzajxVar = new zzajx(strZzh113, bArr118);
                                            zzakaVar = zzajxVar;
                                        } else {
                                            if (i6 != 77) {
                                            }
                                            String strZzh114 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                            byte[] bArr119 = new byte[iZzH];
                                            zzeyVar.zzm(bArr119, 0, iZzH);
                                            zzajxVar = new zzajx(strZzh114, bArr119);
                                            zzakaVar = zzajxVar;
                                        }
                                        zzakaVar = zzakjVar;
                                    } else {
                                        if (i6 != 67) {
                                            if (i6 != 67) {
                                                if (i6 != 77) {
                                                }
                                                String strZzh115 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                byte[] bArr1110 = new byte[iZzH];
                                                zzeyVar.zzm(bArr1110, 0, iZzH);
                                                zzajxVar = new zzajx(strZzh115, bArr1110);
                                                zzakaVar = zzajxVar;
                                            } else {
                                                if (i6 != 77) {
                                                }
                                                String strZzh116 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                byte[] bArr1111 = new byte[iZzH];
                                                zzeyVar.zzm(bArr1111, 0, iZzH);
                                                zzajxVar = new zzajx(strZzh116, bArr1111);
                                                zzakaVar = zzajxVar;
                                            }
                                        } else if (i6 != 67) {
                                            if (i6 != 77) {
                                            }
                                            String strZzh117 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                            byte[] bArr1112 = new byte[iZzH];
                                            zzeyVar.zzm(bArr1112, 0, iZzH);
                                            zzajxVar = new zzajx(strZzh117, bArr1112);
                                            zzakaVar = zzajxVar;
                                        } else {
                                            if (i6 != 77) {
                                            }
                                            String strZzh118 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                            byte[] bArr1113 = new byte[iZzH];
                                            zzeyVar.zzm(bArr1113, 0, iZzH);
                                            zzajxVar = new zzajx(strZzh118, bArr1113);
                                            zzakaVar = zzajxVar;
                                        }
                                        zzakaVar = zzakjVar;
                                    }
                                }
                                if (zzakgVar == null) {
                                    String strZzh119 = zzh(i2, iZzs, iZzs2, iZzs3, iZzs4);
                                    StringBuilder sb2 = new StringBuilder(String.valueOf(strZzh119).length() + 39 + String.valueOf(iZzH).length());
                                    sb2.append("Failed to decode frame: id=");
                                    sb2.append(strZzh119);
                                    sb2.append(", frameSize=");
                                    sb2.append(iZzH);
                                    zzeh.zzd(str, sb2.toString(), e);
                                }
                                return zzakgVar;
                            }
                            if (iZzs4 != 66 && i2 != 2) {
                                i6 = 71;
                                if (i2 != 2) {
                                    if (i6 != 80) {
                                    }
                                    iZzs = iZzs;
                                    if (i6 == 67) {
                                        if (i6 != 67) {
                                            if (i6 != 67) {
                                                if (i6 != 77) {
                                                }
                                                String strZzh1110 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                byte[] bArr1114 = new byte[iZzH];
                                                zzeyVar.zzm(bArr1114, 0, iZzH);
                                                zzajxVar = new zzajx(strZzh1110, bArr1114);
                                                zzakaVar = zzajxVar;
                                            } else {
                                                if (i6 != 77) {
                                                }
                                                String strZzh1111 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                byte[] bArr1115 = new byte[iZzH];
                                                zzeyVar.zzm(bArr1115, 0, iZzH);
                                                zzajxVar = new zzajx(strZzh1111, bArr1115);
                                                zzakaVar = zzajxVar;
                                            }
                                        } else if (i6 != 67) {
                                            if (i6 != 77) {
                                            }
                                            String strZzh1112 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                            byte[] bArr1116 = new byte[iZzH];
                                            zzeyVar.zzm(bArr1116, 0, iZzH);
                                            zzajxVar = new zzajx(strZzh1112, bArr1116);
                                            zzakaVar = zzajxVar;
                                        } else {
                                            if (i6 != 77) {
                                            }
                                            String strZzh1113 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                            byte[] bArr1117 = new byte[iZzH];
                                            zzeyVar.zzm(bArr1117, 0, iZzH);
                                            zzajxVar = new zzajx(strZzh1113, bArr1117);
                                            zzakaVar = zzajxVar;
                                        }
                                        zzakaVar = zzakjVar;
                                    } else {
                                        if (i6 != 67) {
                                            if (i6 != 67) {
                                                if (i6 != 77) {
                                                }
                                                String strZzh1114 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                byte[] bArr1118 = new byte[iZzH];
                                                zzeyVar.zzm(bArr1118, 0, iZzH);
                                                zzajxVar = new zzajx(strZzh1114, bArr1118);
                                                zzakaVar = zzajxVar;
                                            } else {
                                                if (i6 != 77) {
                                                }
                                                String strZzh1115 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                byte[] bArr1119 = new byte[iZzH];
                                                zzeyVar.zzm(bArr1119, 0, iZzH);
                                                zzajxVar = new zzajx(strZzh1115, bArr1119);
                                                zzakaVar = zzajxVar;
                                            }
                                        } else if (i6 != 67) {
                                            if (i6 != 77) {
                                            }
                                            String strZzh1116 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                            byte[] bArr11110 = new byte[iZzH];
                                            zzeyVar.zzm(bArr11110, 0, iZzH);
                                            zzajxVar = new zzajx(strZzh1116, bArr11110);
                                            zzakaVar = zzajxVar;
                                        } else {
                                            if (i6 != 77) {
                                            }
                                            String strZzh1117 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                            byte[] bArr11111 = new byte[iZzH];
                                            zzeyVar.zzm(bArr11111, 0, iZzH);
                                            zzajxVar = new zzajx(strZzh1117, bArr11111);
                                            zzakaVar = zzajxVar;
                                        }
                                        zzakaVar = zzakjVar;
                                    }
                                } else {
                                    if (i6 != 65) {
                                    }
                                    iZzs = iZzs;
                                    if (i6 == 67) {
                                        if (i6 != 67) {
                                            if (i6 != 67) {
                                                if (i6 != 77) {
                                                }
                                                String strZzh1118 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                byte[] bArr11112 = new byte[iZzH];
                                                zzeyVar.zzm(bArr11112, 0, iZzH);
                                                zzajxVar = new zzajx(strZzh1118, bArr11112);
                                                zzakaVar = zzajxVar;
                                            } else {
                                                if (i6 != 77) {
                                                }
                                                String strZzh1119 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                byte[] bArr11113 = new byte[iZzH];
                                                zzeyVar.zzm(bArr11113, 0, iZzH);
                                                zzajxVar = new zzajx(strZzh1119, bArr11113);
                                                zzakaVar = zzajxVar;
                                            }
                                        } else if (i6 != 67) {
                                            if (i6 != 77) {
                                            }
                                            String strZzh11110 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                            byte[] bArr11114 = new byte[iZzH];
                                            zzeyVar.zzm(bArr11114, 0, iZzH);
                                            zzajxVar = new zzajx(strZzh11110, bArr11114);
                                            zzakaVar = zzajxVar;
                                        } else {
                                            if (i6 != 77) {
                                            }
                                            String strZzh11111 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                            byte[] bArr11115 = new byte[iZzH];
                                            zzeyVar.zzm(bArr11115, 0, iZzH);
                                            zzajxVar = new zzajx(strZzh11111, bArr11115);
                                            zzakaVar = zzajxVar;
                                        }
                                        zzakaVar = zzakjVar;
                                    } else {
                                        if (i6 != 67) {
                                            if (i6 != 67) {
                                                if (i6 != 77) {
                                                }
                                                String strZzh11112 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                byte[] bArr11116 = new byte[iZzH];
                                                zzeyVar.zzm(bArr11116, 0, iZzH);
                                                zzajxVar = new zzajx(strZzh11112, bArr11116);
                                                zzakaVar = zzajxVar;
                                            } else {
                                                if (i6 != 77) {
                                                }
                                                String strZzh11113 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                                byte[] bArr11117 = new byte[iZzH];
                                                zzeyVar.zzm(bArr11117, 0, iZzH);
                                                zzajxVar = new zzajx(strZzh11113, bArr11117);
                                                zzakaVar = zzajxVar;
                                            }
                                        } else if (i6 != 67) {
                                            if (i6 != 77) {
                                            }
                                            String strZzh11114 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                            byte[] bArr11118 = new byte[iZzH];
                                            zzeyVar.zzm(bArr11118, 0, iZzH);
                                            zzajxVar = new zzajx(strZzh11114, bArr11118);
                                            zzakaVar = zzajxVar;
                                        } else {
                                            if (i6 != 77) {
                                            }
                                            String strZzh11115 = zzh(i2, i6, iZzs2, iZzs3, iZzs4);
                                            byte[] bArr11119 = new byte[iZzH];
                                            zzeyVar.zzm(bArr11119, 0, iZzH);
                                            zzajxVar = new zzajx(strZzh11115, bArr11119);
                                            zzakaVar = zzajxVar;
                                        }
                                        zzakaVar = zzakjVar;
                                    }
                                }
                                if (zzakgVar == null) {
                                    String strZzh1120 = zzh(i2, iZzs, iZzs2, iZzs3, iZzs4);
                                    StringBuilder sb3 = new StringBuilder(String.valueOf(strZzh1120).length() + 39 + String.valueOf(iZzH).length());
                                    sb3.append("Failed to decode frame: id=");
                                    sb3.append(strZzh1120);
                                    sb3.append(", frameSize=");
                                    sb3.append(iZzH);
                                    zzeh.zzd(str, sb3.toString(), e);
                                }
                                return zzakgVar;
                            }
                            try {
                                int iZzs15 = zzeyVar.zzs();
                                Charset charsetZzg4 = zzg(iZzs15);
                                int i29 = iZzH - 1;
                                byte[] bArr20 = new byte[i29];
                                zzeyVar.zzm(bArr20, 0, i29);
                                int iZzj8 = zzj(bArr20, 0);
                                str = "Id3Decoder";
                                String strZzh20 = zzas.zzh(new String(bArr20, 0, iZzj8, StandardCharsets.ISO_8859_1));
                                int i30 = iZzj8 + 1;
                                int iZzi6 = zzi(bArr20, i30, iZzs15);
                                String strZzm = zzm(bArr20, i30, iZzi6, charsetZzg4);
                                int iZzk3 = iZzi6 + zzk(iZzs15);
                                int iZzi7 = zzi(bArr20, iZzk3, iZzs15);
                                iZzs = iZzs;
                                zzakaVar = new zzakb(strZzh20, strZzm, zzm(bArr20, iZzk3, iZzi7, charsetZzg4), zzl(bArr20, iZzi7 + zzk(iZzs15), i29));
                            } catch (Exception e3) {
                                e = e3;
                                str = "Id3Decoder";
                                iZzs = iZzs;
                                zzeyVar.zzh(iZzg);
                                zzakgVar = null;
                            } catch (OutOfMemoryError e4) {
                                e = e4;
                                str = "Id3Decoder";
                                iZzs = iZzs;
                                zzeyVar.zzh(iZzg);
                                zzakgVar = null;
                            }
                        } catch (Exception e5) {
                            e = e5;
                        } catch (OutOfMemoryError e6) {
                            e = e6;
                        }
                    }
                    str = "Id3Decoder";
                }
                zzeyVar.zzh(iZzg);
                zzakgVar = zzakaVar;
                e = null;
            } catch (Throwable th) {
                zzeyVar.zzh(iZzg);
                throw th;
            }
        } catch (Exception e7) {
            e = e7;
            iZzs = iZzs;
            str = "Id3Decoder";
            zzeyVar.zzh(iZzg);
            zzakgVar = null;
            if (zzakgVar == null) {
                String strZzh1121 = zzh(i2, iZzs, iZzs2, iZzs3, iZzs4);
                StringBuilder sb4 = new StringBuilder(String.valueOf(strZzh1121).length() + 39 + String.valueOf(iZzH).length());
                sb4.append("Failed to decode frame: id=");
                sb4.append(strZzh1121);
                sb4.append(", frameSize=");
                sb4.append(iZzH);
                zzeh.zzd(str, sb4.toString(), e);
            }
            return zzakgVar;
        } catch (OutOfMemoryError e8) {
            e = e8;
            iZzs = iZzs;
            str = "Id3Decoder";
            zzeyVar.zzh(iZzg);
            zzakgVar = null;
            if (zzakgVar == null) {
                String strZzh1122 = zzh(i2, iZzs, iZzs2, iZzs3, iZzs4);
                StringBuilder sb5 = new StringBuilder(String.valueOf(strZzh1122).length() + 39 + String.valueOf(iZzH).length());
                sb5.append("Failed to decode frame: id=");
                sb5.append(strZzh1122);
                sb5.append(", frameSize=");
                sb5.append(iZzH);
                zzeh.zzd(str, sb5.toString(), e);
            }
            return zzakgVar;
        }
        if (zzakgVar == null) {
            String strZzh1123 = zzh(i2, iZzs, iZzs2, iZzs3, iZzs4);
            StringBuilder sb6 = new StringBuilder(String.valueOf(strZzh1123).length() + 39 + String.valueOf(iZzH).length());
            sb6.append("Failed to decode frame: id=");
            sb6.append(strZzh1123);
            sb6.append(", frameSize=");
            sb6.append(iZzH);
            zzeh.zzd(str, sb6.toString(), e);
        }
        return zzakgVar;
    }

    private static zzgzb zze(byte[] bArr, int i2, int i3) {
        if (i3 >= bArr.length) {
            return zzgzb.zzj("");
        }
        int i4 = zzgzb.zzd;
        zzgyy zzgyyVar = new zzgyy();
        int iZzi = zzi(bArr, i3, i2);
        while (i3 < iZzi) {
            zzgyyVar.zzf(new String(bArr, i3, iZzi - i3, zzg(i2)));
            i3 = zzk(i2) + iZzi;
            iZzi = zzi(bArr, i3, i2);
        }
        zzgzb zzgzbVarZzi = zzgyyVar.zzi();
        return zzgzbVarZzi.isEmpty() ? zzgzb.zzj("") : zzgzbVarZzi;
    }

    private static int zzf(zzey zzeyVar, int i2) {
        byte[] bArrZzi = zzeyVar.zzi();
        int iZzg = zzeyVar.zzg();
        int i3 = iZzg;
        while (true) {
            int i4 = i3 + 1;
            if (i4 >= iZzg + i2) {
                return i2;
            }
            if ((bArrZzi[i3] & 255) == 255 && bArrZzi[i4] == 0) {
                System.arraycopy(bArrZzi, i3 + 2, bArrZzi, i4, (i2 - (i3 - iZzg)) - 2);
                i2--;
            }
            i3 = i4;
        }
    }

    private static Charset zzg(int i2) {
        if (i2 == 1) {
            return StandardCharsets.UTF_16;
        }
        if (i2 != 2) {
            return i2 != 3 ? StandardCharsets.ISO_8859_1 : StandardCharsets.UTF_8;
        }
        return StandardCharsets.UTF_16BE;
    }

    private static String zzh(int i2, int i3, int i4, int i5, int i6) {
        return i2 == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6));
    }

    private static int zzi(byte[] bArr, int i2, int i3) {
        int iZzj = zzj(bArr, i2);
        if (i3 == 0 || i3 == 3) {
            return iZzj;
        }
        while (true) {
            int length = bArr.length;
            if (iZzj >= length - 1) {
                return length;
            }
            int i4 = iZzj + 1;
            if ((iZzj - i2) % 2 == 0 && bArr[i4] == 0) {
                return iZzj;
            }
            iZzj = zzj(bArr, i4);
        }
    }

    private static int zzj(byte[] bArr, int i2) {
        while (true) {
            int length = bArr.length;
            if (i2 >= length) {
                return length;
            }
            if (bArr[i2] == 0) {
                return i2;
            }
            i2++;
        }
    }

    private static int zzk(int i2) {
        return (i2 == 0 || i2 == 3) ? 1 : 2;
    }

    private static byte[] zzl(byte[] bArr, int i2, int i3) {
        return i3 <= i2 ? zzfq.zzb : Arrays.copyOfRange(bArr, i2, i3);
    }

    private static String zzm(byte[] bArr, int i2, int i3, Charset charset) {
        return (i3 <= i2 || i3 > bArr.length) ? "" : new String(bArr, i2, i3 - i2, charset);
    }
}
