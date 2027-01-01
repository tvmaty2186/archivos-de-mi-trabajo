package defpackage;

import android.content.Intent;
import android.net.Uri;
import com.newleaf.app.android.victor.dialog.TestDialogActivity;
import com.newleaf.app.android.victor.player.dialog.VipUpgradeDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class r8a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ TestDialogActivity b;

    public /* synthetic */ r8a(TestDialogActivity testDialogActivity, int i2) {
        this.a = i2;
        this.b = testDialogActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        TestDialogActivity testDialogActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = TestDialogActivity.O;
                testDialogActivity.finish();
                break;
            case 1:
                int i4 = TestDialogActivity.O;
                Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", testDialogActivity.getPackageName(), null));
                testDialogActivity.startActivity(intent);
                break;
            case 2:
                int i5 = TestDialogActivity.O;
                testDialogActivity.setRequestedOrientation(0);
                break;
            case 3:
                int i6 = TestDialogActivity.O;
                testDialogActivity.setRequestedOrientation(0);
                break;
            case 4:
                int i7 = TestDialogActivity.O;
                testDialogActivity.setRequestedOrientation(0);
                break;
            default:
                int i8 = TestDialogActivity.O;
                VipUpgradeDialog vipUpgradeDialog = new VipUpgradeDialog();
                vipUpgradeDialog.o = new s8a(16);
                vipUpgradeDialog.show(testDialogActivity.getSupportFragmentManager(), "VipUpgradeDialog");
                break;
        }
        return Unit.a;
    }
}
