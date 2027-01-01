package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.media.metrics.NetworkEvent;
import android.media.metrics.PlaybackErrorEvent;
import android.media.metrics.PlaybackMetrics;
import android.media.metrics.PlaybackStateEvent;
import android.media.metrics.TrackChangeEvent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Debug;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.applovin.impl.g3;
import com.applovin.impl.mediation.MediationServiceImpl;
import com.applovin.impl.mediation.ads.MaxFullscreenAdImpl;
import com.applovin.mediation.MaxAd;
import com.facebook.internal.a0;
import com.facebook.internal.c0;
import com.facebook.login.widget.LoginButton;
import com.facebook.react.bridge.queue.MessageQueueThreadImpl;
import com.facebook.react.common.futures.SimpleSettableFuture;
import com.google.android.material.tabs.b;
import com.mbridge.msdk.config.component.load.LoadCpt;
import com.mbridge.msdk.out.strategy.component.NativeComponentStrategy;
import com.newleaf.app.android.victor.cmsrn.bridge.router.NativeRouterModule;
import com.newleaf.app.android.victor.common.a;
import com.newleaf.app.android.victor.library.fragment.NewMyListFragment;
import com.newleaf.app.android.victor.player.bean.EpisodeEntity;
import com.newleaf.app.android.victor.player.bean.PlayletEntity;
import com.newleaf.app.android.victor.player.newunlock.NewRechargeDialog;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import io.adjoe.logger.JoeLogger;
import io.bidmachine.ads.networks.adaptiverendering.measurer.OMMeasurer;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class oi5 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ oi5(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0151  */
    /* JADX WARN: Code duplicated, block: B:77:0x0178  */
    /* JADX WARN: Code duplicated, block: B:78:0x017a  */
    /* JADX WARN: Code duplicated, block: B:79:0x017c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0183  */
    /* JADX WARN: Code duplicated, block: B:82:0x0185  */
    /* JADX WARN: Code duplicated, block: B:84:0x018b  */
    /* JADX WARN: Code duplicated, block: B:85:0x018d  */
    @Override // java.lang.Runnable
    public final void run() {
        Object objH;
        View childAt;
        Object objH2;
        int i2 = 4;
        int i3 = 2;
        boolean z = false;
        switch (this.a) {
            case 0:
                JoeLogger.log$lambda$1((JoeLogger.LogItem) this.b, (JoeLogger) this.c);
                return;
            case 1:
                cn5 cn5Var = (cn5) this.b;
                Function0 function0 = (Function0) this.c;
                if (cn5Var.f463i) {
                    return;
                }
                try {
                    px8 px8Var = Result.Companion;
                    objH = Result.m806constructorimpl(function0.invoke());
                    break;
                } catch (Throwable th) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th);
                }
                Result.m809exceptionOrNullimpl(objH);
                return;
            case 2:
                ((LoadCpt) this.b).c((String) this.c);
                return;
            case 3:
                String str = (String) this.b;
                LoginButton loginButton = (LoginButton) this.c;
                int i4 = LoginButton.y;
                loginButton.getActivity().runOnUiThread(new oi5(i2, loginButton, c0.k(str, false)));
                return;
            case 4:
                LoginButton loginButton2 = (LoginButton) this.b;
                a0 a0Var = (a0) this.c;
                int i5 = LoginButton.y;
                if (st1.a.contains(loginButton2) || a0Var == null) {
                    return;
                }
                try {
                    if (a0Var.c && loginButton2.getVisibility() == 0) {
                        loginButton2.h(a0Var.b);
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    st1.a(loginButton2, th2);
                    return;
                }
            case 5:
                t46 t46Var = (t46) this.b;
                u46 u46Var = (u46) this.c;
                v46 v46Var = t46Var.j;
                zm5 zm5Var = t46Var.a;
                v46Var.getClass();
                y62 y62Var = new y62(v46Var.a, zm5Var);
                try {
                    t46Var.f.invoke(((lw3) y62Var.g).toString());
                    while (true) {
                        if (!t46Var.a(u46Var)) {
                            y62Var.a();
                            synchronized (t46Var) {
                                try {
                                    if (t46Var.a(u46Var)) {
                                        t46Var.f4176h = null;
                                    }
                                    Unit unit = Unit.a;
                                    break;
                                } catch (Throwable th3) {
                                    throw th3;
                                }
                            }
                        }
                        if (((Boolean) t46Var.b.invoke()).booleanValue()) {
                            if (Debug.isDebuggerConnected()) {
                                Thread.sleep(1000L);
                            } else {
                                s46 s46Var = new s46(y62Var, ((Number) t46Var.a.invoke()).longValue(), t46Var, u46Var);
                                ((AtomicLong) y62Var.f).set(0L);
                                if (((Handler) y62Var.d).post((lw3) y62Var.g)) {
                                    if (!z) {
                                        try {
                                            t46Var.e.invoke();
                                            z = true;
                                        } catch (Throwable th4) {
                                            y62Var.a();
                                            throw th4;
                                        }
                                    }
                                    t46Var.d.invoke(s46Var);
                                    y62Var.a();
                                    if (!t46Var.a(u46Var)) {
                                        y62Var.a();
                                        synchronized (t46Var) {
                                            try {
                                                if (t46Var.a(u46Var)) {
                                                    t46Var.f4176h = null;
                                                }
                                                Unit unit2 = Unit.a;
                                                break;
                                            } catch (Throwable th5) {
                                                throw th5;
                                            }
                                        }
                                    }
                                    long jLongValue = ((Number) t46Var.c.invoke()).longValue() - (SystemClock.uptimeMillis() - s46Var.e);
                                    if (jLongValue > 0) {
                                        Thread.sleep(jLongValue);
                                    }
                                } else {
                                    Thread.sleep(250L);
                                }
                            }
                            break;
                        } else {
                            synchronized (t46Var) {
                                try {
                                    if (t46Var.a(u46Var) && !((Boolean) t46Var.b.invoke()).booleanValue()) {
                                        t46Var.f4176h = null;
                                    }
                                    Unit unit3 = Unit.a;
                                } catch (Throwable th6) {
                                    throw th6;
                                }
                            }
                        }
                    }
                } catch (InterruptedException unused) {
                    y62Var.a();
                    synchronized (t46Var) {
                        try {
                            if (t46Var.a(u46Var)) {
                                t46Var.f4176h = null;
                            }
                            Unit unit4 = Unit.a;
                        } catch (Throwable th7) {
                            throw th7;
                        }
                        break;
                    }
                } catch (Throwable th8) {
                    try {
                        synchronized (t46Var) {
                            try {
                                if (t46Var.a(u46Var)) {
                                    t46Var.f4177i = th8 instanceof OutOfMemoryError ? "OutOfMemoryError" : th8.getClass().getSimpleName();
                                    t46Var.f4176h = null;
                                }
                                Unit unit5 = Unit.a;
                                try {
                                    px8 px8Var3 = Result.Companion;
                                    t46Var.g.invoke(th8);
                                    Result.m806constructorimpl(Unit.a);
                                } catch (Throwable th9) {
                                    px8 px8Var4 = Result.Companion;
                                    Result.m806constructorimpl(new Result.Failure(th9));
                                }
                                y62Var.a();
                                synchronized (t46Var) {
                                    try {
                                        if (t46Var.a(u46Var)) {
                                            t46Var.f4176h = null;
                                        }
                                        Unit unit6 = Unit.a;
                                    } catch (Throwable th10) {
                                        throw th10;
                                    }
                                }
                            } catch (Throwable th11) {
                                throw th11;
                            }
                            break;
                        }
                    } catch (Throwable th12) {
                        y62Var.a();
                        synchronized (t46Var) {
                            try {
                                if (t46Var.a(u46Var)) {
                                    t46Var.f4176h = null;
                                }
                                Unit unit7 = Unit.a;
                                throw th12;
                            } catch (Throwable th13) {
                                throw th13;
                            }
                        }
                    }
                }
                return;
            case 6:
                ((MaxFullscreenAdImpl) this.b).a((Long) this.c);
                return;
            case 7:
                ((MaxFullscreenAdImpl.b) this.b).a((MaxAd) this.c);
                return;
            case 8:
                ((MaxFullscreenAdImpl.b) this.b).a((g3) this.c);
                return;
            case 9:
                ((fe6) this.b).d.reportNetworkEvent((NetworkEvent) this.c);
                return;
            case 10:
                ((fe6) this.b).d.reportPlaybackMetrics((PlaybackMetrics) this.c);
                return;
            case 11:
                ((fe6) this.b).d.reportTrackChangeEvent((TrackChangeEvent) this.c);
                return;
            case 12:
                ((fe6) this.b).d.reportPlaybackStateEvent((PlaybackStateEvent) this.c);
                return;
            case 13:
                ((fe6) this.b).d.reportPlaybackErrorEvent((PlaybackErrorEvent) this.c);
                return;
            case 14:
                ((xo1) this.b).accept((kf6) this.c);
                return;
            case 15:
                ((MediationServiceImpl.b) this.b).a((MaxAd) this.c);
                return;
            case 16:
                MessageQueueThreadImpl.callOnQueue$lambda$0((SimpleSettableFuture) this.b, (Callable) this.c);
                return;
            case 17:
                View view = (View) this.b;
                hk6 hk6Var = (hk6) this.c;
                if (st1.a.contains(hk6.class)) {
                    return;
                }
                try {
                    if (view instanceof EditText) {
                        hk6Var.b(view);
                        return;
                    }
                    return;
                } catch (Throwable th14) {
                    st1.a(hk6.class, th14);
                    return;
                }
            case 18:
                ((wv6) this.b).k((wb3) this.c);
                return;
            case 19:
                ((NativeComponentStrategy) this.b).lambda$loadInternal$1((Exception) this.c);
                return;
            case 20:
                NativeRouterModule.openSystemBrowser$lambda$0((NativeRouterModule) this.b, (String) this.c);
                return;
            case 21:
                a17 a17Var = (a17) this.b;
                Context context = (Context) this.c;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new au(a17Var, i3), intentFilter);
                return;
            case 22:
                ((l62) this.c).a(((b17) this.b).c());
                return;
            case 23:
                au auVar = (au) this.b;
                Context context2 = (Context) this.c;
                a17 a17Var2 = (a17) auVar.b;
                ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                if (connectivityManager == null) {
                    i2 = 0;
                } else {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            i2 = 1;
                        } else {
                            int type = activeNetworkInfo.getType();
                            if (type == 0) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        i2 = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        break;
                                    case 13:
                                        i2 = 5;
                                        break;
                                    case 16:
                                    case 19:
                                    default:
                                        i2 = 6;
                                        break;
                                    case 18:
                                        i2 = 2;
                                        break;
                                    case 20:
                                        if (jya.a >= 29) {
                                            i2 = 0;
                                        } else {
                                            i2 = 9;
                                        }
                                        break;
                                }
                            } else if (type == 1) {
                                i2 = 2;
                            } else if (type == 4 || type == 5) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                        i2 = 3;
                                        break;
                                    case 3:
                                    case 4:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 11:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        break;
                                    case 13:
                                        i2 = 5;
                                        break;
                                    case 16:
                                    case 19:
                                    default:
                                        i2 = 6;
                                        break;
                                    case 18:
                                        i2 = 2;
                                        break;
                                    case 20:
                                        if (jya.a >= 29) {
                                            i2 = 0;
                                        } else {
                                            i2 = 9;
                                        }
                                        break;
                                }
                            } else if (type != 6) {
                                i2 = type != 9 ? 8 : 7;
                            } else {
                                i2 = 5;
                            }
                        }
                    } catch (SecurityException unused2) {
                    }
                }
                if (jya.a < 31 || i2 != 5) {
                    a17Var2.n(i2);
                    return;
                } else {
                    tl.j(context2, a17Var2);
                    return;
                }
            case 24:
                NewMyListFragment newMyListFragment = (NewMyListFragment) this.b;
                b bVar = (b) this.c;
                View childAt2 = ((a14) newMyListFragment.k()).E.getChildAt(0);
                ViewGroup viewGroup = childAt2 instanceof ViewGroup ? (ViewGroup) childAt2 : null;
                if (viewGroup == null || (childAt = viewGroup.getChildAt(bVar.e)) == null) {
                    return;
                }
                ((a14) newMyListFragment.k()).E.smoothScrollTo(childAt.getLeft() - ((((a14) newMyListFragment.k()).E.getWidth() - childAt.getWidth()) / 2), 0);
                return;
            case 25:
                NewRechargeDialog newRechargeDialog = (NewRechargeDialog) this.b;
                MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) this.c;
                maxHeightRecyclerView.getClass();
                newRechargeDialog.K(maxHeightRecyclerView);
                return;
            case 26:
                OMMeasurer.registerView$lambda$8((OMMeasurer) this.b, (View) this.c);
                return;
            case 27:
                Function0 function1 = (Function0) this.b;
                String str2 = (String) this.c;
                try {
                    px8 px8Var5 = Result.Companion;
                    objH2 = Result.m806constructorimpl(function1.invoke());
                    break;
                } catch (Throwable th15) {
                    px8 px8Var6 = Result.Companion;
                    objH2 = y02.h(th15);
                }
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH2);
                if (thM809exceptionOrNullimpl != null) {
                    Log.e("CmsApm", "Observability control operation failed: ".concat(str2), thM809exceptionOrNullimpl);
                    return;
                }
                return;
            case 28:
                Ref$BooleanRef ref$BooleanRef = (Ref$BooleanRef) this.b;
                Activity activity = (Activity) this.c;
                ref$BooleanRef.element = true;
                activity.finish();
                return;
            default:
                oq7 oq7Var = (oq7) this.b;
                Activity activity2 = (Activity) this.c;
                if (!oq7Var.j || oq7Var.k != activity2 || activity2.isFinishing() || activity2.isDestroyed() || !oq7Var.e(null) || bq7.b) {
                    oq7Var.j = false;
                    oq7Var.k = null;
                    return;
                }
                Activity activityE = os6.a.e();
                rp4 rp4Var = oq7Var.g;
                h viewModel = rp4Var != null ? rp4Var.getViewModel() : null;
                PlayletEntity playletEntity = viewModel != null ? viewModel.E : null;
                if (viewModel == null || activityE == null || playletEntity == null) {
                    bq7.a(false);
                    return;
                }
                String book_id = playletEntity.getBook_id();
                EpisodeEntity episodeEntity = viewModel.F;
                a.f(activity2, book_id, 1, episodeEntity != null ? episodeEntity.getChapter_id() : null, null, "PIP", false, viewModel.I, viewModel.R0, null, null, null, viewModel.x1, false, 0, 0, null, null, null, new gd7(i3), null, false, false, 486489432);
                return;
        }
    }
}
