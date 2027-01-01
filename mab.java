package defpackage;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class mab implements ComponentCallbacks2 {
    public final LinkedHashMap a;
    public final nab b;

    public mab(List list) {
        list.getClass();
        List list2 = list;
        int iB = t76.b(dd1.o(list2, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iB < 16 ? 16 : iB);
        for (Object obj : list2) {
            linkedHashMap.put(((ViewManager) obj).getName(), obj);
        }
        this.a = new LinkedHashMap(linkedHashMap);
        this.b = null;
    }

    public final synchronized ViewManager a(String str) {
        try {
            str.getClass();
            ViewManager viewManager = (ViewManager) this.a.get(str);
            if (viewManager != null) {
                return viewManager;
            }
            String strConcat = "RCT".concat(str);
            ViewManager viewManager2 = (ViewManager) this.a.get(strConcat);
            if (viewManager2 != null) {
                return viewManager2;
            }
            if (this.b == null) {
                throw new IllegalViewOperationException("No ViewManager found for class ".concat(str));
            }
            ViewManager viewManagerB = b(str);
            if (viewManagerB != null) {
                return viewManagerB;
            }
            ViewManager viewManagerB2 = b(strConcat);
            if (viewManagerB2 != null) {
                return viewManagerB2;
            }
            throw new IllegalViewOperationException("Can't find ViewManager '" + str + "' nor '" + strConcat + "' in ViewManagerRegistry, existing names are: " + ((ve9) this.b).K());
        } catch (Throwable th) {
            throw th;
        }
    }

    public final ViewManager b(String str) {
        nab nabVar = this.b;
        ViewManager viewManagerJ = nabVar != null ? ((ve9) nabVar).J(str) : null;
        if (viewManagerJ != null) {
            this.a.put(str, viewManagerJ);
        }
        return viewManagerJ;
    }

    public final void c() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.a.values());
        }
        nc9 nc9Var = new nc9(arrayList, 1);
        if (UiThreadUtil.isOnUiThread()) {
            nc9Var.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new rz9(nc9Var, 21));
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        configuration.getClass();
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        onTrimMemory(40);
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.a.values());
        }
        nc9 nc9Var = new nc9(arrayList, 2);
        if (UiThreadUtil.isOnUiThread()) {
            nc9Var.invoke();
        } else {
            UiThreadUtil.runOnUiThread(new rz9(nc9Var, 22));
        }
    }

    public mab(nab nabVar) {
        nabVar.getClass();
        this.a = new LinkedHashMap();
        this.b = nabVar;
    }
}
