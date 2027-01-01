package io.bidmachine.internal;

import android.text.TextUtils;
import com.iab.omid.library.appodeal.adsession.AdEvents;
import com.iab.omid.library.appodeal.adsession.VerificationScriptResource;
import com.iab.omid.library.appodeal.adsession.media.Position;
import com.iab.omid.library.appodeal.adsession.media.VastProperties;
import defpackage.az5;
import defpackage.oi7;
import defpackage.pi7;
import defpackage.rya;
import defpackage.yza;
import io.bidmachine.iab.measurer.VastAdMeasurer;
import io.bidmachine.iab.vast.VastPlaybackListener;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class P extends r implements VastAdMeasurer, VastPlaybackListener {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f3191h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Float f3192i;

    public void a(String str, String str2, String str3) {
        try {
            URL url = new URL(str);
            this.f3191h.add((TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) ? VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url) : VerificationScriptResource.createVerificationScriptResourceWithParameters(str2, url, str3));
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    public void b(List list) {
        rya.l(new pi7(this, list, 1));
    }

    @Override // io.bidmachine.iab.measurer.VastAdMeasurer
    public void onVastModelLoaded(yza yzaVar) {
        rya.l(new oi7(this, yzaVar, 0));
    }

    @Override // io.bidmachine.iab.vast.VastPlaybackListener
    public void onVideoCompleted() {
        onMediaCompleted();
    }

    @Override // io.bidmachine.iab.vast.VastPlaybackListener
    public void onVideoFirstQuartile() {
        onMediaFirstQuartile();
    }

    @Override // io.bidmachine.iab.vast.VastPlaybackListener
    public void onVideoMidpoint() {
        onMediaMidpoint();
    }

    @Override // io.bidmachine.iab.vast.VastPlaybackListener
    public void onVideoPaused() {
        onMediaPaused();
    }

    @Override // io.bidmachine.iab.vast.VastPlaybackListener
    public void onVideoResumed() {
        onMediaResumed();
    }

    @Override // io.bidmachine.iab.vast.VastPlaybackListener
    public void onVideoSkipped() {
        onMediaSkipped();
    }

    @Override // io.bidmachine.iab.vast.VastPlaybackListener
    public void onVideoStarted(float f, float f2) {
        onMediaStarted(f, f2);
    }

    @Override // io.bidmachine.iab.vast.VastPlaybackListener
    public void onVideoThirdQuartile() {
        onMediaThirdQuartile();
    }

    @Override // io.bidmachine.iab.vast.VastPlaybackListener
    public void onVideoVolumeChanged(float f) {
        onMediaVolumeChanged(f);
    }

    public void a(yza yzaVar) {
        rya.l(new oi7(this, yzaVar, 1));
    }

    public void a(List list) {
        if (list == null) {
            return;
        }
        rya.l(new pi7(this, list, 0));
    }

    public void a(Float f) {
        this.f3192i = f;
    }

    @Override // io.bidmachine.internal.r
    public void a(AdEvents adEvents) {
        VastProperties vastPropertiesCreateVastPropertiesForSkippableMedia;
        Float f = this.f3192i;
        if (f == null) {
            vastPropertiesCreateVastPropertiesForSkippableMedia = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        } else {
            vastPropertiesCreateVastPropertiesForSkippableMedia = VastProperties.createVastPropertiesForSkippableMedia(f.floatValue(), true, Position.STANDALONE);
        }
        adEvents.loaded(vastPropertiesCreateVastPropertiesForSkippableMedia);
        b("onAdLoaded");
    }
}
