package io.bidmachine.ads.networks.adaptiverendering.measurer;

import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.fido.u2f.api.common.ErrorResponseData;
import com.iab.omid.library.appodeal.adsession.AdEvents;
import com.iab.omid.library.appodeal.adsession.AdSession;
import com.iab.omid.library.appodeal.adsession.AdSessionConfiguration;
import com.iab.omid.library.appodeal.adsession.AdSessionContext;
import com.iab.omid.library.appodeal.adsession.ErrorType;
import com.iab.omid.library.appodeal.adsession.media.InteractionType;
import com.iab.omid.library.appodeal.adsession.media.MediaEvents;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.az5;
import defpackage.b7a;
import defpackage.bw4;
import defpackage.eb3;
import defpackage.fb7;
import defpackage.oi5;
import defpackage.rya;
import io.bidmachine.rendering.measurer.Measurer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b&\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\u0005J\u001f\u0010\f\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0005J\u000f\u0010\u0017\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0005J\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001e\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0004¢\u0006\u0004\b \u0010\u0005J\u0015\u0010\f\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010!J\u0015\u0010\"\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\"\u0010!J\u000f\u0010$\u001a\u00020#H\u0004¢\u0006\u0004\b$\u0010%J\u0017\u0010'\u001a\u00020\u00062\u0006\u0010&\u001a\u00020\nH\u0004¢\u0006\u0004\b'\u0010!J\u000f\u0010)\u001a\u00020(H\u0014¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\u00062\u0006\u0010,\u001a\u00020+H%¢\u0006\u0004\b-\u0010.J\u001f\u00103\u001a\u00020\u00062\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0005¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u0001H\u0004¢\u0006\u0004\b5\u0010\u0010R\u0014\u00107\u001a\u0002068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u0010:\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010<\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010;R\u0014\u0010=\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010;R\u0018\u0010?\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010,\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010AR$\u0010C\u001a\u0004\u0018\u00010B8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010H¨\u0006I"}, d2 = {"Lio/bidmachine/ads/networks/adaptiverendering/measurer/OMMeasurer;", "Landroid/view/View;", "AdView", "Lio/bidmachine/rendering/measurer/Measurer;", "<init>", "()V", "", "trackImpression", "Lcom/iab/omid/library/appodeal/adsession/ErrorType;", "errorType", "", ErrorResponseData.JSON_ERROR_MESSAGE, "trackError", "(Lcom/iab/omid/library/appodeal/adsession/ErrorType;Ljava/lang/String;)V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;)V", "onViewReady", "Landroid/view/ViewGroup;", "container", "onViewAddedToContainer", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "onShown", "onClicked", "Leb3;", "error", "onError", "(Leb3;)V", "Ljava/lang/Runnable;", "postback", "destroy", "(Ljava/lang/Runnable;)V", "trackLoaded", "(Ljava/lang/String;)V", "trackVideoError", "", "isSessionPrepared", "()Z", "message", "log", "", "getDestroyDelayMs", "()J", "Lcom/iab/omid/library/appodeal/adsession/AdEvents;", "adEvents", "onAdLoaded", "(Lcom/iab/omid/library/appodeal/adsession/AdEvents;)V", "Lcom/iab/omid/library/appodeal/adsession/AdSessionConfiguration;", "adSessionConfiguration", "Lcom/iab/omid/library/appodeal/adsession/AdSessionContext;", "adSessionContext", "prepareAdSession", "(Lcom/iab/omid/library/appodeal/adsession/AdSessionConfiguration;Lcom/iab/omid/library/appodeal/adsession/AdSessionContext;)V", "registerView", "Lb7a;", "tag", "Lb7a;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isLoadedTracked", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isShownTracked", "isImpressionPending", "Lcom/iab/omid/library/appodeal/adsession/AdSession;", "adSession", "Lcom/iab/omid/library/appodeal/adsession/AdSession;", "Lcom/iab/omid/library/appodeal/adsession/AdEvents;", "Lcom/iab/omid/library/appodeal/adsession/media/MediaEvents;", "mediaEvents", "Lcom/iab/omid/library/appodeal/adsession/media/MediaEvents;", "getMediaEvents", "()Lcom/iab/omid/library/appodeal/adsession/media/MediaEvents;", "setMediaEvents", "(Lcom/iab/omid/library/appodeal/adsession/media/MediaEvents;)V", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public abstract class OMMeasurer<AdView extends View> implements Measurer<AdView> {

    @Nullable
    private AdEvents adEvents;

    @Nullable
    private AdSession adSession;

    @Nullable
    private MediaEvents mediaEvents;

    @NotNull
    private final b7a tag = new b7a("OMMeasurer");

    @NotNull
    private final AtomicBoolean isLoadedTracked = new AtomicBoolean(false);

    @NotNull
    private final AtomicBoolean isShownTracked = new AtomicBoolean(false);

    @NotNull
    private final AtomicBoolean isImpressionPending = new AtomicBoolean(false);

    /* JADX INFO: Access modifiers changed from: private */
    public static final void destroy$lambda$2(OMMeasurer oMMeasurer, Runnable runnable, Handler handler) {
        oMMeasurer.getClass();
        handler.getClass();
        try {
            oMMeasurer.mediaEvents = null;
            oMMeasurer.adEvents = null;
            AdSession adSession = oMMeasurer.adSession;
            if (adSession != null) {
                adSession.finish();
            }
            oMMeasurer.log("destroy");
            if (runnable != null) {
                handler.postDelayed(runnable, oMMeasurer.getDestroyDelayMs());
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onClicked$lambda$1(OMMeasurer oMMeasurer) {
        oMMeasurer.getClass();
        try {
            MediaEvents mediaEvents = oMMeasurer.mediaEvents;
            if (mediaEvents != null) {
                mediaEvents.adUserInteraction(InteractionType.CLICK);
                oMMeasurer.log("onAdClicked");
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void registerView$lambda$8(OMMeasurer oMMeasurer, View view) {
        oMMeasurer.getClass();
        view.getClass();
        try {
            AdSession adSession = oMMeasurer.adSession;
            if (adSession != null) {
                adSession.registerAdView(view);
                oMMeasurer.log("registerView");
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    private final void trackError(ErrorType errorType, String errorMessage) {
        rya.l(new bw4(this, 15, errorType, errorMessage));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void trackError$lambda$6(OMMeasurer oMMeasurer, ErrorType errorType, String str) {
        oMMeasurer.getClass();
        errorType.getClass();
        str.getClass();
        try {
            AdSession adSession = oMMeasurer.adSession;
            if (adSession != null) {
                adSession.error(errorType, str);
                oMMeasurer.log("error");
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    private final void trackImpression() {
        rya.l(new fb7(this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void trackImpression$lambda$4(OMMeasurer oMMeasurer) {
        oMMeasurer.getClass();
        try {
            AdEvents adEvents = oMMeasurer.adEvents;
            if (oMMeasurer.isSessionPrepared() && adEvents != null && oMMeasurer.isLoadedTracked.get() && oMMeasurer.isImpressionPending.compareAndSet(true, false)) {
                adEvents.impressionOccurred();
                oMMeasurer.log("onAdShown");
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void trackLoaded$lambda$3(OMMeasurer oMMeasurer) {
        oMMeasurer.getClass();
        try {
            AdEvents adEvents = oMMeasurer.adEvents;
            if (oMMeasurer.isSessionPrepared() && adEvents != null) {
                oMMeasurer.onAdLoaded(adEvents);
                oMMeasurer.log("onAdLoaded");
                oMMeasurer.trackImpression();
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void destroy(@Nullable Runnable postback) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            looperMyLooper = Looper.getMainLooper();
        }
        rya.l(new bw4(this, postback, new Handler(looperMyLooper)));
    }

    public long getDestroyDelayMs() {
        return 0L;
    }

    @Nullable
    public final MediaEvents getMediaEvents() {
        return this.mediaEvents;
    }

    public final boolean isSessionPrepared() {
        return this.adSession != null;
    }

    public final void log(@NotNull String message) {
        message.getClass();
        az5.c(this.tag, message);
    }

    public abstract void onAdLoaded(@NotNull AdEvents adEvents) throws Throwable;

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onClicked() {
        rya.l(new fb7(this, 2));
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onError(@NotNull eb3 error) {
        error.getClass();
        trackError(error.a);
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onShown() {
        if (this.isShownTracked.compareAndSet(false, true)) {
            this.isImpressionPending.set(true);
            trackImpression();
        }
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onViewAddedToContainer(@NotNull AdView view, @NotNull ViewGroup container) {
        view.getClass();
        container.getClass();
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onViewCreated(@NotNull AdView view) {
        view.getClass();
    }

    @Override // io.bidmachine.rendering.measurer.Measurer
    public void onViewReady(@NotNull AdView view) {
        view.getClass();
    }

    public final void prepareAdSession(@NotNull AdSessionConfiguration adSessionConfiguration, @NotNull AdSessionContext adSessionContext) {
        adSessionConfiguration.getClass();
        adSessionContext.getClass();
        try {
            AdSession adSessionCreateAdSession = AdSession.createAdSession(adSessionConfiguration, adSessionContext);
            this.adSession = adSessionCreateAdSession;
            this.adEvents = AdEvents.createAdEvents(adSessionCreateAdSession);
            if (adSessionConfiguration.isNativeMediaEventsOwner()) {
                this.mediaEvents = MediaEvents.createMediaEvents(this.adSession);
            }
            AdSession adSession = this.adSession;
            if (adSession != null) {
                adSession.start();
            }
            log("prepareAdSession");
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    public final void registerView(@NotNull View view) {
        view.getClass();
        rya.l(new oi5(26, this, view));
    }

    public final void setMediaEvents(@Nullable MediaEvents mediaEvents) {
        this.mediaEvents = mediaEvents;
    }

    public final void trackLoaded() {
        if (this.isLoadedTracked.compareAndSet(false, true)) {
            rya.l(new fb7(this, 1));
        }
    }

    public final void trackVideoError(@NotNull String errorMessage) {
        errorMessage.getClass();
        trackError(ErrorType.VIDEO, errorMessage);
    }

    public final void trackError(@NotNull String errorMessage) {
        errorMessage.getClass();
        trackError(ErrorType.GENERIC, errorMessage);
    }
}
