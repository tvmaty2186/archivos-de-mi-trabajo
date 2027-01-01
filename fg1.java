package defpackage;

import android.os.Handler;
import com.crazymaple.reelshort.comic.read.adapter.ComicListAdapter$PayloadType;
import com.crazymaple.reelshort.comic.read.fragment.ComicReadFragment;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class fg1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ComicReadFragment b;

    public /* synthetic */ fg1(ComicReadFragment comicReadFragment, int i2) {
        this.a = i2;
        this.b = comicReadFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        ComicReadFragment comicReadFragment = this.b;
        switch (i2) {
            case 0:
                comicReadFragment.z().Y();
                ((Handler) comicReadFragment.n.getValue()).postDelayed((Runnable) comicReadFragment.o.getValue(), 30000L);
                break;
            case 1:
                comicReadFragment.z().w().f(0);
                break;
            case 2:
                comicReadFragment.y().notifyItemRangeChanged(0, comicReadFragment.y().getItemCount(), ComicListAdapter$PayloadType.UPDATE_UNLOCK_PANEL);
                break;
            case 3:
                ((m41) comicReadFragment.z().v.getValue()).f(0);
                break;
            default:
                comicReadFragment.y().notifyItemRangeChanged(0, comicReadFragment.y().getItemCount(), ComicListAdapter$PayloadType.SET_AUTO_UNLOCK);
                break;
        }
    }
}
