package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.d;
import com.newleaf.app.android.victor.R;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class v01 extends wh6 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public final Context b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Handler f;
    public View n;
    public View o;
    public int p;
    public boolean q;
    public boolean r;
    public int s;
    public int t;
    public boolean v;
    public bi6 w;
    public ViewTreeObserver x;
    public PopupWindow.OnDismissListener y;
    public boolean z;
    public final ArrayList g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f4329h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z6 f4330i = new z6(this, 5);
    public final zk j = new zk(this, 2);
    public final oz6 k = new oz6(this, 13);
    public int l = 0;
    public int m = 0;
    public boolean u = false;

    public v01(Context context, View view, int i2, boolean z) {
        this.b = context;
        this.n = view;
        this.d = i2;
        this.e = z;
        this.p = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // defpackage.nk9
    public final boolean a() {
        ArrayList arrayList = this.f4329h;
        return arrayList.size() > 0 && ((u01) arrayList.get(0)).a.z.isShowing();
    }

    @Override // defpackage.ci6
    public final void b(hh6 hh6Var, boolean z) {
        ArrayList arrayList = this.f4329h;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (hh6Var == ((u01) arrayList.get(i2)).b) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            return;
        }
        int i3 = i2 + 1;
        if (i3 < arrayList.size()) {
            ((u01) arrayList.get(i3)).b.d(false);
        }
        u01 u01Var = (u01) arrayList.remove(i2);
        hh6 hh6Var2 = u01Var.b;
        d dVar = u01Var.a;
        PopupWindow popupWindow = dVar.z;
        hh6Var2.s(this);
        if (this.z) {
            zh6.b(popupWindow, null);
            popupWindow.setAnimationStyle(0);
        }
        dVar.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.p = ((u01) arrayList.get(size2 - 1)).c;
        } else {
            this.p = this.n.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((u01) arrayList.get(0)).b.d(false);
                return;
            }
            return;
        }
        dismiss();
        bi6 bi6Var = this.w;
        if (bi6Var != null) {
            bi6Var.b(hh6Var, true);
        }
        ViewTreeObserver viewTreeObserver = this.x;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.x.removeGlobalOnLayoutListener(this.f4330i);
            }
            this.x = null;
        }
        this.o.removeOnAttachStateChangeListener(this.j);
        this.y.onDismiss();
    }

    @Override // defpackage.ci6
    public final void c(bi6 bi6Var) {
        this.w = bi6Var;
    }

    @Override // defpackage.ci6
    public final Parcelable d() {
        return null;
    }

    @Override // defpackage.nk9
    public final void dismiss() {
        ArrayList arrayList = this.f4329h;
        int size = arrayList.size();
        if (size > 0) {
            u01[] u01VarArr = (u01[]) arrayList.toArray(new u01[size]);
            for (int i2 = size - 1; i2 >= 0; i2--) {
                u01 u01Var = u01VarArr[i2];
                if (u01Var.a.z.isShowing()) {
                    u01Var.a.dismiss();
                }
            }
        }
    }

    @Override // defpackage.ci6
    public final void e(boolean z) {
        ArrayList arrayList = this.f4329h;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            ListAdapter adapter = ((u01) obj).a.c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((eh6) adapter).notifyDataSetChanged();
        }
    }

    @Override // defpackage.ci6
    public final boolean f() {
        return false;
    }

    @Override // defpackage.nk9
    public final i23 h() {
        ArrayList arrayList = this.f4329h;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((u01) yz0.e(1, arrayList)).a.c;
    }

    @Override // defpackage.ci6
    public final boolean i(k0a k0aVar) {
        ArrayList arrayList = this.f4329h;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            u01 u01Var = (u01) obj;
            if (k0aVar == u01Var.b) {
                u01Var.a.c.requestFocus();
                return true;
            }
        }
        if (!k0aVar.hasVisibleItems()) {
            return false;
        }
        m(k0aVar);
        bi6 bi6Var = this.w;
        if (bi6Var != null) {
            bi6Var.I(k0aVar);
        }
        return true;
    }

    @Override // defpackage.wh6
    public final void m(hh6 hh6Var) {
        hh6Var.c(this, this.b);
        if (a()) {
            v(hh6Var);
        } else {
            this.g.add(hh6Var);
        }
    }

    @Override // defpackage.wh6
    public final void o(View view) {
        if (this.n != view) {
            this.n = view;
            this.m = Gravity.getAbsoluteGravity(this.l, view.getLayoutDirection());
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        u01 u01Var;
        ArrayList arrayList = this.f4329h;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                u01Var = null;
                break;
            }
            u01Var = (u01) arrayList.get(i2);
            if (!u01Var.a.z.isShowing()) {
                break;
            } else {
                i2++;
            }
        }
        if (u01Var != null) {
            u01Var.b.d(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i2 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.wh6
    public final void p(boolean z) {
        this.u = z;
    }

    @Override // defpackage.wh6
    public final void q(int i2) {
        if (this.l != i2) {
            this.l = i2;
            this.m = Gravity.getAbsoluteGravity(i2, this.n.getLayoutDirection());
        }
    }

    @Override // defpackage.wh6
    public final void r(int i2) {
        this.q = true;
        this.s = i2;
    }

    @Override // defpackage.wh6
    public final void s(PopupWindow.OnDismissListener onDismissListener) {
        this.y = onDismissListener;
    }

    @Override // defpackage.nk9
    public final void show() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.g;
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            v((hh6) obj);
        }
        arrayList.clear();
        View view = this.n;
        this.o = view;
        if (view != null) {
            boolean z = this.x == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.x = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f4330i);
            }
            this.o.addOnAttachStateChangeListener(this.j);
        }
    }

    @Override // defpackage.wh6
    public final void t(boolean z) {
        this.v = z;
    }

    @Override // defpackage.wh6
    public final void u(int i2) {
        this.r = true;
        this.t = i2;
    }

    /* JADX WARN: Code duplicated, block: B:69:0x0163  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void v(hh6 hh6Var) {
        boolean z;
        char c;
        View childAt;
        u01 u01Var;
        int i2;
        int i3;
        int i4;
        int width;
        MenuItem item;
        eh6 eh6Var;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.b;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        eh6 eh6Var2 = new eh6(hh6Var, layoutInflaterFrom, this.e, R.layout.abc_cascading_menu_item_layout);
        if (!a() && this.u) {
            eh6Var2.c = true;
        } else if (a()) {
            int size = hh6Var.f.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size) {
                    z = false;
                    break;
                }
                MenuItem item2 = hh6Var.getItem(i5);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z = true;
                    break;
                }
                i5++;
            }
            eh6Var2.c = z;
        }
        int iN = wh6.n(eh6Var2, context, this.c);
        d dVar = new d(context, null, this.d, 0);
        dVar.C = this.k;
        dVar.p = this;
        PopupWindow popupWindow = dVar.z;
        popupWindow.setOnDismissListener(this);
        dVar.o = this.n;
        dVar.l = this.m;
        dVar.y = true;
        popupWindow.setFocusable(true);
        popupWindow.setInputMethodMode(2);
        dVar.l(eh6Var2);
        dVar.o(iN);
        dVar.l = this.m;
        ArrayList arrayList = this.f4329h;
        if (arrayList.size() > 0) {
            u01Var = (u01) yz0.e(1, arrayList);
            hh6 hh6Var2 = u01Var.b;
            int size2 = hh6Var2.f.size();
            int i6 = 0;
            while (true) {
                if (i6 >= size2) {
                    item = null;
                    break;
                }
                item = hh6Var2.getItem(i6);
                if (item.hasSubMenu() && hh6Var == item.getSubMenu()) {
                    break;
                } else {
                    i6++;
                }
            }
            if (item == null) {
                c = 0;
                childAt = null;
            } else {
                i23 i23Var = u01Var.a.c;
                ListAdapter adapter = i23Var.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    eh6Var = (eh6) headerViewListAdapter.getWrappedAdapter();
                } else {
                    eh6Var = (eh6) adapter;
                    headersCount = 0;
                }
                int count = eh6Var.getCount();
                int i7 = 0;
                c = 0;
                while (true) {
                    if (i7 >= count) {
                        i7 = -1;
                        break;
                    } else if (item == eh6Var.getItem(i7)) {
                        break;
                    } else {
                        i7++;
                    }
                }
                childAt = (i7 != -1 && (firstVisiblePosition = (i7 + headersCount) - i23Var.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < i23Var.getChildCount()) ? i23Var.getChildAt(firstVisiblePosition) : null;
            }
        } else {
            c = 0;
            childAt = null;
            u01Var = null;
        }
        if (childAt != null) {
            if (Build.VERSION.SDK_INT <= 28) {
                Method method = d.D;
                if (method != null) {
                    try {
                        Object[] objArr = new Object[1];
                        objArr[c] = Boolean.FALSE;
                        method.invoke(popupWindow, objArr);
                    } catch (Exception unused) {
                        Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                    }
                }
            } else {
                ai6.a(popupWindow, c);
            }
            zh6.a(popupWindow, null);
            i23 i23Var2 = ((u01) arrayList.get(arrayList.size() - 1)).a.c;
            int[] iArr = new int[2];
            i23Var2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.o.getWindowVisibleDisplayFrame(rect);
            if (this.p == 1) {
                if (i23Var2.getWidth() + iArr[0] + iN > rect.right) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
            } else if (iArr[0] - iN < 0) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            boolean z2 = i2 == 1;
            this.p = i2;
            if (Build.VERSION.SDK_INT >= 26) {
                dVar.o = childAt;
                i3 = 0;
                i4 = 0;
            } else {
                int[] iArr2 = new int[2];
                this.n.getLocationOnScreen(iArr2);
                int[] iArr3 = new int[2];
                childAt.getLocationOnScreen(iArr3);
                if ((this.m & 7) == 5) {
                    iArr2[0] = this.n.getWidth() + iArr2[0];
                    iArr3[0] = childAt.getWidth() + iArr3[0];
                }
                int i8 = iArr3[0] - iArr2[0];
                i3 = iArr3[1] - iArr2[1];
                i4 = i8;
            }
            if ((this.m & 5) != 5) {
                width = z2 ? i4 + childAt.getWidth() : i4 - iN;
            } else if (z2) {
                width = i4 + iN;
            } else {
                iN = childAt.getWidth();
            }
            dVar.f = width;
            dVar.k = true;
            dVar.j = true;
            dVar.b(i3);
        } else {
            if (this.q) {
                dVar.f = this.s;
            }
            if (this.r) {
                dVar.b(this.t);
            }
            Rect rect2 = this.a;
            dVar.x = rect2 != null ? new Rect(rect2) : null;
        }
        arrayList.add(new u01(dVar, hh6Var, this.p));
        dVar.show();
        i23 i23Var3 = dVar.c;
        i23Var3.setOnKeyListener(this);
        if (u01Var == null && this.v && hh6Var.m != null) {
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) i23Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(hh6Var.m);
            i23Var3.addHeaderView(frameLayout, null, false);
            dVar.show();
        }
    }

    @Override // defpackage.ci6
    public final void k(Parcelable parcelable) {
    }
}
