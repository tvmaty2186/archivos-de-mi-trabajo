package defpackage;

import android.view.View;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class y14 {
    public static final d24 a = new d24();
    public static final e24 b;

    static {
        e24 e24Var = null;
        try {
            e24Var = (e24) j24.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        b = e24Var;
    }

    public static final void a(uy uyVar, uy uyVar2) {
        int i2 = uyVar.c;
        while (true) {
            i2--;
            if (-1 >= i2) {
                return;
            }
            if (!uyVar2.containsKey((String) uyVar.k(i2))) {
                uyVar.i(i2);
            }
        }
    }

    public static final void b(int i2, ArrayList arrayList) {
        arrayList.getClass();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((View) obj).setVisibility(i2);
        }
    }
}
