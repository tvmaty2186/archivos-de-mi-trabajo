package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class uma {
    public static final qhc a;
    public static final d36 b;

    static {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 29) {
            a = new zma();
        } else if (i2 >= 28) {
            a = new yma();
        } else if (i2 >= 26) {
            a = new xma();
        } else if (wma.k != null) {
            a = new wma();
        } else {
            a = new vma();
        }
        b = new d36(16);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Typeface a(Context context, hv3 hv3Var, Resources resources, int i2, String str, int i3, int i4, lu0 lu0Var, boolean z) {
        Typeface typefaceR;
        Typeface typefaceCreate;
        int i5 = 19;
        int i6 = -3;
        if (hv3Var instanceof kv3) {
            kv3 kv3Var = (kv3) hv3Var;
            String str2 = kv3Var.d;
            Typeface typeface = null;
            boolean z2 = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            Object[] objArr3 = 0;
            Object[] objArr4 = 0;
            if (str2 == null || str2.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                if (lu0Var != null) {
                    new Handler(Looper.getMainLooper()).post(new fr7(i5, lu0Var, typefaceCreate));
                }
                return typefaceCreate;
            }
            int i7 = 1;
            Object[] objArr5 = !z ? lu0Var != null : kv3Var.c != 0;
            int i8 = z ? kv3Var.b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            iy4 iy4Var = new iy4();
            iy4Var.a = lu0Var;
            oc2 oc2Var = kv3Var.a;
            j8c j8cVar = new j8c(iy4Var, handler, z2);
            int i9 = 10;
            if (objArr5 == true) {
                d36 d36Var = fv3.a;
                String str3 = ((String) oc2Var.f) + "-" + i4;
                Typeface typeface2 = (Typeface) fv3.a.get(str3);
                if (typeface2 != null) {
                    handler.post(new s5(iy4Var, i9, typeface2, objArr4 == true ? 1 : 0));
                    typeface = typeface2;
                } else if (i8 == -1) {
                    ev3 ev3VarA = fv3.a(str3, context, oc2Var, i4);
                    j8cVar.x(ev3VarA);
                    typeface = ev3VarA.a;
                } else {
                    try {
                        try {
                            try {
                                try {
                                    ev3 ev3Var = (ev3) fv3.b.submit(new cv3(str3, context, oc2Var, i4, 0)).get(i8, TimeUnit.MILLISECONDS);
                                    j8cVar.x(ev3Var);
                                    typeface = ev3Var.a;
                                } catch (TimeoutException unused) {
                                    throw new InterruptedException("timeout");
                                }
                            } catch (InterruptedException e) {
                                throw e;
                            }
                        } catch (ExecutionException e2) {
                            throw new RuntimeException(e2);
                        }
                    } catch (InterruptedException unused2) {
                        ((Handler) j8cVar.b).post(new sy0(j8cVar.a, i6, (int) (objArr3 == true ? 1 : 0)));
                    }
                }
            } else {
                d36 d36Var2 = fv3.a;
                String str4 = ((String) oc2Var.f) + "-" + i4;
                Typeface typeface3 = (Typeface) fv3.a.get(str4);
                if (typeface3 != null) {
                    handler.post(new s5(iy4Var, i9, typeface3, objArr2 == true ? 1 : 0));
                    typeface = typeface3;
                } else {
                    dv3 dv3Var = new dv3(j8cVar, objArr == true ? 1 : 0);
                    synchronized (fv3.c) {
                        try {
                            hl9 hl9Var = fv3.d;
                            ArrayList arrayList = (ArrayList) hl9Var.get(str4);
                            if (arrayList != null) {
                                arrayList.add(dv3Var);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(dv3Var);
                                hl9Var.put(str4, arrayList2);
                                cv3 cv3Var = new cv3(str4, context, oc2Var, i4, 1);
                                ThreadPoolExecutor threadPoolExecutor = fv3.b;
                                dv3 dv3Var2 = new dv3(str4, i7);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                ky0 ky0Var = new ky0(i9);
                                ky0Var.b = cv3Var;
                                ky0Var.c = dv3Var2;
                                ky0Var.d = handler2;
                                threadPoolExecutor.execute(ky0Var);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            typefaceR = typeface;
        } else {
            typefaceR = a.r(context, (iv3) hv3Var, resources, i4);
            if (lu0Var != null) {
                if (typefaceR != null) {
                    new Handler(Looper.getMainLooper()).post(new fr7(i5, lu0Var, typefaceR));
                } else {
                    lu0Var.n(-3);
                }
            }
        }
        if (typefaceR != null) {
            b.put(b(resources, i2, str, i3, i4), typefaceR);
        }
        return typefaceR;
    }

    public static String b(Resources resources, int i2, String str, int i3, int i4) {
        return resources.getResourcePackageName(i2) + '-' + str + '-' + i3 + '-' + i2 + '-' + i4;
    }
}
