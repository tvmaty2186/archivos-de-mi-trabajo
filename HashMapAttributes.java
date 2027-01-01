package io.ktor.util;

import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/ktor/util/HashMapAttributes;", "Lio/ktor/util/AttributesJvmBase;", "<init>", "()V", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class HashMapAttributes extends AttributesJvmBase {
    public final HashMap a = new HashMap();

    @Override // io.ktor.util.Attributes
    public final Object g(AttributeKey attributeKey, Function0 function0) {
        attributeKey.getClass();
        HashMap map = this.a;
        Object obj = map.get(attributeKey);
        if (obj != null) {
            return obj;
        }
        Object objInvoke = function0.invoke();
        Object objPut = map.put(attributeKey, objInvoke);
        if (objPut != null) {
            objInvoke = objPut;
        }
        objInvoke.getClass();
        return objInvoke;
    }

    @Override // io.ktor.util.AttributesJvmBase
    public final Map h() {
        return this.a;
    }
}
