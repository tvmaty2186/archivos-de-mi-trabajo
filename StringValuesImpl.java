package io.ktor.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.b;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/util/StringValuesImpl;", "Lio/ktor/util/StringValues;", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class StringValuesImpl implements StringValues {
    public final boolean c;
    public final Map d;

    public StringValuesImpl(Map map, boolean z) {
        map.getClass();
        this.c = z;
        Map caseInsensitiveMap = z ? new CaseInsensitiveMap() : new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            List list = (List) entry.getValue();
            int size = list.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i2 = 0; i2 < size; i2++) {
                arrayList.add((String) list.get(i2));
            }
            caseInsensitiveMap.put(str, arrayList);
        }
        this.d = caseInsensitiveMap;
    }

    @Override // io.ktor.util.StringValues
    public final List a(String str) {
        str.getClass();
        return (List) this.d.get(str);
    }

    @Override // io.ktor.util.StringValues
    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getC() {
        return this.c;
    }

    @Override // io.ktor.util.StringValues
    public final void c(Function2 function2) {
        for (Map.Entry entry : this.d.entrySet()) {
            function2.invoke((String) entry.getKey(), (List) entry.getValue());
        }
    }

    @Override // io.ktor.util.StringValues
    public final Set entries() {
        Set setEntrySet = this.d.entrySet();
        setEntrySet.getClass();
        Set setUnmodifiableSet = Collections.unmodifiableSet(setEntrySet);
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StringValues)) {
            return false;
        }
        StringValues stringValues = (StringValues) obj;
        if (this.c != stringValues.getC()) {
            return false;
        }
        return entries().equals(stringValues.entries());
    }

    @Override // io.ktor.util.StringValues
    public final String get(String str) {
        str.getClass();
        List list = (List) this.d.get(str);
        if (list != null) {
            return (String) kotlin.collections.CollectionsKt.firstOrNull(list);
        }
        return null;
    }

    public final int hashCode() {
        Set setEntries = entries();
        return setEntries.hashCode() + (Boolean.hashCode(this.c) * 961);
    }

    @Override // io.ktor.util.StringValues
    public final boolean isEmpty() {
        return this.d.isEmpty();
    }

    @Override // io.ktor.util.StringValues
    public final Set names() {
        Set setKeySet = this.d.keySet();
        setKeySet.getClass();
        Set setUnmodifiableSet = Collections.unmodifiableSet(setKeySet);
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StringValues(case=");
        sb.append(!this.c);
        sb.append(") ");
        sb.append(entries());
        return sb.toString();
    }

    public StringValuesImpl() {
        this(0);
    }

    public /* synthetic */ StringValuesImpl(int i2) {
        this(b.d(), false);
    }
}
