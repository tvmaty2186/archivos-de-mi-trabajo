package com.applovin.mediation.nativeAds.adPlacer;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.applovin.impl.a3;
import com.applovin.impl.b3;
import com.applovin.impl.h3;
import com.applovin.impl.sdk.l;
import com.applovin.impl.sdk.p;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import defpackage.lw3;
import defpackage.s20;
import defpackage.u11;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class MaxAdPlacer implements b3.a {
    private AppLovinSdkUtils.Size a;
    private MaxNativeAdViewBinder b;
    private final a3 c;
    private final b3 d;
    private Listener e;
    protected final p logger;
    protected final l sdk;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface Listener {
        void onAdClicked(MaxAd maxAd);

        void onAdLoaded(int i2);

        void onAdRemoved(int i2);

        void onAdRevenuePaid(MaxAd maxAd);
    }

    @Deprecated
    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings, AppLovinSdk appLovinSdk, Context context) {
        this.a = AppLovinSdkUtils.Size.ZERO;
        l lVarA = appLovinSdk.a();
        this.sdk = lVarA;
        p pVarQ = lVarA.Q();
        this.logger = pVarQ;
        this.c = new a3(maxAdPlacerSettings);
        this.d = new b3(maxAdPlacerSettings, context, this);
        if (p.a()) {
            pVarQ.a("MaxAdPlacer", "Initializing ad placer with settings: " + maxAdPlacerSettings);
        }
    }

    private void a(Collection collection, Runnable runnable) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            this.d.a(this.c.a(((Integer) it.next()).intValue()));
        }
        runnable.run();
        if (collection.isEmpty()) {
            return;
        }
        if (p.a()) {
            this.logger.a("MaxAdPlacer", "Removed " + collection.size() + " ads from stream: " + collection);
        }
        if (this.e != null) {
            Iterator it2 = collection.iterator();
            while (it2.hasNext()) {
                this.e.onAdRemoved(((Integer) it2.next()).intValue());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b() {
        if (p.a()) {
            this.logger.a("MaxAdPlacer", "Clearing all cached ads");
        }
        this.c.a();
        this.d.a();
    }

    public void clearAds() {
        a(this.c.b(), new lw3(this, 23));
    }

    public Collection<Integer> clearTrailingAds(int i2) {
        Collection<Integer> collectionE = this.c.e(i2);
        if (!collectionE.isEmpty()) {
            a(collectionE, new u11(this, i2, collectionE, 12));
        }
        return collectionE;
    }

    public void destroy() {
        if (p.a()) {
            this.logger.a("MaxAdPlacer", "Destroying ad placer");
        }
        clearAds();
        this.d.c();
    }

    public long getAdItemId(int i2) {
        if (isFilledPosition(i2)) {
            return -System.identityHashCode(this.c.a(i2));
        }
        return 0L;
    }

    public AppLovinSdkUtils.Size getAdSize(int i2) {
        if (isFilledPosition(i2)) {
            boolean z = this.a != AppLovinSdkUtils.Size.ZERO;
            h3 h3Var = (h3) this.c.a(i2);
            if (z) {
                return this.a;
            }
            if (h3Var.v0() != null) {
                View mainView = h3Var.v0().getMainView();
                return new AppLovinSdkUtils.Size(mainView.getMeasuredWidth(), mainView.getMeasuredHeight());
            }
        }
        return AppLovinSdkUtils.Size.ZERO;
    }

    public int getAdjustedCount(int i2) {
        return this.c.b(i2);
    }

    public int getAdjustedPosition(int i2) {
        return this.c.c(i2);
    }

    public int getOriginalPosition(int i2) {
        return this.c.d(i2);
    }

    public void insertItem(int i2) {
        if (p.a()) {
            this.logger.a("MaxAdPlacer", "Inserting item at position: " + i2);
        }
        this.c.f(i2);
    }

    public boolean isAdPosition(int i2) {
        return this.c.g(i2);
    }

    public boolean isFilledPosition(int i2) {
        return this.c.h(i2);
    }

    public void loadAds() {
        if (p.a()) {
            this.logger.a("MaxAdPlacer", "Loading ads");
        }
        this.d.e();
    }

    public void moveItem(int i2, int i3) {
        this.c.b(i2, i3);
    }

    @Override // com.applovin.impl.b3.a
    public void onAdRevenuePaid(MaxAd maxAd) {
        Listener listener = this.e;
        if (listener != null) {
            listener.onAdRevenuePaid(maxAd);
        }
    }

    @Override // com.applovin.impl.b3.a
    public void onNativeAdClicked(MaxAd maxAd) {
        Listener listener = this.e;
        if (listener != null) {
            listener.onAdClicked(maxAd);
        }
    }

    @Override // com.applovin.impl.b3.a
    public void onNativeAdLoadFailed(String str, MaxError maxError) {
        if (p.a()) {
            this.logger.b("MaxAdPlacer", "Native ad failed to load: " + maxError);
        }
    }

    @Override // com.applovin.impl.b3.a
    public void onNativeAdLoaded() {
        if (p.a()) {
            this.logger.a("MaxAdPlacer", "Native ad enqueued");
        }
        a();
    }

    public void removeItem(int i2) {
        a(isFilledPosition(i2) ? Collections.singletonList(Integer.valueOf(i2)) : Collections.EMPTY_LIST, new s20(this, i2, 13));
    }

    public void renderAd(int i2, ViewGroup viewGroup) {
        MaxAd maxAdA = this.c.a(i2);
        if (maxAdA == null) {
            if (p.a()) {
                this.logger.a("MaxAdPlacer", "An ad is not available for position: " + i2);
                return;
            }
            return;
        }
        MaxNativeAdView maxNativeAdViewV0 = ((h3) maxAdA).v0();
        if (maxNativeAdViewV0 == null) {
            if (this.b == null) {
                if (p.a()) {
                    this.logger.b("MaxAdPlacer", "Unable to render ad at position: " + i2 + ". If you're using a custom ad template, check that nativeAdViewBinder is set.");
                    return;
                }
                return;
            }
            maxNativeAdViewV0 = new MaxNativeAdView(this.b, viewGroup.getContext());
            if (this.d.a(maxNativeAdViewV0, maxAdA)) {
                if (p.a()) {
                    this.logger.a("MaxAdPlacer", "Rendered ad at position: " + i2);
                }
            } else if (p.a()) {
                this.logger.b("MaxAdPlacer", "Unable to render ad at position: " + i2);
            }
        } else if (p.a()) {
            this.logger.a("MaxAdPlacer", "Using pre-rendered ad at position: " + i2);
        }
        for (int childCount = viewGroup.getChildCount(); childCount >= 0; childCount--) {
            if (viewGroup.getChildAt(childCount) instanceof MaxNativeAdView) {
                viewGroup.removeViewAt(childCount);
            }
        }
        if (maxNativeAdViewV0.getParent() != null) {
            ((ViewGroup) maxNativeAdViewV0.getParent()).removeView(maxNativeAdViewV0);
        }
        viewGroup.addView(maxNativeAdViewV0, -1, -1);
    }

    public void setAdSize(int i2, int i3) {
        this.a = new AppLovinSdkUtils.Size(i2, i3);
    }

    public void setListener(Listener listener) {
        this.e = listener;
    }

    public void setNativeAdViewBinder(MaxNativeAdViewBinder maxNativeAdViewBinder) {
        this.b = maxNativeAdViewBinder;
    }

    public void updateFillablePositions(int i2, int i3) {
        this.c.c(i2, i3);
        if (i2 == -1 || i3 == -1) {
            return;
        }
        a();
    }

    @Deprecated
    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings, Context context) {
        this(maxAdPlacerSettings, AppLovinSdk.getInstance(context), context);
    }

    public MaxAdPlacer(MaxAdPlacerSettings maxAdPlacerSettings) {
        this(maxAdPlacerSettings, l.p());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i2, Collection collection) {
        if (p.a()) {
            this.logger.a("MaxAdPlacer", "Clearing trailing ads after position " + i2);
        }
        this.c.a(collection);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(int i2) {
        if (p.a()) {
            this.logger.a("MaxAdPlacer", "Removing item at position: " + i2);
        }
        this.c.i(i2);
    }

    private void a() {
        int iC;
        while (this.d.d() && (iC = this.c.c()) != -1) {
            if (p.a()) {
                this.logger.a("MaxAdPlacer", "Placing ad at position: " + iC);
            }
            this.c.a(this.d.b(), iC);
            Listener listener = this.e;
            if (listener != null) {
                listener.onAdLoaded(iC);
            }
        }
    }
}
