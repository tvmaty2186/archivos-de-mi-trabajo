package defpackage;

import com.newleaf.app.android.victor.hall.bean.HallBannerInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class oq2 implements Function0 {
    public final /* synthetic */ qq2 a;
    public final /* synthetic */ HallBannerInfo b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ HallBannerInfo e;

    public /* synthetic */ oq2(qq2 qq2Var, HallBannerInfo hallBannerInfo, int i2, long j, HallBannerInfo hallBannerInfo2) {
        this.a = qq2Var;
        this.b = hallBannerInfo;
        this.c = i2;
        this.d = j;
        this.e = hallBannerInfo2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        qq2.a(this.a, true, this.b.getBook_id(), this.c, this.d, this.e.reportInfo(), 0L);
        return Unit.a;
    }
}
