package io.bidmachine.nativead.view;

import android.R;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import defpackage.at1;
import defpackage.az5;
import defpackage.e0;
import defpackage.eg6;
import defpackage.ew6;
import defpackage.fo4;
import defpackage.g00;
import defpackage.gb6;
import defpackage.gf8;
import defpackage.gg6;
import defpackage.gw6;
import defpackage.hu8;
import defpackage.kf3;
import defpackage.lw6;
import defpackage.m96;
import defpackage.qo0;
import defpackage.rya;
import defpackage.x20;
import defpackage.yza;
import defpackage.zo0;
import io.bidmachine.ImageDataImpl;
import io.bidmachine.iab.vast.TrackingEvent;
import io.bidmachine.iab.vast.processor.VastAd;
import io.bidmachine.iab.vast.view.CircleCountdownView;
import io.bidmachine.internal.g;
import io.bidmachine.nativead.b;
import io.bidmachine.nativead.view.MediaView;
import io.bidmachine.util.c;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u0006J\u0015\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bR$\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R$\u0010\u001b\u001a\u0004\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010#\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010'\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001b\u00100\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/¨\u00061"}, d2 = {"Lio/bidmachine/nativead/view/MediaView;", "Landroid/widget/RelativeLayout;", "Landroid/media/MediaPlayer$OnCompletionListener;", "Landroid/media/MediaPlayer$OnErrorListener;", "Landroid/media/MediaPlayer$OnPreparedListener;", "Landroid/media/MediaPlayer$OnVideoSizeChangedListener;", "Landroid/view/TextureView$SurfaceTextureListener;", "Lio/bidmachine/nativead/b;", "nativeAdObject", "", "setNativeAdObject", "(Lio/bidmachine/nativead/b;)V", "Lew6;", "a", "Lew6;", "getNativeData", "()Lew6;", "setNativeData", "(Lew6;)V", "nativeData", "Llw6;", "b", "Llw6;", "getNativeMediaData", "()Llw6;", "setNativeMediaData", "(Llw6;)V", "nativeMediaData", "Lgw6;", "c", "Lgw6;", "getNativeInteractor", "()Lgw6;", "setNativeInteractor", "(Lgw6;)V", "nativeInteractor", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "isInitialized", "()Z", "setInitialized", "(Z)V", "Lhu8;", "B", "Lkotlin/Lazy;", "getRepository", "()Lhu8;", "repository", "bidmachine-android-sdk_ba_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class MediaView extends RelativeLayout implements MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnVideoSizeChangedListener, TextureView.SurfaceTextureListener {
    public static final /* synthetic */ int C = 0;
    public NativeState A;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Lazy repository;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public ew6 nativeData;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public lw6 nativeMediaData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public gw6 nativeInteractor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public boolean isInitialized;
    public ImageView e;
    public ProgressBar f;
    public ImageView g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CircleCountdownView f3226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public MediaPlayer f3227i;
    public TextureView j;
    public Timer k;
    public boolean l;
    public boolean m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public volatile boolean t;
    public boolean u;
    public int v;
    public int w;
    public int x;
    public int y;
    public boolean z;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class a extends Lambda implements Function0 {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final hu8 invoke() {
            AtomicBoolean atomicBoolean = io.bidmachine.rendering.a.a;
            Context context = MediaView.this.getContext();
            context.getClass();
            return io.bidmachine.rendering.a.a(g.a(context));
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaView(Context context, AttributeSet attributeSet, int i2, int i3) {
        attributeSet = (i3 & 2) != 0 ? null : attributeSet;
        i2 = (i3 & 4) != 0 ? 0 : i2;
        context.getClass();
        super(context, attributeSet, i2, 0);
        this.n = true;
        this.z = true;
        this.A = NativeState.Image;
        this.repository = kotlin.a.b(new a());
    }

    public static void d(List list) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            qo0 qo0VarB = qo0.b();
            Handler handler = rya.a;
            if (!TextUtils.isEmpty(str) && qo0VarB != null) {
                try {
                    qo0VarB.execute(new e0(str, 5));
                } catch (Exception e) {
                    az5.i(e);
                }
            }
        }
    }

    private final hu8 getRepository() {
        return (hu8) this.repository.getValue();
    }

    public final void a() {
        MediaPlayer mediaPlayer = this.f3227i;
        if (mediaPlayer == null) {
            return;
        }
        this.f3227i = null;
        try {
            if (!this.t) {
                if (mediaPlayer.isPlaying()) {
                    mediaPlayer.stop();
                }
                mediaPlayer.reset();
            }
            mediaPlayer.setOnCompletionListener(null);
            mediaPlayer.setOnErrorListener(null);
            mediaPlayer.setOnPreparedListener(null);
            mediaPlayer.setOnVideoSizeChangedListener(null);
            mediaPlayer.release();
        } catch (Throwable th) {
            az5.i(th);
        }
    }

    public final void b() {
        rya.l(new eg6(this, 0));
    }

    public final MediaPlayer c() {
        MediaPlayer mediaPlayer = new MediaPlayer();
        mediaPlayer.setOnCompletionListener(this);
        mediaPlayer.setOnErrorListener(this);
        mediaPlayer.setOnPreparedListener(this);
        mediaPlayer.setOnVideoSizeChangedListener(this);
        mediaPlayer.setAudioStreamType(3);
        this.f3227i = mediaPlayer;
        if (e()) {
            boolean z = this.n;
            MediaPlayer mediaPlayer2 = this.f3227i;
            if (z) {
                if (mediaPlayer2 != null) {
                    mediaPlayer2.setVolume(0.0f, 0.0f);
                    return mediaPlayer;
                }
            } else if (mediaPlayer2 != null) {
                mediaPlayer2.setVolume(1.0f, 1.0f);
            }
        }
        return mediaPlayer;
    }

    public final boolean e() {
        return (this.t || this.f3227i == null) ? false : true;
    }

    public final void f() {
        try {
            MediaPlayer mediaPlayer = this.f3227i;
            if (mediaPlayer == null) {
                return;
            }
            if (e() && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
            if (this.A != NativeState.Loading) {
                l(NativeState.Paused);
            }
        } catch (Exception e) {
            az5.i(e);
        }
    }

    public final void g() {
        Uri uri;
        try {
            lw6 lw6Var = this.nativeMediaData;
            if (lw6Var == null || (uri = ((b) lw6Var).m) == null || this.o || this.p || this.t) {
                return;
            }
            MediaPlayer mediaPlayer = this.f3227i;
            if (mediaPlayer != null) {
                mediaPlayer.setDataSource(getContext(), uri);
                mediaPlayer.prepareAsync();
            }
            this.p = true;
        } catch (Exception e) {
            az5.i(e);
        }
    }

    @Nullable
    public final ew6 getNativeData() {
        return this.nativeData;
    }

    @Nullable
    public final gw6 getNativeInteractor() {
        return this.nativeInteractor;
    }

    @Nullable
    public final lw6 getNativeMediaData() {
        return this.nativeMediaData;
    }

    public final void h(TrackingEvent trackingEvent) {
        yza yzaVar;
        VastAd vastAd;
        Map<TrackingEvent, List<String>> trackingEventListMap;
        lw6 lw6Var = this.nativeMediaData;
        if (lw6Var != null && (yzaVar = ((b) lw6Var).n) != null && (vastAd = yzaVar.d) != null && (trackingEventListMap = vastAd.getTrackingEventListMap()) != null) {
            d(trackingEventListMap.get(trackingEvent));
        }
        TrackingEvent trackingEvent2 = TrackingEvent.creativeView;
    }

    public final void i() {
        yza yzaVar;
        VastAd vastAd;
        List<String> impressionUrlList;
        try {
            MediaPlayer mediaPlayerC = this.f3227i;
            if (mediaPlayerC == null) {
                mediaPlayerC = c();
            }
            if (!this.o) {
                g();
            }
            if (e() && this.o && this.q) {
                if (getGlobalVisibleRect(new Rect()) && isShown() && hasWindowFocus()) {
                    if (!mediaPlayerC.isPlaying()) {
                        mediaPlayerC.start();
                        if (!this.l) {
                            lw6 lw6Var = this.nativeMediaData;
                            if (lw6Var != null && (yzaVar = ((b) lw6Var).n) != null && (vastAd = yzaVar.d) != null && (impressionUrlList = vastAd.getImpressionUrlList()) != null) {
                                d(impressionUrlList);
                            }
                            this.l = true;
                            az5.d("MediaView: video started");
                        }
                        if (this.k == null && this.s) {
                            Timer timer = new Timer();
                            this.k = timer;
                            timer.schedule(new at1(this, 2), 0L, 500L);
                        }
                    }
                    if (mediaPlayerC.getCurrentPosition() > 0) {
                        NativeState nativeState = this.A;
                        NativeState nativeState2 = NativeState.Playing;
                        if (nativeState != nativeState2) {
                            l(nativeState2);
                        }
                    }
                }
            }
        } catch (Exception e) {
            az5.i(e);
            b();
        }
    }

    public final void j() {
        boolean z = this.n;
        CircleCountdownView circleCountdownView = this.f3226h;
        if (z) {
            if (circleCountdownView != null) {
                circleCountdownView.setImage(g00.a("iVBORw0KGgoAAAANSUhEUgAAAJAAAACQCAMAAADQmBKKAAAAwFBMVEUAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAALOy8QAAAAQHRSTlMAT5vPRxSr/1OTn4c4s9cYEMu/XwTDu3fbYwjvt+NA8wwg3/fHKOdLj/tbPDBv03+jl4sca2d7NCTrLINDr6dz72VdRQAAA8FJREFUeAHt2dWW6zgURdEd3GFmZqZi7O7//6rmW7ZiK2VHkYo8X0MreI5GENAiEAgEAoFAIBAIhSORcBSfRSzOf8VjOFMimUpncDFZ/i+XxzkKRZJkKYrLKJNKRZUq/xdJVKAONaoV1WlpNFtQ1qZaUYd23R5U9alUVOlTlBxATZVKRUMeG/WgpE61ojEF6i9SJaJWNKHTKAMF05lSUYgu+vMPLFrQxXJlpGhdLm/gsG3TxVZ/UbRLkrsejhX2bkkL3UVb/meZgLekQ0VrUb7P/43z8JZ0Ba1F67eia7i5qfFY01DRBO5uxxQte2aK2pCYFimaDc0UQaaSpCgyMFIEuT1FcZgowglbiu5MFOGU1ZJ27ZiBIpyUEIvC0F+E0+5pt3zQX4R3xGk3gfYivGOwo11TU5EPj23aPBVMFk0e4CJBuz0MFpHh2DvnT3YrBotIjjZweF7SZg5zRSQ5LsMhSZsslKV4XDSAK9kGXXiizRCKFnSouhdRVnRHmzQ8qzRrI0p4KZIO0VabllkFHuWLFPgukk+IJG1C8KhEqhXxl9EAoudzFv47UrGIbw6njv0ReFOjalGfb9YQlWlTgCdtqhatraISRK2x/w8Recmi0IkPaNp/kHpRCaIX/1sRL1s0hCBKy7LlP0i9aA9BgTYZfUHyohxEEVrKGoPkRTH5j/WtziBp0Vx+jt1rDZIVvcgHwZXeIElRHIIVLQe9QZKiEgQ9Wkp6gyRFOwg2vscrL1w0kv8TMtIYJC/KQXBDS1djkLxoqucVUijSH6RUtKZlpx6kXhTS8rVXKLqlJaUepF6UpOVaPUi9qErLncagmdeiPi2vGoOmHos2tIlpDILHojtautAZ5LEoS8tveoM8FbX6tNThSYPngLeikP9DB154DngpEq/RhjeFEc8A/0UHeDSN0D/4L1rBq0q92qdP8F00HkDNgqfAd9HvgM4i+C6KQmsR/BZ1Aa1F8Fv0B/QWwWdRrgC9RfBZNAD0FsFvETQX4bMV4bMV4bMV4bMV4bMV4bMV4bMV4ZMVtSHxyo8pKsLd/IkfU5SEm1iKFqNFy0c4VZpP5AcVNeEU2pE0XXQ3JsluAsdazRwtBosGq/19tIVjqyeSxovk7kl+pqIH8nMVxen01JxRlIQxT3So3jinyBqm8NjyvgI4ihYwpU9RceM6aaswpUO79l0FEIqMB73SMl4UZNvIAsak33KSefl+tIY5t22SnL2IOWJREia1Qvf3vRZcPE74r9QAn0TlNvvUiEcRCAQCgUAgEAgEdPgLbm7XQrhD8bcAAAAASUVORK5CYII="));
            }
        } else if (circleCountdownView != null) {
            circleCountdownView.setImage(g00.a("iVBORw0KGgoAAAANSUhEUgAAAJAAAACQCAMAAADQmBKKAAAAw1BMVEUAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAABAcKsgAAAAQXRSTlMABFeXn38wGNP/u0AMw8tP11+/3/eTOPNH+0tnc3fvb+tDi49TEKMcY8drKCCvFJt7qyQ047eHCCw8g89bp9vns9m2qsEAAAOSSURBVHgB7drVYuNKEEXR03YMJ0aBQXHAYWbm/P9PXZyZBimOHiTVQK9H4zZDFTzP8zzP8zzP83JQtfpSo4mfRqvNfy138HPo9vhNf4CfQYPaMFAQF9IUdSAtpm3UhSza5O+kmBb5O6nPtGgMOQNmmEwhp84MSQ0VUCuz1bGCQ62tM8MGSlebk+RwE67WVlbSNkq2xf8lO0jZbWQk7SmUaZvfxS3kS6pX00NuIct+SNdBNT08RLajmLakU0kP1/GJ40Pa5idV9JD4jBrR1u5W0UN8rkHbaRU9xAIbtM0q6CEWqSU0rZ+V30MstGMXnZffQyx2Qcu49B7iC5c09UvvIb7QbdN0UHYP8ZWrdRrmuyX3EIbDa2TYoalRcg9hIM/PkLZMw40qt8cJYtREynFCw6DcHjeIcfDF+W/L7UkFkRtw7c5pOCm1xw3KLprRcIfc1MFyxMXyBHEGx/06tfk9cmr1SRYRlFzDMaJhBzmFLCiIURe2BxrqyGfGwoK4B8chtTbyWS4wiI+wBTTsIpf1IoNC2O5jagPkwiKDOFjwBN2SCAphe6J2KBHEE1im1JJ7iaAGLLs0jCWChrA9UwskgngGy4jakUjQCiwNag2RoCdYZtTqIkGXsLxQ2xMJCmHpUAtFgtqwNKk9iwRFsJxQi0SCbmDZt46SCBrC8uA+mv5JfQpLjdqrSNAWLAfUzkWCBj/bR8c+LNvUNiSCItgOpb9+bMHSTah1JIIeYOnQsCsQ1IftgtozBIIC2G6pbQsEPStY1IRaDbm8FRm0AtsODS3k8lRg0C0WPGJvyGc3KizovQXbCQ1LyOn4uaigKRx3NATIS631JkUEPcGh3qlNulX/6bkNV42GUdV/C6d77iMaHqr94zy5+GJodljtaGG+iZT9mIaXSocvp/tIe6Vhfl/heGq4iQwdmraqHOApZGjd0DDZlx5xqpCmNfEh8IimNyU9Jg9omUovEjzGNJ1Kr1o8TmiKT4SXUXYSWi6E13UCp6enRBeasErbTUt05evskrZJE6igqI9sK3M6akAVRSNk6S7R1QCqKEqukKaCiK5ToJKig6ycN6aEXZRrFpPkzQ5c90dvTLtUKFv3pXExvYfrJWKGbQUh28yy9nOtwCcHENNj2voAciZM+diHILrWA4gSv3tc7/J3j61u5jTOIG5/zm/eN+7xM7i+4b/eAoWfRHf1I1wawPM8z/M8z/M872/KUtAsVj+VvQAAAABJRU5ErkJggg=="));
        }
    }

    public final void k() {
        int width = getWidth();
        int height = getHeight();
        if (width == 0 || height == 0 || !this.z || this.x == 0 || this.y == 0) {
            return;
        }
        this.z = false;
        TextureView textureView = this.j;
        if (textureView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = textureView.getLayoutParams();
        int i2 = this.x;
        int i3 = this.y;
        if (i2 > i3) {
            layoutParams.width = width;
            layoutParams.height = (width * i3) / i2;
        } else {
            layoutParams.width = (i2 * height) / i3;
            layoutParams.height = height;
        }
        textureView.setLayoutParams(layoutParams);
    }

    public final void l(NativeState nativeState) {
        this.A = nativeState;
        int i2 = gg6.$EnumSwitchMapping$0[nativeState.ordinal()];
        if (i2 == 1) {
            ImageView imageView = this.e;
            if (imageView != null) {
                imageView.setVisibility(0);
                imageView.bringToFront();
            }
            if (this.s) {
                TextureView textureView = this.j;
                if (textureView != null) {
                    textureView.setVisibility(4);
                }
                ProgressBar progressBar = this.f;
                if (progressBar != null) {
                    progressBar.setVisibility(4);
                }
                ImageView imageView2 = this.g;
                if (imageView2 != null) {
                    imageView2.setVisibility(4);
                }
                CircleCountdownView circleCountdownView = this.f3226h;
                if (circleCountdownView == null) {
                    return;
                }
                circleCountdownView.setVisibility(4);
                return;
            }
            return;
        }
        if (i2 == 2) {
            ImageView imageView3 = this.e;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
                imageView3.bringToFront();
            }
            if (this.s) {
                ProgressBar progressBar2 = this.f;
                if (progressBar2 != null) {
                    progressBar2.setVisibility(0);
                }
                ProgressBar progressBar3 = this.f;
                if (progressBar3 != null) {
                    progressBar3.bringToFront();
                }
                TextureView textureView2 = this.j;
                if (textureView2 != null) {
                    textureView2.setVisibility(4);
                }
                ImageView imageView4 = this.g;
                if (imageView4 != null) {
                    imageView4.setVisibility(4);
                }
                CircleCountdownView circleCountdownView2 = this.f3226h;
                if (circleCountdownView2 == null) {
                    return;
                }
                circleCountdownView2.setVisibility(4);
                return;
            }
            return;
        }
        if (i2 != 3) {
            if (i2 != 4) {
                return;
            }
            ImageView imageView5 = this.e;
            if (imageView5 != null) {
                imageView5.setVisibility(0);
                imageView5.bringToFront();
            }
            if (this.s) {
                ImageView imageView6 = this.g;
                if (imageView6 != null) {
                    imageView6.setVisibility(0);
                }
                ImageView imageView7 = this.g;
                if (imageView7 != null) {
                    imageView7.bringToFront();
                }
                TextureView textureView3 = this.j;
                if (textureView3 != null) {
                    textureView3.setVisibility(4);
                }
                ProgressBar progressBar4 = this.f;
                if (progressBar4 != null) {
                    progressBar4.setVisibility(4);
                }
                CircleCountdownView circleCountdownView3 = this.f3226h;
                if (circleCountdownView3 == null) {
                    return;
                }
                circleCountdownView3.setVisibility(4);
                return;
            }
            return;
        }
        ImageView imageView8 = this.e;
        if (imageView8 != null) {
            imageView8.setVisibility(4);
        }
        if (this.s) {
            TextureView textureView4 = this.j;
            if (textureView4 != null) {
                textureView4.setVisibility(0);
            }
            TextureView textureView5 = this.j;
            if (textureView5 != null) {
                textureView5.bringToFront();
            }
            CircleCountdownView circleCountdownView4 = this.f3226h;
            if (circleCountdownView4 != null) {
                circleCountdownView4.setVisibility(0);
            }
            CircleCountdownView circleCountdownView5 = this.f3226h;
            if (circleCountdownView5 != null) {
                circleCountdownView5.bringToFront();
            }
            j();
            ProgressBar progressBar5 = this.f;
            if (progressBar5 != null) {
                progressBar5.setVisibility(4);
            }
            ImageView imageView9 = this.g;
            if (imageView9 == null) {
                return;
            }
            imageView9.setVisibility(4);
        }
    }

    public final void m() {
        MediaPlayer mediaPlayer;
        if (!this.m) {
            h(TrackingEvent.complete);
            this.m = true;
            az5.d("MediaView: video finished");
        }
        Timer timer = this.k;
        if (timer != null) {
            timer.cancel();
        }
        this.k = null;
        f();
        if (e() && (mediaPlayer = this.f3227i) != null) {
            mediaPlayer.seekTo(0);
        }
        this.u = true;
    }

    public final void n(int i2, boolean z) {
        MediaPlayer mediaPlayer;
        az5.a(new kf3(i2, z));
        try {
            if (z) {
                m();
            } else {
                if (!e() || (mediaPlayer = this.f3227i) == null) {
                    return;
                }
                mediaPlayer.seekTo(i2);
            }
        } catch (Exception e) {
            az5.i(e);
        }
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        m();
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
        az5.d("MediaView: onError");
        b();
        return true;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        super.onLayout(z, i2, i3, i4, i5);
        k();
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i3);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(size, measuredWidth);
        } else if (mode != 1073741824) {
            size = measuredWidth;
        }
        int i4 = (int) (size * 0.5625f);
        if (mode2 != 1073741824 || size2 >= i4) {
            size2 = i4;
        } else {
            size = (int) (size2 * 1.7777778f);
        }
        if (Math.abs(size2 - measuredHeight) >= 2 || Math.abs(size - measuredWidth) >= 2) {
            getLayoutParams().width = size;
            getLayoutParams().height = size2;
        }
        super.onMeasure(i2, i3);
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        az5.d("MediaView: onPrepared");
        this.o = true;
        if (this.r) {
            i();
        } else {
            l(NativeState.Paused);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i2, int i3) {
        surfaceTexture.getClass();
        try {
            MediaPlayer mediaPlayerC = this.f3227i;
            if (mediaPlayerC == null) {
                mediaPlayerC = c();
            }
            mediaPlayerC.setSurface(new Surface(surfaceTexture));
            g();
        } catch (Exception e) {
            az5.i(e);
            l(NativeState.Image);
            this.s = false;
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        surfaceTexture.getClass();
        return false;
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i2, int i3) {
        surfaceTexture.getClass();
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        surfaceTexture.getClass();
    }

    @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
    public final void onVideoSizeChanged(MediaPlayer mediaPlayer, int i2, int i3) {
        this.x = i2;
        this.y = i3;
        this.z = true;
        k();
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i2) {
        if (i2 != 0) {
            f();
        } else if (this.r) {
            i();
        }
        super.onWindowVisibilityChanged(i2);
    }

    public final void setInitialized(boolean z) {
        this.isInitialized = z;
    }

    public final void setNativeAdObject(@NotNull b nativeAdObject) {
        Uri uri;
        String strA;
        String strC;
        nativeAdObject.getClass();
        c cVar = nativeAdObject.a;
        cVar.getClass();
        this.nativeData = nativeAdObject;
        this.nativeMediaData = nativeAdObject;
        this.nativeInteractor = nativeAdObject;
        final int i2 = 1;
        if (nativeAdObject.m != null || (((strA = nativeAdObject.a()) != null && !StringsKt.V(strA)) || ((strC = nativeAdObject.c()) != null && !StringsKt.V(strC)))) {
            this.s = true;
        }
        if (!this.isInitialized) {
            this.isInitialized = true;
            ImageView imageView = new ImageView(getContext());
            imageView.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            imageView.setAdjustViewBounds(true);
            this.e = imageView;
            addView(imageView);
            if (this.s) {
                Context context = getContext();
                Handler handler = rya.a;
                int iC = m96.c(50.0f * context.getResources().getDisplayMetrics().density);
                ProgressBar progressBar = new ProgressBar(getContext(), null, R.attr.progressBarStyleLarge);
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(iC, iC);
                layoutParams.addRule(13, -1);
                progressBar.setLayoutParams(layoutParams);
                Integer numE = x20.E("#6b000000");
                if (numE != null) {
                    progressBar.setBackgroundColor(numE.intValue());
                }
                progressBar.setVisibility(4);
                this.f = progressBar;
                addView(progressBar);
                ImageView imageView2 = new ImageView(getContext());
                imageView2.setImageResource(R.drawable.ic_media_play);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(iC, iC);
                layoutParams2.addRule(13, -1);
                imageView2.setLayoutParams(layoutParams2);
                final int i3 = 0;
                imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: fg6
                    public final /* synthetic */ MediaView b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i4 = i3;
                        MediaView mediaView = this.b;
                        switch (i4) {
                            case 0:
                                int i5 = MediaView.C;
                                mediaView.r = true;
                                mediaView.i();
                                break;
                            default:
                                int i6 = MediaView.C;
                                if (mediaView.e()) {
                                    boolean z = mediaView.n;
                                    MediaPlayer mediaPlayer = mediaView.f3227i;
                                    if (z) {
                                        if (mediaPlayer != null) {
                                            mediaPlayer.setVolume(1.0f, 1.0f);
                                        }
                                        mediaView.n = false;
                                    } else {
                                        if (mediaPlayer != null) {
                                            mediaPlayer.setVolume(0.0f, 0.0f);
                                        }
                                        mediaView.n = true;
                                    }
                                    mediaView.j();
                                }
                                break;
                        }
                    }
                });
                imageView2.setVisibility(4);
                this.g = imageView2;
                addView(imageView2);
                TextureView textureView = new TextureView(getContext());
                textureView.setSurfaceTextureListener(this);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams3.addRule(13);
                textureView.setLayoutParams(layoutParams3);
                textureView.setOnClickListener(new zo0(5, this, textureView));
                this.j = textureView;
                addView(textureView);
                Context context2 = getContext();
                float f = context2.getResources().getDisplayMetrics().density;
                int iC2 = m96.c(40.0f * f);
                int iC3 = m96.c(8.0f * f);
                CircleCountdownView circleCountdownView = new CircleCountdownView(context2);
                int i4 = g00.a;
                int i5 = g00.b;
                circleCountdownView.c = i4;
                circleCountdownView.d = i5;
                circleCountdownView.b();
                circleCountdownView.setPadding(iC3, iC3, iC3, iC3);
                RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(iC2, iC2);
                layoutParams4.addRule(9);
                layoutParams4.addRule(10);
                circleCountdownView.setLayoutParams(layoutParams4);
                circleCountdownView.setOnClickListener(new View.OnClickListener(this) { // from class: fg6
                    public final /* synthetic */ MediaView b;

                    {
                        this.b = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i6 = i2;
                        MediaView mediaView = this.b;
                        switch (i6) {
                            case 0:
                                int i7 = MediaView.C;
                                mediaView.r = true;
                                mediaView.i();
                                break;
                            default:
                                int i8 = MediaView.C;
                                if (mediaView.e()) {
                                    boolean z = mediaView.n;
                                    MediaPlayer mediaPlayer = mediaView.f3227i;
                                    if (z) {
                                        if (mediaPlayer != null) {
                                            mediaPlayer.setVolume(1.0f, 1.0f);
                                        }
                                        mediaView.n = false;
                                    } else {
                                        if (mediaPlayer != null) {
                                            mediaPlayer.setVolume(0.0f, 0.0f);
                                        }
                                        mediaView.n = true;
                                    }
                                    mediaView.j();
                                }
                                break;
                        }
                    }
                });
                this.f3226h = circleCountdownView;
                j();
                addView(circleCountdownView);
                c();
                ew6 ew6Var = this.nativeData;
                lw6 lw6Var = this.nativeMediaData;
                String path = (lw6Var == null || (uri = ((b) lw6Var).m) == null) ? null : uri.getPath();
                if (path != null && new File(path).exists()) {
                    this.r = true;
                } else if (ew6Var != null) {
                    l(NativeState.Loading);
                    String strA2 = ew6Var.a();
                    String strC2 = ew6Var.c();
                    if (strA2 != null && !StringsKt.V(strA2)) {
                        qo0.b().execute(new io.bidmachine.nativead.tasks.c(cVar, getRepository(), new gb6(this), strA2));
                    } else if (strC2 != null && !StringsKt.V(strC2)) {
                        fo4 fo4Var = new fo4(this);
                        Context context3 = getContext();
                        context3.getClass();
                        qo0.b().execute(new io.bidmachine.nativead.tasks.b(context3, cVar, getRepository(), fo4Var, strC2));
                    }
                }
            } else {
                l(NativeState.Image);
            }
        }
        lw6 lw6Var2 = this.nativeMediaData;
        ImageView imageView3 = this.e;
        if (lw6Var2 == null || imageView3 == null) {
            return;
        }
        Context context4 = getContext();
        b bVar = (b) lw6Var2;
        ImageDataImpl imageDataImpl = bVar.l;
        Uri localUri = imageDataImpl != null ? imageDataImpl.getLocalUri() : null;
        ImageDataImpl imageDataImpl2 = bVar.l;
        gf8.u(context4, imageView3, localUri, imageDataImpl2 != null ? imageDataImpl2.getImage() : null);
    }

    public final void setNativeData(@Nullable ew6 ew6Var) {
        this.nativeData = ew6Var;
    }

    public final void setNativeInteractor(@Nullable gw6 gw6Var) {
        this.nativeInteractor = gw6Var;
    }

    public final void setNativeMediaData(@Nullable lw6 lw6Var) {
        this.nativeMediaData = lw6Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, 8);
        context.getClass();
    }
}
