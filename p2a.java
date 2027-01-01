package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import java.lang.reflect.Constructor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class p2a {
    public CharSequence A;
    public CharSequence B;
    public final /* synthetic */ q2a E;
    public final Menu a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3852h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3853i;
    public int j;
    public CharSequence k;
    public CharSequence l;
    public int m;
    public char n;
    public int o;
    public char p;
    public int q;
    public int r;
    public boolean s;
    public boolean t;
    public boolean u;
    public int v;
    public int w;
    public String x;
    public String y;
    public y5 z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public boolean f = true;
    public boolean g = true;

    public p2a(q2a q2aVar, Menu menu) {
        this.E = q2aVar;
        this.a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.E.c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception unused) {
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        q2a q2aVar = this.E;
        Context context = q2aVar.c;
        boolean z = false;
        menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
        int i2 = this.v;
        if (i2 >= 0) {
            menuItem.setShowAsAction(i2);
        }
        if (this.y != null) {
            if (context.isRestricted()) {
                j2b.h("The android:onClick attribute cannot be used within a restricted context");
                return;
            }
            if (q2aVar.d == null) {
                q2aVar.d = q2a.a(context);
            }
            Object obj = q2aVar.d;
            String str = this.y;
            o2a o2aVar = new o2a();
            o2aVar.b = obj;
            Class<?> cls = obj.getClass();
            try {
                o2aVar.c = cls.getMethod(str, o2a.d);
                menuItem.setOnMenuItemClickListener(o2aVar);
            } catch (Exception e) {
                StringBuilder sbO = js1.o("Couldn't resolve menu item onClick handler ", str, " in class ");
                sbO.append(cls.getName());
                InflateException inflateException = new InflateException(sbO.toString());
                inflateException.initCause(e);
                throw inflateException;
            }
        }
        if (this.r >= 2) {
            if (menuItem instanceof qh6) {
                ((qh6) menuItem).f(true);
            } else if (menuItem instanceof vh6) {
                vh6 vh6Var = (vh6) menuItem;
                r2a r2aVar = vh6Var.c;
                try {
                    if (vh6Var.d == null) {
                        vh6Var.d = r2aVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    vh6Var.d.invoke(r2aVar, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }
        String str2 = this.x;
        if (str2 != null) {
            menuItem.setActionView((View) a(str2, q2a.e, q2aVar.a));
            z = true;
        }
        int i3 = this.w;
        if (i3 > 0 && !z) {
            menuItem.setActionView(i3);
        }
        y5 y5Var = this.z;
        if (y5Var != null && (menuItem instanceof r2a)) {
            ((r2a) menuItem).a(y5Var);
        }
        CharSequence charSequence = this.A;
        boolean z2 = menuItem instanceof r2a;
        if (z2) {
            ((r2a) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            nh6.h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z2) {
            ((r2a) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            nh6.m(menuItem, charSequence2);
        }
        char c = this.n;
        int i4 = this.o;
        if (z2) {
            ((r2a) menuItem).setAlphabeticShortcut(c, i4);
        } else if (Build.VERSION.SDK_INT >= 26) {
            nh6.g(menuItem, c, i4);
        }
        char c2 = this.p;
        int i5 = this.q;
        if (z2) {
            ((r2a) menuItem).setNumericShortcut(c2, i5);
        } else if (Build.VERSION.SDK_INT >= 26) {
            nh6.k(menuItem, c2, i5);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z2) {
                ((r2a) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                nh6.j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z2) {
                ((r2a) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                nh6.i(menuItem, colorStateList);
            }
        }
    }
}
