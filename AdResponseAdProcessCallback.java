package io.bidmachine;

import com.tapjoy.TJAdUnitConstants;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.a91;
import defpackage.az5;
import defpackage.b7a;
import defpackage.ce;
import defpackage.eb0;
import defpackage.ie;
import defpackage.kd;
import defpackage.l2c;
import defpackage.m5;
import io.bidmachine.core.VisibilitySource;
import io.bidmachine.util.SystemComponent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010#\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\bJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\bJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0010\u0010\bJ\u000f\u0010\u0011\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0011\u0010\bJ'\u0010\u0014\u001a\u00020\u00062\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J#\u0010\u001a\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0016¢\u0006\u0004\b\u001c\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001d\u0010\bJ\u000f\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001e\u0010\bJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001f\u0010\bJ\u000f\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\bJ\u0017\u0010#\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J%\u0010)\u001a\u00020\u00062\u0014\u0010(\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'\u0018\u00010%H\u0016¢\u0006\u0004\b)\u0010*J#\u0010+\u001a\u00020\u00062\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020'0%H\u0016¢\u0006\u0004\b+\u0010*J!\u0010.\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b.\u0010/J!\u00100\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b0\u0010/J!\u00101\u001a\u00020\u00062\u0006\u0010-\u001a\u00020,2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b1\u0010/J\u000f\u00102\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b2\u00103J\r\u00105\u001a\u000204¢\u0006\u0004\b5\u00106J\r\u00107\u001a\u000204¢\u0006\u0004\b7\u00106J\r\u00108\u001a\u000204¢\u0006\u0004\b8\u00106J\r\u00109\u001a\u000204¢\u0006\u0004\b9\u00106J\u0015\u0010;\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u0001¢\u0006\u0004\b;\u0010<J\u0015\u0010=\u001a\u00020\u00062\u0006\u0010:\u001a\u00020\u0001¢\u0006\u0004\b=\u0010<J#\u0010?\u001a\u00020\u00062\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00060\u0012H\u0007¢\u0006\u0004\b?\u0010\u0015J\r\u0010@\u001a\u00020\u0006¢\u0006\u0004\b@\u0010\bJ\u000f\u0010A\u001a\u000204H\u0007¢\u0006\u0004\bA\u00106J\u000f\u0010B\u001a\u000204H\u0007¢\u0006\u0004\bB\u00106J\u000f\u0010C\u001a\u000204H\u0007¢\u0006\u0004\bC\u00106R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00020D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR#\u0010H\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u0002040G8\u0006¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bJ\u0010KR\u0014\u0010L\u001a\u00020'8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u00105\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b5\u0010OR\u0014\u00107\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u0010OR\u0014\u0010P\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010OR\u0014\u00109\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010OR\u0014\u0010Q\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bQ\u0010OR\u0014\u0010R\u001a\u00020N8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010OR\u001a\u0010U\u001a\b\u0012\u0004\u0012\u00020T0S8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010VR\u0016\u0010W\u001a\u0002048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0016\u0010\"\u001a\u00020!8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\"\u0010Y¨\u0006Z"}, d2 = {"Lio/bidmachine/AdResponseAdProcessCallback;", "Lio/bidmachine/AdProcessCallback;", "Lio/bidmachine/AdResponse;", "adResponse", "<init>", "(Lio/bidmachine/AdResponse;)V", "", "processLoadSuccess", "()V", "Leb0;", "bmError", "processLoadFail", "(Leb0;)V", "processFillAd", "processShowFail", "processShown", "processNetworkVisibilityEventShown", "processVisibilityTrackerShown", "Lkotlin/Function1;", "postback", "processResultShown", "(Lkotlin/jvm/functions/Function1;)V", "Lio/bidmachine/util/SystemComponent;", "systemComponent", "La91;", "clickData", "processClicked", "(Lio/bidmachine/util/SystemComponent;La91;)V", "processClickVerified", "processFinished", "processClosed", "processExpired", "processDestroy", "Lio/bidmachine/core/VisibilitySource;", "visibilitySource", "setVisibilitySource", "(Lio/bidmachine/core/VisibilitySource;)V", "", "", "", TJAdUnitConstants.String.BEACON_PARAMS, "onBrokenCreativeEvent", "(Ljava/util/Map;)V", "onEngagedClick", "Lm5;", "actionEvent", "onNetworkViewabilityEvent", "(Lm5;Leb0;)V", "onVisibilityTrackerViewabilityEvent", "processViewabilityEvent", "getAdResponse", "()Lio/bidmachine/AdResponse;", "", "isLoaded", "()Z", "isLoading", "onLoading", "isShownTracked", "adProcessCallback", "appendCallback", "(Lio/bidmachine/AdProcessCallback;)V", "removeCallback", HandleInvocationsFromAdViewer.KEY_ACTION, "executeOnCallback", "destroy", "canSendShownCallback", "isBidMachineShowTracked", "isNetworkShowTracked", "Ljava/lang/ref/WeakReference;", "weakAdResponse", "Ljava/lang/ref/WeakReference;", "", "adProcessCallbackMap", "Ljava/util/Map;", "getAdProcessCallbackMap", "()Ljava/util/Map;", "mutexCallback", "Ljava/lang/Object;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isLoadTracked", "isVisibilityTrackerShownTracked", "isResultShownTracked", "", "Lio/bidmachine/TrackEventType;", "trackedEvents", "Ljava/util/Set;", "isFinished", "Z", "Lio/bidmachine/core/VisibilitySource;", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class AdResponseAdProcessCallback implements AdProcessCallback {

    @NotNull
    private final Map<AdProcessCallback, Boolean> adProcessCallbackMap;
    private volatile boolean isFinished;

    @NotNull
    private final AtomicBoolean isLoadTracked;

    @NotNull
    private final AtomicBoolean isLoaded;

    @NotNull
    private final AtomicBoolean isLoading;

    @NotNull
    private final AtomicBoolean isResultShownTracked;

    @NotNull
    private final AtomicBoolean isShownTracked;

    @NotNull
    private final AtomicBoolean isVisibilityTrackerShownTracked;

    @NotNull
    private final Object mutexCallback;

    @NotNull
    private final Set<TrackEventType> trackedEvents;

    @NotNull
    public volatile VisibilitySource visibilitySource;

    @NotNull
    private final WeakReference<AdResponse> weakAdResponse;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[VisibilitySource.values().length];
            try {
                iArr[VisibilitySource.BidMachine.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VisibilitySource.Network.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VisibilitySource.All.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class a extends Lambda implements Function1 {
        final /* synthetic */ SystemComponent a;
        final /* synthetic */ a91 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(SystemComponent systemComponent, a91 a91Var) {
            super(1);
            this.a = systemComponent;
            this.b = a91Var;
        }

        public final void a(AdProcessCallback adProcessCallback) {
            adProcessCallback.getClass();
            adProcessCallback.processClickVerified(this.a, this.b);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((AdProcessCallback) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class b extends Lambda implements Function1 {
        public static final b a = new b();

        public b() {
            super(1);
        }

        public final void a(AdProcessCallback adProcessCallback) {
            adProcessCallback.getClass();
            adProcessCallback.processClosed();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((AdProcessCallback) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class c extends Lambda implements Function1 {
        public static final c a = new c();

        public c() {
            super(1);
        }

        public final void a(AdProcessCallback adProcessCallback) {
            adProcessCallback.getClass();
            adProcessCallback.processDestroy();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((AdProcessCallback) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class d extends Lambda implements Function1 {
        public static final d a = new d();

        public d() {
            super(1);
        }

        public final void a(AdProcessCallback adProcessCallback) {
            adProcessCallback.getClass();
            adProcessCallback.processExpired();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((AdProcessCallback) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class e extends Lambda implements Function1 {
        public static final e a = new e();

        public e() {
            super(1);
        }

        public final void a(AdProcessCallback adProcessCallback) {
            adProcessCallback.getClass();
            adProcessCallback.processFillAd();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((AdProcessCallback) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class f extends Lambda implements Function1 {
        public static final f a = new f();

        public f() {
            super(1);
        }

        public final void a(AdProcessCallback adProcessCallback) {
            adProcessCallback.getClass();
            adProcessCallback.processFinished();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((AdProcessCallback) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class g extends Lambda implements Function1 {
        final /* synthetic */ eb0 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(eb0 eb0Var) {
            super(1);
            this.a = eb0Var;
        }

        public final void a(AdProcessCallback adProcessCallback) {
            adProcessCallback.getClass();
            adProcessCallback.processLoadFail(this.a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((AdProcessCallback) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class h extends Lambda implements Function1 {
        public static final h a = new h();

        public h() {
            super(1);
        }

        public final void a(AdProcessCallback adProcessCallback) {
            adProcessCallback.getClass();
            adProcessCallback.processLoadSuccess();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((AdProcessCallback) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class i extends Lambda implements Function1 {
        public static final i a = new i();

        public i() {
            super(1);
        }

        public final void a(AdProcessCallback adProcessCallback) {
            adProcessCallback.getClass();
            adProcessCallback.processShown();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((AdProcessCallback) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class j extends Lambda implements Function1 {
        final /* synthetic */ eb0 a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(eb0 eb0Var) {
            super(1);
            this.a = eb0Var;
        }

        public final void a(AdProcessCallback adProcessCallback) {
            adProcessCallback.getClass();
            adProcessCallback.processShowFail(this.a);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((AdProcessCallback) obj);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static final class k extends Lambda implements Function1 {
        public k() {
            super(1);
        }

        public final void a(AdResponse adResponse) {
            adResponse.getClass();
            Set set = AdResponseAdProcessCallback.this.trackedEvents;
            TrackEventType trackEventType = TrackEventType.Show;
            if (set.add(trackEventType)) {
                adResponse.eventFinish(trackEventType, true);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            a((AdResponse) obj);
            return Unit.a;
        }
    }

    public AdResponseAdProcessCallback(@NotNull AdResponse adResponse) {
        adResponse.getClass();
        this.weakAdResponse = new WeakReference<>(adResponse);
        this.adProcessCallbackMap = new WeakHashMap();
        this.mutexCallback = new Object();
        this.isLoaded = new AtomicBoolean(false);
        this.isLoading = new AtomicBoolean(false);
        this.isLoadTracked = new AtomicBoolean(false);
        this.isShownTracked = new AtomicBoolean(false);
        this.isVisibilityTrackerShownTracked = new AtomicBoolean(false);
        this.isResultShownTracked = new AtomicBoolean(false);
        this.trackedEvents = new CopyOnWriteArraySet();
        this.visibilitySource = VisibilitySource.Network;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onBrokenCreativeEvent$lambda$22$lambda$21(AdResponse adResponse) {
        adResponse.getClass();
        return "onBrokenCreativeEvent - " + adResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String onEngagedClick$lambda$24$lambda$23(AdResponse adResponse) {
        adResponse.getClass();
        return "onEngagedClick - " + adResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String processClickVerified$lambda$12$lambda$11(AdResponse adResponse) {
        adResponse.getClass();
        return "processClickVerified - " + adResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String processClosed$lambda$16$lambda$15(AdResponseAdProcessCallback adResponseAdProcessCallback, AdResponse adResponse) {
        adResponseAdProcessCallback.getClass();
        adResponse.getClass();
        return "processClosed (" + adResponseAdProcessCallback.isFinished + ") - " + adResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String processDestroy$lambda$20$lambda$19(AdResponse adResponse) {
        adResponse.getClass();
        return "processDestroy - " + adResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String processExpired$lambda$18$lambda$17(AdResponse adResponse) {
        adResponse.getClass();
        return "processExpired - " + adResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String processFillAd$lambda$5$lambda$4(AdResponse adResponse) {
        adResponse.getClass();
        return "processFillAd - " + adResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String processFinished$lambda$14$lambda$13(AdResponse adResponse) {
        adResponse.getClass();
        return "processFinished - " + adResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String processLoadFail$lambda$3$lambda$2(eb0 eb0Var) {
        eb0Var.getClass();
        return "processLoadFail - " + eb0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String processLoadSuccess$lambda$1$lambda$0(AdResponse adResponse) {
        adResponse.getClass();
        return "processLoadSuccess - " + adResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void processResultShown$default(AdResponseAdProcessCallback adResponseAdProcessCallback, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            function1 = null;
        }
        adResponseAdProcessCallback.processResultShown(function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String processResultShown$lambda$9$lambda$8(AdResponse adResponse) {
        adResponse.getClass();
        return "processShown - " + adResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String processShowFail$lambda$7$lambda$6(eb0 eb0Var) {
        eb0Var.getClass();
        return "processShowFail - " + eb0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String processViewabilityEvent$lambda$25(int i2, AdResponse adResponse) {
        adResponse.getClass();
        return "processViewabilityEvent (Unknown action code - " + i2 + ") - " + adResponse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String processViewabilityEvent$lambda$26(m5 m5Var, eb0 eb0Var) {
        m5Var.getClass();
        return "processViewabilityEvent (" + m5Var + "), error - " + eb0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String processViewabilityEvent$lambda$27(m5 m5Var, AdResponse adResponse) {
        m5Var.getClass();
        adResponse.getClass();
        return "processViewabilityEvent (" + m5Var + ") - " + adResponse;
    }

    public final void appendCallback(@NotNull AdProcessCallback adProcessCallback) {
        adProcessCallback.getClass();
        synchronized (this.mutexCallback) {
            this.adProcessCallbackMap.put(adProcessCallback, Boolean.TRUE);
        }
    }

    public final boolean canSendShownCallback() {
        int i2 = WhenMappings.$EnumSwitchMapping$0[this.visibilitySource.ordinal()];
        if (i2 == 1) {
            return isBidMachineShowTracked();
        }
        if (i2 == 2) {
            return isNetworkShowTracked();
        }
        if (i2 == 3) {
            return isBidMachineShowTracked() && isNetworkShowTracked();
        }
        l2c.g();
        return false;
    }

    public final void destroy() {
        this.weakAdResponse.clear();
        synchronized (this.mutexCallback) {
            this.adProcessCallbackMap.clear();
            Unit unit = Unit.a;
        }
    }

    public final void executeOnCallback(@NotNull Function1<? super AdProcessCallback, Unit> action) {
        action.getClass();
        synchronized (this.mutexCallback) {
            try {
                ArrayList arrayList = new ArrayList(this.adProcessCallbackMap.keySet());
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    AdProcessCallback adProcessCallback = (AdProcessCallback) obj;
                    adProcessCallback.getClass();
                    action.invoke(adProcessCallback);
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @NotNull
    public final Map<AdProcessCallback, Boolean> getAdProcessCallbackMap() {
        return this.adProcessCallbackMap;
    }

    @Nullable
    public final AdResponse getAdResponse() {
        return this.weakAdResponse.get();
    }

    public final boolean isBidMachineShowTracked() {
        return this.isVisibilityTrackerShownTracked.get();
    }

    public final boolean isLoaded() {
        return this.isLoaded.get();
    }

    public final boolean isLoading() {
        return this.isLoading.get();
    }

    public final boolean isNetworkShowTracked() {
        return this.isShownTracked.get();
    }

    public final boolean isShownTracked() {
        return this.isResultShownTracked.get();
    }

    @Override // io.bidmachine.AdProcessCallback
    public void onBrokenCreativeEvent(@Nullable Map<String, ? extends Object> params) {
        AdResponse adResponse = getAdResponse();
        if (adResponse != null) {
            az5.b(adResponse.tag, new kd(9, adResponse));
            adResponse.eventFinish(TrackEventType.BrokenCreativeDetector, false, (Map<String, Object>) params);
        }
    }

    @Override // io.bidmachine.AdProcessCallback
    public void onEngagedClick(@NotNull Map<String, ? extends Object> params) {
        params.getClass();
        AdResponse adResponse = getAdResponse();
        if (adResponse != null) {
            az5.b(adResponse.tag, new kd(13, adResponse));
            adResponse.eventFinish(TrackEventType.EngagedClick, false, (Map<String, Object>) params);
        }
    }

    public final boolean onLoading() {
        return this.isLoading.compareAndSet(false, true);
    }

    @Override // io.bidmachine.AdProcessCallback
    public void onNetworkViewabilityEvent(@NotNull m5 actionEvent, @Nullable eb0 bmError) {
        actionEvent.getClass();
        processViewabilityEvent(actionEvent, bmError);
        if (actionEvent.b && bmError == null) {
            processNetworkVisibilityEventShown();
        }
    }

    @Override // io.bidmachine.AdProcessCallback
    public void onVisibilityTrackerViewabilityEvent(@NotNull m5 actionEvent, @Nullable eb0 bmError) {
        actionEvent.getClass();
        processViewabilityEvent(actionEvent, bmError);
        if (actionEvent.b && bmError == null) {
            processVisibilityTrackerShown();
        }
    }

    @Override // io.bidmachine.AdProcessCallback
    public void processClickVerified(@Nullable SystemComponent systemComponent, @Nullable a91 clickData) {
        AdResponse adResponse = getAdResponse();
        if (adResponse != null) {
            az5.b(adResponse.tag, new kd(10, adResponse));
            adResponse.processClickVerified(systemComponent, clickData);
        }
        executeOnCallback(new a(systemComponent, clickData));
    }

    @Override // io.bidmachine.AdProcessCallback
    public void processClicked(@Nullable SystemComponent systemComponent, @Nullable a91 clickData) {
        AdResponse adResponse = getAdResponse();
        if (adResponse == null) {
            processClickVerified(systemComponent, clickData);
        } else if (adResponse.processClicked()) {
            processClickVerified(systemComponent, clickData);
        }
    }

    @Override // io.bidmachine.AdProcessCallback
    public void processClosed() {
        AdResponse adResponse = getAdResponse();
        if (adResponse != null) {
            az5.b(adResponse.tag, new defpackage.j(5, this, adResponse));
            adResponse.processClosed(this.isFinished);
        }
        executeOnCallback(b.a);
    }

    @Override // io.bidmachine.AdProcessCallback
    public void processDestroy() {
        executeOnCallback(c.a);
        AdResponse adResponse = getAdResponse();
        if (adResponse != null) {
            az5.b(adResponse.tag, new kd(14, adResponse));
            adResponse.destroy();
        }
    }

    @Override // io.bidmachine.AdProcessCallback
    public void processExpired() {
        AdResponse adResponse = getAdResponse();
        if (adResponse != null) {
            az5.b(adResponse.tag, new kd(8, adResponse));
            adResponse.processExpired();
        } else {
            adResponse = null;
        }
        executeOnCallback(d.a);
        if (adResponse != null) {
            adResponse.notifyExpired(false);
        }
        processDestroy();
    }

    @Override // io.bidmachine.AdProcessCallback
    public void processFillAd() {
        AdResponse adResponse = getAdResponse();
        if (adResponse != null) {
            az5.b(adResponse.tag, new kd(11, adResponse));
            adResponse.processFillAd();
        }
        executeOnCallback(e.a);
    }

    @Override // io.bidmachine.AdProcessCallback
    public void processFinished() {
        AdResponse adResponse = getAdResponse();
        if (adResponse != null) {
            az5.b(adResponse.tag, new kd(12, adResponse));
            adResponse.processFinished();
            this.isFinished = true;
        }
        executeOnCallback(f.a);
    }

    @Override // io.bidmachine.AdProcessCallback
    public void processLoadFail(@NotNull eb0 bmError) {
        bmError.getClass();
        if (this.isLoadTracked.compareAndSet(false, true)) {
            this.isLoaded.set(false);
            this.isLoading.set(false);
            AdResponse adResponse = getAdResponse();
            if (adResponse != null) {
                az5.b(adResponse.tag, new ce(bmError, 2));
                adResponse.processLoadFail(bmError);
            }
            executeOnCallback(new g(bmError));
            processDestroy();
        }
    }

    @Override // io.bidmachine.AdProcessCallback
    public void processLoadSuccess() {
        if (this.isLoadTracked.compareAndSet(false, true)) {
            this.isLoaded.set(true);
            this.isLoading.set(false);
            AdResponse adResponse = getAdResponse();
            if (adResponse != null) {
                az5.b(adResponse.tag, new kd(16, adResponse));
                adResponse.processLoadSuccess();
            }
            UserAgentManager.updateWebViewUserAgent();
            executeOnCallback(h.a);
        }
    }

    public final void processNetworkVisibilityEventShown() {
        if (this.isShownTracked.compareAndSet(false, true) && canSendShownCallback()) {
            processResultShown$default(this, null, 1, null);
        }
    }

    public final void processResultShown(@Nullable Function1<? super AdResponse, Unit> postback) {
        if (this.isResultShownTracked.compareAndSet(false, true)) {
            AdResponse adResponse = getAdResponse();
            if (adResponse != null) {
                az5.b(adResponse.tag, new kd(15, adResponse));
                adResponse.processShown();
                if (postback != null) {
                    postback.invoke(adResponse);
                }
            }
            executeOnCallback(i.a);
        }
    }

    @Override // io.bidmachine.AdProcessCallback
    public void processShowFail(@NotNull eb0 bmError) {
        bmError.getClass();
        AdResponse adResponse = getAdResponse();
        if (adResponse != null) {
            az5.b(adResponse.tag, new ce(bmError, 1));
            adResponse.processShowFail(bmError);
        }
        executeOnCallback(new j(bmError));
    }

    @Override // io.bidmachine.AdProcessCallback
    public void processShown() {
        if (this.isShownTracked.compareAndSet(false, true) && canSendShownCallback()) {
            processResultShown(new k());
        }
    }

    public final void processViewabilityEvent(@NotNull m5 actionEvent, @Nullable eb0 bmError) {
        actionEvent.getClass();
        AdResponse adResponse = getAdResponse();
        if (adResponse == null) {
            return;
        }
        int i2 = actionEvent.a;
        TrackEventType trackEventTypeFromNumber = TrackEventType.fromNumber(i2);
        if (trackEventTypeFromNumber == null) {
            az5.f(adResponse.tag, new ie(i2, adResponse));
            return;
        }
        if (this.trackedEvents.add(trackEventTypeFromNumber)) {
            b7a b7aVar = adResponse.tag;
            if (bmError != null) {
                az5.f(b7aVar, new defpackage.j(3, actionEvent, bmError));
            } else {
                az5.b(b7aVar, new defpackage.j(4, actionEvent, adResponse));
            }
            adResponse.eventFinish(trackEventTypeFromNumber, actionEvent.b, bmError);
        }
    }

    @Override // io.bidmachine.AdProcessCallback
    public void processVisibilityTrackerShown() {
        if (this.isVisibilityTrackerShownTracked.compareAndSet(false, true) && canSendShownCallback()) {
            processResultShown$default(this, null, 1, null);
        }
    }

    public final void removeCallback(@NotNull AdProcessCallback adProcessCallback) {
        adProcessCallback.getClass();
        synchronized (this.mutexCallback) {
            this.adProcessCallbackMap.remove(adProcessCallback);
        }
    }

    @Override // io.bidmachine.AdProcessCallback
    public void setVisibilitySource(@NotNull VisibilitySource visibilitySource) {
        visibilitySource.getClass();
        this.visibilitySource = visibilitySource;
    }
}
