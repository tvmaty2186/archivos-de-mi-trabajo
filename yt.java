package defpackage;

import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class yt implements Window.Callback {
    public final Window.Callback a;
    public fo4 b;
    public boolean c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ du f;

    public yt(du duVar, Window.Callback callback) {
        this.f = duVar;
        if (callback != null) {
            this.a = callback;
        } else {
            zg0.p("Window callback may not be null");
            throw null;
        }
    }

    public final void a(Window.Callback callback) {
        try {
            this.c = true;
            callback.onContentChanged();
        } finally {
            this.c = false;
        }
    }

    public final boolean b(int i2, Menu menu) {
        return this.a.onMenuOpened(i2, menu);
    }

    public final void c(int i2, Menu menu) {
        this.a.onPanelClosed(i2, menu);
    }

    public final void d(List list, Menu menu, int i2) {
        fsb.a(this.a, list, menu, i2);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.a.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.d;
        Window.Callback callback = this.a;
        if (z) {
            return callback.dispatchKeyEvent(keyEvent);
        }
        return this.f.u(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (!this.a.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            du duVar = this.f;
            duVar.B();
            f5 f5Var = duVar.o;
            if (f5Var == null || !f5Var.i(keyCode, keyEvent)) {
                cu cuVar = duVar.M;
                if (cuVar == null || !duVar.G(cuVar, keyEvent.getKeyCode(), keyEvent)) {
                    if (duVar.M == null) {
                        cu cuVarA = duVar.A(0);
                        duVar.H(cuVarA, keyEvent);
                        boolean zG = duVar.G(cuVarA, keyEvent.getKeyCode(), keyEvent);
                        cuVarA.k = false;
                        if (zG) {
                        }
                    }
                    return false;
                }
                cu cuVar2 = duVar.M;
                if (cuVar2 != null) {
                    cuVar2.l = true;
                    return true;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.a.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.a.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.a.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.a.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.a.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.a.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.c) {
            this.a.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i2, Menu menu) {
        if (i2 != 0 || (menu instanceof hh6)) {
            return this.a.onCreatePanelMenu(i2, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i2) {
        View viewZ;
        fo4 fo4Var = this.b;
        return (fo4Var == null || (viewZ = fo4Var.z(i2)) == null) ? this.a.onCreatePanelView(i2) : viewZ;
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.a.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i2, MenuItem menuItem) {
        return this.a.onMenuItemSelected(i2, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i2, Menu menu) {
        b(i2, menu);
        if (i2 == 108) {
            du duVar = this.f;
            duVar.B();
            f5 f5Var = duVar.o;
            if (f5Var != null) {
                f5Var.c(true);
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i2, Menu menu) {
        if (this.e) {
            this.a.onPanelClosed(i2, menu);
            return;
        }
        c(i2, menu);
        du duVar = this.f;
        if (i2 == 108) {
            duVar.B();
            f5 f5Var = duVar.o;
            if (f5Var != null) {
                f5Var.c(false);
                return;
            }
            return;
        }
        if (i2 == 0) {
            cu cuVarA = duVar.A(i2);
            if (cuVarA.m) {
                duVar.s(cuVarA, false);
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        gsb.a(this.a, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i2, View view, Menu menu) {
        hh6 hh6Var = menu instanceof hh6 ? (hh6) menu : null;
        if (i2 == 0 && hh6Var == null) {
            return false;
        }
        if (hh6Var != null) {
            hh6Var.z(true);
        }
        fo4 fo4Var = this.b;
        if (fo4Var != null) {
            fo4Var.A(i2);
        }
        boolean zOnPreparePanel = this.a.onPreparePanel(i2, view, menu);
        if (hh6Var != null) {
            hh6Var.z(false);
        }
        return zOnPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i2) {
        hh6 hh6Var = this.f.A(0).f2572h;
        if (hh6Var != null) {
            d(list, hh6Var, i2);
        } else {
            d(list, menu, i2);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return esb.a(this.a, searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.a.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.a.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i2) {
        if (i2 != 0) {
            return esb.b(this.a, callback, i2);
        }
        du duVar = this.f;
        ve9 ve9Var = new ve9(duVar.k, callback);
        x5 x5VarM = duVar.m(ve9Var);
        if (x5VarM != null) {
            return ve9Var.B(x5VarM);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.a.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
