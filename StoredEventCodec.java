package com.crazymaple.eventtracking.internal;

import androidx.core.app.NotificationCompat;
import com.crazymaple.eventtracking.TrackingEvent;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J&\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007H&J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0003H&J\u001a\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0001H&¨\u0006\r"}, d2 = {"Lcom/crazymaple/eventtracking/internal/StoredEventCodec;", "", "encode", "", NotificationCompat.CATEGORY_EVENT, "Lcom/crazymaple/eventtracking/TrackingEvent;", "commonProperties", "", "isValidObject", "", HandleInvocationsFromAdViewer.KEY_PAYLOAD, "repairUserId", "currentUserId", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface StoredEventCodec {
    @NotNull
    String encode(@NotNull TrackingEvent event, @NotNull Map<String, ? extends Object> commonProperties);

    boolean isValidObject(@NotNull String payload);

    @NotNull
    String repairUserId(@NotNull String payload, @Nullable Object currentUserId);
}
