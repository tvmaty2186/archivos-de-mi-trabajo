package defpackage;

import com.applovin.shadow.okhttp3.HttpUrl;
import com.explorestack.protobuf.openrtb.LossReason;
import com.vungle.ads.internal.protos.Sdk;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.a;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import okhttp3.internal.Util;
import org.apache.http.HttpHost;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class vm4 {
    public static final char[] k = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final ArrayList f;
    public final List g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f4392h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f4393i;
    public final boolean j;

    public vm4(String str, String str2, String str3, String str4, int i2, ArrayList arrayList, ArrayList arrayList2, String str5, String str6) {
        str.getClass();
        str4.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i2;
        this.f = arrayList;
        this.g = arrayList2;
        this.f4392h = str5;
        this.f4393i = str6;
        this.j = str.equals("https");
    }

    public final String a() {
        if (this.c.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.f4393i;
        return str.substring(StringsKt.S(str, ':', length, 4) + 1, StringsKt.S(str, '@', 0, 6));
    }

    public final String b() {
        int length = this.a.length() + 3;
        String str = this.f4393i;
        int iS = StringsKt.S(str, '/', length, 4);
        return str.substring(iS, Util.delimiterOffset(str, "?#", iS, str.length()));
    }

    public final ArrayList c() {
        int length = this.a.length() + 3;
        String str = this.f4393i;
        int iS = StringsKt.S(str, '/', length, 4);
        int iDelimiterOffset = Util.delimiterOffset(str, "?#", iS, str.length());
        ArrayList arrayList = new ArrayList();
        while (iS < iDelimiterOffset) {
            int i2 = iS + 1;
            int iDelimiterOffset2 = Util.delimiterOffset(str, '/', i2, iDelimiterOffset);
            arrayList.add(str.substring(i2, iDelimiterOffset2));
            iS = iDelimiterOffset2;
        }
        return arrayList;
    }

    public final String d() {
        if (this.g == null) {
            return null;
        }
        String str = this.f4393i;
        int iS = StringsKt.S(str, '?', 0, 6) + 1;
        return str.substring(iS, Util.delimiterOffset(str, '#', iS, str.length()));
    }

    public final String e() {
        if (this.b.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.f4393i;
        return str.substring(length, Util.delimiterOffset(str, ":@", length, str.length()));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof vm4) && ((vm4) obj).f4393i.equals(this.f4393i);
    }

    public final um4 f() {
        int i2;
        um4 um4Var = new um4();
        String str = this.a;
        um4Var.a = str;
        um4Var.b = e();
        um4Var.c = a();
        um4Var.d = this.d;
        str.getClass();
        if (str.equals(HttpHost.DEFAULT_SCHEME_NAME)) {
            i2 = 80;
        } else {
            i2 = str.equals("https") ? 443 : -1;
        }
        int i3 = this.e;
        um4Var.e = i3 != i2 ? i3 : -1;
        ArrayList arrayList = um4Var.f;
        arrayList.clear();
        arrayList.addAll(c());
        String strD = d();
        String strSubstring = null;
        um4Var.g = strD != null ? xj6.t(xj6.e(strD, 0, HttpUrl.QUERY_ENCODE_SET, 0, LossReason.LOSS_REASON_CREATIVE_FILTERED_ANIMATION_TOO_LONG_VALUE, true)) : null;
        if (this.f4392h != null) {
            String str2 = this.f4393i;
            strSubstring = str2.substring(StringsKt.S(str2, '#', 0, 6) + 1);
        }
        um4Var.f4303h = strSubstring;
        return um4Var;
    }

    public final String g(String str) {
        str.getClass();
        List list = this.g;
        if (list == null) {
            return null;
        }
        a aVarI = jg8.i(jg8.j(0, list.size()), 2);
        int i2 = aVarI.a;
        int i3 = aVarI.b;
        int i4 = aVarI.c;
        if ((i4 > 0 && i2 <= i3) || (i4 < 0 && i3 <= i2)) {
            while (!Intrinsics.b(str, list.get(i2))) {
                if (i2 != i3) {
                    i2 += i4;
                }
            }
            return (String) list.get(i2 + 1);
        }
        return null;
    }

    public final Set h() {
        List list = this.g;
        if (list == null) {
            return EmptySet.INSTANCE;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        a aVarI = jg8.i(jg8.j(0, list.size()), 2);
        int i2 = aVarI.a;
        int i3 = aVarI.b;
        int i4 = aVarI.c;
        if ((i4 > 0 && i2 <= i3) || (i4 < 0 && i3 <= i2)) {
            while (true) {
                Object obj = list.get(i2);
                obj.getClass();
                linkedHashSet.add(obj);
                if (i2 == i3) {
                    break;
                }
                i2 += i4;
            }
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(linkedHashSet);
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }

    public final int hashCode() {
        return this.f4393i.hashCode();
    }

    public final String i(int i2) {
        List list = this.g;
        if (list != null) {
            return (String) list.get((i2 * 2) + 1);
        }
        kd4.l();
        return null;
    }

    public final String j() {
        um4 um4Var;
        try {
            um4Var = new um4();
            um4Var.e(this, "/...");
        } catch (IllegalArgumentException unused) {
            um4Var = null;
        }
        um4Var.getClass();
        um4Var.b = xj6.e("", 0, " \"':;<=>@[]^`{}|/\\?#", 0, 251, false);
        um4Var.c = xj6.e("", 0, " \"':;<=>@[]^`{}|/\\?#", 0, 251, false);
        return um4Var.b().f4393i;
    }

    public final vm4 k(String str) {
        um4 um4Var;
        str.getClass();
        try {
            um4Var = new um4();
            um4Var.e(this, str);
        } catch (IllegalArgumentException unused) {
            um4Var = null;
        }
        if (um4Var != null) {
            return um4Var.b();
        }
        return null;
    }

    public final URI l() {
        um4 um4VarF = f();
        ArrayList arrayList = um4VarF.f;
        String str = um4VarF.d;
        um4VarF.d = str != null ? new Regex("[\"<>^`{|}]").replace(str, "") : null;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            arrayList.set(i2, xj6.e((String) arrayList.get(i2), 0, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, 0, Sdk.SDKError.Reason.INVALID_CSB_DATA_VALUE, true));
        }
        ArrayList arrayList2 = um4VarF.g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                String str2 = (String) arrayList2.get(i3);
                arrayList2.set(i3, str2 != null ? xj6.e(str2, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET_URI, 0, 195, true) : null);
            }
        }
        String str3 = um4VarF.f4303h;
        um4VarF.f4303h = str3 != null ? xj6.e(str3, 0, HttpUrl.FRAGMENT_ENCODE_SET_URI, 0, 163, true) : null;
        String string = um4VarF.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                URI uriCreate = URI.create(new Regex("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").replace(string, ""));
                uriCreate.getClass();
                return uriCreate;
            } catch (Exception unused) {
                kd4.k(e);
                return null;
            }
        }
    }

    public final URL m() {
        try {
            return new URL(this.f4393i);
        } catch (MalformedURLException e) {
            kd4.k(e);
            return null;
        }
    }

    public final String toString() {
        return this.f4393i;
    }
}
