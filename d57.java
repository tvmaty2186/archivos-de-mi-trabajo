package defpackage;

import com.newleaf.app.android.victor.player.newunlock.NewVipListView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class d57 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ NewVipListView b;

    public /* synthetic */ d57(NewVipListView newVipListView, int i2) {
        this.a = i2;
        this.b = newVipListView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        NewVipListView newVipListView = this.b;
        switch (i2) {
            case 0:
                NewVipListView.f(newVipListView);
                break;
            default:
                NewVipListView.f(newVipListView);
                break;
        }
    }
}
