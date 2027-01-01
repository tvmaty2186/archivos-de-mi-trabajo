package com.google.ads.interactivemedia.v3.api;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public interface FriendlyObstruction {
    @Nullable
    String getDetailedReason();

    @NonNull
    FriendlyObstructionPurpose getPurpose();

    @NonNull
    View getView();
}
