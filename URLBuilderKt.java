package io.ktor.http;

import defpackage.dd1;
import defpackage.hd1;
import defpackage.s8a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.collections.a;
import kotlin.text.StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-http"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class URLBuilderKt {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final void a(URLBuilder uRLBuilder, StringBuilder sb) {
        List listB;
        sb.append(uRLBuilder.c().getName());
        String name = uRLBuilder.c().getName();
        switch (name.hashCode()) {
            case -1081572750:
                if (name.equals("mailto")) {
                    StringBuilder sb2 = new StringBuilder();
                    String str = uRLBuilder.e;
                    String str2 = uRLBuilder.f;
                    if (str != null) {
                        sb2.append(str);
                        if (str2 != null) {
                            sb2.append(':');
                            sb2.append(str2);
                        }
                        sb2.append("@");
                    }
                    CharSequence string = sb2.toString();
                    CharSequence charSequence = uRLBuilder.a;
                    sb.append(":");
                    sb.append(string);
                    sb.append(charSequence);
                    return;
                }
                break;
            case 114715:
                if (name.equals("tel")) {
                    CharSequence charSequence2 = uRLBuilder.a;
                    sb.append(":");
                    sb.append(charSequence2);
                    return;
                }
                break;
            case 3076010:
                if (name.equals("data")) {
                    CharSequence charSequence3 = uRLBuilder.a;
                    sb.append(":");
                    sb.append(charSequence3);
                    return;
                }
                break;
            case 3143036:
                if (name.equals("file")) {
                    CharSequence charSequence4 = uRLBuilder.a;
                    String strC = c(uRLBuilder);
                    sb.append("://");
                    sb.append(charSequence4);
                    if (!StringsKt.i0(strC, '/')) {
                        sb.append('/');
                    }
                    sb.append((CharSequence) strC);
                    return;
                }
                break;
            case 92611469:
                if (name.equals("about")) {
                    CharSequence charSequence5 = uRLBuilder.a;
                    sb.append(":");
                    sb.append(charSequence5);
                    return;
                }
                break;
        }
        sb.append("://");
        sb.append(b(uRLBuilder));
        String strC2 = c(uRLBuilder);
        ParametersBuilder parametersBuilder = uRLBuilder.f3304i;
        boolean z = uRLBuilder.b;
        strC2.getClass();
        parametersBuilder.getClass();
        if (!StringsKt.V(strC2) && !d.y(strC2, "/", false)) {
            sb.append('/');
        }
        sb.append((CharSequence) strC2);
        if (!parametersBuilder.isEmpty() || z) {
            sb.append("?");
        }
        Set<Map.Entry> setEntries = parametersBuilder.entries();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : setEntries) {
            String str3 = (String) entry.getKey();
            List list = (List) entry.getValue();
            if (list.isEmpty()) {
                listB = a.b(new Pair(str3, null));
            } else {
                List list2 = list;
                ArrayList arrayList2 = new ArrayList(dd1.o(list2, 10));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new Pair(str3, (String) it.next()));
                }
                listB = arrayList2;
            }
            hd1.s(listB, arrayList);
        }
        CollectionsKt.T(arrayList, sb, "&", new s8a(21), 60);
        if (uRLBuilder.g.length() > 0) {
            sb.append('#');
            sb.append(uRLBuilder.g);
        }
    }

    public static final String b(URLBuilder uRLBuilder) {
        uRLBuilder.getClass();
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        String str = uRLBuilder.e;
        String str2 = uRLBuilder.f;
        if (str != null) {
            sb2.append(str);
            if (str2 != null) {
                sb2.append(':');
                sb2.append(str2);
            }
            sb2.append("@");
        }
        sb.append(sb2.toString());
        sb.append(uRLBuilder.a);
        int i2 = uRLBuilder.c;
        if (i2 != 0 && i2 != uRLBuilder.c().getDefaultPort()) {
            sb.append(":");
            sb.append(String.valueOf(uRLBuilder.c));
        }
        return sb.toString();
    }

    public static final String c(URLBuilder uRLBuilder) {
        List list = uRLBuilder.f3303h;
        if (list.isEmpty()) {
            return "";
        }
        if (list.size() == 1) {
            return ((CharSequence) CollectionsKt.P(list)).length() == 0 ? "/" : (String) CollectionsKt.P(list);
        }
        return CollectionsKt.U(list, "/", null, null, null, 62);
    }

    public static final void d(URLBuilder uRLBuilder, String str) {
        List listR0;
        uRLBuilder.getClass();
        str.getClass();
        if (StringsKt.V(str)) {
            listR0 = EmptyList.INSTANCE;
        } else {
            listR0 = str.equals("/") ? URLParserKt.a : CollectionsKt.r0(StringsKt.d0(str, new char[]{'/'}, 6));
        }
        uRLBuilder.d(listR0);
    }
}
