package defpackage;

import androidx.compose.animation.core.AnimationEndReason;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class bo {
    public final fo a;
    public final AnimationEndReason b;

    public bo(fo foVar, AnimationEndReason animationEndReason) {
        foVar.getClass();
        animationEndReason.getClass();
        this.a = foVar;
        this.b = animationEndReason;
    }

    public final String toString() {
        return "AnimationResult(endReason=" + this.b + ", endState=" + this.a + ')';
    }
}
