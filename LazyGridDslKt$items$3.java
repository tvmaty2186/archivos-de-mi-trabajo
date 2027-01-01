package androidx.compose.foundation.lazy.grid;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.j2b;
import defpackage.xb4;
import defpackage.xp5;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lxp5;", "", "it", "Lxb4;", "invoke-_-orMbw", "(Lxp5;I)J", "<anonymous>"}, k = 3, mv = {1, 6, 0})
public final class LazyGridDslKt$items$3 extends Lambda implements Function2<xp5, Integer, xb4> {
    final /* synthetic */ List<Object> $items;
    final /* synthetic */ Function2<xp5, Object, xb4> $span;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LazyGridDslKt$items$3(Function2<? super xp5, Object, xb4> function2, List<Object> list) {
        super(2);
        this.$span = function2;
        this.$items = list;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* synthetic */ Object invoke(Object obj, Object obj2) {
        if (obj == null) {
            return new xb4(m43invoke_orMbw(null, ((Number) obj2).intValue()));
        }
        j2b.c();
        return null;
    }

    /* JADX INFO: renamed from: invoke-_-orMbw, reason: not valid java name */
    public final long m43invoke_orMbw(@NotNull xp5 xp5Var, int i2) {
        xp5Var.getClass();
        return ((xb4) this.$span.invoke(xp5Var, this.$items.get(i2))).a;
    }
}
