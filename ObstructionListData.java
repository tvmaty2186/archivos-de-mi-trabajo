package com.google.ads.interactivemedia.v3.impl.data;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.api.FriendlyObstruction;
import com.google.ads.interactivemedia.v3.api.FriendlyObstructionPurpose;
import com.google.ads.interactivemedia.v3.internal.zzpa;
import com.google.ads.interactivemedia.v3.internal.zzqu;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_ObstructionListData.class)
public abstract class ObstructionListData {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class Builder {
        @NonNull
        public abstract ObstructionListData build();

        @NonNull
        public Builder friendlyObstructions(@NonNull Collection<FriendlyObstruction> collection) {
            ArrayList arrayList = new ArrayList();
            for (FriendlyObstruction friendlyObstruction : collection) {
                arrayList.add(ObstructionData.builder().view(friendlyObstruction.getView()).purpose(friendlyObstruction.getPurpose()).detailedReason(friendlyObstruction.getDetailedReason()).build());
            }
            return obstructions(arrayList);
        }

        @NonNull
        public abstract Builder obstructions(@NonNull List<ObstructionData> list);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @zzpa(zza = AutoValue_ObstructionListData_ObstructionData.class)
    public static abstract class ObstructionData {

        /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
        public static abstract class Builder {
            @NonNull
            public abstract Builder attached(boolean z);

            @NonNull
            public abstract Builder bounds(@NonNull BoundingRectData boundingRectData);

            @NonNull
            public abstract ObstructionData build();

            @NonNull
            public abstract Builder detailedReason(@Nullable String str);

            @NonNull
            public abstract Builder hidden(boolean z);

            @NonNull
            public abstract Builder purpose(@NonNull FriendlyObstructionPurpose friendlyObstructionPurpose);

            @NonNull
            public abstract Builder type(@NonNull String str);

            public Builder view(View view) {
                return attached(view.isAttachedToWindow()).bounds(BoundingRectData.builder().locationOnScreenOfView(view).build()).hidden(!view.isShown()).type(view.getClass().getCanonicalName());
            }
        }

        @NonNull
        public static Builder builder() {
            return new AutoValue_ObstructionListData_ObstructionData.Builder();
        }

        public abstract boolean attached();

        public abstract BoundingRectData bounds();

        @Nullable
        public abstract String detailedReason();

        public abstract boolean hidden();

        public abstract FriendlyObstructionPurpose purpose();

        public abstract String type();
    }

    @NonNull
    public static Builder builder() {
        return new AutoValue_ObstructionListData.Builder();
    }

    public abstract zzqu<ObstructionData> obstructions();
}
