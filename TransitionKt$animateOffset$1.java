package androidx.compose.animation.core;

import defpackage.al1;
import defpackage.bp8;
import defpackage.d12;
import defpackage.jja;
import defpackage.lu0;
import defpackage.pib;
import defpackage.u44;
import defpackage.vc7;
import defpackage.zs9;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 6, 0}, xi = 176)
public final class TransitionKt$animateOffset$1 extends Lambda implements u44 {
    public static final TransitionKt$animateOffset$1 INSTANCE = new TransitionKt$animateOffset$1();

    public TransitionKt$animateOffset$1() {
        super(3);
    }

    @NotNull
    public final zs9 invoke(@NotNull jja jjaVar, @Nullable al1 al1Var, int i2) {
        jjaVar.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(1623385561);
        int i3 = vc7.e;
        bp8 bp8Var = pib.a;
        zs9 zs9VarR = d12.R(3, new vc7(lu0.c(0.5f, 0.5f)));
        dVar.p(false);
        return zs9VarR;
    }

    @Override // defpackage.u44
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((jja) obj, (al1) obj2, ((Number) obj3).intValue());
    }
}
