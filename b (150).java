package androidx.constraintlayout.motion.widget;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public float a = Float.NaN;
    public float b = Float.NaN;
    public int c = -1;
    public int d = -1;
    public final /* synthetic */ MotionLayout e;

    public b(MotionLayout motionLayout) {
        this.e = motionLayout;
    }

    public final void a() {
        int i2 = this.c;
        MotionLayout motionLayout = this.e;
        if (i2 != -1 || this.d != -1) {
            int i3 = this.d;
            if (i2 == -1) {
                motionLayout.I(i3);
            } else if (i3 == -1) {
                motionLayout.E(i2);
            } else {
                motionLayout.F(i2, i3);
            }
            motionLayout.setState(MotionLayout.TransitionState.SETUP);
        }
        boolean zIsNaN = Float.isNaN(this.b);
        float f = this.a;
        if (zIsNaN) {
            if (Float.isNaN(f)) {
                return;
            }
            motionLayout.setProgress(this.a);
        } else {
            motionLayout.D(f, this.b);
            this.a = Float.NaN;
            this.b = Float.NaN;
            this.c = -1;
            this.d = -1;
        }
    }
}
