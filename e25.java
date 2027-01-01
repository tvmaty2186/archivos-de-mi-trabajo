package defpackage;

import android.content.Context;
import com.newleaf.app.android.victor.interackPlayer.InteractPlayerActivity;
import com.newleaf.app.android.victor.interackPlayer.view.InteractPlayerControlView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class e25 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ InteractPlayerControlView b;

    public /* synthetic */ e25(InteractPlayerControlView interactPlayerControlView, int i2) {
        this.a = i2;
        this.b = interactPlayerControlView;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        InteractPlayerControlView interactPlayerControlView = this.b;
        switch (i2) {
            case 0:
                if (!interactPlayerControlView.d) {
                    yn4.a(interactPlayerControlView, false, false, 4);
                }
                break;
            default:
                int i3 = InteractPlayerControlView.f;
                Context context = interactPlayerControlView.getContext();
                context.getClass();
                ((InteractPlayerActivity) context).M();
                break;
        }
        return Unit.a;
    }
}
