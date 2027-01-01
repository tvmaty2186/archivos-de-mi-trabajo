package razerdp.basepopup;

import android.animation.Animator;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleObserver;
import com.newleaf.app.android.victor.R;
import defpackage.bh7;
import defpackage.c6;
import defpackage.cp3;
import defpackage.ds5;
import defpackage.ec;
import defpackage.eg0;
import defpackage.fg0;
import defpackage.jg0;
import defpackage.me7;
import defpackage.py5;
import defpackage.qhc;
import defpackage.s5;
import defpackage.uz;
import defpackage.w38;
import defpackage.z38;
import defpackage.zk;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class b implements PopupWindow.OnDismissListener, LifecycleObserver {
    public static final int k = Color.parseColor("#8f000000");
    public View a;
    public boolean b;
    public final a c;
    public Activity d;
    public Activity e;
    public boolean f;
    public z38 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View f4030h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f4031i;
    public s5 j;

    public b(Activity activity) {
        this.e = activity;
        a();
        a aVar = new a();
        aVar.e = 0;
        BasePopupWindow$Priority basePopupWindow$Priority = BasePopupWindow$Priority.NORMAL;
        aVar.f = basePopupWindow$Priority;
        aVar.g = BasePopupHelper$ShowMode.SCREEN;
        aVar.f4028h = R.id.base_popup_content_root;
        aVar.f4029i = 151916733;
        aVar.q = false;
        aVar.t = 350L;
        BasePopupWindow$GravityMode basePopupWindow$GravityMode = BasePopupWindow$GravityMode.RELATIVE_TO_ANCHOR;
        aVar.u = basePopupWindow$GravityMode;
        aVar.v = basePopupWindow$GravityMode;
        aVar.w = 0;
        aVar.x = 80;
        aVar.z = new ColorDrawable(k);
        aVar.A = 48;
        aVar.C = 1;
        aVar.I = 805306368;
        aVar.J = 268435456;
        aVar.K = true;
        aVar.L = new c6(aVar, 5);
        new HashMap();
        aVar.y = new Rect();
        aVar.G = new Rect();
        aVar.H = new Rect();
        aVar.a = this;
        aVar.b = new WeakHashMap();
        aVar.n = new AlphaAnimation(0.0f, 1.0f);
        aVar.o = new AlphaAnimation(1.0f, 0.0f);
        aVar.n.setFillAfter(true);
        aVar.n.setInterpolator(new DecelerateInterpolator());
        aVar.n.setDuration(Resources.getSystem().getInteger(android.R.integer.config_shortAnimTime));
        aVar.p = true;
        aVar.o.setFillAfter(true);
        aVar.o.setInterpolator(new DecelerateInterpolator());
        aVar.o.setDuration(Resources.getSystem().getInteger(android.R.integer.config_shortAnimTime));
        this.c = aVar;
        aVar.f = basePopupWindow$Priority;
    }

    public static void h(Exception exc) {
        razerdp.util.log.b.b("BasePopupWindow", "onShowError: ", exc);
        razerdp.util.log.b.a("BasePopupWindow", exc.getMessage());
    }

    public final void a() {
        if (this.d != null) {
            return;
        }
        Activity activity = this.e;
        int i2 = 1;
        Activity activityS = activity != null ? bh7.s(activity, true) : null;
        if (activityS == null) {
            WeakReference weakReference = (WeakReference) fg0.a.b;
            activityS = weakReference != null ? (Activity) weakReference.get() : null;
        }
        if (activityS == null) {
            return;
        }
        ComponentCallbacks2 componentCallbacks2 = this.e;
        if (componentCallbacks2 instanceof ds5) {
            ds5 ds5Var = (ds5) componentCallbacks2;
            ComponentCallbacks2 componentCallbacks3 = this.d;
            if (componentCallbacks3 instanceof ds5) {
                ((ds5) componentCallbacks3).getLifecycle().c(this);
            }
            ds5Var.getLifecycle().a(this);
        } else if (activityS instanceof ds5) {
            ds5 ds5Var2 = (ds5) activityS;
            ComponentCallbacks2 componentCallbacks4 = this.d;
            if (componentCallbacks4 instanceof ds5) {
                ((ds5) componentCallbacks4).getLifecycle().c(this);
            }
            ds5Var2.getLifecycle().a(this);
        } else {
            activityS.getWindow().getDecorView().addOnAttachStateChangeListener(new zk(this, i2));
        }
        this.d = activityS;
        s5 s5Var = this.j;
        if (s5Var != null) {
            s5Var.run();
        }
    }

    public final void b(boolean z) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new BasePopupWindow$CalledFromWrongThreadException(bh7.w(R.string.basepopup_error_thread, new Object[0]));
        }
        if (this.f4030h == null) {
            return;
        }
        boolean zD = d();
        a aVar = this.c;
        if (zD) {
            aVar.a(z);
        } else if (aVar.d) {
            aVar.d = false;
            aVar.c = new uz(aVar, z, 2);
        }
    }

    public final View c(int i2) {
        View view = this.f4030h;
        if (view != null && i2 != 0) {
            return view.findViewById(i2);
        }
        Log.e("BasePopupWindow", "contentView is null,please call setContentView() before findViewById()");
        return null;
    }

    public final boolean d() {
        z38 z38Var = this.g;
        if (z38Var == null) {
            return false;
        }
        return z38Var.isShowing() || (this.c.e & 1) != 0;
    }

    public abstract AnimationSet e();

    public abstract AnimationSet f();

    public abstract void g(Rect rect, Rect rect2);

    public final void i(int i2) {
        View viewInflate;
        a aVar = this.c;
        Context context = this.d;
        if (context == null) {
            context = py5.e;
        }
        aVar.getClass();
        try {
            viewInflate = LayoutInflater.from(context).inflate(i2, (ViewGroup) new FrameLayout(context), false);
            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
            if (layoutParams != null) {
                if (aVar.w == 0) {
                    if (layoutParams instanceof LinearLayout.LayoutParams) {
                        aVar.w = ((LinearLayout.LayoutParams) layoutParams).gravity;
                    } else if (layoutParams instanceof FrameLayout.LayoutParams) {
                        aVar.w = ((FrameLayout.LayoutParams) layoutParams).gravity;
                    }
                }
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    aVar.D = new ViewGroup.MarginLayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
                } else {
                    aVar.D = new ViewGroup.MarginLayoutParams(layoutParams);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            viewInflate = null;
        }
        s5 s5Var = new s5(6, this, viewInflate);
        this.j = s5Var;
        if (this.d == null) {
            return;
        }
        s5Var.run();
    }

    public final void j(View view) {
        int i2;
        a aVar = this.c;
        aVar.getClass();
        boolean z = view != null;
        int i3 = aVar.f4029i;
        if (z) {
            aVar.f4029i = i3 | 512;
        } else {
            aVar.f4029i = i3 & (-513);
        }
        if (z && ((i2 = aVar.w) == 0 || i2 == -1)) {
            aVar.w = 80;
        }
        l(view);
    }

    public final void k() {
        a aVar = this.c;
        try {
            this.g.b();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            aVar.f();
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void l(View view) {
        Activity activityS;
        boolean z = false;
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new BasePopupWindow$CalledFromWrongThreadException(bh7.w(R.string.basepopup_error_thread, new Object[0]));
        }
        a aVar = this.c;
        int i2 = 1;
        aVar.d = true;
        a();
        if (this.d == null) {
            py5 py5Var = fg0.a;
            WeakReference weakReference = (WeakReference) py5Var.b;
            if ((weakReference != null ? (Activity) weakReference.get() : null) != null) {
                h(new NullPointerException(bh7.w(R.string.basepopup_error_non_act_context, new Object[0])));
                return;
            }
            ec ecVar = new ec(this, i2, view, z);
            if (((cp3) py5Var.c) == null) {
                py5Var.c = new cp3(0);
            }
            ((cp3) py5Var.c).observeForever(ecVar);
            return;
        }
        if (d() || this.f4030h == null) {
            return;
        }
        if (this.b) {
            h(new IllegalAccessException(bh7.w(R.string.basepopup_error_destroyed, new Object[0])));
            return;
        }
        Activity activity = this.e;
        View viewFindViewById = (activity == null || (activityS = bh7.s(activity, true)) == null) ? null : activityS.findViewById(android.R.id.content);
        View view2 = viewFindViewById != null ? viewFindViewById : null;
        this.a = view2;
        if (view2 == null) {
            h(new NullPointerException(bh7.w(R.string.basepopup_error_decorview, bh7.w(R.string.basepopup_host, String.valueOf(this.e)))));
            return;
        }
        IBinder windowToken = view2.getWindowToken();
        Activity activity2 = this.e;
        if (windowToken == null) {
            h(new IllegalStateException(bh7.w(R.string.basepopup_window_not_prepare, bh7.w(R.string.basepopup_host, String.valueOf(activity2)))));
            if (this.f) {
                return;
            }
            this.f = true;
            view2.addOnAttachStateChangeListener(new jg0(this, view));
            return;
        }
        razerdp.util.log.b.a("BasePopupWindow", bh7.w(R.string.basepopup_window_prepared, bh7.w(R.string.basepopup_host, String.valueOf(activity2))));
        aVar.h(view, false);
        try {
            if (d()) {
                h(new IllegalStateException(bh7.w(R.string.basepopup_has_been_shown, new Object[0])));
                return;
            }
            aVar.g();
            this.g.showAtLocation(view2, 0, 0, 0);
            razerdp.util.log.b.a("BasePopupWindow", bh7.w(R.string.basepopup_shown_successful, new Object[0]));
        } catch (Exception e) {
            e.printStackTrace();
            k();
            h(e);
        }
    }

    @me7(Lifecycle$Event.ON_DESTROY)
    public void onDestroy() {
        View view;
        this.b = true;
        razerdp.util.log.b.a("BasePopupWindow", "onDestroy");
        a aVar = this.c;
        Animation animation = aVar.k;
        if (animation != null) {
            animation.cancel();
        }
        b bVar = aVar.a;
        if (bVar != null && aVar.K) {
            qhc.o(bVar.d);
        }
        c6 c6Var = aVar.L;
        if (c6Var != null) {
            c6Var.run();
        }
        z38 z38Var = this.g;
        if (z38Var != null) {
            z38Var.a(true);
        }
        b bVar2 = aVar.a;
        if (bVar2 != null && (view = bVar2.f4031i) != null) {
            view.removeCallbacks(aVar.L);
        }
        WeakHashMap weakHashMap = aVar.b;
        if (weakHashMap != null) {
            weakHashMap.clear();
        }
        Object[] objArr = {aVar.j, aVar.k, null, null, aVar.n, aVar.o};
        HashMap map = w38.a;
        for (int i2 = 0; i2 < 6; i2++) {
            Object obj = objArr[i2];
            if (obj instanceof Animation) {
                Animation animation2 = (Animation) obj;
                animation2.cancel();
                animation2.setAnimationListener(null);
            }
            if (obj instanceof Animator) {
                Animator animator = (Animator) obj;
                animator.cancel();
                animator.removeAllListeners();
            }
        }
        eg0 eg0Var = aVar.E;
        if (eg0Var != null) {
            eg0Var.b = null;
        }
        if (aVar.F != null) {
            try {
                aVar.a.d.getWindow().getDecorView().getViewTreeObserver().removeOnGlobalLayoutListener(aVar.F);
            } catch (Exception e) {
                razerdp.util.log.b.b("BasePopup", e);
            }
        }
        aVar.e = 0;
        aVar.L = null;
        aVar.j = null;
        aVar.k = null;
        aVar.n = null;
        aVar.o = null;
        aVar.b = null;
        aVar.a = null;
        aVar.z = null;
        aVar.B = null;
        aVar.E = null;
        aVar.F = null;
        aVar.c = null;
        this.j = null;
        this.e = null;
        this.a = null;
        this.g = null;
        this.f4031i = null;
        this.f4030h = null;
        this.d = null;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.c.getClass();
    }
}
