package com.crazymaple.eventtracking.internal;

import com.appsflyer.AppsFlyerProperties;
import com.crazymaple.eventtracking.EventUploader;
import com.crazymaple.eventtracking.TrackingCallback;
import com.crazymaple.eventtracking.UploadEvent;
import com.crazymaple.eventtracking.UploadResult;
import com.crazymaple.eventtracking.internal.db.EventQueueStore;
import defpackage.ld2;
import defpackage.zb3;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0000\u0018\u00002\u00020\u0001:\u0001:Bù\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u000f\u001a\u00020\r\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012 \b\u0002\u0010 \u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001d\u0012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\u0014\u0012\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\u001d\u0012\u0018\u0010&\u001a\u0014\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020#0%\u0012\u001a\u0010(\u001a\u0016\u0012\u0004\u0012\u00020'\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020#0%¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020#¢\u0006\u0004\b+\u0010,J\r\u0010-\u001a\u00020#¢\u0006\u0004\b-\u0010,J\u0015\u0010/\u001a\u00020#2\u0006\u0010.\u001a\u00020\"¢\u0006\u0004\b/\u00100J\u0015\u00102\u001a\u00020#2\u0006\u00101\u001a\u00020\u000b¢\u0006\u0004\b2\u00103J\r\u00104\u001a\u00020#¢\u0006\u0004\b4\u0010,J\r\u00105\u001a\u00020#¢\u0006\u0004\b5\u0010,R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109¨\u0006;"}, d2 = {"Lcom/crazymaple/eventtracking/internal/EventChannelRuntime;", "", "Lcom/crazymaple/eventtracking/internal/TrackingChannel;", AppsFlyerProperties.CHANNEL, "Lcom/crazymaple/eventtracking/internal/db/EventQueueStore;", "store", "Lcom/crazymaple/eventtracking/EventUploader;", "uploader", "", "batchSize", "maxBatchRounds", "", "flushIntervalMillis", "", "flushImmediatelyOnScheduleStart", "autoFlushInitiallyEnabled", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", "uploadLock", "Ljava/util/concurrent/CountDownLatch;", "initialized", "Lkotlin/Function0;", "", "initializationError", "Ljava/util/concurrent/ExecutorService;", "uploadExecutor", "Ljava/util/concurrent/ScheduledExecutorService;", "scheduler", "Lcom/crazymaple/eventtracking/internal/StoredEventCodec;", "codec", "Lkotlin/Function1;", "", "Lcom/crazymaple/eventtracking/UploadEvent;", "prepareUploadEvents", "isClosed", "Lcom/crazymaple/eventtracking/TrackingCallback;", "", "notifySuccess", "Lkotlin/Function2;", "notifyFailure", "", "logger", "<init>", "(Lcom/crazymaple/eventtracking/internal/TrackingChannel;Lcom/crazymaple/eventtracking/internal/db/EventQueueStore;Lcom/crazymaple/eventtracking/EventUploader;IIJZZLjava/util/concurrent/locks/ReentrantReadWriteLock;Ljava/util/concurrent/CountDownLatch;Lkotlin/jvm/functions/Function0;Ljava/util/concurrent/ExecutorService;Ljava/util/concurrent/ScheduledExecutorService;Lcom/crazymaple/eventtracking/internal/StoredEventCodec;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "resumeAutoFlush", "()V", "pauseAutoFlush", "callback", "flush", "(Lcom/crazymaple/eventtracking/TrackingCallback;)V", "id", "submitImmediate", "(J)V", "shutdown", "awaitUploadTermination", "b", "Lcom/crazymaple/eventtracking/internal/db/EventQueueStore;", "getStore$module_event_tracking_release", "()Lcom/crazymaple/eventtracking/internal/db/EventQueueStore;", "FlushAction", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class EventChannelRuntime {
    public final TrackingChannel a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final EventQueueStore store;
    public final EventUploader c;
    public final int d;
    public final int e;
    public final long f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ReentrantReadWriteLock f762h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CountDownLatch f763i;
    public final Function0 j;
    public final ExecutorService k;
    public final ScheduledExecutorService l;
    public final StoredEventCodec m;
    public final Function1 n;
    public final Function0 o;
    public final Function1 p;
    public final Function2 q;
    public final Function2 r;
    public final Object s;
    public boolean t;
    public final ArrayList u;
    public final ConcurrentLinkedQueue v;
    public final Object w;
    public ScheduledFuture x;
    public boolean y;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001j\u0002\b\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/crazymaple/eventtracking/internal/EventChannelRuntime$FlushAction;", "", "START", "MERGED", "CLOSED", "module_event_tracking_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class FlushAction {
        public static final FlushAction CLOSED;
        public static final FlushAction MERGED;
        public static final FlushAction START;
        public static final /* synthetic */ FlushAction[] a;
        public static final /* synthetic */ EnumEntries b;

        static {
            FlushAction flushAction = new FlushAction("START", 0);
            START = flushAction;
            FlushAction flushAction2 = new FlushAction("MERGED", 1);
            MERGED = flushAction2;
            FlushAction flushAction3 = new FlushAction("CLOSED", 2);
            CLOSED = flushAction3;
            FlushAction[] flushActionArr = {flushAction, flushAction2, flushAction3};
            a = flushActionArr;
            b = a.a(flushActionArr);
        }

        @NotNull
        public static EnumEntries getEntries() {
            return b;
        }

        public static FlushAction valueOf(String str) {
            return (FlushAction) Enum.valueOf(FlushAction.class, str);
        }

        public static FlushAction[] values() {
            return (FlushAction[]) a.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 9, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlushAction.values().length];
            try {
                iArr[FlushAction.CLOSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlushAction.MERGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FlushAction.START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public EventChannelRuntime(@NotNull TrackingChannel trackingChannel, @NotNull EventQueueStore eventQueueStore, @NotNull EventUploader eventUploader, int i2, int i3, long j, boolean z, boolean z2, @NotNull ReentrantReadWriteLock reentrantReadWriteLock, @NotNull CountDownLatch countDownLatch, @NotNull Function0<? extends Throwable> function0, @NotNull ExecutorService executorService, @NotNull ScheduledExecutorService scheduledExecutorService, @NotNull StoredEventCodec storedEventCodec, @NotNull Function1<? super List<UploadEvent>, ? extends List<UploadEvent>> function1, @NotNull Function0<Boolean> function2, @NotNull Function1<? super TrackingCallback, Unit> function3, @NotNull Function2<? super TrackingCallback, ? super Throwable, Unit> function4, @NotNull Function2<? super String, ? super Throwable, Unit> function5) {
        trackingChannel.getClass();
        eventQueueStore.getClass();
        eventUploader.getClass();
        reentrantReadWriteLock.getClass();
        countDownLatch.getClass();
        function0.getClass();
        executorService.getClass();
        scheduledExecutorService.getClass();
        storedEventCodec.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        function4.getClass();
        function5.getClass();
        this.a = trackingChannel;
        this.store = eventQueueStore;
        this.c = eventUploader;
        this.d = i2;
        this.e = i3;
        this.f = j;
        this.g = z;
        this.f762h = reentrantReadWriteLock;
        this.f763i = countDownLatch;
        this.j = function0;
        this.k = executorService;
        this.l = scheduledExecutorService;
        this.m = storedEventCodec;
        this.n = function1;
        this.o = function2;
        this.p = function3;
        this.q = function4;
        this.r = function5;
        this.s = new Object();
        this.u = new ArrayList();
        this.v = new ConcurrentLinkedQueue();
        this.w = new Object();
        if (z2) {
            resumeAutoFlush();
        }
    }

    public final void a(String str, Throwable th) {
        this.r.invoke("[" + this.a + "] " + str, th);
    }

    public final void awaitUploadTermination() {
        try {
            this.k.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            a("等待上传线程结束时被中断", e);
        }
    }

    public final UploadResult b(ArrayList arrayList) {
        try {
            List<UploadEvent> list = (List) this.n.invoke(arrayList);
            a("提交上传器：事件数量=" + list.size() + "，payloads=" + CollectionsKt.U(list, null, null, null, new Function1<UploadEvent, CharSequence>() { // from class: com.crazymaple.eventtracking.internal.EventChannelRuntime$safeUpload$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final CharSequence invoke(@NotNull UploadEvent uploadEvent) {
                    uploadEvent.getClass();
                    return uploadEvent.getPayloadJson();
                }
            }, 31), null);
            UploadResult uploadResultUpload = this.c.upload(list);
            if (uploadResultUpload.getIsSuccessful()) {
                a("上传成功：事件数量=" + list.size(), null);
                return uploadResultUpload;
            }
            a("上传失败：事件数量=" + list.size() + "，原因=" + uploadResultUpload.getCom.google.android.gms.fido.u2f.api.common.ErrorResponseData.JSON_ERROR_MESSAGE java.lang.String(), uploadResultUpload.getCause());
            return uploadResultUpload;
        } catch (Exception e) {
            a("上传器抛出异常：事件数量=" + arrayList.size(), e);
            return UploadResult.INSTANCE.failure("Uploader threw an exception", e);
        }
    }

    public final void flush(@NotNull TrackingCallback callback) {
        FlushAction flushAction;
        callback.getClass();
        synchronized (this.s) {
            try {
                if (((Boolean) this.o.invoke()).booleanValue()) {
                    flushAction = FlushAction.CLOSED;
                } else if (this.t) {
                    this.u.add(callback);
                    flushAction = FlushAction.MERGED;
                } else {
                    this.t = true;
                    flushAction = FlushAction.START;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[flushAction.ordinal()];
        if (i2 == 1) {
            this.q.invoke(callback, new IllegalStateException("EventTrackingClient is closed"));
            return;
        }
        if (i2 == 2) {
            a("批量上传已在执行，本次请求合并到下一轮", null);
            return;
        }
        try {
            this.k.execute(new ld2(8, this, callback));
        } catch (RejectedExecutionException e) {
            synchronized (this.s) {
                int i3 = 0;
                this.t = false;
                ArrayList arrayListB0 = CollectionsKt.b0(this.u, kotlin.collections.a.b(callback));
                this.u.clear();
                IllegalStateException illegalStateException = new IllegalStateException("EventTrackingClient is closed", e);
                int size = arrayListB0.size();
                while (i3 < size) {
                    Object obj = arrayListB0.get(i3);
                    i3++;
                    this.q.invoke((TrackingCallback) obj, illegalStateException);
                }
            }
        }
    }

    @NotNull
    /* JADX INFO: renamed from: getStore$module_event_tracking_release, reason: from getter */
    public final EventQueueStore getStore() {
        return this.store;
    }

    public final void pauseAutoFlush() {
        synchronized (this.w) {
            try {
                ScheduledFuture scheduledFuture = this.x;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.x = null;
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void resumeAutoFlush() {
        synchronized (this.w) {
            if (this.f > 0 && !this.y && !((Boolean) this.o.invoke()).booleanValue()) {
                ScheduledFuture scheduledFuture = this.x;
                if (scheduledFuture == null || scheduledFuture.isCancelled() || scheduledFuture.isDone()) {
                    this.x = this.l.scheduleAtFixedRate(new zb3(this, 0), this.g ? 0L : this.f, this.f, TimeUnit.MILLISECONDS);
                    Unit unit = Unit.a;
                }
            }
        }
    }

    public final void shutdown() {
        synchronized (this.w) {
            try {
                this.y = true;
                ScheduledFuture scheduledFuture = this.x;
                if (scheduledFuture != null) {
                    scheduledFuture.cancel(false);
                }
                this.x = null;
                this.l.shutdownNow();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.k.shutdown();
    }

    public final void submitImmediate(long id) {
        a("开始立即上传：id=" + id, null);
        this.v.offer(Long.valueOf(id));
        try {
            this.k.execute(new zb3(this, 1));
        } catch (RejectedExecutionException e) {
            a("即时上传任务被拒绝", e);
        }
    }

    public /* synthetic */ EventChannelRuntime(TrackingChannel trackingChannel, EventQueueStore eventQueueStore, EventUploader eventUploader, int i2, int i3, long j, boolean z, boolean z2, ReentrantReadWriteLock reentrantReadWriteLock, CountDownLatch countDownLatch, Function0 function0, ExecutorService executorService, ScheduledExecutorService scheduledExecutorService, StoredEventCodec storedEventCodec, Function1 function1, Function0 function2, Function1 function3, Function2 function4, Function2 function5, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this(trackingChannel, eventQueueStore, eventUploader, i2, i3, j, z, z2, reentrantReadWriteLock, countDownLatch, function0, executorService, scheduledExecutorService, storedEventCodec, (i4 & 16384) != 0 ? new Function1<List<? extends UploadEvent>, List<? extends UploadEvent>>() { // from class: com.crazymaple.eventtracking.internal.EventChannelRuntime.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final List<UploadEvent> invoke(@NotNull List<UploadEvent> list) {
                list.getClass();
                return list;
            }
        } : function1, function2, function3, function4, function5);
    }
}
