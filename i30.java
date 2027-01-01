package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.webkit.WebView;
import com.applovin.impl.adview.a;
import com.applovin.impl.q4;
import com.applovin.impl.t8;
import com.crazymaple.apm.crash.b;
import com.facebook.react.modules.core.JavaTimerManager;
import com.facebook.react.modules.core.ReactChoreographer$CallbackType;
import com.facebook.react.modules.statusbar.StatusBarModule;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import io.bidmachine.iab.mraid.MraidView;
import kotlin.Result;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class i30 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ i30(Object obj, boolean z, int i2) {
        this.a = i2;
        this.c = obj;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window;
        Window window2;
        Window window3;
        Object objM806constructorimpl;
        switch (this.a) {
            case 0:
                k30 k30Var = (k30) this.c;
                boolean z = this.b;
                mf3 mf3Var = k30Var.b;
                int i2 = iya.a;
                sf3 sf3Var = mf3Var.a;
                if (sf3Var.c0 == z) {
                    return;
                }
                sf3Var.c0 = z;
                sf3Var.l.d(23, new wj0(z, 5));
                return;
            case 1:
                j30 j30Var = (j30) this.c;
                boolean z2 = this.b;
                lf3 lf3Var = j30Var.b;
                int i3 = jya.a;
                rf3 rf3Var = lf3Var.a;
                if (rf3Var.a0 == z2) {
                    return;
                }
                rf3Var.a0 = z2;
                rf3Var.m.e(23, new wj0(z2, 4));
                return;
            case 2:
                BaseBottomDialog baseBottomDialog = (BaseBottomDialog) this.c;
                boolean z3 = this.b;
                try {
                    w7b w7bVar = baseBottomDialog.c;
                    View view = w7bVar != null ? w7bVar.d : null;
                    if (view != null) {
                        if (z3) {
                            Dialog dialog = baseBottomDialog.getDialog();
                            if (dialog != null && (window3 = dialog.getWindow()) != null) {
                                u8b.j(window3, true);
                            }
                            view.setPadding(0, 0, 0, 0);
                            return;
                        }
                        Dialog dialog2 = baseBottomDialog.getDialog();
                        if (dialog2 != null && (window2 = dialog2.getWindow()) != null) {
                            abc.H(window2, false);
                        }
                        Dialog dialog3 = baseBottomDialog.getDialog();
                        if (dialog3 == null || (window = dialog3.getWindow()) == null) {
                            return;
                        }
                        u8b.x(window);
                        return;
                    }
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            case 3:
                ot1 ot1Var = (ot1) this.c;
                boolean z4 = this.b;
                synchronized (ot1Var.f) {
                    try {
                        if (z4 ? ot1Var.g : ot1Var.f3844h) {
                            return;
                        }
                        try {
                            px8 px8Var = Result.Companion;
                            ot1Var.b();
                            if (z4 ? ot1Var.g : ot1Var.f3844h) {
                                return;
                            }
                            b bVar = ot1Var.a;
                            b bVar2 = bVar instanceof b ? bVar : null;
                            if (bVar2 != null) {
                                if (z4) {
                                    bVar2.f();
                                } else {
                                    bVar2.e();
                                }
                            }
                            ot1Var.d();
                            objM806constructorimpl = Result.m806constructorimpl(Unit.a);
                            break;
                        } catch (Throwable th) {
                            px8 px8Var2 = Result.Companion;
                            objM806constructorimpl = Result.m806constructorimpl(new Result.Failure(th));
                        }
                        Result.m809exceptionOrNullimpl(objM806constructorimpl);
                        Unit unit = Unit.a;
                        return;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            case 4:
                JavaTimerManager javaTimerManager = (JavaTimerManager) this.c;
                boolean z5 = this.b;
                synchronized (javaTimerManager.f) {
                    boolean z6 = javaTimerManager.n;
                    try {
                        if (z5) {
                            if (!z6) {
                                javaTimerManager.c.b(ReactChoreographer$CallbackType.IDLE_EVENT, javaTimerManager.k);
                                javaTimerManager.n = true;
                            }
                        } else if (z6) {
                            javaTimerManager.c.d(ReactChoreographer$CallbackType.IDLE_EVENT, javaTimerManager.k);
                            javaTimerManager.n = false;
                        }
                        Unit unit2 = Unit.a;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
            case 5:
                ap6 ap6Var = (ap6) this.c;
                boolean z7 = this.b;
                try {
                    MraidView mraidView = ap6Var.b;
                    if (mraidView != null) {
                        mraidView.f3162i.k(z7);
                        return;
                    }
                    return;
                } catch (Throwable th4) {
                    az5.i(th4);
                    return;
                }
            case 6:
                StatusBarModule.setHidden$lambda$1((Activity) this.c, this.b);
                return;
            case 7:
                ((a) this.c).b(this.b);
                return;
            case 8:
                ((com.mbridge.msdk.system.a) this.c).lambda$init$2(this.b);
                return;
            case 9:
                ((q4) this.c).a(this.b);
                return;
            default:
                t8.a((WebView) this.c, this.b);
                return;
        }
    }
}
