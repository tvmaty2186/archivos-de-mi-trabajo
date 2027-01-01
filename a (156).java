package androidx.datastore.preferences.core;

import defpackage.a58;
import defpackage.aa4;
import defpackage.dd1;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.oz;
import defpackage.t76;
import defpackage.y48;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a extends a58 {
    public final LinkedHashMap a;
    public final aa4 b;

    public a(LinkedHashMap linkedHashMap, boolean z) {
        this.a = linkedHashMap;
        this.b = new aa4(z);
    }

    @Override // defpackage.a58
    public final Map a() {
        Pair pair;
        Set<Map.Entry> setEntrySet = this.a.entrySet();
        int iB = t76.b(dd1.o(setEntrySet, 10));
        if (iB < 16) {
            iB = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB);
        for (Map.Entry entry : setEntrySet) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                byte[] bArr = (byte[]) value;
                pair = new Pair(entry.getKey(), Arrays.copyOf(bArr, bArr.length));
            } else {
                pair = new Pair(entry.getKey(), entry.getValue());
            }
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        return mapUnmodifiableMap;
    }

    @Override // defpackage.a58
    public final Object b(y48 y48Var) {
        y48Var.getClass();
        Object obj = this.a.get(y48Var);
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public final void c() {
        if (((AtomicBoolean) this.b.b).get()) {
            j2b.h("Do mutate preferences once returned to DataStore.");
        }
    }

    public final void d(y48 y48Var, Object obj) {
        y48Var.getClass();
        c();
        LinkedHashMap linkedHashMap = this.a;
        if (obj == null) {
            c();
            linkedHashMap.remove(y48Var);
        } else if (obj instanceof Set) {
            Set setUnmodifiableSet = Collections.unmodifiableSet(CollectionsKt.t0((Set) obj));
            setUnmodifiableSet.getClass();
            linkedHashMap.put(y48Var, setUnmodifiableSet);
        } else if (!(obj instanceof byte[])) {
            linkedHashMap.put(y48Var, obj);
        } else {
            byte[] bArr = (byte[]) obj;
            linkedHashMap.put(y48Var, Arrays.copyOf(bArr, bArr.length));
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005d  */
    public final boolean equals(Object obj) {
        boolean zB;
        if (obj instanceof a) {
            LinkedHashMap linkedHashMap = ((a) obj).a;
            LinkedHashMap linkedHashMap2 = this.a;
            if (linkedHashMap != linkedHashMap2) {
                if (linkedHashMap.size() == linkedHashMap2.size()) {
                    if (!linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            Object obj2 = linkedHashMap2.get(entry.getKey());
                            if (obj2 != null) {
                                Object value = entry.getValue();
                                if (!(value instanceof byte[])) {
                                    zB = Intrinsics.b(value, obj2);
                                } else if ((obj2 instanceof byte[]) && Arrays.equals((byte[]) value, (byte[]) obj2)) {
                                    zB = true;
                                } else {
                                    zB = false;
                                }
                            } else {
                                zB = false;
                            }
                            if (!zB) {
                            }
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        Iterator it = this.a.entrySet().iterator();
        int iHashCode = 0;
        while (it.hasNext()) {
            Object value = ((Map.Entry) it.next()).getValue();
            iHashCode += value instanceof byte[] ? Arrays.hashCode((byte[]) value) : value.hashCode();
        }
        return iHashCode;
    }

    public final String toString() {
        return CollectionsKt.U(this.a.entrySet(), ",\n", "{\n", "\n}", new Function1<Map.Entry<y48, Object>, CharSequence>() { // from class: androidx.datastore.preferences.core.MutablePreferences$toString$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final CharSequence invoke(@NotNull Map.Entry<y48, Object> entry) {
                entry.getClass();
                Object value = entry.getValue();
                return ij6.q(new StringBuilder("  "), entry.getKey().a, " = ", value instanceof byte[] ? oz.E((byte[]) value, ", ", null, 56) : String.valueOf(entry.getValue()));
            }
        }, 24);
    }

    public /* synthetic */ a(boolean z) {
        this(new LinkedHashMap(), z);
    }
}
