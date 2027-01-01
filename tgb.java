package defpackage;

import com.newleaf.app.android.victor.player.newunlock.VipListViewV3;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class tgb implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ VipListViewV3 b;

    public /* synthetic */ tgb(VipListViewV3 vipListViewV3, int i2) {
        this.a = i2;
        this.b = vipListViewV3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        VipListViewV3 vipListViewV3 = this.b;
        switch (i2) {
            case 0:
                VipListViewV3.g(vipListViewV3);
                break;
            default:
                VipListViewV3.g(vipListViewV3);
                break;
        }
    }
}
