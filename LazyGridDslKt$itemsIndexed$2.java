package androidx.compose.foundation.lazy.grid;

import com.google.android.gms.ads.RequestConfiguration;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "", "invoke"}, k = 3, mv = {1, 6, 0}, xi = 176)
public final class LazyGridDslKt$itemsIndexed$2 extends Lambda implements Function1<Integer, Object> {
    final /* synthetic */ List<Object> $items;
    final /* synthetic */ Function2<Integer, Object, Object> $key;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LazyGridDslKt$itemsIndexed$2(Function2<? super Integer, Object, ? extends Object> function2, List<Object> list) {
        super(1);
        this.$key = function2;
        this.$items = list;
    }

    @NotNull
    public final Object invoke(int i2) {
        return this.$key.invoke(Integer.valueOf(i2), this.$items.get(i2));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return invoke(((Number) obj).intValue());
    }
}
