package defpackage;

import android.os.Build;
import androidx.work.NetworkType;
import androidx.work.impl.constraints.controllers.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class oi0 extends a {
    public final /* synthetic */ int b;
    public final int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi0(ho1 ho1Var, int i2) {
        super(ho1Var);
        this.b = i2;
        ho1Var.getClass();
        switch (i2) {
            case 2:
                super(ho1Var);
                this.c = 7;
                break;
            case 3:
                super(ho1Var);
                this.c = 7;
                break;
            case 4:
                super(ho1Var);
                this.c = 9;
                break;
            default:
                this.c = 6;
                break;
        }
    }

    @Override // defpackage.wn1
    public final boolean b(evb evbVar) {
        int i2 = this.b;
        evbVar.getClass();
        switch (i2) {
            case 0:
                return evbVar.j.i();
            case 1:
                return evbVar.j.h();
            case 2:
                return evbVar.j.f() == NetworkType.CONNECTED;
            case 3:
                NetworkType networkTypeF = evbVar.j.f();
                if (networkTypeF != NetworkType.UNMETERED) {
                    return Build.VERSION.SDK_INT >= 30 && networkTypeF == NetworkType.TEMPORARILY_UNMETERED;
                }
                return true;
            default:
                return evbVar.j.k();
        }
    }

    @Override // androidx.work.impl.constraints.controllers.a
    public final int d() {
        switch (this.b) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                break;
        }
        return this.c;
    }

    @Override // androidx.work.impl.constraints.controllers.a
    public final boolean e(Object obj) {
        boolean zBooleanValue;
        switch (this.b) {
            case 0:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 1:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
            case 2:
                o07 o07Var = (o07) obj;
                o07Var.getClass();
                if (Build.VERSION.SDK_INT >= 26) {
                    if (o07Var.a() && o07Var.d()) {
                        return false;
                    }
                } else if (o07Var.a()) {
                    return false;
                }
                return true;
            case 3:
                o07 o07Var2 = (o07) obj;
                o07Var2.getClass();
                return !o07Var2.a() || o07Var2.b();
            default:
                zBooleanValue = ((Boolean) obj).booleanValue();
                break;
        }
        return !zBooleanValue;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oi0(pi0 pi0Var) {
        super(pi0Var);
        this.b = 1;
        pi0Var.getClass();
        this.c = 5;
    }
}
