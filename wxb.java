package defpackage;

import android.graphics.Bitmap;
import android.os.Handler;
import android.view.View;
import io.bidmachine.util.taskmanager.coroutine.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class wxb extends tz0 {
    public final Handler c;
    public final double d;
    public final ArrayList e;
    public final Function1 f;
    public final a g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final WeakReference f4525h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CopyOnWriteArrayList f4526i;
    public final CopyOnWriteArrayList j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wxb(View view, Handler handler, double d, ArrayList arrayList, Function1 function1) {
        super(0);
        handler.getClass();
        this.c = handler;
        this.d = d;
        this.e = arrayList;
        this.f = function1;
        this.g = new a(abc.b(new ss1("DetectorTaskManager").plus(rv.b()).plus(ow2.a)));
        this.f4525h = new WeakReference(view);
        this.f4526i = new CopyOnWriteArrayList();
        this.j = new CopyOnWriteArrayList();
    }

    @Override // defpackage.tz0, defpackage.qz0
    public final void a(boolean z) {
        super.a(z);
        if (z) {
            CopyOnWriteArrayList<txb> copyOnWriteArrayList = this.f4526i;
            for (txb txbVar : copyOnWriteArrayList) {
                a aVar = this.g;
                aVar.getClass();
                txbVar.getClass();
                aVar.c(txbVar, true);
            }
            copyOnWriteArrayList.clear();
        }
    }

    @Override // defpackage.tz0
    public final void c() {
        View view = (View) this.f4525h.get();
        if (view == null) {
            return;
        }
        x20.a(view, this.c, Bitmap.Config.ARGB_8888, new io.bidmachine.rendering.internal.detector.brokencreative.a(this));
    }
}
