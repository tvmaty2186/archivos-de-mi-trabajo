package com.newleaf.app.android.victor.splash;

import android.animation.Keyframe;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.content.Context;
import android.graphics.Color;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleEventObserver;
import com.google.gson.Gson;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.SplashFragment;
import com.newleaf.app.android.victor.bean.SplashConfigBean;
import com.newleaf.app.android.victor.util.c;
import com.newleaf.app.android.victor.util.g;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import defpackage.bs9;
import defpackage.cd1;
import defpackage.ds5;
import defpackage.ds9;
import defpackage.g58;
import defpackage.g92;
import defpackage.goa;
import defpackage.gs9;
import defpackage.hs9;
import defpackage.hw6;
import defpackage.ir;
import defpackage.jl5;
import defpackage.l2c;
import defpackage.lt8;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.px8;
import defpackage.qc4;
import defpackage.qr9;
import defpackage.qv7;
import defpackage.qx1;
import defpackage.r32;
import defpackage.rr9;
import defpackage.rv;
import defpackage.rx1;
import defpackage.rz7;
import defpackage.u82;
import defpackage.u8b;
import defpackage.vr9;
import defpackage.w7b;
import defpackage.wdb;
import defpackage.wr9;
import defpackage.xx1;
import defpackage.y02;
import defpackage.yz0;
import defpackage.z02;
import defpackage.z69;
import io.bidmachine.protobuf.EventTypeExtended;
import java.io.File;
import java.util.Calendar;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public SplashConfigBean a;
    public SplashConfigBean b;
    public boolean c;
    public long d;
    public boolean e;
    public File f;
    public ObjectAnimator g;

    public static final boolean a(a aVar) {
        SplashConfigBean splashConfigBean;
        aVar.getClass();
        try {
            Gson gson = qc4.a;
            g gVar = g.a;
            splashConfigBean = (SplashConfigBean) gson.fromJson(g.z(), SplashConfigBean.class);
        } catch (Exception unused) {
            splashConfigBean = null;
        }
        aVar.b = splashConfigBean;
        if (splashConfigBean == null) {
            return false;
        }
        if (splashConfigBean.getDisableTime() > 0 && System.currentTimeMillis() / 1000 > splashConfigBean.getDisableTime()) {
            return false;
        }
        SplashConfigBean.ShowRate showRate = splashConfigBean.getShowRate();
        int i2 = showRate == null ? -1 : bs9.$EnumSwitchMapping$1[showRate.ordinal()];
        if (i2 == -1) {
            return false;
        }
        if (i2 == 1) {
            g gVar2 = g.a;
            String id = splashConfigBean.getId();
            g58 g58Var = g.b;
            if (g58Var == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            if (g58Var.b(0, g.x(id)).intValue() > 0) {
                return false;
            }
        } else if (i2 == 2) {
            Date dateG = g();
            g gVar3 = g.a;
            String id2 = splashConfigBean.getId();
            g58 g58Var2 = g.b;
            if (g58Var2 == null) {
                Intrinsics.h("preferences");
                throw null;
            }
            if (dateG.compareTo(new Date(g58Var2.d(0L, g.y(id2)).longValue())) <= 0) {
                return false;
            }
        } else if (i2 != 3) {
            l2c.g();
            return false;
        }
        return true;
    }

    public static final void b(a aVar, ImageView imageView, boolean z) {
        ObjectAnimator objectAnimator = aVar.g;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        aVar.g = null;
        imageView.setAlpha(0.0f);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(imageView, z ? PropertyValuesHolder.ofKeyframe("alpha", Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(1.0f, 1.0f)) : PropertyValuesHolder.ofKeyframe("alpha", Keyframe.ofFloat(0.0f, 0.0f), Keyframe.ofFloat(0.9f, 1.0f), Keyframe.ofFloat(1.0f, 0.5f)));
        objectAnimatorOfPropertyValuesHolder.setInterpolator(new LinearInterpolator());
        objectAnimatorOfPropertyValuesHolder.setDuration(z ? 1800L : 2000L);
        objectAnimatorOfPropertyValuesHolder.addListener(new hs9(aVar));
        aVar.g = objectAnimatorOfPropertyValuesHolder;
        objectAnimatorOfPropertyValuesHolder.start();
    }

    public static final void c(Ref$BooleanRef ref$BooleanRef, View view, ds5 ds5Var, vr9 vr9Var) throws JSONException {
        if (ref$BooleanRef.element) {
            return;
        }
        ref$BooleanRef.element = true;
        view.animate().setListener(null);
        if (ds5Var.getLifecycle().b() != Lifecycle$State.DESTROYED) {
            vr9Var.invoke();
        }
    }

    public static void d(boolean z, SplashFragment splashFragment, qv7 qv7Var, rz7 rz7Var) {
        long j;
        SplashFragment splashFragment2;
        rz7 rz7Var2;
        Object objH;
        if (splashFragment.getLifecycle().b() == Lifecycle$State.DESTROYED) {
            return;
        }
        try {
            qv7Var.invoke();
        } catch (Exception e) {
            jl5.t("onLogoAnimationComplete error: ", e.getMessage(), "SplashScreenManage");
        }
        if (z) {
            j = 2000;
        } else {
            j = r32.z().booleanValue() ? 500L : 0L;
        }
        long j2 = j;
        try {
            px8 px8Var = Result.Companion;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Lazy lazy = c.a;
            splashFragment2 = splashFragment;
            rz7Var2 = rz7Var;
            try {
                objH = Result.m806constructorimpl(c.c(null, null, null, new SplashScreenManage$actionCompletion$1$1(j2, splashFragment2, rz7Var2, jElapsedRealtime, null)));
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th2);
            }
        } catch (Throwable th3) {
            th = th3;
            splashFragment2 = splashFragment;
            rz7Var2 = rz7Var;
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            rv.C("SplashScreenManage", "actionCompletion delay error: " + thM809exceptionOrNullimpl.getMessage());
            if (splashFragment2.getLifecycle().b() != Lifecycle$State.DESTROYED) {
                rz7Var2.invoke(null);
            }
        }
    }

    public static xx1 e() {
        return new xx1(kotlin.collections.a.b(new rx1(cd1.i(new qx1(Color.parseColor("#580000"), 0.0f), new qx1(Color.parseColor("#1E0000"), 0.5f), new qx1(Color.parseColor("#000000"), 1.0f)), CustomBackgroundLinearDrawable$Angle.RIGHT_TOP_TO_LEFT_BOTTOM)), 0.0f, null, 0.0f, 0.0f, null, 0.0f, 0.0f, EventTypeExtended.EVENT_TYPE_EXTENDED_REQUEST_DESTROYED_VALUE);
    }

    public static ImageView f(FrameLayout frameLayout) {
        ImageView imageView = (ImageView) frameLayout.findViewById(R.id.splash_logo);
        if (imageView != null) {
            return imageView;
        }
        ImageView imageView2 = new ImageView(frameLayout.getContext());
        imageView2.setId(R.id.splash_logo);
        imageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(goa.e(240.0f), goa.e(66.67f));
        layoutParams.gravity = 17;
        frameLayout.addView(imageView2, layoutParams);
        return imageView2;
    }

    public static Date g() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(10, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Date time = calendar.getTime();
        time.getClass();
        return time;
    }

    public static final void j(ds5 ds5Var, MediaPlayer mediaPlayer, Ref$BooleanRef ref$BooleanRef, Ref$BooleanRef ref$BooleanRef2, Ref$ObjectRef ref$ObjectRef) {
        if (ref$BooleanRef.element) {
            return;
        }
        ref$BooleanRef.element = true;
        ref$BooleanRef2.element = false;
        LifecycleEventObserver lifecycleEventObserver = (LifecycleEventObserver) ref$ObjectRef.element;
        if (lifecycleEventObserver != null) {
            ds5Var.getLifecycle().c(lifecycleEventObserver);
        }
        ref$ObjectRef.element = null;
        try {
            mediaPlayer.release();
        } catch (Exception e) {
            yz0.n(e, "release player error ", "SplashScreenManage");
        }
    }

    public static void m(ds5 ds5Var, FrameLayout frameLayout, int i2, Function1 function1) {
        View viewFindViewById = frameLayout.findViewById(R.id.ll_countdown_skip);
        if (viewFindViewById == null) {
            viewFindViewById = LayoutInflater.from(frameLayout.getContext()).inflate(R.layout.view_splash_skip, frameLayout).findViewById(R.id.ll_countdown_skip);
            viewFindViewById.getClass();
        }
        w7b w7bVarA = z02.a(viewFindViewById);
        w7bVarA.getClass();
        wdb wdbVar = (wdb) w7bVarA;
        LinearLayout linearLayout = wdbVar.q;
        Ref$IntRef ref$IntRef = new Ref$IntRef();
        ref$IntRef.element = i2;
        String string = frameLayout.getContext().getString(R.string.splashscreen_skip);
        string.getClass();
        gs9 gs9Var = new gs9(ref$IntRef, function1, string, wdbVar);
        hw6.c0().c(ds5Var, gs9Var);
        float fMeasureText = wdbVar.r.getPaint().measureText(string + " | " + ref$IntRef.element + "s");
        linearLayout.getClass();
        u8b.a(linearLayout, Integer.valueOf((int) (fMeasureText + ((float) z69.a(34.0f)))), -2);
        goa.u(z69.a(20.0f) + z69.b, linearLayout);
        goa.n(new vr9(0, gs9Var, function1), linearLayout);
    }

    public final void h(FragmentActivity fragmentActivity, SplashFragment splashFragment, FrameLayout frameLayout, boolean z, qr9 qr9Var, qr9 qr9Var2, rr9 rr9Var) {
        Object objH;
        ds9 ds9Var;
        fragmentActivity.getClass();
        frameLayout.getClass();
        ds9 ds9Var2 = null;
        try {
            this.a = null;
            this.c = false;
            this.e = false;
            Object parent = frameLayout.getParent();
            View view = parent instanceof View ? (View) parent : null;
            if (view == null) {
                view = frameLayout;
            }
            view.animate().cancel();
            view.setAlpha(1.0f);
            Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
            CountDownLatch countDownLatch = new CountDownLatch(3);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            ds9 ds9Var3 = new ds9(atomicBoolean, countDownLatch);
            try {
                splashFragment.getLifecycle().a(ds9Var3);
                i(z, splashFragment, frameLayout, new qv7(29, qr9Var, countDownLatch), new rz7(countDownLatch, 27));
                Lazy lazy = c.a;
                pa2 pa2Var = ow2.a;
                u82 u82Var = u82.b;
                c.b(u82Var, null, new SplashScreenManage$openCheckResources$3(z, ref$BooleanRef, fragmentActivity, this, countDownLatch, rr9Var, null), 5);
                ds9Var = ds9Var3;
                try {
                    c.b(u82Var, null, new SplashScreenManage$openCheckResources$4(countDownLatch, splashFragment, ds9Var, atomicBoolean, this, frameLayout, qr9Var2, z, ref$BooleanRef, null), 5);
                } catch (Exception unused) {
                    ds9Var2 = ds9Var;
                    if (ds9Var2 != null) {
                        splashFragment.getLifecycle().c(ds9Var2);
                    }
                    if (this.c || splashFragment.getLifecycle().b() == Lifecycle$State.DESTROYED) {
                        return;
                    }
                    this.c = true;
                    try {
                        px8 px8Var = Result.Companion;
                        qr9Var2.invoke();
                        objH = Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        objH = y02.h(th);
                    }
                    Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
                    if (thM809exceptionOrNullimpl != null) {
                        jl5.t("openCheckResources completion error: ", thM809exceptionOrNullimpl.getMessage(), "SplashScreenManage");
                    }
                }
            } catch (Exception unused2) {
                ds9Var = ds9Var3;
            }
        } catch (Exception unused3) {
        }
    }

    public final void i(boolean z, SplashFragment splashFragment, FrameLayout frameLayout, qv7 qv7Var, rz7 rz7Var) {
        SplashLogoFrameImageView splashLogoFrameImageView;
        Object objH;
        if (r32.z().booleanValue()) {
            lt8.a.C();
            ImageView imageViewF = f(frameLayout);
            try {
                px8 px8Var = Result.Companion;
                imageViewF.setImageResource(R.drawable.splash_default_logo);
                objH = Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                objH = y02.h(th);
            }
            Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
            if (thM809exceptionOrNullimpl != null) {
                jl5.t("show default logo error: ", thM809exceptionOrNullimpl.getMessage(), "SplashScreenManage");
            }
            new Handler(Looper.getMainLooper()).postDelayed(new wr9(this, z, splashFragment, qv7Var, rz7Var, 0), 2000L);
            return;
        }
        ImageView imageView = (ImageView) frameLayout.findViewById(R.id.splash_logo_bg);
        if (imageView != null) {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setAlpha(0.0f);
            imageView.setImageDrawable(e());
        } else {
            imageView = new ImageView(frameLayout.getContext());
            imageView.setId(R.id.splash_logo_bg);
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            imageView.setAlpha(0.0f);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            imageView.setImageDrawable(e());
            frameLayout.addView(imageView, layoutParams);
        }
        ImageView imageView2 = imageView;
        View viewFindViewById = frameLayout.findViewById(R.id.splash_logo);
        if (viewFindViewById == null) {
            Context context = frameLayout.getContext();
            context.getClass();
            SplashLogoFrameImageView splashLogoFrameImageView2 = new SplashLogoFrameImageView(context, null, 0, 6, null);
            splashLogoFrameImageView2.setId(R.id.splash_logo);
            splashLogoFrameImageView2.setScaleType(ImageView.ScaleType.CENTER_CROP);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(goa.e(240.0f), goa.e(66.67f));
            layoutParams2.gravity = 17;
            frameLayout.addView(splashLogoFrameImageView2, layoutParams2);
            splashLogoFrameImageView = splashLogoFrameImageView2;
        } else if (viewFindViewById instanceof SplashLogoFrameImageView) {
            splashLogoFrameImageView = (SplashLogoFrameImageView) viewFindViewById;
        } else {
            frameLayout.removeView(viewFindViewById);
            Context context2 = frameLayout.getContext();
            context2.getClass();
            SplashLogoFrameImageView splashLogoFrameImageView3 = new SplashLogoFrameImageView(context2, null, 0, 6, null);
            splashLogoFrameImageView3.setId(R.id.splash_logo);
            splashLogoFrameImageView3.setScaleType(ImageView.ScaleType.CENTER_CROP);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(goa.e(240.0f), goa.e(66.67f));
            layoutParams3.gravity = 17;
            frameLayout.addView(splashLogoFrameImageView3, layoutParams3);
            splashLogoFrameImageView = splashLogoFrameImageView3;
        }
        ir irVar = new ir(this, imageView2, z, splashFragment, qv7Var, rz7Var, splashLogoFrameImageView);
        if (!splashLogoFrameImageView.k(irVar, z ? 1800L : null)) {
            irVar.i(new IllegalStateException("Splash logo animated image is not supported"));
        }
        splashFragment.getLifecycle().a(new g92(splashLogoFrameImageView, this));
    }

    public final void k() {
        SplashConfigBean splashConfigBean = this.b;
        if (splashConfigBean != null) {
            try {
                g gVar = g.a;
                String strZ = g.z();
                if (strZ.length() <= 0 || !Intrinsics.b(((SplashConfigBean) qc4.a.fromJson(strZ, SplashConfigBean.class)).getId(), splashConfigBean.getId())) {
                    return;
                }
                Date dateG = g();
                String id = splashConfigBean.getId();
                g58 g58Var = g.b;
                if (g58Var == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                int iIntValue = g58Var.b(0, g.x(id)).intValue();
                String id2 = splashConfigBean.getId();
                int i2 = iIntValue + 1;
                g58 g58Var2 = g.b;
                if (g58Var2 == null) {
                    Intrinsics.h("preferences");
                    throw null;
                }
                g58Var2.h(i2, g.x(id2));
                String id3 = splashConfigBean.getId();
                long time = dateG.getTime();
                g58 g58Var3 = g.b;
                if (g58Var3 != null) {
                    g58Var3.i(time, g.y(id3));
                } else {
                    Intrinsics.h("preferences");
                    throw null;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public final void l(SplashScreenManage$SplashAdAction splashScreenManage$SplashAdAction, Integer num) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("_action", splashScreenManage$SplashAdAction.getValue());
        linkedHashMap.put("_scene_name", "main_scene");
        linkedHashMap.put("_page_name", "splash_screen");
        SplashConfigBean splashConfigBean = this.b;
        if (splashConfigBean != null) {
            linkedHashMap.put("iad_info", splashConfigBean);
        }
        if (num != null) {
            linkedHashMap.put("show_duration", Integer.valueOf(num.intValue()));
        }
        lt8.a.I("m_custom_event", "iad_track_stat", linkedHashMap);
    }
}
