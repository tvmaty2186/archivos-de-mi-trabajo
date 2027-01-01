package defpackage;

import android.animation.AnimatorSet;
import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Handler;
import android.provider.MediaStore;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MenuItem;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.credentials.exceptions.ClearCredentialException;
import androidx.fragment.app.Fragment;
import com.airbnb.lottie.LottieAnimationView;
import com.bumptech.glide.load.engine.c;
import com.facebook.ads.MediaView;
import com.facebook.ads.MediaViewListener;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverContentFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSeriesCombineFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouChannelFragment;
import com.newleaf.app.android.victor.hall.foryou.fragment.ForYouPlaylistFragment;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.e;
import com.newleaf.app.android.victor.view.TryCrashStaggeredGridLayoutManager;
import com.newleaf.app.android.victor.view.XSlidingTabLayout2;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.ads.networks.adaptiverendering.a;
import io.bidmachine.media3.exoplayer.dash.DashManifestStaleException;
import io.bidmachine.rendering.ad.view.AdView;
import io.bidmachine.util.SystemComponent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class wt9 implements lca, fh6, hf, bi6, aq4, tw8, afb, db1, pn4, iw1, qw5, oq4, f79, uj3, MediaViewListener, nq4, co4, tg6 {
    public static final String[] c = {"_data"};
    public final /* synthetic */ int a;
    public Object b;

    public wt9(c20 c20Var) {
        this.a = 7;
        AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(c20Var.a).setFlags(c20Var.b).setUsage(c20Var.c);
        int i2 = iya.a;
        if (i2 >= 29) {
            z10.a(usage, c20Var.d);
        }
        if (i2 >= 32) {
            b20.a(usage, c20Var.e);
        }
        this.b = usage.build();
    }

    @Override // defpackage.tc
    public void A(Object obj, ps0 ps0Var) {
        Object obj2 = (rra) this.b;
        ((AdProcessCallback) ((ve) obj2).b).onBrokenCreativeEvent(a.b(ps0Var));
    }

    @Override // defpackage.co4
    public void B() {
        ((wo4) this.b).c();
    }

    @Override // defpackage.co4
    public void C() {
        ConstraintLayout constraintLayout;
        wo4 wo4Var = (wo4) this.b;
        iw7 iw7Var = wo4Var.g;
        if (iw7Var != null) {
            iw7Var.C();
        }
        TextureView textureView = wo4Var.f4506h;
        if (textureView == null || textureView.getParent() != null || (constraintLayout = wo4Var.d) == null) {
            return;
        }
        constraintLayout.addView(textureView, 0, new ViewGroup.LayoutParams(-2, -2));
    }

    @Override // defpackage.f79
    public boolean D(View view) {
        view.getClass();
        return false;
    }

    @Override // defpackage.nq4
    public ImageView E() {
        Fragment parentFragment = ((ForYouPlaylistFragment) this.b).getParentFragment();
        ForYouChannelFragment forYouChannelFragment = parentFragment instanceof ForYouChannelFragment ? (ForYouChannelFragment) parentFragment : null;
        if (forYouChannelFragment == null) {
            return null;
        }
        ImageView imageView = ((b04) forYouChannelFragment.k()).q;
        imageView.getClass();
        return imageView;
    }

    @Override // defpackage.tc
    public void F(Object obj) {
    }

    @Override // defpackage.nq4
    public XSlidingTabLayout2 G() {
        Fragment parentFragment = ((ForYouPlaylistFragment) this.b).getParentFragment();
        ForYouChannelFragment forYouChannelFragment = parentFragment instanceof ForYouChannelFragment ? (ForYouChannelFragment) parentFragment : null;
        if (forYouChannelFragment == null) {
            return null;
        }
        XSlidingTabLayout2 xSlidingTabLayout2 = ((b04) forYouChannelFragment.k()).s;
        xSlidingTabLayout2.getClass();
        return xSlidingTabLayout2;
    }

    @Override // defpackage.tc
    public void H(Object obj, m5 m5Var, eb3 eb3Var) {
        m5Var.getClass();
        Object obj2 = (rra) this.b;
        eb0 eb0Var = eb3Var != null ? new eb0(108, eb3Var.a) : null;
        ve veVar = (ve) obj2;
        veVar.getClass();
        ((AdProcessCallback) veVar.b).onNetworkViewabilityEvent(m5Var, eb0Var);
    }

    @Override // defpackage.bi6
    public boolean I(hh6 hh6Var) {
        Window.Callback callback = ((du) this.b).l.getCallback();
        if (callback == null) {
            return true;
        }
        callback.onMenuOpened(108, hh6Var);
        return true;
    }

    @Override // defpackage.tc
    public void J(Object obj, eb3 eb3Var) {
        eb3Var.getClass();
        Object obj2 = (rra) this.b;
        eb0 eb0Var = eb0.p;
        eb0Var.getClass();
        eb0 eb0VarA = a.a(eb3Var, eb0Var);
        ve veVar = (ve) obj2;
        veVar.getClass();
        ((AdProcessCallback) veVar.b).processLoadFail(eb0VarA);
    }

    @Override // defpackage.tg6
    public void K(Object obj) {
        ((t57) this.b).getClass();
    }

    @Override // defpackage.oq4
    public ConstraintLayout L() {
        DiscoverFirstChannelFragment discoverFirstChannelFragmentW = ((DiscoverContentFragment) this.b).w();
        if (discoverFirstChannelFragmentW != null) {
            return discoverFirstChannelFragmentW.M();
        }
        return null;
    }

    public a90 M() {
        return new a90((z80) this.b);
    }

    public void N() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(((HashMap) this.b).values());
            ((HashMap) this.b).clear();
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            o83 o83Var = (o83) arrayList.get(i2);
            if (o83Var != null) {
                o83Var.close();
            }
        }
    }

    public synchronized o83 O(jl9 jl9Var) {
        o83 o83VarA = (o83) ((HashMap) this.b).get(jl9Var);
        if (o83VarA != null) {
            synchronized (o83VarA) {
                if (!o83.p(o83VarA)) {
                    ((HashMap) this.b).remove(jl9Var);
                    xi3.l(wt9.class, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(o83VarA)), jl9Var.a, Integer.valueOf(System.identityHashCode(jl9Var)));
                    return null;
                }
                o83VarA = o83.a(o83VarA);
            }
        }
        return o83VarA;
    }

    public synchronized void P() {
        xi3.k(Integer.valueOf(((HashMap) this.b).size()), wt9.class, "Count = %d");
    }

    public void Q(jz0 jz0Var, h20 h20Var, s5 s5Var) {
        synchronized (jz0Var.e) {
            jz0Var.k = true;
        }
        jz0Var.a("post-response");
        ((s00) this.b).execute(new ky0(jz0Var, 4, h20Var, s5Var));
    }

    public void R(px0 px0Var) {
        o83 o83Var;
        px0Var.getClass();
        synchronized (this) {
            o83Var = (o83) ((HashMap) this.b).remove(px0Var);
        }
        if (o83Var == null) {
            return;
        }
        try {
            o83Var.n();
        } finally {
            o83Var.close();
        }
    }

    public synchronized void S(px0 px0Var, o83 o83Var) {
        px0Var.getClass();
        o83Var.getClass();
        gf8.h(Boolean.valueOf(o83.p(o83Var)));
        o83 o83Var2 = (o83) ((HashMap) this.b).get(px0Var);
        if (o83Var2 == null) {
            return;
        }
        u62 u62VarN = u62.n(o83Var2.a);
        u62 u62VarN2 = u62.n(o83Var.a);
        if (u62VarN != null && u62VarN2 != null) {
            try {
                if (u62VarN.r() == u62VarN2.r()) {
                    ((HashMap) this.b).remove(px0Var);
                    u62VarN2.close();
                    u62VarN.close();
                    o83Var2.close();
                    P();
                    return;
                }
            } catch (Throwable th) {
                u62VarN2.close();
                u62VarN.close();
                o83Var2.close();
                throw th;
            }
        }
        u62.p(u62VarN2);
        u62.p(u62VarN);
        o83Var2.close();
    }

    public void T(z80 z80Var) {
        this.b = z80Var;
    }

    @Override // defpackage.aq4
    public void a(int i2, int i3) {
        switch (this.a) {
            case 9:
                ((hd0) this.b).f();
                break;
            default:
                ((je0) this.b).c(i2, i3);
                break;
        }
    }

    @Override // defpackage.bi6
    public void b(hh6 hh6Var, boolean z) {
        ((du) this.b).r(hh6Var);
    }

    @Override // defpackage.oq4
    public View c() {
        switch (this.a) {
            case 18:
                DiscoverFirstChannelFragment discoverFirstChannelFragmentW = ((DiscoverContentFragment) this.b).w();
                if (discoverFirstChannelFragmentW != null) {
                    return discoverFirstChannelFragmentW.P();
                }
                return null;
            default:
                return null;
        }
    }

    @Override // defpackage.uj3
    public Object create() {
        kfa kfaVar = (kfa) this.b;
        return new m93((l94) kfaVar.a, (l94) kfaVar.b, (l94) kfaVar.c, (l94) kfaVar.d, (c) kfaVar.e, (c) kfaVar.f, (i93) kfaVar.g);
    }

    @Override // defpackage.tw8
    public void d(Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        try {
            ((vm0) this.b).a(bitmap);
        } finally {
            bitmap.recycle();
        }
    }

    @Override // defpackage.oq4
    public void e() {
        switch (this.a) {
            case 18:
                DiscoverContentFragment discoverContentFragment = (DiscoverContentFragment) this.b;
                if (!((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) discoverContentFragment.l()).I) {
                    RefreshScene refreshScene = discoverContentFragment.f2020i ? RefreshScene.CLICK_TAB : RefreshScene.DROP_DOWN;
                    discoverContentFragment.f2020i = false;
                    discoverContentFragment.K(refreshScene);
                } else {
                    ((xz3) discoverContentFragment.k()).r.b();
                }
                break;
            default:
                ((e) ((ForYouPlaylistFragment) this.b).l()).k(true);
                break;
        }
    }

    @Override // defpackage.oq4
    public boolean f() {
        TryCrashStaggeredGridLayoutManager tryCrashStaggeredGridLayoutManager;
        View viewFindViewByPosition;
        switch (this.a) {
            case 18:
                DiscoverContentFragment discoverContentFragment = (DiscoverContentFragment) this.b;
                return (((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) discoverContentFragment.l()).f2035i.size() == 0 || !((tryCrashStaggeredGridLayoutManager = discoverContentFragment.j) == null || (viewFindViewByPosition = tryCrashStaggeredGridLayoutManager.findViewByPosition(0)) == null || viewFindViewByPosition.getTop() != 0)) && !((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c) discoverContentFragment.l()).I;
            default:
                ForYouPlaylistFragment forYouPlaylistFragment = (ForYouPlaylistFragment) this.b;
                return (((e) forYouPlaylistFragment.l()).m || ((tz3) forYouPlaylistFragment.k()).t.canScrollVertically(-1)) ? false : true;
        }
    }

    @Override // defpackage.oq4
    public LottieAnimationView g() {
        switch (this.a) {
            case 18:
                DiscoverFirstChannelFragment discoverFirstChannelFragmentW = ((DiscoverContentFragment) this.b).w();
                if (discoverFirstChannelFragmentW != null) {
                    return discoverFirstChannelFragmentW.D();
                }
                return null;
            default:
                LottieAnimationView lottieAnimationView = ((tz3) ((ForYouPlaylistFragment) this.b).k()).r;
                lottieAnimationView.getClass();
                return lottieAnimationView;
        }
    }

    @Override // defpackage.tc
    public void h(Object obj, eb3 eb3Var) {
        eb3Var.getClass();
        Object obj2 = (rra) this.b;
        eb0 eb0Var = eb0.q;
        eb0Var.getClass();
        eb0 eb0VarA = a.a(eb3Var, eb0Var);
        ve veVar = (ve) obj2;
        veVar.getClass();
        ((AdProcessCallback) veVar.b).processShowFail(eb0VarA);
    }

    @Override // defpackage.tc
    public void i(Object obj) {
    }

    @Override // defpackage.nq4
    public View j() {
        return null;
    }

    @Override // defpackage.tc
    public void k(Object obj) {
    }

    @Override // defpackage.tc
    public void l(Object obj) {
    }

    @Override // defpackage.tg6
    public void m(Object obj) {
        ((t57) this.b).getClass();
    }

    @Override // defpackage.qw5
    public void maybeThrowError() throws DashManifestStaleException {
        j02 j02Var = (j02) this.b;
        j02Var.A.maybeThrowError();
        DashManifestStaleException dashManifestStaleException = j02Var.C;
        if (dashManifestStaleException != null) {
            throw dashManifestStaleException;
        }
    }

    @Override // defpackage.db1
    public void n(zj9 zj9Var, Throwable th) {
        ((ck6) this.b).getClass();
        zj9Var.getClass();
        Object objA = zj9Var.a();
        xi3.p("Fresco", "Finalized without closing: %x %x (type = %s).\nStack:\n%s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(zj9Var)), objA != null ? objA.getClass().getName() : "<value is null>", th == null ? "" : Log.getStackTraceString(th));
    }

    @Override // defpackage.lca
    public Cursor o(Uri uri) {
        String lastPathSegment = uri.getLastPathSegment();
        return ((ContentResolver) this.b).query(MediaStore.Video.Thumbnails.EXTERNAL_CONTENT_URI, c, "kind = 1 AND video_id = ?", new String[]{lastPathSegment}, null);
    }

    @Override // defpackage.tc
    public void onAdExpired(Object obj) {
        ((ve) ((rra) this.b)).y();
    }

    @Override // defpackage.tc
    public void onAdLoaded(Object obj) {
        ((u5b) ((rra) this.b)).J((AdView) obj);
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onComplete(MediaView mediaView) {
        MediationNativeAdCallback mediationNativeAdCallback = ((sj3) this.b).c;
        if (mediationNativeAdCallback != null) {
            mediationNativeAdCallback.onVideoComplete();
        }
    }

    @Override // defpackage.iw1
    public void onError(Object obj) {
        ClearCredentialException clearCredentialException = (ClearCredentialException) obj;
        clearCredentialException.getClass();
        zz0 zz0Var = (zz0) this.b;
        if (zz0Var.t() instanceof g67) {
            px8 px8Var = Result.Companion;
            zz0Var.resumeWith(Result.m806constructorimpl(new Result.Failure(clearCredentialException)));
        }
    }

    @Override // defpackage.iw1
    public void onResult(Object obj) {
        zz0 zz0Var = (zz0) this.b;
        if (zz0Var.t() instanceof g67) {
            px8 px8Var = Result.Companion;
            zz0Var.resumeWith(Result.m806constructorimpl(Unit.a));
        }
    }

    @Override // defpackage.f79
    public boolean p(View view) {
        view.getClass();
        return !((a04) ((DiscoverSeriesCombineFragment) this.b).k()).s.canScrollVertically(1);
    }

    @Override // defpackage.oq4
    public FrameLayout q() {
        DiscoverSecondChannelFragment discoverSecondChannelFragmentZ = ((DiscoverContentFragment) this.b).z();
        if (discoverSecondChannelFragmentZ != null) {
            return discoverSecondChannelFragmentZ.H();
        }
        return null;
    }

    @Override // defpackage.afb
    public ktb r(View view, ktb ktbVar, cw5 cw5Var) {
        boolean z;
        BottomAppBar bottomAppBar = (BottomAppBar) this.b;
        if (bottomAppBar.j0) {
            bottomAppBar.p0 = ktbVar.a();
        }
        boolean z2 = false;
        if (bottomAppBar.k0) {
            z = bottomAppBar.r0 != ktbVar.b();
            bottomAppBar.r0 = ktbVar.b();
        } else {
            z = false;
        }
        if (bottomAppBar.l0) {
            boolean z3 = bottomAppBar.q0 != ktbVar.c();
            bottomAppBar.q0 = ktbVar.c();
            z2 = z3;
        }
        if (!z && !z2) {
            return ktbVar;
        }
        AnimatorSet animatorSet = bottomAppBar.a0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = bottomAppBar.W;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        bottomAppBar.I();
        bottomAppBar.H();
        return ktbVar;
    }

    @Override // defpackage.tg6
    public void s(Object obj) {
        ((t57) this.b).getClass();
    }

    @Override // defpackage.co4
    public void t() {
        ((wo4) this.b).k++;
    }

    @Override // defpackage.tc
    public void u(Object obj, h78 h78Var) {
        AdView adView = (AdView) obj;
        WeakReference weakReference = io.bidmachine.rendering.view.a.c;
        Context contextC = rya.c(adView.getContext(), adView);
        contextC.getClass();
        yzb.K(contextC, h78Var);
    }

    @Override // defpackage.fh6
    public void v(hh6 hh6Var) {
        fh6 fh6Var = ((ActionMenuView) this.b).v;
        if (fh6Var != null) {
            fh6Var.v(hh6Var);
        }
    }

    @Override // defpackage.fh6
    public boolean w(hh6 hh6Var, MenuItem menuItem) {
        boolean zOnMenuItemSelected;
        v5 v5Var = ((ActionMenuView) this.b).A;
        if (v5Var != null) {
            Toolbar toolbar = (Toolbar) ((du4) v5Var).a;
            if (toolbar.G.a(menuItem)) {
                zOnMenuItemSelected = true;
            } else {
                bfa bfaVar = toolbar.I;
                zOnMenuItemSelected = bfaVar != null ? ((dfa) ((iy4) bfaVar).a).b.onMenuItemSelected(0, menuItem) : false;
            }
            if (zOnMenuItemSelected) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.co4
    public void x(float f, boolean z) {
        iw7 iw7Var = ((wo4) this.b).g;
        if (iw7Var != null) {
            iw7Var.x(f, z);
        }
    }

    @Override // defpackage.db1
    public void y() {
        ((ck6) this.b).getClass();
    }

    @Override // defpackage.tc
    public void z(Object obj, SystemComponent systemComponent, a91 a91Var) {
        ((AdProcessCallback) ((ve) ((rra) this.b)).b).processClicked(systemComponent, a91Var);
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onEnterFullscreen(MediaView mediaView) {
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onExitFullscreen(MediaView mediaView) {
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onFullscreenBackground(MediaView mediaView) {
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onFullscreenForeground(MediaView mediaView) {
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onPause(MediaView mediaView) {
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onPlay(MediaView mediaView) {
    }

    @Override // com.facebook.ads.MediaViewListener
    public void onVolumeChange(MediaView mediaView, float f) {
    }

    public /* synthetic */ wt9(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public wt9(rra rraVar) {
        this.a = 4;
        rraVar.getClass();
        this.b = rraVar;
    }

    public wt9(SharedPreferences sharedPreferences) {
        this.a = 26;
        sharedPreferences.getClass();
        this.b = sharedPreferences;
    }

    public wt9(int i2) {
        this.a = i2;
        switch (i2) {
            case 28:
                this.b = new ArrayList();
                break;
            default:
                this.b = new ConcurrentHashMap(16);
                break;
        }
    }

    public wt9(ck6 ck6Var) {
        this.a = 20;
        this.b = new u72(1);
    }

    public wt9(Handler handler) {
        this.a = 22;
        this.b = new s00(handler, 2);
    }

    public /* synthetic */ wt9(int i2, boolean z) {
        this.a = i2;
    }

    public wt9(Context context, ue5 ue5Var) {
        this.a = 25;
        this.b = new GestureDetector(context, ue5Var, null);
    }
}
