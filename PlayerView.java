package io.bidmachine.media3.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.newleaf.app.android.victor.R;
import defpackage.bxb;
import defpackage.e4b;
import defpackage.ex7;
import defpackage.ez7;
import defpackage.gz7;
import defpackage.hb3;
import defpackage.hz7;
import defpackage.iz7;
import defpackage.jy7;
import defpackage.jya;
import defpackage.kd4;
import defpackage.l2c;
import defpackage.lf3;
import defpackage.lp;
import defpackage.nx7;
import defpackage.pq1;
import defpackage.pv5;
import defpackage.q5b;
import defpackage.rf3;
import defpackage.sz;
import defpackage.tc7;
import defpackage.te6;
import defpackage.uu7;
import defpackage.uw7;
import defpackage.ve8;
import defpackage.wha;
import defpackage.wt9;
import io.bidmachine.media3.exoplayer.ExoPlaybackException;
import io.bidmachine.media3.exoplayer.ExoPlayer;
import io.bidmachine.media3.exoplayer.image.ImageOutput;
import io.bidmachine.media3.exoplayer.video.VideoDecoderGLSurfaceView;
import io.bidmachine.media3.exoplayer.video.spherical.SphericalGLSurfaceView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class PlayerView extends FrameLayout {
    public static final /* synthetic */ int G = 0;
    public CharSequence A;
    public int B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public final ez7 a;
    public final AspectRatioFrameLayout b;
    public final View c;
    public final View d;
    public final boolean e;
    public final iz7 f;
    public final ImageView g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ImageView f3218h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SubtitleView f3219i;
    public final View j;
    public final TextView k;
    public final PlayerControlView l;
    public final FrameLayout m;
    public final FrameLayout n;
    public final Handler o;
    public final Class p;
    public final Method q;
    public final Object r;
    public uu7 s;
    public boolean t;
    public ex7 u;
    public int v;
    public int w;
    public Drawable x;
    public int y;
    public boolean z;

    /* JADX WARN: Multi-variable type inference failed */
    public PlayerView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        int i3;
        int i4;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z5;
        boolean z6;
        int i11;
        boolean z7;
        Class<ExoPlayer> cls;
        Object objNewProxyInstance;
        Method method;
        int i12;
        super(context, attributeSet, i2);
        ez7 ez7Var = new ez7(this);
        this.a = ez7Var;
        this.o = new Handler(Looper.getMainLooper());
        if (isInEditMode()) {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = false;
            this.f = null;
            this.g = null;
            this.f3218h = null;
            this.f3219i = null;
            this.j = null;
            this.k = null;
            this.l = null;
            this.m = null;
            this.n = null;
            this.p = null;
            this.q = null;
            this.r = null;
            ImageView imageView = new ImageView(context);
            if (jya.a >= 23) {
                Resources resources = getResources();
                imageView.setImageDrawable(resources.getDrawable(2131231403, context.getTheme()));
                imageView.setBackgroundColor(resources.getColor(R.color.exo_edit_mode_background_color, null));
            } else {
                Resources resources2 = getResources();
                imageView.setImageDrawable(resources2.getDrawable(2131231403, context.getTheme()));
                imageView.setBackgroundColor(resources2.getColor(R.color.exo_edit_mode_background_color));
            }
            addView(imageView);
            return;
        }
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, ve8.e, i2, 0);
            try {
                boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(42);
                int color = typedArrayObtainStyledAttributes.getColor(42, 0);
                int resourceId = typedArrayObtainStyledAttributes.getResourceId(22, R.layout.bm_exo_player_view);
                boolean z8 = typedArrayObtainStyledAttributes.getBoolean(49, true);
                int i13 = typedArrayObtainStyledAttributes.getInt(3, 1);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(9, 0);
                int i14 = typedArrayObtainStyledAttributes.getInt(15, 0);
                boolean z9 = typedArrayObtainStyledAttributes.getBoolean(50, true);
                int i15 = typedArrayObtainStyledAttributes.getInt(45, 1);
                int i16 = typedArrayObtainStyledAttributes.getInt(28, 0);
                z = z9;
                i3 = typedArrayObtainStyledAttributes.getInt(38, 5000);
                boolean z10 = typedArrayObtainStyledAttributes.getBoolean(14, true);
                boolean z11 = typedArrayObtainStyledAttributes.getBoolean(4, true);
                int integer = typedArrayObtainStyledAttributes.getInteger(35, 0);
                this.z = typedArrayObtainStyledAttributes.getBoolean(16, this.z);
                boolean z12 = typedArrayObtainStyledAttributes.getBoolean(13, true);
                typedArrayObtainStyledAttributes.recycle();
                z4 = z12;
                z2 = z10;
                z6 = z8;
                i10 = color;
                i4 = resourceId;
                i6 = resourceId2;
                i8 = i16;
                z3 = z11;
                i5 = integer;
                i11 = i13;
                z5 = zHasValue;
                i9 = i15;
                i7 = i14;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i3 = 5000;
            i4 = R.layout.bm_exo_player_view;
            z = true;
            z2 = true;
            z3 = true;
            z4 = true;
            i5 = 0;
            i6 = 0;
            i7 = 0;
            i8 = 0;
            i9 = 1;
            i10 = 0;
            z5 = false;
            z6 = true;
            i11 = 1;
        }
        LayoutInflater.from(context).inflate(i4, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(R.id.exo_content_frame);
        this.b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setResizeMode(i8);
        }
        View viewFindViewById = findViewById(R.id.exo_shutter);
        this.c = viewFindViewById;
        if (viewFindViewById != null && z5) {
            viewFindViewById.setBackgroundColor(i10);
        }
        if (aspectRatioFrameLayout == null || i9 == 0) {
            this.d = null;
            z7 = false;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i9 != 2) {
                if (i9 == 3) {
                    try {
                        int i17 = SphericalGLSurfaceView.l;
                        this.d = (View) SphericalGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                        z7 = true;
                    } catch (Exception e) {
                        l2c.q("spherical_gl_surface_view requires an ExoPlayer dependency", e);
                        throw 0;
                    }
                } else if (i9 != 4) {
                    SurfaceView surfaceView = new SurfaceView(context);
                    if (jya.a >= 34) {
                        lp.k(surfaceView);
                    }
                    this.d = surfaceView;
                } else {
                    try {
                        int i18 = VideoDecoderGLSurfaceView.b;
                        this.d = (View) VideoDecoderGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                    } catch (Exception e2) {
                        l2c.q("video_decoder_gl_surface_view requires an ExoPlayer dependency", e2);
                        throw 0;
                    }
                }
                this.d.setLayoutParams(layoutParams);
                this.d.setOnClickListener(ez7Var);
                this.d.setClickable(false);
                aspectRatioFrameLayout.addView(this.d, 0);
            } else {
                this.d = new TextureView(context);
            }
            z7 = false;
            this.d.setLayoutParams(layoutParams);
            this.d.setOnClickListener(ez7Var);
            this.d.setClickable(false);
            aspectRatioFrameLayout.addView(this.d, 0);
        }
        this.e = z7;
        this.f = jya.a == 34 ? new iz7() : null;
        this.m = (FrameLayout) findViewById(R.id.exo_ad_overlay);
        this.n = (FrameLayout) findViewById(R.id.exo_overlay);
        this.g = (ImageView) findViewById(R.id.exo_image);
        this.w = i7;
        try {
            cls = ExoPlayer.class;
            method = cls.getMethod("setImageOutput", ImageOutput.class);
            objNewProxyInstance = Proxy.newProxyInstance(ImageOutput.class.getClassLoader(), new Class[]{ImageOutput.class}, new tc7(this, 1));
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            cls = null;
            objNewProxyInstance = null;
            method = null;
        }
        this.p = cls;
        this.q = method;
        this.r = objNewProxyInstance;
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_artwork);
        this.f3218h = imageView2;
        this.v = (!z6 || i11 == 0 || imageView2 == null) ? 0 : i11;
        if (i6 != 0) {
            this.x = pq1.getDrawable(getContext(), i6);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(R.id.exo_subtitles);
        this.f3219i = subtitleView;
        if (subtitleView != null) {
            subtitleView.a();
            subtitleView.b();
        }
        View viewFindViewById2 = findViewById(R.id.exo_buffering);
        this.j = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.y = i5;
        TextView textView = (TextView) findViewById(R.id.exo_error_message);
        this.k = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        PlayerControlView playerControlView = (PlayerControlView) findViewById(R.id.exo_controller);
        View viewFindViewById3 = findViewById(R.id.exo_controller_placeholder);
        if (playerControlView != null) {
            this.l = playerControlView;
            i12 = 0;
        } else if (viewFindViewById3 != null) {
            i12 = 0;
            PlayerControlView playerControlView2 = new PlayerControlView(context, null, 0, attributeSet);
            this.l = playerControlView2;
            playerControlView2.setId(R.id.exo_controller);
            playerControlView2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(playerControlView2, iIndexOfChild);
        } else {
            i12 = 0;
            this.l = null;
        }
        PlayerControlView playerControlView3 = this.l;
        this.B = playerControlView3 != null ? i3 : i12;
        this.E = z2;
        this.C = z3;
        this.D = z4;
        this.t = (!z || playerControlView3 == null) ? i12 : 1;
        if (playerControlView3 != null) {
            nx7 nx7Var = playerControlView3.a;
            int i19 = nx7Var.t;
            if (i19 != 3 && i19 != 2) {
                nx7Var.h();
                nx7Var.k(2);
            }
            PlayerControlView playerControlView4 = this.l;
            ez7 ez7Var2 = this.a;
            playerControlView4.getClass();
            ez7Var2.getClass();
            playerControlView4.d.add(ez7Var2);
        }
        if (z) {
            setClickable(true);
        }
        l();
    }

    public static void a(PlayerView playerView, Bitmap bitmap) {
        playerView.setImage(new BitmapDrawable(playerView.getResources(), bitmap));
        uu7 uu7Var = playerView.s;
        if (uu7Var != null) {
            rf3 rf3Var = (rf3) uu7Var;
            if (rf3Var.s(30) && rf3Var.l().a(2)) {
                return;
            }
        }
        ImageView imageView = playerView.g;
        if (imageView != null) {
            imageView.setVisibility(0);
            playerView.o();
        }
        View view = playerView.c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    private void setImage(Drawable drawable) {
        ImageView imageView = this.g;
        if (imageView == null) {
            return;
        }
        imageView.setImageDrawable(drawable);
        o();
    }

    private void setImageOutput(uu7 uu7Var) {
        Class cls = this.p;
        if (cls == null || !cls.isAssignableFrom(uu7Var.getClass())) {
            return;
        }
        try {
            Method method = this.q;
            method.getClass();
            Object obj = this.r;
            obj.getClass();
            method.invoke(uu7Var, obj);
        } catch (IllegalAccessException | InvocationTargetException e) {
            kd4.k(e);
        }
    }

    public final boolean b() {
        uu7 uu7Var = this.s;
        if (uu7Var == null || this.r == null) {
            return false;
        }
        rf3 rf3Var = (rf3) uu7Var;
        return rf3Var.s(30) && rf3Var.l().a(4);
    }

    public final void c() {
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setVisibility(4);
        }
        if (imageView != null) {
            imageView.setImageResource(android.R.color.transparent);
        }
    }

    public final boolean d() {
        uu7 uu7Var = this.s;
        return uu7Var != null && ((rf3) uu7Var).s(16) && ((rf3) this.s).v() && ((rf3) this.s).o();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        iz7 iz7Var;
        super.dispatchDraw(canvas);
        if (jya.a == 34 && (iz7Var = this.f) != null && this.F) {
            iz7Var.b();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        uu7 uu7Var = this.s;
        if (uu7Var != null && ((rf3) uu7Var).s(16) && ((rf3) this.s).v()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int keyCode = keyEvent.getKeyCode();
        boolean z = keyCode == 19 || keyCode == 270 || keyCode == 22 || keyCode == 271 || keyCode == 20 || keyCode == 269 || keyCode == 21 || keyCode == 268 || keyCode == 23;
        PlayerControlView playerControlView = this.l;
        if (z && p() && !playerControlView.g()) {
            e(true);
            return true;
        }
        if ((p() && playerControlView.c(keyEvent)) || super.dispatchKeyEvent(keyEvent)) {
            e(true);
            return true;
        }
        if (z && p()) {
            e(true);
        }
        return false;
    }

    public final void e(boolean z) {
        if (!(d() && this.D) && p()) {
            PlayerControlView playerControlView = this.l;
            boolean z2 = playerControlView.g() && playerControlView.getShowTimeoutMs() <= 0;
            boolean zG = g();
            if (z || z2 || zG) {
                h(zG);
            }
        }
    }

    public final boolean f(Drawable drawable) {
        ImageView imageView = this.f3218h;
        if (imageView != null && drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float width = intrinsicWidth / intrinsicHeight;
                ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
                if (this.v == 2) {
                    width = getWidth() / getHeight();
                    scaleType = ImageView.ScaleType.CENTER_CROP;
                }
                AspectRatioFrameLayout aspectRatioFrameLayout = this.b;
                if (aspectRatioFrameLayout != null) {
                    aspectRatioFrameLayout.setAspectRatio(width);
                }
                imageView.setScaleType(scaleType);
                imageView.setImageDrawable(drawable);
                imageView.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    public final boolean g() {
        uu7 uu7Var = this.s;
        if (uu7Var == null) {
            return true;
        }
        int iP = ((rf3) uu7Var).p();
        if (!this.C) {
            return false;
        }
        if (((rf3) this.s).s(17) && ((rf3) this.s).k().p()) {
            return false;
        }
        if (iP != 1 && iP != 4) {
            uu7 uu7Var2 = this.s;
            uu7Var2.getClass();
            if (((rf3) uu7Var2).o()) {
                return false;
            }
        }
        return true;
    }

    public List<wt9> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        int i2 = 3;
        FrameLayout frameLayout = this.n;
        if (frameLayout != null) {
            arrayList.add(new wt9(frameLayout, i2));
        }
        PlayerControlView playerControlView = this.l;
        if (playerControlView != null) {
            arrayList.add(new wt9(playerControlView, i2));
        }
        return ImmutableList.copyOf((Collection) arrayList);
    }

    public ViewGroup getAdViewGroup() {
        FrameLayout frameLayout = this.m;
        bxb.o(frameLayout, "exo_ad_overlay must be present for ad playback");
        return frameLayout;
    }

    public int getArtworkDisplayMode() {
        return this.v;
    }

    public boolean getControllerAutoShow() {
        return this.C;
    }

    public boolean getControllerHideOnTouch() {
        return this.E;
    }

    public int getControllerShowTimeoutMs() {
        return this.B;
    }

    @Nullable
    public Drawable getDefaultArtwork() {
        return this.x;
    }

    public int getImageDisplayMode() {
        return this.w;
    }

    @Nullable
    public FrameLayout getOverlayFrameLayout() {
        return this.n;
    }

    @Nullable
    public uu7 getPlayer() {
        return this.s;
    }

    public int getResizeMode() {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.b;
        bxb.n(aspectRatioFrameLayout);
        return aspectRatioFrameLayout.getResizeMode();
    }

    @Nullable
    public SubtitleView getSubtitleView() {
        return this.f3219i;
    }

    @Deprecated
    public boolean getUseArtwork() {
        return this.v != 0;
    }

    public boolean getUseController() {
        return this.t;
    }

    @Nullable
    public View getVideoSurfaceView() {
        return this.d;
    }

    public final void h(boolean z) {
        if (p()) {
            int i2 = z ? 0 : this.B;
            PlayerControlView playerControlView = this.l;
            playerControlView.setShowTimeoutMs(i2);
            nx7 nx7Var = playerControlView.a;
            PlayerControlView playerControlView2 = (PlayerControlView) nx7Var.x;
            if (!playerControlView2.h()) {
                playerControlView2.setVisibility(0);
                playerControlView2.i();
                ImageView imageView = playerControlView2.o;
                if (imageView != null) {
                    imageView.requestFocus();
                }
            }
            nx7Var.n();
        }
    }

    public final void i() {
        if (!p() || this.s == null) {
            return;
        }
        PlayerControlView playerControlView = this.l;
        if (!playerControlView.g()) {
            e(true);
        } else if (this.E) {
            playerControlView.f();
        }
    }

    public final void j() {
        q5b q5bVar;
        uu7 uu7Var = this.s;
        if (uu7Var != null) {
            rf3 rf3Var = (rf3) uu7Var;
            rf3Var.S();
            q5bVar = rf3Var.f0;
        } else {
            q5bVar = q5b.d;
        }
        int i2 = q5bVar.a;
        int i3 = q5bVar.b;
        float f = this.e ? 0.0f : (i3 == 0 || i2 == 0) ? 0.0f : (i2 * q5bVar.c) / i3;
        AspectRatioFrameLayout aspectRatioFrameLayout = this.b;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    public final void k() {
        boolean z;
        View view = this.j;
        if (view != null) {
            uu7 uu7Var = this.s;
            if (uu7Var == null || ((rf3) uu7Var).p() != 2) {
                z = false;
            } else {
                int i2 = this.y;
                z = true;
                if (i2 != 2 && (i2 != 1 || !((rf3) this.s).o())) {
                    z = false;
                }
            }
            view.setVisibility(z ? 0 : 8);
        }
    }

    public final void l() {
        PlayerControlView playerControlView = this.l;
        if (playerControlView == null || !this.t) {
            setContentDescription(null);
        } else if (playerControlView.g()) {
            setContentDescription(this.E ? getResources().getString(R.string.exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(R.string.exo_controls_show));
        }
    }

    public final void m() {
        TextView textView = this.k;
        if (textView != null) {
            CharSequence charSequence = this.A;
            if (charSequence != null) {
                textView.setText(charSequence);
                textView.setVisibility(0);
                return;
            }
            uu7 uu7Var = this.s;
            if (uu7Var != null) {
                rf3 rf3Var = (rf3) uu7Var;
                rf3Var.S();
                ExoPlaybackException exoPlaybackException = rf3Var.h0.f;
            }
            textView.setVisibility(8);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:9:0x001f  */
    public final void n(boolean z) {
        boolean z2;
        boolean z3;
        Drawable drawable;
        uu7 uu7Var = this.s;
        boolean zF = false;
        if (uu7Var != null) {
            rf3 rf3Var = (rf3) uu7Var;
            if (!rf3Var.s(30) || rf3Var.l().a.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
        } else {
            z2 = false;
        }
        boolean z4 = this.z;
        ImageView imageView = this.f3218h;
        View view = this.c;
        if (!z4 && (!z2 || z)) {
            if (imageView != null) {
                imageView.setImageResource(android.R.color.transparent);
                imageView.setVisibility(4);
            }
            if (view != null) {
                view.setVisibility(0);
            }
            c();
        }
        if (z2) {
            uu7 uu7Var2 = this.s;
            if (uu7Var2 != null) {
                rf3 rf3Var2 = (rf3) uu7Var2;
                if (rf3Var2.s(30) && rf3Var2.l().a(2)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
            } else {
                z3 = false;
            }
            boolean zB = b();
            if (!z3 && !zB) {
                if (view != null) {
                    view.setVisibility(0);
                }
                c();
            }
            ImageView imageView2 = this.g;
            boolean z5 = (view == null || view.getVisibility() != 4 || imageView2 == null || (drawable = imageView2.getDrawable()) == null || drawable.getAlpha() == 0) ? false : true;
            if (zB && !z3 && z5) {
                if (view != null) {
                    view.setVisibility(0);
                }
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                    o();
                }
            } else if (z3 && !zB && z5) {
                c();
            }
            if (!z3 && !zB && this.v != 0) {
                bxb.n(imageView);
                if (uu7Var != null) {
                    rf3 rf3Var3 = (rf3) uu7Var;
                    if (rf3Var3.s(18)) {
                        rf3Var3.S();
                        byte[] bArr = rf3Var3.P.f;
                        if (bArr != null) {
                            zF = f(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
                        }
                    }
                }
                if (zF || f(this.x)) {
                    return;
                }
            }
            if (imageView != null) {
                imageView.setImageResource(android.R.color.transparent);
                imageView.setVisibility(4);
            }
        }
    }

    public final void o() {
        Drawable drawable;
        AspectRatioFrameLayout aspectRatioFrameLayout;
        ImageView imageView = this.g;
        if (imageView == null || (drawable = imageView.getDrawable()) == null) {
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth <= 0 || intrinsicHeight <= 0) {
            return;
        }
        float width = intrinsicWidth / intrinsicHeight;
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        if (this.w == 1) {
            width = getWidth() / getHeight();
            scaleType = ImageView.ScaleType.CENTER_CROP;
        }
        if (imageView.getVisibility() == 0 && (aspectRatioFrameLayout = this.b) != null) {
            aspectRatioFrameLayout.setAspectRatio(width);
        }
        imageView.setScaleType(scaleType);
    }

    @Override // android.view.View
    public final boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!p() || this.s == null) {
            return false;
        }
        e(true);
        return true;
    }

    public final boolean p() {
        if (!this.t) {
            return false;
        }
        bxb.n(this.l);
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        i();
        return super.performClick();
    }

    public void setArtworkDisplayMode(int i2) {
        bxb.m(i2 == 0 || this.f3218h != null);
        if (this.v != i2) {
            this.v = i2;
            n(false);
        }
    }

    public void setAspectRatioListener(@Nullable sz szVar) {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.b;
        bxb.n(aspectRatioFrameLayout);
        aspectRatioFrameLayout.setAspectRatioListener(szVar);
    }

    public void setControllerAnimationEnabled(boolean z) {
        PlayerControlView playerControlView = this.l;
        bxb.n(playerControlView);
        playerControlView.setAnimationEnabled(z);
    }

    public void setControllerAutoShow(boolean z) {
        this.C = z;
    }

    public void setControllerHideDuringAds(boolean z) {
        this.D = z;
    }

    public void setControllerHideOnTouch(boolean z) {
        bxb.n(this.l);
        this.E = z;
        l();
    }

    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(@Nullable uw7 uw7Var) {
        PlayerControlView playerControlView = this.l;
        bxb.n(playerControlView);
        playerControlView.setOnFullScreenModeChangedListener(uw7Var);
    }

    public void setControllerShowTimeoutMs(int i2) {
        PlayerControlView playerControlView = this.l;
        bxb.n(playerControlView);
        this.B = i2;
        if (playerControlView.g()) {
            h(g());
        }
    }

    @Deprecated
    public void setControllerVisibilityListener(@Nullable ex7 ex7Var) {
        PlayerControlView playerControlView = this.l;
        bxb.n(playerControlView);
        CopyOnWriteArrayList copyOnWriteArrayList = playerControlView.d;
        ex7 ex7Var2 = this.u;
        if (ex7Var2 == ex7Var) {
            return;
        }
        if (ex7Var2 != null) {
            copyOnWriteArrayList.remove(ex7Var2);
        }
        this.u = ex7Var;
        if (ex7Var != null) {
            copyOnWriteArrayList.add(ex7Var);
            setControllerVisibilityListener((gz7) null);
        }
    }

    public void setCustomErrorMessage(@Nullable CharSequence charSequence) {
        bxb.m(this.k != null);
        this.A = charSequence;
        m();
    }

    public void setDefaultArtwork(@Nullable Drawable drawable) {
        if (this.x != drawable) {
            this.x = drawable;
            n(false);
        }
    }

    public void setEnableComposeSurfaceSyncWorkaround(boolean z) {
        this.F = z;
    }

    public void setErrorMessageProvider(@Nullable hb3 hb3Var) {
        if (hb3Var != null) {
            m();
        }
    }

    public void setFullscreenButtonClickListener(@Nullable hz7 hz7Var) {
        PlayerControlView playerControlView = this.l;
        bxb.n(playerControlView);
        playerControlView.setOnFullScreenModeChangedListener(this.a);
    }

    public void setFullscreenButtonState(boolean z) {
        PlayerControlView playerControlView = this.l;
        bxb.n(playerControlView);
        playerControlView.k(z);
    }

    public void setImageDisplayMode(int i2) {
        bxb.m(this.g != null);
        if (this.w != i2) {
            this.w = i2;
            o();
        }
    }

    public void setKeepContentOnPlayerReset(boolean z) {
        if (this.z != z) {
            this.z = z;
            n(false);
        }
    }

    /* JADX WARN: Code duplicated, block: B:97:0x01d7  */
    /* JADX WARN: Multi-variable type inference failed */
    public void setPlayer(@Nullable uu7 uu7Var) {
        boolean z = true;
        bxb.m(Looper.myLooper() == Looper.getMainLooper());
        bxb.h(uu7Var == null || ((rf3) uu7Var).t == Looper.getMainLooper());
        uu7 uu7Var2 = this.s;
        if (uu7Var2 == uu7Var) {
            return;
        }
        View view = this.d;
        ez7 ez7Var = this.a;
        if (uu7Var2 != null) {
            rf3 rf3Var = (rf3) uu7Var2;
            rf3Var.B(ez7Var);
            if (rf3Var.s(27)) {
                if (view instanceof TextureView) {
                    TextureView textureView = (TextureView) view;
                    rf3Var.S();
                    if (textureView == rf3Var.V) {
                        rf3Var.b();
                    }
                } else if (view instanceof SurfaceView) {
                    rf3Var.S();
                    SurfaceHolder holder = ((SurfaceView) view).getHolder();
                    rf3Var.S();
                    if (holder != null && holder == rf3Var.S) {
                        rf3Var.b();
                    }
                }
            }
            Class cls = this.p;
            if (cls != null && cls.isAssignableFrom(uu7Var2.getClass())) {
                try {
                    Method method = this.q;
                    method.getClass();
                    method.invoke(uu7Var2, null);
                } catch (IllegalAccessException | InvocationTargetException e) {
                    kd4.k(e);
                    return;
                }
            }
        }
        SubtitleView subtitleView = this.f3219i;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.s = uu7Var;
        boolean zP = p();
        PlayerControlView playerControlView = this.l;
        if (zP) {
            playerControlView.setPlayer(uu7Var);
        }
        k();
        m();
        n(true);
        if (uu7Var == null) {
            if (playerControlView != null) {
                playerControlView.f();
                return;
            }
            return;
        }
        rf3 rf3Var2 = (rf3) uu7Var;
        lf3 lf3Var = rf3Var2.z;
        if (rf3Var2.s(27)) {
            if (view instanceof TextureView) {
                TextureView textureView2 = (TextureView) view;
                rf3Var2.S();
                rf3Var2.C();
                rf3Var2.V = textureView2;
                if (textureView2.getSurfaceTextureListener() != null) {
                    te6.J0("Replacing existing SurfaceTextureListener.");
                }
                textureView2.setSurfaceTextureListener(lf3Var);
                SurfaceTexture surfaceTexture = textureView2.isAvailable() ? textureView2.getSurfaceTexture() : null;
                if (surfaceTexture == null) {
                    rf3Var2.M(null);
                    rf3Var2.z(0, 0);
                } else {
                    Surface surface = new Surface(surfaceTexture);
                    rf3Var2.M(surface);
                    rf3Var2.R = surface;
                    rf3Var2.z(textureView2.getWidth(), textureView2.getHeight());
                }
            } else if (view instanceof SurfaceView) {
                SurfaceView surfaceView = (SurfaceView) view;
                rf3Var2.S();
                if (surfaceView instanceof e4b) {
                    rf3Var2.C();
                    rf3Var2.M(surfaceView);
                    rf3Var2.H(surfaceView.getHolder());
                } else if (surfaceView instanceof SphericalGLSurfaceView) {
                    rf3Var2.C();
                    rf3Var2.T = (SphericalGLSurfaceView) surfaceView;
                    jy7 jy7VarC = rf3Var2.c(rf3Var2.A);
                    bxb.m(!jy7VarC.f);
                    jy7VarC.c = 10000;
                    SphericalGLSurfaceView sphericalGLSurfaceView = rf3Var2.T;
                    bxb.m(!jy7VarC.f);
                    jy7VarC.d = sphericalGLSurfaceView;
                    jy7VarC.b();
                    rf3Var2.T.a.add(lf3Var);
                    rf3Var2.M(rf3Var2.T.getVideoSurface());
                    rf3Var2.H(surfaceView.getHolder());
                } else {
                    SurfaceHolder holder2 = surfaceView.getHolder();
                    rf3Var2.S();
                    if (holder2 == null) {
                        rf3Var2.b();
                    } else {
                        rf3Var2.C();
                        rf3Var2.U = true;
                        rf3Var2.S = holder2;
                        holder2.addCallback(lf3Var);
                        Surface surface2 = holder2.getSurface();
                        if (surface2 == null || !surface2.isValid()) {
                            rf3Var2.M(null);
                            rf3Var2.z(0, 0);
                        } else {
                            rf3Var2.M(surface2);
                            Rect surfaceFrame = holder2.getSurfaceFrame();
                            rf3Var2.z(surfaceFrame.width(), surfaceFrame.height());
                        }
                    }
                }
            }
            if (rf3Var2.s(30)) {
                ImmutableList immutableList = rf3Var2.l().a;
                int i2 = 0;
                loop0: while (true) {
                    if (i2 >= immutableList.size()) {
                        z = false;
                        break;
                    }
                    if (((wha) immutableList.get(i2)).b.c == 2) {
                        wha whaVar = (wha) immutableList.get(i2);
                        for (int i3 = 0; i3 < whaVar.d.length; i3++) {
                            if (whaVar.a(i3)) {
                                break loop0;
                            }
                        }
                    }
                    i2++;
                }
                if (z) {
                    j();
                }
            } else {
                j();
            }
        }
        if (subtitleView != null && rf3Var2.s(28)) {
            rf3Var2.S();
            subtitleView.setCues(rf3Var2.b0.a);
        }
        pv5 pv5Var = rf3Var2.m;
        ez7Var.getClass();
        pv5Var.a(ez7Var);
        setImageOutput(uu7Var);
        e(false);
    }

    public void setRepeatToggleModes(int i2) {
        PlayerControlView playerControlView = this.l;
        bxb.n(playerControlView);
        playerControlView.setRepeatToggleModes(i2);
    }

    public void setResizeMode(int i2) {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.b;
        bxb.n(aspectRatioFrameLayout);
        aspectRatioFrameLayout.setResizeMode(i2);
    }

    public void setShowBuffering(int i2) {
        if (this.y != i2) {
            this.y = i2;
            k();
        }
    }

    public void setShowFastForwardButton(boolean z) {
        PlayerControlView playerControlView = this.l;
        bxb.n(playerControlView);
        playerControlView.setShowFastForwardButton(z);
    }

    @Deprecated
    public void setShowMultiWindowTimeBar(boolean z) {
        PlayerControlView playerControlView = this.l;
        bxb.n(playerControlView);
        playerControlView.setShowMultiWindowTimeBar(z);
    }

    public void setShowNextButton(boolean z) {
        PlayerControlView playerControlView = this.l;
        bxb.n(playerControlView);
        playerControlView.setShowNextButton(z);
    }

    public void setShowPlayButtonIfPlaybackIsSuppressed(boolean z) {
        PlayerControlView playerControlView = this.l;
        bxb.n(playerControlView);
        playerControlView.setShowPlayButtonIfPlaybackIsSuppressed(z);
    }

    public void setShowPreviousButton(boolean z) {
        PlayerControlView playerControlView = this.l;
        bxb.n(playerControlView);
        playerControlView.setShowPreviousButton(z);
    }

    public void setShowRewindButton(boolean z) {
        PlayerControlView playerControlView = this.l;
        bxb.n(playerControlView);
        playerControlView.setShowRewindButton(z);
    }

    public void setShowShuffleButton(boolean z) {
        PlayerControlView playerControlView = this.l;
        bxb.n(playerControlView);
        playerControlView.setShowShuffleButton(z);
    }

    public void setShowSubtitleButton(boolean z) {
        PlayerControlView playerControlView = this.l;
        bxb.n(playerControlView);
        playerControlView.setShowSubtitleButton(z);
    }

    public void setShowVrButton(boolean z) {
        PlayerControlView playerControlView = this.l;
        bxb.n(playerControlView);
        playerControlView.setShowVrButton(z);
    }

    public void setShutterBackgroundColor(int i2) {
        View view = this.c;
        if (view != null) {
            view.setBackgroundColor(i2);
        }
    }

    @Deprecated
    public void setUseArtwork(boolean z) {
        setArtworkDisplayMode(!z ? 1 : 0);
    }

    public void setUseController(boolean z) {
        boolean z2 = true;
        PlayerControlView playerControlView = this.l;
        bxb.m((z && playerControlView == null) ? false : true);
        if (!z && !hasOnClickListeners()) {
            z2 = false;
        }
        setClickable(z2);
        if (this.t == z) {
            return;
        }
        this.t = z;
        if (p()) {
            playerControlView.setPlayer(this.s);
        } else if (playerControlView != null) {
            playerControlView.f();
            playerControlView.setPlayer(null);
        }
        l();
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        View view = this.d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i2);
        }
    }

    public void setControllerVisibilityListener(@Nullable gz7 gz7Var) {
        if (gz7Var != null) {
            setControllerVisibilityListener((ex7) null);
        }
    }

    public PlayerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
