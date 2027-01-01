package defpackage;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.ScaleGestureDetector;
import androidx.recyclerview.widget.ComicLayoutManager;
import com.crazymaple.reelshort.comic.read.fragment.ComicReadFragment;
import com.crazymaple.reelshort.comic.view.ComicImageView;
import com.crazymaple.reelshort.comic.view.ComicRecyclerView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ig1 extends ScaleGestureDetector.SimpleOnScaleGestureListener {
    public final /* synthetic */ ComicRecyclerView a;

    public ig1(ComicRecyclerView comicRecyclerView) {
        this.a = comicRecyclerView;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        ComicImageView comicImageViewW;
        scaleGestureDetector.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ComicRecyclerView comicRecyclerView = this.a;
        comicRecyclerView.c = jCurrentTimeMillis;
        float scaleFactor = scaleGestureDetector.getScaleFactor();
        ComicLayoutManager comicLayoutManager = comicRecyclerView.getComicLayoutManager();
        if (comicLayoutManager != null) {
            int i2 = (int) comicRecyclerView.a;
            int i3 = (int) comicRecyclerView.b;
            Rect rect = comicLayoutManager.r;
            if (!rect.isEmpty() && (comicImageViewW = comicLayoutManager.w(i2, i3)) != null) {
                float f = i2;
                comicLayoutManager.s = f;
                float f2 = i3;
                comicLayoutManager.t = f2;
                Matrix matrix = comicLayoutManager.u;
                RectF rectF = comicLayoutManager.v;
                rect.set(comicImageViewW.getLeft(), comicImageViewW.getTop(), comicImageViewW.getRight(), comicImageViewW.getBottom());
                int iX = (int) f;
                int i4 = (int) f2;
                if (rect.width() <= comicLayoutManager.x() || scaleFactor >= 1.0f) {
                    if (rect.width() < comicLayoutManager.x()) {
                        iX = comicLayoutManager.x() >> 1;
                        int iWidth = rect.width();
                        if (rect.left < 0) {
                            rect.left = 0;
                            rect.right = iWidth;
                        } else if (rect.right > comicLayoutManager.x()) {
                            int iX2 = comicLayoutManager.x();
                            rect.right = iX2;
                            rect.left = iX2 - iWidth;
                        }
                    }
                } else if (rect.left >= 0 && rect.right >= comicLayoutManager.x()) {
                    iX = rect.left;
                } else if (rect.right <= comicLayoutManager.x() && rect.left <= (-(rect.width() - comicLayoutManager.x()))) {
                    iX = rect.right;
                }
                rectF.set(rect.left, rect.top, rect.right, rect.bottom);
                matrix.setScale(scaleFactor, scaleFactor, iX, i4);
                matrix.mapRect(rectF);
                comicLayoutManager.A(comicImageViewW, Math.round(rectF.left), Math.round(rectF.top), Math.round(rectF.right), Math.round(rectF.bottom));
            }
        }
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        scaleGestureDetector.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ComicRecyclerView comicRecyclerView = this.a;
        comicRecyclerView.c = jCurrentTimeMillis;
        comicRecyclerView.a = scaleGestureDetector.getFocusX();
        comicRecyclerView.b = scaleGestureDetector.getFocusY();
        pn4 onComicTouch = comicRecyclerView.getOnComicTouch();
        if (onComicTouch == null) {
            return true;
        }
        ((ComicReadFragment) ((wt9) onComicTouch).b).z().W.setValue(Boolean.FALSE);
        return true;
    }

    @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
    public final void onScaleEnd(ScaleGestureDetector scaleGestureDetector) {
        scaleGestureDetector.getClass();
        super.onScaleEnd(scaleGestureDetector);
    }
}
