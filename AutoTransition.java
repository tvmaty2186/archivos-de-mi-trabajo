package androidx.transition;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class AutoTransition extends TransitionSet {
    public AutoTransition() {
        S();
    }

    public final void S() {
        R(1);
        N(new Fade(2));
        ChangeBounds changeBounds = new ChangeBounds();
        changeBounds.F = false;
        N(changeBounds);
        N(new Fade(1));
    }

    public AutoTransition(@NonNull Context context, @NonNull AttributeSet attributeSet) {
        super(context, attributeSet);
        S();
    }
}
