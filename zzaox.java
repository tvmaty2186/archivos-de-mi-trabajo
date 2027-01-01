package com.google.android.gms.internal.ads;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.annotation.Nullable;
import com.facebook.g0;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import defpackage.k5c;
import defpackage.v10;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaox implements zzaoh {
    private static final Pattern zza = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    private final boolean zzb;

    @Nullable
    private final zzaow zzc;
    private final zzey zzd;
    private Map zze;
    private float zzf;
    private float zzg;

    public zzaox(@Nullable List list) {
        this.zzf = -3.4028235E38f;
        this.zzg = -3.4028235E38f;
        this.zzd = new zzey();
        if (list == null || list.isEmpty()) {
            this.zzb = false;
            this.zzc = null;
            return;
        }
        this.zzb = true;
        String strZzj = zzfq.zzj((byte[]) list.get(0));
        zzgvz.zza(strZzj.startsWith("Format:"));
        zzaow zzaowVarZza = zzaow.zza(strZzj);
        zzaowVarZza.getClass();
        this.zzc = zzaowVarZza;
        zzb(new zzey((byte[]) list.get(1)), StandardCharsets.UTF_8);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final void zzb(zzey zzeyVar, Charset charset) {
        while (true) {
            String strZzN = zzeyVar.zzN(charset);
            if (strZzN == null) {
                return;
            }
            if ("[Script Info]".equalsIgnoreCase(strZzN)) {
                while (true) {
                    String strZzN2 = zzeyVar.zzN(charset);
                    if (strZzN2 == null || (zzeyVar.zzd() != 0 && zzeyVar.zzp(charset) == 91)) {
                        break;
                    }
                    String[] strArrSplit = strZzN2.split(":");
                    if (strArrSplit.length == 2) {
                        String strZza = zzgvh.zza(strArrSplit[0].trim());
                        switch (strZza.hashCode()) {
                            case 1879649548:
                                if (strZza.equals("playresx")) {
                                    this.zzf = Float.parseFloat(strArrSplit[1].trim());
                                }
                                break;
                            case 1879649549:
                                if (strZza.equals("playresy")) {
                                    try {
                                        this.zzg = Float.parseFloat(strArrSplit[1].trim());
                                    } catch (NumberFormatException unused) {
                                    }
                                }
                                break;
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strZzN)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                zzaoy zzaoyVarZza = null;
                while (true) {
                    String strZzN3 = zzeyVar.zzN(charset);
                    if (strZzN3 == null || (zzeyVar.zzd() != 0 && zzeyVar.zzp(charset) == 91)) {
                        break;
                    }
                    if (strZzN3.startsWith("Format:")) {
                        zzaoyVarZza = zzaoy.zza(strZzN3);
                    } else if (strZzN3.startsWith("Style:")) {
                        if (zzaoyVarZza == null) {
                            zzeh.zzc("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(strZzN3));
                        } else {
                            zzapa zzapaVarZza = zzapa.zza(strZzN3, zzaoyVarZza);
                            if (zzapaVarZza != null) {
                                linkedHashMap.put(zzapaVarZza.zza, zzapaVarZza);
                            }
                        }
                    }
                }
                this.zze = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(strZzN)) {
                zzeh.zzb("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strZzN)) {
                return;
            }
        }
    }

    private static long zzc(String str) {
        Matcher matcher = zza.matcher(str.trim());
        if (!matcher.matches()) {
            return C.TIME_UNSET;
        }
        String strGroup = matcher.group(1);
        String str2 = zzfq.zza;
        long j = Long.parseLong(strGroup) * 3600000000L;
        long j2 = Long.parseLong(matcher.group(2)) * 60000000;
        return j + j2 + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * 10000);
    }

    private static float zzd(int i2) {
        if (i2 == 0) {
            return 0.05f;
        }
        if (i2 != 1) {
            return i2 != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    private static int zze(long j, List list, List list2) {
        int i2;
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                i2 = 0;
                break;
            }
            if (((Long) list.get(size)).longValue() == j) {
                return size;
            }
            if (((Long) list.get(size)).longValue() < j) {
                i2 = size + 1;
                break;
            }
        }
        list.add(i2, Long.valueOf(j));
        list2.add(i2, i2 == 0 ? new ArrayList() : new ArrayList((Collection) list2.get(i2 - 1)));
        return i2;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:142:0x02c9 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzaoh
    public final void zza(byte[] bArr, int i2, int i3, zzaog zzaogVar, zzdu zzduVar) {
        zzaow zzaowVarZza;
        zzaow zzaowVar;
        int i4;
        Layout.Alignment alignment;
        int i5;
        int i6;
        int i7;
        Integer num;
        int i8;
        zzaox zzaoxVar = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        zzey zzeyVar = zzaoxVar.zzd;
        zzeyVar.zzb(bArr, i2 + i3);
        zzeyVar.zzh(i2);
        Charset charsetZzR = zzeyVar.zzR();
        if (charsetZzR == null) {
            charsetZzR = StandardCharsets.UTF_8;
        }
        if (zzaoxVar.zzb) {
            zzaowVarZza = zzaoxVar.zzc;
        } else {
            zzaoxVar.zzb(zzeyVar, charsetZzR);
            zzaowVarZza = null;
        }
        while (true) {
            String strZzN = zzeyVar.zzN(charsetZzR);
            if (strZzN == null) {
                break;
            }
            if (strZzN.startsWith("Format:")) {
                zzaowVarZza = zzaow.zza(strZzN);
            } else {
                if (strZzN.startsWith("Dialogue:")) {
                    if (zzaowVarZza == null) {
                        zzeh.zzc("SsaParser", "Skipping dialogue line before complete format: ".concat(strZzN));
                    } else {
                        zzgvz.zza(strZzN.startsWith("Dialogue:"));
                        String strSubstring = strZzN.substring(9);
                        int i9 = zzaowVarZza.zzf;
                        String[] strArrSplit = strSubstring.split(",", i9);
                        if (strArrSplit.length != i9) {
                            zzeh.zzc("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(strZzN));
                        } else {
                            int i10 = zzaowVarZza.zza;
                            if (i10 != -1) {
                                try {
                                    i4 = Integer.parseInt(strArrSplit[i10].trim());
                                } catch (RuntimeException unused) {
                                    k5c.t(strArrSplit[zzaowVarZza.zza], "Fail to parse layer: ", "SsaParser");
                                    i4 = 0;
                                }
                            } else {
                                i4 = 0;
                            }
                            long jZzc = zzc(strArrSplit[zzaowVarZza.zzb]);
                            if (jZzc == C.TIME_UNSET) {
                                zzeh.zzc("SsaParser", "Skipping invalid timing: ".concat(strZzN));
                            } else {
                                long jZzc2 = zzc(strArrSplit[zzaowVarZza.zzc]);
                                if (jZzc2 == C.TIME_UNSET || jZzc2 <= jZzc) {
                                    zzaowVar = zzaowVarZza;
                                    zzeyVar = zzeyVar;
                                    zzeh.zzc("SsaParser", "Skipping invalid timing: ".concat(strZzN));
                                } else {
                                    Map map = zzaoxVar.zze;
                                    zzapa zzapaVar = (map == null || (i8 = zzaowVarZza.zzd) == -1) ? null : (zzapa) map.get(strArrSplit[i8].trim());
                                    String str = strArrSplit[zzaowVarZza.zze];
                                    zzaoz zzaozVarZza = zzaoz.zza(str);
                                    String strReplace = zzaoz.zzb(str).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f = zzaoxVar.zzf;
                                    float f2 = zzaoxVar.zzg;
                                    SpannableString spannableString = new SpannableString(strReplace);
                                    zzcx zzcxVar = new zzcx();
                                    zzcxVar.zza(spannableString);
                                    zzcxVar.zzq(i4);
                                    if (zzapaVar != null) {
                                        Integer num2 = zzapaVar.zzc;
                                        zzaowVar = zzaowVarZza;
                                        if (num2 != null) {
                                            spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                        }
                                        if (zzapaVar.zzj == 3 && (num = zzapaVar.zzd) != null) {
                                            spannableString.setSpan(new BackgroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                        }
                                        float f3 = zzapaVar.zze;
                                        if (f3 != -3.4028235E38f && f2 != -3.4028235E38f) {
                                            zzcxVar.zzl(f3 / f2, 1);
                                        }
                                        boolean z = zzapaVar.zzf;
                                        if (z && zzapaVar.zzg) {
                                            i6 = 0;
                                            i7 = 33;
                                            spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                        } else {
                                            i6 = 0;
                                            i7 = 33;
                                            if (z) {
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            } else if (zzapaVar.zzg) {
                                                spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                            }
                                        }
                                        if (zzapaVar.zzh) {
                                            spannableString.setSpan(new UnderlineSpan(), i6, spannableString.length(), i7);
                                        }
                                        if (zzapaVar.zzi) {
                                            spannableString.setSpan(new StrikethroughSpan(), i6, spannableString.length(), i7);
                                        }
                                    } else {
                                        zzaowVar = zzaowVarZza;
                                        zzeyVar = zzeyVar;
                                        f = f;
                                    }
                                    int i11 = zzaozVarZza.zza;
                                    if (i11 == -1) {
                                        i11 = zzapaVar != null ? zzapaVar.zzb : -1;
                                    }
                                    switch (i11) {
                                        case 0:
                                        default:
                                            k5c.n(v10.a(i11, 19), i11, "Unknown alignment: ", "SsaParser");
                                        case -1:
                                            alignment = null;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            alignment = Layout.Alignment.ALIGN_NORMAL;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            alignment = Layout.Alignment.ALIGN_CENTER;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                            break;
                                    }
                                    zzcxVar.zzd(alignment);
                                    int i12 = Integer.MIN_VALUE;
                                    switch (i11) {
                                        case 0:
                                        default:
                                            k5c.n(v10.a(i11, 19), i11, "Unknown alignment: ", "SsaParser");
                                        case -1:
                                            i5 = Integer.MIN_VALUE;
                                            break;
                                        case 1:
                                        case 4:
                                        case 7:
                                            i5 = 0;
                                            break;
                                        case 2:
                                        case 5:
                                        case 8:
                                            i5 = 1;
                                            break;
                                        case 3:
                                        case 6:
                                        case 9:
                                            i5 = 2;
                                            break;
                                    }
                                    zzcxVar.zzj(i5);
                                    switch (i11) {
                                        case -1:
                                            break;
                                        case 0:
                                        default:
                                            k5c.n(v10.a(i11, 19), i11, "Unknown alignment: ", "SsaParser");
                                            break;
                                        case 1:
                                        case 2:
                                        case 3:
                                            i12 = 2;
                                            break;
                                        case 4:
                                        case 5:
                                        case 6:
                                            i12 = 1;
                                            break;
                                        case 7:
                                        case 8:
                                        case 9:
                                            i12 = 0;
                                            break;
                                    }
                                    zzcxVar.zzg(i12);
                                    PointF pointF = zzaozVarZza.zzb;
                                    if (pointF == null || f2 == -3.4028235E38f || f == -3.4028235E38f) {
                                        zzcxVar.zzi(zzd(zzcxVar.zzk()));
                                        zzcxVar.zzf(zzd(zzcxVar.zzh()), 0);
                                    } else {
                                        zzcxVar.zzi(pointF.x / f);
                                        zzcxVar.zzf(pointF.y / f2, 0);
                                    }
                                    zzcy zzcyVarZzr = zzcxVar.zzr();
                                    int iZze = zze(jZzc2, arrayList2, arrayList);
                                    for (int iZze2 = zze(jZzc, arrayList2, arrayList); iZze2 < iZze; iZze2++) {
                                        ((List) arrayList.get(iZze2)).add(zzcyVarZzr);
                                    }
                                }
                            }
                        }
                    }
                    zzaowVar = zzaowVarZza;
                    zzeyVar = zzeyVar;
                } else {
                    zzaowVar = zzaowVarZza;
                    zzeyVar = zzeyVar;
                }
                zzaoxVar = this;
                charsetZzR = charsetZzR;
                zzaowVarZza = zzaowVar;
                zzeyVar = zzeyVar;
            }
        }
        int i13 = 0;
        while (i13 < arrayList.size()) {
            List list = (List) arrayList.get(i13);
            if (list.isEmpty()) {
                if (i13 == 0) {
                    i13 = 0;
                    if (i13 != arrayList.size() - 1) {
                        g0.e();
                        return;
                    } else {
                        long jLongValue = ((Long) arrayList2.get(i13)).longValue();
                        zzduVar.zza(new zzanz(list, jLongValue, ((Long) arrayList2.get(i13 + 1)).longValue() - jLongValue));
                    }
                }
            } else if (i13 != arrayList.size() - 1) {
                g0.e();
                return;
            } else {
                long jLongValue2 = ((Long) arrayList2.get(i13)).longValue();
                zzduVar.zza(new zzanz(list, jLongValue2, ((Long) arrayList2.get(i13 + 1)).longValue() - jLongValue2));
            }
            i13++;
        }
    }

    public zzaox() {
        this(null);
    }
}
