package androidx.compose.material.ripple;

import android.content.Context;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import defpackage.ah6;
import defpackage.cd1;
import defpackage.ck6;
import defpackage.d01;
import defpackage.e94;
import defpackage.ep5;
import defpackage.f01;
import defpackage.f68;
import defpackage.iz8;
import defpackage.jz8;
import defpackage.kd1;
import defpackage.m96;
import defpackage.mm9;
import defpackage.rk;
import defpackage.sr8;
import defpackage.ws1;
import defpackage.zr6;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends jz8 implements sr8 {
    public final boolean b;
    public final float c;
    public final zr6 d;
    public final zr6 e;
    public final RippleContainer f;
    public final ParcelableSnapshotMutableState g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ParcelableSnapshotMutableState f113h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f114i;
    public int j;
    public final Function0 k;

    public a(boolean z, zr6 zr6Var, zr6 zr6Var2, RippleContainer rippleContainer) {
        super(zr6Var2, z);
        this.b = z;
        this.c = Float.NaN;
        this.d = zr6Var;
        this.e = zr6Var2;
        this.f = rippleContainer;
        ck6 ck6Var = ck6.e;
        this.g = androidx.compose.runtime.e.f(null, ck6Var);
        this.f113h = androidx.compose.runtime.e.f(Boolean.TRUE, ck6Var);
        this.f114i = mm9.b;
        this.j = -1;
        this.k = new Function0<Unit>() { // from class: androidx.compose.material.ripple.AndroidRippleIndicationInstance$onInvalidateRipple$1
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m51invoke() {
                a aVar = this.this$0;
                aVar.f113h.setValue(Boolean.valueOf(!((Boolean) aVar.f113h.getValue()).booleanValue()));
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m51invoke();
                return Unit.a;
            }
        };
    }

    @Override // defpackage.hx4
    public final void b(ep5 ep5Var) {
        f01 f01Var = ep5Var.a;
        this.f114i = f01Var.c();
        float f = this.c;
        this.j = Float.isNaN(f) ? m96.c(e94.w(ep5Var, this.b, f01Var.c())) : f01Var.B(f);
        long j = ((kd1) this.d.getValue()).a;
        float f2 = ((iz8) this.e.getValue()).d;
        ep5Var.a();
        f(ep5Var, f, j);
        d01 d01VarY = f01Var.b.Y();
        ((Boolean) this.f113h.getValue()).booleanValue();
        RippleHostView rippleHostView = (RippleHostView) this.g.getValue();
        if (rippleHostView != null) {
            rippleHostView.e(f2, this.j, f01Var.c(), j);
            rippleHostView.draw(rk.a(d01VarY));
        }
    }

    @Override // defpackage.sr8
    public final void c() {
        h();
    }

    @Override // defpackage.sr8
    public final void d() {
        h();
    }

    @Override // defpackage.jz8
    public final void e(f68 f68Var, ws1 ws1Var) {
        f68Var.getClass();
        ws1Var.getClass();
        RippleContainer rippleContainer = this.f;
        ArrayList arrayList = rippleContainer.b;
        ah6 ah6Var = rippleContainer.d;
        LinkedHashMap linkedHashMap = (LinkedHashMap) ah6Var.b;
        LinkedHashMap linkedHashMap2 = (LinkedHashMap) ah6Var.b;
        RippleHostView rippleHostView = (RippleHostView) linkedHashMap.get(this);
        LinkedHashMap linkedHashMap3 = (LinkedHashMap) ah6Var.c;
        if (rippleHostView == null) {
            ArrayList arrayList2 = rippleContainer.c;
            arrayList2.getClass();
            rippleHostView = (RippleHostView) (arrayList2.isEmpty() ? null : arrayList2.remove(0));
            if (rippleHostView == null) {
                if (rippleContainer.e > cd1.h(arrayList)) {
                    Context context = rippleContainer.getContext();
                    context.getClass();
                    rippleHostView = new RippleHostView(context);
                    rippleContainer.addView(rippleHostView);
                    arrayList.add(rippleHostView);
                } else {
                    rippleHostView = (RippleHostView) arrayList.get(rippleContainer.e);
                    rippleHostView.getClass();
                    a aVar = (a) linkedHashMap3.get(rippleHostView);
                    if (aVar != null) {
                        aVar.g.setValue(null);
                        RippleHostView rippleHostView2 = (RippleHostView) linkedHashMap2.get(aVar);
                        if (rippleHostView2 != null) {
                        }
                        linkedHashMap2.remove(aVar);
                        rippleHostView.c();
                    }
                }
                int i2 = rippleContainer.e;
                if (i2 < rippleContainer.a - 1) {
                    rippleContainer.e = i2 + 1;
                } else {
                    rippleContainer.e = 0;
                }
            }
            linkedHashMap2.put(this, rippleHostView);
            linkedHashMap3.put(rippleHostView, this);
        }
        RippleHostView rippleHostView3 = rippleHostView;
        rippleHostView3.b(f68Var, this.b, this.f114i, this.j, ((kd1) this.d.getValue()).a, ((iz8) this.e.getValue()).d, this.k);
        this.g.setValue(rippleHostView3);
    }

    @Override // defpackage.jz8
    public final void g(f68 f68Var) {
        RippleHostView rippleHostView = (RippleHostView) this.g.getValue();
        if (rippleHostView != null) {
            rippleHostView.d();
        }
    }

    public final void h() {
        RippleContainer rippleContainer = this.f;
        rippleContainer.getClass();
        this.g.setValue(null);
        ah6 ah6Var = rippleContainer.d;
        RippleHostView rippleHostView = (RippleHostView) ((LinkedHashMap) ah6Var.b).get(this);
        if (rippleHostView != null) {
            rippleHostView.c();
            LinkedHashMap linkedHashMap = (LinkedHashMap) ah6Var.b;
            RippleHostView rippleHostView2 = (RippleHostView) linkedHashMap.get(this);
            if (rippleHostView2 != null) {
            }
            linkedHashMap.remove(this);
            rippleContainer.c.add(rippleHostView);
        }
    }

    @Override // defpackage.sr8
    public final void a() {
    }
}
