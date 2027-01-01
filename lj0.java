package defpackage;

import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.interackPlayer.bgm.a;
import com.newleaf.app.android.victor.player.dialog.PlayerSpeedLandDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class lj0 implements Function0 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ float b;
    public final /* synthetic */ Object c;

    public /* synthetic */ lj0(float f, PlayerSpeedLandDialog playerSpeedLandDialog) {
        this.b = f;
        this.c = playerSpeedLandDialog;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        Object obj = this.c;
        switch (i2) {
            case 0:
                a aVar = (a) obj;
                float f = this.b;
                aVar.a = f;
                aVar.start();
                aVar.b.U(aVar, 0.0f, f, null, null);
                break;
            default:
                PlayerSpeedLandDialog playerSpeedLandDialog = (PlayerSpeedLandDialog) obj;
                StringBuilder sb = new StringBuilder("onClick   mCurOption=");
                float f2 = this.b;
                sb.append(f2);
                rv.C("VideoPlay", sb.toString());
                if (playerSpeedLandDialog.d != f2) {
                    Function1 function1 = playerSpeedLandDialog.f;
                    if (function1 != null) {
                        function1.invoke(Float.valueOf(f2));
                    }
                    playerSpeedLandDialog.d = f2;
                    ObservableListMultiTypeAdapter observableListMultiTypeAdapter = playerSpeedLandDialog.e;
                    if (observableListMultiTypeAdapter != null) {
                        observableListMultiTypeAdapter.notifyDataSetChanged();
                    }
                    playerSpeedLandDialog.dismissAllowingStateLoss();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ lj0(a aVar, float f) {
        this.c = aVar;
        this.b = f;
    }
}
