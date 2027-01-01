package androidx.compose.foundation.lazy.grid;

import androidx.compose.runtime.d;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.al1;
import defpackage.j2b;
import defpackage.w44;
import defpackage.wp5;
import defpackage.y44;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lwp5;", "", "it", "", "invoke", "(Lwp5;ILal1;I)V", "<anonymous>"}, k = 3, mv = {1, 6, 0})
public final class LazyGridDslKt$itemsIndexed$5 extends Lambda implements w44 {
    final /* synthetic */ y44 $itemContent;
    final /* synthetic */ List<Object> $items;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyGridDslKt$itemsIndexed$5(y44 y44Var, List<Object> list) {
        super(4);
        this.$itemContent = y44Var;
        this.$items = list;
    }

    public final void invoke(@NotNull wp5 wp5Var, int i2, @Nullable al1 al1Var, int i3) {
        int i4;
        wp5Var.getClass();
        if ((i3 & 14) == 0) {
            i4 = (((d) al1Var).e(wp5Var) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 112) == 0) {
            i4 |= ((d) al1Var).c(i2) ? 32 : 16;
        }
        if ((i4 & 731) == 146) {
            d dVar = (d) al1Var;
            if (dVar.x()) {
                dVar.J();
                return;
            }
        }
        this.$itemContent.invoke(wp5Var, Integer.valueOf(i2), this.$items.get(i2), al1Var, Integer.valueOf(i4 & 126));
    }

    @Override // defpackage.w44
    public /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        if (obj == null) {
            invoke((wp5) null, ((Number) obj2).intValue(), (al1) obj3, ((Number) obj4).intValue());
            return Unit.a;
        }
        j2b.c();
        return null;
    }
}
