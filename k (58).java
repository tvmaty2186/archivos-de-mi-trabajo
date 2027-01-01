package com.moloco.sdk.internal.services.bidtoken.providers;

import com.moloco.sdk.publisher.privacy.MolocoPrivacy;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.c0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class k {
    public final boolean a;
    public final MolocoPrivacy.PrivacySettings b;
    public final q c;
    public final d d;
    public final s e;
    public final h f;
    public final c0 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final m f1691h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final f f1692i;
    public final a j;
    public final o k;
    public final w l;

    public k(boolean z, MolocoPrivacy.PrivacySettings privacySettings, q qVar, d dVar, s sVar, h hVar, c0 c0Var, m mVar, f fVar, a aVar, o oVar, w wVar) {
        privacySettings.getClass();
        sVar.getClass();
        hVar.getClass();
        mVar.getClass();
        fVar.getClass();
        aVar.getClass();
        oVar.getClass();
        this.a = z;
        this.b = privacySettings;
        this.c = qVar;
        this.d = dVar;
        this.e = sVar;
        this.f = hVar;
        this.g = c0Var;
        this.f1691h = mVar;
        this.f1692i = fVar;
        this.j = aVar;
        this.k = oVar;
        this.l = wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return this.a == kVar.a && Intrinsics.b(this.b, kVar.b) && this.c.equals(kVar.c) && this.d.equals(kVar.d) && Intrinsics.b(this.e, kVar.e) && Intrinsics.b(this.f, kVar.f) && this.g.equals(kVar.g) && Intrinsics.b(this.f1691h, kVar.f1691h) && Intrinsics.b(this.f1692i, kVar.f1692i) && Intrinsics.b(this.j, kVar.j) && Intrinsics.b(this.k, kVar.k) && this.l.equals(kVar.l);
    }

    public final int hashCode() {
        return this.l.hashCode() + ((this.k.hashCode() + ((this.j.hashCode() + ((this.f1692i.hashCode() + ((this.f1691h.hashCode() + ((this.g.hashCode() + ((this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (Boolean.hashCode(this.a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ClientSignals(sdkInitialized=" + this.a + ", privacySettings=" + this.b + ", memoryInfo=" + this.c + ", appDirInfo=" + this.d + ", networkInfoSignal=" + this.e + ", batteryInfoSignal=" + this.f + ", adDataSignal=" + this.g + ", deviceSignal=" + this.f1691h + ", audioSignal=" + this.f1692i + ", accessibilitySignal=" + this.j + ", ilrdSignal=" + this.k + ", testConfigSignal=" + this.l + ')';
    }
}
