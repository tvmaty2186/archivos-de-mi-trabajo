package defpackage;

import android.os.Build;
import android.view.View;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zy4 extends z41 implements Runnable, ud7, View.OnAttachStateChangeListener {
    public final ptb c;
    public boolean d;
    public ktb e;

    public zy4(ptb ptbVar) {
        super(!ptbVar.s ? 1 : 0);
        this.c = ptbVar;
    }

    @Override // defpackage.z41
    public final void a(xsb xsbVar) {
        this.d = false;
        ktb ktbVar = this.e;
        wsb wsbVar = xsbVar.a;
        if (wsbVar.a() != 0 && ktbVar != null) {
            this.c.a(ktbVar, wsbVar.c());
        }
        this.e = null;
    }

    @Override // defpackage.z41
    public final void c(xsb xsbVar) {
        this.d = true;
    }

    @Override // defpackage.z41
    public final ktb d(ktb ktbVar, List list) {
        ktbVar.getClass();
        list.getClass();
        ptb ptbVar = this.c;
        ptbVar.a(ktbVar, 0);
        if (!ptbVar.s) {
            return ktbVar;
        }
        ktb ktbVar2 = ktb.b;
        ktbVar2.getClass();
        return ktbVar2;
    }

    @Override // defpackage.z41
    public final ee6 e(xsb xsbVar, ee6 ee6Var) {
        this.d = false;
        return ee6Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        view.getClass();
        view.requestApplyInsets();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        view.getClass();
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.d) {
            this.d = false;
            ktb ktbVar = this.e;
            if (ktbVar != null) {
                this.c.a(ktbVar, 0);
                this.e = null;
            }
        }
    }

    @Override // defpackage.ud7
    public final ktb w(View view, ktb ktbVar) {
        view.getClass();
        if (this.d) {
            this.e = ktbVar;
            if (Build.VERSION.SDK_INT == 30) {
                view.post(this);
                return ktbVar;
            }
        } else {
            ptb ptbVar = this.c;
            ptbVar.a(ktbVar, 0);
            if (ptbVar.s) {
                ktb ktbVar2 = ktb.b;
                ktbVar2.getClass();
                return ktbVar2;
            }
        }
        return ktbVar;
    }
}
