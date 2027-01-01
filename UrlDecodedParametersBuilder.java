package io.ktor.http;

import defpackage.dd1;
import io.ktor.util.StringValuesImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/http/UrlDecodedParametersBuilder;", "Lio/ktor/http/ParametersBuilder;", "ktor-http"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UrlDecodedParametersBuilder implements ParametersBuilder {
    public final ParametersBuilder a;
    public final boolean b;

    public UrlDecodedParametersBuilder(ParametersBuilder parametersBuilder) {
        parametersBuilder.getClass();
        this.a = parametersBuilder;
        this.b = parametersBuilder.getB();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final List a(String str) {
        str.getClass();
        List listA = this.a.a(CodecsKt.e(str, false));
        if (listA == null) {
            return null;
        }
        List list = listA;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.d(0, 0, 11, (String) it.next()));
        }
        return arrayList;
    }

    @Override // io.ktor.util.StringValuesBuilder
    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getB() {
        return this.b;
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final void c(Iterable iterable, String str) {
        str.getClass();
        iterable.getClass();
        String strE = CodecsKt.e(str, false);
        ArrayList arrayList = new ArrayList(dd1.o(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            str2.getClass();
            arrayList.add(CodecsKt.e(str2, true));
        }
        this.a.c(arrayList, strE);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final void clear() {
        this.a.clear();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final boolean contains(String str) {
        str.getClass();
        return this.a.contains(CodecsKt.e(str, false));
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final Set entries() {
        return ((StringValuesImpl) UrlDecodedParametersBuilderKt.a(this.a)).entries();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final Set names() {
        Set setNames = this.a.names();
        ArrayList arrayList = new ArrayList(dd1.o(setNames, 10));
        Iterator it = setNames.iterator();
        while (it.hasNext()) {
            arrayList.add(CodecsKt.d(0, 0, 15, (String) it.next()));
        }
        return CollectionsKt.t0(arrayList);
    }
}
