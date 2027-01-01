package defpackage;

import com.newleaf.app.android.victor.database.room.VictorRoomDao_Impl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a3b implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;

    public /* synthetic */ a3b(int i2, String str, boolean z) {
        this.a = i2;
        this.b = z;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.a) {
            case 0:
                return VictorRoomDao_Impl.lambda$updateHistoryCollect$89(this.b, this.c, (g29) obj);
            default:
                return VictorRoomDao_Impl.lambda$updateCollectSyncState$85(this.b, this.c, (g29) obj);
        }
    }
}
