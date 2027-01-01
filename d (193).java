package com.vungle.ads.internal.ui.view;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.vungle.ads.internal.o1;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.nativead.NativeVideoListener;
import defpackage.do4;
import defpackage.ho4;
import defpackage.jg8;
import defpackage.jl5;
import defpackage.kj0;
import defpackage.ko4;
import defpackage.nb;
import defpackage.px8;
import defpackage.vk;
import defpackage.y02;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d extends FrameLayout implements TextureView.SurfaceTextureListener {
    public boolean a;
    public final ViewTreeObserver.OnScrollChangedListener b;
    public final ViewTreeObserver.OnGlobalLayoutListener c;
    public float d;
    public TextureView e;
    public Surface f;
    public MediaPlayer g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Uri f2556h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public AtomicBoolean f2557i;
    public AtomicBoolean j;
    public boolean k;
    public boolean l;
    public int m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public int r;
    public int s;
    public com.vungle.ads.nativead.b t;
    public b u;
    public int v;
    public final Handler w;
    public final a x;
    public Function0 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = new nb(this, 4);
        this.c = new vk(this, 11);
        this.d = 0.01f;
        TextureView textureView = new TextureView(context);
        textureView.setSurfaceTextureListener(this);
        this.e = textureView;
        this.f2557i = new AtomicBoolean(false);
        this.j = new AtomicBoolean(false);
        this.v = -1;
        this.w = new Handler(Looper.getMainLooper());
        this.x = new a(this);
        this.y = c.a;
        setClickable(false);
        setFocusable(false);
        setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        addView(this.e, new FrameLayout.LayoutParams(-1, -1));
    }

    public static final void a(d dVar, MediaPlayer mediaPlayer) {
        Surface surface;
        dVar.getClass();
        com.vungle.ads.nativead.b bVar = dVar.t;
        if (bVar != null) {
            ((m) bVar).b();
        }
        dVar.n = mediaPlayer.getDuration();
        dVar.j.set(false);
        dVar.f2557i.set(true);
        int i2 = dVar.m;
        if (i2 > 0) {
            mediaPlayer.seekTo(i2);
        }
        float f = dVar.o ? 0.0f : 1.0f;
        MediaPlayer mediaPlayer2 = dVar.g;
        if (mediaPlayer2 != null) {
            mediaPlayer2.setVolume(f, f);
        }
        boolean z = u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onPrepared(): duration=");
        sbA.append(dVar.n);
        sbA.append(" ms lastPos=");
        sbA.append(dVar.m);
        sbA.append(" wantPlay=");
        sbA.append(dVar.k);
        t.a("NativeAd-Video", sbA.toString());
        if (dVar.k && (surface = dVar.f) != null && surface.isValid()) {
            t.a("NativeAd-Video", "start video on prepared.");
            mediaPlayer.start();
            dVar.f();
        }
    }

    public static final void b(d dVar, MediaPlayer mediaPlayer) {
        dVar.getClass();
        boolean z = u.a;
        t.a("NativeAd-Video", "onCompletion()");
        dVar.m = dVar.n;
        dVar.q = true;
        dVar.w.removeCallbacks(dVar.x);
        dVar.b();
        dVar.v = 100;
        com.vungle.ads.nativead.b bVar = dVar.t;
        if (bVar != null) {
            ((m) bVar).a(100);
        }
        com.vungle.ads.nativead.b bVar2 = dVar.t;
        if (bVar2 != null) {
            m mVar = (m) bVar2;
            o1.a(mVar.getInternal(), "video.close");
            mVar.getInternal().a(3, (Map) null);
            NativeVideoListener nativeVideoListener = mVar.getNativeVideoListener();
            if (nativeVideoListener != null) {
                nativeVideoListener.onVideoEnd();
            }
        }
    }

    public final void c() {
        MediaPlayer mediaPlayer;
        Surface surface;
        if (this.a) {
            if (!e() || !this.k || this.l) {
                if (this.f2557i.get() && (mediaPlayer = this.g) != null && mediaPlayer.isPlaying()) {
                    boolean z = u.a;
                    t.a("NativeAd-Video", "auto-pause: visibility NOT enough");
                    g();
                    return;
                }
                return;
            }
            if (!this.f2557i.get() || (surface = this.f) == null || !surface.isValid()) {
                k();
                return;
            }
            MediaPlayer mediaPlayer2 = this.g;
            if ((mediaPlayer2 == null || !mediaPlayer2.isPlaying()) && !this.q) {
                boolean z2 = u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("auto-resume: visibility OK, start() at pos=");
                MediaPlayer mediaPlayer3 = this.g;
                sbA.append(mediaPlayer3 != null ? Integer.valueOf(mediaPlayer3.getCurrentPosition()) : null);
                sbA.append(" ms");
                t.a("NativeAd-Video", sbA.toString());
                MediaPlayer mediaPlayer4 = this.g;
                if (mediaPlayer4 != null) {
                    mediaPlayer4.start();
                }
                f();
            }
        }
    }

    public final void d() {
        if (this.g != null) {
            return;
        }
        MediaPlayer mediaPlayer = (MediaPlayer) this.y.invoke();
        mediaPlayer.setAudioAttributes(new AudioAttributes.Builder().setUsage(1).setContentType(3).build());
        int i2 = 2;
        mediaPlayer.setOnPreparedListener(new ho4(this, 2));
        mediaPlayer.setOnVideoSizeChangedListener(new do4(this, i2));
        mediaPlayer.setOnCompletionListener(new ko4(this, 3));
        mediaPlayer.setOnErrorListener(new kj0(this, i2));
        this.g = mediaPlayer;
    }

    public final boolean e() {
        if (!isShown()) {
            return false;
        }
        Rect rect = new Rect();
        if (!getGlobalVisibleRect(rect)) {
            return false;
        }
        long jHeight = ((long) rect.height()) * ((long) rect.width());
        long height = ((long) getHeight()) * ((long) getWidth());
        return height > 0 && ((float) jHeight) / ((float) height) >= this.d;
    }

    public final void f() {
        NativeVideoListener nativeVideoListener;
        this.w.removeCallbacks(this.x);
        this.w.post(this.x);
        com.vungle.ads.nativead.b bVar = this.t;
        if (bVar == null || (nativeVideoListener = ((m) bVar).getNativeVideoListener()) == null) {
            return;
        }
        nativeVideoListener.onVideoPlay();
    }

    public final void g() {
        Object objH;
        NativeVideoListener nativeVideoListener;
        MediaPlayer mediaPlayer = this.g;
        if (mediaPlayer != null && this.f2557i.get() && mediaPlayer.isPlaying()) {
            boolean z = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("pauseInternal(): pos=");
            sbA.append(mediaPlayer.getCurrentPosition());
            sbA.append(" ms");
            t.a("NativeAd-Video", sbA.toString());
            mediaPlayer.pause();
            this.w.removeCallbacks(this.x);
            b();
            com.vungle.ads.nativead.b bVar = this.t;
            if (bVar != null && (nativeVideoListener = ((m) bVar).getNativeVideoListener()) != null) {
                nativeVideoListener.onVideoPause();
            }
        } else {
            boolean z2 = u.a;
            t.a("NativeAd-Video", "pauseInternal(): no-op (not playing or no player)");
        }
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(Integer.valueOf(mediaPlayer != null ? mediaPlayer.getCurrentPosition() : this.m));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Integer numValueOf = Integer.valueOf(this.m);
        if (Result.m812isFailureimpl(objH)) {
            objH = numValueOf;
        }
        this.m = ((Number) objH).intValue();
    }

    public final int getCurrentPositionMs() {
        Object objH;
        if (!this.f2557i.get()) {
            int i2 = this.m;
            if (i2 < 0) {
                return 0;
            }
            return i2;
        }
        try {
            px8 px8Var = Result.Companion;
            MediaPlayer mediaPlayer = this.g;
            objH = Result.m806constructorimpl(Integer.valueOf(mediaPlayer != null ? mediaPlayer.getCurrentPosition() : this.m));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Integer numValueOf = Integer.valueOf(this.m);
        if (Result.m812isFailureimpl(objH)) {
            objH = numValueOf;
        }
        int iIntValue = ((Number) objH).intValue();
        if (iIntValue < 0) {
            return 0;
        }
        return iIntValue;
    }

    public final int getDurationMs() {
        return this.n;
    }

    @NotNull
    public final Function0<MediaPlayer> getMediaPlayerFactory$vungle_ads_release() {
        return this.y;
    }

    @Nullable
    public final Surface getSurface$vungle_ads_release() {
        return this.f;
    }

    @NotNull
    public final TextureView getTexture$vungle_ads_release() {
        return this.e;
    }

    public final void h() {
        this.l = true;
        g();
    }

    public final void i() {
        Surface surface;
        this.k = true;
        this.l = false;
        this.q = false;
        boolean z = u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("play(): prepared=");
        sbA.append(this.f2557i);
        sbA.append(", surfaceValid=");
        Surface surface2 = this.f;
        sbA.append(surface2 != null ? Boolean.valueOf(surface2.isValid()) : null);
        sbA.append(", visible=");
        sbA.append(e());
        t.a("NativeAd-Video", sbA.toString());
        if (!this.f2557i.get() || (surface = this.f) == null || !surface.isValid() || !e()) {
            k();
            return;
        }
        MediaPlayer mediaPlayer = this.g;
        if (mediaPlayer == null || !mediaPlayer.isPlaying()) {
            StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("play(): pos=");
            MediaPlayer mediaPlayer2 = this.g;
            sbA2.append(mediaPlayer2 != null ? Integer.valueOf(mediaPlayer2.getCurrentPosition()) : null);
            sbA2.append(" ms");
            t.a("NativeAd-Video", sbA2.toString());
            MediaPlayer mediaPlayer3 = this.g;
            if (mediaPlayer3 != null) {
                mediaPlayer3.start();
            }
            f();
        }
    }

    public final void j() {
        if (this.k && this.l && !this.q) {
            i();
        }
    }

    public final void k() {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            Uri uri = this.f2556h;
            if (uri != null && !this.f2557i.get() && !this.j.get()) {
                d();
                this.j.set(true);
                this.f2557i.set(false);
                MediaPlayer mediaPlayer = this.g;
                if (mediaPlayer != null) {
                    mediaPlayer.reset();
                }
                MediaPlayer mediaPlayer2 = this.g;
                if (mediaPlayer2 != null) {
                    mediaPlayer2.setLooping(this.p);
                }
                MediaPlayer mediaPlayer3 = this.g;
                if (mediaPlayer3 != null) {
                    mediaPlayer3.setSurface(this.f);
                }
                MediaPlayer mediaPlayer4 = this.g;
                if (mediaPlayer4 != null) {
                    mediaPlayer4.setDataSource(getContext(), uri);
                }
                boolean z = u.a;
                StringBuilder sb = new StringBuilder("prepareAsync(): uri=");
                sb.append(uri);
                sb.append(", surfaceValid=");
                Surface surface = this.f;
                Unit unit = null;
                sb.append(surface != null ? Boolean.valueOf(surface.isValid()) : null);
                t.a("NativeAd-Video", sb.toString());
                MediaPlayer mediaPlayer5 = this.g;
                if (mediaPlayer5 != null) {
                    mediaPlayer5.prepareAsync();
                    unit = Unit.a;
                }
                objH = Result.m806constructorimpl(unit);
                Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                if (thM809exceptionOrNullimpl != null) {
                    String strValueOf = String.valueOf(thM809exceptionOrNullimpl.getLocalizedMessage());
                    com.vungle.ads.nativead.b bVar = this.t;
                    if (bVar != null) {
                        ((m) bVar).a(strValueOf, -1);
                    }
                }
            }
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
    }

    public final void l() {
        Object objH;
        Object objH2;
        Object objH3;
        Unit unit;
        Unit unit2;
        Unit unit3;
        boolean z = u.a;
        t.a("NativeAd-Video", "release()");
        StringBuilder sb = new StringBuilder("pause() at pos=");
        MediaPlayer mediaPlayer = this.g;
        sb.append(mediaPlayer != null ? Integer.valueOf(mediaPlayer.getCurrentPosition()) : null);
        sb.append(" ms");
        t.a("NativeAd-Video", sb.toString());
        this.l = true;
        this.k = false;
        g();
        this.w.removeCallbacks(this.x);
        try {
            px8 px8Var = Result.Companion;
            MediaPlayer mediaPlayer2 = this.g;
            if (mediaPlayer2 != null) {
                mediaPlayer2.setSurface(null);
                unit3 = Unit.a;
            } else {
                unit3 = null;
            }
            objH = Result.m806constructorimpl(unit3);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            boolean z2 = u.a;
            t.a("NativeAd-Video", "Failed to clear Surface", thM809exceptionOrNullimpl);
        }
        try {
            MediaPlayer mediaPlayer3 = this.g;
            if (mediaPlayer3 != null) {
                mediaPlayer3.stop();
                unit2 = Unit.a;
            } else {
                unit2 = null;
            }
            objH2 = Result.m806constructorimpl(unit2);
        } catch (Throwable th2) {
            px8 px8Var3 = Result.Companion;
            objH2 = y02.h(th2);
        }
        Throwable thM809exceptionOrNullimpl2 = Result.m809exceptionOrNullimpl(objH2);
        if (thM809exceptionOrNullimpl2 != null) {
            boolean z3 = u.a;
            t.a("NativeAd-Video", "Failed to stop MediaPlayer", thM809exceptionOrNullimpl2);
        }
        try {
            MediaPlayer mediaPlayer4 = this.g;
            if (mediaPlayer4 != null) {
                mediaPlayer4.release();
                unit = Unit.a;
            } else {
                unit = null;
            }
            objH3 = Result.m806constructorimpl(unit);
        } catch (Throwable th3) {
            px8 px8Var4 = Result.Companion;
            objH3 = y02.h(th3);
        }
        Throwable thM809exceptionOrNullimpl3 = Result.m809exceptionOrNullimpl(objH3);
        if (thM809exceptionOrNullimpl3 != null) {
            boolean z4 = u.a;
            t.a("NativeAd-Video", "Failed to release MediaPlayer", thM809exceptionOrNullimpl3);
        }
        this.g = null;
        Surface surface = this.f;
        if (surface != null) {
            surface.release();
        }
        this.f = null;
        this.f2557i.set(false);
        this.j.set(false);
    }

    public final void m() {
        boolean z = u.a;
        t.a("NativeAd-Video", "setAutoVisibility enabled=true threshold=0.01");
        this.a = true;
        this.d = jg8.c(0.01f, 0.0f, 1.0f);
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        boolean z = u.a;
        t.a("NativeAd-Video", "onAttachedToWindow()");
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.b);
        getViewTreeObserver().addOnGlobalLayoutListener(this.c);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        boolean z = u.a;
        t.a("NativeAd-Video", "onDetachedFromWindow()");
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.b);
        getViewTreeObserver().removeOnGlobalLayoutListener(this.c);
        g();
        Surface surface = this.f;
        if (surface != null) {
            surface.release();
        }
        this.f = null;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        Object objH;
        Unit unit;
        surfaceTexture.getClass();
        Surface surface = this.f;
        if (surface != null) {
            surface.release();
        }
        Surface surface2 = new Surface(surfaceTexture);
        this.f = surface2;
        try {
            px8 px8Var = Result.Companion;
            MediaPlayer mediaPlayer = this.g;
            if (mediaPlayer != null) {
                mediaPlayer.setSurface(surface2);
                unit = Unit.a;
            } else {
                unit = null;
            }
            objH = Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            boolean z = u.a;
            t.a("NativeAd-Video", "Failed to set surface", thM809exceptionOrNullimpl);
        }
        boolean zM813isSuccessimpl = Result.m813isSuccessimpl(objH);
        boolean z2 = u.a;
        StringBuilder sbM = jl5.m(i2, i3, "onSurfaceTextureAvailable(): ", " x ", ", prepared=");
        sbM.append(this.f2557i);
        sbM.append(", wantPlay=");
        sbM.append(this.k);
        sbM.append(", surfaceRet=");
        sbM.append(zM813isSuccessimpl);
        t.a("NativeAd-Video", sbM.toString());
        if (zM813isSuccessimpl && this.f2557i.get() && this.k) {
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("onSurfaceTextureAvailable and videoCompleted=");
            sbA.append(this.q);
            t.a("NativeAd-Video", sbA.toString());
            if (this.q) {
                int i4 = this.n;
                if (i4 < 0) {
                    i4 = 0;
                }
                this.m = i4;
                StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("seekTo ");
                sbA2.append(this.m);
                t.a("NativeAd-Video", sbA2.toString());
                if (this.f2557i.get()) {
                    MediaPlayer mediaPlayer2 = this.g;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.seekTo(this.m);
                    }
                    b();
                }
                MediaPlayer mediaPlayer3 = this.g;
                if (mediaPlayer3 != null) {
                    mediaPlayer3.start();
                }
                MediaPlayer mediaPlayer4 = this.g;
                if (mediaPlayer4 != null) {
                    mediaPlayer4.pause();
                }
            } else {
                MediaPlayer mediaPlayer5 = this.g;
                if (mediaPlayer5 != null) {
                    mediaPlayer5.start();
                }
                f();
            }
        } else {
            k();
        }
        a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Object objH;
        Unit unit;
        surfaceTexture.getClass();
        boolean z = u.a;
        t.a("NativeAd-Video", "onSurfaceTextureDestroyed()");
        g();
        try {
            px8 px8Var = Result.Companion;
            MediaPlayer mediaPlayer = this.g;
            if (mediaPlayer != null) {
                mediaPlayer.setSurface(null);
                unit = Unit.a;
            } else {
                unit = null;
            }
            objH = Result.m806constructorimpl(unit);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            boolean z2 = u.a;
            t.a("NativeAd-Video", "Failed to clear surface", thM809exceptionOrNullimpl);
        }
        Surface surface = this.f;
        if (surface != null) {
            surface.release();
        }
        this.f = null;
        this.w.removeCallbacks(this.x);
        b();
        return true;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        surfaceTexture.getClass();
        boolean z = u.a;
        t.a("NativeAd-Video", "onSurfaceTextureSizeChanged() width=" + i2 + " height=" + i3);
        a();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        surfaceTexture.getClass();
    }

    public final void setLooping(boolean z) {
        boolean z2 = u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("setLooping to ");
        sbA.append(this.p);
        t.a("NativeAd-Video", sbA.toString());
        this.p = z;
        MediaPlayer mediaPlayer = this.g;
        if (mediaPlayer == null) {
            return;
        }
        mediaPlayer.setLooping(z);
    }

    public final void setMediaPlayerFactory$vungle_ads_release(@NotNull Function0<? extends MediaPlayer> function0) {
        function0.getClass();
        this.y = function0;
    }

    public final void setMuted(boolean z) {
        boolean z2 = u.a;
        t.a("NativeAd-Video", "setMuted to " + z);
        this.o = z;
        float f = z ? 0.0f : 1.0f;
        MediaPlayer mediaPlayer = this.g;
        if (mediaPlayer != null) {
            mediaPlayer.setVolume(f, f);
        }
        com.vungle.ads.nativead.b bVar = this.t;
        if (bVar != null) {
            m mVar = (m) bVar;
            if (z) {
                o1.a(mVar.getInternal(), "video.mute");
                mVar.getInternal().a(9, (Map) null);
                NativeVideoListener nativeVideoListener = mVar.getNativeVideoListener();
                if (nativeVideoListener != null) {
                    nativeVideoListener.onVideoMute();
                    return;
                }
                return;
            }
            o1.a(mVar.getInternal(), "video.unmute");
            mVar.getInternal().a(10, (Map) null);
            NativeVideoListener nativeVideoListener2 = mVar.getNativeVideoListener();
            if (nativeVideoListener2 != null) {
                nativeVideoListener2.onVideoUnmute();
            }
        }
    }

    public final void setSource(@NotNull Uri uri) {
        uri.getClass();
        this.f2556h = uri;
        this.f2557i.set(false);
        this.j.set(false);
        this.r = 0;
        this.s = 0;
        k();
    }

    public final void setSurface$vungle_ads_release(@Nullable Surface surface) {
        this.f = surface;
    }

    public final void setTexture$vungle_ads_release(@NotNull TextureView textureView) {
        textureView.getClass();
        this.e = textureView;
    }

    public final void setVideoLifecycleCallback(@NotNull com.vungle.ads.nativead.b bVar) {
        bVar.getClass();
        this.t = bVar;
    }

    public final void setVideoTransformCallback$vungle_ads_release(@Nullable b bVar) {
        this.u = bVar;
    }

    public static /* synthetic */ void getMediaPlayerFactory$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getSurface$vungle_ads_release$annotations() {
    }

    public static /* synthetic */ void getTexture$vungle_ads_release$annotations() {
    }

    public static final void b(d dVar) {
        dVar.getClass();
        dVar.c();
    }

    public static final boolean b(d dVar, MediaPlayer mediaPlayer, int i2, int i3) {
        dVar.getClass();
        boolean z = u.a;
        t.c("NativeAd-Video", "onError(): what=" + i2 + ", extra=" + i3);
        dVar.j.set(false);
        dVar.f2557i.set(false);
        String strValueOf = String.valueOf(i3);
        com.vungle.ads.nativead.b bVar = dVar.t;
        if (bVar == null) {
            return true;
        }
        ((m) bVar).a(strValueOf, i2);
        return true;
    }

    public final void b() {
        int iD;
        int i2 = this.n;
        if (i2 <= 0 || !this.f2557i.get() || (iD = jg8.d((int) ((((long) getCurrentPositionMs()) * 100) / ((long) i2)), 0, 100)) == this.v) {
            return;
        }
        this.v = iD;
        com.vungle.ads.nativead.b bVar = this.t;
        if (bVar != null) {
            ((m) bVar).a(iD);
        }
    }

    public /* synthetic */ d(Context context) {
        this(context, null);
    }

    public static final void a(d dVar) {
        dVar.getClass();
        dVar.c();
    }

    public static final void a(d dVar, MediaPlayer mediaPlayer, int i2, int i3) {
        dVar.getClass();
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        dVar.r = i2;
        dVar.s = i3;
        SurfaceTexture surfaceTexture = dVar.e.getSurfaceTexture();
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i2, i3);
        }
        dVar.a();
    }

    public final void a() {
        float f;
        if (this.r <= 0 || this.s <= 0) {
            return;
        }
        int width = this.e.getWidth();
        int height = this.e.getHeight();
        if (width == 0 || height == 0) {
            return;
        }
        float f2 = width;
        float f3 = height;
        float f4 = f2 / f3;
        float f5 = this.r / this.s;
        Matrix matrix = new Matrix();
        if (f4 > f5) {
            f = f3 / this.s;
        } else {
            f = f2 / this.r;
        }
        matrix.setScale((this.r * f) / f2, (this.s * f) / f3, f2 / 2.0f, f3 / 2.0f);
        this.e.setTransform(matrix);
        this.e.invalidate();
        float f6 = (f2 - (this.r * f)) / 2.0f;
        float f7 = (f3 - (this.s * f)) / 2.0f;
        b bVar = this.u;
        if (bVar != null) {
            bVar.a(this.e.getX() + f6, this.e.getY() + f7);
        }
    }
}
