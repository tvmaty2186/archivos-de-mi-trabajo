package defpackage;

import android.hardware.display.DisplayManager;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class l4b implements DisplayManager.DisplayListener, m4b {
    public final /* synthetic */ int a = 1;
    public final DisplayManager b;
    public Object c;

    public l4b(p4b p4bVar, DisplayManager displayManager) {
        this.c = p4bVar;
        this.b = displayManager;
    }

    @Override // defpackage.m4b
    public void h(eya eyaVar) {
        this.c = eyaVar;
        Handler handlerJ = iya.j(null);
        DisplayManager displayManager = this.b;
        displayManager.registerDisplayListener(this, handlerJ);
        eyaVar.c(displayManager.getDisplay(0));
    }

    @Override // defpackage.m4b
    public void l() {
        this.b.unregisterDisplayListener(this);
        this.c = null;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i2) {
        int i3 = this.a;
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i2) {
        int i3 = this.a;
        DisplayManager displayManager = this.b;
        switch (i3) {
            case 0:
                if (i2 == 0) {
                    p4b.a((p4b) this.c, displayManager.getDisplay(0));
                }
                break;
            default:
                eya eyaVar = (eya) this.c;
                if (eyaVar != null && i2 == 0) {
                    eyaVar.c(displayManager.getDisplay(0));
                    break;
                }
                break;
        }
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i2) {
        int i3 = this.a;
    }

    public l4b(DisplayManager displayManager) {
        this.b = displayManager;
    }

    private final void a(int i2) {
    }

    private final void b(int i2) {
    }

    private final void c(int i2) {
    }

    private final void d(int i2) {
    }
}
