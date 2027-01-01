package defpackage;

import androidx.compose.animation.core.a;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import com.newleaf.app.android.victor.hall.discover.newhall.viewmodel.c;
import com.newleaf.app.android.victor.net.exception.ErrException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class ep2 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ep2(a aVar, long j) {
        this.a = 2;
        this.c = aVar;
        this.b = j;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        long j = this.b;
        Object obj2 = this.c;
        switch (i2) {
            case 0:
                c cVar = (c) obj2;
                int i3 = c.Z;
                ((ErrException) obj).getClass();
                if (j == cVar.V) {
                    cVar.W = false;
                    rea.j(ji1.o(R.string.network_exception_des));
                    cVar.r.setValue(Boolean.TRUE);
                }
                return Unit.a;
            case 1:
                return VictorRoomDao_Impl.lambda$increasePlayStatisticsWatch$81(j, (String) obj2, (g29) obj);
            default:
                h03 h03Var = (h03) obj;
                h03Var.getClass();
                long jB = bxb.b(mm9.d(h03Var.c()) * ((Number) ((a) obj2).d()).floatValue(), mm9.b(h03Var.c()));
                long jB2 = e94.b(4.0f, 4.0f);
                h03Var.z(this.b, vc7.b, jB, jB2, wm3.a);
                return Unit.a;
        }
    }

    public /* synthetic */ ep2(int i2, long j, Object obj) {
        this.a = i2;
        this.b = j;
        this.c = obj;
    }
}
