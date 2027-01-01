package io.bidmachine.internal;

import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.appodeal.adsession.AdEvents;
import com.iab.omid.library.appodeal.adsession.AdSession;
import com.iab.omid.library.appodeal.adsession.AdSessionConfiguration;
import com.iab.omid.library.appodeal.adsession.AdSessionContext;
import com.iab.omid.library.appodeal.adsession.ErrorType;
import com.iab.omid.library.appodeal.adsession.media.MediaEvents;
import defpackage.az5;
import defpackage.ky0;
import defpackage.m6c;
import defpackage.n6c;
import defpackage.o6c;
import defpackage.rya;
import defpackage.y7a;
import defpackage.yq4;
import io.bidmachine.iab.measurer.AdMeasurer;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class r implements AdMeasurer {
    private final boolean a;
    private final AtomicBoolean b;
    private final AtomicBoolean c;
    private AdSession d;
    private AdEvents e;
    private MediaEvents f;
    private WeakReference g;

    public r(boolean z) {
        this.a = z;
        this.b = new AtomicBoolean(false);
        this.c = new AtomicBoolean(false);
    }

    public abstract void a(AdEvents adEvents);

    public void a(AdSessionConfiguration adSessionConfiguration, AdSessionContext adSessionContext) {
        try {
            AdSession adSessionCreateAdSession = AdSession.createAdSession(adSessionConfiguration, adSessionContext);
            this.d = adSessionCreateAdSession;
            this.e = AdEvents.createAdEvents(adSessionCreateAdSession);
            if (adSessionConfiguration.isNativeMediaEventsOwner()) {
                this.f = MediaEvents.createMediaEvents(this.d);
            }
            a(this.d);
            this.d.start();
            a(this.e);
            b("prepareAdSession");
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    public boolean b() {
        return this.d != null;
    }

    public void c() {
        if (this.b.compareAndSet(false, true)) {
            rya.l(new m6c(this, 3));
        }
    }

    @Override // io.bidmachine.iab.measurer.AdMeasurer
    public void onAdClicked() {
        rya.l(new m6c(this, 4));
    }

    @Override // io.bidmachine.iab.measurer.AdMeasurer
    public void onAdShown() {
        if (this.a) {
            return;
        }
        c();
    }

    @Override // io.bidmachine.iab.measurer.AdMeasurer
    public void onError(yq4 yq4Var) {
        a(yq4Var.b);
    }

    public void onMediaCompleted() {
        rya.l(new m6c(this, 8));
    }

    public void onMediaFirstQuartile() {
        rya.l(new m6c(this, 5));
    }

    public void onMediaMidpoint() {
        rya.l(new m6c(this, 6));
    }

    public void onMediaPaused() {
        rya.l(new m6c(this, 9));
    }

    public void onMediaResumed() {
        rya.l(new m6c(this, 0));
    }

    public void onMediaSkipped() {
        if (this.c.compareAndSet(false, true)) {
            rya.l(new m6c(this, 1));
        }
    }

    public void onMediaStarted(float f, float f2) {
        rya.l(new o6c(this, f, f2));
    }

    public void onMediaThirdQuartile() {
        rya.l(new m6c(this, 7));
    }

    public void onMediaVolumeChanged(float f) {
        rya.l(new n6c(this, f));
    }

    @Override // io.bidmachine.iab.measurer.AdMeasurer
    public void registerAdContainer(ViewGroup viewGroup) {
        rya.l(new y7a(this, 7, viewGroup, false));
    }

    public void b(String str) {
        az5.c("AdMeasurer", str);
    }

    public r() {
        this(false);
    }

    @Override // io.bidmachine.iab.measurer.AdMeasurer
    public void onAdViewReady(View view) {
    }

    @Override // io.bidmachine.iab.measurer.AdMeasurer
    public void registerAdView(View view) {
    }

    private void a(AdSession adSession) {
        WeakReference weakReference = this.g;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (view != null) {
            a(adSession, view);
        }
        this.g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(AdSession adSession, View view) {
        adSession.registerAdView(view);
        b("registerAdView");
    }

    public void a() {
        rya.l(new m6c(this, 2));
    }

    public void a(String str) {
        a(ErrorType.GENERIC, str);
    }

    private void a(ErrorType errorType, String str) {
        rya.l(new ky0(this, errorType, str, false, 16));
    }
}
