package io.bidmachine.rendering.internal.adform;

import android.content.Context;
import android.graphics.Point;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.a91;
import defpackage.ao;
import defpackage.hu8;
import defpackage.i54;
import defpackage.ib0;
import defpackage.jx;
import defpackage.k4c;
import defpackage.mc;
import defpackage.mq5;
import defpackage.nib;
import defpackage.oz;
import defpackage.p53;
import defpackage.q3c;
import defpackage.rr6;
import defpackage.v0c;
import defpackage.x20;
import defpackage.xc4;
import defpackage.z81;
import io.bidmachine.rendering.internal.c;
import io.bidmachine.rendering.internal.detector.brokencreative.b;
import io.bidmachine.rendering.model.EventType;
import io.bidmachine.util.e;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class a extends i54 implements v0c, View.OnClickListener, View.OnTouchListener, nib {
    public final Object d;
    public final hu8 e;
    public final mc f;
    public final q3c g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f3233h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Context f3234i;
    public final jx j;
    public final io.bidmachine.rendering.internal.a k;
    public final AtomicBoolean l;
    public final AtomicBoolean m;
    public final AtomicBoolean n;
    public final AtomicBoolean o;
    public final AtomicReference p;
    public final c q;
    public FrameLayout r;
    public volatile boolean s;
    public volatile boolean t;
    public volatile boolean u;
    public volatile boolean v;
    public volatile p53 w;

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.adform.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class C0468a extends Lambda implements Function0 {
        final /* synthetic */ boolean b;
        final /* synthetic */ Function0 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0468a(boolean z, Function0 function0) {
            super(0);
            this.b = z;
            this.c = function0;
        }

        public final void a() {
            a.this.C(this.b);
            this.c.invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(Context context, Object obj, hu8 hu8Var, mc mcVar, q3c q3cVar, io.bidmachine.rendering.internal.event.b bVar, b bVar2) {
        super(bVar);
        context.getClass();
        obj.getClass();
        hu8Var.getClass();
        this.d = obj;
        this.e = hu8Var;
        this.f = mcVar;
        this.g = q3cVar;
        this.f3233h = bVar2;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.f3234i = applicationContext;
        jx jxVar = mcVar.f;
        this.j = jxVar;
        ib0 ib0Var = jxVar.a;
        this.k = ib0Var != null ? new io.bidmachine.rendering.internal.a(applicationContext, hu8Var, ib0Var) : null;
        this.l = new AtomicBoolean(false);
        this.m = new AtomicBoolean(false);
        this.n = new AtomicBoolean(false);
        this.o = new AtomicBoolean(false);
        this.p = new AtomicReference(null);
        this.q = new c();
        this.t = true;
        this.v = this.t;
    }

    public final View B() {
        FrameLayout frameLayout = this.r;
        return frameLayout != null ? frameLayout : p();
    }

    public final void C(boolean z) {
        this.t = z;
        if (this.u) {
            return;
        }
        if (z) {
            e.j(B());
        } else {
            e.g(B());
        }
        this.v = z;
        D();
    }

    public final void D() {
        b bVar;
        View viewP = p();
        if (viewP == null) {
            return;
        }
        if (!this.v || !this.s) {
            if (this.o.compareAndSet(true, false) && (bVar = this.f3233h) != null) {
                bVar.e();
                return;
            }
            return;
        }
        if (this.o.compareAndSet(false, true)) {
            io.bidmachine.rendering.internal.a aVar = this.k;
            if (aVar != null) {
                io.bidmachine.rendering.internal.a.g(aVar, this.d, viewP, null, null, new xc4(), 12);
            }
            b bVar2 = this.f3233h;
            if (bVar2 != null) {
                bVar2.a(viewP);
            }
            this.g.a(this);
        }
    }

    @Override // defpackage.v0c
    public void e(z81 z81Var) {
        z81Var.getClass();
        x(null);
    }

    @Override // defpackage.i54
    public final void h(boolean z) {
        Boolean bool;
        Boolean boolValueOf = Boolean.valueOf(z);
        AtomicReference atomicReference = this.p;
        atomicReference.set(boolValueOf);
        if ((this.f.l || this.m.get()) && (bool = (Boolean) atomicReference.getAndSet(null)) != null) {
            A(bool.booleanValue());
        }
    }

    @Override // defpackage.i54
    public final void j() {
        super.j();
        this.q.e();
        io.bidmachine.rendering.internal.a aVar = this.k;
        if (aVar != null) {
            aVar.i();
        }
        b bVar = this.f3233h;
        if (bVar != null) {
            bVar.f3248h.set(true);
            bVar.e();
        }
        r();
    }

    @Override // defpackage.i54
    public final String o() {
        return this.f.m;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        view.getClass();
        x(null);
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        view.getClass();
        motionEvent.getClass();
        if (motionEvent.getAction() == 1) {
            x(!(motionEvent.getSource() == 2) ? io.bidmachine.rendering.utils.a.b(view, new Point((int) motionEvent.getRawX(), (int) motionEvent.getRawY())) : null);
        }
        return true;
    }

    public abstract View p();

    public final void q() {
        Boolean bool;
        AtomicBoolean atomicBoolean = this.m;
        atomicBoolean.set(true);
        q3c q3cVar = this.g;
        q3cVar.getClass();
        mq5.b(q3cVar.b.b, "AdElement (" + this + ") - onAdFormCommitVisible", false, new Object[0]);
        q3cVar.g(this);
        mc mcVar = this.f;
        if ((mcVar.l || atomicBoolean.get()) && this.n.compareAndSet(true, false)) {
            u();
        }
        if ((mcVar.l || atomicBoolean.get()) && (bool = (Boolean) this.p.getAndSet(null)) != null) {
            A(bool.booleanValue());
        }
    }

    public void s() {
        this.s = true;
        D();
    }

    public void t() {
        this.s = false;
        D();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("type - ");
        mc mcVar = this.f;
        sb.append(mcVar.a);
        sb.append(", name - ");
        sb.append(mcVar.m);
        return sb.toString();
    }

    public void u() {
        s();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean w() {
        View viewP = p();
        if (viewP == 0) {
            return false;
        }
        jx jxVar = this.j;
        rr6 rr6Var = jxVar.l;
        if (rr6Var != null) {
            float f = rr6Var.e;
            float f2 = rr6Var.d;
            float f3 = rr6Var.c;
            float f4 = rr6Var.b;
            if (f4 != 0.0f || f3 != 0.0f || f2 != 0.0f || f != 0.0f) {
                FrameLayout frameLayout = new FrameLayout(this.f3234i);
                frameLayout.setId(View.generateViewId());
                Context context = frameLayout.getContext();
                context.getClass();
                int iJ = x20.j(context, f4);
                Context context2 = frameLayout.getContext();
                context2.getClass();
                int iJ2 = x20.j(context2, f3);
                Context context3 = frameLayout.getContext();
                context3.getClass();
                int iJ3 = x20.j(context3, f2);
                Context context4 = frameLayout.getContext();
                context4.getClass();
                frameLayout.setPadding(iJ, iJ2, iJ3, x20.j(context4, f));
                frameLayout.addView(viewP, new FrameLayout.LayoutParams(-1, -1));
                this.r = frameLayout;
            }
        }
        View viewB = B();
        if (viewB == null) {
            return false;
        }
        viewB.setId(View.generateViewId());
        viewB.setTag(this.f.m);
        Boolean bool = jxVar.c;
        if (bool != null && bool.booleanValue()) {
            viewB.setOnTouchListener(this);
            viewB.setOnClickListener(this);
        }
        Float f5 = jxVar.d;
        if (f5 != null) {
            viewB.setAlpha(f5.floatValue());
        }
        Boolean bool2 = jxVar.b;
        if (bool2 != null) {
            C(bool2.booleanValue());
        }
        if (viewP instanceof k4c) {
            ((k4c) viewP).a(jxVar);
            return true;
        }
        y(viewP, this.k);
        return true;
    }

    public final void x(a91 a91Var) {
        View viewP = p();
        int id = viewP != null ? viewP.getId() : -1;
        this.a.b(EventType.OnClick, Integer.valueOf(id), oz.v(new Object[]{Integer.valueOf(id), a91Var}));
    }

    public void y(View view, io.bidmachine.rendering.internal.a aVar) {
        if (aVar != null) {
            io.bidmachine.rendering.internal.a.g(aVar, this.d, view, null, null, null, 60);
        }
    }

    public final void z(boolean z, ao aoVar, Function0 function0) {
        function0.getClass();
        View viewB = B();
        C0468a c0468a = new C0468a(z, function0);
        c cVar = this.q;
        cVar.a(viewB);
        if (viewB == null || aoVar == null) {
            c0468a.invoke();
            return;
        }
        if (z == (viewB.getVisibility() == 0)) {
            c0468a.invoke();
        } else {
            cVar.b(viewB, z, false, aoVar, c0468a);
        }
    }

    public void r() {
    }

    public void v() {
    }

    public void A(boolean z) {
    }
}
