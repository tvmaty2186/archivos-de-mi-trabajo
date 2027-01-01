package defpackage;

import android.util.SparseArray;
import com.facebook.react.bridge.ReactContext;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ci4 {
    public static final WeakHashMap e = new WeakHashMap();
    public final CopyOnWriteArraySet a;
    public final CopyOnWriteArraySet b;
    public final ConcurrentHashMap c;
    public final SparseArray d;

    public ci4(ReactContext reactContext) {
        new WeakReference(reactContext);
        this.a = new CopyOnWriteArraySet();
        new AtomicInteger(0);
        this.b = new CopyOnWriteArraySet();
        this.c = new ConcurrentHashMap();
        this.d = new SparseArray();
    }
}
