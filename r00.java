package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class r00 implements Runnable {
    public final /* synthetic */ int a = 2;
    public /* synthetic */ int b;
    public /* synthetic */ Object c;
    public /* synthetic */ Object d;
    public /* synthetic */ Object e;
    public /* synthetic */ Object f;

    public r00(int i2, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4) {
        this.b = i2;
        this.c = arrayList;
        this.d = arrayList2;
        this.e = arrayList3;
        this.f = arrayList4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                ((t00) this.f).c.execute(new s5(4, this, n39.c(new q00(this), true)));
                break;
            case 1:
                for (int i2 = 0; i2 < this.b; i2++) {
                    View view = (View) ((ArrayList) this.c).get(i2);
                    String str = (String) ((ArrayList) this.d).get(i2);
                    WeakHashMap weakHashMap = d7b.a;
                    r6b.v(view, str);
                    r6b.v((View) ((ArrayList) this.e).get(i2), (String) ((ArrayList) this.f).get(i2));
                }
                break;
            default:
                tdc tdcVar = (tdc) this.c;
                ((ofc) tdcVar.f).b(this.b, (Exception) this.d, (byte[]) this.e);
                break;
        }
    }

    public /* synthetic */ r00() {
    }

    public r00(t00 t00Var, List list, List list2, int i2, Runnable runnable) {
        this.f = t00Var;
        this.c = list;
        this.d = list2;
        this.b = i2;
        this.e = runnable;
    }
}
