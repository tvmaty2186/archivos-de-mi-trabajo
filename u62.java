package defpackage;

import android.graphics.Bitmap;
import com.facebook.common.references.SharedReference$NullReferenceException;
import java.io.Closeable;
import java.util.IdentityHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class u62 implements Cloneable, Closeable {
    public static final k05 e;
    public static final yy5 f;
    public boolean a = false;
    public final zj9 b;
    public final db1 c;
    public final Throwable d;

    static {
        int i2 = 6;
        e = new k05(i2);
        f = new yy5(i2);
    }

    public u62(zj9 zj9Var, db1 db1Var, Throwable th) {
        int i2;
        boolean z;
        zj9Var.getClass();
        this.b = zj9Var;
        synchronized (zj9Var) {
            synchronized (zj9Var) {
                i2 = zj9Var.b;
                z = i2 > 0;
            }
            this.c = db1Var;
            this.d = th;
        }
        if (!z) {
            throw new SharedReference$NullReferenceException();
        }
        zj9Var.b = i2 + 1;
        this.c = db1Var;
        this.d = th;
    }

    public static boolean U(u62 u62Var) {
        return u62Var != null && u62Var.s();
    }

    public static u62 Y(Closeable closeable) {
        return Z(closeable, e, f);
    }

    public static u62 Z(Object obj, tw8 tw8Var, db1 db1Var) {
        if (obj == null) {
            return null;
        }
        db1Var.y();
        if (!(obj instanceof Bitmap)) {
            boolean z = obj instanceof za1;
        }
        return new u62(obj, tw8Var, db1Var, null, true);
    }

    public static u62 n(u62 u62Var) {
        if (u62Var != null) {
            return u62Var.m();
        }
        return null;
    }

    public static void p(u62 u62Var) {
        if (u62Var != null) {
            u62Var.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x002f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0038  */
    /* JADX WARN: Code duplicated, block: B:32:0x003c  */
    /* JADX WARN: Code duplicated, block: B:37:0x004a A[Catch: all -> 0x005a, TryCatch #3 {all -> 0x005a, blocks: (B:35:0x0042, B:37:0x004a, B:44:0x0072, B:40:0x005c, B:42:0x0062, B:43:0x0066), top: B:68:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x005c A[Catch: all -> 0x005a, TryCatch #3 {all -> 0x005a, blocks: (B:35:0x0042, B:37:0x004a, B:44:0x0072, B:40:0x005c, B:42:0x0062, B:43:0x0066), top: B:68:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0062 A[Catch: all -> 0x005a, TryCatch #3 {all -> 0x005a, blocks: (B:35:0x0042, B:37:0x004a, B:44:0x0072, B:40:0x005c, B:42:0x0062, B:43:0x0066), top: B:68:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x0066 A[Catch: all -> 0x005a, TryCatch #3 {all -> 0x005a, blocks: (B:35:0x0042, B:37:0x004a, B:44:0x0072, B:40:0x005c, B:42:0x0062, B:43:0x0066), top: B:68:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0079 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:65:0x0030 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x0042 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        int i2;
        boolean z;
        int i3;
        Object obj;
        tw8 tw8Var;
        IdentityHashMap identityHashMap;
        Integer num;
        synchronized (this) {
            try {
                if (this.a) {
                    return;
                }
                this.a = true;
                zj9 zj9Var = this.b;
                synchronized (zj9Var) {
                    synchronized (zj9Var) {
                        i2 = zj9Var.b;
                        z = i2 > 0;
                    }
                    if (i3 == 0) {
                        synchronized (zj9Var) {
                            obj = zj9Var.a;
                            zj9Var.a = null;
                        }
                        if (obj != null) {
                            tw8Var = zj9Var.c;
                            if (tw8Var != null) {
                                tw8Var.d(obj);
                            }
                            identityHashMap = zj9.d;
                            synchronized (identityHashMap) {
                                try {
                                    num = (Integer) identityHashMap.get(obj);
                                    if (num == null) {
                                        xi3.q("SharedReference", "No entry in sLiveObjects for value of type %s", obj.getClass());
                                    } else if (num.intValue() == 1) {
                                        identityHashMap.remove(obj);
                                    } else {
                                        identityHashMap.put(obj, Integer.valueOf(num.intValue() - 1));
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                        }
                    }
                }
                if (!z) {
                    throw new SharedReference$NullReferenceException();
                }
                gf8.h(Boolean.valueOf(i2 > 0));
                i3 = zj9Var.b - 1;
                zj9Var.b = i3;
                if (i3 == 0) {
                    synchronized (zj9Var) {
                        obj = zj9Var.a;
                        zj9Var.a = null;
                        if (obj != null) {
                            tw8Var = zj9Var.c;
                            if (tw8Var != null) {
                                tw8Var.d(obj);
                            }
                            identityHashMap = zj9.d;
                            synchronized (identityHashMap) {
                                num = (Integer) identityHashMap.get(obj);
                                if (num == null) {
                                    xi3.q("SharedReference", "No entry in sLiveObjects for value of type %s", obj.getClass());
                                } else if (num.intValue() == 1) {
                                    identityHashMap.remove(obj);
                                } else {
                                    identityHashMap.put(obj, Integer.valueOf(num.intValue() - 1));
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.a) {
                    super.finalize();
                    return;
                }
                Object objA = this.b.a();
                xi3.p("DefaultCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.b)), objA == null ? null : objA.getClass().getName());
                db1 db1Var = this.c;
                if (db1Var != null) {
                    db1Var.n(this.b, this.d);
                }
                close();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public final u62 clone() {
        gf8.n(s());
        return new u62(this.b, this.c, this.d != null ? new Throwable() : null);
    }

    public synchronized u62 m() {
        if (!s()) {
            return null;
        }
        return clone();
    }

    public final synchronized Object r() {
        Object objA;
        gf8.n(!this.a);
        objA = this.b.a();
        objA.getClass();
        return objA;
    }

    public synchronized boolean s() {
        return !this.a;
    }

    public u62(Object obj, tw8 tw8Var, db1 db1Var, Throwable th, boolean z) {
        this.b = new zj9(obj, tw8Var, z);
        this.c = db1Var;
        this.d = th;
    }
}
