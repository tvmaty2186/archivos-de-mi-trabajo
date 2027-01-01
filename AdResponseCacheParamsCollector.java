package io.bidmachine;

import defpackage.cd1;
import defpackage.h8a;
import defpackage.ns1;
import defpackage.wya;
import defpackage.y4c;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 #2\u00020\u0001:\u0003$#%B]\b\u0007\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0017R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0018R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0018R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0019R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0014\u0010!\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006&"}, d2 = {"Lio/bidmachine/AdResponseCacheParamsCollector;", "", "Lns1;", "mainDispatcher", "ioDispatcher", "", "Lio/bidmachine/TrackEventType;", "adResponseCacheEnabledEvents", "adaptiveResourcesCacheEnabledEvents", "Ly4c;", "Lio/bidmachine/AdResponse;", "adResponseCacheParamsAdapter", "Lld;", "adaptiveResourcesCacheParamsAdapter", "<init>", "(Lns1;Lns1;Ljava/util/List;Ljava/util/List;Ly4c;Ly4c;)V", "trackEventType", "adResponse", "Lio/bidmachine/AdResponseCacheParamsCollector$Callback;", "callback", "", "collect", "(Lio/bidmachine/TrackEventType;Lio/bidmachine/AdResponse;Lio/bidmachine/AdResponseCacheParamsCollector$Callback;)V", "Lns1;", "Ljava/util/List;", "Ly4c;", "Lh8a;", "taskManager$delegate", "Lkotlin/Lazy;", "getTaskManager", "()Lh8a;", "taskManager", "Lwya;", "logger", "Lwya;", "Companion", "Callback", "io/bidmachine/c", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AdResponseCacheParamsCollector {

    @NotNull
    public static final List<TrackEventType> DEFAULT_ADAPTIVE_RESOURCES_CACHE_EVENTS;

    @NotNull
    public static final List<TrackEventType> DEFAULT_AD_RESPONSE_CACHE_EVENTS;

    @NotNull
    private static final String TAG = "AdResponseCacheParamsCollector";

    @NotNull
    private final List<TrackEventType> adResponseCacheEnabledEvents;

    @NotNull
    private final y4c adResponseCacheParamsAdapter;

    @NotNull
    private final List<TrackEventType> adaptiveResourcesCacheEnabledEvents;

    @NotNull
    private final y4c adaptiveResourcesCacheParamsAdapter;

    @NotNull
    private final ns1 ioDispatcher;

    @NotNull
    private final wya logger;

    @NotNull
    private final ns1 mainDispatcher;

    /* JADX INFO: renamed from: taskManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy taskManager;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00010\u0005H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, d2 = {"Lio/bidmachine/AdResponseCacheParamsCollector$Callback;", "", "onCollected", "", "cacheParams", "", "", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public interface Callback {
        void onCollected(@NotNull Map<String, ? extends Object> cacheParams);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b extends Lambda implements Function0 {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.util.taskmanager.coroutine.a invoke() {
            return new io.bidmachine.util.taskmanager.coroutine.a(AdResponseCacheParamsCollector.this.ioDispatcher);
        }
    }

    static {
        TrackEventType trackEventType = TrackEventType.AuctionRequest;
        TrackEventType trackEventType2 = TrackEventType.AuctionRequestExpired;
        TrackEventType trackEventType3 = TrackEventType.Click;
        TrackEventType trackEventType4 = TrackEventType.Close;
        TrackEventType trackEventType5 = TrackEventType.Destroy;
        TrackEventType trackEventType6 = TrackEventType.Expired;
        TrackEventType trackEventType7 = TrackEventType.FillAd;
        TrackEventType trackEventType8 = TrackEventType.Show;
        DEFAULT_AD_RESPONSE_CACHE_EVENTS = cd1.i(trackEventType, trackEventType2, trackEventType3, trackEventType4, trackEventType5, trackEventType6, trackEventType7, TrackEventType.ImpressionOpportunity, trackEventType8);
        DEFAULT_ADAPTIVE_RESOURCES_CACHE_EVENTS = cd1.i(trackEventType, trackEventType2, TrackEventType.BrokenCreativeDetector, trackEventType3, trackEventType4, trackEventType5, trackEventType6, trackEventType7, TrackEventType.Load, trackEventType8);
    }

    public AdResponseCacheParamsCollector(ns1 ns1Var, ns1 ns1Var2, List list, List list2, y4c y4cVar, y4c y4cVar2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? io.bidmachine.util.b.g.b() : ns1Var, (i2 & 2) != 0 ? io.bidmachine.util.b.g.a() : ns1Var2, (i2 & 4) != 0 ? DEFAULT_AD_RESPONSE_CACHE_EVENTS : list, (i2 & 8) != 0 ? DEFAULT_ADAPTIVE_RESOURCES_CACHE_EVENTS : list2, (i2 & 16) != 0 ? new AdResponseCacheParamsAdapter(q.a()) : y4cVar, (i2 & 32) != 0 ? new io.bidmachine.internal.f(io.bidmachine.rendering.a.d) : y4cVar2);
    }

    private final h8a getTaskManager() {
        return (h8a) this.taskManager.getValue();
    }

    public final void collect(@NotNull TrackEventType trackEventType, @Nullable AdResponse adResponse, @NotNull Callback callback) {
        trackEventType.getClass();
        callback.getClass();
        getTaskManager().execute(new c(this, trackEventType, adResponse, callback));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdResponseCacheParamsCollector(@NotNull ns1 ns1Var) {
        this(ns1Var, null, null, null, null, null, 62, null);
        ns1Var.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdResponseCacheParamsCollector(@NotNull ns1 ns1Var, @NotNull ns1 ns1Var2) {
        this(ns1Var, ns1Var2, null, null, null, null, 60, null);
        ns1Var.getClass();
        ns1Var2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdResponseCacheParamsCollector(@NotNull ns1 ns1Var, @NotNull ns1 ns1Var2, @NotNull List<? extends TrackEventType> list) {
        this(ns1Var, ns1Var2, list, null, null, null, 56, null);
        ns1Var.getClass();
        ns1Var2.getClass();
        list.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdResponseCacheParamsCollector(@NotNull ns1 ns1Var, @NotNull ns1 ns1Var2, @NotNull List<? extends TrackEventType> list, @NotNull List<? extends TrackEventType> list2) {
        this(ns1Var, ns1Var2, list, list2, null, null, 48, null);
        ns1Var.getClass();
        ns1Var2.getClass();
        list.getClass();
        list2.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdResponseCacheParamsCollector(@NotNull ns1 ns1Var, @NotNull ns1 ns1Var2, @NotNull List<? extends TrackEventType> list, @NotNull List<? extends TrackEventType> list2, @NotNull y4c y4cVar) {
        this(ns1Var, ns1Var2, list, list2, y4cVar, null, 32, null);
        ns1Var.getClass();
        ns1Var2.getClass();
        list.getClass();
        list2.getClass();
        y4cVar.getClass();
    }

    public AdResponseCacheParamsCollector() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AdResponseCacheParamsCollector(@NotNull ns1 ns1Var, @NotNull ns1 ns1Var2, @NotNull List<? extends TrackEventType> list, @NotNull List<? extends TrackEventType> list2, @NotNull y4c y4cVar, @NotNull y4c y4cVar2) {
        ns1Var.getClass();
        ns1Var2.getClass();
        list.getClass();
        list2.getClass();
        y4cVar.getClass();
        y4cVar2.getClass();
        this.mainDispatcher = ns1Var;
        this.ioDispatcher = ns1Var2;
        this.adResponseCacheEnabledEvents = list;
        this.adaptiveResourcesCacheEnabledEvents = list2;
        this.adResponseCacheParamsAdapter = y4cVar;
        this.adaptiveResourcesCacheParamsAdapter = y4cVar2;
        this.taskManager = kotlin.a.b(new b());
        this.logger = new wya();
    }
}
