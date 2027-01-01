package defpackage;

import android.view.View;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zbb {
    public final View a;
    public int b;
    public int c;
    public int d;

    public zbb(View view) {
        this.a = view;
    }

    public final void a() {
        int i2 = this.d;
        View view = this.a;
        int top = i2 - (view.getTop() - this.b);
        WeakHashMap weakHashMap = d7b.a;
        view.offsetTopAndBottom(top);
        view.offsetLeftAndRight(0 - (view.getLeft() - this.c));
    }

    public final boolean b(int i2) {
        if (this.d == i2) {
            return false;
        }
        this.d = i2;
        a();
        return true;
    }
}
