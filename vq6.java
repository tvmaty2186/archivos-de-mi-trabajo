package defpackage;

import android.util.Pair;
import com.facebook.common.util.TriState;
import com.facebook.imagepipeline.common.Priority;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class vq6 {
    public final Object a;
    public final CopyOnWriteArraySet b = new CopyOnWriteArraySet();
    public Closeable c;
    public float d;
    public int e;
    public og0 f;
    public m2 g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ hn0 f4406h;

    public vq6(hn0 hn0Var, Object obj) {
        this.f4406h = hn0Var;
        this.a = obj;
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                kd4.k(e);
            }
        }
    }

    public final boolean a(jd0 jd0Var, og0 og0Var) {
        vq6 vq6Var;
        Pair pairCreate = Pair.create(jd0Var, og0Var);
        synchronized (this) {
            try {
                hn0 hn0Var = this.f4406h;
                Object obj = this.a;
                synchronized (hn0Var) {
                    vq6Var = (vq6) hn0Var.a.get(obj);
                }
                if (vq6Var != this) {
                    return false;
                }
                this.b.add(pairCreate);
                ArrayList arrayListK = k();
                ArrayList arrayListL = l();
                ArrayList arrayListJ = j();
                Closeable closeableC = this.c;
                float f = this.d;
                int i2 = this.e;
                og0.c(arrayListK);
                og0.d(arrayListL);
                og0.b(arrayListJ);
                synchronized (pairCreate) {
                    try {
                        synchronized (this) {
                            try {
                                if (closeableC != this.c) {
                                    closeableC = null;
                                } else if (closeableC != null) {
                                    closeableC = this.f4406h.c(closeableC);
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (closeableC != null) {
                            if (f > 0.0f) {
                                jd0Var.i(f);
                            }
                            jd0Var.g(i2, closeableC);
                            b(closeableC);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                og0Var.a(new wm4(this, 1, pairCreate, false));
                return true;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final synchronized boolean c() {
        Iterator it = this.b.iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            if (((og0) ((Pair) it.next()).second).f()) {
                return true;
            }
        }
    }

    public final synchronized boolean d() {
        Iterator it = this.b.iterator();
        while (true) {
            if (!it.hasNext()) {
                return true;
            }
            if (!((og0) ((Pair) it.next()).second).g()) {
                return false;
            }
        }
    }

    public final synchronized Priority e() {
        Priority higherPriority;
        Priority priority;
        higherPriority = Priority.LOW;
        Iterator it = this.b.iterator();
        while (it.hasNext()) {
            og0 og0Var = (og0) ((Pair) it.next()).second;
            synchronized (og0Var) {
                priority = og0Var.f3805h;
            }
            higherPriority = Priority.getHigherPriority(higherPriority, priority);
        }
        return higherPriority;
    }

    public final void f(m2 m2Var, Throwable th) {
        synchronized (this) {
            try {
                if (this.g != m2Var) {
                    return;
                }
                this.b.clear();
                this.f4406h.e(this.a, this);
                b(this.c);
                this.c = null;
                for (Pair pair : this.b) {
                    synchronized (pair) {
                        try {
                            Object obj = pair.second;
                            ((og0) obj).c.b((og0) obj, this.f4406h.c, th, null);
                            og0 og0Var = this.f;
                            if (og0Var != null) {
                                ((og0) pair.second).i(og0Var.f);
                            }
                            ((jd0) pair.first).e(th);
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    public final void g(m2 m2Var, Closeable closeable, int i2) {
        synchronized (this) {
            try {
                if (this.g != m2Var) {
                    return;
                }
                b(this.c);
                this.c = null;
                int size = this.b.size();
                if (jd0.b(i2)) {
                    this.c = this.f4406h.c(closeable);
                    this.e = i2;
                } else {
                    this.b.clear();
                    this.f4406h.e(this.a, this);
                }
                for (Pair pair : this.b) {
                    synchronized (pair) {
                        try {
                            if (jd0.a(i2)) {
                                Object obj = pair.second;
                                ((og0) obj).c.c((og0) obj, this.f4406h.c, null);
                                og0 og0Var = this.f;
                                if (og0Var != null) {
                                    ((og0) pair.second).i(og0Var.f);
                                }
                                ((og0) pair.second).h(Integer.valueOf(size), this.f4406h.d);
                            }
                            ((jd0) pair.first).g(i2, closeable);
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void h(m2 m2Var, float f) {
        synchronized (this) {
            try {
                if (this.g != m2Var) {
                    return;
                }
                this.d = f;
                for (Pair pair : this.b) {
                    synchronized (pair) {
                        ((jd0) pair.first).i(f);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(TriState triState) {
        synchronized (this) {
            try {
                gf8.h(Boolean.valueOf(this.f == null));
                gf8.h(Boolean.valueOf(this.g == null));
                if (this.b.isEmpty()) {
                    this.f4406h.e(this.a, this);
                    return;
                }
                og0 og0Var = (og0) ((Pair) this.b.iterator().next()).second;
                og0 og0Var2 = new og0(og0Var.a, og0Var.b, null, og0Var.c, og0Var.d, og0Var.e, d(), c(), e(), og0Var.l);
                this.f = og0Var2;
                og0Var2.i(og0Var.f);
                if (triState.isSet()) {
                    this.f.h(Boolean.valueOf(triState.asBoolean()), "started_as_prefetch");
                }
                m2 m2Var = new m2(this, 1);
                this.g = m2Var;
                this.f4406h.b.b(m2Var, this.f);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final synchronized ArrayList j() {
        og0 og0Var = this.f;
        ArrayList arrayList = null;
        if (og0Var == null) {
            return null;
        }
        boolean zC = c();
        synchronized (og0Var) {
            if (zC != og0Var.f3806i) {
                og0Var.f3806i = zC;
                arrayList = new ArrayList(og0Var.k);
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList k() {
        og0 og0Var = this.f;
        ArrayList arrayList = null;
        if (og0Var == null) {
            return null;
        }
        boolean zD = d();
        synchronized (og0Var) {
            if (zD != og0Var.g) {
                og0Var.g = zD;
                arrayList = new ArrayList(og0Var.k);
            }
        }
        return arrayList;
    }

    public final synchronized ArrayList l() {
        og0 og0Var = this.f;
        ArrayList arrayList = null;
        if (og0Var == null) {
            return null;
        }
        Priority priorityE = e();
        synchronized (og0Var) {
            if (priorityE != og0Var.f3805h) {
                og0Var.f3805h = priorityE;
                arrayList = new ArrayList(og0Var.k);
            }
        }
        return arrayList;
    }
}
