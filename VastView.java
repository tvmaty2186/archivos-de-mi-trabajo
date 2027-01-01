package io.bidmachine.iab.vast.activity;

import android.content.Context;
import android.content.res.Configuration;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.a0b;
import defpackage.a76;
import defpackage.b0b;
import defpackage.c0b;
import defpackage.cf;
import defpackage.d0b;
import defpackage.d91;
import defpackage.e0b;
import defpackage.eb0;
import defpackage.ei2;
import defpackage.f0b;
import defpackage.g00;
import defpackage.g0b;
import defpackage.gb6;
import defpackage.hm9;
import defpackage.i0b;
import defpackage.j0b;
import defpackage.jx6;
import defpackage.lp6;
import defpackage.rza;
import defpackage.sd4;
import defpackage.si;
import defpackage.si5;
import defpackage.sya;
import defpackage.tza;
import defpackage.uu5;
import defpackage.uwa;
import defpackage.uza;
import defpackage.ve;
import defpackage.vq4;
import defpackage.xq4;
import defpackage.yq4;
import defpackage.yza;
import defpackage.zq4;
import defpackage.zza;
import io.bidmachine.AdProcessCallback;
import io.bidmachine.iab.CacheControl;
import io.bidmachine.iab.measurer.MraidAdMeasurer;
import io.bidmachine.iab.measurer.VastAdMeasurer;
import io.bidmachine.iab.mraid.MraidPlacementType;
import io.bidmachine.iab.mraid.MraidView;
import io.bidmachine.iab.utils.IabElementStyle;
import io.bidmachine.iab.vast.TrackingEvent;
import io.bidmachine.iab.vast.VastPlaybackListener;
import io.bidmachine.iab.vast.VideoType;
import io.bidmachine.iab.vast.processor.VastAd;
import io.bidmachine.iab.vast.tags.AppodealExtensionTag;
import io.bidmachine.iab.vast.tags.CompanionTag;
import io.bidmachine.iab.vast.tags.MediaFileTag;
import io.bidmachine.iab.vast.tags.PostBannerTag;
import io.bidmachine.iab.vast.view.IabVideoTexture;
import io.bidmachine.iab.view.CloseableLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class VastView extends RelativeLayout {
    public static final /* synthetic */ int i0 = 0;
    public int A;
    public int B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final ArrayList N;
    public final ArrayList O;
    public final b0b P;
    public final b0b Q;
    public final c R;
    public final d S;
    public final LinkedList T;
    public int U;
    public float V;
    public final si5 W;
    public final String a;
    public final c0b a0;
    public final IabVideoTexture b;
    public final sd4 b0;
    public final FrameLayout c;
    public final e c0;
    public Surface d;
    public final a76 d0;
    public final FrameLayout e;
    public final d0b e0;
    public final CloseableLayout f;
    public final uu5 f0;
    public vq4 g;
    public final e0b g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public vq4 f3173h;
    public final f0b h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public vq4 f3174i;
    public zq4 j;
    public vq4 k;
    public vq4 l;
    public vq4 m;
    public MediaPlayer n;
    public FrameLayout o;
    public CompanionTag p;
    public CompanionTag q;
    public ImageView r;
    public io.bidmachine.iab.mraid.d s;
    public yza t;
    public C u;
    public j0b v;
    public VastPlaybackListener w;
    public VastAdMeasurer x;
    public MraidAdMeasurer y;
    public i0b z;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class A extends View.BaseSavedState {
        public static final Parcelable.Creator<A> CREATOR = new a();
        public C a;

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            super.writeToParcel(parcel, i2);
            parcel.writeParcelable(this.a, 0);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C implements Parcelable {
        public static final Parcelable.Creator<C> CREATOR = new b();
        public String a = null;
        public float b = 5.0f;
        public int c = 0;
        public int d = 0;
        public boolean e = true;
        public boolean f = false;
        public boolean g = false;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f3175h = false;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f3176i = false;
        public boolean j = false;
        public boolean k = false;
        public boolean l = false;
        public boolean m = true;
        public boolean n = false;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i2) {
            parcel.writeString(this.a);
            parcel.writeFloat(this.b);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d);
            parcel.writeByte(this.e ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.g ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f3175h ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f3176i ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.j ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.k ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.l ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.m ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
        }
    }

    public VastView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = "VastView-" + Integer.toHexString(hashCode());
        this.u = new C();
        int i3 = 0;
        this.A = 0;
        this.B = 0;
        this.E = false;
        this.F = false;
        this.G = false;
        this.H = false;
        this.I = false;
        this.J = false;
        this.K = false;
        int i4 = 1;
        this.L = true;
        this.M = false;
        this.N = new ArrayList();
        this.O = new ArrayList();
        this.P = new b0b(this, i3);
        this.Q = new b0b(this, i4);
        this.R = new c(this);
        this.S = new d(this);
        this.T = new LinkedList();
        this.U = 0;
        this.V = 0.0f;
        this.W = new si5(this, 27);
        si siVar = new si(this, 6);
        this.a0 = new c0b(this, i3);
        this.b0 = new sd4(this, i4);
        this.c0 = new e(this);
        this.d0 = new a76(this, i4);
        this.e0 = new d0b(this);
        this.f0 = new uu5(this, 3);
        this.g0 = new e0b();
        this.h0 = new f0b(this, i3);
        setBackgroundColor(-16777216);
        setOnClickListener(new f(this));
        IabVideoTexture iabVideoTexture = new IabVideoTexture(context);
        this.b = iabVideoTexture;
        iabVideoTexture.setSurfaceTextureListener(siVar);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        frameLayout.addView(iabVideoTexture, new FrameLayout.LayoutParams(-1, -1, 17));
        addView(frameLayout, new RelativeLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        frameLayout2.setBackgroundColor(0);
        addView(frameLayout2, new ViewGroup.LayoutParams(-1, -1));
        CloseableLayout closeableLayout = new CloseableLayout(getContext());
        this.f = closeableLayout;
        closeableLayout.setBackgroundColor(0);
        addView(closeableLayout, new ViewGroup.LayoutParams(-1, -1));
    }

    public static void a(VastView vastView) {
        vastView.setMute(!vastView.u.f);
    }

    public static IabElementStyle b(AppodealExtensionTag appodealExtensionTag, IabElementStyle iabElementStyle) {
        if (appodealExtensionTag == null) {
            return null;
        }
        if (iabElementStyle == null) {
            IabElementStyle iabElementStyle2 = new IabElementStyle();
            iabElementStyle2.setStrokeColor(appodealExtensionTag.getAssetsColor());
            iabElementStyle2.setFillColor(appodealExtensionTag.getAssetsBackgroundColor());
            return iabElementStyle2;
        }
        if (!iabElementStyle.hasStrokeColor()) {
            iabElementStyle.setStrokeColor(appodealExtensionTag.getAssetsColor());
        }
        if (!iabElementStyle.hasFillColor()) {
            iabElementStyle.setFillColor(appodealExtensionTag.getAssetsBackgroundColor());
        }
        return iabElementStyle;
    }

    public static void f(VastView vastView, CompanionTag companionTag, String str) {
        yza yzaVar = vastView.t;
        ArrayList arrayList = null;
        VastAd vastAd = yzaVar != null ? yzaVar.d : null;
        ArrayList<String> wrapperCompanionClickTrackingUrlList = vastAd != null ? vastAd.getWrapperCompanionClickTrackingUrlList() : null;
        List<String> companionClickTrackingList = companionTag != null ? companionTag.getCompanionClickTrackingList() : null;
        if (wrapperCompanionClickTrackingUrlList != null || companionClickTrackingList != null) {
            arrayList = new ArrayList();
            if (companionClickTrackingList != null) {
                arrayList.addAll(companionClickTrackingList);
            }
            if (wrapperCompanionClickTrackingUrlList != null) {
                arrayList.addAll(wrapperCompanionClickTrackingUrlList);
            }
        }
        vastView.k(arrayList, str);
    }

    private int getAvailableHeight() {
        return (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private int getAvailableWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setCloseControlsVisible(boolean z) {
        boolean z2;
        boolean z3;
        if (z) {
            z2 = true;
            if (D() || this.I) {
                z3 = false;
            } else {
                z3 = true;
                z2 = false;
            }
        } else {
            z3 = false;
            z2 = false;
        }
        vq4 vq4Var = this.g;
        if (vq4Var != null) {
            vq4Var.g(z2 ? 0 : 8);
        }
        vq4 vq4Var2 = this.f3173h;
        if (vq4Var2 != null) {
            vq4Var2.g(z3 ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setLoadingViewVisibility(boolean z) {
        vq4 vq4Var = this.k;
        if (vq4Var == null) {
            return;
        }
        if (!z) {
            vq4Var.g(8);
            return;
        }
        vq4Var.g(0);
        View view = this.k.b;
        if (view != null) {
            view.bringToFront();
        }
    }

    private void setMute(boolean z) {
        this.u.f = z;
        L();
        p(this.u.f ? TrackingEvent.mute : TrackingEvent.unmute);
    }

    private void setPlaceholderViewVisible(boolean z) {
        yza yzaVar = this.t;
        this.f.g(yzaVar != null ? yzaVar.f4674h : 3.0f, z);
    }

    public static void w(VastView vastView) {
        uza.a(vastView.a, "handleComplete", new Object[0]);
        C c = vastView.u;
        c.f3176i = true;
        if (!vastView.K && !c.f3175h) {
            c.f3175h = true;
            VastPlaybackListener vastPlaybackListener = vastView.w;
            if (vastPlaybackListener != null) {
                vastPlaybackListener.onVideoCompleted();
            }
            j0b j0bVar = vastView.v;
            if (j0bVar != null) {
                ((gb6) j0bVar).T(vastView.t);
            }
            yza yzaVar = vastView.t;
            if (yzaVar != null && yzaVar.q && !vastView.u.l) {
                vastView.z();
            }
            vastView.p(TrackingEvent.complete);
        }
        if (vastView.u.f3175h) {
            vastView.E();
        }
    }

    public final boolean A() {
        yza yzaVar = this.t;
        if (yzaVar == null) {
            return false;
        }
        float f = yzaVar.j;
        if (f == 0.0f && this.u.f3175h) {
            return true;
        }
        return f > 0.0f && this.u.j;
    }

    public final boolean B() {
        yza yzaVar = this.t;
        return (yzaVar == null || yzaVar.d == null) ? false : true;
    }

    public final boolean C() {
        return this.n != null && this.J;
    }

    public final boolean D() {
        C c = this.u;
        return c.f3176i || c.b == 0.0f;
    }

    public final void E() {
        uza.a(this.a, "finishVideoPlaying", new Object[0]);
        J();
        yza yzaVar = this.t;
        if (yzaVar == null || !(yzaVar.d.getAppodealExtension() == null || this.t.d.getAppodealExtension().getPostBannerTag().isVisible())) {
            u();
            return;
        }
        if (D()) {
            p(TrackingEvent.close);
        }
        setLoadingViewVisibility(false);
        FrameLayout frameLayout = this.o;
        if (frameLayout != null) {
            sya.h(frameLayout);
            this.o = null;
        }
        n(false);
    }

    public final void F() {
        ImageView imageView = this.r;
        if (imageView == null) {
            io.bidmachine.iab.mraid.d dVar = this.s;
            if (dVar != null) {
                dVar.d();
                this.s = null;
                this.q = null;
            }
        } else if (imageView != null) {
            i0b i0bVar = this.z;
            if (i0bVar != null) {
                i0bVar.e = true;
                this.z = null;
            }
            removeView(imageView);
            this.r = null;
        }
        this.I = false;
    }

    public final void G() {
        if (!C() || this.u.g) {
            return;
        }
        int i2 = 0;
        uza.a(this.a, "pausePlayback", new Object[0]);
        C c = this.u;
        c.g = true;
        c.d = this.n.getCurrentPosition();
        this.n.pause();
        removeCallbacks(this.Q);
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ((xq4) obj).e();
        }
        p(TrackingEvent.pause);
        VastPlaybackListener vastPlaybackListener = this.w;
        if (vastPlaybackListener != null) {
            vastPlaybackListener.onVideoPaused();
        }
    }

    public final void H() {
        C c = this.u;
        if (!c.m) {
            if (C()) {
                this.n.start();
                this.n.pause();
                setLoadingViewVisibility(false);
                return;
            } else {
                if (this.u.j) {
                    return;
                }
                I("resumePlayback (canAutoResume: false)");
                return;
            }
        }
        if (c.g && this.E) {
            uza.a(this.a, "resumePlayback", new Object[0]);
            this.u.g = false;
            if (!C()) {
                if (this.u.j) {
                    return;
                }
                I("resumePlayback");
                return;
            }
            this.n.start();
            if (B()) {
                K();
            }
            this.T.clear();
            this.U = 0;
            this.V = 0.0f;
            b0b b0bVar = this.Q;
            removeCallbacks(b0bVar);
            b0bVar.run();
            setLoadingViewVisibility(false);
            p(TrackingEvent.resume);
            VastPlaybackListener vastPlaybackListener = this.w;
            if (vastPlaybackListener != null) {
                vastPlaybackListener.onVideoResumed();
            }
        }
    }

    public final void I(String str) {
        uza.a(this.a, "startPlayback: %s", str);
        if (B()) {
            setPlaceholderViewVisible(false);
            if (this.u.j) {
                n(false);
                return;
            }
            if (!this.E) {
                this.F = true;
                return;
            }
            if (this.G) {
                J();
                F();
                q();
                try {
                    if (B() && !this.u.j) {
                        if (this.n == null) {
                            MediaPlayer mediaPlayer = new MediaPlayer();
                            this.n = mediaPlayer;
                            mediaPlayer.setLooping(false);
                            this.n.setAudioStreamType(3);
                            this.n.setOnCompletionListener(this.a0);
                            this.n.setOnErrorListener(this.b0);
                            this.n.setOnPreparedListener(this.c0);
                            this.n.setOnVideoSizeChangedListener(this.d0);
                        }
                        this.n.setSurface(this.d);
                        yza yzaVar = this.t;
                        Uri uri = yzaVar != null && yzaVar.f() ? this.t.c : null;
                        if (uri == null) {
                            setLoadingViewVisibility(true);
                            this.n.setDataSource(this.t.d.getPickedMediaFileTag().getText());
                        } else {
                            setLoadingViewVisibility(false);
                            this.n.setDataSource(getContext(), uri);
                        }
                        this.n.prepareAsync();
                    }
                } catch (Exception e) {
                    uza.c(this.a, e);
                    o(yq4.b("Exception during preparing MediaPlayer", e));
                }
                d0b d0bVar = this.e0;
                WeakHashMap weakHashMap = tza.a;
                tza.a(getContext());
                WeakHashMap weakHashMap2 = tza.a;
                synchronized (weakHashMap2) {
                    weakHashMap2.put(this, d0bVar);
                }
            } else {
                this.H = true;
            }
            if (this.c.getVisibility() != 0) {
                this.c.setVisibility(0);
            }
        }
    }

    public final void J() {
        this.u.g = false;
        if (this.n != null) {
            uza.a(this.a, "stopPlayback", new Object[0]);
            try {
                if (this.n.isPlaying()) {
                    this.n.stop();
                }
                this.n.setSurface(null);
                this.n.release();
            } catch (Exception e) {
                uza.c(this.a, e);
            }
            this.n = null;
            this.J = false;
            this.K = false;
            removeCallbacks(this.Q);
            if (tza.d) {
                WeakHashMap weakHashMap = tza.a;
                synchronized (weakHashMap) {
                    weakHashMap.remove(this);
                }
            }
        }
    }

    public final void K() {
        IabElementStyle iabElementStyle;
        Float hideAfter;
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            xq4 xq4Var = (xq4) obj;
            if (xq4Var.b != null && xq4Var.c != null) {
                xq4Var.e();
                if (!xq4Var.d && xq4Var.b != null && (iabElementStyle = xq4Var.c) != null && (hideAfter = iabElementStyle.getHideAfter()) != null && hideAfter.floatValue() != 0.0f) {
                    xq4Var.d = true;
                    xq4Var.b.postDelayed(xq4Var.e, (long) (hideAfter.floatValue() * 1000.0f));
                }
            }
        }
    }

    public final void L() {
        zq4 zq4Var;
        if (!C() || (zq4Var = this.j) == null) {
            return;
        }
        zq4Var.g = this.u.f;
        View view = zq4Var.b;
        if (view != null && view != null && zq4Var.c != null) {
            view.getContext();
            zq4Var.a(zq4Var.b, zq4Var.c);
        }
        boolean z = this.u.f;
        MediaPlayer mediaPlayer = this.n;
        if (z) {
            mediaPlayer.setVolume(0.0f, 0.0f);
            VastPlaybackListener vastPlaybackListener = this.w;
            if (vastPlaybackListener != null) {
                vastPlaybackListener.onVideoVolumeChanged(0.0f);
                return;
            }
            return;
        }
        mediaPlayer.setVolume(1.0f, 1.0f);
        VastPlaybackListener vastPlaybackListener2 = this.w;
        if (vastPlaybackListener2 != null) {
            vastPlaybackListener2.onVideoVolumeChanged(1.0f);
        }
    }

    public final void M() {
        if (this.E) {
            tza.a(getContext());
            if (tza.e) {
                if (this.F) {
                    this.F = false;
                    I("onWindowFocusChanged");
                    return;
                } else if (this.u.j) {
                    setLoadingViewVisibility(false);
                    return;
                } else {
                    H();
                    return;
                }
            }
        }
        G();
    }

    @Override // android.view.ViewGroup
    public final void addView(View view) {
        super.addView(view);
        this.e.bringToFront();
    }

    public final void c(yza yzaVar, VastAd vastAd, CacheControl cacheControl, boolean z) {
        hm9 hm9Var = new hm9(this, z, cacheControl);
        synchronized (yzaVar) {
            yzaVar.f = hm9Var;
        }
        AppodealExtensionTag appodealExtension = vastAd.getAppodealExtension();
        CloseableLayout closeableLayout = this.f;
        closeableLayout.setCountDownStyle(b(appodealExtension, appodealExtension != null ? appodealExtension.getCountDownStyle() : null));
        if (this.u.e) {
            closeableLayout.setCloseStyle(b(appodealExtension, appodealExtension != null ? appodealExtension.getCloseStyle() : null));
            closeableLayout.setCloseClickListener(new cf(this, 13));
        }
        s(appodealExtension);
        setPlaceholderViewVisible(true);
        setLoadingViewVisibility(true);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(yza yzaVar, VastAd vastAd, boolean z) {
        int i2;
        rza rzaVar;
        AppodealExtensionTag appodealExtension = vastAd.getAppodealExtension();
        int i3 = 1;
        int i4 = 0;
        int i5 = 2;
        if (yzaVar.m) {
            VastAd vastAd2 = yzaVar.d;
            if (vastAd2 != null) {
                MediaFileTag pickedMediaFileTag = vastAd2.getPickedMediaFileTag();
                int width = pickedMediaFileTag.getWidth();
                int height = pickedMediaFileTag.getHeight();
                Handler handler = sya.a;
                if (width > height) {
                    i2 = 2;
                } else {
                    i2 = 1;
                }
            } else {
                i2 = 2;
            }
        } else {
            i2 = 0;
        }
        this.A = i2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (appodealExtension == null || !appodealExtension.getCtaStyle().isVisible().booleanValue()) {
            this.p = null;
        } else {
            this.p = appodealExtension.getCompanionTag();
        }
        if (this.p == null) {
            this.p = vastAd.getBanner(getContext());
        }
        y(appodealExtension);
        FrameLayout frameLayout = this.o;
        FrameLayout frameLayout2 = this.e;
        ArrayList arrayList = this.O;
        if (frameLayout == null && (appodealExtension == null || appodealExtension.getCtaStyle().isVisible().booleanValue())) {
            if (this.m == null) {
                vq4 vq4Var = new vq4(i5, new g0b(this, 0));
                this.m = vq4Var;
                arrayList.add(vq4Var);
            }
            this.m.b(getContext(), frameLayout2, b(appodealExtension, appodealExtension != null ? appodealExtension.getCtaStyle() : null));
        } else {
            vq4 vq4Var2 = this.m;
            if (vq4Var2 != null) {
                vq4Var2.f();
            }
        }
        if (appodealExtension == null || appodealExtension.getCloseStyle().isVisible().booleanValue()) {
            if (this.g == null) {
                vq4 vq4Var3 = new vq4(i4, new g(this));
                this.g = vq4Var3;
                arrayList.add(vq4Var3);
            }
            this.g.b(getContext(), frameLayout2, b(appodealExtension, appodealExtension != null ? appodealExtension.getCloseStyle() : null));
        } else {
            vq4 vq4Var4 = this.g;
            if (vq4Var4 != null) {
                vq4Var4.f();
            }
        }
        if (appodealExtension == null || appodealExtension.getCountDownStyle().isVisible().booleanValue()) {
            if (this.f3173h == null) {
                vq4 vq4Var5 = new vq4(i3, objArr == true ? 1 : 0);
                this.f3173h = vq4Var5;
                arrayList.add(vq4Var5);
            }
            this.f3173h.b(getContext(), frameLayout2, b(appodealExtension, appodealExtension != null ? appodealExtension.getCountDownStyle() : null));
        } else {
            vq4 vq4Var6 = this.f3173h;
            if (vq4Var6 != null) {
                vq4Var6.f();
            }
        }
        if (appodealExtension == null || appodealExtension.getMuteStyle().isVisible().booleanValue()) {
            if (this.j == null) {
                zq4 zq4Var = new zq4(new g0b(this, 1));
                zq4Var.g = false;
                this.j = zq4Var;
                arrayList.add(zq4Var);
            }
            this.j.b(getContext(), frameLayout2, b(appodealExtension, appodealExtension != null ? appodealExtension.getMuteStyle() : null));
        } else {
            zq4 zq4Var2 = this.j;
            if (zq4Var2 != null) {
                zq4Var2.f();
            }
        }
        if (appodealExtension == null || !appodealExtension.getRepeatStyle().isVisible().booleanValue()) {
            vq4 vq4Var7 = this.f3174i;
            if (vq4Var7 != null) {
                vq4Var7.f();
            }
        } else {
            if (this.f3174i == null) {
                vq4 vq4Var8 = new vq4(5, new h(this));
                this.f3174i = vq4Var8;
                arrayList.add(vq4Var8);
            }
            this.f3174i.b(getContext(), frameLayout2, b(appodealExtension, appodealExtension.getRepeatStyle()));
        }
        if (appodealExtension == null || appodealExtension.getProgressStyle().isVisible().booleanValue()) {
            if (this.l == null) {
                vq4 vq4Var9 = new vq4(4, objArr2 == true ? 1 : 0);
                this.l = vq4Var9;
                arrayList.add(vq4Var9);
            }
            this.l.b(getContext(), frameLayout2, b(appodealExtension, appodealExtension != null ? appodealExtension.getProgressStyle() : null));
            this.l.h(0.0f, 0, 0);
        } else {
            vq4 vq4Var10 = this.l;
            if (vq4Var10 != null) {
                vq4Var10.f();
            }
        }
        s(appodealExtension);
        if (appodealExtension != null && appodealExtension.isVideoClickable()) {
            arrayList.clear();
        }
        setLoadingViewVisibility(false);
        VastAdMeasurer vastAdMeasurer = this.x;
        IabVideoTexture iabVideoTexture = this.b;
        if (vastAdMeasurer != null) {
            vastAdMeasurer.registerAdContainer(this);
            this.x.registerAdView(iabVideoTexture);
        }
        j0b j0bVar = this.v;
        if (j0bVar != null) {
            int i6 = this.u.j ? this.B : this.A;
            gb6 gb6Var = (gb6) j0bVar;
            int i7 = yzaVar.r;
            if (i7 > -1) {
                i6 = i7;
            }
            VastActivity vastActivity = (VastActivity) gb6Var.a;
            ConcurrentHashMap concurrentHashMap = VastActivity.f3171i;
            vastActivity.b(i6);
        }
        if (!z) {
            C c = this.u;
            c.a = yzaVar.a;
            c.m = this.L;
            c.n = this.M;
            if (appodealExtension != null) {
                c.f = appodealExtension.isMuted();
            }
            this.u.b = yzaVar.s;
            VastAdMeasurer vastAdMeasurer2 = this.x;
            if (vastAdMeasurer2 != null) {
                vastAdMeasurer2.onAdViewReady(iabVideoTexture);
                this.x.onAdShown();
            }
            j0b j0bVar2 = this.v;
            if (j0bVar2 != null && (rzaVar = ((VastActivity) ((gb6) j0bVar2).a).e) != null) {
                ((AdProcessCallback) ((ve) rzaVar.a).b).processShown();
            }
        }
        VideoType videoType = VideoType.NonRewarded;
        setCloseControlsVisible(true);
        I("load (restoring: " + z + ")");
    }

    public final void g(List list) {
        if (B()) {
            if (list == null || list.isEmpty()) {
                uza.a(this.a, "\turl list is null", new Object[0]);
            } else if (this.t != null) {
                yza.g(list, null);
            }
        }
    }

    @Nullable
    public j0b getListener() {
        return this.v;
    }

    public final void h(Map map, TrackingEvent trackingEvent) {
        if (map != null && !map.isEmpty()) {
            g((List) map.get(trackingEvent));
        } else {
            uza.a(this.a, "Processing Event - fail: %s (tracking event map is null or empty)", trackingEvent);
        }
    }

    public final void i(boolean z) {
        if (B()) {
            if (!z) {
                CompanionTag companion = this.t.d.getCompanion(getAvailableWidth(), getAvailableHeight());
                if (this.q != companion) {
                    if (companion == null || !this.t.n) {
                        this.B = this.A;
                    } else {
                        int width = companion.getWidth();
                        int height = companion.getHeight();
                        Handler handler = sya.a;
                        this.B = width > height ? 2 : 1;
                    }
                    this.q = companion;
                    io.bidmachine.iab.mraid.d dVar = this.s;
                    if (dVar != null) {
                        dVar.d();
                        this.s = null;
                    }
                }
            }
            if (this.q == null) {
                if (this.r == null) {
                    ImageView imageView = new ImageView(getContext());
                    imageView.setAdjustViewBounds(true);
                    imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                    this.r = imageView;
                    return;
                }
                return;
            }
            if (this.s == null) {
                ImageView imageView2 = this.r;
                if (imageView2 != null) {
                    i0b i0bVar = this.z;
                    if (i0bVar != null) {
                        i0bVar.e = true;
                        this.z = null;
                    }
                    removeView(imageView2);
                    this.r = null;
                }
                String htmlForMraid = this.q.getHtmlForMraid();
                if (htmlForMraid == null) {
                    l(new yq4(3, "Companion creative is null"));
                    return;
                }
                AppodealExtensionTag appodealExtension = this.t.d.getAppodealExtension();
                PostBannerTag postBannerTag = appodealExtension != null ? appodealExtension.getPostBannerTag() : null;
                j jVar = new j(this);
                io.bidmachine.iab.mraid.d dVar2 = new io.bidmachine.iab.mraid.d();
                lp6 lp6Var = new lp6(MraidPlacementType.INTERSTITIAL);
                lp6Var.c = null;
                lp6Var.b = CacheControl.FullLoad;
                yza yzaVar = this.t;
                lp6Var.l = yzaVar.j;
                lp6Var.n = yzaVar.k;
                lp6Var.f = this.y;
                dVar2.f = jVar;
                if (postBannerTag != null) {
                    lp6Var.g = postBannerTag.getCloseStyle();
                    lp6Var.f3587h = postBannerTag.getCountDownStyle();
                    lp6Var.f3588i = postBannerTag.getLoadingStyle();
                    lp6Var.j = postBannerTag.getProgressStyle();
                    lp6Var.m = postBannerTag.getDurationSec();
                    lp6Var.d = postBannerTag.getProductLink();
                    if (postBannerTag.isForceUseNativeClose()) {
                        lp6Var.n = true;
                    }
                    lp6Var.o = postBannerTag.isR1();
                    lp6Var.p = postBannerTag.isR2();
                }
                try {
                    Context context = getContext();
                    lp6Var.e = dVar2.d;
                    MraidView mraidView = new MraidView(context, lp6Var);
                    dVar2.e = mraidView;
                    this.s = dVar2;
                    mraidView.p(htmlForMraid);
                } catch (Throwable th) {
                    l(yq4.b("Exception during companion creation", th));
                }
            }
        }
    }

    public final boolean j(yza yzaVar, Boolean bool, boolean z) {
        yza yzaVar2;
        J();
        if (!z) {
            this.u = new C();
        }
        if (bool != null) {
            this.u.e = bool.booleanValue();
        }
        this.t = yzaVar;
        String str = this.a;
        if (yzaVar == null) {
            u();
            uza.b(str, "VastRequest is null. Stop playing...", new Object[0]);
            return false;
        }
        VastAd vastAd = yzaVar.d;
        if (vastAd == null) {
            u();
            uza.b(str, "VastAd is null. Stop playing...", new Object[0]);
            return false;
        }
        CacheControl cacheControl = yzaVar.b;
        if (cacheControl == CacheControl.PartialLoad && (yzaVar == null || !yzaVar.f())) {
            c(yzaVar, vastAd, cacheControl, z);
            return true;
        }
        if (cacheControl != CacheControl.Stream || ((yzaVar2 = this.t) != null && yzaVar2.f())) {
            d(yzaVar, vastAd, z);
            return true;
        }
        c(yzaVar, vastAd, cacheControl, z);
        Context applicationContext = getContext().getApplicationContext();
        if (yzaVar.d == null) {
            yzaVar.b(yq4.a("VastAd is null during performCache"), null);
            return true;
        }
        try {
            new ei2(yzaVar, applicationContext).start();
            return true;
        } catch (Exception e) {
            uza.c("VastRequest", e);
            yzaVar.b(yq4.b("Exception during creating background thread", e), null);
            return true;
        }
    }

    public final boolean k(List list, String str) {
        uza.a(this.a, "processClickThroughEvent: %s", str);
        this.u.l = true;
        if (str == null) {
            return false;
        }
        if (this.v != null && this.t != null) {
            G();
            setLoadingViewVisibility(true);
            j0b j0bVar = this.v;
            yza yzaVar = this.t;
            i iVar = new i(this, list);
            VastActivity vastActivity = (VastActivity) ((gb6) j0bVar).a;
            rza rzaVar = vastActivity.e;
            if (rzaVar != null) {
                yzaVar.getClass();
                uwa.b(vastActivity, str, new d91(rzaVar.a, iVar));
            }
        }
        return true;
    }

    public final void l(yq4 yq4Var) {
        yza yzaVar;
        uza.b(this.a, "handleCompanionShowError - %s", yq4Var);
        yza yzaVar2 = this.t;
        if (yzaVar2 != null) {
            yzaVar2.i(a0b.k);
        }
        j0b j0bVar = this.v;
        yza yzaVar3 = this.t;
        if (j0bVar != null && yzaVar3 != null) {
            VastActivity vastActivity = (VastActivity) ((gb6) j0bVar).a;
            ConcurrentHashMap concurrentHashMap = VastActivity.f3171i;
            rza rzaVar = vastActivity.e;
            if (rzaVar != null) {
                Object obj = rzaVar.a;
                eb0 eb0VarJ = jx6.J(yq4Var);
                ve veVar = (ve) obj;
                veVar.getClass();
                ((AdProcessCallback) veVar.b).processShowFail(eb0VarJ);
            }
        }
        if (this.q != null) {
            F();
            n(true);
            return;
        }
        j0b j0bVar2 = this.v;
        if (j0bVar2 == null || (yzaVar = this.t) == null) {
            return;
        }
        A();
        VastActivity vastActivity2 = (VastActivity) ((gb6) j0bVar2).a;
        ConcurrentHashMap concurrentHashMap2 = VastActivity.f3171i;
        vastActivity2.c(yzaVar);
    }

    public final void m(j0b j0bVar, yza yzaVar, yq4 yq4Var) {
        if (j0bVar != null && yzaVar != null) {
            VastActivity vastActivity = (VastActivity) ((gb6) j0bVar).a;
            ConcurrentHashMap concurrentHashMap = VastActivity.f3171i;
            rza rzaVar = vastActivity.e;
            if (rzaVar != null) {
                Object obj = rzaVar.a;
                eb0 eb0VarJ = jx6.J(yq4Var);
                ve veVar = (ve) obj;
                veVar.getClass();
                ((AdProcessCallback) veVar.b).processShowFail(eb0VarJ);
            }
        }
        if (j0bVar == null || yzaVar == null) {
            return;
        }
        VastActivity vastActivity2 = (VastActivity) ((gb6) j0bVar).a;
        ConcurrentHashMap concurrentHashMap2 = VastActivity.f3171i;
        vastActivity2.c(yzaVar);
    }

    public final void n(boolean z) {
        VastView vastView;
        j0b j0bVar;
        if (!B() || this.I) {
            return;
        }
        this.I = true;
        this.u.j = true;
        int i2 = getResources().getConfiguration().orientation;
        int i3 = this.B;
        if (i2 != i3 && (j0bVar = this.v) != null) {
            gb6 gb6Var = (gb6) j0bVar;
            int i4 = this.t.r;
            if (i4 > -1) {
                i3 = i4;
            }
            VastActivity vastActivity = (VastActivity) gb6Var.a;
            ConcurrentHashMap concurrentHashMap = VastActivity.f3171i;
            vastActivity.b(i3);
        }
        vq4 vq4Var = this.l;
        if (vq4Var != null) {
            vq4Var.f();
        }
        zq4 zq4Var = this.j;
        if (zq4Var != null) {
            zq4Var.f();
        }
        vq4 vq4Var2 = this.f3174i;
        if (vq4Var2 != null) {
            vq4Var2.f();
        }
        ArrayList arrayList = this.O;
        int size = arrayList.size();
        int i5 = 0;
        while (i5 < size) {
            Object obj = arrayList.get(i5);
            i5++;
            ((xq4) obj).e();
        }
        boolean z2 = this.u.n;
        FrameLayout frameLayout = this.e;
        if (z2) {
            if (this.r == null) {
                ImageView imageView = new ImageView(getContext());
                imageView.setAdjustViewBounds(true);
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
                this.r = imageView;
            }
            this.r.setImageBitmap(this.b.getBitmap());
            addView(this.r, new FrameLayout.LayoutParams(-1, -1));
            frameLayout.bringToFront();
            return;
        }
        i(z);
        if (this.q == null) {
            setCloseControlsVisible(true);
            if (this.r != null) {
                WeakReference weakReference = new WeakReference(this.r);
                Context context = getContext();
                yza yzaVar = this.t;
                vastView = this;
                vastView.z = new i0b(vastView, context, yzaVar.c, yzaVar.d.getPickedMediaFileTag().getText(), weakReference);
            } else {
                vastView = this;
            }
            vastView.addView(vastView.r, new FrameLayout.LayoutParams(-1, -1));
        } else {
            vastView = this;
            vastView.setCloseControlsVisible(false);
            vastView.c.setVisibility(8);
            FrameLayout frameLayout2 = vastView.o;
            if (frameLayout2 != null) {
                sya.h(frameLayout2);
                vastView.o = null;
            }
            vq4 vq4Var3 = vastView.m;
            if (vq4Var3 != null) {
                vq4Var3.g(8);
            }
            io.bidmachine.iab.mraid.d dVar = vastView.s;
            if (dVar == null) {
                vastView.setLoadingViewVisibility(false);
                vastView.l(yq4.a("CompanionInterstitial is null"));
            } else if (!dVar.g || dVar.e == null) {
                vastView.setLoadingViewVisibility(true);
            } else {
                vastView.setLoadingViewVisibility(false);
                vastView.s.a(null, vastView, false);
            }
        }
        vastView.J();
        frameLayout.bringToFront();
        TrackingEvent trackingEvent = TrackingEvent.creativeView;
        uza.a(vastView.a, "Track Companion Event: %s", trackingEvent);
        CompanionTag companionTag = vastView.q;
        if (companionTag != null) {
            vastView.h(companionTag.getTrackingEventListMap(), trackingEvent);
        }
    }

    public final void o(yq4 yq4Var) {
        uza.b(this.a, "handlePlaybackError - %s", yq4Var);
        this.K = true;
        yza yzaVar = this.t;
        if (yzaVar != null) {
            yzaVar.i(a0b.j);
        }
        j0b j0bVar = this.v;
        yza yzaVar2 = this.t;
        if (j0bVar != null && yzaVar2 != null) {
            VastActivity vastActivity = (VastActivity) ((gb6) j0bVar).a;
            ConcurrentHashMap concurrentHashMap = VastActivity.f3171i;
            rza rzaVar = vastActivity.e;
            if (rzaVar != null) {
                Object obj = rzaVar.a;
                eb0 eb0VarJ = jx6.J(yq4Var);
                ve veVar = (ve) obj;
                veVar.getClass();
                ((AdProcessCallback) veVar.b).processShowFail(eb0VarJ);
            }
        }
        E();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.E) {
            I("onAttachedToWindow");
        }
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (B()) {
            y(this.t.d.getAppodealExtension());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        J();
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof A)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        A a = (A) parcelable;
        super.onRestoreInstanceState(a.getSuperState());
        C c = a.a;
        if (c != null) {
            this.u = c;
        }
        yza yzaVarA = zza.a(this.u.a);
        if (yzaVarA != null) {
            j(yzaVarA, null, true);
        }
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        if (C()) {
            this.u.d = this.n.getCurrentPosition();
        }
        A a = new A(super.onSaveInstanceState());
        a.a = this.u;
        return a;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        b0b b0bVar = this.P;
        removeCallbacks(b0bVar);
        post(b0bVar);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        uza.a(this.a, "onWindowFocusChanged: %s", Boolean.valueOf(z));
        this.E = z;
        M();
    }

    public final void p(TrackingEvent trackingEvent) {
        uza.a(this.a, "Track Event: %s", trackingEvent);
        yza yzaVar = this.t;
        VastAd vastAd = yzaVar != null ? yzaVar.d : null;
        if (vastAd != null) {
            h(vastAd.getTrackingEventListMap(), trackingEvent);
        }
    }

    public final void q() {
        int i2;
        int i3 = this.C;
        if (i3 == 0 || (i2 = this.D) == 0) {
            uza.a(this.a, "configureVideoSurface - skip: videoWidth or videoHeight is 0", new Object[0]);
            return;
        }
        IabVideoTexture iabVideoTexture = this.b;
        iabVideoTexture.a = i3;
        iabVideoTexture.b = i2;
        iabVideoTexture.requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void s(AppodealExtensionTag appodealExtensionTag) {
        if (appodealExtensionTag == null || appodealExtensionTag.getLoadingStyle().isVisible().booleanValue()) {
            Object[] objArr = 0;
            if (this.k == null) {
                this.k = new vq4(3, objArr == true ? 1 : 0);
            }
            this.k.b(getContext(), this, b(appodealExtensionTag, appodealExtensionTag != null ? appodealExtensionTag.getLoadingStyle() : null));
            return;
        }
        vq4 vq4Var = this.k;
        if (vq4Var != null) {
            vq4Var.f();
        }
    }

    public void setAdMeasurer(@Nullable VastAdMeasurer vastAdMeasurer) {
        this.x = vastAdMeasurer;
    }

    public void setCanAutoResume(boolean z) {
        this.L = z;
        this.u.m = z;
    }

    public void setCanIgnorePostBanner(boolean z) {
        this.M = z;
        this.u.n = z;
    }

    public void setListener(@Nullable j0b j0bVar) {
        this.v = j0bVar;
    }

    public void setPlaybackListener(@Nullable VastPlaybackListener vastPlaybackListener) {
        this.w = vastPlaybackListener;
    }

    public void setPostBannerAdMeasurer(@Nullable MraidAdMeasurer mraidAdMeasurer) {
        this.y = mraidAdMeasurer != null ? new PostBannerAdMeasurer(this, mraidAdMeasurer) : null;
    }

    public final void t() {
        io.bidmachine.iab.mraid.d dVar = this.s;
        if (dVar != null) {
            dVar.d();
            this.s = null;
            this.q = null;
        }
        this.v = null;
        this.w = null;
        this.x = null;
        this.y = null;
        i0b i0bVar = this.z;
        if (i0bVar != null) {
            i0bVar.e = true;
            this.z = null;
        }
    }

    public final void u() {
        yza yzaVar;
        uza.b(this.a, "handleClose", new Object[0]);
        p(TrackingEvent.close);
        j0b j0bVar = this.v;
        if (j0bVar == null || (yzaVar = this.t) == null) {
            return;
        }
        A();
        VastActivity vastActivity = (VastActivity) ((gb6) j0bVar).a;
        ConcurrentHashMap concurrentHashMap = VastActivity.f3171i;
        vastActivity.c(yzaVar);
    }

    public final void v() {
        yza yzaVar;
        String str = this.a;
        uza.b(str, "handleCompanionClose", new Object[0]);
        TrackingEvent trackingEvent = TrackingEvent.close;
        uza.a(str, "Track Companion Event: %s", trackingEvent);
        CompanionTag companionTag = this.q;
        if (companionTag != null) {
            h(companionTag.getTrackingEventListMap(), trackingEvent);
        }
        j0b j0bVar = this.v;
        if (j0bVar == null || (yzaVar = this.t) == null) {
            return;
        }
        A();
        VastActivity vastActivity = (VastActivity) ((gb6) j0bVar).a;
        ConcurrentHashMap concurrentHashMap = VastActivity.f3171i;
        vastActivity.c(yzaVar);
    }

    public final void x() {
        CloseableLayout closeableLayout = this.f;
        if (closeableLayout.a.a && closeableLayout.f()) {
            m(this.v, this.t, new yq4(5, "OnBackPress event fired"));
            return;
        }
        if (D()) {
            if (this.u.j) {
                yza yzaVar = this.t;
                if (yzaVar == null || yzaVar.e != VideoType.NonRewarded) {
                    return;
                }
                if (this.q == null) {
                    u();
                    return;
                }
                io.bidmachine.iab.mraid.d dVar = this.s;
                if (dVar == null) {
                    v();
                    return;
                }
                MraidView mraidView = dVar.e;
                if (mraidView != null) {
                    if (mraidView.f() || dVar.f3166i) {
                        dVar.e.m();
                        return;
                    }
                    return;
                }
                return;
            }
            uza.b(this.a, "performVideoCloseClick", new Object[0]);
            J();
            if (this.K) {
                u();
                return;
            }
            if (!this.u.f3175h) {
                p(TrackingEvent.skip);
                VastPlaybackListener vastPlaybackListener = this.w;
                if (vastPlaybackListener != null) {
                    vastPlaybackListener.onVideoSkipped();
                }
            }
            yza yzaVar2 = this.t;
            if (yzaVar2 != null && yzaVar2.e == VideoType.Rewarded && this.u.f3175h) {
                VastPlaybackListener vastPlaybackListener2 = this.w;
                if (vastPlaybackListener2 != null) {
                    vastPlaybackListener2.onVideoCompleted();
                }
                j0b j0bVar = this.v;
                if (j0bVar != null) {
                    ((gb6) j0bVar).T(this.t);
                }
            }
            E();
        }
    }

    public final void y(AppodealExtensionTag appodealExtensionTag) {
        float width;
        float height;
        IabElementStyle iabElementStyleCopyWith;
        IabElementStyle iabElementStyleCopyWith2 = appodealExtensionTag != null ? g00.o.copyWith(appodealExtensionTag.getVideoStyle()) : g00.o;
        View view = this.c;
        if (appodealExtensionTag == null || !appodealExtensionTag.isVideoClickable()) {
            view.setOnClickListener(null);
            view.setClickable(false);
        } else {
            view.setOnClickListener(new g0b(this, 2));
        }
        view.setBackgroundColor(iabElementStyleCopyWith2.getFillColor().intValue());
        FrameLayout frameLayout = this.o;
        if (frameLayout != null) {
            sya.h(frameLayout);
            this.o = null;
        }
        if (this.p == null || this.u.j) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(13);
            view.setLayoutParams(layoutParams);
            return;
        }
        Context context = getContext();
        CompanionTag companionTag = this.p;
        boolean zF = sya.f(context);
        if (companionTag.getWidth() > 0) {
            width = companionTag.getWidth();
        } else {
            width = zF ? 728.0f : 320.0f;
        }
        int iD = sya.d(context, width);
        if (companionTag.getHeight() > 0) {
            height = companionTag.getHeight();
        } else {
            height = zF ? 90.0f : 50.0f;
        }
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iD, sya.d(context, height));
        WebView webView = new WebView(context);
        webView.setId(View.generateViewId());
        webView.getSettings().setJavaScriptEnabled(true);
        webView.setScrollContainer(false);
        webView.setVerticalScrollBarEnabled(false);
        webView.setHorizontalScrollBarEnabled(false);
        webView.setScrollBarStyle(33554432);
        webView.setFocusableInTouchMode(false);
        webView.setBackgroundColor(0);
        webView.setOnTouchListener(this.f0);
        webView.setWebViewClient(this.h0);
        webView.setWebChromeClient(this.g0);
        String html = companionTag.getHtml();
        if (html != null) {
            webView.loadDataWithBaseURL("", html, "text/html", "utf-8", null);
        }
        FrameLayout frameLayout2 = new FrameLayout(context);
        frameLayout2.setId(View.generateViewId());
        frameLayout2.setLayoutParams(layoutParams2);
        frameLayout2.addView(webView, new FrameLayout.LayoutParams(-1, -1));
        this.o = frameLayout2;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(this.o.getLayoutParams());
        if ("inline".equals(iabElementStyleCopyWith2.getStyle())) {
            iabElementStyleCopyWith = g00.j;
            if (getResources().getConfiguration().orientation == 2) {
                layoutParams3.addRule(15);
                layoutParams4.height = -1;
                layoutParams4.addRule(10);
                layoutParams4.addRule(12);
                if (iabElementStyleCopyWith2.getHorizontalPosition().intValue() == 3) {
                    layoutParams3.addRule(9);
                    layoutParams3.addRule(0, this.o.getId());
                    layoutParams4.addRule(11);
                } else {
                    layoutParams3.addRule(11);
                    layoutParams3.addRule(1, this.o.getId());
                    layoutParams4.addRule(9);
                }
            } else {
                layoutParams3.addRule(14);
                layoutParams4.width = -1;
                layoutParams4.addRule(9);
                layoutParams4.addRule(11);
                if (iabElementStyleCopyWith2.getVerticalPosition().intValue() == 48) {
                    layoutParams3.addRule(10);
                    layoutParams3.addRule(2, this.o.getId());
                    layoutParams4.addRule(12);
                } else {
                    layoutParams3.addRule(12);
                    layoutParams3.addRule(3, this.o.getId());
                    layoutParams4.addRule(10);
                }
            }
        } else {
            IabElementStyle iabElementStyle = g00.f2816i;
            layoutParams3.addRule(13);
            iabElementStyleCopyWith = iabElementStyle;
        }
        if (appodealExtensionTag != null) {
            iabElementStyleCopyWith = iabElementStyleCopyWith.copyWith(appodealExtensionTag.getCtaStyle());
        }
        iabElementStyleCopyWith.applyPadding(getContext(), this.o);
        iabElementStyleCopyWith.applyMargin(getContext(), layoutParams4);
        iabElementStyleCopyWith.applyRelativeAlignment(layoutParams4);
        this.o.setBackgroundColor(iabElementStyleCopyWith.getFillColor().intValue());
        iabElementStyleCopyWith2.applyPadding(getContext(), view);
        iabElementStyleCopyWith2.applyMargin(getContext(), layoutParams3);
        view.setLayoutParams(layoutParams3);
        addView(this.o, layoutParams4);
        TrackingEvent trackingEvent = TrackingEvent.creativeView;
        uza.a(this.a, "Track Banner Event: %s", trackingEvent);
        CompanionTag companionTag2 = this.p;
        if (companionTag2 != null) {
            h(companionTag2.getTrackingEventListMap(), trackingEvent);
        }
    }

    public final boolean z() {
        uza.b(this.a, "handleInfoClicked", new Object[0]);
        yza yzaVar = this.t;
        if (yzaVar != null) {
            return k(yzaVar.d.getClickTrackingUrlList(), this.t.d.getClickThroughUrl());
        }
        return false;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class PostBannerAdMeasurer implements MraidAdMeasurer {
        private final VastView a;
        private final MraidAdMeasurer b;

        public PostBannerAdMeasurer(@NonNull VastView vastView, @NonNull MraidAdMeasurer mraidAdMeasurer) {
            this.a = vastView;
            this.b = mraidAdMeasurer;
        }

        @Override // io.bidmachine.iab.measurer.AdMeasurer
        public void onAdClicked() {
            this.b.onAdClicked();
        }

        @Override // io.bidmachine.iab.measurer.AdMeasurer
        public void onAdShown() {
            this.b.onAdShown();
        }

        @Override // io.bidmachine.iab.measurer.AdMeasurer
        public void onError(@NonNull yq4 yq4Var) {
            this.b.onError(yq4Var);
        }

        @Override // io.bidmachine.iab.measurer.MraidAdMeasurer
        @NonNull
        public String prepareCreativeForMeasure(@NonNull String str) {
            return this.b.prepareCreativeForMeasure(str);
        }

        @Override // io.bidmachine.iab.measurer.AdMeasurer
        public void registerAdContainer(@NonNull ViewGroup viewGroup) {
            this.b.registerAdContainer(this.a);
        }

        @Override // io.bidmachine.iab.measurer.AdMeasurer
        public void onAdViewReady(@NonNull WebView webView) {
            this.b.onAdViewReady(webView);
        }

        @Override // io.bidmachine.iab.measurer.AdMeasurer
        public void registerAdView(@NonNull WebView webView) {
            this.b.registerAdView(webView);
        }
    }

    public VastView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
