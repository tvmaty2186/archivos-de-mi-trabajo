package io.ktor.http.cio;

import defpackage.bl5;
import defpackage.mb9;
import defpackage.nz;
import defpackage.rb9;
import defpackage.ya;
import defpackage.yo0;
import io.ktor.http.Headers;
import io.ktor.http.cio.CIOHeaders.Entry;
import io.ktor.util.StringValues;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/http/cio/CIOHeaders;", "Lio/ktor/http/Headers;", "Entry", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CIOHeaders implements Headers {
    public final HttpHeadersMap c;
    public final Lazy d;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\b\u0082\u0004\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"Lio/ktor/http/cio/CIOHeaders$Entry;", "", "", "", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class Entry implements Map.Entry<String, List<? extends String>>, bl5 {
        public final int a;

        public Entry(int i2) {
            this.a = i2;
        }

        @Override // java.util.Map.Entry
        public final String getKey() {
            return CIOHeaders.this.c.c(this.a).toString();
        }

        @Override // java.util.Map.Entry
        public final List<? extends String> getValue() {
            return kotlin.collections.a.b(CIOHeaders.this.c.f(this.a).toString());
        }

        @Override // java.util.Map.Entry
        public final /* bridge */ /* synthetic */ List<? extends String> setValue(List<? extends String> list) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public CIOHeaders(HttpHeadersMap httpHeadersMap) {
        httpHeadersMap.getClass();
        this.c = httpHeadersMap;
        this.d = kotlin.a.a(LazyThreadSafetyMode.NONE, new Function0() { // from class: io.ktor.http.cio.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                HttpHeadersMap httpHeadersMap2 = this.a.c;
                LinkedHashSet linkedHashSet = new LinkedHashSet(httpHeadersMap2.b);
                mb9 mb9VarA = rb9.a((Function2) httpHeadersMap2.d.b().b);
                while (mb9VarA.hasNext()) {
                    linkedHashSet.add(httpHeadersMap2.c(((Number) mb9VarA.next()).intValue()).toString());
                }
                return linkedHashSet;
            }
        });
    }

    @Override // io.ktor.util.StringValues
    public final List a(String str) {
        str.getClass();
        HttpHeadersMap httpHeadersMap = this.c;
        httpHeadersMap.getClass();
        List listN = kotlin.sequences.a.n(kotlin.sequences.a.j(new nz(new HttpHeadersMap$getAll$1(httpHeadersMap, str, null), 2), new yo0(9)));
        if (listN.isEmpty()) {
            return null;
        }
        return listN;
    }

    @Override // io.ktor.util.StringValues
    /* JADX INFO: renamed from: b */
    public final boolean getC() {
        return true;
    }

    @Override // io.ktor.util.StringValues
    public final void c(Function2 function2) {
        StringValues.DefaultImpls.a(this, (ya) function2);
    }

    @Override // io.ktor.util.StringValues
    public final Set entries() {
        return kotlin.sequences.a.o(kotlin.sequences.a.j(this.c.d.b(), new Function1() { // from class: io.ktor.http.cio.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return this.a.new Entry(((Integer) obj).intValue());
            }
        }));
    }

    @Override // io.ktor.util.StringValues
    public final String get(String str) {
        str.getClass();
        CharSequence charSequenceA = this.c.a(str);
        if (charSequenceA != null) {
            return charSequenceA.toString();
        }
        return null;
    }

    @Override // io.ktor.util.StringValues
    public final Set names() {
        return (Set) this.d.getValue();
    }
}
