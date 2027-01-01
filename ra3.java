package defpackage;

import com.newleaf.app.android.victor.common.vote.VoteRetentionType;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ra3 implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ VoteRetentionType b;

    public /* synthetic */ ra3(VoteRetentionType voteRetentionType, int i2) {
        this.a = i2;
        this.b = voteRetentionType;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i2 = this.a;
        VoteRetentionType voteRetentionType = this.b;
        switch (i2) {
            case 0:
                ekb.a.c(voteRetentionType);
                break;
            default:
                ekb.a.c(voteRetentionType);
                break;
        }
        return Unit.a;
    }
}
