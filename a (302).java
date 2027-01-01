package com.moloco.sdk.internal.publisher.nativead;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.publisher.nativead.model.j;
import com.moloco.sdk.internal.publisher.nativead.model.k;
import com.moloco.sdk.internal.publisher.nativead.model.m;
import com.moloco.sdk.publisher.NativeAd;
import com.moloco.sdk.service_locator.h;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.p0;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.r;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.q;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a implements NativeAd.Assets {
    public final Context a;
    public final r b;
    public final com.moloco.sdk.internal.b c;
    public final com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b d;
    public final com.moloco.sdk.internal.b.a e;
    public final com.moloco.sdk.acm.recorder.b f;
    public b.C0324b.a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1670h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public m f1671i;
    public final Uri j;
    public com.moloco.sdk.internal.publisher.nativead.ui.c k;
    public FrameLayout l;

    public a(Context context, r rVar, com.moloco.sdk.internal.b bVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar2, com.moloco.sdk.internal.b.a aVar, com.moloco.sdk.acm.recorder.b bVar3) {
        bVar3.getClass();
        this.a = context;
        this.b = rVar;
        this.c = bVar;
        this.d = bVar2;
        this.e = aVar;
        this.f = bVar3;
        m mVar = this.f1671i;
        this.j = mVar != null ? mVar.b(1) : null;
    }

    public static void b(ViewGroup viewGroup) {
        ViewParent parent = viewGroup.getParent();
        ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup2 != null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "NativeAdAssetsProvider", "Detaching view " + viewGroup.getClass().getSimpleName() + " from parent " + viewGroup2.getClass().getSimpleName(), null, false, 12, null);
            viewGroup2.removeView(viewGroup);
        }
    }

    public final FrameLayout a(com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar) {
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a aVar2 = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.a) this.e.invoke(aVar);
        ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.m) aVar2).g();
        boolean z = this.f1670h;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.b bVar = this.d;
        r rVar = this.b;
        Context context = this.a;
        return z ? new com.moloco.sdk.internal.publisher.nativead.ui.e(context, aVar2, rVar, bVar, this.g) : new com.moloco.sdk.internal.publisher.nativead.ui.d(context, aVar2, rVar, this.c, bVar, this.g);
    }

    @Override // com.moloco.sdk.publisher.NativeAd.Assets
    public final String getCallToActionText() {
        m mVar = this.f1671i;
        if (mVar != null) {
            return mVar.a(7);
        }
        return null;
    }

    @Override // com.moloco.sdk.publisher.NativeAd.Assets
    public final String getDescription() {
        m mVar = this.f1671i;
        if (mVar != null) {
            return mVar.a(5);
        }
        return null;
    }

    @Override // com.moloco.sdk.publisher.NativeAd.Assets
    public final Uri getIconUri() {
        m mVar = this.f1671i;
        if (mVar != null) {
            return mVar.b(0);
        }
        return null;
    }

    @Override // com.moloco.sdk.publisher.NativeAd.Assets
    public final Uri getMainImageUri() {
        return this.j;
    }

    @Override // com.moloco.sdk.publisher.NativeAd.Assets
    public final View getMediaView() {
        Uri uriB;
        FrameLayout frameLayout = this.l;
        if (frameLayout != null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "NativeAdAssetsProvider", "Using cached video view", null, false, 12, null);
            b(frameLayout);
            return frameLayout;
        }
        m mVar = this.f1671i;
        if (mVar != null) {
            k kVar = (k) mVar.d.get(2);
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.a aVar = kVar != null ? kVar.b : null;
            if (aVar != null) {
                try {
                    FrameLayout frameLayoutA = a(aVar);
                    this.l = frameLayoutA;
                    return frameLayoutA;
                } catch (NoClassDefFoundError e) {
                    MolocoLogger.error$default(MolocoLogger.INSTANCE, "NativeAdAssetsProvider", "Compose dependency not available for native video rendering, falling back to image", e, false, 8, null);
                    ((com.moloco.sdk.acm.recorder.c) this.f).a(new com.moloco.sdk.acm.d(com.moloco.sdk.internal.client_metrics_data.b.NativeAdComposeViewNotAvailable.c()));
                }
            }
        }
        com.moloco.sdk.internal.publisher.nativead.ui.c cVar = this.k;
        if (cVar != null) {
            MolocoLogger.info$default(MolocoLogger.INSTANCE, "NativeAdAssetsProvider", "Using cached image view", null, false, 12, null);
            b(cVar);
            return cVar;
        }
        m mVar2 = this.f1671i;
        if (mVar2 == null || (uriB = mVar2.b(1)) == null) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "NativeAdAssetsProvider", "Missing video and image asset", new Exception(), false, 8, null);
            return null;
        }
        b.C0324b.a aVar2 = this.g;
        p0 p0VarA = h.a();
        q qVar = new q();
        Context context = this.a;
        com.moloco.sdk.internal.publisher.nativead.ui.c cVar2 = new com.moloco.sdk.internal.publisher.nativead.ui.c(context);
        ImageView imageView = new ImageView(context);
        imageView.setImageURI(uriB);
        imageView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        imageView.setOnClickListener(new com.moloco.sdk.internal.publisher.nativead.ui.h(0, aVar2));
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.b bVar = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.b(p0VarA, context);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(12);
        layoutParams.addRule(20);
        bVar.setPadding(16, 0, 0, 16);
        bVar.setOnButtonRenderedListener(new com.moloco.sdk.acm.db.b(qVar, 2));
        bVar.setLayoutParams(layoutParams);
        this.d.a(imageView);
        cVar2.addView(imageView);
        cVar2.addView(bVar);
        this.k = cVar2;
        return cVar2;
    }

    @Override // com.moloco.sdk.publisher.NativeAd.Assets
    public final Float getRating() {
        String strA;
        m mVar = this.f1671i;
        if (mVar == null || (strA = mVar.a(6)) == null) {
            return null;
        }
        return kotlin.text.c.i(strA);
    }

    @Override // com.moloco.sdk.publisher.NativeAd.Assets
    public final String getSponsorText() {
        m mVar = this.f1671i;
        if (mVar != null) {
            return mVar.a(4);
        }
        return null;
    }

    @Override // com.moloco.sdk.publisher.NativeAd.Assets
    public final String getTitle() {
        j jVar;
        m mVar = this.f1671i;
        if (mVar == null || (jVar = (j) mVar.c.get(3)) == null) {
            return null;
        }
        return jVar.b;
    }
}
