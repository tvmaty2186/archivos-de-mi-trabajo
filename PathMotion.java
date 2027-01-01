package androidx.transition;

import android.content.Context;
import android.graphics.Path;
import android.util.AttributeSet;
import androidx.annotation.NonNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class PathMotion {
    public PathMotion(@NonNull Context context, @NonNull AttributeSet attributeSet) {
    }

    public abstract Path a(float f, float f2, float f3, float f4);
}
