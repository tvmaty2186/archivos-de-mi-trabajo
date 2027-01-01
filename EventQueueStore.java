package com.crazymaple.eventtracking.internal.db;

import androidx.core.app.NotificationCompat;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\b\u0010\b\u001a\u00020\u0003H&J\u0016\u0010\t\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0007H&J\u0016\u0010\r\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000bH&J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\u0011\u001a\u00020\u0003H&¨\u0006\u0012"}, d2 = {"Lcom/crazymaple/eventtracking/internal/db/EventQueueStore;", "", "count", "", "deleteByIds", "ids", "", "", "downgradeAllImmediate", "downgradeAndIncrementRetries", "findById", "Lcom/crazymaple/eventtracking/internal/db/QueuedEvent;", "id", "incrementRetries", "insert", NotificationCompat.CATEGORY_EVENT, "nextNormal", "limit", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface EventQueueStore {
    int count();

    int deleteByIds(@NotNull List<Long> ids);

    int downgradeAllImmediate();

    int downgradeAndIncrementRetries(@NotNull List<Long> ids);

    @Nullable
    QueuedEvent findById(long id);

    int incrementRetries(@NotNull List<Long> ids);

    long insert(@NotNull QueuedEvent event);

    @NotNull
    List<QueuedEvent> nextNormal(int limit);
}
