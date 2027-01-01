package io.ktor.util;

import defpackage.hd1;
import defpackage.ya;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/util/StringValuesBuilderImpl;", "Lio/ktor/util/StringValuesBuilder;", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class StringValuesBuilderImpl implements StringValuesBuilder {
    public final boolean a;
    public final Map b;

    public StringValuesBuilderImpl(boolean z) {
        this.a = z;
        this.b = z ? new CaseInsensitiveMap() : new LinkedHashMap(8);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final List a(String str) {
        str.getClass();
        return (List) this.b.get(str);
    }

    @Override // io.ktor.util.StringValuesBuilder
    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getA() {
        return this.a;
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final void c(Iterable iterable, String str) {
        str.getClass();
        iterable.getClass();
        List listF = f(str);
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            j((String) it.next());
        }
        hd1.s(iterable, listF);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final void clear() {
        this.b.clear();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final boolean contains(String str) {
        str.getClass();
        return this.b.containsKey(str);
    }

    public final void d(String str, String str2) {
        str.getClass();
        str2.getClass();
        j(str2);
        f(str).add(str2);
    }

    public final void e(StringValues stringValues) {
        stringValues.getClass();
        stringValues.c(new ya(this, 29));
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final Set entries() {
        Set setEntrySet = this.b.entrySet();
        setEntrySet.getClass();
        Set setUnmodifiableSet = Collections.unmodifiableSet(setEntrySet);
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }

    public final List f(String str) {
        Map map = this.b;
        List list = (List) map.get(str);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        i(str);
        map.put(str, arrayList);
        return arrayList;
    }

    public final String g(String str) {
        str.getClass();
        List listA = a(str);
        if (listA != null) {
            return (String) kotlin.collections.CollectionsKt.firstOrNull(listA);
        }
        return null;
    }

    public final void h(String str, String str2) {
        str.getClass();
        str2.getClass();
        j(str2);
        List listF = f(str);
        listF.clear();
        listF.add(str2);
    }

    public void i(String str) {
        str.getClass();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final boolean isEmpty() {
        return this.b.isEmpty();
    }

    public void j(String str) {
        str.getClass();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final Set names() {
        return this.b.keySet();
    }

    public StringValuesBuilderImpl() {
        this(false);
    }
}
