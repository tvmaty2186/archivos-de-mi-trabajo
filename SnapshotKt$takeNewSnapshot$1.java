package androidx.compose.runtime.snapshots;

import com.google.android.gms.ads.RequestConfiguration;
import defpackage.wo9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lwo9;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/compose/runtime/snapshots/b;", "invalid", "invoke", "(Landroidx/compose/runtime/snapshots/b;)Lwo9;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SnapshotKt$takeNewSnapshot$1 extends Lambda implements Function1<b, wo9> {
    final /* synthetic */ Function1<b, wo9> $block;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SnapshotKt$takeNewSnapshot$1(Function1<? super b, wo9> function1) {
        super(1);
        this.$block = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final wo9 invoke(@NotNull b bVar) {
        wo9 wo9Var = (wo9) this.$block.invoke(bVar);
        synchronized (c.c) {
            c.d = c.d.i(wo9Var.d());
            Unit unit = Unit.a;
        }
        return wo9Var;
    }
}
