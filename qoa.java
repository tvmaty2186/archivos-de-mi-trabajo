package defpackage;

import com.facebook.react.bridge.Callback;
import com.facebook.react.uimanager.IllegalViewOperationException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class qoa implements voa {
    public final /* synthetic */ int a;
    public final int b;
    public final Callback c;
    public final /* synthetic */ zoa d;

    public /* synthetic */ qoa(zoa zoaVar, int i2, Callback callback, int i3) {
        this.a = i3;
        this.d = zoaVar;
        this.b = i2;
        this.c = callback;
    }

    @Override // defpackage.voa
    public final void execute() {
        int i2 = this.a;
        int i3 = this.b;
        zoa zoaVar = this.d;
        Callback callback = this.c;
        switch (i2) {
            case 0:
                try {
                    mx6 mx6Var = zoaVar.b;
                    int[] iArr = zoaVar.a;
                    mx6Var.j(i3, iArr);
                    callback.invoke(Float.valueOf(jr0.S(iArr[0])), Float.valueOf(jr0.S(iArr[1])), Float.valueOf(jr0.S(iArr[2])), Float.valueOf(jr0.S(iArr[3])));
                } catch (IllegalViewOperationException unused) {
                    callback.invoke(new Object[0]);
                    return;
                }
                break;
            default:
                try {
                    mx6 mx6Var2 = zoaVar.b;
                    int[] iArr2 = zoaVar.a;
                    mx6Var2.i(i3, iArr2);
                    callback.invoke(0, 0, Float.valueOf(jr0.S(iArr2[2])), Float.valueOf(jr0.S(iArr2[3])), Float.valueOf(jr0.S(iArr2[0])), Float.valueOf(jr0.S(iArr2[1])));
                } catch (IllegalViewOperationException unused2) {
                    callback.invoke(new Object[0]);
                }
                break;
        }
    }
}
