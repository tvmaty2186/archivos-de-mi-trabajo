package androidx.compose.animation.core;

import defpackage.al1;
import defpackage.d12;
import defpackage.j05;
import defpackage.jja;
import defpackage.u44;
import defpackage.w34;
import defpackage.zs9;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 6, 0}, xi = 176)
public final class TransitionKt$animateIntSize$1 extends Lambda implements u44 {
    public static final TransitionKt$animateIntSize$1 INSTANCE = new TransitionKt$animateIntSize$1();

    public TransitionKt$animateIntSize$1() {
        super(3);
    }

    @NotNull
    public final zs9 invoke(@NotNull jja jjaVar, @Nullable al1 al1Var, int i2) {
        jjaVar.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(967893300);
        zs9 zs9VarR = d12.R(3, new j05(w34.a(1, 1)));
        dVar.p(false);
        return zs9VarR;
    }

    @Override // defpackage.u44
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((jja) obj, (al1) obj2, ((Number) obj3).intValue());
    }
}
