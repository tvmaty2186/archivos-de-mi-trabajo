package com.crazymaple.apm.crash.internal.engine.ndk;

import com.crazymaple.apm.crash.internal.engine.BreadcrumbType;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TJKeyValueStorageKt;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0019\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JY\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\fH\u0086 J)\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\fH\u0086 J&\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0001J)\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u00072\u0006\u0010\u001c\u001a\u00020\u0001H\u0082 J\t\u0010\u001d\u001a\u00020\u0005H\u0082 J\u0011\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020 H\u0086 J!\u0010!\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0007H\u0086 J!\u0010$\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010#\u001a\u00020%H\u0086 J!\u0010&\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u000eH\u0086 J!\u0010'\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0007H\u0086 J\t\u0010(\u001a\u00020\u0005H\u0086 J\t\u0010)\u001a\u00020\u0005H\u0086 J\u0011\u0010*\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u0007H\u0086 J\u0019\u0010+\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0086 J\t\u0010,\u001a\u00020\u0005H\u0086 J\u0011\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020\u0007H\u0086 J\u0013\u0010/\u001a\u00020\u00052\b\u00100\u001a\u0004\u0018\u00010\u0007H\u0086 J\u0019\u00101\u001a\u00020\u00052\u0006\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u0007H\u0086 J\u0011\u00104\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u000eH\u0086 J\u0011\u00106\u001a\u00020\u00052\u0006\u00107\u001a\u00020\u0007H\u0086 J\u0011\u00108\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u0007H\u0086 J\u0011\u0010:\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u0007H\u0086 J\u0011\u0010;\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u0007H\u0086 J\u0019\u0010<\u001a\u00020\u00052\u0006\u00109\u001a\u00020\u000e2\u0006\u0010=\u001a\u00020\u0007H\u0086 J\t\u0010>\u001a\u00020?H\u0086 J\u001b\u0010@\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u00072\b\u0010A\u001a\u0004\u0018\u00010\u0007H\u0086 J\u0011\u0010B\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0007H\u0086 J\t\u0010C\u001a\u00020\u0005H\u0086 J\t\u0010D\u001a\u00020\u0005H\u0086 J\u001d\u0010E\u001a\u00020\u00052\u0012\u0010F\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f0GH\u0086 J\u0011\u0010H\u001a\u00020\u00052\u0006\u0010I\u001a\u00020\u0007H\u0086 J\u0011\u0010J\u001a\u00020\u00052\u0006\u0010I\u001a\u00020\u0007H\u0086 J\u0017\u0010K\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f\u0018\u00010GH\u0086 J\u0017\u0010L\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e\u0018\u00010GH\u0086 J\u0011\u0010M\u001a\u00020\u00052\u0006\u0010N\u001a\u00020\u0007H\u0086 J\u0011\u0010O\u001a\u00020\u00052\u0006\u0010P\u001a\u00020\u000eH\u0086 ¨\u0006Q"}, d2 = {"Lcom/crazymaple/apm/crash/internal/engine/ndk/NativeBridge;", "", "<init>", "()V", "install", "", "apiKey", "", "reportingDirectory", "lastRunInfoPath", "eventUUID", "consecutiveLaunchCrashes", "", "autoDetectNdkCrashes", "", "apiLevel", "is32bit", "threadSendPolicy", "maxBreadcrumbs", "startedSession", "sessionID", TJKeyValueStorageKt.KEY, "handledCount", "unhandledCount", "addBreadcrumb", "name", "type", "timestamp", TtmlNode.TAG_METADATA, "synchronizeState", "reportOutOfMemory", "oom", "Ljava/lang/OutOfMemoryError;", "addMetadataString", "tab", "value", "addMetadataDouble", "", "addMetadataBoolean", "addMetadataOpaque", "addHandledEvent", "addUnhandledEvent", "clearMetadataTab", "removeMetadata", "pausedSession", "updateContext", "context", "updateGroupingDiscriminator", "groupingDiscriminator", "updateInForeground", "inForeground", "activityName", "updateIsLaunching", "isLaunching", "updateOrientation", TJAdUnitConstants.String.ORIENTATION, "updateUserId", "newValue", "updateUserEmail", "updateUserName", "updateLowMemory", "memoryTrimLevelDescription", "getSignalUnwindStackFunction", "", "addFeatureFlag", "variant", "clearFeatureFlag", "clearFeatureFlags", "refreshSymbolTable", "initCallbackCounts", "counts", "", "notifyAddCallback", "callback", "notifyRemoveCallback", "getCurrentCallbackSetCounts", "getCurrentNativeApiCallUsage", "setStaticJsonData", "data", "setInternalMetricsEnabled", TJAdUnitConstants.String.ENABLED, "observability-crash"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class NativeBridge {
    private final native void addBreadcrumb(String name, int type, String timestamp, Object metadata);

    private final native void synchronizeState();

    public final void addBreadcrumb(@NotNull String name, @NotNull String type, @NotNull String timestamp, @NotNull Object metadata) {
        Object next;
        name.getClass();
        type.getClass();
        timestamp.getClass();
        metadata.getClass();
        Iterator<E> it = BreadcrumbType.getEntries().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.b(((BreadcrumbType) next).getType(), type));
        BreadcrumbType breadcrumbType = (BreadcrumbType) next;
        if (breadcrumbType == null) {
            breadcrumbType = BreadcrumbType.MANUAL;
        }
        addBreadcrumb(name, breadcrumbType.ordinal(), timestamp, metadata);
    }

    public final native void addFeatureFlag(@NotNull String name, @Nullable String variant);

    public final native void addHandledEvent();

    public final native void addMetadataBoolean(@NotNull String tab, @NotNull String key, boolean value);

    public final native void addMetadataDouble(@NotNull String tab, @NotNull String key, double value);

    public final native void addMetadataOpaque(@NotNull String tab, @NotNull String key, @NotNull String value);

    public final native void addMetadataString(@NotNull String tab, @NotNull String key, @NotNull String value);

    public final native void addUnhandledEvent();

    public final native void clearFeatureFlag(@NotNull String name);

    public final native void clearFeatureFlags();

    public final native void clearMetadataTab(@NotNull String tab);

    @Nullable
    public final native Map<String, Integer> getCurrentCallbackSetCounts();

    @Nullable
    public final native Map<String, Boolean> getCurrentNativeApiCallUsage();

    public final native long getSignalUnwindStackFunction();

    public final native void initCallbackCounts(@NotNull Map<String, Integer> counts);

    public final native void install(@NotNull String apiKey, @NotNull String reportingDirectory, @NotNull String lastRunInfoPath, @NotNull String eventUUID, int consecutiveLaunchCrashes, boolean autoDetectNdkCrashes, int apiLevel, boolean is32bit, int threadSendPolicy, int maxBreadcrumbs);

    public final native void notifyAddCallback(@NotNull String callback);

    public final native void notifyRemoveCallback(@NotNull String callback);

    public final native void pausedSession();

    public final native void refreshSymbolTable();

    public final native void removeMetadata(@NotNull String tab, @NotNull String key);

    public final native void reportOutOfMemory(@NotNull OutOfMemoryError oom);

    public final native void setInternalMetricsEnabled(boolean enabled);

    public final native void setStaticJsonData(@NotNull String data);

    public final native void startedSession(@NotNull String sessionID, @NotNull String key, int handledCount, int unhandledCount);

    public final native void updateContext(@NotNull String context);

    public final native void updateGroupingDiscriminator(@Nullable String groupingDiscriminator);

    public final native void updateInForeground(boolean inForeground, @NotNull String activityName);

    public final native void updateIsLaunching(boolean isLaunching);

    public final native void updateLowMemory(boolean newValue, @NotNull String memoryTrimLevelDescription);

    public final native void updateOrientation(@NotNull String orientation);

    public final native void updateUserEmail(@NotNull String newValue);

    public final native void updateUserId(@NotNull String newValue);

    public final native void updateUserName(@NotNull String newValue);
}
