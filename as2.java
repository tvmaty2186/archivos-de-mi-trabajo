package defpackage;

import android.view.View;
import com.newleaf.app.android.victor.hall.discover.newhall.DiscoverSecondChannelFragment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class as2 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ DiscoverSecondChannelFragment b;
    public final /* synthetic */ g8b c;

    public /* synthetic */ as2(DiscoverSecondChannelFragment discoverSecondChannelFragment, g8b g8bVar, int i2) {
        this.a = i2;
        this.b = discoverSecondChannelFragment;
        this.c = g8bVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        g8b g8bVar = this.c;
        DiscoverSecondChannelFragment discoverSecondChannelFragment = this.b;
        switch (i2) {
            case 0:
                discoverSecondChannelFragment.w(g8bVar.w, g8bVar.t, (8 & 4) != 0, (8 & 8) == 0);
                break;
            case 1:
                discoverSecondChannelFragment.w(g8bVar.w, g8bVar.t, (8 & 4) != 0, (8 & 8) == 0);
                break;
            default:
                View view = g8bVar.x;
                view.getClass();
                DiscoverSecondChannelFragment.J(discoverSecondChannelFragment, view, new as2(discoverSecondChannelFragment, g8bVar, 0), new as2(discoverSecondChannelFragment, g8bVar, 1));
                break;
        }
        return Unit.a;
    }
}
