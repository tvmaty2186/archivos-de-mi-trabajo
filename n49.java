package defpackage;

import com.newleaf.app.android.victor.hall.discover.dialog.SameTagDialog;
import com.newleaf.app.android.victor.hall.foryou.viewmodel.h;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class n49 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ SameTagDialog b;

    public /* synthetic */ n49(SameTagDialog sameTagDialog, int i2) {
        this.a = i2;
        this.b = sameTagDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        SameTagDialog sameTagDialog = this.b;
        switch (i2) {
            case 0:
                sameTagDialog.dismiss();
                return Unit.a;
            case 1:
                ((h) sameTagDialog.p()).j(true);
                return Unit.a;
            default:
                return Integer.valueOf(z69.a(sameTagDialog.z() ? 4.0f : 12.0f));
        }
    }
}
