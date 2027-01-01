package defpackage;

import android.content.Context;
import android.view.View;
import androidx.compose.animation.core.e;
import androidx.compose.foundation.relocation.b;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class il implements ax2 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ il(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.b = obj;
        this.c = obj2;
    }

    @Override // defpackage.ax2
    public final void dispose() {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                ((Context) obj2).getApplicationContext().unregisterComponentCallbacks((jl) obj);
                break;
            case 1:
                ((b) ((gs0) obj2)).a.k((hs0) obj);
                break;
            case 2:
                e eVar = (e) obj2;
                e eVar2 = (e) obj;
                eVar.getClass();
                eVar2.getClass();
                eVar.f110i.remove(eVar2);
                break;
            case 3:
                e eVar3 = (e) obj2;
                fja fjaVar = (fja) obj;
                eVar3.getClass();
                fjaVar.getClass();
                ve9 ve9Var = fjaVar.c;
                if (ve9Var != null) {
                    eVar3.f109h.remove((lja) ve9Var.b);
                }
                break;
            case 4:
                e eVar4 = (e) obj2;
                lja ljaVar = (lja) obj;
                eVar4.getClass();
                ljaVar.getClass();
                eVar4.f109h.remove(ljaVar);
                break;
            default:
                ptb ptbVar = (ptb) obj2;
                View view = (View) obj;
                ptbVar.getClass();
                view.getClass();
                int i3 = ptbVar.t - 1;
                ptbVar.t = i3;
                if (i3 == 0) {
                    WeakHashMap weakHashMap = d7b.a;
                    r6b.u(view, null);
                    xsb.a(view, null);
                    view.removeOnAttachStateChangeListener(ptbVar.u);
                }
                break;
        }
    }
}
