package defpackage;

import com.facebook.react.bridge.UiThreadUtil;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class xoa extends yoa {
    public final /* synthetic */ int b;
    public final /* synthetic */ zoa c;
    public final Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xoa(zoa zoaVar, int i2, Object obj, int i3) {
        super(i2);
        this.b = i3;
        this.c = zoaVar;
        this.d = obj;
    }

    @Override // defpackage.voa
    public final void execute() {
        switch (this.b) {
            case 0:
                this.c.b.n(this.a, (bl8) this.d);
                return;
            default:
                mx6 mx6Var = this.c.b;
                int i2 = this.a;
                sl8 sl8Var = (sl8) this.d;
                synchronized (mx6Var) {
                    UiThreadUtil.assertOnUiThread();
                    mx6Var.l(i2).updateExtraData(mx6Var.k(i2), sl8Var);
                }
                return;
        }
    }
}
