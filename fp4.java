package defpackage;

import com.newleaf.app.android.victor.notice.c;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public interface fp4 {
    static /* synthetic */ void a(fp4 fp4Var, String str, Integer num, Function1 function1, int i2) {
        if ((i2 & 2) != 0) {
            num = null;
        }
        if ((i2 & 4) != 0) {
            function1 = null;
        }
        ((c) fp4Var).e(str, num, function1);
    }
}
