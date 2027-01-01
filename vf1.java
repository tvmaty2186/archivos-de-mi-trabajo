package defpackage;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.crazymaple.reelshort.comic.view.ComicImageView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class vf1 implements GestureDetector.OnGestureListener {
    public final /* synthetic */ ComicImageView a;

    public vf1(ComicImageView comicImageView) {
        this.a = comicImageView;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        motionEvent.getClass();
        ComicImageView comicImageView = this.a;
        return comicImageView.isFail && comicImageView.b.contains(motionEvent.getX(), motionEvent.getY());
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        motionEvent2.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
        motionEvent.getClass();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        motionEvent2.getClass();
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
        motionEvent.getClass();
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        motionEvent.getClass();
        ComicImageView comicImageView = this.a;
        if (!comicImageView.isFail || !comicImageView.b.contains(motionEvent.getX(), motionEvent.getY())) {
            return false;
        }
        comicImageView.performClick();
        return true;
    }
}
