package com.google.android.gms.internal.ads;

import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import androidx.annotation.Nullable;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.dv9;
import defpackage.k5c;
import defpackage.lhc;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzapy {
    public static final Pattern zza = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)((?:.|\\f)*+)?$");
    private static final Pattern zzb = Pattern.compile("(\\S+?):(\\S+)");
    private static final Map zzc;
    private static final Map zzd;

    static {
        HashMap map = new HashMap();
        dv9.q(255, 255, 255, map, "white");
        dv9.q(0, 255, 0, map, "lime");
        dv9.q(0, 255, 255, map, "cyan");
        dv9.q(255, 0, 0, map, "red");
        dv9.q(255, 255, 0, map, "yellow");
        dv9.q(255, 0, 255, map, "magenta");
        dv9.q(0, 0, 255, map, "blue");
        dv9.q(0, 0, 0, map, "black");
        zzc = Collections.unmodifiableMap(map);
        HashMap map2 = new HashMap();
        dv9.q(255, 255, 255, map2, "bg_white");
        dv9.q(0, 255, 0, map2, "bg_lime");
        dv9.q(0, 255, 255, map2, "bg_cyan");
        dv9.q(255, 0, 0, map2, "bg_red");
        dv9.q(255, 255, 0, map2, "bg_yellow");
        dv9.q(255, 0, 255, map2, "bg_magenta");
        dv9.q(0, 0, 255, map2, "bg_blue");
        dv9.q(0, 0, 0, map2, "bg_black");
        zzd = Collections.unmodifiableMap(map2);
    }

    @Nullable
    public static zzaps zza(zzey zzeyVar, List list) {
        Charset charset = StandardCharsets.UTF_8;
        String strZzN = zzeyVar.zzN(charset);
        if (strZzN != null) {
            Pattern pattern = zza;
            Matcher matcher = pattern.matcher(strZzN);
            if (matcher.matches()) {
                return zzd(null, matcher, zzeyVar, list);
            }
            String strZzN2 = zzeyVar.zzN(charset);
            if (strZzN2 != null) {
                Matcher matcher2 = pattern.matcher(strZzN2);
                if (matcher2.matches()) {
                    return zzd(strZzN.trim(), matcher2, zzeyVar, list);
                }
            }
        }
        return null;
    }

    public static zzcx zzb(String str) {
        zzapx zzapxVar = new zzapx();
        zze(str, zzapxVar);
        return zzapxVar.zza();
    }

    /* JADX WARN: Code duplicated, block: B:117:0x01b8  */
    public static SpannedString zzc(@Nullable String str, String str2, List list) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < str2.length()) {
            int length = i2 + 1;
            char cCharAt = str2.charAt(i2);
            if (cCharAt == '&') {
                int iIndexOf = str2.indexOf(59, length);
                int iIndexOf2 = str2.indexOf(32, length);
                if (iIndexOf == -1) {
                    iIndexOf = iIndexOf2;
                } else if (iIndexOf2 != -1) {
                    iIndexOf = Math.min(iIndexOf, iIndexOf2);
                }
                if (iIndexOf != -1) {
                    String strSubstring = str2.substring(length, iIndexOf);
                    int iHashCode = strSubstring.hashCode();
                    if (iHashCode != 3309) {
                        if (iHashCode != 3464) {
                            if (iHashCode != 96708) {
                                if (iHashCode == 3374865 && strSubstring.equals("nbsp")) {
                                    spannableStringBuilder.append(' ');
                                } else {
                                    StringBuilder sb = new StringBuilder(strSubstring.length() + 33);
                                    sb.append("ignoring unsupported entity: '&");
                                    sb.append(strSubstring);
                                    sb.append(";'");
                                    zzeh.zzc("WebvttCueParser", sb.toString());
                                }
                            } else if (strSubstring.equals("amp")) {
                                spannableStringBuilder.append('&');
                            } else {
                                StringBuilder sb2 = new StringBuilder(strSubstring.length() + 33);
                                sb2.append("ignoring unsupported entity: '&");
                                sb2.append(strSubstring);
                                sb2.append(";'");
                                zzeh.zzc("WebvttCueParser", sb2.toString());
                            }
                        } else if (strSubstring.equals("lt")) {
                            spannableStringBuilder.append('<');
                        } else {
                            StringBuilder sb3 = new StringBuilder(strSubstring.length() + 33);
                            sb3.append("ignoring unsupported entity: '&");
                            sb3.append(strSubstring);
                            sb3.append(";'");
                            zzeh.zzc("WebvttCueParser", sb3.toString());
                        }
                    } else if (strSubstring.equals("gt")) {
                        spannableStringBuilder.append('>');
                    } else {
                        StringBuilder sb4 = new StringBuilder(strSubstring.length() + 33);
                        sb4.append("ignoring unsupported entity: '&");
                        sb4.append(strSubstring);
                        sb4.append(";'");
                        zzeh.zzc("WebvttCueParser", sb4.toString());
                    }
                    if (iIndexOf == iIndexOf2) {
                        spannableStringBuilder.append((CharSequence) " ");
                    }
                    i2 = iIndexOf + 1;
                } else {
                    spannableStringBuilder.append(cCharAt);
                }
            } else if (cCharAt != '<') {
                spannableStringBuilder.append(cCharAt);
            } else if (length < str2.length()) {
                char cCharAt2 = str2.charAt(length);
                int iIndexOf3 = str2.indexOf(62, length);
                length = iIndexOf3 == -1 ? str2.length() : iIndexOf3 + 1;
                int i3 = length - 2;
                boolean z = str2.charAt(i3) == '/';
                int i4 = i2 + (cCharAt2 == '/' ? 2 : 1);
                if (!z) {
                    i3 = length - 1;
                }
                String strSubstring2 = str2.substring(i4, i3);
                if (!strSubstring2.trim().isEmpty()) {
                    String strTrim = strSubstring2.trim();
                    zzgvz.zza(true ^ strTrim.isEmpty());
                    String str3 = zzfq.zza;
                    String str4 = strTrim.split("[ \\.]", 2)[0];
                    int iHashCode2 = str4.hashCode();
                    if (iHashCode2 == 98 ? str4.equals("b") : !(iHashCode2 == 99 ? !str4.equals("c") : iHashCode2 == 105 ? !str4.equals("i") : iHashCode2 == 3650 ? !str4.equals("rt") : iHashCode2 == 3314158 ? !str4.equals(Keys.WebAuth.QUERY_LANGUAGE) : iHashCode2 == 3511770 ? !str4.equals("ruby") : iHashCode2 == 117 ? !str4.equals("u") : iHashCode2 != 118 || !str4.equals("v"))) {
                        if (cCharAt2 == '/') {
                            while (!arrayDeque.isEmpty()) {
                                zzapv zzapvVar = (zzapv) arrayDeque.pop();
                                zzf(str, zzapvVar, arrayList, spannableStringBuilder, list);
                                if (arrayDeque.isEmpty()) {
                                    arrayList.clear();
                                } else {
                                    arrayList.add(new zzapu(zzapvVar, spannableStringBuilder.length(), null));
                                }
                                if (zzapvVar.zza.equals(str4)) {
                                    break;
                                }
                            }
                        } else if (!z) {
                            arrayDeque.push(zzapv.zza(strSubstring2, spannableStringBuilder.length()));
                        }
                    }
                }
            }
            i2 = length;
        }
        while (!arrayDeque.isEmpty()) {
            zzf(str, (zzapv) arrayDeque.pop(), arrayList, spannableStringBuilder, list);
        }
        zzf(str, zzapv.zzb(), Collections.EMPTY_LIST, spannableStringBuilder, list);
        return SpannedString.valueOf(spannableStringBuilder);
    }

    @Nullable
    private static zzaps zzd(@Nullable String str, Matcher matcher, zzey zzeyVar, List list) {
        zzapx zzapxVar = new zzapx();
        try {
            String strGroup = matcher.group(1);
            if (strGroup == null) {
                throw null;
            }
            zzapxVar.zza = zzaqa.zza(strGroup);
            String strGroup2 = matcher.group(2);
            if (strGroup2 == null) {
                throw null;
            }
            zzapxVar.zzb = zzaqa.zza(strGroup2);
            String strGroup3 = matcher.group(3);
            strGroup3.getClass();
            zze(strGroup3, zzapxVar);
            StringBuilder sb = new StringBuilder();
            String strZzN = zzeyVar.zzN(StandardCharsets.UTF_8);
            while (!TextUtils.isEmpty(strZzN)) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(strZzN.trim());
                strZzN = zzeyVar.zzN(StandardCharsets.UTF_8);
            }
            zzapxVar.zzc = zzc(str, sb.toString(), list);
            return new zzaps(zzapxVar.zza().zzr(), zzapxVar.zza, zzapxVar.zzb);
        } catch (IllegalArgumentException unused) {
            zzeh.zzc("WebvttCueParser", "Skipping cue with bad header: ".concat(String.valueOf(matcher.group())));
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0081 A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00cf A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0132  */
    /* JADX WARN: Code duplicated, block: B:75:0x013a  */
    /* JADX WARN: Code duplicated, block: B:78:0x0144  */
    /* JADX WARN: Code duplicated, block: B:79:0x0146 A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x018e  */
    /* JADX WARN: Code duplicated, block: B:99:0x0190 A[Catch: NumberFormatException -> 0x01bd, TRY_ENTER, TryCatch #0 {NumberFormatException -> 0x01bd, blocks: (B:6:0x0026, B:9:0x003c, B:11:0x0044, B:33:0x0089, B:32:0x0081, B:34:0x008c, B:36:0x0094, B:38:0x009c, B:39:0x00a4, B:41:0x00ac, B:54:0x00d8, B:53:0x00cf, B:55:0x00dc, B:56:0x0101, B:58:0x0107, B:80:0x014f, B:79:0x0146, B:81:0x0155, B:82:0x015d, B:84:0x0163, B:100:0x0199, B:99:0x0190, B:101:0x019f, B:103:0x01a7, B:104:0x01b1), top: B:108:0x0026 }] */
    private static void zze(String str, zzapx zzapxVar) {
        int i2;
        int i3;
        int i4;
        int i5;
        Matcher matcher = zzb.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            strGroup.getClass();
            String strGroup2 = matcher.group(2);
            strGroup2.getClass();
            try {
                if ("line".equals(strGroup)) {
                    int iIndexOf = strGroup2.indexOf(44);
                    if (iIndexOf != -1) {
                        String strSubstring = strGroup2.substring(iIndexOf + 1);
                        switch (strSubstring) {
                            case "center":
                            case "middle":
                                i5 = 1;
                                break;
                            case "end":
                                i5 = 2;
                                break;
                            case "start":
                                i5 = 0;
                                break;
                            default:
                                zzeh.zzc("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring));
                                i5 = Integer.MIN_VALUE;
                                break;
                        }
                        zzapxVar.zzg = i5;
                        strGroup2 = strGroup2.substring(0, iIndexOf);
                    }
                    if (strGroup2.endsWith("%")) {
                        zzapxVar.zze = zzaqa.zzb(strGroup2);
                        zzapxVar.zzf = 0;
                    } else {
                        zzapxVar.zze = Integer.parseInt(strGroup2);
                        zzapxVar.zzf = 1;
                    }
                } else if ("align".equals(strGroup)) {
                    switch (strGroup2) {
                        case "center":
                        case "middle":
                            if (!strGroup2.equals(TtmlNode.CENTER)) {
                                zzeh.zzc("WebvttCueParser", "Invalid alignment value: ".concat(strGroup2));
                            }
                            i2 = 2;
                            break;
                        case "end":
                            i2 = 3;
                            break;
                        case "left":
                            i2 = 4;
                            break;
                        case "right":
                            i2 = 5;
                            break;
                        case "start":
                            i2 = 1;
                            break;
                        default:
                            zzeh.zzc("WebvttCueParser", "Invalid alignment value: ".concat(strGroup2));
                    }
                    zzapxVar.zzd = i2;
                } else if (RequestParameters.POSITION.equals(strGroup)) {
                    int iIndexOf2 = strGroup2.indexOf(44);
                    if (iIndexOf2 != -1) {
                        String strSubstring2 = strGroup2.substring(iIndexOf2 + 1);
                        switch (strSubstring2) {
                            case "line-left":
                                i4 = 0;
                                break;
                            case "center":
                                i4 = 1;
                                break;
                            case "line-right":
                                i4 = 2;
                                break;
                            case "middle":
                                i4 = 1;
                                break;
                            case "end":
                                i4 = 2;
                                break;
                            case "start":
                                i4 = 0;
                                break;
                            default:
                                zzeh.zzc("WebvttCueParser", "Invalid anchor value: ".concat(strSubstring2));
                                i4 = Integer.MIN_VALUE;
                                break;
                        }
                        zzapxVar.zzi = i4;
                        strGroup2 = strGroup2.substring(0, iIndexOf2);
                    }
                    zzapxVar.zzh = zzaqa.zzb(strGroup2);
                } else if (TJAdUnitConstants.String.SIZE.equals(strGroup)) {
                    zzapxVar.zzj = zzaqa.zzb(strGroup2);
                } else if ("vertical".equals(strGroup)) {
                    int iHashCode = strGroup2.hashCode();
                    if (iHashCode != 3462) {
                        if (iHashCode == 3642 && strGroup2.equals("rl")) {
                            i3 = 1;
                        } else {
                            zzeh.zzc("WebvttCueParser", "Invalid 'vertical' value: ".concat(strGroup2));
                            i3 = Integer.MIN_VALUE;
                        }
                    } else if (strGroup2.equals("lr")) {
                        i3 = 2;
                    } else {
                        zzeh.zzc("WebvttCueParser", "Invalid 'vertical' value: ".concat(strGroup2));
                        i3 = Integer.MIN_VALUE;
                    }
                    zzapxVar.zzk = i3;
                } else {
                    StringBuilder sb = new StringBuilder(strGroup.length() + 21 + strGroup2.length());
                    sb.append("Unknown cue setting ");
                    sb.append(strGroup);
                    sb.append(":");
                    sb.append(strGroup2);
                    zzeh.zzc("WebvttCueParser", sb.toString());
                }
            } catch (NumberFormatException unused) {
                zzeh.zzc("WebvttCueParser", "Skipping bad cue setting: ".concat(String.valueOf(matcher.group())));
            }
        }
    }

    private static void zzf(@Nullable String str, zzapv zzapvVar, List list, SpannableStringBuilder spannableStringBuilder, List list2) {
        int i2 = zzapvVar.zzb;
        int length = spannableStringBuilder.length();
        String str2 = zzapvVar.zza;
        int iHashCode = str2.hashCode();
        int i3 = -1;
        if (iHashCode != 0) {
            if (iHashCode != 105) {
                if (iHashCode != 3314158) {
                    if (iHashCode == 3511770) {
                        if (!str2.equals("ruby")) {
                            return;
                        }
                        int iZzg = zzg(list2, str, zzapvVar);
                        ArrayList arrayList = new ArrayList(list.size());
                        arrayList.addAll(list);
                        Collections.sort(arrayList, zzapu.zza);
                        int i4 = i2;
                        int i5 = 0;
                        int length2 = 0;
                        while (i5 < arrayList.size()) {
                            if ("rt".equals(((zzapu) arrayList.get(i5)).zzc().zza)) {
                                zzapu zzapuVar = (zzapu) arrayList.get(i5);
                                int iZzg2 = zzg(list2, str, zzapuVar.zzc());
                                if (iZzg2 == i3) {
                                    iZzg2 = iZzg != i3 ? iZzg : 1;
                                }
                                int i6 = zzapuVar.zzc().zzb - length2;
                                int iZzd = zzapuVar.zzd() - length2;
                                CharSequence charSequenceSubSequence = spannableStringBuilder.subSequence(i6, iZzd);
                                spannableStringBuilder.delete(i6, iZzd);
                                spannableStringBuilder.setSpan(new zzdd(charSequenceSubSequence.toString(), iZzg2), i4, i6, 33);
                                length2 += charSequenceSubSequence.length();
                                i4 = i6;
                            }
                            i5++;
                            i3 = -1;
                        }
                    } else if (iHashCode != 98) {
                        if (iHashCode == 99) {
                            if (!str2.equals("c")) {
                                return;
                            }
                            for (String str3 : zzapvVar.zzd) {
                                Map map = zzc;
                                if (map.containsKey(str3)) {
                                    spannableStringBuilder.setSpan(new ForegroundColorSpan(((Integer) map.get(str3)).intValue()), i2, length, 33);
                                } else {
                                    Map map2 = zzd;
                                    if (map2.containsKey(str3)) {
                                        spannableStringBuilder.setSpan(new BackgroundColorSpan(((Integer) map2.get(str3)).intValue()), i2, length, 33);
                                    }
                                }
                            }
                        } else if (iHashCode != 117) {
                            if (iHashCode != 118 || !str2.equals("v")) {
                                return;
                            } else {
                                spannableStringBuilder.setSpan(new zzdg(zzapvVar.zzc), i2, length, 33);
                            }
                        } else if (!str2.equals("u")) {
                            return;
                        } else {
                            lhc.b(spannableStringBuilder, i2, length, 33);
                        }
                    } else if (!str2.equals("b")) {
                        return;
                    } else {
                        k5c.o(1, spannableStringBuilder, i2, length, 33);
                    }
                } else if (!str2.equals(Keys.WebAuth.QUERY_LANGUAGE)) {
                    return;
                }
            } else if (!str2.equals("i")) {
                return;
            } else {
                k5c.o(2, spannableStringBuilder, i2, length, 33);
            }
        } else if (!str2.equals("")) {
            return;
        }
        List listZzh = zzh(list2, str, zzapvVar);
        for (int i7 = 0; i7 < listZzh.size(); i7++) {
            zzapr zzaprVar = ((zzapw) listZzh.get(i7)).zzb;
            if (zzaprVar != null) {
                if (zzaprVar.zzf() != -1) {
                    zzde.zza(spannableStringBuilder, new StyleSpan(zzaprVar.zzf()), i2, length, 33);
                }
                if (zzaprVar.zzg()) {
                    lhc.b(spannableStringBuilder, i2, length, 33);
                }
                if (zzaprVar.zzo()) {
                    zzde.zza(spannableStringBuilder, new ForegroundColorSpan(zzaprVar.zzm()), i2, length, 33);
                }
                if (zzaprVar.zzr()) {
                    zzde.zza(spannableStringBuilder, new BackgroundColorSpan(zzaprVar.zzp()), i2, length, 33);
                }
                if (zzaprVar.zzk() != null) {
                    zzde.zza(spannableStringBuilder, new TypefaceSpan(zzaprVar.zzk()), i2, length, 33);
                }
                int iZzu = zzaprVar.zzu();
                if (iZzu == 1) {
                    zzde.zza(spannableStringBuilder, new AbsoluteSizeSpan((int) zzaprVar.zzv(), true), i2, length, 33);
                } else if (iZzu == 2) {
                    zzde.zza(spannableStringBuilder, new RelativeSizeSpan(zzaprVar.zzv()), i2, length, 33);
                } else if (iZzu == 3) {
                    zzde.zza(spannableStringBuilder, new RelativeSizeSpan(zzaprVar.zzv() / 100.0f), i2, length, 33);
                }
                if (zzaprVar.zzz()) {
                    spannableStringBuilder.setSpan(new zzdc(), i2, length, 33);
                }
            }
        }
    }

    private static int zzg(List list, @Nullable String str, zzapv zzapvVar) {
        List listZzh = zzh(list, str, zzapvVar);
        for (int i2 = 0; i2 < listZzh.size(); i2++) {
            zzapr zzaprVar = ((zzapw) listZzh.get(i2)).zzb;
            if (zzaprVar.zzx() != -1) {
                return zzaprVar.zzx();
            }
        }
        return -1;
    }

    private static List zzh(List list, @Nullable String str, zzapv zzapvVar) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            zzapr zzaprVar = (zzapr) list.get(i2);
            int iZze = zzaprVar.zze(str, zzapvVar.zza, zzapvVar.zzd, zzapvVar.zzc);
            if (iZze > 0) {
                arrayList.add(new zzapw(iZze, zzaprVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }
}
