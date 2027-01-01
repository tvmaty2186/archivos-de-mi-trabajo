package androidx.compose.material.internal;

import defpackage.cd1;
import defpackage.uq7;
import defpackage.vq7;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
public final class ExposedDropdownMenuPopupKt$SimpleStack$1$measure$3 extends Lambda implements Function1<uq7, Unit> {
    final /* synthetic */ List<vq7> $placeables;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ExposedDropdownMenuPopupKt$SimpleStack$1$measure$3(List<? extends vq7> list) {
        super(1);
        this.$placeables = list;
    }

    public final void invoke(@NotNull uq7 uq7Var) {
        uq7Var.getClass();
        int iH = cd1.h(this.$placeables);
        if (iH < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            uq7.e(uq7Var, this.$placeables.get(i2), 0, 0);
            if (i2 == iH) {
                return;
            } else {
                i2++;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((uq7) obj);
        return Unit.a;
    }
}
