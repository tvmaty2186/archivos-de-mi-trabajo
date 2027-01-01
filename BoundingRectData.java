package com.google.ads.interactivemedia.v3.impl.data;

import android.view.View;
import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.internal.zzpa;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_BoundingRectData.class)
public abstract class BoundingRectData {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class Builder {
        @NonNull
        public abstract BoundingRectData build();

        @NonNull
        public abstract Builder height(int i2);

        @NonNull
        public abstract Builder left(int i2);

        @NonNull
        public Builder locationOnScreenOfView(@NonNull View view) {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            return left(iArr[0]).top(iArr[1]).height(view.getHeight()).width(view.getWidth());
        }

        @NonNull
        public abstract Builder top(int i2);

        @NonNull
        public abstract Builder width(int i2);
    }

    @NonNull
    public static Builder builder() {
        return new AutoValue_BoundingRectData.Builder();
    }

    public abstract int height();

    public abstract int left();

    public abstract int top();

    public abstract int width();
}
