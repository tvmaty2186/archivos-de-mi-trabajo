package com.google.ads.interactivemedia.v3.impl.data;

import androidx.annotation.NonNull;
import com.google.ads.interactivemedia.v3.internal.zzpa;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@zzpa(zza = AutoValue_IconsViewData.class)
public abstract class IconsViewData {
    @NonNull
    public static IconsViewData create(@NonNull List<IconData> list) {
        return new AutoValue_IconsViewData(list);
    }

    @NonNull
    public abstract List<IconData> icons();
}
