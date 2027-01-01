package defpackage;

import android.os.Handler;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.AdapterView;
import android.widget.ListView;
import com.facebook.internal.a0;
import com.facebook.internal.c0;
import com.facebook.j0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.d;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class jc1 implements ViewTreeObserver.OnGlobalLayoutListener, ViewTreeObserver.OnScrollChangedListener, Runnable {
    public final WeakReference a;
    public ArrayList b;
    public final HashSet c;
    public final String d;

    public jc1(View view, Handler handler, HashSet hashSet, String str) {
        handler.getClass();
        hashSet.getClass();
        this.a = new WeakReference(view);
        this.c = hashSet;
        this.d = str;
        handler.postDelayed(this, 200L);
    }

    public final void a() {
        AdapterView adapterView;
        ArrayList arrayList = this.b;
        if (arrayList != null) {
            WeakReference weakReference = this.a;
            if (weakReference.get() != null) {
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    xb3 xb3Var = (xb3) arrayList.get(i2);
                    View view = (View) weakReference.get();
                    if (xb3Var != null && view != null) {
                        String strA = xb3Var.a();
                        String str = this.d;
                        if (strA == null || strA.length() == 0 || Intrinsics.b(xb3Var.a(), str)) {
                            List listC = xb3Var.c();
                            if (listC.size() <= 25) {
                                ArrayList arrayListO = ki1.o(view, listC, 0, -1, str);
                                int size2 = arrayListO.size();
                                int i3 = 0;
                                while (i3 < size2) {
                                    Object obj = arrayListO.get(i3);
                                    i3++;
                                    ic1 ic1Var = (ic1) obj;
                                    try {
                                        View viewA = ic1Var.a();
                                        if (viewA != null) {
                                            View viewA2 = m9b.a(viewA);
                                            HashSet hashSet = this.c;
                                            if (viewA2 != null && m9b.a.m(viewA, viewA2)) {
                                                View viewA3 = ic1Var.a();
                                                if (viewA3 != null) {
                                                    String strB = ic1Var.b();
                                                    View.OnTouchListener onTouchListenerG = m9b.g(viewA3);
                                                    boolean z = (onTouchListenerG instanceof ff8) && ((ff8) onTouchListenerG).a();
                                                    if (!hashSet.contains(strB) && !z) {
                                                        viewA3.setOnTouchListener(gf8.y(xb3Var, view, viewA3));
                                                        hashSet.add(strB);
                                                    }
                                                }
                                            } else if (!d.y(viewA.getClass().getName(), "com.facebook.react", false)) {
                                                if (!(viewA instanceof AdapterView)) {
                                                    View viewA4 = ic1Var.a();
                                                    if (viewA4 != null) {
                                                        String strB2 = ic1Var.b();
                                                        View.OnClickListener onClickListenerF = m9b.f(viewA4);
                                                        boolean z2 = (onClickListenerF instanceof ec1) && ((ec1) onClickListenerF).a();
                                                        if (!hashSet.contains(strB2) && !z2) {
                                                            viewA4.setOnClickListener(gc1.f(xb3Var, view, viewA4));
                                                            hashSet.add(strB2);
                                                        }
                                                    }
                                                } else if ((viewA instanceof ListView) && (adapterView = (AdapterView) ic1Var.a()) != null) {
                                                    String strB3 = ic1Var.b();
                                                    AdapterView.OnItemClickListener onItemClickListener = adapterView.getOnItemClickListener();
                                                    boolean z3 = (onItemClickListener instanceof fc1) && ((fc1) onItemClickListener).a();
                                                    if (!hashSet.contains(strB3) && !z3) {
                                                        adapterView.setOnItemClickListener(gc1.g(xb3Var, view, adapterView));
                                                        hashSet.add(strB3);
                                                    }
                                                }
                                            }
                                        }
                                    } catch (Exception unused) {
                                        st1.a.contains(kc1.class);
                                        j0 j0Var = j0.a;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        a();
    }

    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
    public final void onScrollChanged() {
        a();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            a0 a0VarB = c0.b(j0.b());
            if (a0VarB != null && a0VarB.j) {
                this.b = r34.y(a0VarB.k);
                View view = (View) this.a.get();
                if (view == null) {
                    return;
                }
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.addOnGlobalLayoutListener(this);
                    viewTreeObserver.addOnScrollChangedListener(this);
                }
                a();
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }
}
