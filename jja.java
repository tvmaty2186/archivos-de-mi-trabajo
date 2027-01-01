package defpackage;

import androidx.compose.animation.EnterExitState;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public interface jja {
    default boolean a(EnterExitState enterExitState, EnterExitState enterExitState2) {
        kja kjaVar = (kja) this;
        return Intrinsics.b(enterExitState, kjaVar.a) && Intrinsics.b(enterExitState2, kjaVar.b);
    }
}
