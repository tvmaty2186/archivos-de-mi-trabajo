package defpackage;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class q6a {
    public int a;
    public int b;
    public int c;
    public Object d;

    public q6a() {
        if (ol4.e == null) {
            ol4.e = new ol4(17);
        }
    }

    public int a(int i2) {
        if (i2 < this.c) {
            return ((ByteBuffer) this.d).getShort(this.b + i2);
        }
        return 0;
    }

    public abstract Object b(View view);

    public abstract void c(View view, Object obj);

    public Object d(View view) {
        if (Build.VERSION.SDK_INT >= this.b) {
            return b(view);
        }
        Object tag = view.getTag(this.a);
        if (((Class) this.d).isInstance(tag)) {
            return tag;
        }
        return null;
    }

    public void e(View view, Object obj) {
        if (Build.VERSION.SDK_INT >= this.b) {
            c(view, obj);
            return;
        }
        if (f(d(view), obj)) {
            r3 r3VarC = d7b.c(view);
            if (r3VarC == null) {
                r3VarC = new r3();
            }
            d7b.o(view, r3VarC);
            view.setTag(this.a, obj);
            d7b.i(this.c, view);
        }
    }

    public abstract boolean f(Object obj, Object obj2);

    public q6a(int i2, Class cls, int i3, int i4) {
        this.a = i2;
        this.d = cls;
        this.c = i3;
        this.b = i4;
    }
}
