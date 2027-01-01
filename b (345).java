package com.vungle.ads.internal.omsdk;

import android.util.Base64;
import android.view.View;
import com.iab.omid.library.vungle.adsession.AdEvents;
import com.iab.omid.library.vungle.adsession.AdSession;
import com.iab.omid.library.vungle.adsession.AdSessionConfiguration;
import com.iab.omid.library.vungle.adsession.AdSessionContext;
import com.iab.omid.library.vungle.adsession.CreativeType;
import com.iab.omid.library.vungle.adsession.ImpressionType;
import com.iab.omid.library.vungle.adsession.Owner;
import com.iab.omid.library.vungle.adsession.Partner;
import com.iab.omid.library.vungle.adsession.VerificationScriptResource;
import com.iab.omid.library.vungle.adsession.media.InteractionType;
import com.iab.omid.library.vungle.adsession.media.MediaEvents;
import com.iab.omid.library.vungle.adsession.media.Position;
import com.iab.omid.library.vungle.adsession.media.VastProperties;
import com.vungle.ads.BuildConfig;
import com.vungle.ads.internal.model.g3;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.f94;
import defpackage.js1;
import defpackage.mq5;
import defpackage.px8;
import defpackage.wq8;
import defpackage.y02;
import defpackage.yj5;
import java.net.URL;
import kotlin.Result;
import kotlin.Unit;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b {
    public final boolean a;
    public AdSession b;
    public AdEvents c;
    public MediaEvents d;

    public b(String str, String str2, boolean z) {
        Object objH;
        str.getClass();
        str2.getClass();
        this.a = z;
        yj5 yj5VarA = mq5.a(a.a);
        try {
            px8 px8Var = Result.Companion;
            AdSessionConfiguration adSessionConfigurationA = z ? a(CreativeType.VIDEO) : a(CreativeType.NATIVE_DISPLAY);
            Partner partnerCreatePartner = Partner.createPartner(BuildConfig.OMSDK_PARTNER_NAME, BuildConfig.VERSION_NAME);
            byte[] bArrDecode = Base64.decode(str, 0);
            g3 g3Var = bArrDecode != null ? (g3) yj5VarA.a(new String(bArrDecode, Charsets.UTF_8), f94.H(yj5VarA.b, wq8.c(g3.class))) : null;
            if ((g3Var != null ? g3Var.c() : null) == null) {
                boolean z2 = u.a;
                t.b("NativeAd-OMTracker", "Invalid OMSDK data: missing vendorURL");
            } else {
                VerificationScriptResource verificationScriptResourceCreateVerificationScriptResourceWithParameters = VerificationScriptResource.createVerificationScriptResourceWithParameters(g3Var.b(), new URL(g3Var.c()), g3Var.a());
                verificationScriptResourceCreateVerificationScriptResourceWithParameters.getClass();
                this.b = AdSession.createAdSession(adSessionConfigurationA, AdSessionContext.createNativeAdSessionContext(partnerCreatePartner, str2, kotlin.collections.a.b(verificationScriptResourceCreateVerificationScriptResourceWithParameters), null, null));
            }
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            boolean z3 = u.a;
            t.a("NativeAd-OMTracker", "error occured when create omsdk adSession:", thM809exceptionOrNullimpl);
        }
    }

    public final void a(View view) {
        Object objH;
        Integer numValueOf;
        view.getClass();
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "start OM tracker");
        try {
            px8 px8Var = Result.Companion;
            AdSession adSession = this.b;
            if (adSession != null) {
                this.c = AdEvents.createAdEvents(adSession);
                if (this.a) {
                    this.d = MediaEvents.createMediaEvents(adSession);
                }
                adSession.registerAdView(view);
                adSession.start();
                if (this.a) {
                    VastProperties vastPropertiesCreateVastPropertiesForNonSkippableMedia = VastProperties.createVastPropertiesForNonSkippableMedia(false, Position.STANDALONE);
                    AdEvents adEvents = this.c;
                    if (adEvents != null) {
                        adEvents.loaded(vastPropertiesCreateVastPropertiesForNonSkippableMedia);
                    }
                } else {
                    AdEvents adEvents2 = this.c;
                    if (adEvents2 != null) {
                        adEvents2.loaded();
                    }
                }
                numValueOf = Integer.valueOf(t.a("NativeAd-OMTracker", "track event: loaded"));
            } else {
                numValueOf = null;
            }
            objH = Result.m806constructorimpl(numValueOf);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            boolean z2 = u.a;
            t.a("NativeAd-OMTracker", "error occured when start omsdk adSession:", thM809exceptionOrNullimpl);
        }
    }

    public final void b() {
        Unit unit;
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: onStateCompleted");
        try {
            px8 px8Var = Result.Companion;
            MediaEvents mediaEvents = this.d;
            if (mediaEvents != null) {
                mediaEvents.complete();
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public final void c() {
        Unit unit;
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: onStatePaused");
        try {
            px8 px8Var = Result.Companion;
            MediaEvents mediaEvents = this.d;
            if (mediaEvents != null) {
                mediaEvents.pause();
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public final void d() {
        Unit unit;
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: onStatePlay");
        try {
            px8 px8Var = Result.Companion;
            MediaEvents mediaEvents = this.d;
            if (mediaEvents != null) {
                mediaEvents.resume();
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public final void e() {
        Unit unit;
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: onUserInteraction");
        try {
            px8 px8Var = Result.Companion;
            MediaEvents mediaEvents = this.d;
            if (mediaEvents != null) {
                mediaEvents.adUserInteraction(InteractionType.CLICK);
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public final void a(float f, float f2) {
        Unit unit;
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: onQuartileStart duration=" + f + " volume=" + f2);
        try {
            px8 px8Var = Result.Companion;
            MediaEvents mediaEvents = this.d;
            if (mediaEvents != null) {
                mediaEvents.start(f, f2);
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public final void a(int i2) {
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: onQuartileChanged quartile=" + i2);
        Unit unit = null;
        if (i2 == 5) {
            try {
                px8 px8Var = Result.Companion;
                MediaEvents mediaEvents = this.d;
                if (mediaEvents != null) {
                    mediaEvents.firstQuartile();
                    unit = Unit.a;
                }
                Result.m806constructorimpl(unit);
                return;
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
                return;
            }
        }
        if (i2 == 6) {
            try {
                px8 px8Var3 = Result.Companion;
                MediaEvents mediaEvents2 = this.d;
                if (mediaEvents2 != null) {
                    mediaEvents2.midpoint();
                    unit = Unit.a;
                }
                Result.m806constructorimpl(unit);
                return;
            } catch (Throwable th2) {
                px8 px8Var4 = Result.Companion;
                js1.u(th2);
                return;
            }
        }
        if (i2 != 7) {
            return;
        }
        try {
            px8 px8Var5 = Result.Companion;
            MediaEvents mediaEvents3 = this.d;
            if (mediaEvents3 != null) {
                mediaEvents3.thirdQuartile();
                unit = Unit.a;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th3) {
            px8 px8Var6 = Result.Companion;
            js1.u(th3);
        }
    }

    public final void a(boolean z) {
        boolean z2 = u.a;
        t.a("NativeAd-OMTracker", "track event: onMuteChanged muted=" + z);
        Unit unit = null;
        if (z) {
            try {
                px8 px8Var = Result.Companion;
                MediaEvents mediaEvents = this.d;
                if (mediaEvents != null) {
                    mediaEvents.volumeChange(0.0f);
                    unit = Unit.a;
                }
                Result.m806constructorimpl(unit);
                return;
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
                return;
            }
        }
        try {
            px8 px8Var3 = Result.Companion;
            MediaEvents mediaEvents2 = this.d;
            if (mediaEvents2 != null) {
                mediaEvents2.volumeChange(1.0f);
                unit = Unit.a;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th2) {
            px8 px8Var4 = Result.Companion;
            js1.u(th2);
        }
    }

    public final void a() {
        Unit unit;
        boolean z = u.a;
        t.a("NativeAd-OMTracker", "track event: impressionOccurred");
        try {
            px8 px8Var = Result.Companion;
            AdEvents adEvents = this.c;
            if (adEvents != null) {
                adEvents.impressionOccurred();
                unit = Unit.a;
            } else {
                unit = null;
            }
            Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            js1.u(th);
        }
    }

    public static AdSessionConfiguration a(CreativeType creativeType) {
        ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
        Owner owner = Owner.NATIVE;
        AdSessionConfiguration adSessionConfigurationCreateAdSessionConfiguration = AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, creativeType == CreativeType.NATIVE_DISPLAY ? Owner.NONE : owner, false);
        adSessionConfigurationCreateAdSessionConfiguration.getClass();
        return adSessionConfigurationCreateAdSessionConfiguration;
    }
}
