package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.ComicLayoutManager;
import com.crazymaple.reelshort.comic.read.fragment.ComicReadFragment;
import com.crazymaple.reelshort.comic.view.ComicRecyclerView;
import com.crazymaple.reelshort.novel.widget.recyclerview.NovelRecyclerView;
import com.newleaf.app.android.victor.interackPlayer.view.InteractOptionLayout;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class jg1 implements GestureDetector.OnDoubleTapListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ ViewGroup b;

    public /* synthetic */ jg1(ViewGroup viewGroup, int i2) {
        this.a = i2;
        this.b = viewGroup;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTap(MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                motionEvent.getClass();
                ComicRecyclerView comicRecyclerView = (ComicRecyclerView) this.b;
                ComicLayoutManager comicLayoutManager = comicRecyclerView.getComicLayoutManager();
                if (comicLayoutManager == null) {
                    return false;
                }
                int x = (int) motionEvent.getX();
                int y = (int) motionEvent.getY();
                boolean z = comicLayoutManager.r.width() <= comicLayoutManager.x();
                comicLayoutManager.s = x;
                comicLayoutManager.t = y;
                if (z) {
                    comicLayoutManager.D(true);
                } else {
                    comicLayoutManager.D(false);
                }
                pn4 onComicTouch = comicRecyclerView.getOnComicTouch();
                if (onComicTouch == null) {
                    return true;
                }
                ((ComicReadFragment) ((wt9) onComicTouch).b).z().W.setValue(Boolean.FALSE);
                return true;
            case 1:
                motionEvent.getClass();
                return true;
            default:
                motionEvent.getClass();
                return false;
        }
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onDoubleTapEvent(MotionEvent motionEvent) {
        int i2 = this.a;
        motionEvent.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnDoubleTapListener
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        int i2 = this.a;
        ViewGroup viewGroup = this.b;
        motionEvent.getClass();
        switch (i2) {
            case 0:
                ComicRecyclerView.d((ComicRecyclerView) viewGroup, motionEvent);
                break;
            case 1:
                InteractOptionLayout interactOptionLayout = (InteractOptionLayout) viewGroup;
                View.OnClickListener onClickListener = interactOptionLayout.u;
                if (onClickListener != null) {
                    onClickListener.onClick(interactOptionLayout);
                }
                break;
            default:
                NovelRecyclerView.d((NovelRecyclerView) viewGroup, motionEvent);
                break;
        }
        return true;
    }
}
