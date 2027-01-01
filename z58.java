package defpackage;

import android.content.Context;
import android.content.MutableContextWrapper;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.View;
import android.view.ViewGroup;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class z58 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();
    public static final ConcurrentHashMap c = new ConcurrentHashMap();

    public static void a() {
        a.clear();
        b.clear();
        c.clear();
    }

    public static View b(int i2, ViewGroup viewGroup, Context context) {
        int next;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) a.get(Integer.valueOf(i2));
        View view = concurrentLinkedQueue != null ? (View) concurrentLinkedQueue.poll() : null;
        Context context2 = view != null ? view.getContext() : null;
        if (context2 instanceof MutableContextWrapper) {
            MutableContextWrapper mutableContextWrapper = (MutableContextWrapper) context2;
            if (!Intrinsics.b(mutableContextWrapper.getBaseContext(), context)) {
                mutableContextWrapper.setBaseContext(context);
            }
        }
        if (view == null) {
            return null;
        }
        if (context != null && viewGroup != null) {
            XmlResourceParser layout = context.getResources().getLayout(i2);
            layout.getClass();
            try {
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(layout);
                do {
                    next = layout.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                view.setLayoutParams(viewGroup.generateLayoutParams(attributeSetAsAttributeSet));
                return view;
            } catch (Exception unused) {
            } finally {
                layout.close();
            }
        }
        return view;
    }
}
