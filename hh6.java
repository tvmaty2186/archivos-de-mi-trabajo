package defpackage;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class hh6 implements Menu {
    public static final int[] y = {1, 4, 5, 3, 2, 0};
    public final Context a;
    public final Resources b;
    public boolean c;
    public final boolean d;
    public fh6 e;
    public final ArrayList f;
    public final ArrayList g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f2938i;
    public final ArrayList j;
    public boolean k;
    public CharSequence m;
    public Drawable n;
    public View o;
    public qh6 v;
    public boolean x;
    public int l = 0;
    public boolean p = false;
    public boolean q = false;
    public boolean r = false;
    public boolean s = false;
    public final ArrayList t = new ArrayList();
    public final CopyOnWriteArrayList u = new CopyOnWriteArrayList();
    public boolean w = false;

    public hh6(Context context) {
        boolean zB;
        boolean z = false;
        this.a = context;
        Resources resources = context.getResources();
        this.b = resources;
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.f2937h = true;
        this.f2938i = new ArrayList();
        this.j = new ArrayList();
        this.k = true;
        if (resources.getConfiguration().keyboard != 1) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
            Method method = n7b.a;
            if (Build.VERSION.SDK_INT >= 28) {
                zB = l7b.b(viewConfiguration);
            } else {
                Resources resources2 = context.getResources();
                int identifier = resources2.getIdentifier("config_showMenuShortcutsWhenKeyboardPresent", "bool", "android");
                zB = identifier != 0 && resources2.getBoolean(identifier);
            }
            if (zB) {
                z = true;
            }
        }
        this.d = z;
    }

    public final void A() {
        this.p = false;
        if (this.q) {
            this.q = false;
            q(this.r);
        }
    }

    public final void B() {
        if (this.p) {
            return;
        }
        this.p = true;
        this.q = false;
        this.r = false;
    }

    public qh6 a(int i2, int i3, int i4, CharSequence charSequence) {
        int i5;
        int i6 = ((-65536) & i4) >> 16;
        if (i6 < 0 || i6 >= 6) {
            zg0.p("order does not contain a valid category.");
            return null;
        }
        int i7 = (y[i6] << 16) | (65535 & i4);
        qh6 qh6Var = new qh6(this, i2, i3, i4, i7, charSequence, this.l);
        ArrayList arrayList = this.f;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (((qh6) arrayList.get(size)).d <= i7) {
                i5 = size + 1;
                arrayList.add(i5, qh6Var);
                q(true);
                return qh6Var;
            }
        }
        i5 = 0;
        arrayList.add(i5, qh6Var);
        q(true);
        return qh6Var;
    }

    @Override // android.view.Menu
    public final MenuItem add(int i2) {
        return a(0, 0, 0, this.b.getString(i2));
    }

    @Override // android.view.Menu
    public final int addIntentOptions(int i2, int i3, int i4, ComponentName componentName, Intent[] intentArr, Intent intent, int i5, MenuItem[] menuItemArr) {
        int i6;
        PackageManager packageManager = this.a.getPackageManager();
        List<ResolveInfo> listQueryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = listQueryIntentActivityOptions != null ? listQueryIntentActivityOptions.size() : 0;
        if ((i5 & 1) == 0) {
            removeGroup(i2);
        }
        for (int i7 = 0; i7 < size; i7++) {
            ResolveInfo resolveInfo = listQueryIntentActivityOptions.get(i7);
            int i8 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i8 < 0 ? intent : intentArr[i8]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            qh6 qh6VarA = a(i2, i3, i4, resolveInfo.loadLabel(packageManager));
            qh6VarA.setIcon(resolveInfo.loadIcon(packageManager));
            qh6VarA.g = intent2;
            if (menuItemArr != null && (i6 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i6] = qh6VarA;
            }
        }
        return size;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i2, int i3, int i4, CharSequence charSequence) {
        qh6 qh6VarA = a(i2, i3, i4, charSequence);
        k0a k0aVar = new k0a(this.a, this, qh6VarA);
        qh6VarA.o = k0aVar;
        k0aVar.setHeaderTitle(qh6VarA.e);
        return k0aVar;
    }

    public final void b(ci6 ci6Var) {
        c(ci6Var, this.a);
    }

    public final void c(ci6 ci6Var, Context context) {
        this.u.add(new WeakReference(ci6Var));
        ci6Var.l(context, this);
        this.k = true;
    }

    @Override // android.view.Menu
    public final void clear() {
        qh6 qh6Var = this.v;
        if (qh6Var != null) {
            e(qh6Var);
        }
        this.f.clear();
        q(true);
    }

    public final void clearHeader() {
        this.n = null;
        this.m = null;
        this.o = null;
        q(false);
    }

    @Override // android.view.Menu
    public final void close() {
        d(true);
    }

    public final void d(boolean z) {
        if (this.s) {
            return;
        }
        this.s = true;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            ci6 ci6Var = (ci6) weakReference.get();
            if (ci6Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                ci6Var.b(this, z);
            }
        }
        this.s = false;
    }

    public boolean e(qh6 qh6Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        boolean zJ = false;
        if (!copyOnWriteArrayList.isEmpty() && this.v == qh6Var) {
            B();
            for (WeakReference weakReference : copyOnWriteArrayList) {
                ci6 ci6Var = (ci6) weakReference.get();
                if (ci6Var != null) {
                    zJ = ci6Var.j(qh6Var);
                    if (zJ) {
                        break;
                    }
                } else {
                    copyOnWriteArrayList.remove(weakReference);
                }
            }
            A();
            if (zJ) {
                this.v = null;
            }
        }
        return zJ;
    }

    public boolean f(hh6 hh6Var, MenuItem menuItem) {
        fh6 fh6Var = this.e;
        return fh6Var != null && fh6Var.w(hh6Var, menuItem);
    }

    @Override // android.view.Menu
    public final MenuItem findItem(int i2) {
        MenuItem menuItemFindItem;
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            qh6 qh6Var = (qh6) arrayList.get(i3);
            if (qh6Var.a == i2) {
                return qh6Var;
            }
            if (qh6Var.hasSubMenu() && (menuItemFindItem = qh6Var.o.findItem(i2)) != null) {
                return menuItemFindItem;
            }
        }
        return null;
    }

    public boolean g(qh6 qh6Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        boolean zG = false;
        if (copyOnWriteArrayList.isEmpty()) {
            return false;
        }
        B();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            ci6 ci6Var = (ci6) weakReference.get();
            if (ci6Var != null) {
                zG = ci6Var.g(qh6Var);
                if (zG) {
                    break;
                }
            } else {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
        A();
        if (zG) {
            this.v = qh6Var;
        }
        return zG;
    }

    @Override // android.view.Menu
    public final MenuItem getItem(int i2) {
        return (MenuItem) this.f.get(i2);
    }

    public final qh6 h(int i2, KeyEvent keyEvent) {
        ArrayList arrayList = this.t;
        arrayList.clear();
        i(arrayList, i2, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return (qh6) arrayList.get(0);
        }
        boolean zO = o();
        for (int i3 = 0; i3 < size; i3++) {
            qh6 qh6Var = (qh6) arrayList.get(i3);
            char c = zO ? qh6Var.j : qh6Var.f3966h;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (zO && c == '\b' && i2 == 67))) {
                return qh6Var;
            }
        }
        return null;
    }

    @Override // android.view.Menu
    public final boolean hasVisibleItems() {
        if (this.x) {
            return true;
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            if (((qh6) arrayList.get(i2)).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public final void i(List list, int i2, KeyEvent keyEvent) {
        boolean zO = o();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i2 == 67) {
            ArrayList arrayList = this.f;
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                qh6 qh6Var = (qh6) arrayList.get(i3);
                if (qh6Var.hasSubMenu()) {
                    qh6Var.o.i(list, i2, keyEvent);
                }
                char c = zO ? qh6Var.j : qh6Var.f3966h;
                if ((modifiers & 69647) == ((zO ? qh6Var.k : qh6Var.f3967i) & 69647) && c != 0) {
                    char[] cArr = keyData.meta;
                    if ((c == cArr[0] || c == cArr[2] || (zO && c == '\b' && i2 == 67)) && qh6Var.isEnabled()) {
                        list.add(qh6Var);
                    }
                }
            }
        }
    }

    @Override // android.view.Menu
    public final boolean isShortcutKey(int i2, KeyEvent keyEvent) {
        return h(i2, keyEvent) != null;
    }

    public final void j() {
        ArrayList arrayListM = m();
        if (this.k) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
            boolean zF = false;
            for (WeakReference weakReference : copyOnWriteArrayList) {
                ci6 ci6Var = (ci6) weakReference.get();
                if (ci6Var == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    zF |= ci6Var.f();
                }
            }
            ArrayList arrayList = this.f2938i;
            ArrayList arrayList2 = this.j;
            if (zF) {
                arrayList.clear();
                arrayList2.clear();
                int size = arrayListM.size();
                for (int i2 = 0; i2 < size; i2++) {
                    qh6 qh6Var = (qh6) arrayListM.get(i2);
                    if ((qh6Var.x & 32) == 32) {
                        arrayList.add(qh6Var);
                    } else {
                        arrayList2.add(qh6Var);
                    }
                }
            } else {
                arrayList.clear();
                arrayList2.clear();
                arrayList2.addAll(m());
            }
            this.k = false;
        }
    }

    public String k() {
        return "android:menu:actionviewstates";
    }

    public final ArrayList m() {
        boolean z = this.f2937h;
        ArrayList arrayList = this.g;
        if (!z) {
            return arrayList;
        }
        arrayList.clear();
        ArrayList arrayList2 = this.f;
        int size = arrayList2.size();
        for (int i2 = 0; i2 < size; i2++) {
            qh6 qh6Var = (qh6) arrayList2.get(i2);
            if (qh6Var.isVisible()) {
                arrayList.add(qh6Var);
            }
        }
        this.f2937h = false;
        this.k = true;
        return arrayList;
    }

    public boolean n() {
        return this.w;
    }

    public boolean o() {
        return this.c;
    }

    public boolean p() {
        return this.d;
    }

    @Override // android.view.Menu
    public final boolean performIdentifierAction(int i2, int i3) {
        return r(findItem(i2), null, i3);
    }

    @Override // android.view.Menu
    public final boolean performShortcut(int i2, KeyEvent keyEvent, int i3) {
        qh6 qh6VarH = h(i2, keyEvent);
        boolean zR = qh6VarH != null ? r(qh6VarH, null, i3) : false;
        if ((i3 & 2) != 0) {
            d(true);
        }
        return zR;
    }

    public void q(boolean z) {
        if (this.p) {
            this.q = true;
            if (z) {
                this.r = true;
                return;
            }
            return;
        }
        if (z) {
            this.f2937h = true;
            this.k = true;
        }
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        B();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            ci6 ci6Var = (ci6) weakReference.get();
            if (ci6Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                ci6Var.e(z);
            }
        }
        A();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:35:0x005d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:45:0x007a  */
    /* JADX WARN: Code duplicated, block: B:47:0x007e  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:53:0x0099  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:62:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:75:0x00cb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00cd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x00b3 A[SYNTHETIC] */
    public final boolean r(MenuItem menuItem, ci6 ci6Var, int i2) {
        y5 y5Var;
        boolean zExpandActionView;
        y5 y5Var2;
        boolean z;
        k0a k0aVar;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList;
        ci6 ci6Var2;
        qh6 qh6Var = (qh6) menuItem;
        boolean zI = false;
        if (qh6Var == null || !qh6Var.isEnabled()) {
            return false;
        }
        hh6 hh6Var = qh6Var.n;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = qh6Var.p;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(qh6Var)) && !hh6Var.f(hh6Var, qh6Var)) {
            Intent intent = qh6Var.g;
            if (intent != null) {
                try {
                    hh6Var.a.startActivity(intent);
                } catch (ActivityNotFoundException e) {
                    Log.e("MenuItemImpl", "Can't find activity to handle intent; ignoring", e);
                    y5Var = qh6Var.A;
                    if (y5Var == null) {
                    }
                    zExpandActionView = false;
                    y5Var2 = qh6Var.A;
                    if (y5Var2 == null) {
                        z = false;
                    } else {
                        z = false;
                    }
                    if (qh6Var.e()) {
                        zExpandActionView |= qh6Var.expandActionView();
                        if (zExpandActionView) {
                            d(true);
                        }
                    } else if (qh6Var.hasSubMenu()) {
                        if ((i2 & 4) == 0) {
                            d(false);
                        }
                        if (!qh6Var.hasSubMenu()) {
                            k0a k0aVar2 = new k0a(this.a, this, qh6Var);
                            qh6Var.o = k0aVar2;
                            k0aVar2.setHeaderTitle(qh6Var.e);
                        }
                        k0aVar = qh6Var.o;
                        if (z) {
                            ((sh6) y5Var2).d.onPrepareSubMenu(k0aVar);
                        }
                        copyOnWriteArrayList = this.u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            if (ci6Var != null) {
                            }
                            for (WeakReference weakReference : copyOnWriteArrayList) {
                                ci6Var2 = (ci6) weakReference.get();
                                if (ci6Var2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zI) {
                                    zI = ci6Var2.i(k0aVar);
                                }
                            }
                        }
                        zExpandActionView |= zI;
                        if (!zExpandActionView) {
                            d(true);
                        }
                    } else {
                        if ((i2 & 4) == 0) {
                            d(false);
                        }
                        if (!qh6Var.hasSubMenu()) {
                            k0a k0aVar3 = new k0a(this.a, this, qh6Var);
                            qh6Var.o = k0aVar3;
                            k0aVar3.setHeaderTitle(qh6Var.e);
                        }
                        k0aVar = qh6Var.o;
                        if (z) {
                            ((sh6) y5Var2).d.onPrepareSubMenu(k0aVar);
                        }
                        copyOnWriteArrayList = this.u;
                        if (!copyOnWriteArrayList.isEmpty()) {
                            zI = ci6Var != null ? ci6Var.i(k0aVar) : false;
                            while (r8.hasNext()) {
                                ci6Var2 = (ci6) weakReference.get();
                                if (ci6Var2 == null) {
                                    copyOnWriteArrayList.remove(weakReference);
                                } else if (!zI) {
                                    zI = ci6Var2.i(k0aVar);
                                }
                            }
                        }
                        zExpandActionView |= zI;
                        if (!zExpandActionView) {
                            d(true);
                        }
                    }
                    return zExpandActionView;
                }
                zExpandActionView = true;
            } else {
                y5Var = qh6Var.A;
                if (y5Var == null && ((sh6) y5Var).d.onPerformDefaultAction()) {
                    zExpandActionView = true;
                } else {
                    zExpandActionView = false;
                }
            }
        } else {
            zExpandActionView = true;
        }
        y5Var2 = qh6Var.A;
        if (y5Var2 == null && ((sh6) y5Var2).d.hasSubMenu()) {
            z = true;
        } else {
            z = false;
        }
        if (qh6Var.e()) {
            zExpandActionView |= qh6Var.expandActionView();
            if (zExpandActionView) {
                d(true);
            }
        } else if (qh6Var.hasSubMenu() || z) {
            if ((i2 & 4) == 0) {
                d(false);
            }
            if (!qh6Var.hasSubMenu()) {
                k0a k0aVar4 = new k0a(this.a, this, qh6Var);
                qh6Var.o = k0aVar4;
                k0aVar4.setHeaderTitle(qh6Var.e);
            }
            k0aVar = qh6Var.o;
            if (z) {
                ((sh6) y5Var2).d.onPrepareSubMenu(k0aVar);
            }
            copyOnWriteArrayList = this.u;
            if (!copyOnWriteArrayList.isEmpty()) {
                if (ci6Var != null) {
                }
                while (r8.hasNext()) {
                    ci6Var2 = (ci6) weakReference.get();
                    if (ci6Var2 == null) {
                        copyOnWriteArrayList.remove(weakReference);
                    } else if (!zI) {
                        zI = ci6Var2.i(k0aVar);
                    }
                }
            }
            zExpandActionView |= zI;
            if (!zExpandActionView) {
                d(true);
            }
        } else if ((i2 & 1) == 0) {
            d(true);
        }
        return zExpandActionView;
    }

    @Override // android.view.Menu
    public final void removeGroup(int i2) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                i4 = -1;
                break;
            } else if (((qh6) arrayList.get(i4)).b == i2) {
                break;
            } else {
                i4++;
            }
        }
        if (i4 >= 0) {
            int size2 = arrayList.size() - i4;
            while (true) {
                int i5 = i3 + 1;
                if (i3 >= size2 || ((qh6) arrayList.get(i4)).b != i2) {
                    break;
                }
                if (i4 >= 0 && i4 < arrayList.size()) {
                    arrayList.remove(i4);
                }
                i3 = i5;
            }
            q(true);
        }
    }

    @Override // android.view.Menu
    public final void removeItem(int i2) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (((qh6) arrayList.get(i3)).a == i2) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 < 0 || i3 >= arrayList.size()) {
            return;
        }
        arrayList.remove(i3);
        q(true);
    }

    public final void s(ci6 ci6Var) {
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        for (WeakReference weakReference : copyOnWriteArrayList) {
            ci6 ci6Var2 = (ci6) weakReference.get();
            if (ci6Var2 == null || ci6Var2 == ci6Var) {
                copyOnWriteArrayList.remove(weakReference);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupCheckable(int i2, boolean z, boolean z2) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            qh6 qh6Var = (qh6) arrayList.get(i3);
            if (qh6Var.b == i2) {
                qh6Var.f(z2);
                qh6Var.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.w = z;
    }

    @Override // android.view.Menu
    public final void setGroupEnabled(int i2, boolean z) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            qh6 qh6Var = (qh6) arrayList.get(i3);
            if (qh6Var.b == i2) {
                qh6Var.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public final void setGroupVisible(int i2, boolean z) {
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            qh6 qh6Var = (qh6) arrayList.get(i3);
            if (qh6Var.b == i2) {
                int i4 = qh6Var.x;
                int i5 = (i4 & (-9)) | (z ? 0 : 8);
                qh6Var.x = i5;
                if (i4 != i5) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            q(true);
        }
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.c = z;
        q(false);
    }

    @Override // android.view.Menu
    public final int size() {
        return this.f.size();
    }

    public final void t(Bundle bundle) {
        MenuItem menuItemFindItem;
        if (bundle == null) {
            return;
        }
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(k());
        int size = this.f.size();
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = getItem(i2);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                actionView.restoreHierarchyState(sparseParcelableArray);
            }
            if (item.hasSubMenu()) {
                ((k0a) item.getSubMenu()).t(bundle);
            }
        }
        int i3 = bundle.getInt("android:menu:expandedactionview");
        if (i3 <= 0 || (menuItemFindItem = findItem(i3)) == null) {
            return;
        }
        menuItemFindItem.expandActionView();
    }

    public final void u(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:presenters");
        if (sparseParcelableArray != null) {
            CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
            if (copyOnWriteArrayList.isEmpty()) {
                return;
            }
            for (WeakReference weakReference : copyOnWriteArrayList) {
                ci6 ci6Var = (ci6) weakReference.get();
                if (ci6Var == null) {
                    copyOnWriteArrayList.remove(weakReference);
                } else {
                    int id = ci6Var.getId();
                    if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                        ci6Var.k(parcelable);
                    }
                }
            }
        }
    }

    public final void v(Bundle bundle) {
        int size = this.f.size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = getItem(i2);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt("android:menu:expandedactionview", item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((k0a) item.getSubMenu()).v(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(k(), sparseArray);
        }
    }

    public final void w(Bundle bundle) {
        Parcelable parcelableD;
        CopyOnWriteArrayList<WeakReference> copyOnWriteArrayList = this.u;
        if (copyOnWriteArrayList.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        for (WeakReference weakReference : copyOnWriteArrayList) {
            ci6 ci6Var = (ci6) weakReference.get();
            if (ci6Var == null) {
                copyOnWriteArrayList.remove(weakReference);
            } else {
                int id = ci6Var.getId();
                if (id > 0 && (parcelableD = ci6Var.d()) != null) {
                    sparseArray.put(id, parcelableD);
                }
            }
        }
        bundle.putSparseParcelableArray("android:menu:presenters", sparseArray);
    }

    public void x(fh6 fh6Var) {
        this.e = fh6Var;
    }

    public final void y(int i2, CharSequence charSequence, int i3, Drawable drawable, View view) {
        if (view != null) {
            this.o = view;
            this.m = null;
            this.n = null;
        } else {
            if (i2 > 0) {
                this.m = this.b.getText(i2);
            } else if (charSequence != null) {
                this.m = charSequence;
            }
            if (i3 > 0) {
                this.n = pq1.getDrawable(this.a, i3);
            } else if (drawable != null) {
                this.n = drawable;
            }
            this.o = null;
        }
        q(false);
    }

    public final void z(boolean z) {
        this.x = z;
    }

    @Override // android.view.Menu
    public final MenuItem add(CharSequence charSequence) {
        return a(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i2, int i3, int i4, CharSequence charSequence) {
        return a(i2, i3, i4, charSequence);
    }

    @Override // android.view.Menu
    public final MenuItem add(int i2, int i3, int i4, int i5) {
        return a(i2, i3, i4, this.b.getString(i5));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i2) {
        return addSubMenu(0, 0, 0, this.b.getString(i2));
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public hh6 l() {
        return this;
    }

    @Override // android.view.Menu
    public final SubMenu addSubMenu(int i2, int i3, int i4, int i5) {
        return addSubMenu(i2, i3, i4, this.b.getString(i5));
    }
}
