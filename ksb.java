package defpackage;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.j;
import androidx.appcompat.widget.l;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ksb extends f5 implements k5 {
    public Context a;
    public Context b;
    public final Activity c;
    public ActionBarOverlayLayout d;
    public ActionBarContainer e;
    public q42 f;
    public ActionBarContextView g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f3524h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3525i;
    public jsb j;
    public jsb k;
    public pz l;
    public boolean m;
    public final ArrayList n;
    public int o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;
    public idb t;
    public boolean u;
    public boolean v;
    public final isb w;
    public final isb x;
    public final qza y;
    public static final AccelerateInterpolator z = new AccelerateInterpolator();
    public static final DecelerateInterpolator A = new DecelerateInterpolator();

    public ksb(Activity activity, boolean z2) {
        new ArrayList();
        this.n = new ArrayList();
        this.o = 0;
        this.p = true;
        this.s = true;
        this.w = new isb(this, 0);
        this.x = new isb(this, 1);
        this.y = new qza(this);
        this.c = activity;
        View decorView = activity.getWindow().getDecorView();
        q(decorView);
        if (z2) {
            return;
        }
        this.f3524h = decorView.findViewById(R.id.content);
    }

    @Override // defpackage.f5
    public final boolean b() {
        j jVar;
        q42 q42Var = this.f;
        if (q42Var == null || (jVar = ((l) q42Var).a.M) == null || jVar.b == null) {
            return false;
        }
        j jVar2 = ((l) q42Var).a.M;
        qh6 qh6Var = jVar2 == null ? null : jVar2.b;
        if (qh6Var == null) {
            return true;
        }
        qh6Var.collapseActionView();
        return true;
    }

    @Override // defpackage.f5
    public final void c(boolean z2) {
        if (z2 == this.m) {
            return;
        }
        this.m = z2;
        ArrayList arrayList = this.n;
        if (arrayList.size() > 0) {
            throw dv9.d(0, arrayList);
        }
    }

    @Override // defpackage.f5
    public final int d() {
        return ((l) this.f).b;
    }

    @Override // defpackage.f5
    public final Context e() {
        if (this.b == null) {
            TypedValue typedValue = new TypedValue();
            this.a.getTheme().resolveAttribute(com.newleaf.app.android.victor.R.attr.actionBarWidgetTheme, typedValue, true);
            int i2 = typedValue.resourceId;
            if (i2 != 0) {
                this.b = new ContextThemeWrapper(this.a, i2);
            } else {
                this.b = this.a;
            }
        }
        return this.b;
    }

    @Override // defpackage.f5
    public final void g() {
        r(this.a.getResources().getBoolean(com.newleaf.app.android.victor.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // defpackage.f5
    public final boolean i(int i2, KeyEvent keyEvent) {
        hh6 hh6Var;
        jsb jsbVar = this.j;
        if (jsbVar == null || (hh6Var = jsbVar.d) == null) {
            return false;
        }
        hh6Var.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return hh6Var.performShortcut(i2, keyEvent, 0);
    }

    @Override // defpackage.f5
    public final void l(boolean z2) {
        if (this.f3525i) {
            return;
        }
        int i2 = z2 ? 4 : 0;
        l lVar = (l) this.f;
        int i3 = lVar.b;
        this.f3525i = true;
        lVar.a((i2 & 4) | (i3 & (-5)));
    }

    @Override // defpackage.f5
    public final void m(boolean z2) {
        idb idbVar;
        this.u = z2;
        if (z2 || (idbVar = this.t) == null) {
            return;
        }
        idbVar.a();
    }

    @Override // defpackage.f5
    public final void n(CharSequence charSequence) {
        l lVar = (l) this.f;
        if (lVar.g) {
            return;
        }
        Toolbar toolbar = lVar.a;
        lVar.f105h = charSequence;
        if ((lVar.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (lVar.g) {
                d7b.p(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // defpackage.f5
    public final x5 o(pz pzVar) {
        jsb jsbVar = this.j;
        if (jsbVar != null) {
            jsbVar.a();
        }
        this.d.setHideOnContentScrollEnabled(false);
        this.g.e();
        jsb jsbVar2 = new jsb(this, this.g.getContext(), pzVar);
        hh6 hh6Var = jsbVar2.d;
        hh6Var.B();
        try {
            boolean zN = ((w5) jsbVar2.e.a).n(jsbVar2, hh6Var);
            hh6Var.A();
            if (!zN) {
                return null;
            }
            this.j = jsbVar2;
            jsbVar2.g();
            this.g.c(jsbVar2);
            p(true);
            return jsbVar2;
        } catch (Throwable th) {
            hh6Var.A();
            throw th;
        }
    }

    public final void p(boolean z2) {
        hdb hdbVarI;
        hdb hdbVarI2;
        boolean z3 = this.r;
        if (z2) {
            if (!z3) {
                this.r = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.d;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                s(false);
            }
        } else if (z3) {
            this.r = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.d;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            s(false);
        }
        boolean zIsLaidOut = this.e.isLaidOut();
        q42 q42Var = this.f;
        if (!zIsLaidOut) {
            if (z2) {
                ((l) q42Var).a.setVisibility(4);
                this.g.setVisibility(0);
                return;
            } else {
                ((l) q42Var).a.setVisibility(0);
                this.g.setVisibility(8);
                return;
            }
        }
        if (z2) {
            l lVar = (l) q42Var;
            hdbVarI = d7b.a(lVar.a);
            hdbVarI.a(0.0f);
            hdbVarI.c(100L);
            hdbVarI.d(new ffa(lVar, 4));
            hdbVarI2 = this.g.i(0, 200L);
        } else {
            l lVar2 = (l) q42Var;
            hdb hdbVarA = d7b.a(lVar2.a);
            hdbVarA.a(1.0f);
            hdbVarA.c(200L);
            hdbVarA.d(new ffa(lVar2, 0));
            hdbVarI = this.g.i(8, 100L);
            hdbVarI2 = hdbVarA;
        }
        idb idbVar = new idb();
        ArrayList arrayList = idbVar.a;
        arrayList.add(hdbVarI);
        View view = (View) hdbVarI.a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) hdbVarI2.a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(hdbVarI2);
        idbVar.b();
    }

    public final void q(View view) {
        q42 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.newleaf.app.android.victor.R.id.decor_content_parent);
        this.d = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.newleaf.app.android.victor.R.id.action_bar);
        if (callbackFindViewById instanceof q42) {
            wrapper = (q42) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f = wrapper;
        this.g = (ActionBarContextView) view.findViewById(com.newleaf.app.android.victor.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.newleaf.app.android.victor.R.id.action_bar_container);
        this.e = actionBarContainer;
        q42 q42Var = this.f;
        if (q42Var == null || this.g == null || actionBarContainer == null) {
            j2b.h(ksb.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
            return;
        }
        Context context = ((l) q42Var).a.getContext();
        this.a = context;
        if ((((l) this.f).b & 4) != 0) {
            this.f3525i = true;
        }
        int i2 = context.getApplicationInfo().targetSdkVersion;
        this.f.getClass();
        r(context.getResources().getBoolean(com.newleaf.app.android.victor.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(null, ef8.a, com.newleaf.app.android.victor.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.d;
            if (!actionBarOverlayLayout2.g) {
                j2b.h("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
                return;
            } else {
                this.v = true;
                actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
            }
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.e;
            WeakHashMap weakHashMap = d7b.a;
            r6b.s(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void r(boolean z2) {
        if (z2) {
            this.e.setTabContainer(null);
            ((l) this.f).getClass();
        } else {
            ((l) this.f).getClass();
            this.e.setTabContainer(null);
        }
        this.f.getClass();
        ((l) this.f).a.setCollapsible(false);
        this.d.setHasNonEmbeddedTabs(false);
    }

    public final void s(boolean z2) {
        boolean z3 = this.r || !this.q;
        boolean z4 = this.s;
        int i2 = 5;
        qza qzaVar = this.y;
        View view = this.f3524h;
        if (!z3) {
            if (z4) {
                this.s = false;
                idb idbVar = this.t;
                if (idbVar != null) {
                    idbVar.a();
                }
                int i3 = this.o;
                isb isbVar = this.w;
                if (i3 != 0 || (!this.u && !z2)) {
                    isbVar.c();
                    return;
                }
                this.e.setAlpha(1.0f);
                this.e.setTransitioning(true);
                idb idbVar2 = new idb();
                float f = -this.e.getHeight();
                if (z2) {
                    int[] iArr = {0, 0};
                    this.e.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                hdb hdbVarA = d7b.a(this.e);
                hdbVarA.e(f);
                View view2 = (View) hdbVarA.a.get();
                if (view2 != null) {
                    view2.animate().setUpdateListener(qzaVar != null ? new dt(i2, qzaVar, view2) : null);
                }
                boolean z5 = idbVar2.e;
                ArrayList arrayList = idbVar2.a;
                if (!z5) {
                    arrayList.add(hdbVarA);
                }
                if (this.p && view != null) {
                    hdb hdbVarA2 = d7b.a(view);
                    hdbVarA2.e(f);
                    if (!idbVar2.e) {
                        arrayList.add(hdbVarA2);
                    }
                }
                boolean z6 = idbVar2.e;
                if (!z6) {
                    idbVar2.c = z;
                }
                if (!z6) {
                    idbVar2.b = 250L;
                }
                if (!z6) {
                    idbVar2.d = isbVar;
                }
                this.t = idbVar2;
                idbVar2.b();
                return;
            }
            return;
        }
        if (z4) {
            return;
        }
        this.s = true;
        idb idbVar3 = this.t;
        if (idbVar3 != null) {
            idbVar3.a();
        }
        this.e.setVisibility(0);
        int i4 = this.o;
        isb isbVar2 = this.x;
        if (i4 == 0 && (this.u || z2)) {
            this.e.setTranslationY(0.0f);
            float f2 = -this.e.getHeight();
            if (z2) {
                int[] iArr2 = {0, 0};
                this.e.getLocationInWindow(iArr2);
                f2 -= iArr2[1];
            }
            this.e.setTranslationY(f2);
            idb idbVar4 = new idb();
            hdb hdbVarA3 = d7b.a(this.e);
            hdbVarA3.e(0.0f);
            View view3 = (View) hdbVarA3.a.get();
            if (view3 != null) {
                view3.animate().setUpdateListener(qzaVar != null ? new dt(i2, qzaVar, view3) : null);
            }
            boolean z7 = idbVar4.e;
            ArrayList arrayList2 = idbVar4.a;
            if (!z7) {
                arrayList2.add(hdbVarA3);
            }
            if (this.p && view != null) {
                view.setTranslationY(f2);
                hdb hdbVarA4 = d7b.a(view);
                hdbVarA4.e(0.0f);
                if (!idbVar4.e) {
                    arrayList2.add(hdbVarA4);
                }
            }
            boolean z8 = idbVar4.e;
            if (!z8) {
                idbVar4.c = A;
            }
            if (!z8) {
                idbVar4.b = 250L;
            }
            if (!z8) {
                idbVar4.d = isbVar2;
            }
            this.t = idbVar4;
            idbVar4.b();
        } else {
            this.e.setAlpha(1.0f);
            this.e.setTranslationY(0.0f);
            if (this.p && view != null) {
                view.setTranslationY(0.0f);
            }
            isbVar2.c();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.d;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = d7b.a;
            p6b.c(actionBarOverlayLayout);
        }
    }

    public ksb(Dialog dialog) {
        new ArrayList();
        this.n = new ArrayList();
        this.o = 0;
        this.p = true;
        this.s = true;
        this.w = new isb(this, 0);
        this.x = new isb(this, 1);
        this.y = new qza(this);
        q(dialog.getWindow().getDecorView());
    }
}
