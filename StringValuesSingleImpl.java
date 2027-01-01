package io.ktor.util;

import defpackage.bg9;
import defpackage.bl5;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/util/StringValuesSingleImpl;", "Lio/ktor/util/StringValues;", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class StringValuesSingleImpl implements StringValues {

    /* JADX INFO: renamed from: io.ktor.util.StringValuesSingleImpl$entries$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010&\n\u0002\u0010\u000e\n\u0002\u0010 \n\u0000\b\n\u0018\u00002\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"io/ktor/util/StringValuesSingleImpl$entries$1", "", "", "", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public final class AnonymousClass1 implements Map.Entry<String, List<? extends String>>, bl5 {
        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (!(obj instanceof Map.Entry)) {
                return false;
            }
            Map.Entry entry = (Map.Entry) obj;
            return Intrinsics.b(entry.getKey(), null) && Intrinsics.b(entry.getValue(), null);
        }

        @Override // java.util.Map.Entry
        public final /* bridge */ /* synthetic */ String getKey() {
            return null;
        }

        @Override // java.util.Map.Entry
        public final /* bridge */ /* synthetic */ List<? extends String> getValue() {
            return null;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            throw null;
        }

        @Override // java.util.Map.Entry
        public final /* bridge */ /* synthetic */ List<? extends String> setValue(List<? extends String> list) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }

        public final String toString() {
            return "null=null";
        }
    }

    @Override // io.ktor.util.StringValues
    public final List a(String str) {
        str.getClass();
        d.q(null, str, false);
        return null;
    }

    @Override // io.ktor.util.StringValues
    /* JADX INFO: renamed from: b */
    public final boolean getC() {
        return false;
    }

    @Override // io.ktor.util.StringValues
    public final void c(Function2 function2) {
        function2.invoke(null, null);
    }

    @Override // io.ktor.util.StringValues
    public final Set entries() {
        return bg9.a(new AnonymousClass1());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StringValues)) {
            return false;
        }
        StringValues stringValues = (StringValues) obj;
        if (stringValues.getC()) {
            return false;
        }
        return Intrinsics.b(entries(), stringValues.entries());
    }

    @Override // io.ktor.util.StringValues
    public final String get(String str) {
        str.getClass();
        if (d.q(str, null, false)) {
            return (String) kotlin.collections.CollectionsKt.firstOrNull(null);
        }
        return null;
    }

    public final int hashCode() {
        Set setEntries = entries();
        return setEntries.hashCode() + (Boolean.hashCode(false) * 961);
    }

    @Override // io.ktor.util.StringValues
    public final boolean isEmpty() {
        return false;
    }

    @Override // io.ktor.util.StringValues
    public final Set names() {
        return bg9.a(null);
    }

    public String toString() {
        return "StringValues(case=true) " + entries();
    }
}
