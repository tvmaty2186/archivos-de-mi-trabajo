package io.ktor.http;

import defpackage.cd1;
import defpackage.ez9;
import defpackage.qh1;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/HeaderValueWithParameters;", "", "Companion", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class HeaderValueWithParameters {
    public static final /* synthetic */ int c = 0;
    public final String a;
    public final List b;

    static {
        new Companion(0);
    }

    public HeaderValueWithParameters(String str, List list) {
        str.getClass();
        list.getClass();
        this.a = str;
        this.b = list;
    }

    public final String a(String str) {
        str.getClass();
        List list = this.b;
        int iH = cd1.h(list);
        if (iH < 0) {
            return null;
        }
        int i2 = 0;
        while (true) {
            HeaderValueParam headerValueParam = (HeaderValueParam) list.get(i2);
            if (d.q(headerValueParam.a, str, true)) {
                return headerValueParam.b;
            }
            if (i2 == iH) {
                return null;
            }
            i2++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:45:0x00da  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ea A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ec A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:57:0x0104  */
    /* JADX WARN: Code duplicated, block: B:58:0x010a  */
    /* JADX WARN: Code duplicated, block: B:61:0x011d A[LOOP:4: B:40:0x00b7->B:61:0x011d, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x00c9 A[SYNTHETIC] */
    public final String toString() {
        StringBuilder sb;
        int length;
        int i2;
        char cCharAt;
        int length2;
        int i3;
        List<HeaderValueParam> list = this.b;
        boolean zIsEmpty = list.isEmpty();
        String str = this.a;
        if (zIsEmpty) {
            return str;
        }
        int length3 = str.length();
        int length4 = 0;
        for (HeaderValueParam headerValueParam : list) {
            length4 += headerValueParam.b.length() + headerValueParam.a.length() + 3;
        }
        StringBuilder sb2 = new StringBuilder(length3 + length4);
        sb2.append(str);
        int size = list.size() - 1;
        if (size >= 0) {
            int i4 = 0;
            while (true) {
                HeaderValueParam headerValueParam2 = (HeaderValueParam) list.get(i4);
                sb2.append("; ");
                sb2.append(headerValueParam2.a);
                sb2.append("=");
                String str2 = headerValueParam2.b;
                Set set = HeaderValueWithParametersKt.a;
                if (str2.length() != 0) {
                    if (str2.length() < 2) {
                        length2 = str2.length();
                        i3 = 0;
                        while (true) {
                            if (i3 < length2) {
                                if (HeaderValueWithParametersKt.a.contains(Character.valueOf(str2.charAt(i3)))) {
                                    str2.getClass();
                                    sb = new StringBuilder("\"");
                                    length = str2.length();
                                    for (i2 = 0; i2 < length; i2++) {
                                        cCharAt = str2.charAt(i2);
                                        if (cCharAt != '\t') {
                                            sb.append("\\t");
                                        } else if (cCharAt != '\n') {
                                            sb.append("\\n");
                                        } else if (cCharAt != '\r') {
                                            sb.append("\\r");
                                        } else if (cCharAt != '\"') {
                                            sb.append("\\\"");
                                        } else if (cCharAt != '\\') {
                                            sb.append(cCharAt);
                                        } else {
                                            sb.append("\\\\");
                                        }
                                    }
                                    sb.append("\"");
                                    sb2.append(sb.toString());
                                } else {
                                    i3++;
                                }
                            }
                        }
                    } else {
                        if (str2.length() == 0) {
                            qh1.d("Char sequence is empty.");
                            return null;
                        }
                        if (str2.charAt(0) == '\"' && ez9.I(str2) == '\"') {
                            int i5 = 1;
                            while (true) {
                                int iS = StringsKt.S(str2, '\"', i5, 4);
                                if (iS != str2.length() - 1) {
                                    int i6 = 0;
                                    for (int i7 = iS - 1; str2.charAt(i7) == '\\'; i7--) {
                                        i6++;
                                    }
                                    if (i6 % 2 == 0) {
                                        length2 = str2.length();
                                        i3 = 0;
                                        while (true) {
                                            if (i3 < length2) {
                                                if (HeaderValueWithParametersKt.a.contains(Character.valueOf(str2.charAt(i3)))) {
                                                    str2.getClass();
                                                    sb = new StringBuilder("\"");
                                                    length = str2.length();
                                                    while (i2 < length) {
                                                        cCharAt = str2.charAt(i2);
                                                        if (cCharAt != '\t') {
                                                            sb.append("\\t");
                                                        } else if (cCharAt != '\n') {
                                                            sb.append("\\n");
                                                        } else if (cCharAt != '\r') {
                                                            sb.append("\\r");
                                                        } else if (cCharAt != '\"') {
                                                            sb.append("\\\"");
                                                        } else if (cCharAt != '\\') {
                                                            sb.append(cCharAt);
                                                        } else {
                                                            sb.append("\\\\");
                                                        }
                                                    }
                                                    sb.append("\"");
                                                    sb2.append(sb.toString());
                                                } else {
                                                    i3++;
                                                }
                                            }
                                        }
                                    } else {
                                        i5 = iS + 1;
                                        if (i5 >= str2.length()) {
                                        }
                                    }
                                }
                            }
                        } else {
                            length2 = str2.length();
                            i3 = 0;
                            while (true) {
                                if (i3 < length2) {
                                    if (HeaderValueWithParametersKt.a.contains(Character.valueOf(str2.charAt(i3)))) {
                                        str2.getClass();
                                        sb = new StringBuilder("\"");
                                        length = str2.length();
                                        while (i2 < length) {
                                            cCharAt = str2.charAt(i2);
                                            if (cCharAt != '\t') {
                                                sb.append("\\t");
                                            } else if (cCharAt != '\n') {
                                                sb.append("\\n");
                                            } else if (cCharAt != '\r') {
                                                sb.append("\\r");
                                            } else if (cCharAt != '\"') {
                                                sb.append("\\\"");
                                            } else if (cCharAt != '\\') {
                                                sb.append(cCharAt);
                                            } else {
                                                sb.append("\\\\");
                                            }
                                        }
                                        sb.append("\"");
                                        sb2.append(sb.toString());
                                    } else {
                                        i3++;
                                    }
                                }
                            }
                        }
                    }
                    sb2.append(str2);
                } else {
                    str2.getClass();
                    sb = new StringBuilder("\"");
                    length = str2.length();
                    while (i2 < length) {
                        cCharAt = str2.charAt(i2);
                        if (cCharAt != '\t') {
                            sb.append("\\t");
                        } else if (cCharAt != '\n') {
                            sb.append("\\n");
                        } else if (cCharAt != '\r') {
                            sb.append("\\r");
                        } else if (cCharAt != '\"') {
                            sb.append("\\\"");
                        } else if (cCharAt != '\\') {
                            sb.append(cCharAt);
                        } else {
                            sb.append("\\\\");
                        }
                    }
                    sb.append("\"");
                    sb2.append(sb.toString());
                }
                if (i4 != size) {
                    i4++;
                }
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/http/HeaderValueWithParameters$Companion;", "", "<init>", "()V", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(int i2) {
            this();
        }

        private Companion() {
        }
    }
}
