package defpackage;

import android.view.View;
import androidx.fragment.app.SpecialEffectsController$Operation$State;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class ir9 {
    public static SpecialEffectsController$Operation$State a(View view) {
        view.getClass();
        return (view.getAlpha() == 0.0f && view.getVisibility() == 0) ? SpecialEffectsController$Operation$State.INVISIBLE : b(view.getVisibility());
    }

    public static SpecialEffectsController$Operation$State b(int i2) {
        if (i2 == 0) {
            return SpecialEffectsController$Operation$State.VISIBLE;
        }
        if (i2 == 4) {
            return SpecialEffectsController$Operation$State.INVISIBLE;
        }
        if (i2 == 8) {
            return SpecialEffectsController$Operation$State.GONE;
        }
        zg0.p(dv9.h("Unknown visibility ", i2));
        return null;
    }
}
