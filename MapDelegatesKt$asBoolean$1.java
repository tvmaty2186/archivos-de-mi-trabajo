package io.ktor.util.collections;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class MapDelegatesKt$asBoolean$1 extends FunctionReferenceImpl implements Function1<Boolean, String> {
    public static final MapDelegatesKt$asBoolean$1 INSTANCE = new MapDelegatesKt$asBoolean$1();

    public MapDelegatesKt$asBoolean$1() {
        super(1, Boolean.TYPE, "toString", "toString()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Boolean) obj).booleanValue());
    }

    public final String invoke(boolean z) {
        return String.valueOf(z);
    }
}
