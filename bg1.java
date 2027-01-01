package defpackage;

import android.graphics.Rect;
import android.view.Window;
import com.vungle.ads.internal.util.g;
import com.vungle.ads.internal.util.j;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bg1 implements Runnable {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ bg1(int i2, int i3, j jVar, Window window, Rect rect, Function1 function1) {
        this.b = i2;
        this.c = i3;
        this.d = jVar;
        this.e = window;
        this.f = rect;
        this.g = function1;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        Object obj = this.g;
        Object obj2 = this.f;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (i2) {
            case 0:
                cg1 cg1Var = (cg1) obj4;
                List list = (List) obj3;
                List list2 = (List) obj2;
                List list3 = (List) obj;
                cg1Var.a.clear();
                int i3 = this.b;
                int i4 = this.c;
                if (i3 < i4) {
                    for (int i5 = i3; i5 < i4; i5++) {
                        cg1Var.b((ed0) list.get(i5));
                    }
                    if (i3 > 1) {
                        for (int i6 = i3 - 1; -1 < i6; i6--) {
                            cg1Var.b((ed0) list.get(i6));
                        }
                    }
                }
                List list4 = list2;
                if (list4 != null && !list4.isEmpty()) {
                    int size = list2.size();
                    for (int i7 = 0; i7 < size; i7++) {
                        cg1Var.b((ed0) list2.get(i7));
                    }
                }
                List list5 = list3;
                if (list5 != null && !list5.isEmpty()) {
                    for (int size2 = list3.size() - 1; -1 < size2; size2--) {
                        cg1Var.b((ed0) list3.get(size2));
                    }
                    break;
                }
                break;
            default:
                g.a(this.b, this.c, (j) obj4, (Window) obj3, (Rect) obj2, (Function1) obj);
                break;
        }
    }

    public /* synthetic */ bg1(cg1 cg1Var, int i2, int i3, List list, List list2, List list3) {
        this.d = cg1Var;
        this.b = i2;
        this.c = i3;
        this.e = list;
        this.f = list2;
        this.g = list3;
    }
}
