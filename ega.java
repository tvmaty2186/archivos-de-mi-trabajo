package defpackage;

import android.content.Context;
import android.graphics.PointF;
import android.opengl.Matrix;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import io.bidmachine.media3.exoplayer.video.spherical.SphericalGLSurfaceView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class ega extends GestureDetector.SimpleOnGestureListener implements View.OnTouchListener, th7, uh7 {
    public final GestureDetector e;
    public final Object g;
    public final /* synthetic */ int a = 0;
    public final PointF b = new PointF();
    public final PointF c = new PointF();
    public final float d = 25.0f;
    public volatile float f = 3.1415927f;

    public ega(Context context, nr9 nr9Var) {
        this.g = nr9Var;
        this.e = new GestureDetector(context, this);
    }

    @Override // defpackage.th7, defpackage.uh7
    public final void a(float[] fArr, float f) {
        switch (this.a) {
            case 0:
                this.f = -f;
                break;
            default:
                this.f = -f;
                break;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        int i2 = this.a;
        PointF pointF = this.b;
        switch (i2) {
            case 0:
                pointF.set(motionEvent.getX(), motionEvent.getY());
                break;
            default:
                pointF.set(motionEvent.getX(), motionEvent.getY());
                break;
        }
        return true;
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        switch (this.a) {
            case 0:
                float x = (motionEvent2.getX() - this.b.x) / this.d;
                float y = motionEvent2.getY();
                PointF pointF = this.b;
                float f3 = (y - pointF.y) / this.d;
                pointF.set(motionEvent2.getX(), motionEvent2.getY());
                double d = this.f;
                float fCos = (float) Math.cos(d);
                float fSin = (float) Math.sin(d);
                PointF pointF2 = this.c;
                pointF2.x -= (fCos * x) - (fSin * f3);
                float f4 = (fCos * f3) + (fSin * x) + pointF2.y;
                pointF2.y = f4;
                pointF2.y = Math.max(-45.0f, Math.min(45.0f, f4));
                nr9 nr9Var = (nr9) this.g;
                PointF pointF3 = this.c;
                synchronized (nr9Var) {
                    float f5 = pointF3.y;
                    nr9Var.g = f5;
                    Matrix.setRotateM(nr9Var.e, 0, -f5, (float) Math.cos(nr9Var.f3752h), (float) Math.sin(nr9Var.f3752h), 0.0f);
                    Matrix.setRotateM(nr9Var.f, 0, -pointF3.x, 0.0f, 1.0f, 0.0f);
                }
                return true;
            default:
                float x2 = (motionEvent2.getX() - this.b.x) / this.d;
                float y2 = motionEvent2.getY();
                PointF pointF4 = this.b;
                float f6 = (y2 - pointF4.y) / this.d;
                pointF4.set(motionEvent2.getX(), motionEvent2.getY());
                double d2 = this.f;
                float fCos2 = (float) Math.cos(d2);
                float fSin2 = (float) Math.sin(d2);
                PointF pointF5 = this.c;
                pointF5.x -= (fCos2 * x2) - (fSin2 * f6);
                float f7 = (fCos2 * f6) + (fSin2 * x2) + pointF5.y;
                pointF5.y = f7;
                pointF5.y = Math.max(-45.0f, Math.min(45.0f, f7));
                nr9 nr9Var2 = (nr9) this.g;
                PointF pointF6 = this.c;
                synchronized (nr9Var2) {
                    float f8 = pointF6.y;
                    nr9Var2.g = f8;
                    Matrix.setRotateM(nr9Var2.e, 0, -f8, (float) Math.cos(nr9Var2.f3752h), (float) Math.sin(nr9Var2.f3752h), 0.0f);
                    Matrix.setRotateM(nr9Var2.f, 0, -pointF6.x, 0.0f, 1.0f, 0.0f);
                }
                return true;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        int i2 = this.a;
        Object obj = this.g;
        switch (i2) {
            case 0:
                return ((SphericalGLSurfaceView) ((nr9) obj).l).performClick();
            default:
                return ((com.google.android.exoplayer2.video.spherical.SphericalGLSurfaceView) ((nr9) obj).l).performClick();
        }
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.a) {
            case 0:
                break;
        }
        return this.e.onTouchEvent(motionEvent);
    }

    public ega(Context context, nr9 nr9Var, byte b) {
        this.g = nr9Var;
        this.e = new GestureDetector(context, this);
    }
}
