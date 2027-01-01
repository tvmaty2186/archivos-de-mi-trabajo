package defpackage;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.newleaf.app.android.victor.profile.actor.MyFollowedActorActivity;
import com.newleaf.app.android.victor.profile.actor.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ls6 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ MyFollowedActorActivity b;

    public /* synthetic */ ls6(MyFollowedActorActivity myFollowedActorActivity, int i2) {
        this.a = i2;
        this.b = myFollowedActorActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        MyFollowedActorActivity myFollowedActorActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = MyFollowedActorActivity.G;
                return new LinearLayoutManager(myFollowedActorActivity);
            case 1:
                int i4 = MyFollowedActorActivity.G;
                myFollowedActorActivity.finish();
                return Unit.a;
            default:
                int i5 = MyFollowedActorActivity.G;
                ((a) myFollowedActorActivity.D()).j(true);
                return Unit.a;
        }
    }
}
