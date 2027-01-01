package defpackage;

import android.content.SharedPreferences;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.os.Trace;
import android.view.Surface;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.material.ripple.RippleHostView;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.recyclerview.widget.q;
import com.facebook.react.internal.turbomodule.core.TurboModuleManager;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.runtime.ReactSurfaceView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.mbridge.msdk.config.component.style.StyleCpt;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.PlayingDetailFragment;
import com.newleaf.app.android.victor.hall.discover.SeriesCombineCoverView;
import com.newleaf.app.android.victor.hall.discover.SeriesCombineCoverViewV2;
import com.newleaf.app.android.victor.hall.discover.viewmodel.k;
import com.newleaf.app.android.victor.hall.foryou.view.PreferenceSavedTipView;
import com.newleaf.app.android.victor.hook.thread.ProxeyThread;
import com.newleaf.app.android.victor.paylib.dialog.RechargeMethodDialog;
import com.newleaf.app.android.victor.player.ad.view.RewardVideoCardView;
import com.newleaf.app.android.victor.profile.report.ReportActivity;
import com.newleaf.app.android.victor.profile.store.StoreOldFragment;
import com.newleaf.app.android.victor.proxy.ProxySWork;
import com.newleaf.app.android.victor.search.SearchActivity;
import com.newleaf.app.android.victor.splash.SplashLogoFrameImageView;
import com.newleaf.app.android.victor.util.ImageProcessOptions;
import com.newleaf.app.android.victor.view.ShimmerView;
import com.unity3d.ads.InitializationListener;
import io.bidmachine.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class yz7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yz7(StoreOldFragment storeOldFragment, g14 g14Var) {
        this.a = 27;
        this.b = g14Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        viewFindViewById = null;
        View viewFindViewById = null;
        Object obj = this.b;
        switch (i2) {
            case 0:
                PlayingDetailFragment playingDetailFragment = (PlayingDetailFragment) obj;
                try {
                    Set set = x94.a;
                    sp4 sp4Var = ((k) playingDetailFragment.l()).l;
                    String bookPic = sp4Var != null ? sp4Var.getBook_pic() : null;
                    ImageView imageView = ((j14) playingDetailFragment.k()).s;
                    imageView.getClass();
                    x94.g(bookPic, imageView, null, null, null, new Pair(Integer.valueOf(z69.i()), Integer.valueOf(z69.a(200.0f))), false, false, false, new ImageProcessOptions(Integer.valueOf(z69.i()), null, null, 6, null), 4060);
                    q adapter = ((j14) playingDetailFragment.k()).y.getAdapter();
                    if (adapter != null) {
                        adapter.notifyDataSetChanged();
                    }
                    ((j14) playingDetailFragment.k()).y.requestLayout();
                    ((j14) playingDetailFragment.k()).y.invalidate();
                    ((j14) playingDetailFragment.k()).z.requestLayout();
                    playingDetailFragment.x(playingDetailFragment.g);
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 1:
                int i3 = PreferenceSavedTipView.B;
                ((PreferenceSavedTipView) obj).r();
                return;
            case 2:
                ProcessLifecycleOwner.delayedPauseRunnable$lambda$0((ProcessLifecycleOwner) obj);
                return;
            case 3:
                ProxySWork.a((LinkedList) obj);
                return;
            case 4:
                ((jx1) obj).invoke();
                return;
            case 5:
                ((md8) obj).a(false);
                return;
            case 6:
                int i4 = ReactInstance.f938h;
                Trace.beginSection(rv.r0("initializeEagerTurboModules"));
                TurboModuleManager turboModuleManager = ((ReactInstance) obj).b;
                Iterator<String> it = turboModuleManager.getEagerInitModuleNames().iterator();
                while (it.hasNext()) {
                    turboModuleManager.getModule(it.next());
                }
                Trace.endSection();
                return;
            case 7:
                ReactSurfaceView reactSurfaceViewD = ((cl8) obj).d();
                if (reactSurfaceViewD != null) {
                    reactSurfaceViewD.removeAllViews();
                    reactSurfaceViewD.setId(-1);
                    return;
                }
                return;
            case 8:
                ((cl2) obj).B.c(nba.c.indexOf(Integer.valueOf(nba.c())), false, false);
                return;
            case 9:
                qn8 qn8Var = (qn8) obj;
                Thread threadCurrentThread = Thread.currentThread();
                String name = threadCurrentThread.getName();
                try {
                    try {
                        qn8Var.b = threadCurrentThread;
                        ProxeyThread proxeyThread = qn8Var.a;
                        if (threadCurrentThread.getPriority() != proxeyThread.getPriority()) {
                            threadCurrentThread.setPriority(proxeyThread.getPriority());
                        }
                        proxeyThread.run();
                        break;
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    return;
                } finally {
                    threadCurrentThread.setName(name);
                }
            case 10:
                RechargeMethodDialog rechargeMethodDialog = (RechargeMethodDialog) obj;
                rechargeMethodDialog.u();
                BottomSheetBehavior bottomSheetBehavior = rechargeMethodDialog.b;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.N(3);
                    return;
                }
                return;
            case 11:
                ReportActivity reportActivity = (ReportActivity) obj;
                Rect rect = reportActivity.F;
                int[] iArr = reportActivity.E;
                if (reportActivity.isFinishing() || reportActivity.isDestroyed()) {
                    return;
                }
                ((v9) reportActivity.C()).d.getWindowVisibleDisplayFrame(rect);
                View viewFindFocus = ((v9) reportActivity.C()).d.findFocus();
                EditText editText = viewFindFocus instanceof EditText ? (EditText) viewFindFocus : null;
                if (editText == null) {
                    return;
                }
                int id = editText.getId();
                if (id == R.id.et_other_description) {
                    View viewFindContainingItemView = ((v9) reportActivity.C()).s.findContainingItemView(editText);
                    if (viewFindContainingItemView != null) {
                        viewFindViewById = viewFindContainingItemView.findViewById(R.id.v_other_input_bg);
                    }
                } else if (id == R.id.et_email) {
                    viewFindViewById = editText;
                }
                if (viewFindViewById != null && viewFindViewById.isAttachedToWindow()) {
                    viewFindViewById.getLocationOnScreen(iArr);
                    int height = viewFindViewById.getHeight() + iArr[1];
                    ((v9) reportActivity.C()).t.getLocationOnScreen(iArr);
                    int iG = (height + ((int) goa.g(8.0f))) - Math.min(((v9) reportActivity.C()).t.getHeight() + iArr[1], rect.bottom);
                    if (iG < 0) {
                        iG = 0;
                    }
                    if (iG > 0) {
                        ((v9) reportActivity.C()).t.scrollBy(0, iG);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                ((ny8) obj).d(false);
                return;
            case 13:
                int i5 = RewardVideoCardView.v;
                ((RewardVideoCardView) obj).x();
                return;
            case 14:
                RippleHostView.m52setRippleState$lambda2((RippleHostView) obj);
                return;
            case 15:
                ((InitializationListener) obj).onInitializationComplete(null);
                return;
            case 16:
                int i6 = SearchActivity.J;
                ((ja) ((SearchActivity) obj).C()).q.clearFocus();
                return;
            case 17:
                fc9 fc9Var = (fc9) obj;
                boolean zIsShowing = fc9Var.isShowing();
                AppCompatActivity appCompatActivity = fc9Var.f2756h;
                if (zIsShowing && !fc9Var.l && appCompatActivity.getLifecycle().b().isAtLeast(Lifecycle$State.RESUMED) && r87.a(new y87(appCompatActivity).b)) {
                    fc9Var.l = true;
                    fc9Var.f2757i.invoke();
                    fc9Var.dismiss();
                    return;
                }
                return;
            case 18:
                SeriesCombineCoverView seriesCombineCoverView = (SeriesCombineCoverView) obj;
                seriesCombineCoverView.f2007h = false;
                if (seriesCombineCoverView.b.isEmpty()) {
                    return;
                }
                if ((seriesCombineCoverView.f || seriesCombineCoverView.g) && !Intrinsics.b(seriesCombineCoverView.f2008i, seriesCombineCoverView.b())) {
                    seriesCombineCoverView.d(seriesCombineCoverView.b);
                    return;
                }
                return;
            case 19:
                SeriesCombineCoverViewV2 seriesCombineCoverViewV2 = (SeriesCombineCoverViewV2) obj;
                seriesCombineCoverViewV2.f2009h = false;
                if (seriesCombineCoverViewV2.b.isEmpty()) {
                    return;
                }
                if ((seriesCombineCoverViewV2.f || seriesCombineCoverViewV2.g) && !Intrinsics.b(seriesCombineCoverViewV2.f2010i, seriesCombineCoverViewV2.b())) {
                    seriesCombineCoverViewV2.e(seriesCombineCoverViewV2.b);
                    return;
                }
                return;
            case 20:
                kc1 kc1Var = (kc1) obj;
                synchronized (((ArrayDeque) kc1Var.e)) {
                    SharedPreferences.Editor editorEdit = ((SharedPreferences) kc1Var.b).edit();
                    String str = (String) kc1Var.c;
                    StringBuilder sb = new StringBuilder();
                    Iterator it2 = ((ArrayDeque) kc1Var.e).iterator();
                    while (it2.hasNext()) {
                        sb.append((String) it2.next());
                        sb.append((String) kc1Var.d);
                    }
                    editorEdit.putString(str, sb.toString()).commit();
                    break;
                }
                return;
            case 21:
                int i7 = ShimmerView.q;
                ((ShimmerView) obj).c();
                return;
            case 22:
                fr0 fr0Var = (fr0) obj;
                fr0Var.c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) fr0Var.e;
                h8b h8bVar = sideSheetBehavior.f1059i;
                if (h8bVar != null && h8bVar.h()) {
                    fr0Var.b(fr0Var.b);
                    return;
                } else {
                    if (sideSheetBehavior.f1058h == 2) {
                        sideSheetBehavior.x(fr0Var.b);
                        return;
                    }
                    return;
                }
            case 23:
                SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) obj;
                Surface surface = sphericalGLSurfaceView.f3210h;
                if (surface != null) {
                    Iterator it3 = sphericalGLSurfaceView.a.iterator();
                    while (it3.hasNext()) {
                        ((lf3) it3.next()).a.M(null);
                    }
                }
                SurfaceTexture surfaceTexture = sphericalGLSurfaceView.g;
                if (surfaceTexture != null) {
                    surfaceTexture.release();
                }
                if (surface != null) {
                    surface.release();
                }
                sphericalGLSurfaceView.g = null;
                sphericalGLSurfaceView.f3210h = null;
                return;
            case 24:
                com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView sphericalGLSurfaceView2 = (com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView) obj;
                Surface surface2 = sphericalGLSurfaceView2.f984h;
                if (surface2 != null) {
                    Iterator it4 = sphericalGLSurfaceView2.a.iterator();
                    while (it4.hasNext()) {
                        ((mf3) it4.next()).a.Q(null);
                    }
                }
                SurfaceTexture surfaceTexture2 = sphericalGLSurfaceView2.g;
                if (surfaceTexture2 != null) {
                    surfaceTexture2.release();
                }
                if (surface2 != null) {
                    surface2.release();
                }
                sphericalGLSurfaceView2.g = null;
                sphericalGLSurfaceView2.f984h = null;
                return;
            case 25:
                SplashLogoFrameImageView splashLogoFrameImageView = (SplashLogoFrameImageView) obj;
                int i8 = SplashLogoFrameImageView.m;
                if (splashLogoFrameImageView.e()) {
                    splashLogoFrameImageView.g();
                    return;
                }
                return;
            case 26:
                ((rs9) obj).b(false);
                return;
            case 27:
                ((g14) obj).s.t.getMeasuredHeight();
                return;
            case 28:
                ((hy9) obj).c();
                return;
            default:
                ((StyleCpt) obj).n();
                return;
        }
    }

    public /* synthetic */ yz7(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
