package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.applovin.shadow.okio.Utf8;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.vungle.ads.internal.protos.Sdk;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzafo {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {1, 2, 3, 6};
    private static final int[] zzc = {48000, 44100, 32000};
    private static final int[] zzd = {24000, 22050, 16000};
    private static final int[] zze = {2, 1, 2, 3, 3, 4, 4, 5};
    private static final int[] zzf = {32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, Sdk.SDKError.Reason.WEBVIEW_ERROR_VALUE, 384, 448, 512, 576, 640};
    private static final int[] zzg = {69, 87, 104, Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 139, 174, 208, 243, 278, 348, TTAdConstant.DOWNLOAD_URL_AND_PACKAGE_NAME, 487, 557, 696, 835, 975, 1114, 1253, 1393};

    public static zzv zza(zzey zzeyVar, String str, @Nullable String str2, @Nullable zzq zzqVar) {
        zzet zzetVar = new zzet();
        zzetVar.zza(zzeyVar);
        int i2 = zzc[zzetVar.zzj(2)];
        zzetVar.zzh(8);
        int i3 = zze[zzetVar.zzj(3)];
        if (zzetVar.zzj(1) != 0) {
            i3++;
        }
        int i4 = zzf[zzetVar.zzj(5)] * 1000;
        zzetVar.zzm();
        zzeyVar.zzh(zzetVar.zze());
        zzt zztVar = new zzt();
        zztVar.zza(str);
        zztVar.zzo(MimeTypes.AUDIO_AC3);
        zztVar.zzH(i3);
        zztVar.zzJ(i2);
        zztVar.zzs(zzqVar);
        zztVar.zze(str2);
        zztVar.zzi(i4);
        zztVar.zzj(i4);
        return zztVar.zzQ();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0062  */
    public static zzv zzb(zzey zzeyVar, String str, @Nullable String str2, @Nullable zzq zzqVar) {
        String str3;
        zzet zzetVar = new zzet();
        zzetVar.zza(zzeyVar);
        int iZzj = zzetVar.zzj(13) * 1000;
        zzetVar.zzh(3);
        int i2 = zzc[zzetVar.zzj(2)];
        zzetVar.zzh(10);
        int i3 = zze[zzetVar.zzj(3)];
        if (zzetVar.zzj(1) != 0) {
            i3++;
        }
        zzetVar.zzh(3);
        int iZzj2 = zzetVar.zzj(4);
        zzetVar.zzh(1);
        if (iZzj2 > 0) {
            zzetVar.zzh(6);
            if (zzetVar.zzj(1) != 0) {
                i3 += 2;
            }
            zzetVar.zzh(1);
        }
        if (zzetVar.zzc() > 7) {
            zzetVar.zzh(7);
            if (zzetVar.zzj(1) != 0) {
                str3 = MimeTypes.AUDIO_E_AC3_JOC;
            } else {
                str3 = MimeTypes.AUDIO_E_AC3;
            }
        } else {
            str3 = MimeTypes.AUDIO_E_AC3;
        }
        zzetVar.zzm();
        zzeyVar.zzh(zzetVar.zze());
        zzt zztVar = new zzt();
        zztVar.zza(str);
        zztVar.zzo(str3);
        zztVar.zzH(i3);
        zztVar.zzJ(i2);
        zztVar.zzs(zzqVar);
        zztVar.zze(str2);
        zztVar.zzj(iZzj);
        return zztVar.zzQ();
    }

    public static zzafn zzc(zzet zzetVar) {
        int iZzf;
        int i2;
        int i3;
        int i4;
        String str;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int iZzd = zzetVar.zzd();
        zzetVar.zzh(40);
        int iZzj = zzetVar.zzj(5);
        zzetVar.zzf(iZzd);
        int i10 = -1;
        if (iZzj > 10) {
            zzetVar.zzh(16);
            int iZzj2 = zzetVar.zzj(2);
            if (iZzj2 == 0) {
                i10 = 0;
            } else if (iZzj2 == 1) {
                i10 = 1;
            } else if (iZzj2 == 2) {
                i10 = 2;
            }
            zzetVar.zzh(3);
            int iZzj3 = zzetVar.zzj(11) + 1;
            int iZzj4 = zzetVar.zzj(2);
            if (iZzj4 == 3) {
                i2 = zzd[zzetVar.zzj(2)];
                i7 = 6;
                i6 = 3;
            } else {
                int iZzj5 = zzetVar.zzj(2);
                int i11 = zzb[iZzj5];
                i6 = iZzj5;
                i2 = zzc[iZzj4];
                i7 = i11;
            }
            iZzf = iZzj3 + iZzj3;
            int i12 = (iZzf * i2) / (i7 * 32);
            int iZzj6 = zzetVar.zzj(3);
            boolean zZzi = zzetVar.zzi();
            i3 = zze[iZzj6] + (zZzi ? 1 : 0);
            zzetVar.zzh(10);
            if (zzetVar.zzi()) {
                zzetVar.zzh(8);
            }
            if (iZzj6 == 0) {
                zzetVar.zzh(5);
                if (zzetVar.zzi()) {
                    zzetVar.zzh(8);
                }
                i8 = 0;
                iZzj6 = 0;
            } else {
                i8 = iZzj6;
            }
            if (i10 == 1) {
                if (zzetVar.zzi()) {
                    zzetVar.zzh(16);
                }
                i9 = 1;
            } else {
                i9 = i10;
            }
            if (zzetVar.zzi()) {
                if (i8 > 2) {
                    zzetVar.zzh(2);
                }
                if ((i8 & 1) != 0 && i8 > 2) {
                    zzetVar.zzh(6);
                }
                if ((i8 & 4) != 0) {
                    zzetVar.zzh(6);
                }
                if (zZzi && zzetVar.zzi()) {
                    zzetVar.zzh(5);
                }
                if (i9 == 0) {
                    if (zzetVar.zzi()) {
                        zzetVar.zzh(6);
                    }
                    if (i8 == 0 && zzetVar.zzi()) {
                        zzetVar.zzh(6);
                    }
                    if (zzetVar.zzi()) {
                        zzetVar.zzh(6);
                    }
                    int iZzj7 = zzetVar.zzj(2);
                    if (iZzj7 == 1) {
                        zzetVar.zzh(5);
                    } else if (iZzj7 == 2) {
                        zzetVar.zzh(12);
                    } else if (iZzj7 == 3) {
                        int iZzj8 = zzetVar.zzj(5);
                        if (zzetVar.zzi()) {
                            zzetVar.zzh(5);
                            if (zzetVar.zzi()) {
                                zzetVar.zzh(4);
                            }
                            if (zzetVar.zzi()) {
                                zzetVar.zzh(4);
                            }
                            if (zzetVar.zzi()) {
                                zzetVar.zzh(4);
                            }
                            if (zzetVar.zzi()) {
                                zzetVar.zzh(4);
                            }
                            if (zzetVar.zzi()) {
                                zzetVar.zzh(4);
                            }
                            if (zzetVar.zzi()) {
                                zzetVar.zzh(4);
                            }
                            if (zzetVar.zzi()) {
                                zzetVar.zzh(4);
                            }
                            if (zzetVar.zzi()) {
                                if (zzetVar.zzi()) {
                                    zzetVar.zzh(4);
                                }
                                if (zzetVar.zzi()) {
                                    zzetVar.zzh(4);
                                }
                            }
                        }
                        if (zzetVar.zzi()) {
                            zzetVar.zzh(5);
                            if (zzetVar.zzi()) {
                                zzetVar.zzh(7);
                                if (zzetVar.zzi()) {
                                    zzetVar.zzh(8);
                                }
                            }
                        }
                        zzetVar.zzh((iZzj8 + 2) * 8);
                        zzetVar.zzm();
                    }
                    if (i8 < 2) {
                        if (zzetVar.zzi()) {
                            zzetVar.zzh(14);
                        }
                        if (iZzj6 == 0 && zzetVar.zzi()) {
                            zzetVar.zzh(14);
                        }
                    }
                    if (!zzetVar.zzi()) {
                        i9 = 0;
                    } else if (i6 == 0) {
                        zzetVar.zzh(5);
                        i9 = 0;
                        i6 = 0;
                    } else {
                        for (int i13 = 0; i13 < i7; i13++) {
                            if (zzetVar.zzi()) {
                                zzetVar.zzh(5);
                            }
                        }
                        i9 = 0;
                    }
                }
            }
            if (zzetVar.zzi()) {
                zzetVar.zzh(5);
                if (i8 == 2) {
                    zzetVar.zzh(4);
                    i8 = 2;
                }
                if (i8 >= 6) {
                    zzetVar.zzh(2);
                }
                if (zzetVar.zzi()) {
                    zzetVar.zzh(8);
                }
                if (i8 == 0 && zzetVar.zzi()) {
                    zzetVar.zzh(8);
                }
                if (iZzj4 < 3) {
                    zzetVar.zzg();
                }
            }
            if (i9 == 0 && i6 != 3) {
                zzetVar.zzg();
            }
            if (i9 == 2 && (i6 == 3 || zzetVar.zzi())) {
                zzetVar.zzh(6);
            }
            i4 = i7 * 256;
            str = (zzetVar.zzi() && zzetVar.zzj(6) == 1 && zzetVar.zzj(8) == 1) ? MimeTypes.AUDIO_E_AC3_JOC : MimeTypes.AUDIO_E_AC3;
            i5 = i12;
        } else {
            zzetVar.zzh(32);
            int iZzj9 = zzetVar.zzj(2);
            String str2 = iZzj9 == 3 ? null : MimeTypes.AUDIO_AC3;
            int iZzj10 = zzetVar.zzj(6);
            int i14 = zzf[iZzj10 / 2] * 1000;
            iZzf = zzf(iZzj9, iZzj10);
            zzetVar.zzh(8);
            int iZzj11 = zzetVar.zzj(3);
            if ((iZzj11 & 1) != 0 && iZzj11 != 1) {
                zzetVar.zzh(2);
            }
            if ((iZzj11 & 4) != 0) {
                zzetVar.zzh(2);
            }
            if (iZzj11 == 2) {
                zzetVar.zzh(2);
            }
            i2 = iZzj9 < 3 ? zzc[iZzj9] : -1;
            i3 = zze[iZzj11] + (zzetVar.zzi() ? 1 : 0);
            i4 = 1536;
            str = str2;
            i5 = i14;
        }
        return new zzafn(str, i10, i3, i2, iZzf, i4, i5, null);
    }

    public static int zzd(byte[] bArr) {
        if (bArr.length < 6) {
            return -1;
        }
        if (((bArr[5] & 248) >> 3) <= 10) {
            byte b = bArr[4];
            return zzf((b & 192) >> 6, b & Utf8.REPLACEMENT_BYTE);
        }
        int i2 = bArr[2] & 7;
        int i3 = ((bArr[3] & 255) | (i2 << 8)) + 1;
        return i3 + i3;
    }

    public static int zze(ByteBuffer byteBuffer) {
        if (((byteBuffer.get(byteBuffer.position() + 5) & 248) >> 3) > 10) {
            return zzb[((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? (byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4 : 3] * 256;
        }
        return 1536;
    }

    private static int zzf(int i2, int i3) {
        int i4;
        if (i2 < 0 || i2 >= 3 || i3 < 0 || (i4 = i3 >> 1) >= 19) {
            return -1;
        }
        int i5 = zzc[i2];
        if (i5 == 44100) {
            int i6 = zzg[i4] + (i3 & 1);
            return i6 + i6;
        }
        int i7 = zzf[i4];
        return i5 == 32000 ? i7 * 6 : i7 * 4;
    }
}
