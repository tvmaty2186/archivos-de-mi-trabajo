package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.video.VideoDecoderGLSurfaceView;
import com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView;
import com.google.common.collect.ImmutableList;
import com.newleaf.app.android.victor.R;
import defpackage.b0a;
import defpackage.g0a;
import defpackage.h0a;
import defpackage.i0a;
import defpackage.ib3;
import defpackage.iya;
import defpackage.jna;
import defpackage.l2c;
import defpackage.me8;
import defpackage.nx7;
import defpackage.opb;
import defpackage.p5b;
import defpackage.pq1;
import defpackage.sf3;
import defpackage.tu7;
import defpackage.tz;
import defpackage.vz9;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public class StyledPlayerView extends FrameLayout {
    public static final /* synthetic */ int z = 0;
    public final g0a a;
    public final AspectRatioFrameLayout b;
    public final View c;
    public final View d;
    public final boolean e;
    public final ImageView f;
    public final SubtitleView g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f978h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f979i;
    public final StyledPlayerControlView j;
    public final FrameLayout k;
    public final FrameLayout l;
    public tu7 m;
    public boolean n;
    public b0a o;
    public boolean p;
    public Drawable q;
    public int r;
    public boolean s;
    public CharSequence t;
    public int u;
    public boolean v;
    public boolean w;
    public boolean x;
    public int y;

    /* JADX WARN: Multi-variable type inference failed */
    public StyledPlayerView(Context context, @Nullable AttributeSet attributeSet, int i2) {
        int i3;
        boolean z2;
        boolean z3;
        boolean z4;
        int i4;
        int i5;
        int i6;
        int color;
        boolean zHasValue;
        boolean z5;
        int resourceId;
        int i7;
        boolean z6;
        boolean z7;
        int i8;
        super(context, attributeSet, i2);
        g0a g0aVar = new g0a(this);
        this.a = g0aVar;
        if (isInEditMode()) {
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = false;
            this.f = null;
            this.g = null;
            this.f978h = null;
            this.f979i = null;
            this.j = null;
            this.k = null;
            this.l = null;
            ImageView imageView = new ImageView(context);
            if (iya.a >= 23) {
                Resources resources = getResources();
                imageView.setImageDrawable(resources.getDrawable(2131231403, null));
                imageView.setBackgroundColor(resources.getColor(R.color.exo_edit_mode_background_color, null));
            } else {
                Resources resources2 = getResources();
                imageView.setImageDrawable(resources2.getDrawable(2131231403));
                imageView.setBackgroundColor(resources2.getColor(R.color.exo_edit_mode_background_color));
            }
            addView(imageView);
            return;
        }
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, me8.f, i2, 0);
            try {
                zHasValue = typedArrayObtainStyledAttributes.hasValue(27);
                color = typedArrayObtainStyledAttributes.getColor(27, 0);
                int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(14, R.layout.exo_styled_player_view);
                z5 = typedArrayObtainStyledAttributes.getBoolean(32, true);
                resourceId = typedArrayObtainStyledAttributes.getResourceId(8, 0);
                boolean z8 = typedArrayObtainStyledAttributes.getBoolean(33, true);
                i4 = typedArrayObtainStyledAttributes.getInt(28, 1);
                i5 = typedArrayObtainStyledAttributes.getInt(16, 0);
                int i9 = typedArrayObtainStyledAttributes.getInt(25, 5000);
                z4 = typedArrayObtainStyledAttributes.getBoolean(10, true);
                z2 = z8;
                boolean z9 = typedArrayObtainStyledAttributes.getBoolean(3, true);
                int integer = typedArrayObtainStyledAttributes.getInteger(22, 0);
                this.s = typedArrayObtainStyledAttributes.getBoolean(11, this.s);
                boolean z10 = typedArrayObtainStyledAttributes.getBoolean(9, true);
                typedArrayObtainStyledAttributes.recycle();
                z6 = z10;
                z3 = z9;
                i3 = i9;
                i7 = resourceId2;
                i6 = integer;
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            i3 = 5000;
            z2 = true;
            z3 = true;
            z4 = true;
            i4 = 1;
            i5 = 0;
            i6 = 0;
            color = 0;
            zHasValue = false;
            z5 = true;
            resourceId = 0;
            i7 = R.layout.exo_styled_player_view;
            z6 = true;
        }
        LayoutInflater.from(context).inflate(i7, this);
        setDescendantFocusability(262144);
        AspectRatioFrameLayout aspectRatioFrameLayout = (AspectRatioFrameLayout) findViewById(R.id.exo_content_frame);
        this.b = aspectRatioFrameLayout;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setResizeMode(i5);
        }
        View viewFindViewById = findViewById(R.id.exo_shutter);
        this.c = viewFindViewById;
        if (viewFindViewById != null && zHasValue) {
            viewFindViewById.setBackgroundColor(color);
        }
        if (aspectRatioFrameLayout == null || i4 == 0) {
            this.d = null;
            z7 = false;
        } else {
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
            if (i4 != 2) {
                if (i4 == 3) {
                    try {
                        int i10 = SphericalGLSurfaceView.l;
                        this.d = (View) SphericalGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                        z7 = true;
                    } catch (Exception e) {
                        l2c.q("spherical_gl_surface_view requires an ExoPlayer dependency", e);
                        throw 0;
                    }
                } else if (i4 != 4) {
                    this.d = new SurfaceView(context);
                } else {
                    try {
                        int i11 = VideoDecoderGLSurfaceView.b;
                        this.d = (View) VideoDecoderGLSurfaceView.class.getConstructor(Context.class).newInstance(context);
                    } catch (Exception e2) {
                        l2c.q("video_decoder_gl_surface_view requires an ExoPlayer dependency", e2);
                        throw 0;
                    }
                }
                this.d.setLayoutParams(layoutParams);
                this.d.setOnClickListener(g0aVar);
                this.d.setClickable(false);
                aspectRatioFrameLayout.addView(this.d, 0);
            } else {
                this.d = new TextureView(context);
            }
            z7 = false;
            this.d.setLayoutParams(layoutParams);
            this.d.setOnClickListener(g0aVar);
            this.d.setClickable(false);
            aspectRatioFrameLayout.addView(this.d, 0);
        }
        this.e = z7;
        this.k = (FrameLayout) findViewById(R.id.exo_ad_overlay);
        this.l = (FrameLayout) findViewById(R.id.exo_overlay);
        ImageView imageView2 = (ImageView) findViewById(R.id.exo_artwork);
        this.f = imageView2;
        this.p = z5 && imageView2 != null;
        if (resourceId != 0) {
            this.q = pq1.getDrawable(getContext(), resourceId);
        }
        SubtitleView subtitleView = (SubtitleView) findViewById(R.id.exo_subtitles);
        this.g = subtitleView;
        if (subtitleView != null) {
            subtitleView.a();
            subtitleView.b();
        }
        View viewFindViewById2 = findViewById(R.id.exo_buffering);
        this.f978h = viewFindViewById2;
        if (viewFindViewById2 != null) {
            viewFindViewById2.setVisibility(8);
        }
        this.r = i6;
        TextView textView = (TextView) findViewById(R.id.exo_error_message);
        this.f979i = textView;
        if (textView != null) {
            textView.setVisibility(8);
        }
        StyledPlayerControlView styledPlayerControlView = (StyledPlayerControlView) findViewById(R.id.exo_controller);
        View viewFindViewById3 = findViewById(R.id.exo_controller_placeholder);
        if (styledPlayerControlView != null) {
            this.j = styledPlayerControlView;
            i8 = 0;
        } else if (viewFindViewById3 != null) {
            i8 = 0;
            StyledPlayerControlView styledPlayerControlView2 = new StyledPlayerControlView(context, null, 0, attributeSet);
            this.j = styledPlayerControlView2;
            styledPlayerControlView2.setId(R.id.exo_controller);
            styledPlayerControlView2.setLayoutParams(viewFindViewById3.getLayoutParams());
            ViewGroup viewGroup = (ViewGroup) viewFindViewById3.getParent();
            int iIndexOfChild = viewGroup.indexOfChild(viewFindViewById3);
            viewGroup.removeView(viewFindViewById3);
            viewGroup.addView(styledPlayerControlView2, iIndexOfChild);
        } else {
            i8 = 0;
            this.j = null;
        }
        StyledPlayerControlView styledPlayerControlView3 = this.j;
        this.u = styledPlayerControlView3 != null ? i3 : i8;
        this.x = z4;
        this.v = z3;
        this.w = z6;
        this.n = (!z2 || styledPlayerControlView3 == null) ? i8 : 1;
        if (styledPlayerControlView3 != null) {
            nx7 nx7Var = styledPlayerControlView3.a;
            int i12 = nx7Var.t;
            if (i12 != 3 && i12 != 2) {
                nx7Var.h();
                nx7Var.k(2);
            }
            this.j.d.add(g0aVar);
        }
        if (z2) {
            setClickable(true);
        }
        j();
    }

    public static void a(TextureView textureView, int i2) {
        Matrix matrix = new Matrix();
        float width = textureView.getWidth();
        float height = textureView.getHeight();
        if (width != 0.0f && height != 0.0f && i2 != 0) {
            float f = width / 2.0f;
            float f2 = height / 2.0f;
            matrix.postRotate(i2, f, f2);
            RectF rectF = new RectF(0.0f, 0.0f, width, height);
            RectF rectF2 = new RectF();
            matrix.mapRect(rectF2, rectF);
            matrix.postScale(width / rectF2.width(), height / rectF2.height(), f, f2);
        }
        textureView.setTransform(matrix);
    }

    public final boolean b() {
        tu7 tu7Var = this.m;
        return tu7Var != null && ((sf3) tu7Var).x() && ((sf3) this.m).q();
    }

    public final void c(boolean z2) {
        if (!(b() && this.w) && m()) {
            StyledPlayerControlView styledPlayerControlView = this.j;
            boolean z3 = styledPlayerControlView.g() && styledPlayerControlView.getShowTimeoutMs() <= 0;
            boolean zE = e();
            if (z2 || z3 || zE) {
                f(zE);
            }
        }
    }

    public final boolean d(Drawable drawable) {
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (intrinsicWidth > 0 && intrinsicHeight > 0) {
                float f = intrinsicWidth / intrinsicHeight;
                AspectRatioFrameLayout aspectRatioFrameLayout = this.b;
                if (aspectRatioFrameLayout != null) {
                    aspectRatioFrameLayout.setAspectRatio(f);
                }
                ImageView imageView = this.f;
                imageView.setImageDrawable(drawable);
                imageView.setVisibility(0);
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        tu7 tu7Var = this.m;
        if (tu7Var != null && ((sf3) tu7Var).x()) {
            return super.dispatchKeyEvent(keyEvent);
        }
        int keyCode = keyEvent.getKeyCode();
        boolean z2 = keyCode == 19 || keyCode == 270 || keyCode == 22 || keyCode == 271 || keyCode == 20 || keyCode == 269 || keyCode == 21 || keyCode == 268 || keyCode == 23;
        StyledPlayerControlView styledPlayerControlView = this.j;
        if (z2 && m() && !styledPlayerControlView.g()) {
            c(true);
            return true;
        }
        if ((m() && styledPlayerControlView.c(keyEvent)) || super.dispatchKeyEvent(keyEvent)) {
            c(true);
            return true;
        }
        if (z2 && m()) {
            c(true);
        }
        return false;
    }

    public final boolean e() {
        tu7 tu7Var = this.m;
        if (tu7Var == null) {
            return true;
        }
        int iR = ((sf3) tu7Var).r();
        if (!this.v || ((sf3) this.m).m().p()) {
            return false;
        }
        if (iR != 1 && iR != 4) {
            tu7 tu7Var2 = this.m;
            tu7Var2.getClass();
            if (((sf3) tu7Var2).q()) {
                return false;
            }
        }
        return true;
    }

    public final void f(boolean z2) {
        if (m()) {
            int i2 = z2 ? 0 : this.u;
            StyledPlayerControlView styledPlayerControlView = this.j;
            styledPlayerControlView.setShowTimeoutMs(i2);
            nx7 nx7Var = styledPlayerControlView.a;
            StyledPlayerControlView styledPlayerControlView2 = (StyledPlayerControlView) nx7Var.x;
            if (!styledPlayerControlView2.h()) {
                styledPlayerControlView2.setVisibility(0);
                styledPlayerControlView2.i();
                View view = styledPlayerControlView2.o;
                if (view != null) {
                    view.requestFocus();
                }
            }
            nx7Var.n();
        }
    }

    public final void g() {
        if (!m() || this.m == null) {
            return;
        }
        StyledPlayerControlView styledPlayerControlView = this.j;
        if (!styledPlayerControlView.g()) {
            c(true);
        } else if (this.x) {
            styledPlayerControlView.f();
        }
    }

    public List<opb> getAdOverlayInfos() {
        ArrayList arrayList = new ArrayList();
        FrameLayout frameLayout = this.l;
        if (frameLayout != null) {
            arrayList.add(new opb(frameLayout, 3));
        }
        StyledPlayerControlView styledPlayerControlView = this.j;
        if (styledPlayerControlView != null) {
            arrayList.add(new opb(styledPlayerControlView, 3));
        }
        return ImmutableList.copyOf((Collection) arrayList);
    }

    public ViewGroup getAdViewGroup() {
        FrameLayout frameLayout = this.k;
        jna.j(frameLayout, "exo_ad_overlay must be present for ad playback");
        return frameLayout;
    }

    public boolean getControllerAutoShow() {
        return this.v;
    }

    public boolean getControllerHideOnTouch() {
        return this.x;
    }

    public int getControllerShowTimeoutMs() {
        return this.u;
    }

    @Nullable
    public Drawable getDefaultArtwork() {
        return this.q;
    }

    @Nullable
    public FrameLayout getOverlayFrameLayout() {
        return this.l;
    }

    @Nullable
    public tu7 getPlayer() {
        return this.m;
    }

    public int getResizeMode() {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.b;
        jna.i(aspectRatioFrameLayout);
        return aspectRatioFrameLayout.getResizeMode();
    }

    @Nullable
    public SubtitleView getSubtitleView() {
        return this.g;
    }

    public boolean getUseArtwork() {
        return this.p;
    }

    public boolean getUseController() {
        return this.n;
    }

    @Nullable
    public View getVideoSurfaceView() {
        return this.d;
    }

    public final void h() {
        p5b p5bVar;
        tu7 tu7Var = this.m;
        if (tu7Var != null) {
            sf3 sf3Var = (sf3) tu7Var;
            sf3Var.Y();
            p5bVar = sf3Var.h0;
        } else {
            p5bVar = p5b.e;
        }
        int i2 = p5bVar.a;
        int i3 = p5bVar.b;
        int i4 = p5bVar.c;
        float f = (i3 == 0 || i2 == 0) ? 0.0f : (i2 * p5bVar.d) / i3;
        View view = this.d;
        if (view instanceof TextureView) {
            if (f > 0.0f && (i4 == 90 || i4 == 270)) {
                f = 1.0f / f;
            }
            int i5 = this.y;
            g0a g0aVar = this.a;
            if (i5 != 0) {
                view.removeOnLayoutChangeListener(g0aVar);
            }
            this.y = i4;
            if (i4 != 0) {
                view.addOnLayoutChangeListener(g0aVar);
            }
            a((TextureView) view, this.y);
        }
        float f2 = this.e ? 0.0f : f;
        AspectRatioFrameLayout aspectRatioFrameLayout = this.b;
        if (aspectRatioFrameLayout != null) {
            aspectRatioFrameLayout.setAspectRatio(f2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    public final void i() {
        boolean z2;
        View view = this.f978h;
        if (view != null) {
            tu7 tu7Var = this.m;
            if (tu7Var == null || ((sf3) tu7Var).r() != 2) {
                z2 = false;
            } else {
                int i2 = this.r;
                z2 = true;
                if (i2 != 2 && (i2 != 1 || !((sf3) this.m).q())) {
                    z2 = false;
                }
            }
            view.setVisibility(z2 ? 0 : 8);
        }
    }

    public final void j() {
        StyledPlayerControlView styledPlayerControlView = this.j;
        if (styledPlayerControlView == null || !this.n) {
            setContentDescription(null);
        } else if (styledPlayerControlView.g()) {
            setContentDescription(this.x ? getResources().getString(R.string.exo_controls_hide) : null);
        } else {
            setContentDescription(getResources().getString(R.string.exo_controls_show));
        }
    }

    public final void k() {
        TextView textView = this.f979i;
        if (textView != null) {
            CharSequence charSequence = this.t;
            if (charSequence != null) {
                textView.setText(charSequence);
                textView.setVisibility(0);
                return;
            }
            tu7 tu7Var = this.m;
            if (tu7Var != null) {
                sf3 sf3Var = (sf3) tu7Var;
                sf3Var.Y();
                ExoPlaybackException exoPlaybackException = sf3Var.j0.f;
            }
            textView.setVisibility(8);
        }
    }

    public final void l(boolean z2) {
        tu7 tu7Var = this.m;
        View view = this.c;
        ImageView imageView = this.f;
        boolean zD = false;
        if (tu7Var != null) {
            sf3 sf3Var = (sf3) tu7Var;
            if (!sf3Var.n().a.isEmpty()) {
                if (z2 && !this.s && view != null) {
                    view.setVisibility(0);
                }
                if (sf3Var.n().a(2)) {
                    if (imageView != null) {
                        imageView.setImageResource(android.R.color.transparent);
                        imageView.setVisibility(4);
                        return;
                    }
                    return;
                }
                if (view != null) {
                    view.setVisibility(0);
                }
                if (this.p) {
                    jna.i(imageView);
                    sf3Var.Y();
                    byte[] bArr = sf3Var.P.j;
                    if (bArr != null) {
                        zD = d(new BitmapDrawable(getResources(), BitmapFactory.decodeByteArray(bArr, 0, bArr.length)));
                    }
                    if (zD || d(this.q)) {
                        return;
                    }
                }
                if (imageView != null) {
                    imageView.setImageResource(android.R.color.transparent);
                    imageView.setVisibility(4);
                    return;
                }
                return;
            }
        }
        if (this.s) {
            return;
        }
        if (imageView != null) {
            imageView.setImageResource(android.R.color.transparent);
            imageView.setVisibility(4);
        }
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final boolean m() {
        if (!this.n) {
            return false;
        }
        jna.i(this.j);
        return true;
    }

    @Override // android.view.View
    public final boolean onTrackballEvent(MotionEvent motionEvent) {
        if (!m() || this.m == null) {
            return false;
        }
        c(true);
        return true;
    }

    @Override // android.view.View
    public final boolean performClick() {
        g();
        return super.performClick();
    }

    public void setAspectRatioListener(@Nullable tz tzVar) {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.b;
        jna.i(aspectRatioFrameLayout);
        aspectRatioFrameLayout.setAspectRatioListener(tzVar);
    }

    public void setControllerAutoShow(boolean z2) {
        this.v = z2;
    }

    public void setControllerHideDuringAds(boolean z2) {
        this.w = z2;
    }

    public void setControllerHideOnTouch(boolean z2) {
        jna.i(this.j);
        this.x = z2;
        j();
    }

    @Deprecated
    public void setControllerOnFullScreenModeChangedListener(@Nullable vz9 vz9Var) {
        StyledPlayerControlView styledPlayerControlView = this.j;
        jna.i(styledPlayerControlView);
        styledPlayerControlView.setOnFullScreenModeChangedListener(vz9Var);
    }

    public void setControllerShowTimeoutMs(int i2) {
        StyledPlayerControlView styledPlayerControlView = this.j;
        jna.i(styledPlayerControlView);
        this.u = i2;
        if (styledPlayerControlView.g()) {
            f(e());
        }
    }

    @Deprecated
    public void setControllerVisibilityListener(@Nullable b0a b0aVar) {
        StyledPlayerControlView styledPlayerControlView = this.j;
        jna.i(styledPlayerControlView);
        CopyOnWriteArrayList copyOnWriteArrayList = styledPlayerControlView.d;
        b0a b0aVar2 = this.o;
        if (b0aVar2 == b0aVar) {
            return;
        }
        if (b0aVar2 != null) {
            copyOnWriteArrayList.remove(b0aVar2);
        }
        this.o = b0aVar;
        if (b0aVar != null) {
            copyOnWriteArrayList.add(b0aVar);
        }
        setControllerVisibilityListener((h0a) null);
    }

    public void setCustomErrorMessage(@Nullable CharSequence charSequence) {
        jna.h(this.f979i != null);
        this.t = charSequence;
        k();
    }

    public void setDefaultArtwork(@Nullable Drawable drawable) {
        if (this.q != drawable) {
            this.q = drawable;
            l(false);
        }
    }

    public void setErrorMessageProvider(@Nullable ib3 ib3Var) {
        if (ib3Var != null) {
            k();
        }
    }

    public void setFullscreenButtonClickListener(@Nullable i0a i0aVar) {
        StyledPlayerControlView styledPlayerControlView = this.j;
        jna.i(styledPlayerControlView);
        styledPlayerControlView.setOnFullScreenModeChangedListener(this.a);
    }

    public void setKeepContentOnPlayerReset(boolean z2) {
        if (this.s != z2) {
            this.s = z2;
            l(false);
        }
    }

    public void setPlayer(@Nullable tu7 tu7Var) {
        jna.h(Looper.myLooper() == Looper.getMainLooper());
        jna.d(tu7Var == null || ((sf3) tu7Var).s == Looper.getMainLooper());
        tu7 tu7Var2 = this.m;
        if (tu7Var2 == tu7Var) {
            return;
        }
        View view = this.d;
        g0a g0aVar = this.a;
        if (tu7Var2 != null) {
            sf3 sf3Var = (sf3) tu7Var2;
            sf3Var.D(g0aVar);
            if (view instanceof TextureView) {
                TextureView textureView = (TextureView) view;
                sf3Var.Y();
                if (textureView == sf3Var.W) {
                    sf3Var.c();
                }
            } else if (view instanceof SurfaceView) {
                sf3Var.Y();
                SurfaceHolder holder = ((SurfaceView) view).getHolder();
                sf3Var.Y();
                if (holder != null && holder == sf3Var.T) {
                    sf3Var.c();
                }
            }
        }
        SubtitleView subtitleView = this.g;
        if (subtitleView != null) {
            subtitleView.setCues(null);
        }
        this.m = tu7Var;
        boolean zM = m();
        StyledPlayerControlView styledPlayerControlView = this.j;
        if (zM) {
            styledPlayerControlView.setPlayer(tu7Var);
        }
        i();
        k();
        l(true);
        if (tu7Var == null) {
            if (styledPlayerControlView != null) {
                styledPlayerControlView.f();
                return;
            }
            return;
        }
        sf3 sf3Var2 = (sf3) tu7Var;
        if (sf3Var2.u(27)) {
            if (view instanceof TextureView) {
                sf3Var2.S((TextureView) view);
            } else if (view instanceof SurfaceView) {
                sf3Var2.R((SurfaceView) view);
            }
            h();
        }
        if (subtitleView != null && sf3Var2.u(28)) {
            sf3Var2.Y();
            subtitleView.setCues(sf3Var2.d0.a);
        }
        sf3Var2.a(g0aVar);
        c(false);
    }

    public void setRepeatToggleModes(int i2) {
        StyledPlayerControlView styledPlayerControlView = this.j;
        jna.i(styledPlayerControlView);
        styledPlayerControlView.setRepeatToggleModes(i2);
    }

    public void setResizeMode(int i2) {
        AspectRatioFrameLayout aspectRatioFrameLayout = this.b;
        jna.i(aspectRatioFrameLayout);
        aspectRatioFrameLayout.setResizeMode(i2);
    }

    public void setShowBuffering(int i2) {
        if (this.r != i2) {
            this.r = i2;
            i();
        }
    }

    public void setShowFastForwardButton(boolean z2) {
        StyledPlayerControlView styledPlayerControlView = this.j;
        jna.i(styledPlayerControlView);
        styledPlayerControlView.setShowFastForwardButton(z2);
    }

    public void setShowMultiWindowTimeBar(boolean z2) {
        StyledPlayerControlView styledPlayerControlView = this.j;
        jna.i(styledPlayerControlView);
        styledPlayerControlView.setShowMultiWindowTimeBar(z2);
    }

    public void setShowNextButton(boolean z2) {
        StyledPlayerControlView styledPlayerControlView = this.j;
        jna.i(styledPlayerControlView);
        styledPlayerControlView.setShowNextButton(z2);
    }

    public void setShowPreviousButton(boolean z2) {
        StyledPlayerControlView styledPlayerControlView = this.j;
        jna.i(styledPlayerControlView);
        styledPlayerControlView.setShowPreviousButton(z2);
    }

    public void setShowRewindButton(boolean z2) {
        StyledPlayerControlView styledPlayerControlView = this.j;
        jna.i(styledPlayerControlView);
        styledPlayerControlView.setShowRewindButton(z2);
    }

    public void setShowShuffleButton(boolean z2) {
        StyledPlayerControlView styledPlayerControlView = this.j;
        jna.i(styledPlayerControlView);
        styledPlayerControlView.setShowShuffleButton(z2);
    }

    public void setShowSubtitleButton(boolean z2) {
        StyledPlayerControlView styledPlayerControlView = this.j;
        jna.i(styledPlayerControlView);
        styledPlayerControlView.setShowSubtitleButton(z2);
    }

    public void setShowVrButton(boolean z2) {
        StyledPlayerControlView styledPlayerControlView = this.j;
        jna.i(styledPlayerControlView);
        styledPlayerControlView.setShowVrButton(z2);
    }

    public void setShutterBackgroundColor(int i2) {
        View view = this.c;
        if (view != null) {
            view.setBackgroundColor(i2);
        }
    }

    public void setUseArtwork(boolean z2) {
        jna.h((z2 && this.f == null) ? false : true);
        if (this.p != z2) {
            this.p = z2;
            l(false);
        }
    }

    public void setUseController(boolean z2) {
        boolean z3 = true;
        StyledPlayerControlView styledPlayerControlView = this.j;
        jna.h((z2 && styledPlayerControlView == null) ? false : true);
        if (!z2 && !hasOnClickListeners()) {
            z3 = false;
        }
        setClickable(z3);
        if (this.n == z2) {
            return;
        }
        this.n = z2;
        if (m()) {
            styledPlayerControlView.setPlayer(this.m);
        } else if (styledPlayerControlView != null) {
            styledPlayerControlView.f();
            styledPlayerControlView.setPlayer(null);
        }
        j();
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        View view = this.d;
        if (view instanceof SurfaceView) {
            view.setVisibility(i2);
        }
    }

    public void setControllerVisibilityListener(@Nullable h0a h0aVar) {
        setControllerVisibilityListener((b0a) null);
    }

    public StyledPlayerView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
