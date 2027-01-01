package defpackage;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Point;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.LinearInterpolator;
import android.webkit.WebView;
import androidx.viewpager2.widget.ViewPager2;
import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.cms.ad.sdk.api.AdValue;
import com.cms.ad.sdk.api.OnPaidEventListener;
import com.cms.ad.sdk.api.splash.SplashAd;
import com.explorestack.protobuf.ByteString;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.uimanager.ComponentNameResolver;
import com.google.android.material.navigationrail.NavigationRailView;
import com.google.zxing.BarcodeFormat;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.ad.cmsAd.AdFromChannel;
import com.newleaf.app.android.victor.library.widget.NewMyListDeleteView;
import com.newleaf.app.android.victor.player.statistics.PlayStatisticsFloatContainer;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.measurer.MraidAdMeasurer;
import io.bidmachine.iab.mraid.MraidAdView;
import io.bidmachine.iab.mraid.MraidView;
import io.bidmachine.iab.mraid.MraidViewState;
import io.bidmachine.iab.mraid.MraidWebView;
import io.bidmachine.iab.mraid.e;
import io.bidmachine.iab.vast.activity.VastActivity;
import io.bidmachine.iab.view.CloseableLayout;
import io.bidmachine.internal.P;
import io.bidmachine.nativead.tasks.c;
import io.bidmachine.nativead.view.MediaView;
import io.bidmachine.nativead.view.NativeState;
import io.bidmachine.rendering.internal.detector.engagedclick.b;
import io.bidmachine.rendering.model.engagedclick.EngagedClickAction;
import java.io.File;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class gb6 implements tz2, w39, xo6, afb, b27, OSSProgressCallback, ee0, mr9, h88, ComponentNameResolver, bq4, lp8, OnPaidEventListener, fx6, p1a, y9a, fh6, hwb, j0b, d1b, w4, gu8 {
    public Object a;

    public gb6(int i2) {
        switch (i2) {
            case 23:
                this.a = new u43(0);
                break;
            default:
                this.a = new nl4(7);
                break;
        }
    }

    @Override // defpackage.d1b
    public long A(lo loVar, lo loVar2, lo loVar3) {
        loVar.getClass();
        loVar2.getClass();
        loVar3.getClass();
        return ((ve9) this.a).A(loVar, loVar2, loVar3);
    }

    @Override // defpackage.xo6
    public void B(MraidAdView mraidAdView, boolean z) {
        MraidView mraidView = (MraidView) this.a;
        if (mraidView.t) {
            return;
        }
        if (z && !mraidView.D) {
            mraidView.D = true;
        }
        mraidView.k(z);
    }

    @Override // defpackage.fx6
    public File C() {
        return ((gf9) this.a).b;
    }

    @Override // defpackage.b27
    public void D() {
        v27 v27Var = ((NewMyListDeleteView) this.a).t;
        if (v27Var != null) {
            v27Var.p();
        }
    }

    @Override // defpackage.xo6
    public void E(MraidAdView mraidAdView, String str, Point point) {
        MraidView mraidView = (MraidView) this.a;
        if (mraidView.n == null) {
            return;
        }
        mraidView.setLoadingVisible(true);
        mraidView.n.d(mraidView, str, mraidView);
    }

    @Override // defpackage.d1b
    public boolean G() {
        ((ve9) this.a).getClass();
        return false;
    }

    @Override // defpackage.xo6
    public void H(MraidAdView mraidAdView) {
        MraidView mraidView = (MraidView) this.a;
        int i2 = MraidView.I;
        mraidView.o();
    }

    @Override // defpackage.xo6
    public void I(MraidAdView mraidAdView, yq4 yq4Var) {
        MraidView mraidView = (MraidView) this.a;
        MraidAdMeasurer mraidAdMeasurer = mraidView.o;
        if (mraidAdMeasurer != null) {
            mraidAdMeasurer.onError(yq4Var);
        }
        np6 np6Var = mraidView.n;
        if (np6Var != null) {
            np6Var.D(mraidView, yq4Var);
        }
    }

    @Override // defpackage.xo6
    public void J(MraidAdView mraidAdView, String str) {
        MraidView mraidView = (MraidView) this.a;
        np6 np6Var = mraidView.n;
        if (np6Var != null) {
            np6Var.j(mraidView, str);
        }
    }

    @Override // defpackage.xo6
    public void K(MraidAdView mraidAdView) {
        mraidAdView.o.set(false);
        mraidAdView.setViewState(MraidViewState.EXPANDED);
        b bVar = mraidAdView.y;
        if (bVar != null) {
            yt9 yt9Var = bVar.m;
            if (yt9Var != null) {
                yt9Var.h(null);
            }
            bVar.m = null;
            bVar.d(EngagedClickAction.EXPAND);
        }
        MraidView mraidView = (MraidView) this.a;
        np6 np6Var = mraidView.n;
        if (np6Var != null) {
            np6Var.f(mraidView);
        }
    }

    @Override // defpackage.xo6
    public void L(MraidAdView mraidAdView, String str, WebView webView, boolean z) {
        MraidView mraidView = (MraidView) this.a;
        int i2 = MraidView.I;
        mraidView.setLoadingVisible(false);
        if (mraidView.f3162i.h()) {
            mraidView.j(mraidView, z);
        }
        MraidAdMeasurer mraidAdMeasurer = mraidView.o;
        if (mraidAdMeasurer != null) {
            mraidAdMeasurer.onAdViewReady(webView);
        }
        if (mraidView.p != CacheControl.FullLoad || str.equals("data:text/html,<html></html>")) {
            return;
        }
        mraidView.o();
    }

    @Override // defpackage.xo6
    public void M(MraidAdView mraidAdView, String str) {
        MraidView mraidView = (MraidView) this.a;
        if (mraidView.n == null) {
            return;
        }
        mraidView.setLoadingVisible(true);
        MraidAdMeasurer mraidAdMeasurer = mraidView.o;
        if (mraidAdMeasurer != null) {
            mraidAdMeasurer.onAdClicked();
        }
        mraidView.n.w(mraidView, str, mraidView);
    }

    @Override // defpackage.tz2
    public void N(c cVar) {
        cVar.getClass();
        az5.d("MediaView video is not loaded");
        MediaView mediaView = (MediaView) this.a;
        NativeState nativeState = NativeState.Image;
        int i2 = MediaView.C;
        mediaView.l(nativeState);
        mediaView.s = false;
    }

    @Override // defpackage.xo6
    public void O(MraidAdView mraidAdView, hp6 hp6Var) {
        MraidView mraidView = (MraidView) this.a;
        int i2 = MraidView.I;
        mraidView.i(hp6Var);
    }

    @Override // defpackage.w39
    public void P(t78 t78Var) {
        ((uq4) this.a).a();
    }

    @Override // defpackage.xo6
    public boolean R(MraidAdView mraidAdView, MraidWebView mraidWebView, hp6 hp6Var, boolean z) {
        MraidView mraidView = (MraidView) this.a;
        CloseableLayout closeableLayout = mraidView.j;
        if (closeableLayout == null || closeableLayout.getParent() == null) {
            Context contextQ = mraidView.q();
            if (contextQ == null) {
                contextQ = mraidView.getContext();
            }
            View viewE = e.e(contextQ, mraidView);
            if (!(viewE instanceof ViewGroup)) {
                e.c("MraidView", "Can't add expanded view because can't find required parent", new Object[0]);
                return false;
            }
            CloseableLayout closeableLayout2 = new CloseableLayout(mraidView.getContext());
            mraidView.j = closeableLayout2;
            closeableLayout2.setCloseClickListener(mraidView);
            ((ViewGroup) viewE).addView(mraidView.j);
        }
        sya.h(mraidWebView);
        mraidView.j.addView(mraidWebView);
        mraidView.j(mraidView.j, z);
        mraidView.i(hp6Var);
        return true;
    }

    @Override // defpackage.y9a
    public byte S(int i2) {
        return ((ByteString) this.a).byteAt(i2);
    }

    public void T(yza yzaVar) {
        rza rzaVar = ((VastActivity) this.a).e;
        if (rzaVar != null) {
            yzaVar.getClass();
            P p = rzaVar.b;
            if (p != null) {
                p.a();
            }
            ((AdProcessCallback) ((d44) rzaVar.a).b).processFinished();
        }
    }

    public void U(MediaPlayer mediaPlayer, float f, float f2, ij0 ij0Var, ij0 ij0Var2) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
        this.a = valueAnimatorOfFloat;
        if (valueAnimatorOfFloat != null) {
            valueAnimatorOfFloat.setDuration(1000L);
        }
        ValueAnimator valueAnimator = (ValueAnimator) this.a;
        if (valueAnimator != null) {
            valueAnimator.setInterpolator(new LinearInterpolator());
        }
        ValueAnimator valueAnimator2 = (ValueAnimator) this.a;
        if (valueAnimator2 != null) {
            valueAnimator2.addUpdateListener(new lg(mediaPlayer, 27));
        }
        ValueAnimator valueAnimator3 = (ValueAnimator) this.a;
        if (valueAnimator3 != null) {
            valueAnimator3.addListener(new i71(5, ij0Var, ij0Var2));
        }
        ValueAnimator valueAnimator4 = (ValueAnimator) this.a;
        if (valueAnimator4 != null) {
            valueAnimator4.start();
        }
    }

    @Override // defpackage.fx6
    public File a() {
        return ((gf9) this.a).e;
    }

    @Override // defpackage.b27
    public void c(boolean z) {
        v27 v27Var = ((NewMyListDeleteView) this.a).t;
        if (v27Var != null) {
            v27Var.c(z);
        }
    }

    @Override // defpackage.fx6
    public fu1 e() {
        ee6 ee6Var = ((gf9) this.a).a;
        if (ee6Var != null) {
            return (fu1) ee6Var.c;
        }
        return null;
    }

    @Override // defpackage.fx6
    public File f() {
        return (File) ((gf9) this.a).a.b;
    }

    @Override // defpackage.d1b
    public lo g(lo loVar, lo loVar2, lo loVar3) {
        loVar.getClass();
        loVar2.getClass();
        loVar3.getClass();
        return ((ve9) this.a).g(loVar, loVar2, loVar3);
    }

    @Override // com.facebook.react.uimanager.ComponentNameResolver
    public String[] getComponentNames() {
        HashSet hashSetK = ((ReactInstance) this.a).d.K();
        if (!hashSetK.isEmpty()) {
            return (String[]) hashSetK.toArray(new String[0]);
        }
        int i2 = ReactInstance.f938h;
        xi3.f("ReactInstance", "No ViewManager names found");
        return new String[0];
    }

    @Override // defpackage.fx6
    public File h() {
        return ((gf9) this.a).d;
    }

    @Override // defpackage.w4
    public boolean i(View view) {
        ve9 ve9Var = (ve9) this.a;
        int currentItem = ((ViewPager2) view).getCurrentItem() - 1;
        ViewPager2 viewPager2 = (ViewPager2) ve9Var.e;
        if (viewPager2.r) {
            viewPager2.e(currentItem, true);
        }
        return true;
    }

    @Override // defpackage.tz2
    public void j(c cVar, Uri uri) {
        cVar.getClass();
        uri.getClass();
        az5.d("MediaView video is loaded");
        MediaView mediaView = (MediaView) this.a;
        lw6 nativeMediaData = mediaView.getNativeMediaData();
        if (nativeMediaData != null) {
            ((io.bidmachine.nativead.b) nativeMediaData).m = uri;
        }
        mediaView.g();
    }

    @Override // defpackage.fx6
    public File k() {
        return ((gf9) this.a).f;
    }

    @Override // defpackage.d1b
    public lo l(long j, lo loVar, lo loVar2, lo loVar3) {
        loVar.getClass();
        loVar2.getClass();
        loVar3.getClass();
        return ((ve9) this.a).l(j, loVar, loVar2, loVar3);
    }

    @Override // defpackage.fx6
    public File m() {
        return ((gf9) this.a).c;
    }

    @Override // defpackage.d1b
    public lo o(long j, lo loVar, lo loVar2, lo loVar3) {
        loVar.getClass();
        loVar2.getClass();
        loVar3.getClass();
        return ((ve9) this.a).o(j, loVar, loVar2, loVar3);
    }

    @Override // defpackage.ee0
    public void onClick(View view) {
        view.getClass();
        zy5 zy5Var = zy5.a;
        PlayStatisticsFloatContainer playStatisticsFloatContainer = (PlayStatisticsFloatContainer) this.a;
        playStatisticsFloatContainer.getHasDisplayPriority();
        if (playStatisticsFloatContainer.getHasDisplayPriority() && playStatisticsFloatContainer.z && playStatisticsFloatContainer.isShown()) {
            LinkedHashMap linkedHashMapN = v10.n("_scene_name", "chap_play_scene", "_page_name", "player");
            linkedHashMapN.put("_action", "click");
            linkedHashMapN.put("ui_type", "2");
            lt8.a.I("m_custom_event", "task_suspended_window", linkedHashMapN);
            Function0 function0 = playStatisticsFloatContainer.E;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Override // defpackage.gu8
    public void onError(eb3 eb3Var) {
        eb3Var.getClass();
        MraidAdView mraidAdView = (MraidAdView) ((ee6) this.a).c;
        mraidAdView.o.set(false);
        mraidAdView.f.F(mraidAdView);
    }

    @Override // com.cms.ad.sdk.api.OnPaidEventListener
    public void onPaidEvent(AdValue adValue) {
        adValue.getClass();
        AdFromChannel adFromChannel = com.newleaf.app.android.victor.ad.cmsAd.c.a;
        com.newleaf.app.android.victor.ad.cmsAd.c.a((SplashAd) this.a, adValue.getValueMicros());
    }

    @Override // com.alibaba.sdk.android.oss.callback.OSSProgressCallback
    public void onProgress(Object obj, long j, long j2) {
        ve9 ve9Var = (ve9) this.a;
        com.newleaf.app.android.victor.upload.b bVar = (com.newleaf.app.android.victor.upload.b) ve9Var.b;
        Function2 function2 = (Function2) ve9Var.c;
        bVar.getClass();
        try {
            function2.invoke(Long.valueOf(j), Long.valueOf(j2));
        } catch (Exception e) {
            jl5.t("upload progress callback failed: ", e.getMessage(), bVar.a);
        }
    }

    @Override // defpackage.qx8
    public void onSuccess(Object obj) {
        String str = (String) obj;
        str.getClass();
        ((ee6) this.a).onSuccess(str);
    }

    @Override // defpackage.bq4
    public void onVideoSizeChanged(int i2, int i3) {
        lo8.c((lo8) this.a, i2, i3);
    }

    @Override // defpackage.xo6
    public void p(MraidAdView mraidAdView, h78 h78Var) {
        MraidView mraidView = (MraidView) this.a;
        np6 np6Var = mraidView.n;
        if (np6Var == null) {
            return;
        }
        np6Var.r(mraidView, h78Var);
    }

    @Override // defpackage.afb
    public ktb r(View view, ktb ktbVar, cw5 cw5Var) {
        boolean fitsSystemWindows;
        boolean fitsSystemWindows2;
        boolean fitsSystemWindows3;
        wy4 wy4VarF = ktbVar.a.f(7);
        NavigationRailView navigationRailView = (NavigationRailView) this.a;
        Boolean bool = navigationRailView.f1046h;
        if (bool != null) {
            fitsSystemWindows = bool.booleanValue();
        } else {
            WeakHashMap weakHashMap = d7b.a;
            fitsSystemWindows = navigationRailView.getFitsSystemWindows();
        }
        if (fitsSystemWindows) {
            cw5Var.b += wy4VarF.b;
        }
        Boolean bool2 = navigationRailView.f1047i;
        if (bool2 != null) {
            fitsSystemWindows2 = bool2.booleanValue();
        } else {
            WeakHashMap weakHashMap2 = d7b.a;
            fitsSystemWindows2 = navigationRailView.getFitsSystemWindows();
        }
        if (fitsSystemWindows2) {
            cw5Var.d += wy4VarF.d;
        }
        Boolean bool3 = navigationRailView.j;
        if (bool3 != null) {
            fitsSystemWindows3 = bool3.booleanValue();
        } else {
            WeakHashMap weakHashMap3 = d7b.a;
            fitsSystemWindows3 = navigationRailView.getFitsSystemWindows();
        }
        if (fitsSystemWindows3) {
            cw5Var.a += f94.y(view) ? wy4VarF.c : wy4VarF.a;
        }
        int i2 = cw5Var.a;
        int i3 = cw5Var.b;
        int i4 = cw5Var.c;
        int i5 = cw5Var.d;
        WeakHashMap weakHashMap4 = d7b.a;
        view.setPaddingRelative(i2, i3, i4, i5);
        return ktbVar;
    }

    @Override // defpackage.xo6
    public void s(MraidAdView mraidAdView) {
        MraidView mraidView = (MraidView) this.a;
        MraidAdMeasurer mraidAdMeasurer = mraidView.o;
        if (mraidAdMeasurer != null) {
            mraidAdMeasurer.onAdShown();
        }
        np6 np6Var = mraidView.n;
        if (np6Var != null) {
            np6Var.i(mraidView);
        }
    }

    @Override // defpackage.y9a
    public int size() {
        return ((ByteString) this.a).size();
    }

    @Override // defpackage.xo6
    public void t(MraidAdView mraidAdView) {
        ((MraidView) this.a).m();
    }

    @Override // defpackage.xo6
    public void u(MraidAdView mraidAdView, yq4 yq4Var) {
        MraidView mraidView = (MraidView) this.a;
        MraidAdMeasurer mraidAdMeasurer = mraidView.o;
        if (mraidAdMeasurer != null) {
            mraidAdMeasurer.onError(yq4Var);
        }
        np6 np6Var = mraidView.n;
        if (np6Var != null) {
            np6Var.h(mraidView, yq4Var);
        }
    }

    @Override // defpackage.fh6
    public void v(hh6 hh6Var) {
        dfa dfaVar = (dfa) this.a;
        boolean zP = dfaVar.a.a.p();
        Window.Callback callback = dfaVar.b;
        if (zP) {
            callback.onPanelClosed(108, hh6Var);
        } else if (callback.onPreparePanel(0, null, hh6Var)) {
            callback.onMenuOpened(108, hh6Var);
        }
    }

    @Override // defpackage.fh6
    public boolean w(hh6 hh6Var, MenuItem menuItem) {
        return false;
    }

    @Override // defpackage.xo6
    public void x(MraidAdView mraidAdView, String str) {
        MraidView mraidView = (MraidView) this.a;
        if (mraidView.n == null) {
            return;
        }
        mraidView.setLoadingVisible(true);
        MraidAdMeasurer mraidAdMeasurer = mraidView.o;
        if (mraidAdMeasurer != null) {
            mraidAdMeasurer.onAdClicked();
        }
        mraidView.n.b(mraidView, str, mraidView);
    }

    @Override // defpackage.xo6
    public void y(MraidAdView mraidAdView, yq4 yq4Var) {
        MraidView mraidView = (MraidView) this.a;
        MraidAdMeasurer mraidAdMeasurer = mraidView.o;
        if (mraidAdMeasurer != null) {
            mraidAdMeasurer.onError(yq4Var);
        }
        np6 np6Var = mraidView.n;
        if (np6Var != null) {
            np6Var.m(mraidView, yq4Var);
        }
    }

    @Override // defpackage.hwb
    public um0 z(String str, BarcodeFormat barcodeFormat, EnumMap enumMap) {
        if (barcodeFormat == BarcodeFormat.UPC_A) {
            return ((u43) this.a).z(MBridgeConstans.ENDCARD_URL_TYPE_PL.concat(String.valueOf(str)), BarcodeFormat.EAN_13, enumMap);
        }
        zg0.p("Can only encode UPC-A, but got ".concat(String.valueOf(barcodeFormat)));
        return null;
    }

    @Override // defpackage.xo6
    public void F(MraidAdView mraidAdView) {
    }

    @Override // defpackage.xo6
    public void Q(MraidAdView mraidAdView) {
    }

    @Override // defpackage.xo6
    public void n(MraidAdView mraidAdView) {
    }

    @Override // defpackage.xo6
    public void q(MraidAdView mraidAdView) {
    }

    public /* synthetic */ gb6(Object obj) {
        this.a = obj;
    }
}
