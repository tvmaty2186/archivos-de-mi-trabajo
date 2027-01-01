package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.ColorSpace;
import android.graphics.Typeface;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.q;
import com.airbnb.lottie.LottieAnimationView;
import com.cicada.player.utils.webVtt.VttSubtitleView;
import com.facebook.ads.internal.api.AdComponentViewParentApi;
import com.facebook.imagepipeline.decoder.DecodeException;
import com.google.android.gms.ads.mediation.InitializationCompleteCallback;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.internal.b;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.RefreshScene;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverCategoryFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingBookFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFilterRankingFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverFirstChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.d;
import com.newleaf.app.android.victor.player.realPlayer.c;
import com.newleaf.app.android.victor.view.TryCrashStaggeredGridLayoutManager;
import io.bidmachine.media3.exoplayer.drm.DrmSession$DrmSessionException;
import io.bidmachine.util.SystemComponent;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ab6 implements AdComponentViewParentApi, pw, zp4, xp4, a96, rz0, qb9, gs4, zga, oq4, tg6, ch3, hf, le2 {
    public static final ab6 c = new ab6(new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f}, 1);
    public static final ab6 d = new ab6(2, false);
    public final /* synthetic */ int a;
    public Object b;

    public ab6(int i2) {
        this.a = i2;
        switch (i2) {
            case 29:
                this.b = new gl7(10);
                break;
            default:
                this.b = a.b(new ba1(22));
                break;
        }
    }

    @Override // defpackage.tc
    public void A(Object obj, ps0 ps0Var) {
        c44 c44Var = (c44) this.b;
        if (c44Var.a.f.get()) {
            return;
        }
        fra.a(new af(2, c44Var, ps0Var));
    }

    public HashMap B() {
        return (HashMap) ((Lazy) this.b).getValue();
    }

    public UUID C() {
        return hw0.a;
    }

    public int D() {
        return 1;
    }

    @Override // defpackage.xp4
    public void E(int i2, String str, String str2) {
        str2.getClass();
        je0 je0Var = (je0) this.b;
        VttSubtitleView vttSubtitleView = je0Var.f;
        if (vttSubtitleView != null) {
            vttSubtitleView.setVttHeader(str);
        }
        c cVar = je0Var.g;
        if (cVar != null) {
            cVar.a(str2);
        }
    }

    @Override // defpackage.tc
    public void F(Object obj) {
        c44 c44Var = (c44) this.b;
        c44Var.b.e();
        f2c f2cVar = c44Var.a;
        int i2 = 0;
        if (f2cVar.d(false)) {
            fra.a(new y34(c44Var));
        }
        boolean zCompareAndSet = f2cVar.l.compareAndSet(false, true);
        if (zCompareAndSet) {
            f2cVar.a(io.bidmachine.rendering.internal.state.a.EnumC0481a.Finished);
        }
        if (zCompareAndSet) {
            fra.a(new a44(c44Var, i2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:37:0x007e  */
    public String G(ox3 ox3Var) {
        String strV;
        String string;
        String strB;
        String strB2;
        Resources resources = (Resources) this.b;
        String str = ox3Var.l;
        int i2 = ox3Var.f3847h;
        int i3 = ox3Var.y;
        int i4 = ox3Var.r;
        int i5 = ox3Var.q;
        String str2 = ox3Var.f3848i;
        int iF = qk6.f(str);
        if (iF == -1) {
            int i6 = 0;
            if (str2 == null) {
                strB = null;
                break;
            }
            String[] strArrSplit = TextUtils.isEmpty(str2) ? new String[0] : str2.trim().split("(\\s*,\\s*)", -1);
            int length = strArrSplit.length;
            int i7 = 0;
            while (true) {
                if (i7 < length) {
                    strB = qk6.b(strArrSplit[i7]);
                    if (strB != null && qk6.i(strB)) {
                        break;
                    }
                    i7++;
                } else {
                    strB = null;
                    break;
                }
            }
            if (strB == null) {
                if (str2 == null) {
                    strB2 = null;
                    break;
                }
                String[] strArrSplit2 = TextUtils.isEmpty(str2) ? new String[0] : str2.trim().split("(\\s*,\\s*)", -1);
                int length2 = strArrSplit2.length;
                while (true) {
                    if (i6 < length2) {
                        strB2 = qk6.b(strArrSplit2[i6]);
                        if (strB2 != null && qk6.g(strB2)) {
                            break;
                        }
                        i6++;
                    } else {
                        strB2 = null;
                        break;
                    }
                }
                if (strB2 != null) {
                    iF = 1;
                } else if (i5 != -1 || i4 != -1) {
                    iF = 2;
                } else if (i3 == -1 && ox3Var.z == -1) {
                    iF = -1;
                } else {
                    iF = 1;
                }
            } else {
                iF = 2;
            }
        }
        if (iF == 2) {
            strV = M(w(ox3Var), (i5 == -1 || i4 == -1) ? "" : resources.getString(R.string.exo_track_resolution, Integer.valueOf(i5), Integer.valueOf(i4)), i2 != -1 ? resources.getString(R.string.exo_track_bitrate, Float.valueOf(i2 / 1000000.0f)) : "");
        } else if (iF == 1) {
            String strV2 = v(ox3Var);
            if (i3 == -1 || i3 < 1) {
                string = "";
            } else if (i3 == 1) {
                string = resources.getString(R.string.exo_track_mono);
            } else if (i3 == 2) {
                string = resources.getString(R.string.exo_track_stereo);
            } else if (i3 == 6 || i3 == 7) {
                string = resources.getString(R.string.exo_track_surround_5_point_1);
            } else {
                string = i3 != 8 ? resources.getString(R.string.exo_track_surround) : resources.getString(R.string.exo_track_surround_7_point_1);
            }
            strV = M(strV2, string, i2 != -1 ? resources.getString(R.string.exo_track_bitrate, Float.valueOf(i2 / 1000000.0f)) : "");
        } else {
            strV = v(ox3Var);
        }
        return strV.length() == 0 ? resources.getString(R.string.exo_track_unknown) : strV;
    }

    @Override // defpackage.tc
    public void H(Object obj, m5 m5Var, eb3 eb3Var) {
        m5Var.getClass();
        c44 c44Var = (c44) this.b;
        if (c44Var.a.f.get()) {
            return;
        }
        fra.a(new be(c44Var, 26, m5Var, eb3Var));
    }

    public void I(float f, float f2, float f3, float f4) {
        pz pzVar = (pz) this.b;
        d01 d01VarY = pzVar.Y();
        long jB = bxb.b(mm9.d(pzVar.a0()) - (f3 + f), mm9.b(pzVar.a0()) - (f4 + f2));
        if (mm9.d(jB) < 0.0f || mm9.b(jB) < 0.0f) {
            zg0.p("Width and height must be greater than or equal to zero");
        } else {
            pzVar.o0(jB);
            d01VarY.c(f, f2);
        }
    }

    @Override // defpackage.tc
    public void J(Object obj, eb3 eb3Var) {
        eb3Var.getClass();
        c44 c44Var = (c44) this.b;
        if (c44Var.a.c(false)) {
            fra.a(new z34(c44Var, eb3Var, 1));
        }
    }

    @Override // defpackage.tg6
    public void K(Object obj) {
        ((t57) this.b).getClass();
    }

    @Override // defpackage.oq4
    public ConstraintLayout L() {
        switch (this.a) {
            case 20:
                DiscoverFirstChannelFragment discoverFirstChannelFragmentW = ((DiscoverCategoryFragment) this.b).w();
                if (discoverFirstChannelFragmentW != null) {
                    return discoverFirstChannelFragmentW.M();
                }
                return null;
            default:
                DiscoverFirstChannelFragment discoverFirstChannelFragmentW2 = ((DiscoverFilterRankingFragment) this.b).w();
                if (discoverFirstChannelFragmentW2 != null) {
                    return discoverFirstChannelFragmentW2.M();
                }
                return null;
        }
    }

    public String M(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (str.length() > 0) {
                string = TextUtils.isEmpty(string) ? str : ((Resources) this.b).getString(R.string.exo_item_list, string, str);
            }
        }
        return string;
    }

    public void N() {
        long j;
        j02 j02Var = (j02) this.b;
        synchronized (bh7.g) {
            try {
                j = bh7.f351h ? bh7.f352i : C.TIME_UNSET;
            } catch (Throwable th) {
                throw th;
            }
        }
        j02Var.L = j;
        j02Var.x(true);
    }

    public void P(float f, float f2) {
        ((pz) this.b).Y().c(f, f2);
    }

    @Override // defpackage.pw
    public void a() {
        ((InitializationCompleteCallback) this.b).onInitializationSucceeded();
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        super/*android.view.ViewGroup*/.addView(view, i2, layoutParams);
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
    public void bringChildToFront(View view) {
        super/*android.view.ViewGroup*/.bringChildToFront(view);
    }

    @Override // defpackage.oq4
    public View c() {
        switch (this.a) {
            case 20:
                DiscoverFirstChannelFragment discoverFirstChannelFragmentW = ((DiscoverCategoryFragment) this.b).w();
                if (discoverFirstChannelFragmentW != null) {
                    return discoverFirstChannelFragmentW.P();
                }
                return null;
            default:
                DiscoverFirstChannelFragment discoverFirstChannelFragmentW2 = ((DiscoverFilterRankingFragment) this.b).w();
                if (discoverFirstChannelFragmentW2 != null) {
                    return discoverFirstChannelFragmentW2.P();
                }
                return null;
        }
    }

    @Override // defpackage.qb9
    public boolean continueLoading(long j) {
        boolean zContinueLoading;
        boolean z = false;
        do {
            long nextLoadPositionUs = getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                return z;
            }
            zContinueLoading = false;
            for (qb9 qb9Var : (qb9[]) this.b) {
                long nextLoadPositionUs2 = qb9Var.getNextLoadPositionUs();
                boolean z2 = nextLoadPositionUs2 != Long.MIN_VALUE && nextLoadPositionUs2 <= j;
                if (nextLoadPositionUs2 == nextLoadPositionUs || z2) {
                    zContinueLoading |= qb9Var.continueLoading(j);
                }
            }
            z |= zContinueLoading;
        } while (zContinueLoading);
        return z;
    }

    @Override // defpackage.oq4
    public void e() {
        switch (this.a) {
            case 20:
                DiscoverCategoryFragment discoverCategoryFragment = (DiscoverCategoryFragment) this.b;
                if (!((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) discoverCategoryFragment.l()).G) {
                    RefreshScene refreshScene = discoverCategoryFragment.f2020i ? RefreshScene.CLICK_TAB : RefreshScene.DROP_DOWN;
                    discoverCategoryFragment.f2020i = false;
                    DiscoverCategoryFragment.L(discoverCategoryFragment, refreshScene, 2);
                } else {
                    ((vz3) discoverCategoryFragment.k()).s.b();
                }
                break;
            default:
                DiscoverFilterRankingFragment discoverFilterRankingFragment = (DiscoverFilterRankingFragment) this.b;
                if (!((d) discoverFilterRankingFragment.l()).l) {
                    RefreshScene refreshScene2 = discoverFilterRankingFragment.f2020i ? RefreshScene.CLICK_TAB : RefreshScene.DROP_DOWN;
                    discoverFilterRankingFragment.f2020i = false;
                    d.m((d) discoverFilterRankingFragment.l(), refreshScene2, 2);
                } else {
                    ((kz3) discoverFilterRankingFragment.k()).t.b();
                }
                break;
        }
    }

    @Override // defpackage.oq4
    public boolean f() {
        TryCrashStaggeredGridLayoutManager tryCrashStaggeredGridLayoutManager;
        View viewFindViewByPosition;
        DiscoverFilterRankingBookFragment discoverFilterRankingBookFragmentH;
        switch (this.a) {
            case 20:
                DiscoverCategoryFragment discoverCategoryFragment = (DiscoverCategoryFragment) this.b;
                return (((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) discoverCategoryFragment.l()).f2035i.size() == 0 || !((tryCrashStaggeredGridLayoutManager = discoverCategoryFragment.j) == null || (viewFindViewByPosition = tryCrashStaggeredGridLayoutManager.findViewByPosition(0)) == null || viewFindViewByPosition.getTop() != 0)) && !((com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.a) discoverCategoryFragment.l()).G;
            default:
                DiscoverFilterRankingFragment discoverFilterRankingFragment = (DiscoverFilterRankingFragment) this.b;
                q adapter = ((kz3) discoverFilterRankingFragment.k()).x.getAdapter();
                return (adapter != null ? adapter.getItemCount() : 0) > 0 && (discoverFilterRankingBookFragmentH = discoverFilterRankingFragment.H()) != null && (((d) discoverFilterRankingBookFragmentH.l()).n.isEmpty() || !((lz3) discoverFilterRankingBookFragmentH.k()).r.canScrollVertically(-1)) && !((d) discoverFilterRankingFragment.l()).l;
        }
    }

    @Override // defpackage.oq4
    public LottieAnimationView g() {
        switch (this.a) {
            case 20:
                DiscoverFirstChannelFragment discoverFirstChannelFragmentW = ((DiscoverCategoryFragment) this.b).w();
                if (discoverFirstChannelFragmentW != null) {
                    return discoverFirstChannelFragmentW.D();
                }
                return null;
            default:
                DiscoverFirstChannelFragment discoverFirstChannelFragmentW2 = ((DiscoverFilterRankingFragment) this.b).w();
                if (discoverFirstChannelFragmentW2 != null) {
                    return discoverFirstChannelFragmentW2.D();
                }
                return null;
        }
    }

    @Override // defpackage.qb9
    public long getBufferedPositionUs() {
        long jMin = Long.MAX_VALUE;
        for (qb9 qb9Var : (qb9[]) this.b) {
            long bufferedPositionUs = qb9Var.getBufferedPositionUs();
            if (bufferedPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, bufferedPositionUs);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // defpackage.ch3
    public int getHeight() {
        return ((ExtendedFloatingActionButton) this.b).getMeasuredHeight();
    }

    @Override // defpackage.ch3
    public ViewGroup.LayoutParams getLayoutParams() {
        return new ViewGroup.LayoutParams(-2, -2);
    }

    @Override // defpackage.qb9
    public long getNextLoadPositionUs() {
        long jMin = Long.MAX_VALUE;
        for (qb9 qb9Var : (qb9[]) this.b) {
            long nextLoadPositionUs = qb9Var.getNextLoadPositionUs();
            if (nextLoadPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, nextLoadPositionUs);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // defpackage.ch3
    public int getPaddingEnd() {
        return ((ExtendedFloatingActionButton) this.b).A;
    }

    @Override // defpackage.ch3
    public int getPaddingStart() {
        return ((ExtendedFloatingActionButton) this.b).z;
    }

    @Override // defpackage.ch3
    public int getWidth() {
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.b;
        return (extendedFloatingActionButton.getMeasuredWidth() - (extendedFloatingActionButton.getCollapsedPadding() * 2)) + extendedFloatingActionButton.z + extendedFloatingActionButton.A;
    }

    @Override // defpackage.tc
    public void h(Object obj, eb3 eb3Var) {
        eb3Var.getClass();
        fra.a(new z34((c44) this.b, eb3Var, 0));
    }

    @Override // defpackage.tc
    public void i(Object obj) {
        c44 c44Var = (c44) this.b;
        if (c44Var.a.h()) {
            fra.a(new y34(c44Var));
        }
    }

    @Override // defpackage.qb9
    public boolean isLoading() {
        for (qb9 qb9Var : (qb9[]) this.b) {
            if (qb9Var.isLoading()) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.tc
    public void k(Object obj) {
        c44 c44Var = (c44) this.b;
        if (c44Var.a.d(false)) {
            fra.a(new y34(c44Var));
        }
    }

    @Override // defpackage.tc
    public void l(Object obj) {
        c44 c44Var = (c44) this.b;
        if (c44Var.a.d(true)) {
            fra.a(new y34(c44Var));
        }
    }

    @Override // defpackage.tg6
    public void m(Object obj) {
        ((t57) this.b).getClass();
    }

    @Override // defpackage.xp4
    public void n(long j) {
        VttSubtitleView vttSubtitleView = ((je0) this.b).f;
        if (vttSubtitleView != null) {
            vttSubtitleView.dismiss(j);
        }
    }

    @Override // defpackage.rz0
    public void o(Typeface typeface) {
        b bVar = (b) this.b;
        if (bVar.o(typeface)) {
            bVar.i(false);
        }
    }

    @Override // defpackage.tc
    public void onAdExpired(Object obj) {
        c44 c44Var = (c44) this.b;
        f2c f2cVar = c44Var.a;
        boolean zCompareAndSet = f2cVar.n.compareAndSet(false, true);
        if (zCompareAndSet) {
            f2cVar.a(io.bidmachine.rendering.internal.state.a.EnumC0481a.Expired);
        }
        if (zCompareAndSet) {
            fra.a(new a44(c44Var, 2));
        }
    }

    @Override // defpackage.tc
    public void onAdLoaded(Object obj) {
        c44 c44Var = (c44) this.b;
        int i2 = 1;
        if (c44Var.a.c(true)) {
            fra.a(new a44(c44Var, i2));
        }
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
    public void onAttachedToWindow() {
        super/*android.view.View*/.onAttachedToWindow();
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
    public void onDetachedFromWindow() {
        super/*android.view.View*/.onDetachedFromWindow();
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
    public void onMeasure(int i2, int i3) {
        super/*android.widget.FrameLayout*/.onMeasure(i2, i3);
    }

    @Override // defpackage.zp4
    public void onRenderingStart() {
        hd0 hd0Var = (hd0) this.b;
        dz7 dz7Var = ((k5b) hd0Var).l;
        dz7Var.C.f();
        dz7Var.w.setVisibility(8);
        hd0Var.e();
    }

    @Override // defpackage.xp4
    public void onSubtitleShow(int i2, long j, String str) {
        VttSubtitleView vttSubtitleView = ((je0) this.b).f;
        if (vttSubtitleView != null) {
            vttSubtitleView.show(Long.valueOf(j), str);
        }
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
    public void onVisibilityChanged(View view, int i2) {
        super/*android.view.View*/.onVisibilityChanged(view, i2);
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public void onWindowFocusChanged(boolean z) {
        super/*android.view.View*/.onWindowFocusChanged(z);
    }

    @Override // defpackage.gs4
    public za1 p(o83 o83Var, int i2, qv4 qv4Var, es4 es4Var) {
        ColorSpace colorSpace;
        o83Var.s();
        com.facebook.imageformat.c cVar = o83Var.b;
        mna mnaVar = (mna) this.b;
        Boolean bool = Boolean.FALSE;
        if (bool.booleanValue()) {
            es4Var.getClass();
            o83Var.s();
            colorSpace = o83Var.j;
        } else {
            es4Var.getClass();
            colorSpace = null;
        }
        if (cVar == com.facebook.imageformat.b.a) {
            u62 u62VarB = ((cs7) mnaVar.b).b(o83Var, es4Var.a, i2, colorSpace);
            try {
                u62VarB.getClass();
                o83Var.s();
                int i3 = o83Var.c;
                o83Var.s();
                int i4 = o83Var.d;
                int i5 = v62.f4357i;
                v62 v62Var = new v62(u62VarB, qv4Var, i3, i4);
                if (cd0.c.contains("is_rounded")) {
                    v62Var.a.put("is_rounded", bool);
                }
                u62VarB.close();
                return v62Var;
            } catch (Throwable th) {
                u62.p(u62VarB);
                throw th;
            }
        }
        if (cVar == com.facebook.imageformat.b.c) {
            o83Var.s();
            if (o83Var.e != -1) {
                o83Var.s();
                if (o83Var.f != -1) {
                    es4Var.getClass();
                    return mnaVar.o(o83Var, es4Var);
                }
            }
            throw new DecodeException("image width or height is incorrect", o83Var);
        }
        if (cVar == com.facebook.imageformat.b.j) {
            es4Var.getClass();
            return mnaVar.o(o83Var, es4Var);
        }
        if (cVar != com.facebook.imageformat.b.m) {
            if (cVar != com.facebook.imageformat.c.c) {
                return mnaVar.o(o83Var, es4Var);
            }
            throw new DecodeException("unknown image format", o83Var);
        }
        gs4 gs4Var = (gs4) mnaVar.c;
        if (gs4Var != null) {
            return gs4Var.p(o83Var, i2, qv4Var, es4Var);
        }
        return null;
    }

    @Override // defpackage.oq4
    public FrameLayout q() {
        switch (this.a) {
            case 20:
                DiscoverSecondChannelFragment discoverSecondChannelFragmentZ = ((DiscoverCategoryFragment) this.b).z();
                if (discoverSecondChannelFragmentZ != null) {
                    return discoverSecondChannelFragmentZ.H();
                }
                return null;
            default:
                DiscoverSecondChannelFragment discoverSecondChannelFragmentZ2 = ((DiscoverFilterRankingFragment) this.b).z();
                if (discoverSecondChannelFragmentZ2 != null) {
                    return discoverSecondChannelFragmentZ2.H();
                }
                return null;
        }
    }

    @Override // defpackage.qb9
    public void reevaluateBuffer(long j) {
        for (qb9 qb9Var : (qb9[]) this.b) {
            qb9Var.reevaluateBuffer(j);
        }
    }

    @Override // defpackage.tg6
    public void s(Object obj) {
        ((t57) this.b).getClass();
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super/*android.view.View*/.setLayoutParams(layoutParams);
    }

    @Override // com.facebook.ads.internal.api.AdComponentViewParentApi
    public void setMeasuredDimension(int i2, int i3) {
        super/*android.view.View*/.setMeasuredDimension(i2, i3);
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return "Bradford";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.tc
    public void u(Object obj, h78 h78Var) {
        fra.a(new af(3, (c44) this.b, h78Var));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x003f  */
    public String v(ox3 ox3Var) {
        String displayName;
        String str = ox3Var.c;
        String str2 = ox3Var.b;
        if (TextUtils.isEmpty(str) || C.LANGUAGE_UNDETERMINED.equals(str)) {
            displayName = "";
        } else {
            int i2 = iya.a;
            Locale localeForLanguageTag = i2 >= 21 ? Locale.forLanguageTag(str) : new Locale(str);
            Locale locale = i2 >= 24 ? Locale.getDefault(Locale.Category.DISPLAY) : Locale.getDefault();
            displayName = localeForLanguageTag.getDisplayName(locale);
            if (TextUtils.isEmpty(displayName)) {
                displayName = "";
            } else {
                try {
                    int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
                    displayName = displayName.substring(0, iOffsetByCodePoints).toUpperCase(locale) + displayName.substring(iOffsetByCodePoints);
                } catch (IndexOutOfBoundsException unused) {
                }
            }
        }
        String strM = M(displayName, w(ox3Var));
        if (!TextUtils.isEmpty(strM)) {
            return strM;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        return str2;
    }

    public String w(ox3 ox3Var) {
        Resources resources = (Resources) this.b;
        int i2 = ox3Var.e;
        int i3 = ox3Var.e;
        String string = (i2 & 2) != 0 ? resources.getString(R.string.exo_track_role_alternate) : "";
        if ((i3 & 4) != 0) {
            string = M(string, resources.getString(R.string.exo_track_role_supplementary));
        }
        if ((i3 & 8) != 0) {
            string = M(string, resources.getString(R.string.exo_track_role_commentary));
        }
        return (i3 & 1088) != 0 ? M(string, resources.getString(R.string.exo_track_role_closed_captions)) : string;
    }

    public h34 x() {
        return null;
    }

    public DrmSession$DrmSessionException y() {
        return (DrmSession$DrmSessionException) this.b;
    }

    @Override // defpackage.tc
    public void z(Object obj, final SystemComponent systemComponent, final a91 a91Var) {
        final c44 c44Var = (c44) this.b;
        f2c f2cVar = c44Var.a;
        if (f2cVar.k.compareAndSet(false, true)) {
            f2cVar.a(io.bidmachine.rendering.internal.state.a.EnumC0481a.Clicked);
        }
        fra.a(new u6c() { // from class: b44
            @Override // defpackage.h49
            public final void p() {
                c44 c44Var2 = c44Var;
                pz pzVar = c44Var2.c;
                if (pzVar != null) {
                    pzVar.z(c44Var2, systemComponent, a91Var);
                }
            }
        });
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public void addView(View view) {
        super/*android.view.ViewGroup*/.addView(view);
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public void addView(View view, int i2) {
        super/*android.view.ViewGroup*/.addView(view, i2);
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        super/*android.view.ViewGroup*/.addView(view, layoutParams);
    }

    @Override // com.facebook.ads.internal.api.AdComponentView
    public void addView(View view, int i2, int i3) {
        super/*android.view.ViewGroup*/.addView(view, i2, i3);
    }

    public void O(u13 u13Var) {
    }

    public void t(u13 u13Var) {
    }

    public /* synthetic */ ab6(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    public /* synthetic */ ab6(int i2, boolean z) {
        this.a = i2;
    }

    public ab6(m94 m94Var) {
        this.a = 27;
        this.b = Collections.unmodifiableMap(new HashMap(m94Var.a));
    }

    public ab6(Resources resources) {
        this.a = 19;
        resources.getClass();
        this.b = resources;
    }

    public ab6(Context context, ComponentName componentName, p52 p52Var) {
        this.a = 0;
        if (Build.VERSION.SDK_INT >= 26) {
            this.b = new xa6(context, componentName, p52Var);
        } else {
            this.b = new wa6(context, componentName, p52Var);
        }
    }
}
