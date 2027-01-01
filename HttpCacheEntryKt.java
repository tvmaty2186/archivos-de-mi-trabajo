package io.ktor.client.plugins.cache;

import com.mbridge.msdk.MBridgeConstans;
import defpackage.dd1;
import defpackage.gq9;
import defpackage.hd1;
import defpackage.j2b;
import defpackage.m55;
import defpackage.r34;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.DateUtilsKt;
import io.ktor.http.HeaderValue;
import io.ktor.http.Headers;
import io.ktor.http.HttpHeaders;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.util.date.DateJvmKt;
import io.ktor.util.date.GMTDate;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.b;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class HttpCacheEntryKt {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(HttpResponse httpResponse, ContinuationImpl continuationImpl) throws Throwable {
        HttpCacheEntryKt$HttpCacheEntry$1 httpCacheEntryKt$HttpCacheEntry$1;
        boolean z;
        if (continuationImpl instanceof HttpCacheEntryKt$HttpCacheEntry$1) {
            httpCacheEntryKt$HttpCacheEntry$1 = (HttpCacheEntryKt$HttpCacheEntry$1) continuationImpl;
            int i2 = httpCacheEntryKt$HttpCacheEntry$1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                httpCacheEntryKt$HttpCacheEntry$1.label = i2 - Integer.MIN_VALUE;
            } else {
                httpCacheEntryKt$HttpCacheEntry$1 = new HttpCacheEntryKt$HttpCacheEntry$1(continuationImpl);
            }
        } else {
            httpCacheEntryKt$HttpCacheEntry$1 = new HttpCacheEntryKt$HttpCacheEntry$1(continuationImpl);
        }
        Object objP = httpCacheEntryKt$HttpCacheEntry$1.result;
        Object coroutine_suspended = m55.getCOROUTINE_SUSPENDED();
        int i3 = httpCacheEntryKt$HttpCacheEntry$1.label;
        if (i3 == 0) {
            b.b(objP);
            ByteReadChannel g = httpResponse.getG();
            httpCacheEntryKt$HttpCacheEntry$1.L$0 = httpResponse;
            z = false;
            httpCacheEntryKt$HttpCacheEntry$1.Z$0 = false;
            httpCacheEntryKt$HttpCacheEntry$1.label = 1;
            objP = ByteReadChannelOperationsKt.p(g, httpCacheEntryKt$HttpCacheEntry$1);
            if (objP == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                j2b.h("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z2 = httpCacheEntryKt$HttpCacheEntry$1.Z$0;
            HttpResponse httpResponse2 = (HttpResponse) httpCacheEntryKt$HttpCacheEntry$1.L$0;
            b.b(objP);
            z = z2;
            httpResponse = httpResponse2;
        }
        return new HttpCacheEntry(b(httpResponse, z), c(httpResponse), httpResponse, r34.A((gq9) objP));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0036 A[EDGE_INSN: B:15:0x0036->B:16:0x0038 BREAK  A[LOOP:0: B:10:0x001f->B:55:?]] */
    public static GMTDate b(HttpResponse httpResponse, boolean z) {
        String str;
        Object next;
        String str2;
        List listSplit$default;
        String str3;
        httpResponse.getClass();
        List listA = HttpMessagePropertiesKt.a(httpResponse);
        if (!z) {
            str = "max-age";
            break;
        }
        List list = listA;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            do {
                if (!it.hasNext()) {
                    str = "max-age";
                    break;
                }
                str = "s-maxage";
            } while (!d.y(((HeaderValue) it.next()).a, "s-maxage", false));
        } else {
            str = "max-age";
            break;
        }
        Iterator it2 = listA.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!d.y(((HeaderValue) next).a, str, false));
        HeaderValue headerValue = (HeaderValue) next;
        Long lW0 = (headerValue == null || (str2 = headerValue.a) == null || (listSplit$default = StringsKt__StringsKt.split$default(str2, new String[]{"="}, false, 0, 6, null)) == null || (str3 = (String) CollectionsKt.R(1, listSplit$default)) == null) ? null : StringsKt.w0(str3);
        if (lW0 != null) {
            GMTDate e = httpResponse.getE();
            long jLongValue = lW0.longValue() * 1000;
            e.getClass();
            return DateJvmKt.b(Long.valueOf(e.f3307i + jLongValue));
        }
        Headers f3294h = httpResponse.getF3294h();
        HttpHeaders.a.getClass();
        String str4 = f3294h.get(HttpHeaders.o);
        if (str4 == null) {
            return DateJvmKt.b(null);
        }
        if (str4.equals(MBridgeConstans.ENDCARD_URL_TYPE_PL) || StringsKt.V(str4)) {
            return DateJvmKt.b(null);
        }
        try {
            return DateUtilsKt.a(str4);
        } catch (Throwable unused) {
            return DateJvmKt.b(null);
        }
    }

    public static final Map c(HttpResponse httpResponse) {
        ArrayList arrayList;
        httpResponse.getClass();
        Headers f3294h = httpResponse.getF3294h();
        HttpHeaders.a.getClass();
        List listA = f3294h.a(HttpHeaders.F);
        int i2 = 0;
        if (listA != null) {
            arrayList = new ArrayList();
            Iterator it = listA.iterator();
            while (it.hasNext()) {
                List listSplit$default = StringsKt__StringsKt.split$default((String) it.next(), new String[]{","}, false, 0, 6, null);
                ArrayList arrayList2 = new ArrayList(dd1.o(listSplit$default, 10));
                Iterator it2 = listSplit$default.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(StringsKt.x0((String) it2.next()).toString());
                }
                hd1.s(arrayList2, arrayList);
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            return kotlin.collections.b.d();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Headers f3294h2 = httpResponse.getA().e().getF3294h();
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            String str = (String) obj;
            String str2 = f3294h2.get(str);
            if (str2 == null) {
                str2 = "";
            }
            linkedHashMap.put(str, str2);
        }
        return linkedHashMap;
    }
}
