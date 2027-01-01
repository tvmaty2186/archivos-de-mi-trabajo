package defpackage;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class em4 {
    public static final Pattern e = Pattern.compile("[\\w!#$&.+\\-\\^_]+|[*]");
    public static final Pattern f = Pattern.compile("[\\p{ASCII}&&[^\\p{Cntrl} ;/=\\[\\]\\(\\)\\<\\>\\@\\,\\:\\\"\\?\\=]]+");
    public static final Pattern g = Pattern.compile("\\s*([^\\s/=;\"]+)/([^\\s/=;\"]+)\\s*(;.*)?", 32);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f2694h = Pattern.compile("\\s*;\\s*([^\\s/=;\"]+)=(\"([^\"]*)\"|[^\\s;\"]*)");
    public final String a;
    public final String b;
    public final TreeMap c = new TreeMap();
    public String d;

    public em4(String str) {
        this.a = MimeTypes.BASE_TYPE_APPLICATION;
        this.b = "octet-stream";
        Matcher matcher = g.matcher(str);
        xz8.j(matcher.matches(), "Type must be in the 'maintype/subtype; parameter=value' format");
        String strGroup = matcher.group(1);
        Pattern pattern = e;
        xz8.j(pattern.matcher(strGroup).matches(), "Type contains reserved characters");
        this.a = strGroup;
        this.d = null;
        String strGroup2 = matcher.group(2);
        xz8.j(pattern.matcher(strGroup2).matches(), "Subtype contains reserved characters");
        this.b = strGroup2;
        this.d = null;
        String strGroup3 = matcher.group(3);
        if (strGroup3 != null) {
            Matcher matcher2 = f2694h.matcher(strGroup3);
            while (matcher2.find()) {
                String strGroup4 = matcher2.group(1);
                String strGroup5 = matcher2.group(3);
                if (strGroup5 == null) {
                    strGroup5 = matcher2.group(2);
                }
                c(strGroup4, strGroup5);
            }
        }
    }

    public final String a() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('/');
        sb.append(this.b);
        TreeMap treeMap = this.c;
        if (treeMap != null) {
            for (Map.Entry entry : treeMap.entrySet()) {
                String strH = (String) entry.getValue();
                sb.append("; ");
                sb.append((String) entry.getKey());
                sb.append("=");
                if (!f.matcher(strH).matches()) {
                    strH = yz0.h("\"", strH.replace("\\", "\\\\").replace("\"", "\\\""), "\"");
                }
                sb.append(strH);
            }
        }
        String string = sb.toString();
        this.d = string;
        return string;
    }

    public final Charset b() {
        String str = (String) this.c.get("charset".toLowerCase(Locale.US));
        if (str == null) {
            return null;
        }
        return Charset.forName(str);
    }

    public final void c(String str, String str2) {
        TreeMap treeMap = this.c;
        if (str2 == null) {
            this.d = null;
            treeMap.remove(str.toLowerCase(Locale.US));
        } else {
            xz8.j(f.matcher(str).matches(), "Name contains reserved characters");
            this.d = null;
            treeMap.put(str.toLowerCase(Locale.US), str2);
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof em4) {
            em4 em4Var = (em4) obj;
            if (this.a.equalsIgnoreCase(em4Var.a) && this.b.equalsIgnoreCase(em4Var.b) && this.c.equals(em4Var.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return a().hashCode();
    }

    public final String toString() {
        return a();
    }
}
