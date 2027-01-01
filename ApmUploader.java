package com.crazymaple.eventtracking;

import androidx.core.app.NotificationCompat;
import com.crazymaple.eventtracking.internal.UploadRetryPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.at;
import defpackage.dd1;
import defpackage.j2b;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0015\u0016B\u001b\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\r¢\u0006\u0004\b\u000b\u0010\u000fJ#\u0010\u0012\u001a\u00020\n2\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0012\u001a\u00020\n2\u001a\u0010\u0014\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00100\r¢\u0006\u0004\b\u0012\u0010\u000f¨\u0006\u0017"}, d2 = {"Lcom/crazymaple/eventtracking/ApmUploader;", "", "Lcom/crazymaple/eventtracking/ApmUploadPerformer;", "uploader", "Lcom/google/gson/Gson;", "gson", "<init>", "(Lcom/crazymaple/eventtracking/ApmUploadPerformer;Lcom/google/gson/Gson;)V", "", HandleInvocationsFromAdViewer.KEY_PAYLOAD, "Lcom/crazymaple/eventtracking/ApmUploadResponse;", "uploadJson", "(Ljava/lang/String;)Lcom/crazymaple/eventtracking/ApmUploadResponse;", "", "payloads", "(Ljava/util/List;)Lcom/crazymaple/eventtracking/ApmUploadResponse;", "", NotificationCompat.CATEGORY_EVENT, "upload", "(Ljava/util/Map;)Lcom/crazymaple/eventtracking/ApmUploadResponse;", "events", "Builder", "at", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ApmUploader {
    public static final at c = new at();
    public static final Gson d;
    public final ApmUploadPerformer a;
    public final Gson b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\n\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u0007J\u0015\u0010\f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u001a¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u001e¢\u0006\u0004\b\u001f\u0010 J\r\u0010\"\u001a\u00020!¢\u0006\u0004\b\"\u0010#¨\u0006$"}, d2 = {"Lcom/crazymaple/eventtracking/ApmUploader$Builder;", "", "<init>", "()V", "", "value", "setEndpoint", "(Ljava/lang/String;)Lcom/crazymaple/eventtracking/ApmUploader$Builder;", "setAppId", "setApmKeyId", "setApmSecret", "Lcom/crazymaple/eventtracking/ApmUploadFormat;", "setApmUploadFormat", "(Lcom/crazymaple/eventtracking/ApmUploadFormat;)Lcom/crazymaple/eventtracking/ApmUploader$Builder;", "Lcom/crazymaple/eventtracking/HeadersProvider;", "setHeadersProvider", "(Lcom/crazymaple/eventtracking/HeadersProvider;)Lcom/crazymaple/eventtracking/ApmUploader$Builder;", "Lcom/crazymaple/eventtracking/EventTrackingLogger;", "setLogger", "(Lcom/crazymaple/eventtracking/EventTrackingLogger;)Lcom/crazymaple/eventtracking/ApmUploader$Builder;", "", "setLoggingEnabled", "(Z)Lcom/crazymaple/eventtracking/ApmUploader$Builder;", "", "setRetryCount", "(I)Lcom/crazymaple/eventtracking/ApmUploader$Builder;", "", "setRetryIntervalMillis", "(J)Lcom/crazymaple/eventtracking/ApmUploader$Builder;", "setCallTimeoutMillis", "Lcom/google/gson/Gson;", "setGson", "(Lcom/google/gson/Gson;)Lcom/crazymaple/eventtracking/ApmUploader$Builder;", "Lcom/crazymaple/eventtracking/ApmUploader;", "build", "()Lcom/crazymaple/eventtracking/ApmUploader;", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {
        public String a;
        public String b;
        public String c;
        public String d;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f750h;
        public Gson l;
        public ApmUploadFormat e = ApmUploadFormat.JSON;
        public HeadersProvider f = HeadersProvider.EMPTY;
        public EventTrackingLogger g = EventTrackingLogger.NONE;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f751i = 1;
        public long j = 1000;
        public long k = 15000;

        public Builder() {
            ApmUploader.c.getClass();
            this.l = ApmUploader.d;
        }

        @NotNull
        public final ApmUploader build() {
            String str = this.a;
            String string = str != null ? StringsKt.x0(str).toString() : null;
            String str2 = string == null ? "" : string;
            if (str2.length() <= 0) {
                j2b.h("endpoint is required");
                return null;
            }
            String str3 = this.b;
            String string2 = str3 != null ? StringsKt.x0(str3).toString() : null;
            String str4 = string2 == null ? "" : string2;
            if (str4.length() <= 0) {
                j2b.h("appId is required");
                return null;
            }
            String str5 = this.c;
            String string3 = str5 != null ? StringsKt.x0(str5).toString() : null;
            String str6 = string3 == null ? "" : string3;
            if (str6.length() <= 0) {
                j2b.h("apmKeyId is required");
                return null;
            }
            String str7 = this.d;
            String string4 = str7 != null ? StringsKt.x0(str7).toString() : null;
            String str8 = string4 == null ? "" : string4;
            if (str8.length() <= 0) {
                j2b.h("apmSecret is required");
                return null;
            }
            int i2 = this.f751i;
            if (i2 < 0) {
                zg0.p("retryCount must be >= 0");
                return null;
            }
            long j = this.j;
            if (j < 0) {
                zg0.p("retryIntervalMillis must be >= 0");
                return null;
            }
            long j2 = this.k;
            if (j2 > 0) {
                return new ApmUploader(new a(ApmOkHttpEventUploader.Companion.createNormal$module_event_tracking_release$default(ApmOkHttpEventUploader.INSTANCE, str2, str4, str6, str8, this.e, this.f, this.g, this.f750h, new UploadRetryPolicy(i2, j, j2, null, null, 24, null), null, 512, null)), this.l);
            }
            zg0.p("callTimeoutMillis must be positive");
            return null;
        }

        @NotNull
        public final Builder setApmKeyId(@NotNull String value) {
            value.getClass();
            this.c = value;
            return this;
        }

        @NotNull
        public final Builder setApmSecret(@NotNull String value) {
            value.getClass();
            this.d = value;
            return this;
        }

        @NotNull
        public final Builder setApmUploadFormat(@NotNull ApmUploadFormat value) {
            value.getClass();
            this.e = value;
            return this;
        }

        @NotNull
        public final Builder setAppId(@NotNull String value) {
            value.getClass();
            this.b = value;
            return this;
        }

        @NotNull
        public final Builder setCallTimeoutMillis(long value) {
            this.k = value;
            return this;
        }

        @NotNull
        public final Builder setEndpoint(@NotNull String value) {
            value.getClass();
            this.a = value;
            return this;
        }

        @NotNull
        public final Builder setGson(@NotNull Gson value) {
            value.getClass();
            this.l = value;
            return this;
        }

        @NotNull
        public final Builder setHeadersProvider(@NotNull HeadersProvider value) {
            value.getClass();
            this.f = value;
            return this;
        }

        @NotNull
        public final Builder setLogger(@NotNull EventTrackingLogger value) {
            value.getClass();
            this.g = value;
            return this;
        }

        @NotNull
        public final Builder setLoggingEnabled(boolean value) {
            this.f750h = value;
            return this;
        }

        @NotNull
        public final Builder setRetryCount(int value) {
            this.f751i = value;
            return this;
        }

        @NotNull
        public final Builder setRetryIntervalMillis(long value) {
            this.j = value;
            return this;
        }
    }

    static {
        Gson gsonCreate = new GsonBuilder().disableHtmlEscaping().create();
        gsonCreate.getClass();
        d = gsonCreate;
    }

    public ApmUploader(@NotNull ApmUploadPerformer apmUploadPerformer, @NotNull Gson gson) {
        apmUploadPerformer.getClass();
        gson.getClass();
        this.a = apmUploadPerformer;
        this.b = gson;
    }

    @NotNull
    public final ApmUploadResponse upload(@NotNull List<? extends Map<String, ? extends Object>> events) {
        events.getClass();
        if (events.isEmpty()) {
            zg0.p("events must not be empty");
            return null;
        }
        List<? extends Map<String, ? extends Object>> list = events;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.b.toJson((Map) it.next()));
        }
        return uploadJson(arrayList);
    }

    @NotNull
    public final ApmUploadResponse uploadJson(@NotNull List<String> payloads) {
        payloads.getClass();
        if (payloads.isEmpty()) {
            zg0.p("payloads must not be empty");
            return null;
        }
        List<String> list = payloads;
        ArrayList arrayList = new ArrayList(dd1.o(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new UploadEvent(0L, (String) it.next(), 0, 0L, 0));
        }
        return this.a.upload(arrayList);
    }

    public /* synthetic */ ApmUploader(ApmUploadPerformer apmUploadPerformer, Gson gson, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(apmUploadPerformer, (i2 & 2) != 0 ? d : gson);
    }

    @NotNull
    public final ApmUploadResponse upload(@NotNull Map<String, ? extends Object> event) {
        event.getClass();
        return upload(kotlin.collections.a.b(event));
    }

    @NotNull
    public final ApmUploadResponse uploadJson(@NotNull String payload) {
        payload.getClass();
        return uploadJson(kotlin.collections.a.b(payload));
    }
}
