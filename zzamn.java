package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.flexbox.FlexItem;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzamn {
    public static void zza(int i2, @Nullable zzap zzapVar, zzt zztVar, @Nullable zzap zzapVar2, zzap... zzapVarArr) {
        if (zzapVar2 == null) {
            zzapVar2 = new zzap(C.TIME_UNSET, new zzao[0]);
        }
        if (zzapVar != null) {
            zzgzb zzgzbVarZzd = zzapVar.zzd(zzgb.class);
            int size = zzgzbVarZzd.size();
            for (int i3 = 0; i3 < size; i3++) {
                zzgb zzgbVar = (zzgb) zzgzbVarZzd.get(i3);
                if (!zzgbVar.zza.equals(MdtaMetadataEntry.KEY_ANDROID_CAPTURE_FPS) || i2 == 2) {
                    zzapVar2 = zzapVar2.zzg(zzgbVar);
                }
            }
        }
        for (zzap zzapVar3 : zzapVarArr) {
            zzapVar2 = zzapVar2.zzf(zzapVar3);
        }
        if (zzapVar2.zza() > 0) {
            zztVar.zzl(zzapVar2);
        }
    }

    public static void zzb(int i2, zzahh zzahhVar, zzt zztVar) {
        if (i2 == 1 && zzahhVar.zzb()) {
            zztVar.zzL(zzahhVar.zza);
            zztVar.zzM(zzahhVar.zzb);
        }
    }

    /* JADX WARN: Code duplicated, block: B:146:0x02b1 A[Catch: all -> 0x0046, TryCatch #0 {all -> 0x0046, blocks: (B:7:0x0020, B:9:0x0028, B:20:0x0065, B:22:0x0070, B:24:0x007c, B:27:0x0088, B:30:0x0095, B:33:0x00a2, B:36:0x00af, B:39:0x00bd, B:41:0x00c9, B:49:0x00e4, B:50:0x0102, B:51:0x0114, B:54:0x0120, B:57:0x012d, B:60:0x013a, B:63:0x0147, B:66:0x0154, B:69:0x0161, B:72:0x016e, B:75:0x017b, B:78:0x0188, B:81:0x0195, B:85:0x01a6, B:87:0x01ac, B:89:0x01c0, B:90:0x01c7, B:92:0x01ce, B:97:0x01d9, B:102:0x01e5, B:146:0x02b1, B:103:0x01fa, B:105:0x0201, B:107:0x020d, B:108:0x021f, B:121:0x0249, B:124:0x0256, B:127:0x0263, B:130:0x0270, B:133:0x027c, B:136:0x0288, B:139:0x0292, B:142:0x029e, B:145:0x02aa, B:147:0x02ce, B:148:0x02d5), top: B:153:0x0020 }] */
    @Nullable
    public static zzao zzc(zzey zzeyVar, boolean z) {
        String str;
        zzao zzajwVar;
        int iZzg = zzeyVar.zzg();
        int iZzB = zzeyVar.zzB();
        zzao zzaoVarZzd = null;
        if (iZzB < 8) {
            zzeh.zzc("MetadataUtil", "Skipped empty metadata entry");
            return null;
        }
        int i2 = iZzg + iZzB;
        int iZzB2 = zzeyVar.zzB();
        int i3 = iZzB2 >> 24;
        try {
            if (i2 - zzeyVar.zzg() < 8) {
                String strZze = zzgf.zze(iZzB2);
                StringBuilder sb = new StringBuilder(strZze.length() + 30);
                sb.append("Skipped empty metadata entry: ");
                sb.append(strZze);
                zzeh.zzc("MetadataUtil", sb.toString());
            } else {
                int i4 = i3 & 255;
                if (i4 == 169 || i4 == 253) {
                    int i5 = iZzB2 & FlexItem.MAX_SIZE;
                    if (i5 == 6516084) {
                        int iZzB3 = zzeyVar.zzB();
                        if (zzeyVar.zzB() == 1684108385) {
                            zzeyVar.zzk(8);
                            String strZzL = zzeyVar.zzL(iZzB3 - 16);
                            zzaoVarZzd = new zzaka(C.LANGUAGE_UNDETERMINED, strZzL, strZzL);
                        } else {
                            zzeh.zzc("MetadataUtil", "Failed to parse comment attribute: ".concat(zzgf.zze(iZzB2)));
                        }
                    } else if (i5 == 7233901 || i5 == 7631467) {
                        zzaoVarZzd = zzd(iZzB2, "TIT2", zzeyVar);
                    } else if (i5 == 6516589 || i5 == 7828084) {
                        zzaoVarZzd = zzd(iZzB2, "TCOM", zzeyVar);
                    } else if (i5 == 6578553) {
                        zzaoVarZzd = zzd(iZzB2, "TDRC", zzeyVar);
                    } else if (i5 == 4280916) {
                        zzaoVarZzd = zzd(iZzB2, "TPE1", zzeyVar);
                    } else if (i5 == 7630703) {
                        zzaoVarZzd = zzd(iZzB2, "TSSE", zzeyVar);
                    } else if (i5 == 6384738) {
                        zzaoVarZzd = zzd(iZzB2, "TALB", zzeyVar);
                    } else if (i5 == 7108978) {
                        zzaoVarZzd = zzd(iZzB2, "USLT", zzeyVar);
                    } else if (i5 == 6776174) {
                        zzaoVarZzd = zzd(iZzB2, "TCON", zzeyVar);
                    } else if (i5 == 6779504) {
                        zzaoVarZzd = zzd(iZzB2, "TIT1", zzeyVar);
                    } else if (i5 == 7173742) {
                        zzaoVarZzd = zzd(iZzB2, "MVNM", zzeyVar);
                    } else if (i5 == 7173737) {
                        zzaoVarZzd = zze(iZzB2, "MVIN", zzeyVar, true, false);
                    } else {
                        String strZze2 = zzgf.zze(iZzB2);
                        StringBuilder sb2 = new StringBuilder(strZze2.length() + 32);
                        sb2.append("Skipped unknown metadata entry: ");
                        sb2.append(strZze2);
                        zzeh.zza("MetadataUtil", sb2.toString());
                    }
                } else if (iZzB2 == 1735291493) {
                    String strZza = zzakh.zza(zzf(zzeyVar) - 1);
                    if (strZza != null) {
                        zzajwVar = new zzakl("TCON", null, zzgzb.zzj(strZza));
                        zzaoVarZzd = zzajwVar;
                    } else {
                        zzeh.zzc("MetadataUtil", "Failed to parse standard genre code");
                    }
                } else if (iZzB2 == 1684632427) {
                    zzaoVarZzd = zzg(1684632427, "TPOS", zzeyVar);
                } else if (iZzB2 == 1953655662) {
                    zzaoVarZzd = zzg(1953655662, "TRCK", zzeyVar);
                } else if (iZzB2 == 1953329263) {
                    zzaoVarZzd = zze(1953329263, "TBPM", zzeyVar, true, false);
                } else if (iZzB2 == 1668311404) {
                    zzaoVarZzd = zze(1668311404, "TCMP", zzeyVar, true, true);
                } else if (iZzB2 == 1668249202) {
                    int iZzB4 = zzeyVar.zzB();
                    if (zzeyVar.zzB() == 1684108385) {
                        int iZzB5 = zzeyVar.zzB();
                        int i6 = zzamd.zza;
                        int i7 = iZzB5 & FlexItem.MAX_SIZE;
                        if (i7 == 13) {
                            str = "image/jpeg";
                        } else if (i7 == 14) {
                            str = "image/png";
                            i7 = 14;
                        } else {
                            str = null;
                        }
                        if (str == null) {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(i7).length() + 30);
                            sb3.append("Unrecognized cover art flags: ");
                            sb3.append(i7);
                            zzeh.zzc("MetadataUtil", sb3.toString());
                        } else {
                            zzeyVar.zzk(4);
                            int i8 = iZzB4 - 16;
                            byte[] bArr = new byte[i8];
                            zzeyVar.zzm(bArr, 0, i8);
                            zzajwVar = new zzajw(str, null, 3, bArr);
                            zzaoVarZzd = zzajwVar;
                        }
                    } else {
                        zzeh.zzc("MetadataUtil", "Failed to parse cover art attribute");
                    }
                } else if (iZzB2 == 1631670868) {
                    zzaoVarZzd = zzd(1631670868, "TPE2", zzeyVar);
                } else if (iZzB2 == 1936682605) {
                    zzaoVarZzd = zzd(1936682605, "TSOT", zzeyVar);
                } else if (iZzB2 == 1936679276) {
                    zzaoVarZzd = zzd(1936679276, "TSOA", zzeyVar);
                } else if (iZzB2 == 1936679282) {
                    zzaoVarZzd = zzd(1936679282, "TSOP", zzeyVar);
                } else if (iZzB2 == 1936679265) {
                    zzaoVarZzd = zzd(1936679265, "TSO2", zzeyVar);
                } else if (iZzB2 == 1936679791) {
                    zzaoVarZzd = zzd(1936679791, "TSOC", zzeyVar);
                } else if (iZzB2 == 1920233063) {
                    zzaoVarZzd = zze(1920233063, "ITUNESADVISORY", zzeyVar, false, false);
                } else if (iZzB2 == 1885823344) {
                    zzaoVarZzd = zze(1885823344, "ITUNESGAPLESS", zzeyVar, false, true);
                } else if (iZzB2 == 1936683886) {
                    zzaoVarZzd = zzd(1936683886, "TVSHOWSORT", zzeyVar);
                } else if (iZzB2 == 1953919848) {
                    zzaoVarZzd = zzd(1953919848, "TVSHOW", zzeyVar);
                } else if (iZzB2 == 757935405) {
                    String strZzL2 = null;
                    String strZzL3 = null;
                    int i9 = -1;
                    int i10 = -1;
                    while (zzeyVar.zzg() < i2) {
                        int iZzg2 = zzeyVar.zzg();
                        int iZzB6 = zzeyVar.zzB();
                        int iZzB7 = zzeyVar.zzB();
                        zzeyVar.zzk(4);
                        if (iZzB7 == 1835360622) {
                            strZzL2 = zzeyVar.zzL(iZzB6 - 12);
                        } else {
                            int i11 = iZzB6 - 12;
                            if (iZzB7 == 1851878757) {
                                strZzL3 = zzeyVar.zzL(i11);
                            } else {
                                if (iZzB7 == 1684108385) {
                                    i10 = iZzB6;
                                }
                                if (iZzB7 == 1684108385) {
                                    i9 = iZzg2;
                                }
                                zzeyVar.zzk(i11);
                            }
                        }
                    }
                    if (strZzL2 != null && strZzL3 != null && i9 != -1) {
                        zzeyVar.zzh(i9);
                        zzeyVar.zzk(16);
                        zzaoVarZzd = new zzaki(strZzL2, strZzL3, zzeyVar.zzL(i10 - 16));
                    }
                } else {
                    String strZze3 = zzgf.zze(iZzB2);
                    StringBuilder sb4 = new StringBuilder(strZze3.length() + 32);
                    sb4.append("Skipped unknown metadata entry: ");
                    sb4.append(strZze3);
                    zzeh.zza("MetadataUtil", sb4.toString());
                }
            }
            zzeyVar.zzh(i2);
            return zzaoVarZzd;
        } catch (Throwable th) {
            zzeyVar.zzh(i2);
            throw th;
        }
    }

    @Nullable
    private static zzakl zzd(int i2, String str, zzey zzeyVar) {
        int iZzB = zzeyVar.zzB();
        if (zzeyVar.zzB() == 1684108385) {
            zzeyVar.zzk(8);
            return new zzakl(str, null, zzgzb.zzj(zzeyVar.zzL(iZzB - 16)));
        }
        zzeh.zzc("MetadataUtil", "Failed to parse text attribute: ".concat(zzgf.zze(i2)));
        return null;
    }

    @Nullable
    private static zzakg zze(int i2, String str, zzey zzeyVar, boolean z, boolean z2) {
        int iZzf = zzf(zzeyVar);
        if (z2) {
            iZzf = Math.min(1, iZzf);
        }
        if (iZzf >= 0) {
            return z ? new zzakl(str, null, zzgzb.zzj(Integer.toString(iZzf))) : new zzaka(C.LANGUAGE_UNDETERMINED, str, Integer.toString(iZzf));
        }
        zzeh.zzc("MetadataUtil", "Failed to parse uint8 attribute: ".concat(zzgf.zze(i2)));
        return null;
    }

    private static int zzf(zzey zzeyVar) {
        int iZzB = zzeyVar.zzB();
        if (zzeyVar.zzB() == 1684108385) {
            zzeyVar.zzk(8);
            int i2 = iZzB - 16;
            if (i2 == 1) {
                return zzeyVar.zzs();
            }
            if (i2 == 2) {
                return zzeyVar.zzt();
            }
            if (i2 == 3) {
                return zzeyVar.zzx();
            }
            if (i2 == 4 && (zzeyVar.zzn() & 128) == 0) {
                return zzeyVar.zzH();
            }
        }
        zzeh.zzc("MetadataUtil", "Failed to parse data atom to int");
        return -1;
    }

    @Nullable
    private static zzakl zzg(int i2, String str, zzey zzeyVar) {
        int iZzB = zzeyVar.zzB();
        if (zzeyVar.zzB() == 1684108385 && iZzB >= 22) {
            zzeyVar.zzk(10);
            int iZzt = zzeyVar.zzt();
            if (iZzt > 0) {
                StringBuilder sb = new StringBuilder(String.valueOf(iZzt).length());
                sb.append(iZzt);
                String string = sb.toString();
                int iZzt2 = zzeyVar.zzt();
                if (iZzt2 > 0) {
                    StringBuilder sb2 = new StringBuilder(string.length() + 1 + String.valueOf(iZzt2).length());
                    sb2.append(string);
                    sb2.append("/");
                    sb2.append(iZzt2);
                    string = sb2.toString();
                }
                return new zzakl(str, null, zzgzb.zzj(string));
            }
        }
        zzeh.zzc("MetadataUtil", "Failed to parse index/count attribute: ".concat(zzgf.zze(i2)));
        return null;
    }
}
