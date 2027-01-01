package defpackage;

import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class usb extends WindowInsetsAnimation$Callback {
    public final z41 a;
    public List b;
    public ArrayList c;
    public final HashMap d;

    public usb(z41 z41Var) {
        super(z41Var.a);
        this.d = new HashMap();
        this.a = z41Var;
    }

    public final xsb a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap map = this.d;
        xsb xsbVar = (xsb) map.get(windowInsetsAnimation);
        if (xsbVar == null) {
            xsbVar = new xsb(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                xsbVar.a = new vsb(windowInsetsAnimation);
            }
            map.put(windowInsetsAnimation, xsbVar);
        }
        return xsbVar;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.a(a(windowInsetsAnimation));
        this.d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.a.c(a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.c = arrayList2;
            this.b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) list.get(size);
            xsb xsbVarA = a(windowInsetsAnimation);
            xsbVarA.a.d(windowInsetsAnimation.getFraction());
            this.c.add(xsbVarA);
        }
        return this.a.d(ktb.h(windowInsets, null), this.b).g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        ee6 ee6VarE = this.a.e(a(windowInsetsAnimation), new ee6(bounds));
        ee6VarE.getClass();
        tsb.c();
        return tsb.a(((wy4) ee6VarE.b).d(), ((wy4) ee6VarE.c).d());
    }
}
