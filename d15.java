package defpackage;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.interackPlayer.newunlock.InteractNewPlayerPanelView;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d15 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractNewPlayerPanelView b;

    public /* synthetic */ d15(InteractNewPlayerPanelView interactNewPlayerPanelView, int i2) {
        this.a = i2;
        this.b = interactNewPlayerPanelView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        InteractNewPlayerPanelView interactNewPlayerPanelView = this.b;
        switch (i2) {
            case 0:
                int i3 = InteractNewPlayerPanelView.k;
                Context context = interactNewPlayerPanelView.getContext();
                context.getClass();
                return new hc((AppCompatActivity) context);
            case 1:
                return InteractNewPlayerPanelView.b(interactNewPlayerPanelView);
            case 2:
                return InteractNewPlayerPanelView.a(interactNewPlayerPanelView);
            default:
                return InteractNewPlayerPanelView.c(interactNewPlayerPanelView);
        }
    }
}
