package io.ktor.util;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/util/Attributes;", "", "ktor-utils"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface Attributes {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    void a(AttributeKey attributeKey, Object obj);

    List b();

    void c(AttributeKey attributeKey);

    boolean d(AttributeKey attributeKey);

    Object e(AttributeKey attributeKey);

    Object f(AttributeKey attributeKey);

    Object g(AttributeKey attributeKey, Function0 function0);
}
