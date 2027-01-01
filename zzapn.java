package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.annotation.Nullable;
import com.google.android.flexbox.FlexItem;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.k5c;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzapn {
    private boolean zzd;
    private boolean zze;
    private int[] zzf;
    private int zzg;
    private int zzh;

    @Nullable
    private Rect zzi;
    private long zzb = C.TIME_UNSET;
    private long zzc = C.TIME_UNSET;
    private final int[] zza = new int[4];
    private int zzj = -1;
    private int zzk = -1;

    private static int zzg(int[] iArr, int i2) {
        if (i2 >= iArr.length) {
            i2 = 0;
        }
        return iArr[i2];
    }

    private final void zzh(zzet zzetVar, boolean z, Rect rect, int[] iArr) {
        int i2;
        int i3;
        int i4 = !z ? 1 : 0;
        int iWidth = rect.width();
        int i5 = i4 * iWidth;
        int iHeight = rect.height();
        while (true) {
            int i6 = 0;
            do {
                int i7 = 1;
                int iZzj = 0;
                while (true) {
                    if (iZzj >= i7 || i7 > 64) {
                        i2 = iZzj & 3;
                        if (iZzj >= 4) {
                            i3 = iZzj >> 2;
                            break;
                        } else {
                            i3 = iWidth;
                            break;
                        }
                    }
                    if (zzetVar.zzc() < 4) {
                        i2 = -1;
                        i3 = 0;
                        break;
                    } else {
                        iZzj = (iZzj << 4) | zzetVar.zzj(4);
                        i7 <<= 2;
                    }
                }
                int iMin = Math.min(i3, iWidth - i6);
                if (iMin > 0) {
                    int i8 = i5 + iMin;
                    Arrays.fill(iArr, i5, i8, this.zza[i2]);
                    i6 += iMin;
                    i5 = i8;
                }
            } while (i6 < iWidth);
            i4 += 2;
            if (i4 >= iHeight) {
                return;
            }
            i5 = i4 * iWidth;
            zzetVar.zzm();
        }
    }

    public final void zza(String str) {
        int i2;
        String strTrim = str.trim();
        String str2 = zzfq.zza;
        for (String str3 : strTrim.split("\\r?\\n", -1)) {
            if (str3.startsWith("palette: ")) {
                String[] strArrSplit = str3.substring(9).split(",", -1);
                this.zzf = new int[strArrSplit.length];
                for (int i3 = 0; i3 < strArrSplit.length; i3++) {
                    int[] iArr = this.zzf;
                    try {
                        i2 = Integer.parseInt(strArrSplit[i3].trim(), 16);
                    } catch (RuntimeException e) {
                        zzeh.zzd("VobsubParser", "Parsing color failed", e);
                        i2 = 0;
                    }
                    iArr[i3] = i2;
                }
            } else if (str3.startsWith("size: ")) {
                String[] strArrSplit2 = str3.substring(6).trim().split("x", -1);
                if (strArrSplit2.length != 2) {
                    StringBuilder sb = new StringBuilder(str3.length() + 36);
                    sb.append("Ignoring malformed IDX size line: '");
                    sb.append(str3);
                    sb.append("'");
                    zzeh.zzc("VobsubParser", sb.toString());
                } else {
                    try {
                        this.zzg = Integer.parseInt(strArrSplit2[0]);
                        this.zzh = Integer.parseInt(strArrSplit2[1]);
                        this.zzd = true;
                    } catch (RuntimeException e2) {
                        zzeh.zzd("VobsubParser", "Parsing IDX failed", e2);
                    }
                }
            }
        }
    }

    @Nullable
    public final zzcy zzb(zzey zzeyVar) {
        Rect rect;
        if (this.zzf == null || !this.zzd || !this.zze || (rect = this.zzi) == null || this.zzj == -1 || this.zzk == -1 || rect.width() < 2 || this.zzi.height() < 2) {
            return null;
        }
        Rect rect2 = this.zzi;
        int[] iArr = new int[rect2.height() * rect2.width()];
        zzet zzetVar = new zzet();
        zzeyVar.zzh(this.zzj);
        zzetVar.zza(zzeyVar);
        zzh(zzetVar, true, rect2, iArr);
        zzeyVar.zzh(this.zzk);
        zzetVar.zza(zzeyVar);
        zzh(zzetVar, false, rect2, iArr);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr, rect2.width(), rect2.height(), Bitmap.Config.ARGB_8888);
        zzcx zzcxVar = new zzcx();
        zzcxVar.zzc(bitmapCreateBitmap);
        zzcxVar.zzi(rect2.left / this.zzg);
        zzcxVar.zzj(0);
        zzcxVar.zzf(rect2.top / this.zzh, 0);
        zzcxVar.zzg(0);
        zzcxVar.zzm(rect2.width() / this.zzg);
        zzcxVar.zzn(rect2.height() / this.zzh);
        return zzcxVar.zzr();
    }

    public final void zzc() {
        this.zzb = C.TIME_UNSET;
        this.zzc = C.TIME_UNSET;
        this.zze = false;
        this.zzi = null;
        this.zzj = -1;
        this.zzk = -1;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:30:0x0069. Please report as an issue. */
    /* JADX WARN: Switch 'out' block B:24:0x0056 for B:30:0x0069 already processed. Defaulting to fallback option. */
    public final /* synthetic */ void zzd(zzey zzeyVar) {
        char c;
        if (this.zzf == null) {
            zzeh.zzc("VobsubParser", "Skipping SPU (no palette)");
            return;
        }
        if (!this.zzd) {
            zzeh.zzc("VobsubParser", "Skipping SPU (no plane)");
            return;
        }
        int iZzg = zzeyVar.zzg() - 2;
        zzeyVar.zzh(zzeyVar.zzt() + iZzg);
        do {
            int i2 = 4;
            c = 0;
            if (zzeyVar.zzd() >= 4) {
                int iZzg2 = zzeyVar.zzg();
                int iZzt = zzeyVar.zzt() * 10000;
                int iZzt2 = zzeyVar.zzt() + iZzg;
                char c2 = (iZzt2 == iZzg2 || iZzt2 >= zzeyVar.zze()) ? (char) 0 : (char) 1;
                int iZze = c2 != 0 ? iZzt2 : zzeyVar.zze();
                while (true) {
                    char c3 = 1;
                    while (true) {
                        if (zzeyVar.zzg() >= iZze && c3 != 0) {
                            long j = iZzt;
                            int iZzs = zzeyVar.zzs();
                            if (iZzs != 255) {
                                switch (iZzs) {
                                    case 0:
                                        break;
                                    case 1:
                                        this.zzb = j;
                                        c3 = 1;
                                        i2 = 4;
                                        break;
                                    case 2:
                                        this.zzc = j;
                                        c3 = 1;
                                        i2 = 4;
                                        break;
                                    case 3:
                                        if (zzeyVar.zzd() < 2) {
                                            zzeh.zzc("VobsubParser", "Incomplete color command");
                                            c3 = c;
                                        } else {
                                            int iZzs2 = zzeyVar.zzs();
                                            int iZzs3 = zzeyVar.zzs();
                                            int[] iArr = this.zza;
                                            char c4 = c;
                                            iArr[3] = zzg(this.zzf, iZzs2 >> 4);
                                            iArr[2] = zzg(this.zzf, iZzs2 & 15);
                                            iArr[1] = zzg(this.zzf, iZzs3 >> 4);
                                            iArr[c4] = zzg(this.zzf, iZzs3 & 15);
                                            this.zze = true;
                                            c3 = 1;
                                            c = c4;
                                        }
                                        i2 = 4;
                                        break;
                                    case 4:
                                        if (zzeyVar.zzd() < 2) {
                                            zzeh.zzc("VobsubParser", "Incomplete alpha command");
                                        } else if (this.zze) {
                                            int iZzs4 = zzeyVar.zzs();
                                            int iZzs5 = zzeyVar.zzs();
                                            int[] iArr2 = this.zza;
                                            iArr2[3] = (iArr2[3] & FlexItem.MAX_SIZE) | (((iZzs4 >> 4) * 17) << 24);
                                            iArr2[2] = (((iZzs4 & 15) * 17) << 24) | (iArr2[2] & FlexItem.MAX_SIZE);
                                            iArr2[1] = (iArr2[1] & FlexItem.MAX_SIZE) | (((iZzs5 >> 4) * 17) << 24);
                                            iArr2[c] = (iArr2[c] & FlexItem.MAX_SIZE) | (((iZzs5 & 15) * 17) << 24);
                                            c3 = 1;
                                            i2 = 4;
                                        } else {
                                            zzeh.zzc("VobsubParser", "Ignoring alpha command before color command");
                                        }
                                        c3 = c;
                                        i2 = 4;
                                        break;
                                    case 5:
                                        if (zzeyVar.zzd() >= 6) {
                                            int iZzs6 = zzeyVar.zzs();
                                            int iZzs7 = zzeyVar.zzs();
                                            int i3 = iZzs7 >> 4;
                                            int iZzs8 = ((iZzs7 & 15) << 8) | zzeyVar.zzs();
                                            int iZzs9 = zzeyVar.zzs();
                                            int iZzs10 = zzeyVar.zzs();
                                            this.zzi = new Rect((iZzs6 << i2) | i3, (iZzs9 << i2) | (iZzs10 >> 4), iZzs8 + 1, (((iZzs10 & 15) << 8) | zzeyVar.zzs()) + 1);
                                            c3 = 1;
                                            i2 = 4;
                                        } else {
                                            zzeh.zzc("VobsubParser", "Incomplete area command");
                                        }
                                        break;
                                    case 6:
                                        if (zzeyVar.zzd() >= i2) {
                                            this.zzj = zzeyVar.zzt();
                                            this.zzk = zzeyVar.zzt();
                                        } else {
                                            zzeh.zzc("VobsubParser", "Incomplete offsets command");
                                        }
                                        break;
                                    default:
                                        k5c.v(new StringBuilder(String.valueOf(iZzs).length() + 22), "Unrecognized command: ", iZzs, "VobsubParser");
                                        break;
                                }
                                if (zzeyVar.zzg() >= iZze) {
                                }
                            }
                            c3 = c;
                        }
                    }
                }
                if (c2 != 0) {
                    zzeyVar.zzh(iZzt2);
                }
                c = c2;
            }
        } while (c != 0);
    }

    public final /* synthetic */ long zze() {
        return this.zzb;
    }

    public final /* synthetic */ long zzf() {
        return this.zzc;
    }
}
