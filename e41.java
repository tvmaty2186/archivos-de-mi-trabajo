package defpackage;

import android.os.Build;
import android.util.Log;
import android.view.View;
import androidx.transition.Transition;
import com.newleaf.app.android.victor.R;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e41 extends pja {
    public final /* synthetic */ int a = 0;
    public Object b;
    public Object c;

    public e41(qja qjaVar, uy uyVar) {
        this.c = qjaVar;
        this.b = uyVar;
    }

    @Override // defpackage.pja, defpackage.mja
    public void a() {
        switch (this.a) {
            case 0:
                ((m84) this.c).setVisibility(4);
                break;
        }
    }

    @Override // defpackage.pja, defpackage.mja
    public void c() {
        switch (this.a) {
            case 0:
                ((m84) this.c).setVisibility(0);
                break;
        }
    }

    @Override // defpackage.pja, defpackage.mja
    public final void f(Transition transition) {
        switch (this.a) {
            case 0:
                transition.A(this);
                View view = (View) this.b;
                if (Build.VERSION.SDK_INT == 28) {
                    if (!cf.f432h) {
                        try {
                            cf.g();
                            Method declaredMethod = cf.c.getDeclaredMethod("removeGhost", View.class);
                            cf.g = declaredMethod;
                            declaredMethod.setAccessible(true);
                        } catch (NoSuchMethodException e) {
                            Log.i("GhostViewApi21", "Failed to retrieve removeGhost method", e);
                        }
                        cf.f432h = true;
                    }
                    Method method = cf.g;
                    if (method != null) {
                        try {
                            method.invoke(null, view);
                            break;
                        } catch (IllegalAccessException unused) {
                        } catch (InvocationTargetException e2) {
                            kd4.k(e2.getCause());
                            return;
                        }
                    }
                } else {
                    int i2 = p84.g;
                    p84 p84Var = (p84) view.getTag(R.id.ghost_view);
                    if (p84Var != null) {
                        int i3 = p84Var.d - 1;
                        p84Var.d = i3;
                        if (i3 <= 0) {
                            ((o84) p84Var.getParent()).removeView(p84Var);
                        }
                    }
                }
                view.setTag(R.id.transition_transform, null);
                view.setTag(R.id.parent_matrix, null);
                break;
            default:
                ((ArrayList) ((uy) this.b).get(((qja) this.c).b)).remove(transition);
                transition.A(this);
                break;
        }
    }

    public /* synthetic */ e41() {
    }
}
