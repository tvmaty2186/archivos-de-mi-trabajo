package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaot implements zzaoh {
    private static final byte[] zza = {0, 7, 8, 15};
    private static final byte[] zzb = {0, 119, -120, -1};
    private static final byte[] zzc = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    private final Paint zzd;
    private final Paint zze;
    private final Canvas zzf;
    private final zzaom zzg;
    private final zzaol zzh;
    private final zzaos zzi;
    private Bitmap zzj;

    public zzaot(List list) {
        zzey zzeyVar = new zzey((byte[]) list.get(0));
        int iZzt = zzeyVar.zzt();
        int iZzt2 = zzeyVar.zzt();
        Paint paint = new Paint();
        this.zzd = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.zze = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.zzf = new Canvas();
        this.zzg = new zzaom(719, 575, 0, 719, 0, 575);
        this.zzh = new zzaol(0, zzd(), zze(), zzf());
        this.zzi = new zzaos(iZzt, iZzt2);
    }

    private static zzaol zzb(zzet zzetVar, int i2) {
        int[] iArr;
        int iZzj;
        int iZzj2;
        int iZzj3;
        int iZzj4;
        int i3 = 8;
        int iZzj5 = zzetVar.zzj(8);
        zzetVar.zzh(8);
        int[] iArrZzd = zzd();
        int[] iArrZze = zze();
        int[] iArrZzf = zzf();
        int i4 = i2 - 2;
        while (i4 > 0) {
            int iZzj6 = zzetVar.zzj(i3);
            int iZzj7 = zzetVar.zzj(i3);
            if ((iZzj7 & 128) != 0) {
                iArr = iArrZzd;
            } else {
                iArr = (iZzj7 & 64) != 0 ? iArrZze : iArrZzf;
            }
            if ((iZzj7 & 1) != 0) {
                iZzj3 = zzetVar.zzj(i3);
                iZzj4 = zzetVar.zzj(i3);
                iZzj = zzetVar.zzj(i3);
                iZzj2 = zzetVar.zzj(i3);
                i4 -= 6;
            } else {
                int iZzj8 = zzetVar.zzj(6) << 2;
                int iZzj9 = zzetVar.zzj(4) << 4;
                i4 -= 4;
                iZzj = zzetVar.zzj(4) << 4;
                iZzj2 = zzetVar.zzj(2) << 6;
                iZzj3 = iZzj8;
                iZzj4 = iZzj9;
            }
            if (iZzj3 == 0) {
                iZzj2 = 255;
            }
            if (iZzj3 == 0) {
                iZzj = 0;
            }
            if (iZzj3 == 0) {
                iZzj4 = 0;
            }
            int i5 = i3;
            double d = iZzj3;
            String str = zzfq.zza;
            double d2 = iZzj4 - 128;
            double d3 = iZzj - 128;
            iArr[iZzj6] = Math.max(0, Math.min((int) ((d3 * 1.772d) + d), 255)) | (Math.max(0, Math.min((int) ((1.402d * d2) + d), 255)) << 16) | (((byte) (255 - (iZzj2 & 255))) << 24) | (Math.max(0, Math.min((int) ((d - (0.34414d * d3)) - (d2 * 0.71414d)), 255)) << 8);
            iZzj5 = iZzj5;
            i3 = i5;
        }
        return new zzaol(iZzj5, iArrZzd, iArrZze, iArrZzf);
    }

    private static zzaon zzc(zzet zzetVar) {
        byte[] bArr;
        int iZzj = zzetVar.zzj(16);
        zzetVar.zzh(4);
        int iZzj2 = zzetVar.zzj(2);
        boolean zZzi = zzetVar.zzi();
        zzetVar.zzh(1);
        byte[] bArr2 = zzfq.zzb;
        if (iZzj2 != 1) {
            if (iZzj2 == 0) {
                int iZzj3 = zzetVar.zzj(16);
                int iZzj4 = zzetVar.zzj(16);
                if (iZzj3 > 0) {
                    bArr2 = new byte[iZzj3];
                    zzetVar.zzn(bArr2, 0, iZzj3);
                }
                if (iZzj4 > 0) {
                    bArr = new byte[iZzj4];
                    zzetVar.zzn(bArr, 0, iZzj4);
                }
            }
            return new zzaon(iZzj, zZzi, bArr2, bArr);
        }
        zzetVar.zzh(zzetVar.zzj(8) * 16);
        bArr = bArr2;
        return new zzaon(iZzj, zZzi, bArr2, bArr);
    }

    private static int[] zzd() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int[] zze() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i2 = 1; i2 < 16; i2++) {
            int i3 = i2 & 4;
            int i4 = i2 & 2;
            int i5 = i2 & 1;
            if (i2 < 8) {
                iArr[i2] = ((1 != i5 ? 0 : 255) << 16) | (-16777216) | ((i4 != 0 ? 255 : 0) << 8) | (i3 == 0 ? 0 : 255);
            } else {
                iArr[i2] = ((1 != i5 ? 0 : 127) << 16) | (-16777216) | ((i4 != 0 ? 127 : 0) << 8) | (i3 == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static int[] zzf() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            if (i2 < 8) {
                iArr[i2] = (((i2 & 2) != 0 ? 255 : 0) << 8) | ((1 != (i2 & 1) ? 0 : 255) << 16) | 1056964608 | ((i2 & 4) == 0 ? 0 : 255);
            } else {
                int i3 = i2 & 136;
                if (i3 == 0) {
                    iArr[i2] = ((((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0)) << 8) | (((1 != (i2 & 1) ? 0 : 85) + ((i2 & 16) != 0 ? 170 : 0)) << 16) | (-16777216) | (((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i3 == 8) {
                    iArr[i2] = ((((i2 & 2) != 0 ? 85 : 0) + ((i2 & 32) != 0 ? 170 : 0)) << 8) | (((1 != (i2 & 1) ? 0 : 85) + ((i2 & 16) != 0 ? 170 : 0)) << 16) | 2130706432 | (((i2 & 4) == 0 ? 0 : 85) + ((i2 & 64) == 0 ? 0 : 170));
                } else if (i3 == 128) {
                    iArr[i2] = (((((i2 & 2) != 0 ? 43 : 0) + 127) + ((i2 & 32) != 0 ? 85 : 0)) << 8) | ((((1 != (i2 & 1) ? 0 : 43) + 127) + ((i2 & 16) != 0 ? 85 : 0)) << 16) | (-16777216) | (((i2 & 4) == 0 ? 0 : 43) + 127 + ((i2 & 64) == 0 ? 0 : 85));
                } else if (i3 == 136) {
                    iArr[i2] = ((((i2 & 2) != 0 ? 43 : 0) + ((i2 & 32) != 0 ? 85 : 0)) << 8) | (((1 != (i2 & 1) ? 0 : 43) + ((i2 & 16) != 0 ? 85 : 0)) << 16) | (-16777216) | (((i2 & 4) == 0 ? 0 : 43) + ((i2 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:122:0x0201 A[LOOP:3: B:89:0x0163->B:122:0x0201, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:144:0x01fa A[EDGE_INSN: B:144:0x01fa->B:120:0x01fa BREAK  A[LOOP:3: B:89:0x0163->B:122:0x0201], SYNTHETIC] */
    private static void zzg(byte[] bArr, int[] iArr, int i2, int i3, int i4, @Nullable Paint paint, Canvas canvas) {
        byte[] bArr2;
        byte[] bArr3;
        char c;
        int iZzj;
        int iZzj2;
        int iZzj3;
        byte[] bArr4;
        int i5;
        int iZzj4;
        int iZzj5;
        int i6;
        int i7;
        int iZzj6;
        int i8;
        Paint paint2 = paint;
        zzet zzetVar = new zzet(bArr, bArr.length);
        int i9 = i3;
        int i10 = i4;
        byte[] bArrZzh = null;
        byte[] bArrZzh2 = null;
        byte[] bArrZzh3 = null;
        while (zzetVar.zzc() != 0) {
            int iZzj7 = zzetVar.zzj(8);
            if (iZzj7 != 240) {
                int i11 = 4;
                int i12 = 1;
                int i13 = 2;
                switch (iZzj7) {
                    case 16:
                        int i14 = 1;
                        if (i2 == 3) {
                            if (bArrZzh == null) {
                                bArr3 = zzb;
                                bArr2 = bArr3;
                            } else {
                                bArr2 = bArrZzh;
                            }
                        } else if (i2 != 2) {
                            bArr2 = null;
                        } else if (bArrZzh3 == null) {
                            bArr3 = zza;
                            bArr2 = bArr3;
                        } else {
                            bArr2 = bArrZzh3;
                        }
                        int i15 = 0;
                        while (true) {
                            int iZzj8 = zzetVar.zzj(2);
                            if (iZzj8 != 0) {
                                iZzj2 = i14;
                                iZzj = iZzj8;
                            } else {
                                if (zzetVar.zzi()) {
                                    iZzj3 = zzetVar.zzj(3) + 3;
                                    iZzj = zzetVar.zzj(2);
                                } else {
                                    if (zzetVar.zzi()) {
                                        iZzj2 = i14;
                                        iZzj = 0;
                                    } else {
                                        int iZzj9 = zzetVar.zzj(2);
                                        if (iZzj9 == 0) {
                                            c = 4;
                                            i15 = i14;
                                            iZzj = 0;
                                            iZzj2 = 0;
                                        } else if (iZzj9 == i14) {
                                            c = 4;
                                            i15 = i15;
                                            iZzj2 = 2;
                                            iZzj = 0;
                                        } else if (iZzj9 == 2) {
                                            c = 4;
                                            i15 = i15;
                                            iZzj2 = zzetVar.zzj(4) + 12;
                                            iZzj = zzetVar.zzj(2);
                                        } else if (iZzj9 != 3) {
                                            iZzj = 0;
                                            iZzj2 = 0;
                                        } else {
                                            iZzj3 = zzetVar.zzj(8) + 29;
                                            iZzj = zzetVar.zzj(2);
                                        }
                                        if (iZzj2 == 0 && paint2 != null) {
                                            int i16 = i10 + 1;
                                            float f = i10;
                                            if (bArr2 != 0) {
                                                iZzj = bArr2[iZzj];
                                            }
                                            paint2.setColor(iArr[iZzj]);
                                            canvas.drawRect(i9, f, i9 + iZzj2, i16, paint2);
                                        }
                                        i9 += iZzj2;
                                        if (i15 != 0) {
                                            break;
                                        }
                                        paint2 = paint;
                                        i15 = i15;
                                        i14 = 1;
                                    }
                                    c = 4;
                                    if (iZzj2 == 0) {
                                    }
                                    i9 += iZzj2;
                                    if (i15 != 0) {
                                        break;
                                        break;
                                    } else {
                                        paint2 = paint;
                                        i15 = i15;
                                        i14 = 1;
                                    }
                                }
                                iZzj2 = iZzj3;
                            }
                            c = 4;
                            if (iZzj2 == 0) {
                            }
                            i9 += iZzj2;
                            if (i15 != 0) {
                                break;
                                break;
                            } else {
                                paint2 = paint;
                                i15 = i15;
                                i14 = 1;
                            }
                        }
                        zzetVar.zzm();
                        break;
                    case 17:
                        if (i2 == 3) {
                            bArr4 = bArrZzh2 == null ? zzc : bArrZzh2;
                        } else {
                            bArr4 = null;
                        }
                        boolean z = false;
                        while (true) {
                            int iZzj10 = zzetVar.zzj(i11);
                            if (iZzj10 != 0) {
                                i5 = 1;
                                z = z;
                            } else if (zzetVar.zzi()) {
                                if (zzetVar.zzi()) {
                                    int iZzj11 = zzetVar.zzj(i13);
                                    if (iZzj11 == 0) {
                                        i5 = 1;
                                    } else if (iZzj11 == 1) {
                                        i5 = i13;
                                    } else if (iZzj11 == i13) {
                                        iZzj4 = zzetVar.zzj(i11) + 9;
                                        iZzj5 = zzetVar.zzj(i11);
                                    } else if (iZzj11 != 3) {
                                        z = z;
                                        iZzj10 = 0;
                                        i5 = 0;
                                    } else {
                                        iZzj4 = zzetVar.zzj(8) + 25;
                                        iZzj5 = zzetVar.zzj(i11);
                                    }
                                    iZzj10 = 0;
                                } else {
                                    iZzj4 = zzetVar.zzj(i13) + i11;
                                    iZzj5 = zzetVar.zzj(i11);
                                }
                                i5 = iZzj4;
                                z = z;
                                iZzj10 = iZzj5;
                            } else {
                                int iZzj12 = zzetVar.zzj(3);
                                if (iZzj12 != 0) {
                                    i5 = iZzj12 + 2;
                                    iZzj10 = 0;
                                } else {
                                    z = true;
                                    iZzj10 = 0;
                                    i5 = 0;
                                }
                            }
                            if (i5 == 0 || paint2 == null) {
                                i6 = i13;
                            } else {
                                int i17 = i10 + 1;
                                float f2 = i10;
                                if (bArr4 != 0) {
                                    iZzj10 = bArr4[iZzj10];
                                }
                                paint2.setColor(iArr[iZzj10]);
                                i6 = 2;
                                canvas.drawRect(i9, f2, i9 + i5, i17, paint2);
                            }
                            i9 += i5;
                            if (z) {
                                break;
                            }
                            i13 = i6;
                            z = z;
                            i11 = 4;
                        }
                        zzetVar.zzm();
                        continue;
                    case 18:
                        int i18 = i9;
                        int i19 = 0;
                        while (true) {
                            int iZzj13 = zzetVar.zzj(8);
                            if (iZzj13 != 0) {
                                i7 = i19;
                                iZzj6 = i12;
                            } else if (zzetVar.zzi()) {
                                i7 = i19;
                                iZzj6 = zzetVar.zzj(7);
                                iZzj13 = zzetVar.zzj(8);
                            } else {
                                int iZzj14 = zzetVar.zzj(7);
                                if (iZzj14 != 0) {
                                    i7 = i19;
                                    iZzj6 = iZzj14;
                                    iZzj13 = 0;
                                } else {
                                    i7 = i12;
                                    iZzj13 = 0;
                                    iZzj6 = 0;
                                }
                            }
                            if (iZzj6 == 0 || paint2 == null) {
                                i8 = i12;
                            } else {
                                paint2.setColor(iArr[iZzj13]);
                                i8 = i12;
                                canvas.drawRect(i18, i10, i18 + iZzj6, i10 + 1, paint2);
                            }
                            i18 += iZzj6;
                            if (i7 != 0) {
                                break;
                            }
                            i12 = i8;
                            i19 = i7;
                        }
                        i9 = i18;
                        continue;
                    default:
                        switch (iZzj7) {
                            case 32:
                                bArrZzh3 = zzh(4, 4, zzetVar);
                                break;
                            case 33:
                                bArrZzh = zzh(4, 8, zzetVar);
                                break;
                            case 34:
                                bArrZzh2 = zzh(16, 8, zzetVar);
                                break;
                            default:
                                continue;
                        }
                        break;
                }
            } else {
                i10 += 2;
                i9 = i3;
            }
            paint2 = paint;
        }
    }

    private static byte[] zzh(int i2, int i3, zzet zzetVar) {
        byte[] bArr = new byte[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            bArr[i4] = (byte) zzetVar.zzj(i3);
        }
        return bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzaoh
    public final void zza(byte[] bArr, int i2, int i3, zzaog zzaogVar, zzdu zzduVar) {
        boolean z;
        zzanz zzanzVar;
        Canvas canvas;
        char c;
        char c2;
        char c3;
        int i4;
        Canvas canvas2;
        int i5;
        zzaoq zzaoqVar;
        int iZzj;
        int iZzj2;
        int iZzj3;
        int iZzj4;
        int i6;
        int iZzj5;
        zzet zzetVar = new zzet(bArr, i2 + i3);
        zzetVar.zzf(i2);
        while (true) {
            z = true;
            if (zzetVar.zzc() < 48 || zzetVar.zzj(8) != 15) {
                break;
            }
            zzaos zzaosVar = this.zzi;
            int iZzj6 = zzetVar.zzj(8);
            int iZzj7 = zzetVar.zzj(16);
            int iZzj8 = zzetVar.zzj(16);
            int iZze = zzetVar.zze() + iZzj8;
            if (iZzj8 * 8 > zzetVar.zzc()) {
                zzeh.zzc("DvbParser", "Data field length exceeds limit");
                zzetVar.zzh(zzetVar.zzc());
            } else {
                switch (iZzj6) {
                    case 16:
                        if (iZzj7 == zzaosVar.zza) {
                            zzaoo zzaooVar = zzaosVar.zzi;
                            int iZzj9 = zzetVar.zzj(8);
                            int iZzj10 = zzetVar.zzj(4);
                            int iZzj11 = zzetVar.zzj(2);
                            zzetVar.zzh(2);
                            SparseArray sparseArray = new SparseArray();
                            for (int i7 = iZzj8 - 2; i7 > 0; i7 -= 6) {
                                int iZzj12 = zzetVar.zzj(8);
                                zzetVar.zzh(8);
                                sparseArray.put(iZzj12, new zzaop(zzetVar.zzj(16), zzetVar.zzj(16)));
                            }
                            zzaoo zzaooVar2 = new zzaoo(iZzj9, iZzj10, iZzj11, sparseArray);
                            if (zzaooVar2.zzb != 0) {
                                zzaosVar.zzi = zzaooVar2;
                                zzaosVar.zzc.clear();
                                zzaosVar.zzd.clear();
                                zzaosVar.zze.clear();
                            } else if (zzaooVar != null) {
                                if (zzaooVar.zza != zzaooVar2.zza) {
                                    zzaosVar.zzi = zzaooVar2;
                                }
                            }
                        }
                        break;
                    case 17:
                        zzaoo zzaooVar3 = zzaosVar.zzi;
                        if (iZzj7 == zzaosVar.zza && zzaooVar3 != null) {
                            int iZzj13 = zzetVar.zzj(8);
                            zzetVar.zzh(4);
                            boolean zZzi = zzetVar.zzi();
                            zzetVar.zzh(3);
                            int iZzj14 = zzetVar.zzj(16);
                            int iZzj15 = zzetVar.zzj(16);
                            int iZzj16 = zzetVar.zzj(3);
                            int iZzj17 = zzetVar.zzj(3);
                            zzetVar.zzh(2);
                            int iZzj18 = zzetVar.zzj(8);
                            int iZzj19 = zzetVar.zzj(8);
                            int iZzj20 = zzetVar.zzj(4);
                            int iZzj21 = zzetVar.zzj(2);
                            zzetVar.zzh(2);
                            int i8 = iZzj8 - 10;
                            SparseArray sparseArray2 = new SparseArray();
                            while (i8 > 0) {
                                int iZzj22 = zzetVar.zzj(16);
                                int iZzj23 = zzetVar.zzj(2);
                                int iZzj24 = zzetVar.zzj(2);
                                int iZzj25 = zzetVar.zzj(12);
                                zzetVar.zzh(4);
                                int iZzj26 = zzetVar.zzj(12);
                                int i9 = i8 - 6;
                                if (iZzj23 == 1) {
                                    i8 -= 8;
                                    iZzj = zzetVar.zzj(8);
                                    iZzj2 = zzetVar.zzj(8);
                                } else if (iZzj23 == 2) {
                                    iZzj23 = 2;
                                    i8 -= 8;
                                    iZzj = zzetVar.zzj(8);
                                    iZzj2 = zzetVar.zzj(8);
                                } else {
                                    i8 = i9;
                                    iZzj = 0;
                                    iZzj2 = 0;
                                }
                                sparseArray2.put(iZzj22, new zzaor(iZzj23, iZzj24, iZzj25, iZzj26, iZzj, iZzj2));
                            }
                            zzaoq zzaoqVar2 = new zzaoq(iZzj13, zZzi, iZzj14, iZzj15, iZzj16, iZzj17, iZzj18, iZzj19, iZzj20, iZzj21, sparseArray2);
                            if (zzaooVar3.zzb == 0 && (zzaoqVar = (zzaoq) zzaosVar.zzc.get(zzaoqVar2.zza)) != null) {
                                int i10 = 0;
                                while (true) {
                                    SparseArray sparseArray3 = zzaoqVar.zzj;
                                    if (i10 >= sparseArray3.size()) {
                                        break;
                                    }
                                    zzaoqVar2.zzj.put(sparseArray3.keyAt(i10), (zzaor) sparseArray3.valueAt(i10));
                                    i10++;
                                }
                            }
                            zzaosVar.zzc.put(zzaoqVar2.zza, zzaoqVar2);
                        }
                        break;
                    case 18:
                        if (iZzj7 == zzaosVar.zza) {
                            zzaol zzaolVarZzb = zzb(zzetVar, iZzj8);
                            zzaosVar.zzd.put(zzaolVarZzb.zza, zzaolVarZzb);
                        } else if (iZzj7 == zzaosVar.zzb) {
                            zzaol zzaolVarZzb2 = zzb(zzetVar, iZzj8);
                            zzaosVar.zzf.put(zzaolVarZzb2.zza, zzaolVarZzb2);
                        }
                        break;
                    case 19:
                        if (iZzj7 == zzaosVar.zza) {
                            zzaon zzaonVarZzc = zzc(zzetVar);
                            zzaosVar.zze.put(zzaonVarZzc.zza, zzaonVarZzc);
                        } else if (iZzj7 == zzaosVar.zzb) {
                            zzaon zzaonVarZzc2 = zzc(zzetVar);
                            zzaosVar.zzg.put(zzaonVarZzc2.zza, zzaonVarZzc2);
                        }
                        break;
                    case 20:
                        if (iZzj7 == zzaosVar.zza) {
                            zzetVar.zzh(4);
                            boolean zZzi2 = zzetVar.zzi();
                            zzetVar.zzh(3);
                            int iZzj27 = zzetVar.zzj(16);
                            int iZzj28 = zzetVar.zzj(16);
                            if (zZzi2) {
                                int iZzj29 = zzetVar.zzj(16);
                                iZzj3 = zzetVar.zzj(16);
                                iZzj5 = zzetVar.zzj(16);
                                iZzj4 = zzetVar.zzj(16);
                                i6 = iZzj29;
                            } else {
                                iZzj3 = iZzj27;
                                iZzj4 = iZzj28;
                                i6 = 0;
                                iZzj5 = 0;
                            }
                            zzaosVar.zzh = new zzaom(iZzj27, iZzj28, i6, iZzj3, iZzj5, iZzj4);
                        }
                        break;
                }
                zzetVar.zzo(iZze - zzetVar.zze());
            }
        }
        zzaos zzaosVar2 = this.zzi;
        zzaoo zzaooVar4 = zzaosVar2.zzi;
        if (zzaooVar4 == null) {
            zzanzVar = new zzanz(zzgzb.zzi(), C.TIME_UNSET, C.TIME_UNSET);
        } else {
            zzaom zzaomVar = zzaosVar2.zzh;
            if (zzaomVar == null) {
                zzaomVar = this.zzg;
            }
            Bitmap bitmap = this.zzj;
            if (bitmap == null || zzaomVar.zza + 1 != bitmap.getWidth() || zzaomVar.zzb + 1 != this.zzj.getHeight()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(zzaomVar.zza + 1, zzaomVar.zzb + 1, Bitmap.Config.ARGB_8888);
                this.zzj = bitmapCreateBitmap;
                this.zzf.setBitmap(bitmapCreateBitmap);
            }
            ArrayList arrayList = new ArrayList();
            SparseArray sparseArray4 = zzaooVar4.zzc;
            int i11 = 0;
            while (i11 < sparseArray4.size()) {
                Canvas canvas3 = this.zzf;
                canvas3.save();
                zzaop zzaopVar = (zzaop) sparseArray4.valueAt(i11);
                zzaoq zzaoqVar3 = (zzaoq) zzaosVar2.zzc.get(sparseArray4.keyAt(i11));
                int i12 = zzaopVar.zza + zzaomVar.zzc;
                int i13 = zzaopVar.zzb + zzaomVar.zze;
                int i14 = zzaoqVar3.zzc;
                int i15 = i12 + i14;
                boolean z2 = z;
                int iMin = Math.min(i15, zzaomVar.zzd);
                int i16 = zzaoqVar3.zzd;
                int i17 = i13 + i16;
                canvas3.clipRect(i12, i13, iMin, Math.min(i17, zzaomVar.zzf));
                int i18 = zzaoqVar3.zzf;
                zzaol zzaolVar = (zzaol) zzaosVar2.zzd.get(i18);
                if (zzaolVar == null && (zzaolVar = (zzaol) zzaosVar2.zzf.get(i18)) == null) {
                    zzaolVar = this.zzh;
                }
                SparseArray sparseArray5 = zzaoqVar3.zzj;
                SparseArray sparseArray6 = sparseArray4;
                int i19 = i11;
                int i20 = 0;
                while (i20 < sparseArray5.size()) {
                    int iKeyAt = sparseArray5.keyAt(i20);
                    int i21 = i20;
                    zzaor zzaorVar = (zzaor) sparseArray5.valueAt(i20);
                    SparseArray sparseArray7 = sparseArray5;
                    zzaon zzaonVar = (zzaon) zzaosVar2.zze.get(iKeyAt);
                    if (zzaonVar == null) {
                        zzaonVar = (zzaon) zzaosVar2.zzg.get(iKeyAt);
                    }
                    if (zzaonVar != null) {
                        Paint paint = zzaonVar.zzb ? null : this.zzd;
                        int i22 = zzaoqVar3.zze;
                        int i23 = zzaorVar.zza + i12;
                        int i24 = i13 + zzaorVar.zzb;
                        canvas2 = canvas3;
                        int[] iArr = i22 == 3 ? zzaolVar.zzd : i22 == 2 ? zzaolVar.zzc : zzaolVar.zzb;
                        i5 = i15;
                        zzg(zzaonVar.zzc, iArr, i22, i23, i24, paint, canvas2);
                        zzg(zzaonVar.zzd, iArr, i22, i23, i24 + 1, paint, canvas2);
                    } else {
                        canvas2 = canvas3;
                        i5 = i15;
                    }
                    i12 = i12;
                    i15 = i5;
                    i20 = i21 + 1;
                    i14 = i14;
                    canvas3 = canvas2;
                    sparseArray5 = sparseArray7;
                    zzaosVar2 = zzaosVar2;
                }
                zzaos zzaosVar3 = zzaosVar2;
                Canvas canvas4 = canvas3;
                int i25 = i12;
                int i26 = i14;
                int i27 = i15;
                float f = i13;
                float f2 = i25;
                if (zzaoqVar3.zzb) {
                    int i28 = zzaoqVar3.zze;
                    if (i28 == 3) {
                        i4 = zzaolVar.zzd[zzaoqVar3.zzg];
                        c3 = 2;
                    } else {
                        c3 = 2;
                        i4 = i28 == 2 ? zzaolVar.zzc[zzaoqVar3.zzh] : zzaolVar.zzb[zzaoqVar3.zzi];
                    }
                    Paint paint2 = this.zze;
                    paint2.setColor(i4);
                    float f3 = i27;
                    c2 = c3;
                    c = 3;
                    canvas = canvas4;
                    canvas.drawRect(f2, f, f3, i17, paint2);
                } else {
                    canvas = canvas4;
                    c = 3;
                    c2 = 2;
                }
                zzcx zzcxVar = new zzcx();
                zzcxVar.zzc(Bitmap.createBitmap(this.zzj, i25, i13, i26, i16));
                float f4 = zzaomVar.zza;
                zzcxVar.zzi(f2 / f4);
                zzcxVar.zzj(0);
                float f5 = zzaomVar.zzb;
                zzcxVar.zzf(f / f5, 0);
                zzcxVar.zzg(0);
                zzcxVar.zzm(i26 / f4);
                zzcxVar.zzn(i16 / f5);
                arrayList.add(zzcxVar.zzr());
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                i11 = i19 + 1;
                z = z2;
                zzaosVar2 = zzaosVar3;
                sparseArray4 = sparseArray6;
            }
            zzanzVar = new zzanz(arrayList, C.TIME_UNSET, C.TIME_UNSET);
        }
        zzduVar.zza(zzanzVar);
    }
}
