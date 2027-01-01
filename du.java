package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatToggleButton;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.lifecycle.Lifecycle$State;
import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class du extends st implements fh6, LayoutInflater.Factory2 {
    public static final hl9 h0 = new hl9(0);
    public static final int[] i0 = {R.attr.windowBackground};
    public static final boolean j0 = !"robolectric".equals(Build.FINGERPRINT);
    public ViewGroup A;
    public TextView B;
    public View C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public cu[] L;
    public cu M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public Configuration R;
    public final int S;
    public int T;
    public int U;
    public boolean V;
    public zt W;
    public zt X;
    public boolean Y;
    public int Z;
    public boolean b0;
    public Rect c0;
    public Rect d0;
    public kv e0;
    public OnBackInvokedDispatcher f0;
    public OnBackInvokedCallback g0;
    public final Object j;
    public final Context k;
    public Window l;
    public yt m;
    public final ot n;
    public f5 o;
    public q2a p;
    public CharSequence q;
    public p42 r;
    public wt9 s;
    public opb t;
    public x5 u;
    public ActionBarContextView v;
    public PopupWindow w;
    public c6 x;
    public boolean z;
    public hdb y = null;
    public final rv5 a0 = new rv5(this, 2);

    public du(Context context, Window window, ot otVar, Object obj) {
        AppCompatActivity appCompatActivity = null;
        this.S = -100;
        this.k = context;
        this.n = otVar;
        this.j = obj;
        if (obj instanceof Dialog) {
            while (context != null) {
                if (!(context instanceof AppCompatActivity)) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                } else {
                    appCompatActivity = (AppCompatActivity) context;
                    break;
                }
            }
            if (appCompatActivity != null) {
                this.S = ((du) appCompatActivity.getDelegate()).S;
            }
        }
        if (this.S == -100) {
            String name = this.j.getClass().getName();
            hl9 hl9Var = h0;
            Integer num = (Integer) hl9Var.get(name);
            if (num != null) {
                this.S = num.intValue();
                hl9Var.remove(this.j.getClass().getName());
            }
        }
        if (window != null) {
            o(window);
        }
        gu.d();
    }

    public static tx5 p(Context context) {
        tx5 tx5Var;
        if (Build.VERSION.SDK_INT >= 33 || (tx5Var = st.c) == null) {
            return null;
        }
        tx5 tx5VarB = wt.b(context.getApplicationContext().getResources().getConfiguration());
        tx5 tx5VarI = bh7.i(tx5Var, tx5VarB);
        return tx5VarI.a.a.isEmpty() ? tx5VarB : tx5VarI;
    }

    public static Configuration t(Context context, int i2, tx5 tx5Var, Configuration configuration, boolean z) {
        int i3;
        if (i2 == 1) {
            i3 = 16;
        } else if (i2 != 2) {
            i3 = z ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i3 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i3 | (configuration2.uiMode & (-49));
        if (tx5Var != null) {
            wt.d(configuration2, tx5Var);
        }
        return configuration2;
    }

    public final cu A(int i2) {
        cu[] cuVarArr = this.L;
        if (cuVarArr == null || cuVarArr.length <= i2) {
            cu[] cuVarArr2 = new cu[i2 + 1];
            if (cuVarArr != null) {
                System.arraycopy(cuVarArr, 0, cuVarArr2, 0, cuVarArr.length);
            }
            this.L = cuVarArr2;
            cuVarArr = cuVarArr2;
        }
        cu cuVar = cuVarArr[i2];
        if (cuVar != null) {
            return cuVar;
        }
        cu cuVar2 = new cu();
        cuVar2.a = i2;
        cuVar2.n = false;
        cuVarArr[i2] = cuVar2;
        return cuVar2;
    }

    public final void B() {
        y();
        if (this.F && this.o == null) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                this.o = new ksb((Activity) obj, this.G);
            } else if (obj instanceof Dialog) {
                this.o = new ksb((Dialog) obj);
            }
            f5 f5Var = this.o;
            if (f5Var != null) {
                f5Var.l(this.b0);
            }
        }
    }

    public final void C(int i2) {
        this.Z = (1 << i2) | this.Z;
        if (this.Y) {
            return;
        }
        View decorView = this.l.getDecorView();
        WeakHashMap weakHashMap = d7b.a;
        decorView.postOnAnimation(this.a0);
        this.Y = true;
    }

    public final int D(int i2, Context context) {
        if (i2 != -100) {
            if (i2 != -1) {
                if (i2 != 0) {
                    if (i2 != 1 && i2 != 2) {
                        if (i2 != 3) {
                            j2b.h("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                            return 0;
                        }
                        if (this.X == null) {
                            this.X = new zt(this, context);
                        }
                        return this.X.A();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    if (this.W == null) {
                        this.W = new zt(this, rl7.Z(context));
                    }
                    return this.W.A();
                }
            }
            return i2;
        }
        return -1;
    }

    public final boolean E() {
        boolean z = this.N;
        this.N = false;
        cu cuVarA = A(0);
        if (!cuVarA.m) {
            x5 x5Var = this.u;
            if (x5Var != null) {
                x5Var.a();
                return true;
            }
            B();
            f5 f5Var = this.o;
            if (f5Var == null || !f5Var.b()) {
                return false;
            }
        } else if (!z) {
            s(cuVarA, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:91:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:96:? A[RETURN, SYNTHETIC] */
    public final void F(cu cuVar, KeyEvent keyEvent) {
        int i2;
        ViewGroup.LayoutParams layoutParams;
        boolean z = cuVar.m;
        int i3 = cuVar.a;
        if (z || this.Q) {
            return;
        }
        Context context = this.k;
        if (i3 == 0 && (context.getResources().getConfiguration().screenLayout & 15) == 4) {
            return;
        }
        Window.Callback callback = this.l.getCallback();
        if (callback != null && !callback.onMenuOpened(i3, cuVar.f2572h)) {
            s(cuVar, true);
            return;
        }
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null && H(cuVar, keyEvent)) {
            bu buVar = cuVar.e;
            if (buVar != null && !cuVar.n) {
                View view = cuVar.g;
                if (view != null && (layoutParams = view.getLayoutParams()) != null && layoutParams.width == -1) {
                    i2 = -1;
                }
                cuVar.l = false;
                WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams(i2, -2, 0, 0, 1002, 8519680, -3);
                layoutParams2.gravity = cuVar.c;
                layoutParams2.windowAnimations = cuVar.d;
                windowManager.addView(cuVar.e, layoutParams2);
                cuVar.m = true;
                if (i3 == 0) {
                    J();
                }
            }
            if (buVar == null) {
                B();
                f5 f5Var = this.o;
                Context contextE = f5Var != null ? f5Var.e() : null;
                if (contextE != null) {
                    context = contextE;
                }
                TypedValue typedValue = new TypedValue();
                Resources.Theme themeNewTheme = context.getResources().newTheme();
                themeNewTheme.setTo(context.getTheme());
                themeNewTheme.resolveAttribute(com.newleaf.app.android.victor.R.attr.actionBarPopupTheme, typedValue, true);
                int i4 = typedValue.resourceId;
                if (i4 != 0) {
                    themeNewTheme.applyStyle(i4, true);
                }
                themeNewTheme.resolveAttribute(com.newleaf.app.android.victor.R.attr.panelMenuListTheme, typedValue, true);
                int i5 = typedValue.resourceId;
                if (i5 != 0) {
                    themeNewTheme.applyStyle(i5, true);
                } else {
                    themeNewTheme.applyStyle(com.newleaf.app.android.victor.R.style.Theme_AppCompat_CompactMenu, true);
                }
                xq1 xq1Var = new xq1(context, 0);
                xq1Var.getTheme().setTo(themeNewTheme);
                cuVar.j = xq1Var;
                TypedArray typedArrayObtainStyledAttributes = xq1Var.obtainStyledAttributes(ef8.k);
                cuVar.b = typedArrayObtainStyledAttributes.getResourceId(86, 0);
                cuVar.d = typedArrayObtainStyledAttributes.getResourceId(1, 0);
                typedArrayObtainStyledAttributes.recycle();
                cuVar.e = new bu(this, cuVar.j);
                cuVar.c = 81;
            } else if (cuVar.n && buVar.getChildCount() > 0) {
                cuVar.e.removeAllViews();
            }
            View view2 = cuVar.g;
            if (view2 == null) {
                if (cuVar.f2572h != null) {
                    if (this.t == null) {
                        this.t = new opb(this, 5);
                    }
                    opb opbVar = this.t;
                    if (cuVar.f2573i == null) {
                        ou5 ou5Var = new ou5(cuVar.j);
                        cuVar.f2573i = ou5Var;
                        ou5Var.c(opbVar);
                        cuVar.f2572h.b(cuVar.f2573i);
                    }
                    View view3 = (View) cuVar.f2573i.h(cuVar.e);
                    cuVar.f = view3;
                    if (view3 != null) {
                    }
                }
                cuVar.n = true;
                return;
            }
            cuVar.f = view2;
            if (cuVar.f != null && (cuVar.g != null || cuVar.f2573i.a().getCount() > 0)) {
                ViewGroup.LayoutParams layoutParams3 = cuVar.f.getLayoutParams();
                if (layoutParams3 == null) {
                    layoutParams3 = new ViewGroup.LayoutParams(-2, -2);
                }
                cuVar.e.setBackgroundResource(cuVar.b);
                ViewParent parent = cuVar.f.getParent();
                if (parent instanceof ViewGroup) {
                    ((ViewGroup) parent).removeView(cuVar.f);
                }
                cuVar.e.addView(cuVar.f, layoutParams3);
                if (!cuVar.f.hasFocus()) {
                    cuVar.f.requestFocus();
                }
            }
            cuVar.n = true;
            return;
            i2 = -2;
            cuVar.l = false;
            WindowManager.LayoutParams layoutParams4 = new WindowManager.LayoutParams(i2, -2, 0, 0, 1002, 8519680, -3);
            layoutParams4.gravity = cuVar.c;
            layoutParams4.windowAnimations = cuVar.d;
            windowManager.addView(cuVar.e, layoutParams4);
            cuVar.m = true;
            if (i3 == 0) {
                J();
            }
        }
    }

    public final boolean G(cu cuVar, int i2, KeyEvent keyEvent) {
        hh6 hh6Var;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((cuVar.k || H(cuVar, keyEvent)) && (hh6Var = cuVar.f2572h) != null) {
            return hh6Var.performShortcut(i2, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00db  */
    /* JADX WARN: Code duplicated, block: B:71:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:74:0x00fe A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0100  */
    /* JADX WARN: Code duplicated, block: B:82:0x0115  */
    public final boolean H(cu cuVar, KeyEvent keyEvent) {
        hh6 hh6Var;
        p42 p42Var;
        p42 p42Var2;
        Resources.Theme themeNewTheme;
        p42 p42Var3;
        p42 p42Var4;
        if (!this.Q) {
            boolean z = cuVar.k;
            int i2 = cuVar.a;
            if (z) {
                return true;
            }
            cu cuVar2 = this.M;
            if (cuVar2 != null && cuVar2 != cuVar) {
                s(cuVar2, false);
            }
            Window.Callback callback = this.l.getCallback();
            if (callback != null) {
                cuVar.g = callback.onCreatePanelView(i2);
            }
            boolean z2 = i2 == 0 || i2 == 108;
            if (z2 && (p42Var4 = this.r) != null) {
                ((ActionBarOverlayLayout) p42Var4).r();
            }
            if (cuVar.g == null && (!z2 || !(this.o instanceof dfa))) {
                hh6 hh6Var2 = cuVar.f2572h;
                if (hh6Var2 == null || cuVar.o) {
                    if (hh6Var2 == null) {
                        Context context = this.k;
                        if ((i2 == 0 || i2 == 108) && this.r != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(com.newleaf.app.android.victor.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(com.newleaf.app.android.victor.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(com.newleaf.app.android.victor.R.attr.actionBarWidgetTheme, typedValue, true);
                                themeNewTheme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (themeNewTheme == null) {
                                    themeNewTheme = context.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                }
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                            }
                            if (themeNewTheme != null) {
                                xq1 xq1Var = new xq1(context, 0);
                                xq1Var.getTheme().setTo(themeNewTheme);
                                context = xq1Var;
                            }
                        }
                        hh6 hh6Var3 = new hh6(context);
                        hh6Var3.x(this);
                        hh6 hh6Var4 = cuVar.f2572h;
                        if (hh6Var3 != hh6Var4) {
                            if (hh6Var4 != null) {
                                hh6Var4.s(cuVar.f2573i);
                            }
                            cuVar.f2572h = hh6Var3;
                            ou5 ou5Var = cuVar.f2573i;
                            if (ou5Var != null) {
                                hh6Var3.b(ou5Var);
                            }
                        }
                        if (cuVar.f2572h != null) {
                            if (z2 && (p42Var2 = this.r) != null) {
                                if (this.s == null) {
                                    this.s = new wt9(this, 6);
                                }
                                ((ActionBarOverlayLayout) p42Var2).q(cuVar.f2572h, this.s);
                            }
                            cuVar.f2572h.B();
                            if (callback.onCreatePanelMenu(i2, cuVar.f2572h)) {
                                cuVar.o = false;
                            } else {
                                hh6Var = cuVar.f2572h;
                                if (hh6Var != null) {
                                    if (hh6Var != null) {
                                        hh6Var.s(cuVar.f2573i);
                                    }
                                    cuVar.f2572h = null;
                                }
                                if (z2 && (p42Var = this.r) != null) {
                                    ((ActionBarOverlayLayout) p42Var).q(null, this.s);
                                }
                            }
                        }
                    } else {
                        if (z2) {
                            if (this.s == null) {
                                this.s = new wt9(this, 6);
                            }
                            ((ActionBarOverlayLayout) p42Var2).q(cuVar.f2572h, this.s);
                        }
                        cuVar.f2572h.B();
                        if (callback.onCreatePanelMenu(i2, cuVar.f2572h)) {
                            hh6Var = cuVar.f2572h;
                            if (hh6Var != null) {
                                if (hh6Var != null) {
                                    hh6Var.s(cuVar.f2573i);
                                }
                                cuVar.f2572h = null;
                            }
                            if (z2) {
                                ((ActionBarOverlayLayout) p42Var).q(null, this.s);
                            }
                        } else {
                            cuVar.o = false;
                        }
                    }
                }
                cuVar.f2572h.B();
                Bundle bundle = cuVar.p;
                if (bundle != null) {
                    cuVar.f2572h.t(bundle);
                    cuVar.p = null;
                }
                if (!callback.onPreparePanel(0, cuVar.g, cuVar.f2572h)) {
                    if (z2 && (p42Var3 = this.r) != null) {
                        ((ActionBarOverlayLayout) p42Var3).q(null, this.s);
                    }
                    cuVar.f2572h.A();
                    return false;
                }
                cuVar.f2572h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                cuVar.f2572h.A();
            }
            cuVar.k = true;
            cuVar.l = false;
            this.M = cuVar;
            return true;
        }
        return false;
    }

    public final void I() {
        if (this.z) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void J() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z = false;
            if (this.f0 != null && (A(0).m || this.u != null)) {
                z = true;
            }
            if (z && this.g0 == null) {
                this.g0 = xt.b(this.f0, this);
            } else {
                if (z || (onBackInvokedCallback = this.g0) == null) {
                    return;
                }
                xt.c(this.f0, onBackInvokedCallback);
                this.g0 = null;
            }
        }
    }

    @Override // defpackage.st
    public final void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.k);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof du) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // defpackage.st
    public final void b() {
        if (this.o != null) {
            B();
            if (this.o.f()) {
                return;
            }
            C(0);
        }
    }

    @Override // defpackage.st
    public final void d() {
        String strN;
        this.O = true;
        n(false, true);
        z();
        Object obj = this.j;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strN = rv.N(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e) {
                    throw new IllegalArgumentException(e);
                }
            } catch (IllegalArgumentException unused) {
                strN = null;
            }
            if (strN != null) {
                f5 f5Var = this.o;
                if (f5Var == null) {
                    this.b0 = true;
                } else {
                    f5Var.l(true);
                }
            }
            synchronized (st.f4146h) {
                st.f(this);
                st.g.add(new WeakReference(this));
            }
        }
        this.R = new Configuration(this.k.getResources().getConfiguration());
        this.P = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // defpackage.st
    public final void e() {
        if (this.j instanceof Activity) {
            synchronized (st.f4146h) {
                st.f(this);
            }
        }
        if (this.Y) {
            this.l.getDecorView().removeCallbacks(this.a0);
        }
        this.Q = true;
        if (this.S != -100) {
            Object obj = this.j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                h0.put(this.j.getClass().getName(), Integer.valueOf(this.S));
            } else {
                h0.remove(this.j.getClass().getName());
            }
        } else {
            h0.remove(this.j.getClass().getName());
        }
        f5 f5Var = this.o;
        if (f5Var != null) {
            f5Var.h();
        }
        zt ztVar = this.W;
        if (ztVar != null) {
            ztVar.d();
        }
        zt ztVar2 = this.X;
        if (ztVar2 != null) {
            ztVar2.d();
        }
    }

    @Override // defpackage.st
    public final boolean g(int i2) {
        if (i2 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i2 = 108;
        } else if (i2 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i2 = 109;
        }
        if (this.J && i2 == 108) {
            return false;
        }
        if (this.F && i2 == 1) {
            this.F = false;
        }
        if (i2 == 1) {
            I();
            this.J = true;
            return true;
        }
        if (i2 == 2) {
            I();
            this.D = true;
            return true;
        }
        if (i2 == 5) {
            I();
            this.E = true;
            return true;
        }
        if (i2 == 10) {
            I();
            this.H = true;
            return true;
        }
        if (i2 == 108) {
            I();
            this.F = true;
            return true;
        }
        if (i2 != 109) {
            return this.l.requestFeature(i2);
        }
        I();
        this.G = true;
        return true;
    }

    @Override // defpackage.st
    public final void h(int i2) {
        y();
        ViewGroup viewGroup = (ViewGroup) this.A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.k).inflate(i2, viewGroup);
        this.m.a(this.l.getCallback());
    }

    @Override // defpackage.st
    public final void i(View view) {
        y();
        ViewGroup viewGroup = (ViewGroup) this.A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.m.a(this.l.getCallback());
    }

    @Override // defpackage.st
    public final void j(View view, ViewGroup.LayoutParams layoutParams) {
        y();
        ViewGroup viewGroup = (ViewGroup) this.A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.m.a(this.l.getCallback());
    }

    @Override // defpackage.st
    public final void l(CharSequence charSequence) {
        this.q = charSequence;
        p42 p42Var = this.r;
        if (p42Var != null) {
            p42Var.setWindowTitle(charSequence);
            return;
        }
        f5 f5Var = this.o;
        if (f5Var != null) {
            f5Var.n(charSequence);
            return;
        }
        TextView textView = this.B;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // defpackage.st
    public final x5 m(w5 w5Var) {
        x5 x5VarOnWindowStartingSupportActionMode;
        ViewGroup viewGroup;
        if (w5Var == null) {
            zg0.p("ActionMode callback can not be null.");
            return null;
        }
        x5 x5Var = this.u;
        if (x5Var != null) {
            x5Var.a();
        }
        pz pzVar = new pz(this, w5Var, false);
        B();
        f5 f5Var = this.o;
        ot otVar = this.n;
        if (f5Var != null) {
            x5 x5VarO = f5Var.o(pzVar);
            this.u = x5VarO;
            if (x5VarO != null) {
                otVar.onSupportActionModeStarted(x5VarO);
            }
        }
        if (this.u == null) {
            hdb hdbVar = this.y;
            if (hdbVar != null) {
                hdbVar.b();
            }
            x5 x5Var2 = this.u;
            if (x5Var2 != null) {
                x5Var2.a();
            }
            if (this.Q) {
                x5VarOnWindowStartingSupportActionMode = null;
            } else {
                try {
                    x5VarOnWindowStartingSupportActionMode = otVar.onWindowStartingSupportActionMode(pzVar);
                } catch (AbstractMethodError unused) {
                    x5VarOnWindowStartingSupportActionMode = null;
                }
            }
            if (x5VarOnWindowStartingSupportActionMode != null) {
                this.u = x5VarOnWindowStartingSupportActionMode;
            } else {
                int i2 = 1;
                if (this.v == null) {
                    boolean z = this.I;
                    Context context = this.k;
                    if (z) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(com.newleaf.app.android.victor.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            Resources.Theme themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            xq1 xq1Var = new xq1(context, 0);
                            xq1Var.getTheme().setTo(themeNewTheme);
                            context = xq1Var;
                        }
                        this.v = new ActionBarContextView(context);
                        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, com.newleaf.app.android.victor.R.attr.actionModePopupWindowStyle);
                        this.w = popupWindow;
                        yk7.g0(popupWindow);
                        this.w.setContentView(this.v);
                        this.w.setWidth(-1);
                        context.getTheme().resolveAttribute(com.newleaf.app.android.victor.R.attr.actionBarSize, typedValue, true);
                        this.v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                        this.w.setHeight(-2);
                        this.x = new c6(this, 3);
                    } else {
                        ViewStubCompat viewStubCompat = (ViewStubCompat) this.A.findViewById(com.newleaf.app.android.victor.R.id.action_mode_bar_stub);
                        if (viewStubCompat != null) {
                            B();
                            f5 f5Var2 = this.o;
                            Context contextE = f5Var2 != null ? f5Var2.e() : null;
                            if (contextE != null) {
                                context = contextE;
                            }
                            viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                            this.v = (ActionBarContextView) viewStubCompat.a();
                        }
                    }
                }
                if (this.v != null) {
                    hdb hdbVar2 = this.y;
                    if (hdbVar2 != null) {
                        hdbVar2.b();
                    }
                    this.v.e();
                    xt9 xt9Var = new xt9(this.v.getContext(), this.v, pzVar);
                    if (pzVar.n(xt9Var, xt9Var.c())) {
                        xt9Var.g();
                        this.v.c(xt9Var);
                        this.u = xt9Var;
                        boolean z2 = this.z && (viewGroup = this.A) != null && viewGroup.isLaidOut();
                        ActionBarContextView actionBarContextView = this.v;
                        if (z2) {
                            actionBarContextView.setAlpha(0.0f);
                            hdb hdbVarA = d7b.a(this.v);
                            hdbVarA.a(1.0f);
                            this.y = hdbVarA;
                            hdbVarA.d(new ut(this, i2));
                        } else {
                            actionBarContextView.setAlpha(1.0f);
                            this.v.setVisibility(0);
                            if (this.v.getParent() instanceof View) {
                                View view = (View) this.v.getParent();
                                WeakHashMap weakHashMap = d7b.a;
                                p6b.c(view);
                            }
                        }
                        if (this.w != null) {
                            this.l.getDecorView().post(this.x);
                        }
                    } else {
                        this.u = null;
                    }
                }
            }
            x5 x5Var3 = this.u;
            if (x5Var3 != null) {
                otVar.onSupportActionModeStarted(x5Var3);
            }
            J();
            this.u = this.u;
        }
        J();
        return this.u;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00db  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean n(boolean z, boolean z2) {
        int i2;
        boolean z3;
        if (this.Q) {
            return false;
        }
        int i3 = this.S;
        if (i3 == -100) {
            i3 = st.b;
        }
        Context context = this.k;
        int iD = D(i3, context);
        int i4 = Build.VERSION.SDK_INT;
        tx5 tx5VarP = i4 < 33 ? p(context) : null;
        if (!z2 && tx5VarP != null) {
            tx5VarP = wt.b(context.getResources().getConfiguration());
        }
        Configuration configurationT = t(context, iD, tx5VarP, null, false);
        boolean z4 = this.V;
        boolean z5 = true;
        Object obj = this.j;
        if (z4 || !(obj instanceof Activity)) {
            this.V = true;
            i2 = this.U;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i2 = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj.getClass()), i4 >= 29 ? 269221888 : 786432);
                    if (activityInfo != null) {
                        this.U = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    this.U = 0;
                }
                this.V = true;
                i2 = this.U;
            }
        }
        Configuration configuration = this.R;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i5 = configuration.uiMode & 48;
        int i6 = configurationT.uiMode & 48;
        tx5 tx5VarB = wt.b(configuration);
        tx5 tx5VarB2 = tx5VarP == null ? null : wt.b(configurationT);
        int i7 = i5 != i6 ? 512 : 0;
        if (tx5VarB2 != null && !tx5VarB.equals(tx5VarB2)) {
            i7 |= 8196;
        }
        if (((~i2) & i7) != 0 && z && this.O && ((j0 || this.P) && (obj instanceof Activity))) {
            Activity activity = (Activity) obj;
            if (activity.isChild()) {
                z3 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 31 && (i7 & 8192) != 0) {
                    activity.getWindow().getDecorView().setLayoutDirection(configurationT.getLayoutDirection());
                }
                i7.d(activity);
                z3 = true;
            }
        } else {
            z3 = false;
        }
        if (z3 || i7 == 0) {
            z5 = z3;
        } else {
            boolean z6 = (i7 & i2) == i7;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i6;
            if (tx5VarB2 != null) {
                wt.d(configuration2, tx5VarB2);
            }
            resources.updateConfiguration(configuration2, null);
            if (Build.VERSION.SDK_INT < 26) {
                d12.x(resources);
            }
            int i8 = this.T;
            if (i8 != 0) {
                context.setTheme(i8);
                context.getTheme().applyStyle(this.T, true);
            }
            if (z6 && (obj instanceof Activity)) {
                Activity activity2 = (Activity) obj;
                if (activity2 instanceof ds5) {
                    if (((ds5) activity2).getLifecycle().b().isAtLeast(Lifecycle$State.CREATED)) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.P && !this.Q) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
        }
        if (z5 && (obj instanceof AppCompatActivity)) {
            if ((i7 & 512) != 0) {
                ((AppCompatActivity) obj).onNightModeChanged(iD);
            }
            if ((i7 & 4) != 0) {
                ((AppCompatActivity) obj).onLocalesChanged(tx5VarP);
            }
        }
        if (tx5VarB2 != null) {
            wt.c(wt.b(context.getResources().getConfiguration()));
        }
        zt ztVar = this.W;
        if (i3 == 0) {
            if (ztVar == null) {
                this.W = new zt(this, rl7.Z(context));
            }
            this.W.x();
        } else if (ztVar != null) {
            ztVar.d();
        }
        zt ztVar2 = this.X;
        if (i3 == 3) {
            if (ztVar2 == null) {
                this.X = new zt(this, context);
            }
            this.X.x();
        } else if (ztVar2 != null) {
            ztVar2.d();
        }
        return z5;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    public final void o(Window window) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        if (this.l != null) {
            j2b.h("AppCompat has already installed itself into the Window");
            return;
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof yt) {
            j2b.h("AppCompat has already installed itself into the Window");
            return;
        }
        yt ytVar = new yt(this, callback);
        this.m = ytVar;
        window.setCallback(ytVar);
        jw jwVarP = jw.p(this.k, null, i0);
        Drawable drawableI = jwVarP.i(0);
        if (drawableI != null) {
            window.setBackgroundDrawable(drawableI);
        }
        jwVarP.r();
        this.l = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.f0) != null) {
            return;
        }
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.g0) != null) {
            xt.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.g0 = null;
        }
        Object obj = this.j;
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.f0 = xt.a(activity);
            } else {
                this.f0 = null;
            }
        } else {
            this.f0 = null;
        }
        J();
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View appCompatRatingBar;
        View view2 = null;
        if (this.e0 == null) {
            int[] iArr = ef8.k;
            Context context2 = this.k;
            TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(iArr);
            String string = typedArrayObtainStyledAttributes.getString(Sdk.SDKError.Reason.GZIP_ENCODE_ERROR_VALUE);
            typedArrayObtainStyledAttributes.recycle();
            if (string == null) {
                this.e0 = new kv();
            } else {
                try {
                    this.e0 = (kv) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.e0 = new kv();
                }
            }
        }
        kv kvVar = this.e0;
        int i2 = y0b.a;
        kvVar.getClass();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, ef8.B, 0, 0);
        byte b = 4;
        int resourceId = typedArrayObtainStyledAttributes2.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes2.recycle();
        Context xq1Var = (resourceId == 0 || ((context instanceof xq1) && ((xq1) context).a == resourceId)) ? context : new xq1(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b = -1;
                }
                break;
            case -658531749:
                b = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                appCompatRatingBar = new AppCompatRatingBar(xq1Var, attributeSet);
                break;
            case 1:
                appCompatRatingBar = new AppCompatCheckedTextView(xq1Var, attributeSet);
                break;
            case 2:
                appCompatRatingBar = new AppCompatMultiAutoCompleteTextView(xq1Var, attributeSet);
                break;
            case 3:
                appCompatRatingBar = kvVar.e(xq1Var, attributeSet);
                break;
            case 4:
                appCompatRatingBar = new AppCompatImageButton(xq1Var, attributeSet);
                break;
            case 5:
                appCompatRatingBar = new AppCompatSeekBar(xq1Var, attributeSet);
                break;
            case 6:
                appCompatRatingBar = new AppCompatSpinner(xq1Var, attributeSet);
                break;
            case 7:
                appCompatRatingBar = kvVar.d(xq1Var, attributeSet);
                break;
            case 8:
                appCompatRatingBar = new AppCompatToggleButton(xq1Var, attributeSet);
                break;
            case 9:
                appCompatRatingBar = new AppCompatImageView(xq1Var, attributeSet);
                break;
            case 10:
                appCompatRatingBar = kvVar.a(xq1Var, attributeSet);
                break;
            case 11:
                appCompatRatingBar = kvVar.c(xq1Var, attributeSet);
                break;
            case 12:
                appCompatRatingBar = new AppCompatEditText(xq1Var, attributeSet);
                break;
            case 13:
                appCompatRatingBar = kvVar.b(xq1Var, attributeSet);
                break;
            default:
                appCompatRatingBar = null;
                break;
        }
        if (appCompatRatingBar == null && context != xq1Var) {
            Object[] objArr = kvVar.a;
            if (str.equals(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW)) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = xq1Var;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i3 = 0;
                    while (true) {
                        String[] strArr = kv.g;
                        if (i3 >= 3) {
                            objArr[0] = null;
                            objArr[1] = null;
                            break;
                        }
                        View viewF = kvVar.f(xq1Var, str, strArr[i3]);
                        if (viewF != null) {
                            objArr[0] = null;
                            objArr[1] = null;
                            view2 = viewF;
                            break;
                        }
                        i3++;
                    }
                } else {
                    View viewF2 = kvVar.f(xq1Var, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused) {
                objArr[0] = null;
                objArr[1] = null;
            } catch (Throwable th2) {
                objArr[0] = null;
                objArr[1] = null;
                throw th2;
            }
            appCompatRatingBar = view2;
        }
        if (appCompatRatingBar != null) {
            Context context3 = appCompatRatingBar.getContext();
            if ((context3 instanceof ContextWrapper) && appCompatRatingBar.hasOnClickListeners()) {
                TypedArray typedArrayObtainStyledAttributes3 = context3.obtainStyledAttributes(attributeSet, kv.c);
                String string2 = typedArrayObtainStyledAttributes3.getString(0);
                if (string2 != null) {
                    appCompatRatingBar.setOnClickListener(new jv(appCompatRatingBar, string2));
                }
                typedArrayObtainStyledAttributes3.recycle();
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArrayObtainStyledAttributes4 = xq1Var.obtainStyledAttributes(attributeSet, kv.d);
                if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                    boolean z = typedArrayObtainStyledAttributes4.getBoolean(0, false);
                    WeakHashMap weakHashMap = d7b.a;
                    new n6b(3).e(appCompatRatingBar, Boolean.valueOf(z));
                }
                typedArrayObtainStyledAttributes4.recycle();
                TypedArray typedArrayObtainStyledAttributes5 = xq1Var.obtainStyledAttributes(attributeSet, kv.e);
                if (typedArrayObtainStyledAttributes5.hasValue(0)) {
                    d7b.p(appCompatRatingBar, typedArrayObtainStyledAttributes5.getString(0));
                }
                typedArrayObtainStyledAttributes5.recycle();
                TypedArray typedArrayObtainStyledAttributes6 = xq1Var.obtainStyledAttributes(attributeSet, kv.f);
                if (typedArrayObtainStyledAttributes6.hasValue(0)) {
                    boolean z2 = typedArrayObtainStyledAttributes6.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = d7b.a;
                    new n6b(0).e(appCompatRatingBar, Boolean.valueOf(z2));
                }
                typedArrayObtainStyledAttributes6.recycle();
            }
        }
        return appCompatRatingBar;
    }

    public final void q(int i2, cu cuVar, hh6 hh6Var) {
        if (hh6Var == null) {
            if (cuVar == null && i2 >= 0) {
                cu[] cuVarArr = this.L;
                if (i2 < cuVarArr.length) {
                    cuVar = cuVarArr[i2];
                }
            }
            if (cuVar != null) {
                hh6Var = cuVar.f2572h;
            }
        }
        if ((cuVar == null || cuVar.m) && !this.Q) {
            yt ytVar = this.m;
            Window.Callback callback = this.l.getCallback();
            ytVar.getClass();
            try {
                ytVar.e = true;
                callback.onPanelClosed(i2, hh6Var);
            } finally {
                ytVar.e = false;
            }
        }
    }

    public final void r(hh6 hh6Var) {
        if (this.K) {
            return;
        }
        this.K = true;
        ((ActionBarOverlayLayout) this.r).f();
        Window.Callback callback = this.l.getCallback();
        if (callback != null && !this.Q) {
            callback.onPanelClosed(108, hh6Var);
        }
        this.K = false;
    }

    public final void s(cu cuVar, boolean z) {
        bu buVar;
        p42 p42Var;
        if (z && cuVar.a == 0 && (p42Var = this.r) != null && ((ActionBarOverlayLayout) p42Var).o()) {
            r(cuVar.f2572h);
            return;
        }
        WindowManager windowManager = (WindowManager) this.k.getSystemService("window");
        if (windowManager != null && cuVar.m && (buVar = cuVar.e) != null) {
            windowManager.removeView(buVar);
            if (z) {
                q(cuVar.a, cuVar, null);
            }
        }
        cuVar.k = false;
        cuVar.l = false;
        cuVar.m = false;
        cuVar.f = null;
        cuVar.n = true;
        if (this.M == cuVar) {
            this.M = null;
        }
        if (cuVar.a == 0) {
            J();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00df  */
    /* JADX WARN: Code duplicated, block: B:78:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00fe A[RETURN] */
    public final boolean u(KeyEvent keyEvent) {
        View decorView;
        int keyCode;
        cu cuVarA;
        p42 p42Var;
        boolean z;
        boolean zK;
        boolean zH;
        AudioManager audioManager;
        cu cuVarA2;
        Object obj = this.j;
        if ((!(obj instanceof sl5) && !(obj instanceof fu)) || (decorView = this.l.getDecorView()) == null || !yzb.l(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                yt ytVar = this.m;
                Window.Callback callback = this.l.getCallback();
                ytVar.getClass();
                try {
                    ytVar.d = true;
                    boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                    ytVar.d = false;
                    if (!zDispatchKeyEvent) {
                        keyCode = keyEvent.getKeyCode();
                        if (keyEvent.getAction() == 0) {
                            if (keyCode != 4) {
                                this.N = (keyEvent.getFlags() & 128) != 0;
                                return false;
                            }
                            if (keyCode == 82) {
                                if (keyEvent.getRepeatCount() == 0) {
                                    cuVarA2 = A(0);
                                    if (!cuVarA2.m) {
                                        H(cuVarA2, keyEvent);
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (keyCode != 4) {
                            if (keyCode == 82) {
                                if (this.u == null) {
                                    cuVarA = A(0);
                                    p42Var = this.r;
                                    Context context = this.k;
                                    if (p42Var != null || !((ActionBarOverlayLayout) p42Var).d() || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                        z = cuVarA.m;
                                        if (!z || cuVarA.l) {
                                            s(cuVarA, true);
                                            zK = z;
                                        } else if (cuVarA.k) {
                                            if (cuVarA.o) {
                                                cuVarA.k = false;
                                                zH = H(cuVarA, keyEvent);
                                            } else {
                                                zH = true;
                                            }
                                            if (zH) {
                                                F(cuVarA, keyEvent);
                                                zK = true;
                                            } else {
                                                zK = false;
                                            }
                                        } else {
                                            zK = false;
                                        }
                                    } else if (((ActionBarOverlayLayout) this.r).o()) {
                                        zK = ((ActionBarOverlayLayout) this.r).k();
                                    } else if (this.Q || !H(cuVarA, keyEvent)) {
                                        zK = false;
                                    } else {
                                        zK = ((ActionBarOverlayLayout) this.r).s();
                                    }
                                    if (zK && (audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio")) != null) {
                                        audioManager.playSoundEffect(0);
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (E()) {
                            return false;
                        }
                    }
                } catch (Throwable th) {
                    ytVar.d = false;
                    throw th;
                }
            } else {
                keyCode = keyEvent.getKeyCode();
                if (keyEvent.getAction() == 0) {
                    if (keyCode != 4) {
                        this.N = (keyEvent.getFlags() & 128) != 0;
                        return false;
                    }
                    if (keyCode == 82) {
                        if (keyEvent.getRepeatCount() == 0) {
                            cuVarA2 = A(0);
                            if (!cuVarA2.m) {
                                H(cuVarA2, keyEvent);
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (keyCode != 4) {
                    if (keyCode == 82) {
                        if (this.u == null) {
                            cuVarA = A(0);
                            p42Var = this.r;
                            Context context2 = this.k;
                            if (p42Var != null) {
                                z = cuVarA.m;
                                if (z) {
                                    s(cuVarA, true);
                                    zK = z;
                                } else {
                                    s(cuVarA, true);
                                    zK = z;
                                }
                            } else {
                                z = cuVarA.m;
                                if (z) {
                                    s(cuVarA, true);
                                    zK = z;
                                } else {
                                    s(cuVarA, true);
                                    zK = z;
                                }
                            }
                            if (zK) {
                                audioManager.playSoundEffect(0);
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (E()) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // defpackage.fh6
    public final void v(hh6 hh6Var) {
        p42 p42Var = this.r;
        if (p42Var == null || !((ActionBarOverlayLayout) p42Var).d() || (ViewConfiguration.get(this.k).hasPermanentMenuKey() && !((ActionBarOverlayLayout) this.r).n())) {
            cu cuVarA = A(0);
            cuVarA.n = true;
            s(cuVarA, false);
            F(cuVarA, null);
            return;
        }
        Window.Callback callback = this.l.getCallback();
        if (((ActionBarOverlayLayout) this.r).o()) {
            ((ActionBarOverlayLayout) this.r).k();
            if (this.Q) {
                return;
            }
            callback.onPanelClosed(108, A(0).f2572h);
            return;
        }
        if (callback == null || this.Q) {
            return;
        }
        if (this.Y && (1 & this.Z) != 0) {
            View decorView = this.l.getDecorView();
            rv5 rv5Var = this.a0;
            decorView.removeCallbacks(rv5Var);
            rv5Var.run();
        }
        cu cuVarA2 = A(0);
        hh6 hh6Var2 = cuVarA2.f2572h;
        if (hh6Var2 == null || cuVarA2.o || !callback.onPreparePanel(0, cuVarA2.g, hh6Var2)) {
            return;
        }
        callback.onMenuOpened(108, cuVarA2.f2572h);
        ((ActionBarOverlayLayout) this.r).s();
    }

    @Override // defpackage.fh6
    public final boolean w(hh6 hh6Var, MenuItem menuItem) {
        cu cuVar;
        Window.Callback callback = this.l.getCallback();
        if (callback != null && !this.Q) {
            hh6 hh6VarL = hh6Var.l();
            cu[] cuVarArr = this.L;
            int length = cuVarArr != null ? cuVarArr.length : 0;
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    cuVar = cuVarArr[i2];
                    if (cuVar != null && cuVar.f2572h == hh6VarL) {
                        break;
                    }
                    i2++;
                } else {
                    cuVar = null;
                    break;
                }
            }
            if (cuVar != null) {
                return callback.onMenuItemSelected(cuVar.a, menuItem);
            }
        }
        return false;
    }

    public final void x(int i2) {
        cu cuVarA = A(i2);
        if (cuVarA.f2572h != null) {
            Bundle bundle = new Bundle();
            cuVarA.f2572h.v(bundle);
            if (bundle.size() > 0) {
                cuVarA.p = bundle;
            }
            cuVarA.f2572h.B();
            cuVarA.f2572h.clear();
        }
        cuVarA.o = true;
        cuVarA.n = true;
        if ((i2 == 108 || i2 == 0) && this.r != null) {
            cu cuVarA2 = A(0);
            cuVarA2.k = false;
            H(cuVarA2, null);
        }
    }

    public final void y() {
        ViewGroup viewGroup;
        if (this.z) {
            return;
        }
        Context context = this.k;
        int[] iArr = ef8.k;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE)) {
            typedArrayObtainStyledAttributes.recycle();
            j2b.h("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
            return;
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            g(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(Sdk.SDKError.Reason.ASSET_FAILED_STATUS_CODE_VALUE, false)) {
            g(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(Sdk.SDKError.Reason.PROTOBUF_SERIALIZATION_ERROR_VALUE, false)) {
            g(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(Sdk.SDKError.Reason.JSON_ENCODE_ERROR_VALUE, false)) {
            g(10);
        }
        this.I = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        z();
        this.l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.J) {
            viewGroup = this.H ? (ViewGroup) layoutInflaterFrom.inflate(com.newleaf.app.android.victor.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.newleaf.app.android.victor.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.I) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.newleaf.app.android.victor.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.G = false;
            this.F = false;
        } else if (this.F) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.newleaf.app.android.victor.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new xq1(context, typedValue.resourceId) : context).inflate(com.newleaf.app.android.victor.R.layout.abc_screen_toolbar, (ViewGroup) null);
            p42 p42Var = (p42) viewGroup.findViewById(com.newleaf.app.android.victor.R.id.decor_content_parent);
            this.r = p42Var;
            p42Var.setWindowCallback(this.l.getCallback());
            if (this.G) {
                ((ActionBarOverlayLayout) this.r).m(109);
            }
            if (this.D) {
                ((ActionBarOverlayLayout) this.r).m(2);
            }
            if (this.E) {
                ((ActionBarOverlayLayout) this.r).m(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            StringBuilder sb = new StringBuilder("AppCompat does not support the current theme features: { windowActionBar: ");
            sb.append(this.F);
            sb.append(", windowActionBarOverlay: ");
            sb.append(this.G);
            sb.append(", android:windowIsFloating: ");
            sb.append(this.I);
            sb.append(", windowActionModeOverlay: ");
            sb.append(this.H);
            sb.append(", windowNoTitle: ");
            zg0.p(js1.l(sb, this.J, " }"));
            return;
        }
        tt ttVar = new tt(this);
        WeakHashMap weakHashMap = d7b.a;
        r6b.u(viewGroup, ttVar);
        if (this.r == null) {
            this.B = (TextView) viewGroup.findViewById(com.newleaf.app.android.victor.R.id.title);
        }
        boolean z = cfb.a;
        try {
            Method method = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            method.invoke(viewGroup, null);
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.newleaf.app.android.victor.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new tt(this));
        this.A = viewGroup;
        Object obj = this.j;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.q;
        if (!TextUtils.isEmpty(title)) {
            p42 p42Var2 = this.r;
            if (p42Var2 != null) {
                p42Var2.setWindowTitle(title);
            } else {
                f5 f5Var = this.o;
                if (f5Var != null) {
                    f5Var.n(title);
                } else {
                    TextView textView = this.B;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.A.findViewById(R.id.content);
        View decorView = this.l.getDecorView();
        contentFrameLayout2.g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        if (contentFrameLayout2.isLaidOut()) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE)) {
            typedArrayObtainStyledAttributes2.getValue(Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE)) {
            typedArrayObtainStyledAttributes2.getValue(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(120)) {
            typedArrayObtainStyledAttributes2.getValue(120, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(Sdk.SDKError.Reason.TPAT_ERROR_VALUE)) {
            typedArrayObtainStyledAttributes2.getValue(Sdk.SDKError.Reason.TPAT_ERROR_VALUE, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.z = true;
        cu cuVarA = A(0);
        if (this.Q || cuVarA.f2572h != null) {
            return;
        }
        C(108);
    }

    public final void z() {
        if (this.l == null) {
            Object obj = this.j;
            if (obj instanceof Activity) {
                o(((Activity) obj).getWindow());
            }
        }
        if (this.l != null) {
            return;
        }
        j2b.h("We have not been given a Window");
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
