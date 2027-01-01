package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppLocalesMetadataHolderService;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class st {
    public static final zb9 a = new zb9(new wn2(2));
    public static int b = -100;
    public static tx5 c = null;
    public static tx5 d = null;
    public static Boolean e = null;
    public static boolean f = false;
    public static final yy g = new yy(0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f4146h = new Object();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object f4147i = new Object();

    public static boolean c(Context context) {
        if (e == null) {
            try {
                int i2 = AppLocalesMetadataHolderService.a;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) AppLocalesMetadataHolderService.class), kw.a() | 128).metaData;
                if (bundle != null) {
                    e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                e = Boolean.FALSE;
            }
        }
        return e.booleanValue();
    }

    public static void f(du duVar) {
        synchronized (f4146h) {
            try {
                yy yyVar = g;
                yyVar.getClass();
                xy xyVar = new xy(yyVar);
                while (xyVar.hasNext()) {
                    st stVar = (st) ((WeakReference) xyVar.next()).get();
                    if (stVar == duVar || stVar == null) {
                        xyVar.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void k(int i2) {
        if ((i2 == -1 || i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3) && b != i2) {
            b = i2;
            synchronized (f4146h) {
                try {
                    yy yyVar = g;
                    yyVar.getClass();
                    xy xyVar = new xy(yyVar);
                    while (xyVar.hasNext()) {
                        st stVar = (st) ((WeakReference) xyVar.next()).get();
                        if (stVar != null) {
                            ((du) stVar).n(true, true);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void d();

    public abstract void e();

    public abstract boolean g(int i2);

    public abstract void h(int i2);

    public abstract void i(View view);

    public abstract void j(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void l(CharSequence charSequence);

    public abstract x5 m(w5 w5Var);
}
