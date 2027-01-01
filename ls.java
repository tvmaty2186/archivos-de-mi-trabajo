package defpackage;

import android.app.Activity;
import android.os.Process;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.fragment.app.FragmentActivity;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ls implements Function0 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ os b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ ls(os osVar, boolean z) {
        this.b = osVar;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2;
        switch (this.a) {
            case 0:
                boolean z = this.c;
                os osVar = this.b;
                if (z && (i2 = osVar.f3842h) > 0) {
                    int i3 = i2 - 1;
                    osVar.f3842h = i3;
                    if (i3 == 0) {
                        osVar.b();
                    }
                }
                int i4 = osVar.g;
                if (i4 > 0) {
                    int i5 = i4 - 1;
                    osVar.g = i5;
                    if (i5 == 0) {
                        osVar.f3842h = 0;
                        WeakHashMap weakHashMap = cs5.f2568i;
                        cs5 cs5VarT = l8c.t(osVar.a);
                        synchronized (cs5VarT) {
                            cs5VarT.d.remove(osVar);
                            cs5VarT.c();
                        }
                        for (Map.Entry entry : osVar.f.entrySet()) {
                            ((FragmentActivity) entry.getKey()).getSupportFragmentManager().h0((o04) entry.getValue());
                        }
                        osVar.f.clear();
                        osVar.b();
                        osVar.e.clear();
                        osVar.o = new WeakReference(null);
                        osVar.p = new WeakReference(null);
                        osVar.b = new ms();
                        osVar.f("");
                    }
                }
                return Unit.a;
            default:
                os osVar2 = this.b;
                boolean z2 = this.c;
                int i6 = osVar2.g + 1;
                osVar2.g = i6;
                if (z2) {
                    osVar2.f3842h++;
                }
                if (i6 == 1) {
                    WeakHashMap weakHashMap2 = cs5.f2568i;
                    cs5 cs5VarT2 = l8c.t(osVar2.a);
                    cs5VarT2.e(new r55(10, cs5VarT2, osVar2));
                    Activity activity = (Activity) osVar2.q.c.get();
                    if (activity != null) {
                        osVar2.onActivityResumed(activity);
                    }
                    if (osVar2.d.a) {
                        try {
                            xz8.G("screen.start");
                            Process.myPid();
                            SystemClock.elapsedRealtime();
                            break;
                        } catch (Throwable unused) {
                        }
                    }
                }
                if (z2 && osVar2.f3842h == 1) {
                    Activity activity2 = (Activity) osVar2.o.get();
                    if (activity2 == null || activity2.isFinishing() || activity2.isDestroyed()) {
                        activity2 = null;
                    }
                    if (activity2 != null) {
                        osVar2.b();
                        View decorView = activity2.getWindow().getDecorView();
                        osVar2.f3843i = decorView;
                        ViewTreeObserver viewTreeObserver = decorView != null ? decorView.getViewTreeObserver() : null;
                        osVar2.j = viewTreeObserver;
                        if (viewTreeObserver != null) {
                            viewTreeObserver.addOnGlobalLayoutListener(osVar2.n);
                        }
                    }
                }
                return Unit.a;
        }
    }

    public /* synthetic */ ls(boolean z, os osVar) {
        this.c = z;
        this.b = osVar;
    }
}
