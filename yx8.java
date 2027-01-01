package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class yx8 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ zx8 b;

    public /* synthetic */ yx8(zx8 zx8Var, int i2) {
        this.a = i2;
        this.b = zx8Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        zx8 zx8Var = this.b;
        switch (i2) {
            case 0:
                zx8Var.d("early_restore_failed_retry", null);
                break;
            case 1:
                zx8Var.d("early_restore_failed_cancel", null);
                if (!zx8Var.f4781h) {
                    zx8Var.f4781h = true;
                }
                break;
            case 2:
                zx8Var.d("early_restore_card_failed_cancel", null);
                if (!zx8Var.f4781h) {
                    zx8Var.f4781h = true;
                }
                break;
            case 3:
                zx8Var.d("switch_card_confirm_unfinish", null);
                if (!zx8Var.f4781h) {
                    zx8Var.f4781h = true;
                }
                break;
            case 4:
                zx8Var.d("switch_card_failed_ok", null);
                if (!zx8Var.f4781h) {
                    zx8Var.f4781h = true;
                }
                break;
            default:
                zx8Var.d("switch_card_failed_close", null);
                if (!zx8Var.f4781h) {
                    zx8Var.f4781h = true;
                }
                break;
        }
        return Unit.a;
    }
}
