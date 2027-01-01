package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zr0 {
    public final SparseArray a;
    public final HashMap b;
    public final b72 c;
    public final SparseArray d;
    public final ArrayList e;
    public final ArrayList f;

    public zr0() {
        SparseArray sparseArray = new SparseArray();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        this.d = new SparseArray();
        this.a = sparseArray;
        this.f = arrayList;
        this.b = map;
        this.c = new b72(24);
        int size = sparseArray.size();
        this.e = new ArrayList(size);
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.e;
            if (i2 >= size) {
                Collections.sort(arrayList2);
                return;
            } else {
                arrayList2.add(Integer.valueOf(((vr0) sparseArray.valueAt(i2)).a));
                i2++;
            }
        }
    }

    public final synchronized int a() {
        int iIntValue;
        int i2 = 0;
        int size = 0;
        int i3 = 0;
        while (true) {
            try {
                iIntValue = 1;
                if (size >= this.e.size()) {
                    size = 0;
                    break;
                }
                Integer num = (Integer) this.e.get(size);
                if (num == null) {
                    i2 = i3 + 1;
                    break;
                }
                int iIntValue2 = num.intValue();
                if (i3 != 0) {
                    int i4 = i3 + 1;
                    if (iIntValue2 != i4) {
                        i2 = i4;
                        break;
                    }
                    size++;
                    i3 = iIntValue2;
                } else {
                    if (iIntValue2 != 1) {
                        size = 0;
                        i2 = 1;
                        break;
                    }
                    size++;
                    i3 = iIntValue2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (i2 != 0) {
            iIntValue = i2;
        } else if (!this.e.isEmpty()) {
            ArrayList arrayList = this.e;
            iIntValue = 1 + ((Integer) arrayList.get(arrayList.size() - 1)).intValue();
            size = this.e.size();
        }
        this.e.add(size, Integer.valueOf(iIntValue));
        return iIntValue;
    }

    public final vr0 b(pz2 pz2Var) {
        int i2 = pz2Var.b;
        vr0 vr0Var = new vr0(i2, pz2Var.c, pz2Var.t, pz2Var.r.a);
        synchronized (this) {
            this.a.put(i2, vr0Var);
            this.d.remove(i2);
        }
        return vr0Var;
    }

    public final void c(int i2) {
        if (this.f.contains(Integer.valueOf(i2))) {
            return;
        }
        synchronized (this.f) {
            try {
                if (this.f.contains(Integer.valueOf(i2))) {
                    return;
                }
                this.f.add(Integer.valueOf(i2));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized void d(int i2) {
        try {
            this.a.remove(i2);
            if (this.d.get(i2) == null) {
                this.e.remove(Integer.valueOf(i2));
            }
            b72 b72Var = this.c;
            SparseArray sparseArray = (SparseArray) b72Var.c;
            String str = (String) sparseArray.get(i2);
            if (str != null) {
                ((HashMap) b72Var.b).remove(str);
                sparseArray.remove(i2);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean e(vr0 vr0Var) {
        String str = vr0Var.f.a;
        if (vr0Var.f4407h && str != null) {
            this.b.put(vr0Var.b, str);
        }
        vr0 vr0Var2 = (vr0) this.a.get(vr0Var.a);
        if (vr0Var2 == null) {
            return false;
        }
        if (vr0Var2 == vr0Var) {
            return true;
        }
        synchronized (this) {
            this.a.put(vr0Var.a, vr0Var.a());
        }
        return true;
    }
}
