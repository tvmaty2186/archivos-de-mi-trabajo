package razerdp.basepopup;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import androidx.annotation.Nullable;
import defpackage.gg0;
import defpackage.hg0;
import defpackage.ig0;
import defpackage.r38;
import defpackage.stb;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@SuppressLint({"All"})
@Deprecated
public enum BasePopupUnsafe {
    INSTANCE;

    @Deprecated
    public void dismissAllPopup(boolean z) {
        b bVar;
        HashMap map = new HashMap(stb.a);
        if (!map.isEmpty()) {
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((LinkedList) it.next()).iterator();
                while (it2.hasNext()) {
                    a aVar = ((c) it2.next()).c;
                    if (aVar != null && (bVar = aVar.a) != null) {
                        bVar.b(z);
                    }
                }
            }
        }
        map.clear();
    }

    @Nullable
    @Deprecated
    public hg0 dump(b bVar) {
        hg0 hg0Var;
        if (bVar == null) {
            return null;
        }
        HashMap map = ig0.a;
        String strValueOf = String.valueOf(bVar);
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        int iD = razerdp.util.log.b.d(stackTrace, BasePopupUnsafe.class);
        StackTraceElement stackTraceElement = (iD == -1 && (iD = razerdp.util.log.b.d(stackTrace, ig0.class)) == -1) ? null : stackTrace[iD];
        if (hg0.f != null) {
            hg0 hg0Var2 = hg0.f;
            if (stackTraceElement != null) {
                hg0Var2.getClass();
                hg0Var2.a = stackTraceElement.getFileName();
                hg0Var2.b = stackTraceElement.getMethodName();
                hg0Var2.c = String.valueOf(stackTraceElement.getLineNumber());
            }
            hg0Var2.d = null;
            hg0Var2.e = null;
            hg0Var = hg0.f;
        } else {
            hg0 hg0Var3 = new hg0();
            if (stackTraceElement != null) {
                hg0Var3.a = stackTraceElement.getFileName();
                hg0Var3.b = stackTraceElement.getMethodName();
                hg0Var3.c = String.valueOf(stackTraceElement.getLineNumber());
            }
            hg0Var3.d = null;
            hg0Var3.e = null;
            hg0Var = hg0Var3;
        }
        return (hg0) map.put(strValueOf, hg0Var);
    }

    @Nullable
    @Deprecated
    public View getBasePopupDecorViewProxy(b bVar) {
        try {
            r38 r38Var = ((c) getWindowManager(bVar)).b;
            Objects.requireNonNull(r38Var);
            return r38Var;
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    @Deprecated
    public ViewGroup.LayoutParams getDecorViewLayoutParams(b bVar) {
        try {
            return getBasePopupDecorViewProxy(bVar).getLayoutParams();
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    @Deprecated
    public hg0 getDump(b bVar) {
        HashMap map = ig0.a;
        String strValueOf = String.valueOf(bVar);
        hg0 hg0Var = (hg0) ig0.a.get(String.valueOf(bVar));
        if (!TextUtils.isEmpty(strValueOf) && hg0Var != null) {
            String[] strArrSplit = strValueOf.split("@");
            if (strArrSplit.length == 2) {
                hg0Var.d = strArrSplit[0];
                hg0Var.e = strArrSplit[1];
            }
        }
        return hg0Var;
    }

    @Nullable
    @Deprecated
    public b getPopupFromWindowManagerProxy(c cVar) {
        a aVar;
        if (cVar == null || (aVar = cVar.c) == null) {
            return null;
        }
        return aVar.a;
    }

    @Nullable
    @Deprecated
    public HashMap<String, LinkedList<c>> getPopupQueueMap() {
        return stb.a;
    }

    @Nullable
    @Deprecated
    public WindowManager getWindowManager(b bVar) {
        try {
            c cVar = bVar.g.a.b;
            Objects.requireNonNull(cVar);
            return cVar;
        } catch (Exception unused) {
            return null;
        }
    }

    @Deprecated
    public void setFitWindowManagerLayoutParamsCallback(b bVar, gg0 gg0Var) {
        try {
            bVar.c.getClass();
        } catch (Exception e) {
            razerdp.util.log.b.b("BasePopup", e);
        }
    }
}
