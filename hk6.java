package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import com.moloco.sdk.internal.publisher.w;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class hk6 implements ViewTreeObserver.OnGlobalFocusChangeListener {
    public static final HashMap e = new HashMap();
    public final WeakReference c;
    public final LinkedHashSet a = new LinkedHashSet();
    public final Handler b = new Handler(Looper.getMainLooper());
    public final AtomicBoolean d = new AtomicBoolean(false);

    public hk6(Activity activity) {
        this.c = new WeakReference(activity);
    }

    /* JADX INFO: Removed unreachable split cross block B:23:0x0034 */
    public final void a(View view) {
        Set set = st1.a;
        if (set.contains(this)) {
            return;
        }
        try {
            oi5 oi5Var = new oi5(17, view, this);
            if (!set.contains(this)) {
                try {
                    if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
                        oi5Var.run();
                    } else {
                        this.b.post(oi5Var);
                    }
                } catch (Throwable th) {
                    st1.a(this, th);
                }
            }
        } catch (Throwable th2) {
            st1.a(this, th2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00b9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x00d0 A[SYNTHETIC] */
    public final void b(View view) {
        String str;
        String str2;
        boolean zMatches;
        LinkedHashSet linkedHashSet = this.a;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            String lowerCase = StringsKt.x0(((EditText) view).getText().toString()).toString().toLowerCase();
            lowerCase.getClass();
            if (lowerCase.length() != 0 && !linkedHashSet.contains(lowerCase) && lowerCase.length() <= 100) {
                linkedHashSet.add(lowerCase);
                HashMap map = new HashMap();
                ArrayList arrayListL = ck6.l(view);
                CopyOnWriteArraySet copyOnWriteArraySet = fk6.d;
                ArrayList arrayList = null;
                for (fk6 fk6Var : new HashSet(fk6.a())) {
                    String strReplace = "r2".equals(fk6Var.c()) ? new Regex("[^\\d.]").replace(lowerCase, "") : lowerCase;
                    if (st1.a.contains(fk6Var)) {
                        str = null;
                    } else {
                        try {
                            str = fk6Var.b;
                        } catch (Throwable th) {
                            st1.a(fk6Var, th);
                            str = null;
                        }
                    }
                    int i2 = 0;
                    if (str.length() > 0) {
                        if (st1.a.contains(fk6Var)) {
                            str2 = null;
                            if (st1.a.contains(ck6.class)) {
                                zMatches = false;
                                if (!zMatches) {
                                }
                            } else {
                                try {
                                    strReplace.getClass();
                                    str2.getClass();
                                    zMatches = new Regex(str2).matches(strReplace);
                                } catch (Throwable th2) {
                                    st1.a(ck6.class, th2);
                                    zMatches = false;
                                }
                                if (!zMatches) {
                                }
                            }
                        } else {
                            try {
                                str2 = fk6Var.b;
                            } catch (Throwable th3) {
                                st1.a(fk6Var, th3);
                                str2 = null;
                            }
                            if (st1.a.contains(ck6.class)) {
                                zMatches = false;
                                if (!zMatches) {
                                }
                            } else {
                                strReplace.getClass();
                                str2.getClass();
                                zMatches = new Regex(str2).matches(strReplace);
                                if (!zMatches) {
                                }
                            }
                        }
                    }
                    if (ck6.o(arrayListL, fk6Var.b())) {
                        s62.g(fk6Var.c(), map, strReplace);
                    } else {
                        if (arrayList == null) {
                            if (st1.a.contains(ck6.class)) {
                                arrayList = null;
                            } else {
                                try {
                                    arrayList = new ArrayList();
                                    ViewGroup viewGroupI = m9b.i(view);
                                    if (viewGroupI != null) {
                                        ArrayList arrayListB = m9b.b(viewGroupI);
                                        int size = arrayListB.size();
                                        while (i2 < size) {
                                            Object obj = arrayListB.get(i2);
                                            i2++;
                                            View view2 = (View) obj;
                                            if (view != view2) {
                                                arrayList.addAll(ck6.b.n(view2));
                                            }
                                        }
                                    }
                                } catch (Throwable th4) {
                                    st1.a(ck6.class, th4);
                                    arrayList = null;
                                }
                            }
                        }
                        if (ck6.o(arrayList, fk6Var.b())) {
                            s62.g(fk6Var.c(), map, strReplace);
                        }
                    }
                }
                w.m(map);
            }
        } catch (Throwable th5) {
            st1.a(this, th5);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
    public final void onGlobalFocusChanged(View view, View view2) {
        if (st1.a.contains(this)) {
            return;
        }
        if (view != null) {
            try {
                a(view);
            } catch (Throwable th) {
                st1.a(this, th);
                return;
            }
        }
        if (view2 != null) {
            a(view2);
        }
    }
}
