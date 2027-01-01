package com.bytedance.sdk.component.zb.ycx;

import com.applovin.shadow.okhttp3.HttpUrl;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.kd4;
import defpackage.v10;
import defpackage.zg0;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.apache.http.HttpHost;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ul {
    private static final char[] dj = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private final List<String> fby;
    private final String jc;
    private final String jw;
    private final String lt;
    private final String lud;
    final int sya;
    private final List<String> ul;
    final String ycx;
    final String zb;

    public ul(ycx ycxVar) {
        this.ycx = ycxVar.ycx;
        this.lud = ycx(ycxVar.zb, false);
        this.lt = ycx(ycxVar.sya, false);
        this.zb = ycxVar.dj;
        this.sya = ycxVar.ycx();
        this.ul = ycx(ycxVar.lt, false);
        List<String> list = ycxVar.ul;
        this.fby = list != null ? ycx(list, true) : null;
        String str = ycxVar.fby;
        this.jw = str != null ? ycx(str, false) : null;
        this.jc = ycxVar.toString();
    }

    public static void ycx(com.bytedance.sdk.component.zb.ycx.zb.ycx ycxVar, String str, int i2, int i3, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        com.bytedance.sdk.component.zb.ycx.zb.ycx ycxVar2 = null;
        while (i2 < i3) {
            int iCodePointAt = str.codePointAt(i2);
            if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt == 43 && z3) {
                    ycxVar.ycx(z ? Marker.ANY_NON_NULL_MARKER : "%2B");
                } else if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z4) || str2.indexOf(iCodePointAt) != -1 || (iCodePointAt == 37 && (!z || (z2 && !ycx(str, i2, i3)))))) {
                    if (ycxVar2 == null) {
                        ycxVar2 = new com.bytedance.sdk.component.zb.ycx.zb.ycx();
                    }
                    if (charset == null || charset.equals(com.bytedance.sdk.component.zb.ycx.zb.jw.ycx)) {
                        ycxVar2.ycx(iCodePointAt);
                    } else {
                        ycxVar2.ycx(str, i2, Character.charCount(iCodePointAt) + i2, charset);
                    }
                    while (!ycxVar2.ycx()) {
                        byte bZb = ycxVar2.zb();
                        ycxVar.zb(37);
                        char[] cArr = dj;
                        ycxVar.zb((int) cArr[((bZb & 255) >> 4) & 15]);
                        ycxVar.zb((int) cArr[bZb & 15]);
                    }
                } else {
                    ycxVar.ycx(iCodePointAt);
                }
            }
            i2 += Character.charCount(iCodePointAt);
        }
    }

    public static List<String> zb(String str) {
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 <= str.length()) {
            int iIndexOf = str.indexOf(38, i2);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i2);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i2, iIndexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i2, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            }
            i2 = iIndexOf + 1;
        }
        return arrayList;
    }

    public List<String> dj() {
        int iIndexOf = this.jc.indexOf(47, this.ycx.length() + 3);
        String str = this.jc;
        int iYcx = com.bytedance.sdk.component.zb.ycx.zb.jw.ycx(str, iIndexOf, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iYcx) {
            int i2 = iIndexOf + 1;
            int iYcx2 = com.bytedance.sdk.component.zb.ycx.zb.jw.ycx(this.jc, i2, iYcx, '/');
            arrayList.add(this.jc.substring(i2, iYcx2));
            iIndexOf = iYcx2;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ul) && ((ul) obj).jc.equals(this.jc);
    }

    public int hashCode() {
        return this.jc.hashCode();
    }

    public String lud() {
        if (this.fby == null) {
            return null;
        }
        int iIndexOf = this.jc.indexOf(63) + 1;
        String str = this.jc;
        return this.jc.substring(iIndexOf, com.bytedance.sdk.component.zb.ycx.zb.jw.ycx(str, iIndexOf, str.length(), '#'));
    }

    public String sya() {
        if (this.lt.isEmpty()) {
            return "";
        }
        return this.jc.substring(this.jc.indexOf(58, this.ycx.length() + 3) + 1, this.jc.indexOf(64));
    }

    public String toString() {
        return this.jc;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class ycx {
        String dj;
        String fby;
        final List<String> lt;
        List<String> ul;
        String ycx;
        String zb = "";
        String sya = "";
        int lud = -1;

        /* JADX INFO: renamed from: com.bytedance.sdk.component.zb.ycx.ul$ycx$ycx, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public enum EnumC0079ycx {
            SUCCESS,
            MISSING_SCHEME,
            UNSUPPORTED_SCHEME,
            INVALID_PORT,
            INVALID_HOST
        }

        public ycx() {
            ArrayList arrayList = new ArrayList();
            this.lt = arrayList;
            arrayList.add("");
        }

        private static int dj(String str, int i2, int i3) {
            while (i2 < i3) {
                char cCharAt = str.charAt(i2);
                if (cCharAt == ':') {
                    return i2;
                }
                if (cCharAt == '[') {
                    do {
                        i2++;
                        if (i2 >= i3) {
                            break;
                        }
                    } while (str.charAt(i2) != ']');
                }
                i2++;
            }
            return i3;
        }

        private static int lt(String str, int i2, int i3) {
            try {
                int i4 = Integer.parseInt(ul.ycx(str, i2, i3, "", false, false, false, true, null));
                if (i4 <= 0 || i4 > 65535) {
                    return -1;
                }
                return i4;
            } catch (NumberFormatException e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X4=", "c/o5hTauZYOiX95RiBSy", "S+8/hgaMZtWU", 671);
                return -1;
            }
        }

        private boolean lud(String str) {
            return str.equals(".") || str.equalsIgnoreCase("%2e");
        }

        private void sya() {
            List<String> list = this.lt;
            if (!list.remove(list.size() - 1).isEmpty() || this.lt.isEmpty()) {
                this.lt.add("");
            } else {
                List<String> list2 = this.lt;
                list2.set(list2.size() - 1, "");
            }
        }

        private static int zb(String str, int i2, int i3) {
            if (i3 - i2 < 2) {
                return -1;
            }
            char cCharAt = str.charAt(i2);
            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                while (true) {
                    i2++;
                    if (i2 >= i3) {
                        break;
                    }
                    char cCharAt2 = str.charAt(i2);
                    if (cCharAt2 < 'a' || cCharAt2 > 'z') {
                        if (cCharAt2 < 'A' || cCharAt2 > 'Z') {
                            if (cCharAt2 < '0' || cCharAt2 > '9') {
                                if (cCharAt2 != '+' && cCharAt2 != '-' && cCharAt2 != '.') {
                                    if (cCharAt2 == ':') {
                                        return i2;
                                    }
                                }
                            }
                        }
                    }
                }
            }
            return -1;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(this.ycx);
            sb.append("://");
            if (!this.zb.isEmpty() || !this.sya.isEmpty()) {
                sb.append(this.zb);
                if (!this.sya.isEmpty()) {
                    sb.append(':');
                    sb.append(this.sya);
                }
                sb.append('@');
            }
            if (this.dj.indexOf(58) != -1) {
                sb.append('[');
                sb.append(this.dj);
                sb.append(']');
            } else {
                sb.append(this.dj);
            }
            int iYcx = ycx();
            if (iYcx != ul.ycx(this.ycx)) {
                sb.append(':');
                sb.append(iYcx);
            }
            ul.ycx(sb, this.lt);
            if (this.ul != null) {
                sb.append('?');
                ul.zb(sb, this.ul);
            }
            if (this.fby != null) {
                sb.append('#');
                sb.append(this.fby);
            }
            return sb.toString();
        }

        public EnumC0079ycx ycx(ul ulVar, String str) {
            int iYcx;
            String str2;
            int i2;
            String str3;
            String str4 = str;
            int iYcx2 = com.bytedance.sdk.component.zb.ycx.zb.jw.ycx(str4, 0, str4.length());
            int iZb = com.bytedance.sdk.component.zb.ycx.zb.jw.zb(str4, iYcx2, str4.length());
            if (zb(str4, iYcx2, iZb) != -1) {
                if (str4.regionMatches(true, iYcx2, "https:", 0, 6)) {
                    this.ycx = "https";
                    iYcx2 += 6;
                    str4 = str;
                } else {
                    str4 = str;
                    if (!str4.regionMatches(true, iYcx2, "http:", 0, 5)) {
                        return EnumC0079ycx.UNSUPPORTED_SCHEME;
                    }
                    this.ycx = HttpHost.DEFAULT_SCHEME_NAME;
                    iYcx2 += 5;
                }
            } else {
                if (ulVar == null) {
                    return EnumC0079ycx.MISSING_SCHEME;
                }
                this.ycx = ulVar.ycx;
            }
            int iSya = sya(str4, iYcx2, iZb);
            char c = '#';
            if (iSya >= 2 || ulVar == null || !ulVar.ycx.equals(this.ycx)) {
                int i3 = iYcx2 + iSya;
                boolean z = false;
                boolean z2 = false;
                while (true) {
                    iYcx = com.bytedance.sdk.component.zb.ycx.zb.jw.ycx(str4, i3, iZb, "@/\\?#");
                    byte bCharAt = iYcx != iZb ? str4.charAt(iYcx) : (byte) -1;
                    if (bCharAt == -1 || bCharAt == c || bCharAt == 47 || bCharAt == 92 || bCharAt == 63) {
                        break;
                    }
                    if (bCharAt == 64) {
                        if (z) {
                            i2 = iYcx;
                            StringBuilder sb = new StringBuilder();
                            sb.append(this.sya);
                            sb.append("%40");
                            str3 = str;
                            sb.append(ul.ycx(str3, i3, i2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null));
                            this.sya = sb.toString();
                        } else {
                            int iYcx3 = com.bytedance.sdk.component.zb.ycx.zb.jw.ycx(str4, i3, iYcx, ':');
                            String strYcx = ul.ycx(str, i3, iYcx3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                            if (z2) {
                                strYcx = ij6.q(new StringBuilder(), this.zb, "%40", strYcx);
                            }
                            this.zb = strYcx;
                            if (iYcx3 != iYcx) {
                                i2 = iYcx;
                                this.sya = ul.ycx(str, iYcx3 + 1, i2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true, null);
                                z = true;
                            } else {
                                i2 = iYcx;
                            }
                            str3 = str;
                            z2 = true;
                        }
                        i3 = i2 + 1;
                        str4 = str3;
                        c = '#';
                    }
                }
                str2 = str4;
                int i4 = i3;
                int iDj = dj(str2, i4, iYcx);
                int i5 = iDj + 1;
                if (i5 < iYcx) {
                    this.dj = lud(str2, i4, iDj);
                    int iLt = lt(str2, i5, iYcx);
                    this.lud = iLt;
                    if (iLt == -1) {
                        return EnumC0079ycx.INVALID_PORT;
                    }
                } else {
                    this.dj = lud(str2, i4, iDj);
                    this.lud = ul.ycx(this.ycx);
                }
                if (this.dj == null) {
                    return EnumC0079ycx.INVALID_HOST;
                }
                iYcx2 = iYcx;
            } else {
                this.zb = ulVar.zb();
                this.sya = ulVar.sya();
                this.dj = ulVar.zb;
                this.lud = ulVar.sya;
                this.lt.clear();
                this.lt.addAll(ulVar.dj());
                if (iYcx2 == iZb || str4.charAt(iYcx2) == '#') {
                    dj(ulVar.lud());
                }
                str2 = str4;
            }
            int iYcx4 = com.bytedance.sdk.component.zb.ycx.zb.jw.ycx(str2, iYcx2, iZb, "?#");
            ycx(str2, iYcx2, iYcx4);
            if (iYcx4 < iZb && str2.charAt(iYcx4) == '?') {
                int iYcx5 = com.bytedance.sdk.component.zb.ycx.zb.jw.ycx(str2, iYcx4, iZb, '#');
                this.ul = ul.zb(ul.ycx(str2, iYcx4 + 1, iYcx5, HttpUrl.QUERY_ENCODE_SET, true, false, true, true, null));
                iYcx4 = iYcx5;
            }
            if (iYcx4 < iZb && str2.charAt(iYcx4) == '#') {
                this.fby = ul.ycx(str2, iYcx4 + 1, iZb, "", true, false, false, false, null);
            }
            return EnumC0079ycx.SUCCESS;
        }

        private static String lud(String str, int i2, int i3) {
            return com.bytedance.sdk.component.zb.ycx.zb.jw.ycx(ul.ycx(str, i2, i3, false));
        }

        public ycx dj(String str) {
            this.ul = str != null ? ul.zb(ul.ycx(str, HttpUrl.QUERY_ENCODE_SET, true, false, true, true)) : null;
            return this;
        }

        private boolean lt(String str) {
            return str.equals("..") || str.equalsIgnoreCase("%2e.") || str.equalsIgnoreCase(".%2e") || str.equalsIgnoreCase("%2e%2e");
        }

        public ycx sya(String str) {
            if (str != null) {
                return ycx(str, true);
            }
            j2b.o("encodedPathSegments == null");
            return null;
        }

        private static int sya(String str, int i2, int i3) {
            int i4 = 0;
            while (i2 < i3) {
                char cCharAt = str.charAt(i2);
                if (cCharAt != '\\' && cCharAt != '/') {
                    break;
                }
                i4++;
                i2++;
            }
            return i4;
        }

        public ul zb() {
            if (this.ycx != null) {
                if (this.dj != null) {
                    return new ul(this);
                }
                j2b.h("host == null");
                return null;
            }
            j2b.h("scheme == null");
            return null;
        }

        public ycx zb(String str) {
            if (str != null) {
                String strLud = lud(str, 0, str.length());
                if (strLud != null) {
                    this.dj = strLud;
                    return this;
                }
                zg0.p("unexpected host: ".concat(str));
                return null;
            }
            j2b.o("host == null");
            return null;
        }

        public int ycx() {
            int i2 = this.lud;
            return i2 != -1 ? i2 : ul.ycx(this.ycx);
        }

        private ycx ycx(String str, boolean z) {
            int i2 = 0;
            while (true) {
                int iYcx = com.bytedance.sdk.component.zb.ycx.zb.jw.ycx(str, i2, str.length(), "/\\");
                this.ycx(str, i2, iYcx, iYcx < str.length(), z);
                i2 = iYcx + 1;
                if (i2 > str.length()) {
                    return this;
                }
                this = this;
                str = str;
                z = z;
            }
        }

        public ycx ycx(String str, String str2) {
            if (str != null) {
                if (this.ul == null) {
                    this.ul = new ArrayList();
                }
                this.ul.add(ul.ycx(str, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, true));
                this.ul.add(str2 != null ? ul.ycx(str2, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, true) : null);
                return this;
            }
            j2b.o("encodedName == null");
            return null;
        }

        public ycx ycx(String str) {
            if (str != null) {
                if (str.equalsIgnoreCase(HttpHost.DEFAULT_SCHEME_NAME)) {
                    this.ycx = HttpHost.DEFAULT_SCHEME_NAME;
                    return this;
                }
                if (str.equalsIgnoreCase("https")) {
                    this.ycx = "https";
                    return this;
                }
                zg0.p("unexpected scheme: ".concat(str));
                return null;
            }
            j2b.o("scheme == null");
            return null;
        }

        private void ycx(String str, int i2, int i3) {
            if (i2 == i3) {
                return;
            }
            char cCharAt = str.charAt(i2);
            if (cCharAt != '/' && cCharAt != '\\') {
                List<String> list = this.lt;
                list.set(list.size() - 1, "");
            } else {
                this.lt.clear();
                this.lt.add("");
                i2++;
            }
            int i4 = i2;
            while (i4 < i3) {
                int iYcx = com.bytedance.sdk.component.zb.ycx.zb.jw.ycx(str, i4, i3, "/\\");
                boolean z = iYcx < i3;
                ycx ycxVar = this;
                String str2 = str;
                ycxVar.ycx(str2, i4, iYcx, z, true);
                if (z) {
                    iYcx++;
                }
                i4 = iYcx;
                this = ycxVar;
                str = str2;
            }
        }

        private void ycx(String str, int i2, int i3, boolean z, boolean z2) {
            String strYcx = ul.ycx(str, i2, i3, HttpUrl.PATH_SEGMENT_ENCODE_SET, z2, false, false, true, null);
            if (lud(strYcx)) {
                return;
            }
            if (lt(strYcx)) {
                sya();
                return;
            }
            boolean zIsEmpty = ((String) v10.c(1, this.lt)).isEmpty();
            List<String> list = this.lt;
            if (zIsEmpty) {
                list.set(list.size() - 1, strYcx);
            } else {
                list.add(strYcx);
            }
            if (z) {
                this.lt.add("");
            }
        }
    }

    public static ul sya(String str) {
        ycx ycxVar = new ycx();
        if (ycxVar.ycx((ul) null, str) == ycx.EnumC0079ycx.SUCCESS) {
            return ycxVar.zb();
        }
        return null;
    }

    public static void zb(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2 += 2) {
            String str = list.get(i2);
            String str2 = list.get(i2 + 1);
            if (i2 > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
        }
    }

    public String zb() {
        if (this.lud.isEmpty()) {
            return "";
        }
        int length = this.ycx.length() + 3;
        String str = this.jc;
        return this.jc.substring(length, com.bytedance.sdk.component.zb.ycx.zb.jw.ycx(str, length, str.length(), ":@"));
    }

    public static int ycx(String str) {
        if (str.equals(HttpHost.DEFAULT_SCHEME_NAME)) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    public static void ycx(StringBuilder sb, List<String> list) {
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append('/');
            sb.append(list.get(i2));
        }
    }

    public static String ycx(String str, boolean z) {
        return ycx(str, 0, str.length(), z);
    }

    private List<String> ycx(List<String> list, boolean z) {
        int size = list.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            String str = list.get(i2);
            arrayList.add(str != null ? ycx(str, z) : null);
        }
        return Collections.unmodifiableList(arrayList);
    }

    public static String ycx(String str, int i2, int i3, boolean z) {
        for (int i4 = i2; i4 < i3; i4++) {
            char cCharAt = str.charAt(i4);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                com.bytedance.sdk.component.zb.ycx.zb.ycx ycxVar = new com.bytedance.sdk.component.zb.ycx.zb.ycx();
                ycxVar.ycx(str, i2, i4);
                ycx(ycxVar, str, i4, i3, z);
                return ycxVar.sya();
            }
        }
        return str.substring(i2, i3);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    public static void ycx(com.bytedance.sdk.component.zb.ycx.zb.ycx ycxVar, String str, int i2, int i3, boolean z) {
        int i4;
        while (i2 < i3) {
            int iCodePointAt = str.codePointAt(i2);
            if (iCodePointAt == 37 && (i4 = i2 + 2) < i3) {
                int iYcx = com.bytedance.sdk.component.zb.ycx.zb.jw.ycx(str.charAt(i2 + 1));
                int iYcx2 = com.bytedance.sdk.component.zb.ycx.zb.jw.ycx(str.charAt(i4));
                if (iYcx != -1 && iYcx2 != -1) {
                    ycxVar.zb((iYcx << 4) + iYcx2);
                    i2 = i4;
                } else {
                    ycxVar.ycx(iCodePointAt);
                }
            } else if (iCodePointAt == 43 && z) {
                ycxVar.zb(32);
            } else {
                ycxVar.ycx(iCodePointAt);
            }
            i2 += Character.charCount(iCodePointAt);
        }
    }

    public static boolean ycx(String str, int i2, int i3) {
        int i4 = i2 + 2;
        return i4 < i3 && str.charAt(i2) == '%' && com.bytedance.sdk.component.zb.ycx.zb.jw.ycx(str.charAt(i2 + 1)) != -1 && com.bytedance.sdk.component.zb.ycx.zb.jw.ycx(str.charAt(i4)) != -1;
    }

    public static String ycx(String str, int i2, int i3, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
        int iCharCount = i2;
        while (iCharCount < i3) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt != 127 && ((iCodePointAt < 128 || !z4) && str2.indexOf(iCodePointAt) == -1 && ((iCodePointAt != 37 || (z && (!z2 || ycx(str, iCharCount, i3)))) && (iCodePointAt != 43 || !z3)))) {
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                com.bytedance.sdk.component.zb.ycx.zb.ycx ycxVar = new com.bytedance.sdk.component.zb.ycx.zb.ycx();
                ycxVar.ycx(str, i2, iCharCount);
                ycx(ycxVar, str, iCharCount, i3, str2, z, z2, z3, z4, charset);
                return ycxVar.sya();
            }
        }
        return str.substring(i2, i3);
    }

    public URL ycx() {
        try {
            return new URL(this.jc);
        } catch (MalformedURLException e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VryMV5X4=", "c/o5hTauZQ==", "Tvwh", 56);
            kd4.k(e);
            return null;
        }
    }

    public static String ycx(String str, String str2, boolean z, boolean z2, boolean z3, boolean z4) {
        return ycx(str, 0, str.length(), str2, z, z2, z3, z4, null);
    }
}
