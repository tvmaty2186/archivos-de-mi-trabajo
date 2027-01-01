package defpackage;

import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import com.newleaf.app.android.victor.view.BookCoverView;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class xo0 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public /* synthetic */ xo0(String str, String str2, int i2) {
        this.a = i2;
        this.b = str;
        this.c = str2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i2 = this.a;
        String str = this.c;
        String str2 = this.b;
        switch (i2) {
            case 0:
                v23 v23Var = (v23) obj;
                LinkedHashMap linkedHashMap = BookCoverView.I;
                v23Var.getClass();
                v23Var.a(str2, new yo0(0));
                v23Var.a(" ", null);
                v23Var.a("/" + str, new yo0(1));
                return Unit.a;
            case 1:
                return VictorRoomDao_Impl.lambda$countCacheBooks$49(str2, str, (g29) obj);
            case 2:
                return VictorRoomDao_Impl.lambda$findNotice$65(str2, str, (g29) obj);
            case 3:
                return VictorRoomDao_Impl.lambda$findCacheBooks$47(str2, str, (g29) obj);
            default:
                return VictorRoomDao_Impl.lambda$findLatestCacheBook$48(str2, str, (g29) obj);
        }
    }
}
