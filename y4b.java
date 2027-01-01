package defpackage;

import com.newleaf.app.android.victor.hall.bean.SeriesCombineBookInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class y4b implements Function0 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ b5b b;
    public final /* synthetic */ SeriesCombineBookInfo c;
    public final /* synthetic */ int d;

    public /* synthetic */ y4b(boolean z, b5b b5bVar, SeriesCombineBookInfo seriesCombineBookInfo, int i2) {
        this.a = z;
        this.b = b5bVar;
        this.c = seriesCombineBookInfo;
        this.d = i2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (!this.a) {
            this.b.f318i.invoke(this.c, Integer.valueOf(this.d));
        }
        return Unit.a;
    }
}
