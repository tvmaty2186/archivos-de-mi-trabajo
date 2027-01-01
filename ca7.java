package defpackage;

import android.os.Handler;
import com.crazymaple.reelshort.novel.read.adpter.NovelListAdapter$PayloadType;
import com.crazymaple.reelshort.novel.read.fragment.NovelReadFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ca7 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ NovelReadFragment b;

    public /* synthetic */ ca7(NovelReadFragment novelReadFragment, int i2) {
        this.a = i2;
        this.b = novelReadFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        NovelReadFragment novelReadFragment = this.b;
        switch (i2) {
            case 0:
                novelReadFragment.y().Z();
                ((Handler) novelReadFragment.l.getValue()).postDelayed((Runnable) novelReadFragment.m.getValue(), 30000L);
                break;
            case 1:
                novelReadFragment.x().notifyItemRangeChanged(0, novelReadFragment.x().getItemCount(), NovelListAdapter$PayloadType.UPDATE_UNLOCK_PANEL);
                break;
            case 2:
                ((m41) novelReadFragment.y().v.getValue()).f(0);
                break;
            case 3:
                novelReadFragment.x().notifyItemRangeChanged(0, novelReadFragment.x().getItemCount(), NovelListAdapter$PayloadType.SET_AUTO_UNLOCK);
                break;
            case 4:
                novelReadFragment.x().notifyItemRangeChanged(0, novelReadFragment.x().getItemCount(), NovelListAdapter$PayloadType.STATUS_CHANGE);
                break;
            default:
                novelReadFragment.y().w().f(0);
                break;
        }
    }
}
