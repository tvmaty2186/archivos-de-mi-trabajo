package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;
import defpackage.eh6;
import defpackage.hh6;
import defpackage.i23;
import defpackage.oh6;
import defpackage.oz6;
import defpackage.qh6;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class d extends ListPopupWindow implements oh6 {
    public static final Method D;
    public oz6 C;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                D = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // defpackage.oh6
    public final void d(hh6 hh6Var, MenuItem menuItem) {
        oz6 oz6Var = this.C;
        if (oz6Var != null) {
            oz6Var.d(hh6Var, menuItem);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView, i23] */
    @Override // androidx.appcompat.widget.ListPopupWindow
    public final i23 n(final Context context, final boolean z) {
        ?? r0 = new i23(context, z) { // from class: androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView
            public final int m;
            public final int n;
            public oh6 o;
            public qh6 p;

            {
                super(context, z);
                if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
                    this.m = 21;
                    this.n = 22;
                } else {
                    this.m = 22;
                    this.n = 21;
                }
            }

            @Override // defpackage.i23, android.view.View
            public final boolean onHoverEvent(MotionEvent motionEvent) {
                eh6 eh6Var;
                int headersCount;
                int iPointToPosition;
                int i2;
                if (this.o != null) {
                    ListAdapter adapter = getAdapter();
                    if (adapter instanceof HeaderViewListAdapter) {
                        HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                        headersCount = headerViewListAdapter.getHeadersCount();
                        eh6Var = (eh6) headerViewListAdapter.getWrappedAdapter();
                    } else {
                        eh6Var = (eh6) adapter;
                        headersCount = 0;
                    }
                    qh6 qh6VarB = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i2 = iPointToPosition - headersCount) < 0 || i2 >= eh6Var.getCount()) ? null : eh6Var.b(i2);
                    qh6 qh6Var = this.p;
                    if (qh6Var != qh6VarB) {
                        hh6 hh6Var = eh6Var.a;
                        if (qh6Var != null) {
                            this.o.d(hh6Var, qh6Var);
                        }
                        this.p = qh6VarB;
                        if (qh6VarB != null) {
                            this.o.s(hh6Var, qh6VarB);
                        }
                    }
                }
                return super.onHoverEvent(motionEvent);
            }

            @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
            public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
                ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
                if (listMenuItemView != null && i2 == this.m) {
                    if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                        performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                    }
                    return true;
                }
                if (listMenuItemView == null || i2 != this.n) {
                    return super.onKeyDown(i2, keyEvent);
                }
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                (adapter instanceof HeaderViewListAdapter ? (eh6) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (eh6) adapter).a.d(false);
                return true;
            }

            public void setHoverListener(oh6 oh6Var) {
                this.o = oh6Var;
            }

            @Override // defpackage.i23, android.widget.AbsListView
            public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
                super.setSelector(drawable);
            }
        };
        r0.setHoverListener(this);
        return r0;
    }

    @Override // defpackage.oh6
    public final void s(hh6 hh6Var, qh6 qh6Var) {
        oz6 oz6Var = this.C;
        if (oz6Var != null) {
            oz6Var.s(hh6Var, qh6Var);
        }
    }
}
