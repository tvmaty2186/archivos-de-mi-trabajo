package defpackage;

import android.view.View;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class xy4 extends z41 {
    public final View c;
    public int d;
    public int e;
    public final int[] f;

    public xy4(View view) {
        super(0);
        this.f = new int[2];
        this.c = view;
    }

    @Override // defpackage.z41
    public final void a(xsb xsbVar) {
        this.c.setTranslationY(0.0f);
    }

    @Override // defpackage.z41
    public final void c(xsb xsbVar) {
        View view = this.c;
        int[] iArr = this.f;
        view.getLocationOnScreen(iArr);
        this.d = iArr[1];
    }

    @Override // defpackage.z41
    public final ktb d(ktb ktbVar, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            xsb xsbVar = (xsb) it.next();
            if ((xsbVar.a.c() & 8) != 0) {
                this.c.setTranslationY(ho.c(xsbVar.a.b(), this.e, 0));
                break;
            }
        }
        return ktbVar;
    }

    @Override // defpackage.z41
    public final ee6 e(xsb xsbVar, ee6 ee6Var) {
        View view = this.c;
        int[] iArr = this.f;
        view.getLocationOnScreen(iArr);
        int i2 = this.d - iArr[1];
        this.e = i2;
        view.setTranslationY(i2);
        return ee6Var;
    }
}
