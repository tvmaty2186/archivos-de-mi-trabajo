package com.crazymaple.eventtracking.internal;

import android.util.Log;
import com.crazymaple.eventtracking.EventTrackingLogger;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001J1\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/crazymaple/eventtracking/internal/EventTrackingLog;", "", "", TJAdUnitConstants.String.ENABLED, "Lcom/crazymaple/eventtracking/EventTrackingLogger;", "logger", "", "message", "", "error", "", "write", "(ZLcom/crazymaple/eventtracking/EventTrackingLogger;Ljava/lang/String;Ljava/lang/Throwable;)V", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EventTrackingLog {

    @NotNull
    public static final EventTrackingLog INSTANCE = new EventTrackingLog();

    public static /* synthetic */ void write$default(EventTrackingLog eventTrackingLog, boolean z, EventTrackingLogger eventTrackingLogger, String str, Throwable th, int i2, Object obj) {
        if ((i2 & 8) != 0) {
            th = null;
        }
        eventTrackingLog.write(z, eventTrackingLogger, str, th);
    }

    public final void write(boolean enabled, @NotNull EventTrackingLogger logger, @NotNull String message, @Nullable Throwable error) {
        logger.getClass();
        message.getClass();
        if (enabled) {
            try {
                if (error == null) {
                    EventTrackingLogger.Companion companion = EventTrackingLogger.INSTANCE;
                } else {
                    Log.e(EventTrackingLogger.LOGCAT_TAG, message, error);
                }
            } catch (RuntimeException unused) {
            }
            try {
                logger.log(message, error);
            } catch (Exception unused2) {
            }
        }
    }
}
