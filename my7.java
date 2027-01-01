package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.player.dialog.PlayerMultipleControlView2;
import com.newleaf.app.android.victor.player.view.EpisodePlayerActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class my7 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ PlayerMultipleControlView2 b;

    public /* synthetic */ my7(PlayerMultipleControlView2 playerMultipleControlView2, int i2) {
        this.a = i2;
        this.b = playerMultipleControlView2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        PlayerMultipleControlView2 playerMultipleControlView2 = this.b;
        switch (i2) {
            case 0:
                int i3 = PlayerMultipleControlView2.g;
                Context context = playerMultipleControlView2.getContext();
                context.getClass();
                ((EpisodePlayerActivity) context).M();
                break;
            default:
                if (!playerMultipleControlView2.d) {
                    tp4.D(playerMultipleControlView2, false, false, 4);
                }
                break;
        }
        return Unit.a;
    }
}
