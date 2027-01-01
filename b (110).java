package androidx.activity;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.Lifecycle$State;
import defpackage.abc;
import defpackage.ds5;
import defpackage.fb0;
import defpackage.iy;
import defpackage.kp;
import defpackage.qr5;
import defpackage.vd7;
import defpackage.xd7;
import defpackage.yd7;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final Runnable a;
    public final iy b = new iy();
    public vd7 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public b(Runnable runnable) {
        this.a = runnable;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 33) {
            this.d = i2 >= 34 ? abc.w(new Function1<fb0, Unit>() { // from class: androidx.activity.OnBackPressedDispatcher$1
                {
                    super(1);
                }

                public final void invoke(fb0 fb0Var) {
                    Object objPrevious;
                    fb0Var.getClass();
                    b bVar = this.this$0;
                    iy iyVar = bVar.b;
                    ListIterator listIterator = iyVar.listIterator(iyVar.size());
                    do {
                        if (!listIterator.hasPrevious()) {
                            objPrevious = null;
                            break;
                        }
                        objPrevious = listIterator.previous();
                    } while (!((vd7) objPrevious).a);
                    vd7 vd7Var = (vd7) objPrevious;
                    if (bVar.c != null) {
                        bVar.c();
                    }
                    bVar.c = vd7Var;
                    if (vd7Var != null) {
                        vd7Var.d(fb0Var);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((fb0) obj);
                    return Unit.a;
                }
            }, new Function1<fb0, Unit>() { // from class: androidx.activity.OnBackPressedDispatcher$2
                {
                    super(1);
                }

                public final void invoke(fb0 fb0Var) {
                    Object objPrevious;
                    fb0Var.getClass();
                    b bVar = this.this$0;
                    vd7 vd7Var = bVar.c;
                    if (vd7Var == null) {
                        iy iyVar = bVar.b;
                        ListIterator listIterator = iyVar.listIterator(iyVar.size());
                        do {
                            if (!listIterator.hasPrevious()) {
                                objPrevious = null;
                                break;
                            }
                            objPrevious = listIterator.previous();
                        } while (!((vd7) objPrevious).a);
                        vd7Var = (vd7) objPrevious;
                    }
                    if (vd7Var != null) {
                        vd7Var.c(fb0Var);
                    }
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((fb0) obj);
                    return Unit.a;
                }
            }, new Function0<Unit>() { // from class: androidx.activity.OnBackPressedDispatcher$3
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m4invoke();
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m4invoke() {
                    this.this$0.d();
                }
            }, new Function0<Unit>() { // from class: androidx.activity.OnBackPressedDispatcher$4
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m5invoke();
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m5invoke() {
                    this.this$0.c();
                }
            }) : kp.b(new Function0<Unit>() { // from class: androidx.activity.OnBackPressedDispatcher$5
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Object invoke() {
                    m6invoke();
                    return Unit.a;
                }

                /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
                public final void m6invoke() {
                    this.this$0.d();
                }
            });
        }
    }

    public final void a(ds5 ds5Var, vd7 vd7Var) {
        ds5Var.getClass();
        vd7Var.getClass();
        qr5 lifecycle = ds5Var.getLifecycle();
        if (lifecycle.b() == Lifecycle$State.DESTROYED) {
            return;
        }
        vd7Var.b.add(new xd7(this, lifecycle, vd7Var));
        f();
        vd7Var.c = new OnBackPressedDispatcher$addCallback$1(this);
    }

    public final yd7 b(vd7 vd7Var) {
        vd7Var.getClass();
        this.b.addLast(vd7Var);
        yd7 yd7Var = new yd7(this, vd7Var);
        vd7Var.b.add(yd7Var);
        f();
        vd7Var.c = new OnBackPressedDispatcher$addCancellableCallback$1(this);
        return yd7Var;
    }

    public final void c() {
        Object objPrevious;
        vd7 vd7Var = this.c;
        if (vd7Var == null) {
            iy iyVar = this.b;
            ListIterator<E> listIterator = iyVar.listIterator(iyVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((vd7) objPrevious).a);
            vd7Var = (vd7) objPrevious;
        }
        this.c = null;
        if (vd7Var != null) {
            vd7Var.a();
        }
    }

    public final void d() {
        Object objPrevious;
        vd7 vd7Var = this.c;
        if (vd7Var == null) {
            iy iyVar = this.b;
            ListIterator listIterator = iyVar.listIterator(iyVar.size());
            do {
                if (!listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((vd7) objPrevious).a);
            vd7Var = (vd7) objPrevious;
        }
        this.c = null;
        if (vd7Var != null) {
            vd7Var.b();
        } else {
            this.a.run();
        }
    }

    public final void e(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.d) == null) {
            return;
        }
        if (z && !this.f) {
            kp.g(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = true;
        } else {
            if (z || !this.f) {
                return;
            }
            kp.h(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = false;
        }
    }

    public final void f() {
        boolean z = this.g;
        boolean z2 = false;
        iy iyVar = this.b;
        if (iyVar == null || !iyVar.isEmpty()) {
            Iterator<E> it = iyVar.iterator();
            while (it.hasNext()) {
                if (((vd7) it.next()).a) {
                    z2 = true;
                    break;
                }
            }
        }
        this.g = z2;
        if (z2 == z || Build.VERSION.SDK_INT < 33) {
            return;
        }
        e(z2);
    }
}
