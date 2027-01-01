package defpackage;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Bundle;
import android.util.SparseIntArray;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class x3 implements fh2 {
    public Object a;
    public Object b;

    public x3(int i2, boolean z) {
        switch (i2) {
            case 5:
                this.a = new SparseIntArray();
                this.b = new SparseIntArray();
                break;
            case 8:
                ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                fo4 fo4Var = new fo4(24);
                this.a = concurrentHashMap;
                this.b = fo4Var;
                break;
            default:
                this.b = new int[2];
                break;
        }
    }

    public static float h(int i2, int i3, int i4) {
        return (i2 - i3) / i4;
    }

    public abstract void c();

    public void d() {
        au auVar = (au) this.a;
        if (auVar != null) {
            try {
                ((du) this.b).k.unregisterReceiver(auVar);
            } catch (IllegalArgumentException unused) {
            }
            this.a = null;
        }
    }

    public abstract IntentFilter e();

    public abstract int[] f(int i2);

    public boolean g(String str, boolean z) {
        fo4 fo4Var = (fo4) this.b;
        Object objK = k(str, Boolean.valueOf(z));
        p57 p57Var = (p57) fo4Var.a;
        Boolean boolValueOf = null;
        if (objK != null) {
            Boolean bool = objK instanceof Boolean ? (Boolean) objK : null;
            if (bool != null) {
                boolValueOf = bool;
            } else {
                String strY = p57Var.y(objK);
                if (strY != null) {
                    try {
                        boolValueOf = Boolean.valueOf(strY);
                    } catch (Exception e) {
                        az5.i(e);
                    }
                }
            }
        }
        return boolValueOf != null ? boolValueOf.booleanValue() : z;
    }

    public int i(String str) {
        Integer numI = ((fo4) this.b).i(k(str, 0));
        if (numI != null) {
            return numI.intValue();
        }
        return 0;
    }

    public MenuItem j(MenuItem menuItem) {
        if (!(menuItem instanceof r2a)) {
            return menuItem;
        }
        r2a r2aVar = (r2a) menuItem;
        if (((hl9) this.b) == null) {
            this.b = new hl9(0);
        }
        MenuItem menuItem2 = (MenuItem) ((hl9) this.b).get(r2aVar);
        if (menuItem2 != null) {
            return menuItem2;
        }
        vh6 vh6Var = new vh6((Context) this.a, r2aVar);
        ((hl9) this.b).put(r2aVar, vh6Var);
        return vh6Var;
    }

    public Object k(Object obj, Object obj2) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.a;
        return concurrentHashMap.containsKey(obj) ? concurrentHashMap.get(obj) : obj2;
    }

    public int[] l(int i2, int i3) {
        if (i2 < 0 || i3 < 0 || i2 == i3) {
            return null;
        }
        int[] iArr = (int[]) this.b;
        iArr[0] = i2;
        iArr[1] = i3;
        return iArr;
    }

    public int m(int i2, int i3) {
        int iO = o(i2);
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            int iO2 = o(i6);
            i4 += iO2;
            if (i4 == i3) {
                i5++;
                i4 = 0;
            } else if (i4 > i3) {
                i5++;
                i4 = iO2;
            }
        }
        return i4 + iO > i3 ? i5 + 1 : i5;
    }

    public int n(int i2, int i3) {
        int iO = o(i2);
        if (iO == i3) {
            return 0;
        }
        int i4 = 0;
        for (int i5 = 0; i5 < i2; i5++) {
            int iO2 = o(i5);
            i4 += iO2;
            if (i4 == i3) {
                i4 = 0;
            } else if (i4 > i3) {
                i4 = iO2;
            }
        }
        if (iO + i4 <= i3) {
            return i4;
        }
        return 0;
    }

    public abstract int o(int i2);

    public String p(String str) {
        return ((fo4) this.b).D(k(str, null));
    }

    public String q() {
        String str = (String) this.a;
        if (str != null) {
            return str;
        }
        Intrinsics.h("text");
        throw null;
    }

    public void r() {
        ((SparseIntArray) this.a).clear();
    }

    public abstract void s();

    public abstract void t();

    public abstract int[] u(int i2);

    public abstract void v(rg0 rg0Var);

    public abstract void w();

    public void x() {
        d();
        IntentFilter intentFilterE = e();
        if (intentFilterE.countActions() == 0) {
            return;
        }
        if (((au) this.a) == null) {
            this.a = new au(this, 0);
        }
        ((du) this.b).k.registerReceiver((au) this.a, intentFilterE);
    }

    public abstract void y();

    public abstract void z();

    public x3(Context context) {
        this.a = context;
    }

    public x3(int i2) {
        this.b = new ArrayList();
        for (int i3 = 0; i3 < i2; i3++) {
            ((ArrayList) this.b).add(new q13());
        }
    }

    public x3(String str, Bundle bundle) {
        this.a = str;
        this.b = bundle;
    }

    public x3(String str) {
        str.getClass();
        this.a = str;
    }

    public x3(du duVar) {
        this.b = duVar;
    }
}
