package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.internal.zzpa;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_PauseAdData.class)
public abstract class PauseAdData {
    private String pauseAdId = "";

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class Builder {
        private String pauseAdId = "";

        public abstract PauseAdData autoBuild();

        @NonNull
        public PauseAdData build() {
            PauseAdData pauseAdDataAutoBuild = autoBuild();
            pauseAdDataAutoBuild.zza(this.pauseAdId);
            return pauseAdDataAutoBuild;
        }

        @NonNull
        public abstract Builder setClickThroughUrl(@NonNull String str);

        @NonNull
        public abstract Builder setFadeDuration(double d);

        @NonNull
        public abstract Builder setHeight(int i2);

        @NonNull
        public Builder setPauseAdId(@NonNull String str) {
            this.pauseAdId = str;
            return this;
        }

        @NonNull
        public abstract Builder setScaleTolerance(double d);

        @NonNull
        public abstract Builder setSrc(@NonNull String str);

        @NonNull
        public abstract Builder setType(@NonNull AdViewData.Type type);

        @NonNull
        public abstract Builder setUseMask(boolean z);

        @NonNull
        public abstract Builder setWidth(int i2);
    }

    @NonNull
    public static Builder builder() {
        return new AutoValue_PauseAdData.Builder();
    }

    @NonNull
    public abstract String clickThroughUrl();

    public abstract double fadeDuration();

    public abstract int height();

    @NonNull
    public String pauseAdId() {
        return this.pauseAdId;
    }

    public abstract double scaleTolerance();

    @NonNull
    public abstract String src();

    @Nullable
    public abstract AdViewData.Type type();

    public abstract boolean useMask();

    public abstract int width();

    public final /* synthetic */ void zza(String str) {
        this.pauseAdId = str;
    }
}
