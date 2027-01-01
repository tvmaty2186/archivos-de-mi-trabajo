package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.AdRequest;
import io.bidmachine.AdsType;
import io.bidmachine.BidMachineAd;
import io.bidmachine.ContextProvider;
import io.bidmachine.ImageData;
import io.bidmachine.NetworkAdapter;
import io.bidmachine.RendererConfiguration;
import io.bidmachine.internal.l;
import io.bidmachine.nativead.b;
import io.bidmachine.nativead.view.MediaView;
import io.bidmachine.nativead.view.NativeMediaView;
import io.bidmachine.nativead.view.NativeState;
import io.bidmachine.rendering.view.WatermarkView;
import io.bidmachine.util.c;
import io.bidmachine.util.e;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Set;
import java.util.Timer;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class xu6 extends BidMachineAd implements bx6 {
    public xu6(Context context) {
        super(context, AdsType.Native);
    }

    @Override // io.bidmachine.BidMachineAd
    public final jd createAdObject(ContextProvider contextProvider, AdRequest adRequest, NetworkAdapter networkAdapter, md mdVar, AdProcessCallback adProcessCallback) {
        ex6 ex6Var = (ex6) adRequest;
        vra vraVarCreateNativeAd = networkAdapter.createNativeAd();
        if (vraVarCreateNativeAd == null) {
            return null;
        }
        return new b(contextProvider, adProcessCallback, ex6Var, mdVar, vraVarCreateNativeAd);
    }

    public final boolean e() {
        if (getLoadedAdObject() != null) {
            return true;
        }
        log("not loaded, please load ads first");
        return false;
    }

    public final void f(ViewGroup viewGroup, View view, NativeMediaView nativeMediaView, Set set) {
        WeakReference weakReference;
        View view2;
        h5c h5cVarB;
        b bVar = (b) prepareShow();
        if (bVar == null) {
            return;
        }
        RendererConfiguration rendererConfiguration = this.rendererConfiguration;
        c cVar = bVar.a;
        try {
            if (viewGroup == null) {
                az5.c(cVar, "NativeAdView cannot be null. NativeAd is NOT registered");
            } else {
                if (view != null || nativeMediaView != null) {
                    if (view != null && !ju1.g(viewGroup, view)) {
                        az5.c(cVar, "ImageView should belong to NativeAdView");
                    }
                    if (nativeMediaView != null && !ju1.g(viewGroup, nativeMediaView)) {
                        az5.c(cVar, "NativeMediaView should belong to NativeAdView");
                    }
                    b.j(viewGroup);
                    if (set != null && !set.isEmpty()) {
                        WeakHashMap weakHashMap = new WeakHashMap();
                        b.p.put(viewGroup, weakHashMap);
                        Iterator it = set.iterator();
                        while (it.hasNext()) {
                            View view3 = (View) it.next();
                            if (view3 != null) {
                                view3.setOnClickListener(bVar);
                                weakHashMap.put(view3, bVar);
                            }
                        }
                    }
                    bVar.g(view);
                    bVar.h(nativeMediaView);
                    bVar.c = viewGroup;
                    bVar.startViewabilityTracker(viewGroup);
                    bVar.getAdProcessCallback().processFillAd();
                    MediaView mediaView = bVar.d;
                    if (mediaView != null) {
                        az5.d("MediaView: onViewAppearOnScreen");
                        mediaView.q = true;
                        if (mediaView.r) {
                            mediaView.i();
                        } else if (mediaView.A != NativeState.Loading) {
                            mediaView.l(NativeState.Paused);
                        }
                        MediaView mediaView2 = bVar.d;
                        if (mediaView2.s) {
                            Timer timer = new Timer();
                            mediaView2.k = timer;
                            timer.schedule(new at1(mediaView2, 2), 0L, 500L);
                        }
                    }
                    l lVar = bVar.f3224h;
                    if (lVar != null) {
                        n5c n5cVar = lVar.g;
                        if (n5cVar != null && (weakReference = n5cVar.c) != null && (view2 = (View) weakReference.get()) != null) {
                            view2.removeOnLayoutChangeListener(n5cVar);
                        }
                        lVar.g = null;
                        e.h(lVar);
                        bVar.f3224h = null;
                    }
                    if (nativeMediaView != null && (h5cVarB = bVar.b()) != null) {
                        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                        layoutParams.addRule(12);
                        l lVarB = lb0.b(nativeMediaView.getContext(), h5cVarB, nativeMediaView);
                        lVarB.setLayoutParams(layoutParams);
                        bVar.f3224h = lVarB;
                        nativeMediaView.addView(lVarB);
                    }
                    l lVar2 = bVar.f3224h;
                    if (lVar2 != null) {
                        lVar2.bringToFront();
                    }
                    bVar.i(viewGroup, rendererConfiguration);
                    WatermarkView watermarkView = bVar.f;
                    if (watermarkView != null) {
                        watermarkView.bringToFront();
                        return;
                    }
                    return;
                }
                az5.c(cVar, "ImageView or NativeMediaView cannot be null. NativeAd is NOT registered");
            }
            bVar.getAdProcessCallback().processShowFail(eb0.c("Native ad views are invalid"));
        } catch (Throwable th) {
            az5.d.f(cVar, th);
            bVar.k();
            bVar.getAdProcessCallback().processShowFail(eb0.e("Exception registering view for native ad object", th));
        }
    }

    @Override // defpackage.bx6
    public final String getCallToAction() {
        if (e()) {
            return ((b) getLoadedAdObject()).getCallToAction();
        }
        return null;
    }

    @Override // defpackage.bx6
    public final String getDescription() {
        if (e()) {
            return ((b) getLoadedAdObject()).getDescription();
        }
        return null;
    }

    @Override // defpackage.bx6
    public final ImageData getIcon() {
        if (e()) {
            return ((b) getLoadedAdObject()).k;
        }
        return null;
    }

    @Override // defpackage.bx6
    public final float getRating() {
        if (e()) {
            return ((b) getLoadedAdObject()).getRating();
        }
        return -1.0f;
    }

    @Override // defpackage.bx6
    public final String getTitle() {
        if (e()) {
            return ((b) getLoadedAdObject()).getTitle();
        }
        return null;
    }

    @Override // io.bidmachine.BidMachineAd
    public final boolean isDuplicateShowDisabled() {
        return false;
    }
}
