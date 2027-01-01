package com.crazymaple.eventtracking;

import android.content.Context;
import androidx.core.app.NotificationCompat;
import com.crazymaple.eventtracking.internal.ApmJsonCodec;
import com.crazymaple.eventtracking.internal.EventChannelRuntime;
import com.crazymaple.eventtracking.internal.EventJsonCodec;
import com.crazymaple.eventtracking.internal.EventTrackingLog;
import com.crazymaple.eventtracking.internal.StoredEventCodec;
import com.crazymaple.eventtracking.internal.TrackingChannel;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.crazymaple.eventtracking.internal.db.QueuedEvent;
import com.crazymaple.eventtracking.internal.db.RoomDatabaseCoordinatorRegistry;
import defpackage.dd1;
import defpackage.ff2;
import defpackage.gm1;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.ld2;
import defpackage.oc;
import defpackage.qo2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\f\u0010\u000bJ\r\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u000eJ\u0019\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0010\u0010\u000bJ\u000f\u0010\u0011\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u000eJ\u0019\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0012\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/crazymaple/eventtracking/EventTrackingClient;", "", "Lcom/crazymaple/eventtracking/TrackingEvent;", NotificationCompat.CATEGORY_EVENT, "Lcom/crazymaple/eventtracking/TrackingCallback;", "callback", "", "track", "(Lcom/crazymaple/eventtracking/TrackingEvent;Lcom/crazymaple/eventtracking/TrackingCallback;)V", "trackPerformance", "flush", "(Lcom/crazymaple/eventtracking/TrackingCallback;)V", "flushPerformance", "resumeAutoFlush", "()V", "pauseAutoFlush", "awaitReady", "close", "closeAsync", "Companion", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EventTrackingClient {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;
    public static final ExecutorService q;
    public final EventTrackingConfig a;
    public final RoomDatabaseCoordinatorRegistry.Lease b;
    public final ExecutorService c;
    public final StoredEventCodec d;
    public final EventJsonCodec e;
    public final CountDownLatch f;
    public final AtomicBoolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f752h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f753i;
    public volatile boolean j;
    public Throwable k;
    public volatile Exception l;
    public final DynamicRoomEventStore m;
    public final DynamicRoomEventStore n;
    public final EventChannelRuntime o;
    public final EventChannelRuntime p;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\u000b\u001a\n \n*\u0004\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/crazymaple/eventtracking/EventTrackingClient$Companion;", "", "Landroid/content/Context;", "context", "Lcom/crazymaple/eventtracking/EventTrackingConfig;", "config", "Lcom/crazymaple/eventtracking/EventTrackingClient;", "create", "(Landroid/content/Context;Lcom/crazymaple/eventtracking/EventTrackingConfig;)Lcom/crazymaple/eventtracking/EventTrackingClient;", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "CLOSE_EXECUTOR", "Ljava/util/concurrent/ExecutorService;", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static final ThreadFactory access$namedThreadFactory(Companion companion, String str) {
            companion.getClass();
            return new gm1(1, str);
        }

        @NotNull
        public final EventTrackingClient create(@NotNull Context context, @NotNull EventTrackingConfig config) throws Exception {
            context.getClass();
            config.getClass();
            context.getApplicationContext();
            RoomDatabaseCoordinatorRegistry.Lease leaseAcquire = RoomDatabaseCoordinatorRegistry.INSTANCE.acquire(config.getRoomDatabase());
            try {
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new gm1(1, "event-tracking-db"));
                executorServiceNewSingleThreadExecutor.getClass();
                return new EventTrackingClient(config, leaseAcquire, executorServiceNewSingleThreadExecutor, null);
            } catch (Exception e) {
                leaseAcquire.close();
                throw e;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TrackingChannel.values().length];
            try {
                iArr[TrackingChannel.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TrackingChannel.PERFORMANCE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        q = Executors.newCachedThreadPool(Companion.access$namedThreadFactory(companion, "event-tracking-close"));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public EventTrackingClient(EventTrackingConfig eventTrackingConfig, RoomDatabaseCoordinatorRegistry.Lease lease, ExecutorService executorService, DefaultConstructorMarker defaultConstructorMarker) {
        EventChannelRuntime eventChannelRuntimeC;
        this.a = eventTrackingConfig;
        this.b = lease;
        this.c = executorService;
        int i2 = 1;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        StoredEventCodec apmJsonCodec = eventTrackingConfig.getIsAPMStyle() ? new ApmJsonCodec(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0) : new EventJsonCodec(0 == true ? 1 : 0, i2, 0 == true ? 1 : 0);
        this.d = apmJsonCodec;
        EventJsonCodec eventJsonCodec = new EventJsonCodec(objArr2 == true ? 1 : 0, i2, objArr == true ? 1 : 0);
        this.e = eventJsonCodec;
        this.f = new CountDownLatch(1);
        this.g = new AtomicBoolean(false);
        this.f752h = new Object();
        this.f753i = new ArrayList();
        DynamicRoomEventStore dynamicRoomEventStore = new DynamicRoomEventStore(eventTrackingConfig.getRoomDatabase(), eventTrackingConfig.getNormalTableName());
        this.m = dynamicRoomEventStore;
        DynamicRoomEventStore dynamicRoomEventStore2 = eventTrackingConfig.getPerformanceUploader() != null ? new DynamicRoomEventStore(eventTrackingConfig.getRoomDatabase(), eventTrackingConfig.getPerformanceTableName()) : null;
        this.n = dynamicRoomEventStore2;
        DynamicRoomEventStore dynamicRoomEventStore3 = dynamicRoomEventStore2;
        this.o = c(TrackingChannel.NORMAL, dynamicRoomEventStore, eventTrackingConfig.getUploader(), apmJsonCodec, eventTrackingConfig.getBatchSize(), eventTrackingConfig.getMaxBatchRounds(), eventTrackingConfig.getMaxImmediateConcurrency(), eventTrackingConfig.getFlushIntervalMillis(), lease.getUploadLocks().getNormal());
        if (dynamicRoomEventStore3 != null) {
            TrackingChannel trackingChannel = TrackingChannel.PERFORMANCE;
            EventUploader performanceUploader = eventTrackingConfig.getPerformanceUploader();
            if (performanceUploader == null) {
                j2b.h("Required value was null.");
                throw null;
            }
            eventChannelRuntimeC = c(trackingChannel, dynamicRoomEventStore3, performanceUploader, eventJsonCodec, eventTrackingConfig.getPerformanceBatchSize(), eventTrackingConfig.getPerformanceMaxBatchRounds(), eventTrackingConfig.getPerformanceMaxImmediateConcurrency(), eventTrackingConfig.getPerformanceFlushIntervalMillis(), lease.getUploadLocks().getPerformance());
        } else {
            eventChannelRuntimeC = null;
        }
        this.p = eventChannelRuntimeC;
        StringBuilder sb = new StringBuilder("SDK 初始化：普通表=");
        sb.append(eventTrackingConfig.getNormalTableName());
        sb.append("，性能表=");
        sb.append(eventTrackingConfig.getPerformanceTableName());
        sb.append("，性能通道=");
        sb.append(eventChannelRuntimeC == null ? "关闭" : "开启");
        e(sb.toString(), null);
        executorService.execute(new Runnable() { // from class: com.crazymaple.eventtracking.c
            @Override // java.lang.Runnable
            public final void run() {
                final EventTrackingClient eventTrackingClient = this.a;
                EventTrackingClient.Companion companion = EventTrackingClient.INSTANCE;
                try {
                    try {
                        ReentrantReadWriteLock normal = eventTrackingClient.b.getUploadLocks().getNormal();
                        Function0<Integer> function0 = new Function0<Integer>() { // from class: com.crazymaple.eventtracking.EventTrackingClient$1$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            @NotNull
                            public final Integer invoke() {
                                eventTrackingClient.m.initialize();
                                return Integer.valueOf(eventTrackingClient.m.downgradeAllImmediate());
                            }
                        };
                        ReentrantReadWriteLock.WriteLock writeLock = normal.writeLock();
                        writeLock.lock();
                        try {
                            function0.invoke();
                            writeLock.unlock();
                            final DynamicRoomEventStore dynamicRoomEventStore4 = eventTrackingClient.n;
                            if (dynamicRoomEventStore4 != null) {
                                ReentrantReadWriteLock performance = eventTrackingClient.b.getUploadLocks().getPerformance();
                                Function0<Integer> function1 = new Function0<Integer>() { // from class: com.crazymaple.eventtracking.EventTrackingClient$1$2$1
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    @NotNull
                                    public final Integer invoke() {
                                        dynamicRoomEventStore4.initialize();
                                        return Integer.valueOf(dynamicRoomEventStore4.downgradeAllImmediate());
                                    }
                                };
                                ReentrantReadWriteLock.WriteLock writeLock2 = performance.writeLock();
                                writeLock2.lock();
                                try {
                                    Object objInvoke = function1.invoke();
                                    writeLock2.unlock();
                                    ((Number) objInvoke).intValue();
                                } catch (Throwable th) {
                                    writeLock2.unlock();
                                    throw th;
                                }
                            }
                            eventTrackingClient.e("SDK 初始化任务完成", null);
                            eventTrackingClient.f.countDown();
                        } catch (Throwable th2) {
                            writeLock.unlock();
                            throw th2;
                        }
                    } catch (Exception e) {
                        eventTrackingClient.l = e;
                        eventTrackingClient.e("Event tracking initialization failed", e);
                    }
                } catch (Throwable th3) {
                    eventTrackingClient.f.countDown();
                    throw th3;
                }
            }
        });
    }

    public static final void access$notifySuccess(EventTrackingClient eventTrackingClient, TrackingCallback trackingCallback) {
        eventTrackingClient.getClass();
        eventTrackingClient.d(new EventTrackingClient$notifySuccess$1(trackingCallback, eventTrackingClient));
    }

    public static final List access$prepareUploadEvents(EventTrackingClient eventTrackingClient, TrackingChannel trackingChannel, StoredEventCodec storedEventCodec, List list) {
        Object obj = eventTrackingClient.a(trackingChannel).get(TrackingParamKeys.APP_USER_ID);
        List<UploadEvent> list2 = list;
        ArrayList arrayList = new ArrayList(dd1.o(list2, 10));
        for (UploadEvent uploadEvent : list2) {
            arrayList.add(UploadEvent.copy$default(uploadEvent, 0L, storedEventCodec.repairUserId(uploadEvent.getPayloadJson(), obj), 0, 0L, 0, 29, null));
        }
        return arrayList;
    }

    public static /* synthetic */ void awaitReady$default(EventTrackingClient eventTrackingClient, TrackingCallback trackingCallback, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            trackingCallback = TrackingCallback.NONE;
        }
        eventTrackingClient.awaitReady(trackingCallback);
    }

    public static /* synthetic */ void closeAsync$default(EventTrackingClient eventTrackingClient, TrackingCallback trackingCallback, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            trackingCallback = TrackingCallback.NONE;
        }
        eventTrackingClient.closeAsync(trackingCallback);
    }

    @NotNull
    public static final EventTrackingClient create(@NotNull Context context, @NotNull EventTrackingConfig eventTrackingConfig) {
        return INSTANCE.create(context, eventTrackingConfig);
    }

    public static /* synthetic */ void flush$default(EventTrackingClient eventTrackingClient, TrackingCallback trackingCallback, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            trackingCallback = TrackingCallback.NONE;
        }
        eventTrackingClient.flush(trackingCallback);
    }

    public static /* synthetic */ void flushPerformance$default(EventTrackingClient eventTrackingClient, TrackingCallback trackingCallback, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            trackingCallback = TrackingCallback.NONE;
        }
        eventTrackingClient.flushPerformance(trackingCallback);
    }

    public static /* synthetic */ void track$default(EventTrackingClient eventTrackingClient, TrackingEvent trackingEvent, TrackingCallback trackingCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            trackingCallback = TrackingCallback.NONE;
        }
        eventTrackingClient.track(trackingEvent, trackingCallback);
    }

    public static /* synthetic */ void trackPerformance$default(EventTrackingClient eventTrackingClient, TrackingEvent trackingEvent, TrackingCallback trackingCallback, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            trackingCallback = TrackingCallback.NONE;
        }
        eventTrackingClient.trackPerformance(trackingEvent, trackingCallback);
    }

    public final LinkedHashMap a(TrackingChannel trackingChannel) {
        CommonPropertiesProvider normalCommonPropertiesProvider;
        EventTrackingConfig eventTrackingConfig = this.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap(eventTrackingConfig.getCommonPropertiesProvider().getProperties());
        int i2 = WhenMappings.$EnumSwitchMapping$0[trackingChannel.ordinal()];
        if (i2 == 1) {
            normalCommonPropertiesProvider = eventTrackingConfig.getNormalCommonPropertiesProvider();
        } else {
            if (i2 != 2) {
                l2c.g();
                return null;
            }
            normalCommonPropertiesProvider = eventTrackingConfig.getPerformanceCommonPropertiesProvider();
        }
        linkedHashMap.putAll(normalCommonPropertiesProvider.getProperties());
        return linkedHashMap;
    }

    public final void awaitReady(@NotNull final TrackingCallback callback) {
        callback.getClass();
        if (this.g.get()) {
            f(callback, new IllegalStateException("EventTrackingClient is closed"));
            return;
        }
        try {
            this.c.execute(new Runnable() { // from class: com.crazymaple.eventtracking.d
                @Override // java.lang.Runnable
                public final void run() {
                    EventTrackingClient eventTrackingClient = this.a;
                    TrackingCallback trackingCallback = callback;
                    EventTrackingClient.Companion companion = EventTrackingClient.INSTANCE;
                    trackingCallback.getClass();
                    try {
                        eventTrackingClient.f.await();
                        Exception exc = eventTrackingClient.l;
                        if (exc != null) {
                            throw exc;
                        }
                        eventTrackingClient.d(new EventTrackingClient$notifySuccess$1(trackingCallback, eventTrackingClient));
                    } catch (Throwable th) {
                        eventTrackingClient.f(trackingCallback, th);
                    }
                }
            });
        } catch (RejectedExecutionException e) {
            f(callback, new IllegalStateException("EventTrackingClient is closed", e));
        }
    }

    public final void b(Throwable th) {
        List listQ0;
        synchronized (this.f752h) {
            this.k = th;
            this.j = true;
            listQ0 = CollectionsKt.q0(this.f753i);
            this.f753i.clear();
        }
        Iterator it = listQ0.iterator();
        while (it.hasNext()) {
            q.execute(new e(this, (TrackingCallback) it.next(), th));
        }
    }

    public final EventChannelRuntime c(final TrackingChannel trackingChannel, DynamicRoomEventStore dynamicRoomEventStore, EventUploader eventUploader, final StoredEventCodec storedEventCodec, int i2, int i3, int i4, long j, ReentrantReadWriteLock reentrantReadWriteLock) {
        boolean z = trackingChannel == TrackingChannel.NORMAL;
        boolean autoFlushInitiallyEnabled = this.a.getAutoFlushInitiallyEnabled();
        Function0<Throwable> function0 = new Function0<Throwable>() { // from class: com.crazymaple.eventtracking.EventTrackingClient$createRuntime$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final Throwable invoke() {
                return this.this$0.l;
            }
        };
        Companion companion = INSTANCE;
        StringBuilder sb = new StringBuilder("event-tracking-");
        String strName = trackingChannel.name();
        Locale locale = Locale.ROOT;
        String lowerCase = strName.toLowerCase(locale);
        lowerCase.getClass();
        sb.append(lowerCase);
        sb.append("-upload");
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(i4, Companion.access$namedThreadFactory(companion, sb.toString()));
        executorServiceNewFixedThreadPool.getClass();
        StringBuilder sb2 = new StringBuilder("event-tracking-");
        String lowerCase2 = trackingChannel.name().toLowerCase(locale);
        lowerCase2.getClass();
        sb2.append(lowerCase2);
        sb2.append("-scheduler");
        ScheduledExecutorService scheduledExecutorServiceNewSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(Companion.access$namedThreadFactory(companion, sb2.toString()));
        scheduledExecutorServiceNewSingleThreadScheduledExecutor.getClass();
        return new EventChannelRuntime(trackingChannel, dynamicRoomEventStore, eventUploader, i2, i3, j, z, autoFlushInitiallyEnabled, reentrantReadWriteLock, this.f, function0, executorServiceNewFixedThreadPool, scheduledExecutorServiceNewSingleThreadScheduledExecutor, storedEventCodec, new Function1<List<? extends UploadEvent>, List<? extends UploadEvent>>() { // from class: com.crazymaple.eventtracking.EventTrackingClient$createRuntime$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final List<UploadEvent> invoke(@NotNull List<UploadEvent> list) {
                list.getClass();
                return EventTrackingClient.access$prepareUploadEvents(this.this$0, trackingChannel, storedEventCodec, list);
            }
        }, new EventTrackingClient$createRuntime$3(this.g), new EventTrackingClient$createRuntime$4(this), new EventTrackingClient$createRuntime$5(this), new EventTrackingClient$createRuntime$6(this));
    }

    @ff2
    public final void close() {
        closeAsync$default(this, null, 1, null);
    }

    public final void closeAsync(@NotNull TrackingCallback callback) {
        boolean z;
        boolean zCompareAndSet;
        Throwable th;
        callback.getClass();
        synchronized (this.f752h) {
            try {
                z = true;
                zCompareAndSet = false;
                if (this.j) {
                    th = this.k;
                } else {
                    this.f753i.add(callback);
                    z = false;
                    zCompareAndSet = this.g.compareAndSet(false, true);
                    th = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z) {
            q.execute(new e(this, callback, th));
            return;
        }
        if (zCompareAndSet) {
            e("SDK 开始异步关闭", null);
            this.o.shutdown();
            EventChannelRuntime eventChannelRuntime = this.p;
            if (eventChannelRuntime != null) {
                eventChannelRuntime.shutdown();
            }
            this.c.shutdown();
            q.execute(new qo2(this, 15));
        }
    }

    public final void d(Function0 function0) {
        try {
            this.a.getCallbackExecutor().execute(new oc(11, function0));
        } catch (Exception e) {
            e("Callback executor rejected a callback", e);
        }
    }

    public final void e(String str, Throwable th) {
        EventTrackingLog eventTrackingLog = EventTrackingLog.INSTANCE;
        EventTrackingConfig eventTrackingConfig = this.a;
        eventTrackingLog.write(eventTrackingConfig.getLoggingEnabled(), eventTrackingConfig.getLogger(), str, th);
    }

    public final void f(final TrackingCallback trackingCallback, final Throwable th) {
        d(new Function0<Unit>() { // from class: com.crazymaple.eventtracking.EventTrackingClient$notifyFailure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m339invoke() {
                try {
                    trackingCallback.onFailure(th);
                } catch (Exception e) {
                    this.e("Tracking failure callback failed", e);
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m339invoke();
                return Unit.a;
            }
        });
    }

    public final void flush(@NotNull TrackingCallback callback) {
        callback.getClass();
        this.o.flush(callback);
    }

    public final void flushPerformance(@NotNull TrackingCallback callback) {
        callback.getClass();
        EventChannelRuntime eventChannelRuntime = this.p;
        if (eventChannelRuntime == null) {
            g(callback);
        } else {
            eventChannelRuntime.flush(callback);
        }
    }

    public final void g(TrackingCallback trackingCallback) {
        if (this.g.get()) {
            f(trackingCallback, new IllegalStateException("EventTrackingClient is closed"));
            return;
        }
        try {
            this.c.execute(new ld2(9, this, trackingCallback));
        } catch (RejectedExecutionException e) {
            f(trackingCallback, new IllegalStateException("EventTrackingClient is closed", e));
        }
    }

    public final void h(final TrackingChannel trackingChannel, final EventChannelRuntime eventChannelRuntime, final TrackingEvent trackingEvent, TrackingCallback trackingCallback) {
        final EventTrackingClient eventTrackingClient;
        final TrackingCallback trackingCallback2;
        if (this.g.get()) {
            f(trackingCallback, new IllegalStateException("EventTrackingClient is closed"));
            return;
        }
        try {
            eventTrackingClient = this;
            trackingCallback2 = trackingCallback;
            try {
                this.c.execute(new Runnable() { // from class: com.crazymaple.eventtracking.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        StoredEventCodec storedEventCodec;
                        EventTrackingClient eventTrackingClient2 = this.a;
                        TrackingChannel trackingChannel2 = trackingChannel;
                        TrackingEvent trackingEvent2 = trackingEvent;
                        EventChannelRuntime eventChannelRuntime2 = eventChannelRuntime;
                        TrackingCallback trackingCallback3 = trackingCallback2;
                        EventTrackingClient.Companion companion = EventTrackingClient.INSTANCE;
                        trackingChannel2.getClass();
                        trackingEvent2.getClass();
                        eventChannelRuntime2.getClass();
                        trackingCallback3.getClass();
                        try {
                            eventTrackingClient2.f.await();
                            Exception exc = eventTrackingClient2.l;
                            if (exc != null) {
                                throw exc;
                            }
                            int i2 = EventTrackingClient.WhenMappings.$EnumSwitchMapping$0[trackingChannel2.ordinal()];
                            if (i2 == 1) {
                                storedEventCodec = eventTrackingClient2.d;
                            } else {
                                if (i2 != 2) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                storedEventCodec = eventTrackingClient2.e;
                            }
                            String strEncode = storedEventCodec.encode(trackingEvent2, eventTrackingClient2.a(trackingChannel2));
                            eventTrackingClient2.e("[" + trackingChannel2 + "] persist event=" + trackingEvent2.getName() + ", priority=" + trackingEvent2.getPriority(), null);
                            long jInsert = eventChannelRuntime2.getStore().insert(new QueuedEvent(0L, strEncode, trackingEvent2.getPriority(), trackingEvent2.getEventTimeMillis(), 0, null, null, null, 241, null));
                            if (jInsert <= 0) {
                                throw new IllegalStateException("Room did not insert the event");
                            }
                            eventTrackingClient2.d(new EventTrackingClient$notifySuccess$1(trackingCallback3, eventTrackingClient2));
                            if (trackingEvent2.getPriority() > 0) {
                                eventChannelRuntime2.submitImmediate(jInsert);
                            }
                        } catch (Throwable th) {
                            eventTrackingClient2.e("[" + trackingChannel2 + "] Unable to persist event " + trackingEvent2.getName(), th);
                            eventTrackingClient2.f(trackingCallback3, th);
                        }
                    }
                });
            } catch (RejectedExecutionException e) {
                e = e;
                eventTrackingClient.f(trackingCallback2, new IllegalStateException("EventTrackingClient is closed", e));
            }
        } catch (RejectedExecutionException e2) {
            e = e2;
            eventTrackingClient = this;
            trackingCallback2 = trackingCallback;
        }
    }

    public final void pauseAutoFlush() {
        this.o.pauseAutoFlush();
        EventChannelRuntime eventChannelRuntime = this.p;
        if (eventChannelRuntime != null) {
            eventChannelRuntime.pauseAutoFlush();
        }
    }

    public final void resumeAutoFlush() {
        if (this.g.get()) {
            return;
        }
        this.o.resumeAutoFlush();
        EventChannelRuntime eventChannelRuntime = this.p;
        if (eventChannelRuntime != null) {
            eventChannelRuntime.resumeAutoFlush();
        }
    }

    public final void track(@NotNull TrackingEvent event, @NotNull TrackingCallback callback) {
        event.getClass();
        callback.getClass();
        h(TrackingChannel.NORMAL, this.o, event, callback);
    }

    public final void trackPerformance(@NotNull TrackingEvent event, @NotNull TrackingCallback callback) {
        event.getClass();
        callback.getClass();
        EventChannelRuntime eventChannelRuntime = this.p;
        if (eventChannelRuntime == null) {
            g(callback);
        } else {
            h(TrackingChannel.PERFORMANCE, eventChannelRuntime, event, callback);
        }
    }

    public final void flush() {
        flush$default(this, null, 1, null);
    }

    public final void track(@NotNull TrackingEvent trackingEvent) {
        trackingEvent.getClass();
        track$default(this, trackingEvent, null, 2, null);
    }

    public final void flushPerformance() {
        flushPerformance$default(this, null, 1, null);
    }

    public final void trackPerformance(@NotNull TrackingEvent trackingEvent) {
        trackingEvent.getClass();
        trackPerformance$default(this, trackingEvent, null, 2, null);
    }

    public final void awaitReady() {
        awaitReady$default(this, null, 1, null);
    }

    public final void closeAsync() {
        closeAsync$default(this, null, 1, null);
    }
}
