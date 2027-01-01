package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.graphics.Typeface;
import android.text.Editable;
import android.view.Surface;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.crazymaple.eventtracking.TrackingParamKeys;
import com.facebook.react.runtime.ReactHostImpl;
import com.google.android.datatransport.Priority;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.dialog.PlantGrassSeriesCollectSuccessDialog;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractCatalogBean;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.interackPlayer.dialog.InteractCatalogDialog;
import com.newleaf.app.android.victor.interackPlayer.dialog.InteractCatalogFragment;
import com.newleaf.app.android.victor.interackPlayer.fragment.PlayerContainerFragment;
import com.newleaf.app.android.victor.player.bean.CatalogBean;
import com.newleaf.app.android.victor.player.dialog.PlayerMoreDialog;
import com.newleaf.app.android.victor.player.dialog.a;
import com.newleaf.app.android.victor.player.view.CatalogView;
import com.newleaf.app.android.victor.player.view.PlayerContainerView2;
import com.newleaf.app.android.victor.profile.report.ReportActivity;
import com.newleaf.app.android.victor.profile.report.ReportMoreDialog;
import com.newleaf.app.android.victor.report.entity.PerformanceParams;
import com.newleaf.app.android.victor.report.kissreport.ReportException;
import com.newleaf.app.android.victor.search.SearchActivity;
import com.newleaf.app.android.victor.util.e;
import com.newleaf.app.android.victor.view.MaxDialogHeightNestedScrollView;
import com.newleaf.app.android.victor.webReward.QueryWebRewardBean;
import com.newleaf.app.android.victor.webReward.b;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.InitializationListener;
import com.unity3d.services.core.properties.SdkProperties;
import io.bidmachine.SessionManager;
import io.bidmachine.media3.ui.PlayerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Objects;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class fr7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fr7(Collection collection, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.a = 29;
        Object obj = su9.a;
        this.b = collection;
        this.c = scheduledThreadPoolExecutor;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String chapter_id;
        InteractCatalogFragment interactCatalogFragmentY;
        i14 i14Var;
        CatalogView catalogView;
        double d;
        double d2;
        Object obj;
        Object objH;
        int i2 = 6;
        boolean z = false;
        int i3 = 0;
        z = false;
        int i4 = 1;
        switch (this.a) {
            case 0:
                ml2 ml2Var = (ml2) this.b;
                PlantGrassSeriesCollectSuccessDialog plantGrassSeriesCollectSuccessDialog = (PlantGrassSeriesCollectSuccessDialog) this.c;
                View view = ml2Var.d;
                view.getClass();
                if (!view.isLaidOut() || view.isLayoutRequested()) {
                    view.addOnLayoutChangeListener(new gr7(plantGrassSeriesCollectSuccessDialog, i4));
                    return;
                } else {
                    plantGrassSeriesCollectSuccessDialog.u();
                    return;
                }
            case 1:
                ql4.J((RecyclerView) this.b, (ds5) this.c);
                return;
            case 2:
                a aVar = (a) this.b;
                View view2 = (View) this.c;
                if (aVar.p()) {
                    return;
                }
                RelativeLayout relativeLayout = aVar.c.s;
                relativeLayout.getClass();
                gf7.a(relativeLayout, new ky0(relativeLayout, i2, aVar, view2));
                return;
            case 3:
                Object obj2 = this.b;
                PlayerContainerFragment playerContainerFragment = (PlayerContainerFragment) this.c;
                rv.S("PlayInteract", "CATALOGUE_DATA_UPDATE " + obj2);
                if (Intrinsics.b(obj2, 1)) {
                    playerContainerFragment.n0(false, true);
                    ((sx7) playerContainerFragment.l()).g = false;
                    playerContainerFragment.j = 0;
                    ((sx7) playerContainerFragment.l()).f4153h = "";
                    playerContainerFragment.L().a();
                    b35 b35Var = playerContainerFragment.g;
                    if (b35Var != null) {
                        b35Var.notifyDataSetChanged();
                    }
                    ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                } else if (Intrinsics.b(obj2, 0)) {
                    ((r25) playerContainerFragment.k()).r.getClass();
                    com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVarJ = playerContainerFragment.J();
                    InteractEntity interactEntity = playerContainerFragment.J().s;
                    if (interactEntity == null || (chapter_id = interactEntity.getChapter_id()) == null) {
                        chapter_id = "";
                    }
                    int iS = aVarJ.s(chapter_id);
                    playerContainerFragment.j = iS;
                    js1.q(iS, "CATALOGUE_DATA_UPDATE 0, update position ", "PlayInteract");
                    if (playerContainerFragment.j == -1) {
                        playerContainerFragment.n0(false, true);
                        ((sx7) playerContainerFragment.l()).f4153h = "";
                        playerContainerFragment.L().a();
                        b35 b35Var2 = playerContainerFragment.g;
                        if (b35Var2 != null) {
                            b35Var2.notifyDataSetChanged();
                        }
                        playerContainerFragment.j = 0;
                    }
                    ((sx7) playerContainerFragment.l()).f4154i = playerContainerFragment.j;
                    playerContainerFragment.J().A = playerContainerFragment.j;
                    ((r25) playerContainerFragment.k()).t.scrollToPosition(playerContainerFragment.j);
                }
                InteractCatalogDialog interactCatalogDialog = playerContainerFragment.q;
                if (interactCatalogDialog != null && interactCatalogDialog.d && (interactCatalogFragmentY = interactCatalogDialog.y()) != null && (i14Var = interactCatalogFragmentY.a) != null && (catalogView = i14Var.r) != null) {
                    catalogView.e();
                }
                if (playerContainerFragment.j > playerContainerFragment.J().t().size()) {
                    b35 b35Var3 = playerContainerFragment.g;
                    if (b35Var3 != null) {
                        b35Var3.notifyDataSetChanged();
                    }
                    ((r25) playerContainerFragment.k()).t.scrollToPosition(0);
                    return;
                }
                InteractEntity interactEntity2 = (InteractEntity) gf8.z(playerContainerFragment.j, playerContainerFragment.J().t());
                if (interactEntity2 != null && interactEntity2.getIs_lock() == 1 && playerContainerFragment.P()) {
                    b35 b35Var4 = playerContainerFragment.g;
                    if (b35Var4 != null) {
                        b35Var4.notifyDataSetChanged();
                    }
                    ((r25) playerContainerFragment.k()).t.scrollToPosition(0);
                    return;
                }
                return;
            case 4:
                PlayerContainerFragment playerContainerFragment2 = (PlayerContainerFragment) this.b;
                InteractCatalogBean interactCatalogBean = (InteractCatalogBean) this.c;
                com.newleaf.app.android.victor.interackPlayer.viewmodel.a aVarJ2 = playerContainerFragment2.J();
                interactCatalogBean.getClass();
                aVarJ2.l(interactCatalogBean);
                return;
            case 5:
                PlayerContainerView2.e((PlayerContainerView2) this.b, this.c);
                return;
            case 6:
                PlayerContainerView2 playerContainerView2 = (PlayerContainerView2) this.b;
                CatalogBean catalogBean = (CatalogBean) this.c;
                int i5 = PlayerContainerView2.m0;
                playerContainerView2.getMViewModel().p0(catalogBean, playerContainerView2.mCurrentPosition + 1);
                return;
            case 7:
                ol2 ol2Var = (ol2) this.b;
                PlayerMoreDialog playerMoreDialog = (PlayerMoreDialog) this.c;
                int iH = z69.h();
                TextView textView = ol2Var.S;
                MaxDialogHeightNestedScrollView maxDialogHeightNestedScrollView = ol2Var.G;
                float fG = goa.g(12.0f) + goa.g(16.0f) + textView.getHeight();
                FragmentActivity activity = playerMoreDialog.getActivity();
                if (activity == null || !u8b.n(activity)) {
                    d = iH;
                    d2 = 0.75d;
                } else {
                    d = iH;
                    d2 = 0.8d;
                }
                maxDialogHeightNestedScrollView.setMaxHeight(Math.max(0, ((int) (d * d2)) - ((int) fG)));
                maxDialogHeightNestedScrollView.requestLayout();
                return;
            case 8:
                PlayerView.a((PlayerView) this.b, (Bitmap) this.c);
                return;
            case 9:
                w78 w78Var = (w78) this.b;
                tub tubVar = (tub) this.c;
                synchronized (w78Var.k) {
                    try {
                        ArrayList arrayList = w78Var.j;
                        int size = arrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj3 = arrayList.get(i6);
                            i6++;
                            ((vd3) obj3).c(tubVar, false);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                return;
            case 10:
                ((z98) this.b).s((m99) this.c);
                return;
            case 11:
                aa8 aa8Var = (aa8) this.b;
                n99 n99Var = (n99) this.c;
                aa8Var.y = aa8Var.r == null ? n99Var : new oa0(C.TIME_UNSET);
                aa8Var.z = n99Var.getDurationUs();
                if (!aa8Var.F && n99Var.getDurationUs() == C.TIME_UNSET) {
                    z = true;
                }
                aa8Var.A = z;
                aa8Var.B = z ? 7 : 1;
                aa8Var.g.s(aa8Var.z, n99Var.isSeekable(), aa8Var.A);
                if (aa8Var.v) {
                    return;
                }
                aa8Var.l();
                return;
            case 12:
                Function0 function0 = (Function0) this.b;
                Function0 function1 = (Function0) this.c;
                try {
                    function0.invoke();
                    if (function1 != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (function1 != null) {
                        function1.invoke();
                    }
                }
            case 13:
                md8 md8Var = (md8) this.b;
                ds5 ds5Var = (ds5) this.c;
                ArrayList arrayList2 = md8Var.e;
                int size2 = arrayList2.size();
                do {
                    if (i3 >= size2) {
                        obj = null;
                        break;
                    } else {
                        obj = arrayList2.get(i3);
                        i3++;
                    }
                } while (!Intrinsics.b(((nd8) obj).a, ds5Var));
                nd8 nd8Var = (nd8) obj;
                if (nd8Var != null) {
                    arrayList2.remove(nd8Var);
                    if (nd8Var.b) {
                        jd8 jd8Var = md8Var.d;
                        yt9 yt9Var = jd8Var.b;
                        if (yt9Var != null) {
                            yt9Var.h(null);
                        }
                        md8Var.a(true);
                        jd8Var.a.clear();
                        return;
                    }
                    return;
                }
                return;
            case 14:
                ReactHostImpl reactHostImpl = (ReactHostImpl) this.b;
                b8a b8aVar = (b8a) this.c;
                AtomicInteger atomicInteger = ReactHostImpl.z;
                Exception excC = b8aVar.c();
                if (excC != null) {
                    reactHostImpl.g(excC);
                    return;
                } else {
                    j2b.h("Required value was null.");
                    return;
                }
            case 15:
                EditText editText = (EditText) this.b;
                ReportActivity reportActivity = (ReportActivity) this.c;
                int i7 = ReportActivity.L;
                if (editText.isShown()) {
                    editText.requestFocus();
                    Editable text = editText.getText();
                    editText.setSelection(text != null ? text.length() : 0);
                    e.c(editText);
                    reportActivity.N();
                    return;
                }
                return;
            case 16:
                gm2 gm2Var = (gm2) this.b;
                ReportMoreDialog reportMoreDialog = (ReportMoreDialog) this.c;
                View view3 = gm2Var.d;
                view3.getClass();
                if (!view3.isLaidOut() || view3.isLayoutRequested()) {
                    view3.addOnLayoutChangeListener(new nt8(reportMoreDialog, 2));
                    return;
                } else {
                    reportMoreDialog.u();
                    return;
                }
            case 17:
                wt8 wt8Var = (wt8) this.b;
                PerformanceParams performanceParams = (PerformanceParams) this.c;
                wt8Var.getClass();
                try {
                    LinkedHashMap<String, Object> linkedHashMap = performanceParams.properties;
                    if (linkedHashMap != null) {
                        performanceParams.reportParams = qc4.a.toJson(linkedHashMap);
                        Objects.toString(performanceParams.properties.get(TrackingParamKeys.PROPERTIES));
                    }
                    String str = performanceParams.reportParams;
                    if (str != null && str.length() != 0) {
                        wt8Var.e().insertPerformance(performanceParams);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    if (!wt8Var.a) {
                        wt8Var.a = true;
                        if (ap3.c() != null) {
                            ap3.c().recordException(new ReportException(e));
                        }
                    }
                    e.toString();
                    return;
                }
            case 18:
                xt8 xt8Var = (xt8) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                try {
                    eka.a().d.a(((y90) xt8Var.f4589h.b).b(Priority.HIGHEST), 1);
                    break;
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 19:
                ((lu0) this.b).g0((Typeface) this.c);
                return;
            case 20:
                dy8 dy8Var = (dy8) this.b;
                String str2 = (String) this.c;
                fy8 fy8Var = dy8Var.b;
                fy8Var.c("request_success", str2, fy8Var.f);
                return;
            case 21:
                QueryWebRewardBean queryWebRewardBean = (QueryWebRewardBean) this.b;
                b bVar = (b) this.c;
                q21 q21Var = q21.a;
                String strD = q21.d(queryWebRewardBean.getZipPath());
                try {
                    mu8 mu8Var = new mu8();
                    strD.getClass();
                    mu8Var.h(strD);
                    mu8Var.d();
                    ou8 ou8VarB = mu8Var.b();
                    jd7 jd7Var = ow8.a;
                    ow8.b(ou8VarB, null, new wd0(strD, 23, bVar, queryWebRewardBean), 6);
                    return;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    zy5.a.e("RewardWebManager", "downOfflineSource exception-->" + e2);
                    bVar.a.put(queryWebRewardBean.getH5id(), Boolean.FALSE);
                    b.s(bVar, 1, queryWebRewardBean, strD, null, e2.toString(), null, 40);
                    return;
                }
            case 22:
                SdkProperties.lambda$notifyInitializationFailed$1((InitializationListener) this.b, (String) this.c);
                return;
            case 23:
                SdkProperties.lambda$notifyInitializationFailed$2((IUnityAdsInitializationListener) this.b, (String) this.c);
                return;
            case 24:
                SearchActivity searchActivity = (SearchActivity) this.b;
                String str3 = (String) this.c;
                int i8 = SearchActivity.J;
                ((ja) searchActivity.C()).q.setSelection(str3.length());
                ((ja) searchActivity.C()).q.clearFocus();
                return;
            case 25:
                ((SessionManager) this.b).lambda$saveCurrentSessionDuration$2((Context) this.c);
                return;
            case 26:
                SphericalGLSurfaceView sphericalGLSurfaceView = (SphericalGLSurfaceView) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                SurfaceTexture surfaceTexture2 = sphericalGLSurfaceView.g;
                Surface surface = sphericalGLSurfaceView.f984h;
                Surface surface2 = new Surface(surfaceTexture);
                sphericalGLSurfaceView.g = surfaceTexture;
                sphericalGLSurfaceView.f984h = surface2;
                Iterator it = sphericalGLSurfaceView.a.iterator();
                while (it.hasNext()) {
                    ((mf3) it.next()).a.Q(surface2);
                }
                if (surfaceTexture2 != null) {
                    surfaceTexture2.release();
                }
                if (surface != null) {
                    surface.release();
                    return;
                }
                return;
            case 27:
                io.bidmachine.media3.exoplayer.video.spherical.SphericalGLSurfaceView sphericalGLSurfaceView2 = (io.bidmachine.media3.exoplayer.video.spherical.SphericalGLSurfaceView) this.b;
                SurfaceTexture surfaceTexture3 = (SurfaceTexture) this.c;
                SurfaceTexture surfaceTexture4 = sphericalGLSurfaceView2.g;
                Surface surface3 = sphericalGLSurfaceView2.f3210h;
                Surface surface4 = new Surface(surfaceTexture3);
                sphericalGLSurfaceView2.g = surfaceTexture3;
                sphericalGLSurfaceView2.f3210h = surface4;
                Iterator it2 = sphericalGLSurfaceView2.a.iterator();
                while (it2.hasNext()) {
                    ((lf3) it2.next()).a.M(surface4);
                }
                if (surfaceTexture4 != null) {
                    surfaceTexture4.release();
                }
                if (surface3 != null) {
                    surface3.release();
                    return;
                }
                return;
            case 28:
                nt9 nt9Var = (nt9) this.b;
                Function0 function2 = (Function0) this.c;
                if (nt9Var.g) {
                    return;
                }
                try {
                    px8 px8Var = Result.Companion;
                    objH = Result.m806constructorimpl(function2.invoke());
                    break;
                } catch (Throwable th2) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th2);
                }
                Result.m809exceptionOrNullimpl(objH);
                return;
            default:
                Collection<ru9> collection = (Collection) this.b;
                Object obj4 = su9.a;
                ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = (ScheduledThreadPoolExecutor) this.c;
                try {
                    for (ru9 ru9Var : collection) {
                        tt8.a.n("m_performance_event", ru9Var.a, ru9Var.b, ru9Var.c);
                    }
                    su9.g(scheduledThreadPoolExecutor);
                    return;
                } catch (Throwable th3) {
                    su9.g(scheduledThreadPoolExecutor);
                    throw th3;
                }
        }
    }

    public /* synthetic */ fr7(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }
}
