package com.crazymaple.eventtracking;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.tapjoy.TJKeyValueStorageKt;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.zg0;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u001dR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0004\u001a\u0004\b\t\u0010\u0006R%\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0016\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u001c\u001a\u00020\u00178\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001e"}, d2 = {"Lcom/crazymaple/eventtracking/TrackingEvent;", "", "", "a", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "name", "b", "getSubEventName", "subEventName", "", "c", "Ljava/util/Map;", "getProperties", "()Ljava/util/Map;", TrackingParamKeys.PROPERTIES, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "I", "getPriority", "()I", HandleInvocationsFromAdViewer.KEY_DOWNLOAD_PRIORITY, "", "e", "J", "getEventTimeMillis", "()J", "eventTimeMillis", "Builder", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class TrackingEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final String subEventName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Map properties;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final int priority;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final long eventTimeMillis;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00002\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ#\u0010\n\u001a\u00020\u00002\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0012¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Lcom/crazymaple/eventtracking/TrackingEvent$Builder;", "", "", "name", "<init>", "(Ljava/lang/String;)V", "value", "setSubEventName", "(Ljava/lang/String;)Lcom/crazymaple/eventtracking/TrackingEvent$Builder;", "", "setProperties", "(Ljava/util/Map;)Lcom/crazymaple/eventtracking/TrackingEvent$Builder;", TJKeyValueStorageKt.KEY, "putProperty", "(Ljava/lang/String;Ljava/lang/Object;)Lcom/crazymaple/eventtracking/TrackingEvent$Builder;", "", "setPriority", "(I)Lcom/crazymaple/eventtracking/TrackingEvent$Builder;", "", "setEventTimeMillis", "(J)Lcom/crazymaple/eventtracking/TrackingEvent$Builder;", "Lcom/crazymaple/eventtracking/TrackingEvent;", "build", "()Lcom/crazymaple/eventtracking/TrackingEvent;", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {
        public final String a;
        public String b;
        public Map c;
        public int d;
        public long e;

        public Builder(@NotNull String str) {
            str.getClass();
            this.a = str;
            this.c = kotlin.collections.b.d();
            this.e = System.currentTimeMillis();
        }

        @NotNull
        public final TrackingEvent build() {
            String string;
            String string2 = StringsKt.x0(this.a).toString();
            if (string2.length() <= 0) {
                zg0.p("event name must not be blank");
                return null;
            }
            String str = this.b;
            String str2 = (str == null || (string = StringsKt.x0(str).toString()) == null || string.length() <= 0) ? null : string;
            Map mapUnmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(this.c));
            mapUnmodifiableMap.getClass();
            return new TrackingEvent(string2, str2, mapUnmodifiableMap, this.d, this.e, null);
        }

        @NotNull
        public final Builder putProperty(@NotNull String key, @Nullable Object value) {
            key.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap(this.c);
            linkedHashMap.put(key, value);
            this.c = linkedHashMap;
            return this;
        }

        @NotNull
        public final Builder setEventTimeMillis(long value) {
            if (value >= 0) {
                this.e = value;
                return this;
            }
            zg0.p("eventTimeMillis must be non-negative");
            return null;
        }

        @NotNull
        public final Builder setPriority(int value) {
            if (value >= 0) {
                this.d = value;
                return this;
            }
            zg0.p("priority must be non-negative");
            return null;
        }

        @NotNull
        public final Builder setProperties(@NotNull Map<String, ? extends Object> value) {
            value.getClass();
            this.c = new LinkedHashMap(value);
            return this;
        }

        @NotNull
        public final Builder setSubEventName(@Nullable String value) {
            this.b = value;
            return this;
        }
    }

    public TrackingEvent(String str, String str2, Map map, int i2, long j, DefaultConstructorMarker defaultConstructorMarker) {
        this.name = str;
        this.subEventName = str2;
        this.properties = map;
        this.priority = i2;
        this.eventTimeMillis = j;
    }

    public final long getEventTimeMillis() {
        return this.eventTimeMillis;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getPriority() {
        return this.priority;
    }

    @NotNull
    public final Map<String, Object> getProperties() {
        return this.properties;
    }

    @Nullable
    public final String getSubEventName() {
        return this.subEventName;
    }
}
