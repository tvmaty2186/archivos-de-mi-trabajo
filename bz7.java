package defpackage;

import android.os.Build;
import androidx.fragment.app.FragmentActivity;
import com.newleaf.app.android.victor.player.dialog.PlayerSpeedLandDialog;
import com.newleaf.app.android.victor.player.dialog.PlayerSpeedRateDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class bz7 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerSpeedRateDialog b;

    public /* synthetic */ bz7(PlayerSpeedRateDialog playerSpeedRateDialog, int i2) {
        this.a = i2;
        this.b = playerSpeedRateDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        FragmentActivity activity;
        int i2 = this.a;
        PlayerSpeedRateDialog playerSpeedRateDialog = this.b;
        v69 v69Var = (v69) obj;
        switch (i2) {
            case 0:
                v69Var.getClass();
                try {
                    FragmentActivity activity2 = playerSpeedRateDialog.getActivity();
                    int i3 = (activity2 == null || !u8b.n(activity2)) ? 1 : 2;
                    if (playerSpeedRateDialog.l != i3 && i3 == 2) {
                        float f = playerSpeedRateDialog.f2194i;
                        playerSpeedRateDialog.dismiss();
                        FragmentActivity activity3 = playerSpeedRateDialog.getActivity();
                        boolean zIsInPictureInPictureMode = false;
                        if (activity3 != null && Build.VERSION.SDK_INT >= 31) {
                            zIsInPictureInPictureMode = activity3.isInPictureInPictureMode();
                        }
                        if (!zIsInPictureInPictureMode && playerSpeedRateDialog.k && (activity = playerSpeedRateDialog.getActivity()) != null) {
                            PlayerSpeedLandDialog playerSpeedLandDialog = new PlayerSpeedLandDialog();
                            playerSpeedLandDialog.d = f;
                            playerSpeedLandDialog.f = playerSpeedRateDialog.g;
                            playerSpeedLandDialog.g = playerSpeedRateDialog.f2193h;
                            playerSpeedLandDialog.f2191h = true;
                            playerSpeedLandDialog.show(activity.getSupportFragmentManager(), "PlayerSpeedLandDialog_Auto");
                        }
                    }
                    playerSpeedRateDialog.l = i3;
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            default:
                v69Var.getClass();
                playerSpeedRateDialog.l();
                break;
        }
        return Unit.a;
    }
}
