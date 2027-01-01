package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.view.Window;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ro9 {
    public static final WeakHashMap a = new WeakHashMap();
    public static final WeakHashMap b = new WeakHashMap();
    public static final ArrayList c = new ArrayList();

    public static Activity a(Dialog dialog) {
        if (dialog.getOwnerActivity() != null) {
            return dialog.getOwnerActivity();
        }
        Context context = dialog.getContext();
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            if (baseContext == context) {
                return null;
            }
            context = baseContext;
        }
        return null;
    }

    public static void b(Dialog dialog) {
        ArrayList arrayList = c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Dialog dialog2 = (Dialog) ((WeakReference) arrayList.get(size)).get();
            if (dialog2 == null || dialog2 == dialog) {
                arrayList.remove(size);
            }
        }
    }

    public static void c(Dialog dialog) {
        Window window = dialog.getWindow();
        if (window != null) {
            WeakHashMap weakHashMap = b;
            if (weakHashMap.containsKey(dialog)) {
                return;
            }
            weakHashMap.put(dialog, Boolean.TRUE);
            WeakReference weakReference = new WeakReference(dialog);
            View decorView = window.getDecorView();
            decorView.addOnAttachStateChangeListener(new zk(weakReference, 8));
            WeakHashMap weakHashMap2 = d7b.a;
            if (decorView.isAttachedToWindow()) {
                b(dialog);
                c.add(new WeakReference(dialog));
            }
        }
    }
}
