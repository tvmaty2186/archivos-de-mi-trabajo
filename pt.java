package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import com.facebook.datasource.c;
import com.facebook.datasource.e;
import com.facebook.drawee.components.DraweeEventTracker$Event;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class pt {
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public boolean d;
    public boolean e;
    public boolean f;
    public Object g;

    public pt(d74 d74Var) {
        this.a = 2;
        this.d = false;
        this.e = false;
        this.f = true;
        this.b = null;
        this.c = e13.c ? new e13() : e13.b;
        if (d74Var != null) {
            j(d74Var);
        }
    }

    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.g;
        Drawable drawableA = em1.a(compoundButton);
        if (drawableA != null) {
            if (this.d || this.e) {
                Drawable drawableMutate = drawableA.mutate();
                if (this.d) {
                    n03.h(drawableMutate, (ColorStateList) this.b);
                }
                if (this.e) {
                    n03.i(drawableMutate, (PorterDuff.Mode) this.c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public void b() {
        AppCompatCheckedTextView appCompatCheckedTextView = (AppCompatCheckedTextView) this.g;
        Drawable checkMarkDrawable = appCompatCheckedTextView.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.d || this.e) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.d) {
                    n03.h(drawableMutate, (ColorStateList) this.b);
                }
                if (this.e) {
                    n03.i(drawableMutate, (PorterDuff.Mode) this.c);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(appCompatCheckedTextView.getDrawableState());
                }
                appCompatCheckedTextView.setCheckMarkDrawable(drawableMutate);
            }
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
    public void c() {
        u62 u62Var;
        gn0 gn0Var;
        if (this.d) {
            return;
        }
        e13 e13Var = (e13) this.c;
        DraweeEventTracker$Event draweeEventTracker$Event = DraweeEventTracker$Event.ON_ATTACH_CONTROLLER;
        e13Var.a(draweeEventTracker$Event);
        this.d = true;
        d13 d13Var = (d13) this.b;
        if (d13Var != null) {
            q0 q0Var = (q0) d13Var;
            if (q0Var.f != null) {
                w34.y();
                xi3.a.getClass();
                if (nl4.z(2)) {
                    xi3.j(q0.s, "controller %x %s: onAttach: %s", Integer.valueOf(System.identityHashCode(q0Var)), q0Var.f3921h, q0Var.k ? "request already submitted" : "request needs submit");
                }
                q0Var.a.a(draweeEventTracker$Event);
                q0Var.f.getClass();
                q0Var.b.d(q0Var);
                q0Var.j = true;
                if (!q0Var.k) {
                    boolean z = nl4.z(2);
                    w34.y();
                    pq7 pq7Var = (pq7) q0Var;
                    w34.y();
                    try {
                        qg6 qg6Var = pq7Var.u;
                        if (qg6Var == null || (gn0Var = pq7Var.v) == null) {
                            w34.y();
                            u62Var = null;
                        } else {
                            u62 u62Var2 = qg6Var.get(gn0Var);
                            if (u62Var2 == null || ((za1) u62Var2.r()).s0().c) {
                                w34.y();
                                u62Var = u62Var2;
                            } else {
                                u62Var2.close();
                                w34.y();
                                u62Var = null;
                            }
                        }
                        if (u62Var != null) {
                            w34.y();
                            q0Var.m = null;
                            q0Var.k = true;
                            q0Var.l = false;
                            q0Var.a.a(DraweeEventTracker$Event.ON_SUBMIT_CACHE_HIT);
                            q0Var.o(q0Var.m, q0Var.d(u62Var));
                            synchronized (pq7Var) {
                            }
                            q0Var.l(q0Var.f3921h, q0Var.m, u62Var, 1.0f, true, true, true);
                            w34.y();
                            w34.y();
                        } else {
                            q0Var.a.a(DraweeEventTracker$Event.ON_DATASOURCE_SUBMIT);
                            d74 d74Var = q0Var.f;
                            ak3 ak3Var = d74Var.e;
                            if (ak3Var.c(3) != null) {
                                ak3Var.r++;
                                d74Var.i(0.0f);
                                ak3Var.b();
                                ak3Var.a();
                            }
                            q0Var.k = true;
                            q0Var.l = false;
                            w34.y();
                            xi3.a.getClass();
                            if (z) {
                                xi3.k(Integer.valueOf(System.identityHashCode(pq7Var)), pq7.class, "controller %x: getDataSource");
                            }
                            e eVar = (e) pq7Var.w.get();
                            w34.y();
                            q0Var.m = eVar;
                            q0Var.o(eVar, null);
                            if (z) {
                                xi3.j(q0.s, "controller %x %s: submitRequest: dataSource: %x", Integer.valueOf(System.identityHashCode(q0Var)), q0Var.f3921h, Integer.valueOf(System.identityHashCode(q0Var.m)));
                            }
                            ((c) q0Var.m).k(new o0(q0Var, q0Var.f3921h, q0Var.m.a()), q0Var.c);
                            w34.y();
                        }
                    } catch (Throwable th) {
                        w34.y();
                        throw th;
                    }
                }
                w34.y();
            }
        }
    }

    public void d() {
        if (this.e && this.f) {
            c();
        } else {
            e();
        }
    }

    public void e() {
        if (this.d) {
            e13 e13Var = (e13) this.c;
            DraweeEventTracker$Event draweeEventTracker$Event = DraweeEventTracker$Event.ON_DETACH_CONTROLLER;
            e13Var.a(draweeEventTracker$Event);
            this.d = false;
            if (f()) {
                q0 q0Var = (q0) ((d13) this.b);
                q0Var.getClass();
                w34.y();
                xi3.a.getClass();
                if (nl4.z(2)) {
                    xi3.i(q0.s, "controller %x %s: onDetach", Integer.valueOf(System.identityHashCode(q0Var)), q0Var.f3921h);
                }
                q0Var.a.a(draweeEventTracker$Event);
                q0Var.j = false;
                oc2 oc2Var = q0Var.b;
                oc2Var.getClass();
                if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
                    synchronized (oc2Var.b) {
                        try {
                            if (!((ArrayList) oc2Var.d).contains(q0Var)) {
                                ((ArrayList) oc2Var.d).add(q0Var);
                                boolean z = ((ArrayList) oc2Var.d).size() == 1;
                                if (z) {
                                    ((Handler) oc2Var.c).post((c6) oc2Var.f);
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else {
                    q0Var.m();
                }
                w34.y();
            }
        }
    }

    public boolean f() {
        d13 d13Var = (d13) this.b;
        return d13Var != null && ((q0) d13Var).f == ((f13) this.g);
    }

    public void g(AttributeSet attributeSet, int i2) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.g;
        Context context = compoundButton.getContext();
        int[] iArr = ef8.n;
        jw jwVarQ = jw.q(context, attributeSet, iArr, i2);
        TypedArray typedArray = (TypedArray) jwVarQ.b;
        d7b.n(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) jwVarQ.b, i2, 0);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(jx6.p(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        compoundButton.setButtonDrawable(jx6.p(compoundButton.getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(jx6.p(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                dm1.c(compoundButton, jwVarQ.g(2));
            }
            if (typedArray.hasValue(3)) {
                dm1.d(compoundButton, a13.c(typedArray.getInt(3, -1), null));
            }
        } finally {
            jwVarQ.r();
        }
    }

    public void h(boolean z) {
        if (this.f == z) {
            return;
        }
        ((e13) this.c).a(z ? DraweeEventTracker$Event.ON_DRAWABLE_SHOW : DraweeEventTracker$Event.ON_DRAWABLE_HIDE);
        this.f = z;
        d();
    }

    public void i(d13 d13Var) {
        e13 e13Var = (e13) this.c;
        boolean z = this.d;
        if (z) {
            e();
        }
        if (f()) {
            e13Var.a(DraweeEventTracker$Event.ON_CLEAR_OLD_CONTROLLER);
            ((pq7) ((d13) this.b)).s(null);
        }
        this.b = d13Var;
        if (d13Var != null) {
            e13Var.a(DraweeEventTracker$Event.ON_SET_CONTROLLER);
            ((pq7) ((d13) this.b)).s((f13) this.g);
        } else {
            e13Var.a(DraweeEventTracker$Event.ON_CLEAR_CONTROLLER);
        }
        if (z) {
            c();
        }
    }

    public void j(f13 f13Var) {
        ((e13) this.c).a(DraweeEventTracker$Event.ON_SET_HIERARCHY);
        boolean zF = f();
        f13 f13Var2 = (f13) this.g;
        f09 f09Var = f13Var2 == null ? null : ((d74) f13Var2).d;
        if (f09Var != null) {
            f09Var.e = null;
        }
        f13Var.getClass();
        this.g = f13Var;
        f09 f09Var2 = ((d74) f13Var).d;
        h(f09Var2 == null || f09Var2.isVisible());
        f13 f13Var3 = (f13) this.g;
        f09 f09Var3 = f13Var3 != null ? ((d74) f13Var3).d : null;
        if (f09Var3 != null) {
            f09Var3.e = this;
        }
        if (zF) {
            ((pq7) ((d13) this.b)).s(f13Var);
        }
    }

    public String toString() {
        switch (this.a) {
            case 2:
                i93 i93VarJ0 = tv.j0(this);
                i93VarJ0.x("controllerAttached", this.d);
                i93VarJ0.x("holderAttached", this.e);
                i93VarJ0.x("drawableVisible", this.f);
                i93VarJ0.y(((e13) this.c).a.toString(), "events");
                return i93VarJ0.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ pt(TextView textView, int i2) {
        this.a = i2;
        this.b = null;
        this.c = null;
        this.d = false;
        this.e = false;
        this.g = textView;
    }
}
