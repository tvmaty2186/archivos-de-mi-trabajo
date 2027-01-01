package io.ktor.util;

import defpackage.kd4;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\"\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/util/AttributesJvmBase;", "Lio/ktor/util/Attributes;", "<init>", "()V", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
abstract class AttributesJvmBase implements Attributes {
    @Override // io.ktor.util.Attributes
    public final void a(AttributeKey attributeKey, Object obj) {
        attributeKey.getClass();
        obj.getClass();
        h().put(attributeKey, obj);
    }

    @Override // io.ktor.util.Attributes
    public final List b() {
        return kotlin.collections.CollectionsKt.q0(h().keySet());
    }

    @Override // io.ktor.util.Attributes
    public final void c(AttributeKey attributeKey) {
        attributeKey.getClass();
        h().remove(attributeKey);
    }

    @Override // io.ktor.util.Attributes
    public final boolean d(AttributeKey attributeKey) {
        attributeKey.getClass();
        return h().containsKey(attributeKey);
    }

    @Override // io.ktor.util.Attributes
    public final Object e(AttributeKey attributeKey) {
        attributeKey.getClass();
        return h().get(attributeKey);
    }

    @Override // io.ktor.util.Attributes
    public final Object f(AttributeKey attributeKey) {
        attributeKey.getClass();
        Object objE = e(attributeKey);
        if (objE != null) {
            return objE;
        }
        kd4.n(attributeKey, "No instance for key ");
        return null;
    }

    public abstract Map h();
}
