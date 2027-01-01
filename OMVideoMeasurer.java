package io.bidmachine.ads.networks.adaptiverendering.measurer;

import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.appodeal.adsession.AdEvents;
import com.iab.omid.library.appodeal.adsession.VerificationScriptResource;
import com.iab.omid.library.appodeal.adsession.media.MediaEvents;
import com.iab.omid.library.appodeal.adsession.media.Position;
import com.iab.omid.library.appodeal.adsession.media.VastProperties;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.az5;
import defpackage.gb7;
import defpackage.gi5;
import defpackage.hb7;
import defpackage.jb7;
import defpackage.rya;
import io.bidmachine.ads.networks.adaptiverendering.measurer.OMVideoMeasurer;
import io.bidmachine.rendering.measurer.VideoMeasurer;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 22\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u00013B\u001f\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001a\u0010\rJ\u000f\u0010\u001b\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001b\u0010\rJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001c\u0010\rJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\rJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001e\u0010\rJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010\rJ\u0019\u0010 \u001a\u00020\u000b2\b\b\u0001\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\"\u0010\rJ\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020#H\u0014¢\u0006\u0004\b%\u0010&R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b(\u0010)R\u0017\u0010+\u001a\u00020*8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0014\u00100\u001a\u00020/8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u00101¨\u00064"}, d2 = {"Lio/bidmachine/ads/networks/adaptiverendering/measurer/OMVideoMeasurer;", "Lio/bidmachine/ads/networks/adaptiverendering/measurer/OMMeasurer;", "Landroid/view/View;", "Lio/bidmachine/rendering/measurer/VideoMeasurer;", "", "Lcom/iab/omid/library/appodeal/adsession/VerificationScriptResource;", "verificationScriptResourceList", "", "skipOffsetSec", "<init>", "(Ljava/util/List;Ljava/lang/Float;)V", "", "startAdSession", "()V", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "onViewCreated", "(Landroid/view/View;)V", "onViewReady", "Landroid/view/ViewGroup;", "container", "onViewAddedToContainer", "(Landroid/view/View;Landroid/view/ViewGroup;)V", "durationMs", "volume", "onMediaStarted", "(FF)V", "onMediaFirstQuartile", "onMediaMidpoint", "onMediaThirdQuartile", "onMediaCompleted", "onMediaPaused", "onMediaResumed", "onMediaVolumeChanged", "(F)V", "onMediaSkipped", "Lcom/iab/omid/library/appodeal/adsession/AdEvents;", "adEvents", "onAdLoaded", "(Lcom/iab/omid/library/appodeal/adsession/AdEvents;)V", "Ljava/util/List;", "getVerificationScriptResourceList", "()Ljava/util/List;", "Lcom/iab/omid/library/appodeal/adsession/media/VastProperties;", "vastProperties", "Lcom/iab/omid/library/appodeal/adsession/media/VastProperties;", "getVastProperties", "()Lcom/iab/omid/library/appodeal/adsession/media/VastProperties;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isMediaSkipped", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Companion", "jb7", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class OMVideoMeasurer extends OMMeasurer<View> implements VideoMeasurer {

    @NotNull
    public static final jb7 Companion = new jb7();
    private static final boolean IS_AUTO_PLAY = true;

    @NotNull
    private final AtomicBoolean isMediaSkipped;

    @NotNull
    private final VastProperties vastProperties;

    @NotNull
    private final List<VerificationScriptResource> verificationScriptResourceList;

    public OMVideoMeasurer(@NotNull List<VerificationScriptResource> list, @Nullable Float f) {
        VastProperties vastPropertiesCreateVastPropertiesForNonSkippableMedia;
        list.getClass();
        this.verificationScriptResourceList = list;
        if (f == null || f.floatValue() < 0.0f) {
            vastPropertiesCreateVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
            vastPropertiesCreateVastPropertiesForNonSkippableMedia.getClass();
        } else {
            vastPropertiesCreateVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForSkippableMedia(f.floatValue(), true, Position.STANDALONE);
            vastPropertiesCreateVastPropertiesForNonSkippableMedia.getClass();
        }
        this.vastProperties = vastPropertiesCreateVastPropertiesForNonSkippableMedia;
        this.isMediaSkipped = new AtomicBoolean(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMediaCompleted$lambda$9(OMVideoMeasurer oMVideoMeasurer) {
        oMVideoMeasurer.getClass();
        try {
            oMVideoMeasurer.onMediaSkipped();
            MediaEvents mediaEvents = oMVideoMeasurer.getMediaEvents();
            if (mediaEvents != null) {
                mediaEvents.complete();
                oMVideoMeasurer.log("onMediaCompleted");
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMediaFirstQuartile$lambda$3(OMVideoMeasurer oMVideoMeasurer) {
        oMVideoMeasurer.getClass();
        try {
            MediaEvents mediaEvents = oMVideoMeasurer.getMediaEvents();
            if (mediaEvents != null) {
                mediaEvents.firstQuartile();
                oMVideoMeasurer.log("onMediaFirstQuartile");
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMediaMidpoint$lambda$5(OMVideoMeasurer oMVideoMeasurer) {
        oMVideoMeasurer.getClass();
        try {
            MediaEvents mediaEvents = oMVideoMeasurer.getMediaEvents();
            if (mediaEvents != null) {
                mediaEvents.midpoint();
                oMVideoMeasurer.log("onMediaMidpoint");
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMediaPaused$lambda$11(OMVideoMeasurer oMVideoMeasurer) {
        oMVideoMeasurer.getClass();
        try {
            MediaEvents mediaEvents = oMVideoMeasurer.getMediaEvents();
            if (mediaEvents != null) {
                mediaEvents.pause();
                oMVideoMeasurer.log("onMediaPaused");
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMediaResumed$lambda$13(OMVideoMeasurer oMVideoMeasurer) {
        oMVideoMeasurer.getClass();
        try {
            MediaEvents mediaEvents = oMVideoMeasurer.getMediaEvents();
            if (mediaEvents != null) {
                mediaEvents.resume();
                oMVideoMeasurer.log("onMediaResumed");
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMediaSkipped$lambda$17(OMVideoMeasurer oMVideoMeasurer) {
        oMVideoMeasurer.getClass();
        try {
            MediaEvents mediaEvents = oMVideoMeasurer.getMediaEvents();
            if (mediaEvents != null) {
                mediaEvents.skipped();
                oMVideoMeasurer.log("onMediaSkipped");
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMediaStarted$lambda$1(OMVideoMeasurer oMVideoMeasurer, float f, float f2) {
        oMVideoMeasurer.getClass();
        try {
            MediaEvents mediaEvents = oMVideoMeasurer.getMediaEvents();
            if (mediaEvents != null) {
                mediaEvents.start(f / 1000.0f, f2);
                oMVideoMeasurer.log("onMediaStarted");
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMediaThirdQuartile$lambda$7(OMVideoMeasurer oMVideoMeasurer) {
        oMVideoMeasurer.getClass();
        try {
            MediaEvents mediaEvents = oMVideoMeasurer.getMediaEvents();
            if (mediaEvents != null) {
                mediaEvents.thirdQuartile();
                oMVideoMeasurer.log("onMediaThirdQuartile");
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onMediaVolumeChanged$lambda$15(OMVideoMeasurer oMVideoMeasurer, float f) {
        oMVideoMeasurer.getClass();
        try {
            MediaEvents mediaEvents = oMVideoMeasurer.getMediaEvents();
            if (mediaEvents != null) {
                mediaEvents.volumeChange(f);
                oMVideoMeasurer.log("onMediaVolumeChanged");
            }
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    private final void startAdSession() {
        rya.l(new gi5(this, 12));
    }

    @NotNull
    public final VastProperties getVastProperties() {
        return this.vastProperties;
    }

    @NotNull
    public final List<VerificationScriptResource> getVerificationScriptResourceList() {
        return this.verificationScriptResourceList;
    }

    @Override // io.bidmachine.ads.networks.adaptiverendering.measurer.OMMeasurer
    public void onAdLoaded(@NotNull AdEvents adEvents) throws Throwable {
        adEvents.getClass();
        adEvents.loaded(this.vastProperties);
    }

    @Override // io.bidmachine.rendering.measurer.VideoMeasurer
    public void onMediaCompleted() {
        rya.l(new gb7(this, 6));
    }

    @Override // io.bidmachine.rendering.measurer.VideoMeasurer
    public void onMediaFirstQuartile() {
        rya.l(new gb7(this, 0));
    }

    @Override // io.bidmachine.rendering.measurer.VideoMeasurer
    public void onMediaMidpoint() {
        rya.l(new gb7(this, 5));
    }

    @Override // io.bidmachine.rendering.measurer.VideoMeasurer
    public void onMediaPaused() {
        rya.l(new gb7(this, 3));
    }

    @Override // io.bidmachine.rendering.measurer.VideoMeasurer
    public void onMediaResumed() {
        rya.l(new gb7(this, 1));
    }

    @Override // io.bidmachine.rendering.measurer.VideoMeasurer
    public void onMediaSkipped() {
        if (this.isMediaSkipped.compareAndSet(false, true)) {
            rya.l(new gb7(this, 2));
        }
    }

    @Override // io.bidmachine.rendering.measurer.VideoMeasurer
    public void onMediaStarted(final float durationMs, final float volume) {
        rya.l(new Runnable() { // from class: ib7
            @Override // java.lang.Runnable
            public final void run() {
                OMVideoMeasurer.onMediaStarted$lambda$1(this.a, durationMs, volume);
            }
        });
    }

    @Override // io.bidmachine.rendering.measurer.VideoMeasurer
    public void onMediaThirdQuartile() {
        rya.l(new gb7(this, 4));
    }

    @Override // io.bidmachine.rendering.measurer.VideoMeasurer
    public void onMediaVolumeChanged(float volume) {
        rya.l(new hb7(this, volume, 0));
    }

    @Override // io.bidmachine.ads.networks.adaptiverendering.measurer.OMMeasurer, io.bidmachine.rendering.measurer.Measurer
    public void onViewAddedToContainer(@NotNull View view, @NotNull ViewGroup container) {
        view.getClass();
        container.getClass();
        registerView(container);
    }

    @Override // io.bidmachine.ads.networks.adaptiverendering.measurer.OMMeasurer, io.bidmachine.rendering.measurer.Measurer
    public void onViewCreated(@NotNull View view) {
        view.getClass();
        startAdSession();
    }

    @Override // io.bidmachine.ads.networks.adaptiverendering.measurer.OMMeasurer, io.bidmachine.rendering.measurer.Measurer
    public void onViewReady(@NotNull View view) {
        view.getClass();
        trackLoaded();
    }
}
