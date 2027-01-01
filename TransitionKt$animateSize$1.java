package androidx.compose.animation.core;

import defpackage.al1;
import defpackage.bp8;
import defpackage.bxb;
import defpackage.d12;
import defpackage.jja;
import defpackage.mm9;
import defpackage.pib;
import defpackage.u44;
import defpackage.zs9;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(k = 3, mv = {1, 6, 0}, xi = 176)
public final class TransitionKt$animateSize$1 extends Lambda implements u44 {
    public static final TransitionKt$animateSize$1 INSTANCE = new TransitionKt$animateSize$1();

    public TransitionKt$animateSize$1() {
        super(3);
    }

    @NotNull
    public final zs9 invoke(@NotNull jja jjaVar, @Nullable al1 al1Var, int i2) {
        jjaVar.getClass();
        androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
        dVar.O(-1607152761);
        int i3 = mm9.d;
        bp8 bp8Var = pib.a;
        zs9 zs9VarR = d12.R(3, new mm9(bxb.b(0.5f, 0.5f)));
        dVar.p(false);
        return zs9VarR;
    }

    @Override // defpackage.u44
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((jja) obj, (al1) obj2, ((Number) obj3).intValue());
    }
}
