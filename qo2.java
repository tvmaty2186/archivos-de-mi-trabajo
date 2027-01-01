package defpackage;

import android.app.Application;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Process;
import android.os.Trace;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.crazymaple.eventtracking.EventTrackingClient;
import com.crazymaple.eventtracking.internal.EventChannelRuntime;
import com.crazymaple.eventtracking.internal.db.RoomDatabaseCoordinatorRegistry;
import com.crazymaple.reelshort.common.dialog.ExitRecommendDialog;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.fabric.FabricUIManagerBinding;
import com.facebook.react.modules.core.ReactChoreographer$CallbackType;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.ad.h;
import com.newleaf.app.android.victor.common.vote.EpisodeVoteDialog;
import com.newleaf.app.android.victor.common.vote.v2.EpisodeVoteChannelFragment;
import com.newleaf.app.android.victor.dialog.web.VoteRewardWebDialog;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragmentV2;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverContentFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingBookFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.e;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouChannelFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouNewBookFragment;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookActivity;
import com.newleaf.app.android.victor.hall.ranking.FilterRankingBookFragment;
import com.newleaf.app.android.victor.login.email.v2.EmailCodeActivity;
import com.newleaf.app.android.victor.manager.p;
import com.newleaf.app.android.victor.player.exitRecommend.ExitRecommendV3Dialog;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import com.newleaf.app.android.victor.report.kissreport.c;
import com.newleaf.app.android.victor.view.CustomNestedScrollView;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import java.lang.ref.WeakReference;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.Unit;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class qo2 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ qo2(Handler.Callback callback, Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    private final void a() {
        av3 av3Var = (av3) this.b;
        synchronized (av3Var.d) {
            try {
                if (av3Var.f301h == null) {
                    return;
                }
                try {
                    qv3 qv3VarC = av3Var.c();
                    int i2 = qv3VarC.e;
                    if (i2 == 2) {
                        synchronized (av3Var.d) {
                        }
                    }
                    if (i2 != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + i2 + ")");
                    }
                    try {
                        int i3 = hga.a;
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        v57 v57Var = av3Var.c;
                        Context context = av3Var.a;
                        v57Var.getClass();
                        Typeface typefaceS = uma.a.s(context, new qv3[]{qv3VarC}, 0);
                        MappedByteBuffer mappedByteBufferV = hya.V(av3Var.a, qv3VarC.a);
                        if (mappedByteBufferV == null || typefaceS == null) {
                            throw new RuntimeException("Unable to open file.");
                        }
                        try {
                            Trace.beginSection("EmojiCompat.MetadataRepo.create");
                            ve9 ve9Var = new ve9(typefaceS, mq5.S(mappedByteBufferV));
                            Trace.endSection();
                            Trace.endSection();
                            synchronized (av3Var.d) {
                                try {
                                    f6c f6cVar = av3Var.f301h;
                                    if (f6cVar != null) {
                                        f6cVar.G(ve9Var);
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            av3Var.b();
                        } catch (Throwable th2) {
                            int i4 = hga.a;
                            Trace.endSection();
                            throw th2;
                        }
                    } catch (Throwable th3) {
                        int i5 = hga.a;
                        Trace.endSection();
                        throw th3;
                    }
                } catch (Throwable th4) {
                    synchronized (av3Var.d) {
                        try {
                            f6c f6cVar2 = av3Var.f301h;
                            if (f6cVar2 != null) {
                                f6cVar2.F(th4);
                            }
                            av3Var.b();
                        } catch (Throwable th5) {
                            throw th5;
                        }
                    }
                }
            } catch (Throwable th6) {
                throw th6;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        rv mtbVar;
        rv mtbVar2;
        boolean z;
        Object objH;
        int i2 = 2;
        InterruptedException interruptedException = null;
        int i3 = 0;
        boolean z2 = true;
        switch (this.a) {
            case 0:
                DiscoverCategoryFragmentV2 discoverCategoryFragmentV2 = (DiscoverCategoryFragmentV2) this.b;
                if (discoverCategoryFragmentV2.isAdded() && discoverCategoryFragmentV2.q()) {
                    discoverCategoryFragmentV2.Y();
                    return;
                }
                return;
            case 1:
                DiscoverContentFragment discoverContentFragment = (DiscoverContentFragment) this.b;
                discoverContentFragment.P();
                DiscoverContentFragment.O(discoverContentFragment, 0, null, 3);
                discoverContentFragment.F();
                return;
            case 2:
                ((lz3) ((DiscoverFilterRankingBookFragment) this.b).k()).s.r(true);
                return;
            case 3:
                DiscoverFirstChannelFragment discoverFirstChannelFragment = (DiscoverFirstChannelFragment) this.b;
                if (discoverFirstChannelFragment.isResumed()) {
                    dq2 dq2Var = discoverFirstChannelFragment.v;
                    dq2Var.getClass();
                    qhc.f3968h = new WeakReference(dq2Var);
                    if (!qhc.f) {
                        qhc.g = true;
                        qhc.a0();
                    } else if (!p.f) {
                        qhc.v(dq2Var, false);
                    }
                    ((e) discoverFirstChannelFragment.l()).l();
                    return;
                }
                return;
            case 4:
                y75 y75Var = (y75) this.b;
                try {
                    boolean z3 = y75Var.s.e;
                    LinearLayout linearLayout = y75Var.r;
                    if (z3) {
                        linearLayout.getClass();
                        linearLayout.setVisibility(0);
                    } else {
                        linearLayout.getClass();
                        linearLayout.setVisibility(8);
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 5:
                ((RecyclerView) this.b).scrollToPosition(0);
                return;
            case 6:
                ((pm1) this.b).b = false;
                return;
            case 7:
                t23 t23Var = (t23) this.b;
                boolean zIsPopupShowing = t23Var.f4164h.isPopupShowing();
                t23Var.s(zIsPopupShowing);
                t23Var.m = zIsPopupShowing;
                return;
            case 8:
                EmailCodeActivity emailCodeActivity = (EmailCodeActivity) this.b;
                int i4 = EmailCodeActivity.G;
                Window window = emailCodeActivity.getWindow();
                View currentFocus = emailCodeActivity.getCurrentFocus();
                if (currentFocus == null) {
                    currentFocus = ((n7) emailCodeActivity.C()).s;
                    currentFocus.getClass();
                }
                qp9 qp9Var = new qp9(currentFocus);
                int i5 = Build.VERSION.SDK_INT;
                if (i5 >= 30) {
                    mtbVar = new ntb(window, qp9Var);
                } else {
                    mtbVar = i5 >= 26 ? new mtb(window, qp9Var) : new ltb(window, qp9Var);
                }
                mtbVar.n0(8);
                return;
            case 9:
                EpisodePlayerActivity episodePlayerActivity = (EpisodePlayerActivity) this.b;
                Regex regex = EpisodePlayerActivity.c0;
                if (u8b.n(episodePlayerActivity)) {
                    Window window2 = episodePlayerActivity.getWindow();
                    if (window2 != null) {
                        u8b.k(window2, false);
                        return;
                    }
                    return;
                }
                Window window3 = episodePlayerActivity.getWindow();
                if (window3 != null) {
                    qp9 qp9Var2 = new qp9(window3.getDecorView());
                    int i6 = Build.VERSION.SDK_INT;
                    if (i6 >= 30) {
                        mtbVar2 = new ntb(window3, qp9Var2);
                    } else {
                        mtbVar2 = i6 >= 26 ? new mtb(window3, qp9Var2) : new ltb(window3, qp9Var2);
                    }
                    mtbVar2.n0(2);
                    return;
                }
                return;
            case 10:
                EpisodeVoteChannelFragment episodeVoteChannelFragment = (EpisodeVoteChannelFragment) this.b;
                ViewParent parent = ((oz3) episodeVoteChannelFragment.k()).C.getParent();
                View view = parent instanceof View ? (View) parent : null;
                if (view == null) {
                    return;
                }
                View childAt = ((oz3) episodeVoteChannelFragment.k()).C.getChildAt(0);
                ViewGroup viewGroup = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
                if (viewGroup == null) {
                    return;
                }
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                int iE = goa.e(44.0f);
                ArrayList arrayList = new ArrayList();
                int childCount = viewGroup.getChildCount();
                int i7 = 0;
                while (i7 < childCount) {
                    View childAt2 = viewGroup.getChildAt(i7);
                    if (!childAt2.isShown() || childAt2.getWidth() <= 0 || childAt2.getHeight() <= 0) {
                        z = z2;
                    } else {
                        int[] iArr2 = new int[i2];
                        childAt2.getLocationOnScreen(iArr2);
                        int height = iE - childAt2.getHeight();
                        if (height < 0) {
                            height = i3;
                        }
                        int i8 = height / 2;
                        z = z2;
                        int i9 = iArr2[i3] - iArr[i3];
                        arrayList.add(new sa3(new Rect(i9, (iArr2[z ? 1 : 0] - iArr[z ? 1 : 0]) - i8, childAt2.getWidth() + i9, childAt2.getHeight() + (iArr2[z ? 1 : 0] - iArr[z ? 1 : 0]) + (height - i8)), childAt2));
                    }
                    i7++;
                    z2 = z;
                    i2 = 2;
                    i3 = 0;
                }
                if (!arrayList.isEmpty()) {
                    view.setTouchDelegate(new ua3(view, arrayList));
                    return;
                }
                ViewParent parent2 = ((oz3) episodeVoteChannelFragment.k()).C.getParent();
                View view2 = parent2 instanceof View ? (View) parent2 : null;
                if (view2 == null) {
                    return;
                }
                view2.setTouchDelegate(null);
                return;
            case 11:
                ImageView imageView = ((zj2) ((EpisodeVoteDialog) this.b).o()).s;
                imageView.getClass();
                imageView.setVisibility(0);
                return;
            case 12:
                ((VoteRewardWebDialog) this.b).F();
                return;
            case 13:
                ec3 ec3Var = (ec3) this.b;
                UiThreadUtil.assertOnUiThread();
                ec3Var.j.c = true;
                return;
            case 14:
                dc3 dc3Var = (dc3) this.b;
                if (dc3Var.b) {
                    return;
                }
                dc3Var.b = true;
                fh8 fh8Var = fh8.f;
                if (fh8Var != null) {
                    fh8Var.b(ReactChoreographer$CallbackType.TIMERS_EVENTS, ((ec3) dc3Var.d).j);
                    return;
                } else {
                    j2b.h("ReactChoreographer needs to be initialized.");
                    return;
                }
            case 15:
                EventTrackingClient eventTrackingClient = (EventTrackingClient) this.b;
                RoomDatabaseCoordinatorRegistry.Lease lease = eventTrackingClient.b;
                try {
                    try {
                        eventTrackingClient.c.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);
                        break;
                    } catch (InterruptedException e2) {
                        Thread.currentThread().interrupt();
                        eventTrackingClient.e("Waiting for database worker was interrupted", e2);
                        interruptedException = e2;
                    }
                    eventTrackingClient.o.awaitUploadTermination();
                    EventChannelRuntime eventChannelRuntime = eventTrackingClient.p;
                    if (eventChannelRuntime != null) {
                        eventChannelRuntime.awaitUploadTermination();
                        break;
                    }
                    try {
                        lease.close();
                        break;
                    } catch (Throwable th) {
                        if (interruptedException == null) {
                            interruptedException = th;
                        }
                    }
                    eventTrackingClient.b(interruptedException);
                    return;
                } catch (Throwable th2) {
                    th = th2;
                    if (interruptedException != null) {
                        th = interruptedException;
                    }
                    try {
                        lease.close();
                        break;
                    } catch (Throwable unused) {
                    }
                    eventTrackingClient.b(th);
                    return;
                }
            case 16:
                jo8 jo8Var = ((ExitRecommendDialog) this.b).p;
                if (jo8Var != null) {
                    jo8.h(jo8Var, jo8Var.e);
                    return;
                }
                return;
            case 17:
                lo8 lo8Var = ((ExitRecommendV3Dialog) this.b).o;
                if (lo8Var != null) {
                    lo8.m(lo8Var, lo8Var.d);
                    return;
                }
                return;
            case 18:
                rf3 rf3Var = (rf3) this.b;
                x72 x72Var = rf3Var.F;
                Context context = rf3Var.e;
                int i10 = jya.a;
                Integer numValueOf = Integer.valueOf(x20.p(context).generateAudioSessionId());
                x72Var.f = numValueOf;
                ((m5a) x72Var.c).c(new ae(23, x72Var, numValueOf));
                return;
            case 19:
                jy7 jy7Var = (jy7) this.b;
                try {
                    synchronized (jy7Var) {
                    }
                    try {
                        jy7Var.a.handleMessage(jy7Var.c, jy7Var.d);
                        return;
                    } finally {
                        jy7Var.a(true);
                    }
                } catch (ExoPlaybackException e3) {
                    te6.c0("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e3);
                    kd4.k(e3);
                    return;
                }
            case 20:
                ky7 ky7Var = (ky7) this.b;
                try {
                    synchronized (ky7Var) {
                    }
                    try {
                        ky7Var.a.handleMessage(ky7Var.d, ky7Var.e);
                        return;
                    } finally {
                        ky7Var.b(true);
                    }
                } catch (com.google.android.exoplayer2.ExoPlaybackException e4) {
                    hw6.X("ExoPlayerImplInternal", "Unexpected error delivering message on external thread.", e4);
                    kd4.k(e4);
                    return;
                }
            case 21:
                h hVar = (h) this.b;
                rv.r(hVar.f, "ExtraAdHelper:Ad load timeout");
                c.n1(lt8.a, "fail", null, Integer.valueOf(hVar.b), "", null, null, null, null, null, null, "has not load ad yet", null, null, null, 0, null, null, "not_ready", null, null, null, null, null, null, null, null, 66976754);
                hVar.d.compareAndSet(true, false);
                geb gebVar = hVar.e;
                if (gebVar != null) {
                    geb.a(gebVar);
                }
                rea.g(R.string.video_not_ready);
                return;
            case 22:
                dc3 dc3Var2 = (dc3) this.b;
                if (dc3Var2.b) {
                    return;
                }
                dc3Var2.b = true;
                fh8 fh8Var2 = fh8.f;
                if (fh8Var2 != null) {
                    fh8Var2.b(ReactChoreographer$CallbackType.TIMERS_EVENTS, ((bj3) dc3Var2.d).e);
                    return;
                } else {
                    j2b.h("ReactChoreographer needs to be initialized.");
                    return;
                }
            case 23:
                FabricUIManager fabricUIManager = (FabricUIManager) ((oz6) this.b).b;
                fabricUIManager.mMountNotificationScheduled = false;
                List list = fabricUIManager.mSurfaceIdsWithPendingMountNotification;
                fabricUIManager.mSurfaceIdsWithPendingMountNotification = new ArrayList();
                FabricUIManagerBinding fabricUIManagerBinding = fabricUIManager.mBinding;
                if (fabricUIManagerBinding == null || fabricUIManager.mDestroyed) {
                    return;
                }
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    fabricUIManagerBinding.reportMount(((Integer) it.next()).intValue());
                }
                return;
            case 24:
                FilterRankingBookActivity filterRankingBookActivity = (FilterRankingBookActivity) this.b;
                filterRankingBookActivity.F = false;
                if (filterRankingBookActivity.isDestroyed() || filterRankingBookActivity.isFinishing() || ((z7) filterRankingBookActivity.C()).x.getHeight() <= 0 || ((z7) filterRankingBookActivity.C()).B.d.getHeight() <= 0) {
                    return;
                }
                XSlidingTabLayout2 xSlidingTabLayout2 = ((z7) filterRankingBookActivity.C()).A;
                xSlidingTabLayout2.getClass();
                int height2 = (((z7) filterRankingBookActivity.C()).x.getHeight() - ((z7) filterRankingBookActivity.C()).B.d.getHeight()) - (xSlidingTabLayout2.getVisibility() == 0 ? goa.e(8.0f) : 0);
                int i11 = height2 >= 1 ? height2 : 1;
                if (((z7) filterRankingBookActivity.C()).u.getLayoutParams().height != i11) {
                    LinearLayout linearLayout2 = ((z7) filterRankingBookActivity.C()).u;
                    linearLayout2.getClass();
                    u8b.a(linearLayout2, -1, Integer.valueOf(i11));
                    return;
                }
                if (((z7) filterRankingBookActivity.C()).u.getHeight() != i11 || ((z7) filterRankingBookActivity.C()).u.getMeasuredHeight() != i11) {
                    if (((z7) filterRankingBookActivity.C()).u.isLayoutRequested()) {
                        return;
                    }
                    ((z7) filterRankingBookActivity.C()).u.requestLayout();
                    return;
                } else {
                    if (((z7) filterRankingBookActivity.C()).x.isLayoutRequested() || ((z7) filterRankingBookActivity.C()).B.d.isLayoutRequested() || ((z7) filterRankingBookActivity.C()).y.isLayoutRequested() || ((z7) filterRankingBookActivity.C()).u.isLayoutRequested()) {
                        return;
                    }
                    CustomNestedScrollView customNestedScrollView = ((z7) filterRankingBookActivity.C()).y;
                    customNestedScrollView.getClass();
                    int iD = jg8.d(customNestedScrollView.getScrollY(), 0, filterRankingBookActivity.L());
                    if (customNestedScrollView.getScrollY() != iD) {
                        customNestedScrollView.scrollTo(customNestedScrollView.getScrollX(), iD);
                    }
                    filterRankingBookActivity.O(jg8.c(((z7) filterRankingBookActivity.C()).y.getScrollY() / filterRankingBookActivity.L(), 0.0f, 1.0f));
                    return;
                }
            case 25:
                ((qz3) ((FilterRankingBookFragment) this.b).k()).s.r(true);
                return;
            case 26:
                Application application = (Application) this.b;
                Process.setThreadPriority(10);
                go3 go3Var = ap3.a;
                try {
                    px8 px8Var = Result.Companion;
                    ap3.a(application);
                    objH = Result.m806constructorimpl(Unit.a);
                    break;
                } catch (Throwable th3) {
                    px8 px8Var2 = Result.Companion;
                    objH = y02.h(th3);
                }
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                if (thM809exceptionOrNullimpl != null) {
                    Log.e("FirebaseInit", "Firebase 初始化失败", thM809exceptionOrNullimpl);
                    ap3.c.set(false);
                    return;
                }
                return;
            case 27:
                a();
                return;
            case 28:
                ((ForYouChannelFragment) this.b).x();
                return;
            default:
                ForYouNewBookFragment forYouNewBookFragment = (ForYouNewBookFragment) this.b;
                ((sz3) forYouNewBookFragment.k()).t.b();
                ((sz3) forYouNewBookFragment.k()).v.r(true);
                return;
        }
    }

    public /* synthetic */ qo2(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }
}
