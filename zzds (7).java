package com.google.android.gms.internal.ads;

import android.graphics.Color;
import android.text.TextUtils;
import com.crazymaple.im.config.CmImConfig;
import com.tapjoy.TJAdUnitConstants;
import defpackage.gx8;
import defpackage.k5c;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzds {
    private static final Pattern zza = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    private static final Pattern zzb = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    private static final Pattern zzc = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");
    private static final Map zzd;

    static {
        HashMap map = new HashMap();
        zzd = map;
        k5c.p(-984833, map, "aliceblue", -332841, "antiquewhite");
        map.put("aqua", -16711681);
        map.put("aquamarine", -8388652);
        k5c.p(-983041, map, "azure", -657956, "beige");
        k5c.p(-6972, map, "bisque", -16777216, "black");
        k5c.p(-5171, map, "blanchedalmond", -16776961, "blue");
        k5c.p(-7722014, map, "blueviolet", -5952982, "brown");
        k5c.p(-2180985, map, "burlywood", -10510688, "cadetblue");
        k5c.p(-8388864, map, "chartreuse", -2987746, "chocolate");
        k5c.p(-32944, map, "coral", -10185235, "cornflowerblue");
        k5c.p(-1828, map, "cornsilk", -2354116, "crimson");
        map.put("cyan", -16711681);
        map.put("darkblue", -16777077);
        k5c.p(-16741493, map, "darkcyan", -4684277, "darkgoldenrod");
        map.put("darkgray", -5658199);
        map.put("darkgreen", -16751616);
        map.put("darkgrey", -5658199);
        map.put("darkkhaki", -4343957);
        k5c.p(-7667573, map, "darkmagenta", -11179217, "darkolivegreen");
        k5c.p(-29696, map, "darkorange", -6737204, "darkorchid");
        k5c.p(-7667712, map, "darkred", -1468806, "darksalmon");
        k5c.p(-7357297, map, "darkseagreen", -12042869, "darkslateblue");
        map.put("darkslategray", -13676721);
        map.put("darkslategrey", -13676721);
        map.put("darkturquoise", -16724271);
        map.put("darkviolet", -7077677);
        k5c.p(-60269, map, "deeppink", -16728065, "deepskyblue");
        map.put("dimgray", -9868951);
        map.put("dimgrey", -9868951);
        map.put("dodgerblue", -14774017);
        map.put("firebrick", -5103070);
        k5c.p(-1296, map, "floralwhite", -14513374, "forestgreen");
        map.put("fuchsia", -65281);
        map.put("gainsboro", -2302756);
        k5c.p(-460545, map, "ghostwhite", -10496, "gold");
        map.put("goldenrod", -2448096);
        map.put(CmImConfig.ENV_GRAY, -8355712);
        k5c.p(-16744448, map, "green", -5374161, "greenyellow");
        map.put("grey", -8355712);
        map.put("honeydew", -983056);
        k5c.p(-38476, map, "hotpink", -3318692, "indianred");
        k5c.p(-11861886, map, "indigo", -16, "ivory");
        k5c.p(-989556, map, "khaki", -1644806, "lavender");
        k5c.p(-3851, map, "lavenderblush", -8586240, "lawngreen");
        k5c.p(-1331, map, "lemonchiffon", -5383962, "lightblue");
        k5c.p(-1015680, map, "lightcoral", -2031617, "lightcyan");
        map.put("lightgoldenrodyellow", -329006);
        map.put("lightgray", -2894893);
        map.put("lightgreen", -7278960);
        map.put("lightgrey", -2894893);
        k5c.p(-18751, map, "lightpink", -24454, "lightsalmon");
        k5c.p(-14634326, map, "lightseagreen", -7876870, "lightskyblue");
        map.put("lightslategray", -8943463);
        map.put("lightslategrey", -8943463);
        map.put("lightsteelblue", -5192482);
        map.put("lightyellow", -32);
        k5c.p(-16711936, map, "lime", -13447886, "limegreen");
        map.put("linen", -331546);
        map.put("magenta", -65281);
        k5c.p(-8388608, map, "maroon", -10039894, "mediumaquamarine");
        k5c.p(-16777011, map, "mediumblue", -4565549, "mediumorchid");
        k5c.p(-7114533, map, "mediumpurple", -12799119, "mediumseagreen");
        k5c.p(-8689426, map, "mediumslateblue", -16713062, "mediumspringgreen");
        k5c.p(-12004916, map, "mediumturquoise", -3730043, "mediumvioletred");
        k5c.p(-15132304, map, "midnightblue", -655366, "mintcream");
        k5c.p(-6943, map, "mistyrose", -6987, "moccasin");
        k5c.p(-8531, map, "navajowhite", -16777088, "navy");
        k5c.p(-133658, map, "oldlace", -8355840, "olive");
        k5c.p(-9728477, map, "olivedrab", -23296, "orange");
        k5c.p(-47872, map, "orangered", -2461482, "orchid");
        k5c.p(-1120086, map, "palegoldenrod", -6751336, "palegreen");
        k5c.p(-5247250, map, "paleturquoise", -2396013, "palevioletred");
        k5c.p(-4139, map, "papayawhip", -9543, "peachpuff");
        k5c.p(-3308225, map, "peru", -16181, "pink");
        k5c.p(-2252579, map, "plum", -5185306, "powderblue");
        k5c.p(-8388480, map, "purple", -10079335, "rebeccapurple");
        k5c.p(-65536, map, "red", -4419697, "rosybrown");
        k5c.p(-12490271, map, "royalblue", -7650029, "saddlebrown");
        k5c.p(-360334, map, "salmon", -744352, "sandybrown");
        k5c.p(-13726889, map, "seagreen", -2578, "seashell");
        k5c.p(-6270419, map, "sienna", -4144960, "silver");
        k5c.p(-7876885, map, "skyblue", -9807155, "slateblue");
        map.put("slategray", -9404272);
        map.put("slategrey", -9404272);
        map.put("snow", -1286);
        map.put("springgreen", -16711809);
        k5c.p(-12156236, map, "steelblue", -2968436, "tan");
        k5c.p(-16744320, map, "teal", -2572328, "thistle");
        k5c.p(-40121, map, "tomato", 0, TJAdUnitConstants.String.TRANSPARENT);
        k5c.p(-12525360, map, "turquoise", -1146130, "violet");
        k5c.p(-663885, map, "wheat", -1, "white");
        k5c.p(-657931, map, "whitesmoke", -256, "yellow");
        map.put("yellowgreen", -6632142);
    }

    public static int zza(String str) {
        return zzc(str, false);
    }

    public static int zzb(String str) {
        return zzc(str, true);
    }

    private static int zzc(String str, boolean z) {
        int i2;
        zzgvz.zza(!TextUtils.isEmpty(str));
        String strReplace = str.replace(" ", "");
        if (strReplace.charAt(0) == '#') {
            int i3 = (int) Long.parseLong(strReplace.substring(1), 16);
            if (strReplace.length() == 7) {
                return (-16777216) | i3;
            }
            if (strReplace.length() == 9) {
                return ((i3 & 255) << 24) | (i3 >>> 8);
            }
            gx8.c();
            return 0;
        }
        if (strReplace.startsWith("rgba")) {
            Matcher matcher = (z ? zzc : zzb).matcher(strReplace);
            if (matcher.matches()) {
                if (z) {
                    String strGroup = matcher.group(4);
                    strGroup.getClass();
                    i2 = (int) (Float.parseFloat(strGroup) * 255.0f);
                } else {
                    String strGroup2 = matcher.group(4);
                    strGroup2.getClass();
                    i2 = Integer.parseInt(strGroup2, 10);
                }
                String strGroup3 = matcher.group(1);
                strGroup3.getClass();
                int i4 = Integer.parseInt(strGroup3, 10);
                String strGroup4 = matcher.group(2);
                strGroup4.getClass();
                int i5 = Integer.parseInt(strGroup4, 10);
                String strGroup5 = matcher.group(3);
                strGroup5.getClass();
                return Color.argb(i2, i4, i5, Integer.parseInt(strGroup5, 10));
            }
        } else if (strReplace.startsWith("rgb")) {
            Matcher matcher2 = zza.matcher(strReplace);
            if (matcher2.matches()) {
                String strGroup6 = matcher2.group(1);
                strGroup6.getClass();
                int i6 = Integer.parseInt(strGroup6, 10);
                String strGroup7 = matcher2.group(2);
                strGroup7.getClass();
                int i7 = Integer.parseInt(strGroup7, 10);
                String strGroup8 = matcher2.group(3);
                strGroup8.getClass();
                return Color.rgb(i6, i7, Integer.parseInt(strGroup8, 10));
            }
        } else {
            Integer num = (Integer) zzd.get(zzgvh.zza(strReplace));
            if (num != null) {
                return num.intValue();
            }
        }
        gx8.c();
        return 0;
    }
}
