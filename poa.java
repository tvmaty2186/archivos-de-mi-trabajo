package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.uimanager.IllegalViewOperationException;
import com.facebook.react.uimanager.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class poa implements voa {
    public final int a;
    public final float b;
    public final float c;
    public final Callback d;
    public final /* synthetic */ zoa e;

    public poa(zoa zoaVar, int i2, float f, float f2, Callback callback) {
        this.e = zoaVar;
        this.a = i2;
        this.b = f;
        this.c = f2;
        this.d = callback;
    }

    @Override // defpackage.voa
    public final void execute() {
        int iA;
        try {
            zoa zoaVar = this.e;
            zoaVar.b.i(this.a, zoaVar.a);
            zoa zoaVar2 = this.e;
            int[] iArr = zoaVar2.a;
            float f = iArr[0];
            float f2 = iArr[1];
            mx6 mx6Var = zoaVar2.b;
            int i2 = this.a;
            float f3 = this.b;
            float f4 = this.c;
            synchronized (mx6Var) {
                UiThreadUtil.assertOnUiThread();
                View view = (View) mx6Var.a.get(i2);
                if (view == null) {
                    throw new JSApplicationIllegalArgumentException("Could not find view with tag " + i2);
                }
                iA = a.a(f3, f4, (ViewGroup) view, a.a);
            }
            try {
                zoa zoaVar3 = this.e;
                zoaVar3.b.i(iA, zoaVar3.a);
                this.d.invoke(Integer.valueOf(iA), Float.valueOf(jr0.S(this.e.a[0] - f)), Float.valueOf(jr0.S(this.e.a[1] - f2)), Float.valueOf(jr0.S(this.e.a[2])), Float.valueOf(jr0.S(this.e.a[3])));
            } catch (IllegalViewOperationException unused) {
                this.d.invoke(new Object[0]);
            }
        } catch (IllegalViewOperationException unused2) {
            this.d.invoke(new Object[0]);
        }
    }
}
