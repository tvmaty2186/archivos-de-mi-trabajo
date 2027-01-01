package com.applovin.impl;

import android.text.TextUtils;
import android.webkit.WebView;
import com.applovin.impl.sdk.utils.StringUtils;
import com.iab.omid.library.applovin.adsession.AdSession;
import com.iab.omid.library.applovin.adsession.AdSessionConfiguration;
import com.iab.omid.library.applovin.adsession.AdSessionContext;
import com.iab.omid.library.applovin.adsession.CreativeType;
import com.iab.omid.library.applovin.adsession.ImpressionType;
import com.iab.omid.library.applovin.adsession.Owner;
import com.iab.omid.library.applovin.adsession.VerificationScriptResource;
import com.iab.omid.library.applovin.adsession.media.InteractionType;
import com.iab.omid.library.applovin.adsession.media.MediaEvents;
import com.iab.omid.library.applovin.adsession.media.Position;
import com.iab.omid.library.applovin.adsession.media.VastProperties;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.h6c;
import defpackage.i30;
import defpackage.l2c;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class q4 extends k4 {
    static final /* synthetic */ boolean p = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final v7 f625h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final AtomicBoolean f626i;
    private MediaEvents j;
    private final VastProperties k;
    private final AtomicBoolean l;
    private final AtomicBoolean m;
    private final AtomicBoolean n;
    private final AtomicBoolean o;

    public q4(v7 v7Var) {
        super(v7Var);
        this.f626i = new AtomicBoolean();
        this.l = new AtomicBoolean();
        this.m = new AtomicBoolean();
        this.n = new AtomicBoolean();
        this.o = new AtomicBoolean();
        this.f625h = v7Var;
        float fM1 = v7Var.m1();
        if (v7Var.m1() == -1) {
            this.k = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        } else {
            this.k = VastProperties.createVastPropertiesForSkippableMedia(fM1, true, Position.STANDALONE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void k() {
        this.j.bufferFinish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void l() {
        this.j.bufferStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void m() {
        this.j.adUserInteraction(InteractionType.CLICK);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void n() {
        this.j.complete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        this.j.firstQuartile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        this.g.loaded(this.k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void q() {
        this.j.midpoint();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        this.j.pause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void s() {
        this.j.resume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void t() {
        this.j.skipped();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void u() {
        this.j.thirdQuartile();
    }

    public void A() {
        b("track resumed", new h6c(this, 5));
    }

    public void B() {
        b("track skipped", new h6c(this, 7));
    }

    public void C() {
        if (this.o.compareAndSet(false, true)) {
            b("track third quartile", new h6c(this, 6));
        }
    }

    @Override // com.applovin.impl.k4
    public AdSessionContext a(WebView webView) {
        if (!p && this.f625h.e1() == null) {
            l2c.o();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (w7 w7Var : this.f625h.e1().b()) {
            List<c8> listC = w7Var.c();
            if (listC.isEmpty()) {
                h8.a(w7Var.b(), a8.FAILED_TO_LOAD_RESOURCE, this.b);
            } else {
                ArrayList arrayList2 = new ArrayList();
                for (c8 c8Var : listC) {
                    if (CampaignEx.KEY_OMID.equalsIgnoreCase(c8Var.b())) {
                        arrayList2.add(c8Var);
                    }
                }
                if (arrayList2.isEmpty()) {
                    h8.a(w7Var.b(), a8.API_FRAMEWORK_OR_LANGUAGE_TYPE_NOT_SUPPORTED, this.b);
                } else {
                    ArrayList arrayList3 = new ArrayList();
                    int size = arrayList2.size();
                    int i2 = 0;
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList2.get(i3);
                        i3++;
                        try {
                            arrayList3.add(new URL(((c8) obj).c()));
                        } catch (Throwable th) {
                            if (com.applovin.impl.sdk.p.a()) {
                                this.c.a(this.d, "Failed to parse JavaScript resource url", th);
                            }
                        }
                    }
                    if (arrayList3.isEmpty()) {
                        h8.a(w7Var.b(), a8.FAILED_TO_LOAD_RESOURCE, this.b);
                    } else {
                        String strE = w7Var.e();
                        String strD = w7Var.d();
                        if (!StringUtils.isValidString(strE) || StringUtils.isValidString(strD)) {
                            int size2 = arrayList3.size();
                            while (i2 < size2) {
                                Object obj2 = arrayList3.get(i2);
                                i2++;
                                URL url = (URL) obj2;
                                arrayList.add(StringUtils.isValidString(strE) ? VerificationScriptResource.createVerificationScriptResourceWithParameters(strD, url, strE) : VerificationScriptResource.createVerificationScriptResourceWithoutParameters(url));
                            }
                        } else {
                            h8.a(w7Var.b(), a8.FAILED_TO_LOAD_RESOURCE, this.b);
                        }
                    }
                }
            }
        }
        String strA = this.b.g0().a();
        if (TextUtils.isEmpty(strA)) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.b(this.d, "JavaScript SDK content not loaded successfully");
            }
            return null;
        }
        try {
            return AdSessionContext.createNativeAdSessionContext(this.b.g0().b(), strA, arrayList, this.f625h.getOpenMeasurementContentUrl(), this.f625h.getOpenMeasurementCustomReferenceData());
        } catch (Throwable th2) {
            if (!com.applovin.impl.sdk.p.a()) {
                return null;
            }
            this.c.a(this.d, "Failed to create ad session context", th2);
            return null;
        }
    }

    public void b(final float f, final boolean z) {
        if (this.l.compareAndSet(false, true)) {
            b("track started", new Runnable() { // from class: i6c
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a(f, z);
                }
            });
        }
    }

    @Override // com.applovin.impl.k4
    public void h() {
        b("track loaded", new h6c(this, 1));
    }

    public void i() {
        if (this.f626i.compareAndSet(true, false)) {
            b("buffer finished", new h6c(this, 2));
        }
    }

    public void j() {
        if (this.f626i.compareAndSet(false, true)) {
            b("buffer started", new h6c(this, 10));
        }
    }

    public void v() {
        b("track clicked", new h6c(this, 4));
    }

    public void w() {
        b("track completed", new h6c(this, 9));
    }

    public void x() {
        if (this.m.compareAndSet(false, true)) {
            b("track first quartile", new h6c(this, 8));
        }
    }

    public void y() {
        if (this.n.compareAndSet(false, true)) {
            b("track midpoint", new h6c(this, 0));
        }
    }

    public void z() {
        b("track paused", new h6c(this, 3));
    }

    public void b(boolean z) {
        b("track volume changed", new i30(this, z, 9));
    }

    @Override // com.applovin.impl.k4
    public AdSessionConfiguration a() {
        try {
            CreativeType creativeType = CreativeType.VIDEO;
            ImpressionType impressionType = ImpressionType.BEGIN_TO_RENDER;
            Owner owner = Owner.NATIVE;
            return AdSessionConfiguration.createAdSessionConfiguration(creativeType, impressionType, owner, owner, false);
        } catch (Throwable th) {
            if (!com.applovin.impl.sdk.p.a()) {
                return null;
            }
            this.c.a(this.d, "Failed to create ad session configuration", th);
            return null;
        }
    }

    @Override // com.applovin.impl.k4
    public void a(AdSession adSession) {
        try {
            this.j = MediaEvents.createMediaEvents(adSession);
        } catch (Throwable th) {
            if (com.applovin.impl.sdk.p.a()) {
                this.c.a(this.d, "Failed to create media events", th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(float f, boolean z) {
        this.j.start(f, z ? 0.0f : 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z) {
        this.j.volumeChange(z ? 0.0f : 1.0f);
    }
}
