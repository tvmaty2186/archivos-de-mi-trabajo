package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import defpackage.k5c;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzain implements zzaig {
    public final zzgzb zza;
    private final int zzb;

    private zzain(int i2, zzgzb zzgzbVar) {
        this.zzb = i2;
        this.zza = zzgzbVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static zzain zzb(int i2, zzey zzeyVar) {
        String str;
        zzaig zzaioVar;
        String str2;
        zzgyy zzgyyVar = new zzgyy();
        int iZze = zzeyVar.zze();
        int iZzc = -2;
        while (zzeyVar.zzd() > 8) {
            int iZzC = zzeyVar.zzC();
            int iZzg = zzeyVar.zzg() + zzeyVar.zzC();
            zzeyVar.zzf(iZzg);
            if (iZzC != 1414744396) {
                zzaio zzaioVar2 = null;
                switch (iZzC) {
                    case 1718776947:
                        if (iZzc != 2) {
                            if (iZzc == 1) {
                                int iZzu = zzeyVar.zzu();
                                if (iZzu == 1) {
                                    str = MimeTypes.AUDIO_RAW;
                                } else if (iZzu == 85) {
                                    str = MimeTypes.AUDIO_MPEG;
                                } else if (iZzu == 255) {
                                    str = MimeTypes.AUDIO_AAC;
                                } else if (iZzu != 8192) {
                                    str = iZzu != 8193 ? null : MimeTypes.AUDIO_DTS;
                                } else {
                                    str = MimeTypes.AUDIO_AC3;
                                }
                                if (str != null) {
                                    int iZzu2 = zzeyVar.zzu();
                                    int iZzC2 = zzeyVar.zzC();
                                    zzeyVar.zzk(6);
                                    int iZzC3 = zzfq.zzC(zzeyVar.zzu(), ByteOrder.LITTLE_ENDIAN);
                                    int iZzu3 = zzeyVar.zzd() > 0 ? zzeyVar.zzu() : 0;
                                    zzt zztVar = new zzt();
                                    zztVar.zzo(str);
                                    zztVar.zzH(iZzu2);
                                    zztVar.zzJ(iZzC2);
                                    if (str.equals(MimeTypes.AUDIO_RAW) && iZzC3 != 0) {
                                        zztVar.zzK(iZzC3);
                                    }
                                    if (str.equals(MimeTypes.AUDIO_AAC) && iZzu3 > 0) {
                                        byte[] bArr = new byte[iZzu3];
                                        zzeyVar.zzm(bArr, 0, iZzu3);
                                        zztVar.zzr(zzgzb.zzj(bArr));
                                    }
                                    zzaioVar = new zzaio(zztVar.zzQ());
                                } else {
                                    k5c.v(new StringBuilder(String.valueOf(iZzu).length() + 43), "Ignoring track with unsupported format tag ", iZzu, "StreamFormatChunk");
                                }
                            } else {
                                zzeh.zzc("StreamFormatChunk", "Ignoring strf box for unsupported track type: ".concat(zzfq.zzT(iZzc)));
                            }
                            break;
                        } else {
                            zzeyVar.zzk(4);
                            int iZzC4 = zzeyVar.zzC();
                            int iZzC5 = zzeyVar.zzC();
                            zzeyVar.zzk(4);
                            int iZzC6 = zzeyVar.zzC();
                            switch (iZzC6) {
                                case 808802372:
                                case 877677894:
                                case 1145656883:
                                case 1145656920:
                                case 1482049860:
                                case 1684633208:
                                case 2021026148:
                                    str2 = MimeTypes.VIDEO_MP4V;
                                    break;
                                case 826496577:
                                case 828601953:
                                case 875967048:
                                    str2 = "video/avc";
                                    break;
                                case 842289229:
                                    str2 = "video/mp42";
                                    break;
                                case 859066445:
                                    str2 = "video/mp43";
                                    break;
                                case 1196444237:
                                case 1735420525:
                                    str2 = "video/mjpeg";
                                    break;
                                default:
                                    str2 = null;
                                    break;
                            }
                            if (str2 == null) {
                                k5c.v(new StringBuilder(String.valueOf(iZzC6).length() + 44), "Ignoring track with unsupported compression ", iZzC6, "StreamFormatChunk");
                            } else {
                                zzt zztVar2 = new zzt();
                                zztVar2.zzv(iZzC4);
                                zztVar2.zzw(iZzC5);
                                zztVar2.zzo(str2);
                                zzaioVar2 = new zzaio(zztVar2.zzQ());
                            }
                        }
                        zzaioVar = zzaioVar2;
                        break;
                    case 1751742049:
                        zzaioVar = zzaik.zzb(zzeyVar);
                        break;
                    case 1752331379:
                        zzaioVar = zzail.zzb(zzeyVar);
                        break;
                    case 1852994675:
                        zzaioVar = zzaip.zzb(zzeyVar);
                        break;
                    default:
                        zzaioVar = zzaioVar2;
                        break;
                }
            } else {
                zzaioVar = zzb(zzeyVar.zzC(), zzeyVar);
            }
            if (zzaioVar != null) {
                if (zzaioVar.zza() == 1752331379) {
                    iZzc = ((zzail) zzaioVar).zzc();
                }
                zzgyyVar.zzf(zzaioVar);
            }
            zzeyVar.zzh(iZzg);
            zzeyVar.zzf(iZze);
        }
        return new zzain(i2, zzgyyVar.zzi());
    }

    @Override // com.google.android.gms.internal.ads.zzaig
    public final int zza() {
        return this.zzb;
    }

    @Nullable
    public final zzaig zzc(Class cls) {
        zzgzb zzgzbVar = this.zza;
        int size = zzgzbVar.size();
        int i2 = 0;
        while (i2 < size) {
            zzaig zzaigVar = (zzaig) zzgzbVar.get(i2);
            i2++;
            if (zzaigVar.getClass() == cls) {
                return zzaigVar;
            }
        }
        return null;
    }
}
