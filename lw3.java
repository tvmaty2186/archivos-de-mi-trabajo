package defpackage;

import android.content.Context;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.w;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.v;
import com.airbnb.lottie.LottieAnimationView;
import com.aliyun.loader.MediaLoaderV2;
import com.applovin.impl.communicator.CommunicatorMessageImpl;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.mediation.nativeAds.MaxNativeAdView;
import com.applovin.mediation.nativeAds.adPlacer.MaxAdPlacer;
import com.facebook.react.bridge.queue.MessageQueueThreadImpl;
import com.facebook.react.common.futures.SimpleSettableFuture;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.google.android.material.timepicker.l;
import com.mbridge.msdk.config.component.midi.MidiCpt;
import com.mbridge.msdk.config.dynamic.baseview.cusview.MoreOfferContainerView;
import com.newleaf.app.android.victor.hall.bean.HallBookBean;
import com.newleaf.app.android.victor.hall.discover.GridSeriesCombineCoverView;
import com.newleaf.app.android.victor.hall.discover.GridSeriesCombineCoverViewV2;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouPlaylistFragment;
import com.newleaf.app.android.victor.hall.foryou.manage.a;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.f;
import com.newleaf.app.android.victor.player.dialog.HDExperienceBottomHintDialog;
import io.bidmachine.ads.networks.gam_dynamic.e;
import java.io.InputStream;
import java.util.Iterator;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicLong;
import java.util.zip.ZipInputStream;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class lw3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lw3(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iFindFirstVisibleItemPosition;
        int i2;
        Context context;
        HallBookBean hallBookBeanF;
        LottieAnimationView lottieAnimationViewR;
        int i3 = this.a;
        Object objValueOf = null;
        Object obj = this.b;
        switch (i3) {
            case 0:
                ForYouNewFragment forYouNewFragment = (ForYouNewFragment) obj;
                v layoutManager = ((c04) forYouNewFragment.k()).u.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager == null || (iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition()) == -1 || (i2 = iFindFirstVisibleItemPosition + 1) >= ((f) forYouNewFragment.l()).f2054i.size() || (context = forYouNewFragment.getContext()) == null) {
                    return;
                }
                gj7 gj7Var = new gj7(context, forYouNewFragment);
                gj7Var.setTargetPosition(i2);
                linearLayoutManager.startSmoothScroll(gj7Var);
                return;
            case 1:
                a aVar = (a) obj;
                j8c j8cVarI = aVar.i(aVar.m);
                if (j8cVarI != null && (lottieAnimationViewR = j8cVarI.r()) != null) {
                    lottieAnimationViewR.setVisibility(0);
                    lottieAnimationViewR.i();
                }
                if (aVar.m != 0 || (hallBookBeanF = aVar.f(2)) == null) {
                    return;
                }
                MediaLoaderV2 mediaLoaderV2 = com.newleaf.app.android.victor.player.realPlayer.a.a;
                com.newleaf.app.android.victor.player.realPlayer.a.b(hallBookBeanF.getChapter_id(), hallBookBeanF.getPlayInfo());
                return;
            case 2:
                ForYouPlaylistFragment forYouPlaylistFragment = (ForYouPlaylistFragment) obj;
                forYouPlaylistFragment.v();
                forYouPlaylistFragment.w();
                return;
            case 3:
                ((Fragment) obj).lambda$performCreateView$0();
                return;
            case 4:
                Iterator it = ((w) obj).n.iterator();
                if (it.hasNext()) {
                    throw dv9.e(it);
                }
                return;
            case 5:
                GridSeriesCombineCoverView gridSeriesCombineCoverView = (GridSeriesCombineCoverView) obj;
                gridSeriesCombineCoverView.f2001h = false;
                if (gridSeriesCombineCoverView.b.isEmpty()) {
                    return;
                }
                if ((gridSeriesCombineCoverView.f || gridSeriesCombineCoverView.g) && !Intrinsics.b(gridSeriesCombineCoverView.f2002i, gridSeriesCombineCoverView.b())) {
                    gridSeriesCombineCoverView.d(gridSeriesCombineCoverView.b);
                    return;
                }
                return;
            case 6:
                GridSeriesCombineCoverViewV2 gridSeriesCombineCoverViewV2 = (GridSeriesCombineCoverViewV2) obj;
                gridSeriesCombineCoverViewV2.f2003h = false;
                if (gridSeriesCombineCoverViewV2.b.isEmpty()) {
                    return;
                }
                if ((gridSeriesCombineCoverViewV2.f || gridSeriesCombineCoverViewV2.g) && !Intrinsics.b(gridSeriesCombineCoverViewV2.f2004i, gridSeriesCombineCoverViewV2.b())) {
                    gridSeriesCombineCoverViewV2.e(gridSeriesCombineCoverViewV2.b);
                    return;
                }
                return;
            case 7:
                HDExperienceBottomHintDialog hDExperienceBottomHintDialog = (HDExperienceBottomHintDialog) obj;
                Function1 function1 = hDExperienceBottomHintDialog.m;
                if (function1 != null) {
                    function1.invoke(0);
                }
                try {
                    hDExperienceBottomHintDialog.dismissAllowingStateLoss();
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 8:
                ((gz6) obj).K();
                return;
            case 9:
                to4 to4Var = (to4) obj;
                to4Var.f();
                to4Var.e();
                return;
            case 10:
                ((z15) obj).dismiss();
                return;
            case 11:
                ((x25) obj).invoke();
                return;
            case 12:
                try {
                    ((e) obj).b();
                    return;
                } catch (Throwable th) {
                    az5.i(th);
                    return;
                }
            case 13:
                try {
                    ((io.bidmachine.ads.networks.gam.f) obj).b();
                    return;
                } catch (Throwable th2) {
                    az5.i(th2);
                    return;
                }
            case 14:
                qh5 qh5Var = (qh5) obj;
                if (Thread.getDefaultUncaughtExceptionHandler() == qh5Var) {
                    Thread.setDefaultUncaughtExceptionHandler(qh5Var.c);
                    return;
                }
                return;
            case 15:
                cn5 cn5Var = (cn5) obj;
                try {
                    px8 px8Var = Result.Companion;
                    if (cn5Var.f463i || !cn5Var.a.l.g.a || cn5Var.l.length() >= 16) {
                        ScheduledFuture scheduledFuture = cn5Var.k;
                        if (scheduledFuture != null) {
                            objValueOf = Boolean.valueOf(scheduledFuture.cancel(false));
                        }
                    } else {
                        cn5Var.h();
                        objValueOf = Unit.a;
                    }
                    Result.m806constructorimpl(objValueOf);
                    return;
                } catch (Throwable th3) {
                    px8 px8Var2 = Result.Companion;
                    js1.u(th3);
                    return;
                }
            case 16:
                xh5 xh5Var = (xh5) obj;
                if (xh5Var != null) {
                    xh5Var.h(null);
                    return;
                }
                return;
            case 17:
                tya.b((InputStream) obj);
                return;
            case 18:
                tya.b((ZipInputStream) obj);
                return;
            case 19:
                ((t26) obj).c();
                return;
            case 20:
                y62 y62Var = (y62) obj;
                y62Var.b = ((Number) ((zm5) y62Var.e).invoke()).longValue();
                y62Var.c = SystemClock.elapsedRealtime();
                ((AtomicLong) y62Var.f).compareAndSet(0L, SystemClock.uptimeMillis());
                return;
            case 21:
                ((y46) obj).a();
                return;
            case 22:
                vca vcaVar = ((MaterialTimePicker) obj).f1078i;
                if (vcaVar instanceof l) {
                    ((l) vcaVar).b();
                    return;
                }
                return;
            case 23:
                ((MaxAdPlacer) obj).b();
                return;
            case 24:
                ((MaxNativeAdView) obj).a();
                return;
            case 25:
                ((yg6) obj).a(null);
                return;
            case 26:
                MessageQueueThreadImpl.Companion.startNewBackgroundThread$lambda$0((SimpleSettableFuture) obj);
                return;
            case 27:
                AppLovinBroadcastManager.sendBroadcastSync((CommunicatorMessageImpl) obj, null);
                return;
            case 28:
                ((MidiCpt) obj).i();
                return;
            default:
                ((MoreOfferContainerView) obj).a();
                return;
        }
    }
}
