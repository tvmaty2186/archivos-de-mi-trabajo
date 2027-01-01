package defpackage;

import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.RectF;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class adb {
    public final o74 d;
    public float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f54h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f55i;
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final rq3 c = new rq3();
    public final xu9 e = new xu9();
    public final xu9 f = new xu9();

    static {
        new Matrix();
        new Point();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public adb(r74 r74Var) {
        new RectF();
        new RectF();
        new RectF();
        new RectF();
        new RectF();
        this.g = 0.0f;
        this.f54h = true;
        this.f55i = false;
        bdb bdbVar = new bdb();
        bdb bdbVar2 = new bdb();
        View view = (View) r74Var;
        if (r74Var instanceof fa1) {
        }
        new sw1(view, 2, this);
        o74 controller = r74Var.getController();
        this.d = controller;
        controller.d.add(new q74(this, 2));
        qza qzaVar = new qza(this);
        bdbVar2.c = view;
        bdbVar2.b = qzaVar;
        view.getViewTreeObserver().addOnPreDrawListener(bdbVar2);
        if (bdbVar2.c.isLaidOut()) {
            bdbVar2.a();
        }
        if (!bdbVar.d) {
            bdbVar.d = true;
            bdbVar.a();
        }
        if (bdbVar2.d) {
            return;
        }
        bdbVar2.d = true;
        bdbVar2.a();
    }

    public static void a() {
        throw new IllegalStateException("You should call enter(...) before calling setState(...)");
    }
}
