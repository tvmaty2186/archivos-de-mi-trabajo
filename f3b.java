package defpackage;

import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class f3b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ List d;

    public /* synthetic */ f3b(int i2, String str, List list, String str2) {
        this.a = i2;
        this.b = str;
        this.c = str2;
        this.d = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        List list = this.d;
        String str = this.c;
        String str2 = this.b;
        g29 g29Var = (g29) obj;
        switch (i2) {
            case 0:
                return VictorRoomDao_Impl.lambda$deleteNoticesByBookIds$91(str2, str, list, g29Var);
            default:
                return VictorRoomDao_Impl.lambda$findNoticesByBookIds$67(str2, str, list, g29Var);
        }
    }
}
