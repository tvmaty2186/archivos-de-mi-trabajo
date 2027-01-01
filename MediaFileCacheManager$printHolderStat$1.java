package io.bidmachine.util.cache;

import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 7, 1}, xi = 48)
final class MediaFileCacheManager$printHolderStat$1 extends Lambda implements Function0<String> {
    final /* synthetic */ a this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaFileCacheManager$printHolderStat$1(a aVar) {
        super(0);
        this.this$0 = aVar;
    }

    @Override // kotlin.jvm.functions.Function0
    @NotNull
    public final String invoke() {
        StringBuilder sb = new StringBuilder("Holder stat:");
        a aVar = this.this$0;
        synchronized (aVar.j) {
            try {
                if (aVar.k.isEmpty()) {
                    sb.append("\n No active holds");
                } else {
                    for (Map.Entry entry : aVar.k.entrySet()) {
                        sb.append("\nFile: " + ((String) entry.getKey()) + "\nHolders: [" + CollectionsKt.U((Iterable) entry.getValue(), ", ", null, null, null, 62) + ']');
                    }
                    Unit unit = Unit.a;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sb.toString();
    }
}
