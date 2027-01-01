package defpackage;

import com.newleaf.app.android.victor.library.fragment.MyListFragment;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class lt6 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ MyListFragment b;

    public /* synthetic */ lt6(MyListFragment myListFragment, int i2) {
        this.a = i2;
        this.b = myListFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        MyListFragment myListFragment = this.b;
        switch (i2) {
            case 0:
                int height = (((((x04) myListFragment.k()).d.getHeight() - z69.b) - (myListFragment.g ? z69.a(44.0f) : 0)) - z69.a(22.0f)) - z69.a(24.0f);
                MaxHeightRecyclerView maxHeightRecyclerView = ((x04) myListFragment.k()).A;
                maxHeightRecyclerView.getClass();
                u8b.a(maxHeightRecyclerView, -1, Integer.valueOf(height));
                break;
            default:
                int height2 = (((((x04) myListFragment.k()).d.getHeight() - z69.b) - (myListFragment.g ? z69.a(44.0f) : 0)) - z69.a(22.0f)) - z69.a(24.0f);
                MaxHeightRecyclerView maxHeightRecyclerView2 = ((x04) myListFragment.k()).A;
                maxHeightRecyclerView2.getClass();
                u8b.a(maxHeightRecyclerView2, -1, Integer.valueOf(height2));
                break;
        }
    }
}
