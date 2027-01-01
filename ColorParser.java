package com.mbridge.msdk.playercommon.exoplayer2.util;

import android.text.TextUtils;
import com.crazymaple.im.config.CmImConfig;
import com.tapjoy.TJAdUnitConstants;
import defpackage.do3;
import defpackage.gx8;
import defpackage.k5c;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ColorParser {
    private static final Map<String, Integer> COLOR_MAP;
    private static final String RGB = "rgb";
    private static final String RGBA = "rgba";
    private static final Pattern RGB_PATTERN = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    private static final Pattern RGBA_PATTERN_INT_ALPHA = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
    private static final Pattern RGBA_PATTERN_FLOAT_ALPHA = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");

    static {
        HashMap map = new HashMap();
        COLOR_MAP = map;
        k5c.z(-984833, map, "aliceblue", -332841, "antiquewhite");
        do3.s(map, "aqua", -16711681, -8388652, "aquamarine");
        k5c.z(-983041, map, "azure", -657956, "beige");
        k5c.z(-6972, map, "bisque", -16777216, "black");
        k5c.z(-5171, map, "blanchedalmond", -16776961, "blue");
        k5c.z(-7722014, map, "blueviolet", -5952982, "brown");
        k5c.z(-2180985, map, "burlywood", -10510688, "cadetblue");
        k5c.z(-8388864, map, "chartreuse", -2987746, "chocolate");
        k5c.z(-32944, map, "coral", -10185235, "cornflowerblue");
        k5c.z(-1828, map, "cornsilk", -2354116, "crimson");
        do3.s(map, "cyan", -16711681, -16777077, "darkblue");
        k5c.z(-16741493, map, "darkcyan", -4684277, "darkgoldenrod");
        do3.s(map, "darkgray", -5658199, -16751616, "darkgreen");
        do3.s(map, "darkgrey", -5658199, -4343957, "darkkhaki");
        k5c.z(-7667573, map, "darkmagenta", -11179217, "darkolivegreen");
        k5c.z(-29696, map, "darkorange", -6737204, "darkorchid");
        k5c.z(-7667712, map, "darkred", -1468806, "darksalmon");
        k5c.z(-7357297, map, "darkseagreen", -12042869, "darkslateblue");
        map.put("darkslategray", -13676721);
        map.put("darkslategrey", -13676721);
        do3.s(map, "darkturquoise", -16724271, -7077677, "darkviolet");
        k5c.z(-60269, map, "deeppink", -16728065, "deepskyblue");
        map.put("dimgray", -9868951);
        map.put("dimgrey", -9868951);
        do3.s(map, "dodgerblue", -14774017, -5103070, "firebrick");
        k5c.z(-1296, map, "floralwhite", -14513374, "forestgreen");
        do3.s(map, "fuchsia", -65281, -2302756, "gainsboro");
        k5c.z(-460545, map, "ghostwhite", -10496, "gold");
        map.put("goldenrod", -2448096);
        map.put(CmImConfig.ENV_GRAY, -8355712);
        k5c.z(-16744448, map, "green", -5374161, "greenyellow");
        do3.s(map, "grey", -8355712, -983056, "honeydew");
        k5c.z(-38476, map, "hotpink", -3318692, "indianred");
        k5c.z(-11861886, map, "indigo", -16, "ivory");
        k5c.z(-989556, map, "khaki", -1644806, "lavender");
        k5c.z(-3851, map, "lavenderblush", -8586240, "lawngreen");
        k5c.z(-1331, map, "lemonchiffon", -5383962, "lightblue");
        k5c.z(-1015680, map, "lightcoral", -2031617, "lightcyan");
        map.put("lightgoldenrodyellow", -329006);
        map.put("lightgray", -2894893);
        map.put("lightgreen", -7278960);
        map.put("lightgrey", -2894893);
        k5c.z(-18751, map, "lightpink", -24454, "lightsalmon");
        k5c.z(-14634326, map, "lightseagreen", -7876870, "lightskyblue");
        map.put("lightslategray", -8943463);
        map.put("lightslategrey", -8943463);
        do3.s(map, "lightsteelblue", -5192482, -32, "lightyellow");
        k5c.z(-16711936, map, "lime", -13447886, "limegreen");
        map.put("linen", -331546);
        map.put("magenta", -65281);
        k5c.z(-8388608, map, "maroon", -10039894, "mediumaquamarine");
        k5c.z(-16777011, map, "mediumblue", -4565549, "mediumorchid");
        k5c.z(-7114533, map, "mediumpurple", -12799119, "mediumseagreen");
        k5c.z(-8689426, map, "mediumslateblue", -16713062, "mediumspringgreen");
        k5c.z(-12004916, map, "mediumturquoise", -3730043, "mediumvioletred");
        k5c.z(-15132304, map, "midnightblue", -655366, "mintcream");
        k5c.z(-6943, map, "mistyrose", -6987, "moccasin");
        k5c.z(-8531, map, "navajowhite", -16777088, "navy");
        k5c.z(-133658, map, "oldlace", -8355840, "olive");
        k5c.z(-9728477, map, "olivedrab", -23296, "orange");
        k5c.z(-47872, map, "orangered", -2461482, "orchid");
        k5c.z(-1120086, map, "palegoldenrod", -6751336, "palegreen");
        k5c.z(-5247250, map, "paleturquoise", -2396013, "palevioletred");
        k5c.z(-4139, map, "papayawhip", -9543, "peachpuff");
        k5c.z(-3308225, map, "peru", -16181, "pink");
        k5c.z(-2252579, map, "plum", -5185306, "powderblue");
        k5c.z(-8388480, map, "purple", -10079335, "rebeccapurple");
        k5c.z(-65536, map, "red", -4419697, "rosybrown");
        k5c.z(-12490271, map, "royalblue", -7650029, "saddlebrown");
        k5c.z(-360334, map, "salmon", -744352, "sandybrown");
        k5c.z(-13726889, map, "seagreen", -2578, "seashell");
        k5c.z(-6270419, map, "sienna", -4144960, "silver");
        k5c.z(-7876885, map, "skyblue", -9807155, "slateblue");
        map.put("slategray", -9404272);
        map.put("slategrey", -9404272);
        do3.s(map, "snow", -1286, -16711809, "springgreen");
        k5c.z(-12156236, map, "steelblue", -2968436, "tan");
        k5c.z(-16744320, map, "teal", -2572328, "thistle");
        k5c.z(-40121, map, "tomato", 0, TJAdUnitConstants.String.TRANSPARENT);
        k5c.z(-12525360, map, "turquoise", -1146130, "violet");
        k5c.z(-663885, map, "wheat", -1, "white");
        k5c.z(-657931, map, "whitesmoke", -256, "yellow");
        map.put("yellowgreen", -6632142);
    }

    private ColorParser() {
    }

    private static int argb(int i2, int i3, int i4, int i5) {
        return (i2 << 24) | (i3 << 16) | (i4 << 8) | i5;
    }

    private static int parseColorInternal(String str, boolean z) {
        Assertions.checkArgument(!TextUtils.isEmpty(str));
        String strReplace = str.replace(" ", "");
        if (strReplace.charAt(0) == '#') {
            int i2 = (int) Long.parseLong(strReplace.substring(1), 16);
            if (strReplace.length() == 7) {
                return (-16777216) | i2;
            }
            if (strReplace.length() == 9) {
                return ((i2 & 255) << 24) | (i2 >>> 8);
            }
            gx8.c();
            return 0;
        }
        if (strReplace.startsWith(RGBA)) {
            Matcher matcher = (z ? RGBA_PATTERN_FLOAT_ALPHA : RGBA_PATTERN_INT_ALPHA).matcher(strReplace);
            if (matcher.matches()) {
                return argb(z ? (int) (Float.parseFloat(matcher.group(4)) * 255.0f) : Integer.parseInt(matcher.group(4), 10), Integer.parseInt(matcher.group(1), 10), Integer.parseInt(matcher.group(2), 10), Integer.parseInt(matcher.group(3), 10));
            }
        } else if (strReplace.startsWith(RGB)) {
            Matcher matcher2 = RGB_PATTERN.matcher(strReplace);
            if (matcher2.matches()) {
                return rgb(Integer.parseInt(matcher2.group(1), 10), Integer.parseInt(matcher2.group(2), 10), Integer.parseInt(matcher2.group(3), 10));
            }
        } else {
            Integer num = COLOR_MAP.get(Util.toLowerInvariant(strReplace));
            if (num != null) {
                return num.intValue();
            }
        }
        gx8.c();
        return 0;
    }

    public static int parseCssColor(String str) {
        return parseColorInternal(str, true);
    }

    public static int parseTtmlColor(String str) {
        return parseColorInternal(str, false);
    }

    private static int rgb(int i2, int i3, int i4) {
        return argb(255, i2, i3, i4);
    }
}
