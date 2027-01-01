package com.google.android.gms.internal.ads;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.TypefaceSpan;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.js1;
import defpackage.k5c;
import defpackage.lhc;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzapm implements zzaoh {
    private final zzey zza = new zzey();
    private final boolean zzb;
    private final int zzc;
    private final int zzd;
    private final String zze;
    private final float zzf;
    private final int zzg;

    public zzapm(List list) {
        int size = list.size();
        String str = C.SANS_SERIF_NAME;
        if (size != 1 || (((byte[]) list.get(0)).length != 48 && ((byte[]) list.get(0)).length != 53)) {
            this.zzc = 0;
            this.zzd = -1;
            this.zze = C.SANS_SERIF_NAME;
            this.zzb = false;
            this.zzf = 0.85f;
            this.zzg = -1;
            return;
        }
        byte[] bArr = (byte[]) list.get(0);
        this.zzc = bArr[24];
        this.zzd = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
        this.zze = true == "Serif".equals(zzfq.zzk(bArr, 43, bArr.length + (-43))) ? C.SERIF_NAME : str;
        int i2 = bArr[25] * 20;
        this.zzg = i2;
        boolean z = (bArr[0] & 32) != 0;
        this.zzb = z;
        if (z) {
            this.zzf = Math.max(0.0f, Math.min(((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i2, 0.95f));
        } else {
            this.zzf = 0.85f;
        }
    }

    private static void zzb(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            int i7 = i6 | 33;
            int i8 = i2 & 1;
            int i9 = i2 & 2;
            boolean z = true;
            if (i8 != 0) {
                if (i9 != 0) {
                    k5c.o(3, spannableStringBuilder, i4, i5, i7);
                } else {
                    k5c.o(1, spannableStringBuilder, i4, i5, i7);
                    z = false;
                }
            } else if (i9 != 0) {
                k5c.o(2, spannableStringBuilder, i4, i5, i7);
            } else {
                z = false;
            }
            if ((i2 & 4) != 0) {
                lhc.b(spannableStringBuilder, i4, i5, i7);
            } else {
                if (i8 != 0 || z) {
                    return;
                }
                k5c.o(0, spannableStringBuilder, i4, i5, i7);
            }
        }
    }

    private static void zzc(SpannableStringBuilder spannableStringBuilder, int i2, int i3, int i4, int i5, int i6) {
        if (i2 != i3) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i2 >>> 8) | ((i2 & 255) << 24)), i4, i5, i6 | 33);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzaoh
    public final void zza(byte[] bArr, int i2, int i3, zzaog zzaogVar, zzdu zzduVar) {
        String strZzK;
        int i4;
        int i5;
        int i6;
        SpannableStringBuilder spannableStringBuilder;
        int i7;
        int i8;
        zzey zzeyVar = this.zza;
        zzeyVar.zzb(bArr, i2 + i3);
        zzeyVar.zzh(i2);
        int i9 = 1;
        int i10 = 0;
        int i11 = 2;
        zzgvz.zza(zzeyVar.zzd() >= 2);
        int iZzt = zzeyVar.zzt();
        if (iZzt == 0) {
            strZzK = "";
        } else {
            int iZzg = zzeyVar.zzg();
            Charset charsetZzR = zzeyVar.zzR();
            int iZzg2 = zzeyVar.zzg() - iZzg;
            if (charsetZzR == null) {
                charsetZzR = StandardCharsets.UTF_8;
            }
            strZzK = zzeyVar.zzK(iZzt - iZzg2, charsetZzR);
        }
        if (strZzK.isEmpty()) {
            zzduVar.zza(new zzanz(zzgzb.zzi(), C.TIME_UNSET, C.TIME_UNSET));
            return;
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(strZzK);
        int i12 = this.zzc;
        zzb(spannableStringBuilder2, i12, 0, 0, spannableStringBuilder2.length(), 16711680);
        int i13 = i12;
        int i14 = this.zzd;
        zzc(spannableStringBuilder2, i14, -1, 0, spannableStringBuilder2.length(), 16711680);
        int i15 = i14;
        String str = this.zze;
        int length = spannableStringBuilder2.length();
        if (str != C.SANS_SERIF_NAME) {
            spannableStringBuilder2.setSpan(new TypefaceSpan(str), 0, length, 16711713);
        }
        float fMax = this.zzf;
        while (zzeyVar.zzd() >= 8) {
            int iZzg3 = zzeyVar.zzg();
            int iZzB = zzeyVar.zzB();
            int iZzB2 = zzeyVar.zzB();
            if (iZzB2 == 1937013100) {
                zzgvz.zza(zzeyVar.zzd() >= i11 ? i9 : i10);
                int iZzt2 = zzeyVar.zzt();
                int i16 = i10;
                while (i16 < iZzt2) {
                    zzgvz.zza(zzeyVar.zzd() >= 12 ? i9 : i10);
                    int iZzt3 = zzeyVar.zzt();
                    int iZzt4 = zzeyVar.zzt();
                    zzeyVar.zzk(i11);
                    int i17 = iZzt2;
                    int iZzs = zzeyVar.zzs();
                    zzeyVar.zzk(i9);
                    int iZzB3 = zzeyVar.zzB();
                    if (iZzt4 > spannableStringBuilder2.length()) {
                        int length2 = spannableStringBuilder2.length();
                        spannableStringBuilder = spannableStringBuilder2;
                        StringBuilder sb = new StringBuilder(js1.d(String.valueOf(iZzt4).length() + 44, 2, String.valueOf(length2)));
                        sb.append("Truncating styl end (");
                        sb.append(iZzt4);
                        sb.append(") to cueText.length() (");
                        sb.append(length2);
                        sb.append(").");
                        zzeh.zzc("Tx3gParser", sb.toString());
                        iZzt4 = spannableStringBuilder.length();
                    } else {
                        spannableStringBuilder = spannableStringBuilder2;
                    }
                    if (iZzt3 >= iZzt4) {
                        StringBuilder sb2 = new StringBuilder(js1.d(String.valueOf(iZzt3).length() + 36, 2, String.valueOf(iZzt4)));
                        sb2.append("Ignoring styl with start (");
                        sb2.append(iZzt3);
                        sb2.append(") >= end (");
                        sb2.append(iZzt4);
                        sb2.append(").");
                        zzeh.zzc("Tx3gParser", sb2.toString());
                        i7 = i13;
                        spannableStringBuilder2 = spannableStringBuilder;
                        i8 = i15;
                    } else {
                        spannableStringBuilder2 = spannableStringBuilder;
                        int i18 = i13;
                        zzb(spannableStringBuilder2, iZzs, i18, iZzt3, iZzt4, 0);
                        i7 = i18;
                        i8 = i15;
                        zzc(spannableStringBuilder2, iZzB3, i8, iZzt3, iZzt4, 0);
                    }
                    iZzt2 = i17;
                    i13 = i7;
                    i15 = i8;
                    i9 = 1;
                    i11 = 2;
                    i16++;
                    i10 = 0;
                }
                i4 = i13;
                i5 = i15;
                i6 = i11;
            } else {
                i4 = i13;
                i5 = i15;
                if (iZzB2 == 1952608120 && this.zzb) {
                    i6 = 2;
                    zzgvz.zza(zzeyVar.zzd() >= 2);
                    float fZzt = zzeyVar.zzt();
                    int i19 = this.zzg;
                    String str2 = zzfq.zza;
                    fMax = Math.max(0.0f, Math.min(fZzt / i19, 0.95f));
                } else {
                    i6 = 2;
                }
            }
            zzeyVar.zzh(iZzg3 + iZzB);
            i13 = i4;
            i11 = i6;
            i15 = i5;
            i9 = 1;
            i10 = 0;
        }
        zzcx zzcxVar = new zzcx();
        zzcxVar.zza(spannableStringBuilder2);
        zzcxVar.zzf(fMax, 0);
        zzcxVar.zzg(0);
        zzduVar.zza(new zzanz(zzgzb.zzj(zzcxVar.zzr()), C.TIME_UNSET, C.TIME_UNSET));
    }
}
