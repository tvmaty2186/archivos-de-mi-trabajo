package io.ktor.util.collections;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class MapDelegatesKt$asBoolean$2 extends FunctionReferenceImpl implements Function1<String, Boolean> {
    public static final MapDelegatesKt$asBoolean$2 INSTANCE = new MapDelegatesKt$asBoolean$2();

    public MapDelegatesKt$asBoolean$2() {
        super(1, StringsKt.class, "toBoolean", "toBoolean(Ljava/lang/String;)Z", 1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(String str) {
        str.getClass();
        return Boolean.valueOf(Boolean.parseBoolean(str));
    }
}
