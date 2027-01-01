package androidx.core.util;

import defpackage.j2b;
import defpackage.l38;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class Pools$SimplePool implements l38 {
    public final Object[] a;
    public int b;

    public Pools$SimplePool(int i2) {
        if (i2 > 0) {
            this.a = new Object[i2];
        } else {
            zg0.p("The max pool size must be > 0");
            throw null;
        }
    }

    @Override // defpackage.l38
    public boolean d(Object obj) {
        obj.getClass();
        int i2 = this.b;
        int i3 = 0;
        while (true) {
            Object[] objArr = this.a;
            if (i3 >= i2) {
                int i4 = this.b;
                if (i4 >= objArr.length) {
                    return false;
                }
                objArr[i4] = obj;
                this.b = i4 + 1;
                return true;
            }
            if (objArr[i3] == obj) {
                j2b.h("Already in the pool!");
                return false;
            }
            i3++;
        }
    }

    @Override // defpackage.l38
    public Object e() {
        int i2 = this.b;
        if (i2 <= 0) {
            return null;
        }
        int i3 = i2 - 1;
        Object[] objArr = this.a;
        Object obj = objArr[i3];
        obj.getClass();
        objArr[i3] = null;
        this.b--;
        return obj;
    }
}
