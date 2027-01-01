package com.bytedance.sdk.openadsdk.component.reward.ycx;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.Window;
import com.bytedance.sdk.component.utils.tru;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ok {
    private int dj;
    private boolean lud;
    private tn sya;
    protected int ycx;
    private Activity zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class ycx implements View.OnLayoutChangeListener {
        private int ycx;
        private int zb;

        private ycx() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
            int i10 = i4 - i2;
            int i11 = i5 - i3;
            if (i10 == this.ycx && i11 == this.zb) {
                return;
            }
            this.ycx = i10;
            this.zb = i11;
            ycx(i10, i11);
        }

        public abstract void ycx(int i2, int i3);
    }

    public ok(Activity activity, tn tnVar, int i2, boolean z, com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        this.ycx = 0;
        this.zb = activity;
        this.sya = tnVar;
        this.lud = z;
        if (zbVar != null) {
            ycx(zbVar);
            i2 = zbVar.bba;
        }
        this.dj = i2;
        try {
            this.ycx = dc.sya(activity, dc.ycx());
            if (!activity.getWindow().hasFeature(1)) {
                activity.requestWindowFeature(1);
            }
            activity.getWindow().addFlags(16777344);
            if (this.dj != 2 && dc.dj(activity)) {
                return;
            }
            activity.getWindow().addFlags(1024);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuRenhSlJnbvI5QEuXs=", "B+cjnBfi", 68);
            Log.e("TTAD.RFSM", "init: ", th);
        }
    }

    private float dj() {
        return dc.sya(this.zb, dc.ry(this.zb));
    }

    private float sya() {
        return dc.sya(this.zb, dc.xkz(this.zb));
    }

    private static float[] zb(int i2, Activity activity, tn tnVar) {
        float[] fArrYcx = new float[2];
        if (activity != null && activity.getWindow() != null) {
            View decorView = activity.getWindow().getDecorView();
            int paddingLeft = decorView.getPaddingLeft();
            int paddingTop = decorView.getPaddingTop();
            boolean z = paddingLeft == 0 && paddingTop == 0;
            boolean z2 = com.bytedance.sdk.openadsdk.core.pmi.dj().sz() == 1;
            boolean zDj = dc.dj(activity);
            if (z && ((zDj || z2) && zb(activity, i2) == 0)) {
                int[] iArrZb = zb.zb(activity, decorView, i2, zDj, z2);
                int i3 = iArrZb[0];
                paddingTop = iArrZb[1];
                paddingLeft = i3;
            }
            decorView.getWidth();
            decorView.getHeight();
            int i4 = Build.VERSION.SDK_INT;
            if (i4 < 35 || tnVar == null || tnVar.oq() != 100.0f) {
                fArrYcx[0] = decorView.getWidth() - (paddingLeft * 2);
                fArrYcx[1] = decorView.getHeight() - (paddingTop * 2);
            } else {
                fArrYcx[0] = decorView.getWidth() - paddingLeft;
                fArrYcx[1] = decorView.getHeight() - paddingTop;
            }
            fArrYcx[0] = dc.sya(activity, fArrYcx[0]);
            float fSya = dc.sya(activity, fArrYcx[1]);
            fArrYcx[1] = fSya;
            if (fArrYcx[0] < 10.0f || fSya < 10.0f) {
                fArrYcx = com.bytedance.sdk.openadsdk.core.jc.zb.ycx.ycx(activity, dc.sya(activity, dc.ycx()), i2);
            }
            if (i4 != 26 && i4 != 27) {
                if (activity.getResources() != null && activity.getResources().getConfiguration() != null) {
                    if ((activity.getResources().getConfiguration().orientation == 2 ? 2 : 1) != i2) {
                        if (i2 == 2) {
                            float f = fArrYcx[0];
                            float f2 = fArrYcx[1];
                            if (f < f2) {
                                fArrYcx[1] = f;
                                fArrYcx[0] = f2;
                            }
                        } else {
                            float f3 = fArrYcx[0];
                            float f4 = fArrYcx[1];
                            if (f3 > f4) {
                                fArrYcx[1] = f3;
                                fArrYcx[0] = f4;
                            }
                        }
                    }
                }
                float f5 = fArrYcx[0];
                float f6 = fArrYcx[1];
                return fArrYcx;
            }
            float f7 = fArrYcx[0];
            float f8 = fArrYcx[1];
        }
        return fArrYcx;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00a9  */
    public void ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar, boolean z) {
        float fMin;
        float fMax;
        int iMax;
        int i2;
        int iMax2 = 0;
        if (com.bytedance.sdk.openadsdk.core.jc.zb.ycx.zb(this.zb)) {
            float[] fArrYcx = ycx(this.zb, this.dj, true);
            zbVar.uf = (int) fArrYcx[0];
            zbVar.duz = (int) fArrYcx[1];
            return;
        }
        ycx();
        float fSya = sya();
        float fDj = dj();
        if (this.dj == 2) {
            fMin = Math.max(fSya, fDj);
            fMax = Math.min(fSya, fDj);
        } else {
            fMin = Math.min(fSya, fDj);
            fMax = Math.max(fSya, fDj);
        }
        int iSya = dc.sya(this.zb, dc.ycx());
        int i3 = this.dj;
        Activity activity = this.zb;
        if (i3 != 2) {
            if (dc.dj(activity)) {
                fMax -= iSya;
            }
        } else if (dc.dj(activity)) {
            fMin -= iSya;
        }
        if (z) {
            zbVar.uf = (int) fMin;
            zbVar.duz = (int) fMax;
            return;
        }
        int i4 = 20;
        if (this.dj != 2) {
            float f = zbVar.mp;
            if (f == 0.0f || f == 100.0f) {
                iMax = 0;
                i2 = 0;
                i4 = 0;
            } else {
                iMax = (int) Math.max((fMax - (((fMin - 20.0f) - 20.0f) / f)) / 2.0f, 0.0f);
                i2 = iMax;
                iMax2 = 20;
            }
        } else {
            float f2 = zbVar.mp;
            if (f2 == 0.0f || f2 == 100.0f) {
                iMax = 0;
                i2 = 0;
                i4 = 0;
            } else {
                iMax2 = (int) Math.max((fMin - (((fMax - 20.0f) - 20.0f) * f2)) / 2.0f, 0.0f);
                iMax = 20;
                i2 = 20;
                i4 = iMax2;
            }
        }
        float f3 = iMax2;
        float f4 = i4;
        zbVar.uf = (int) ((fMin - f3) - f4);
        float f5 = iMax;
        float f6 = i2;
        zbVar.duz = (int) ((fMax - f5) - f6);
        com.bytedance.sdk.openadsdk.activity.single.fby fbyVar = zbVar.uu;
        if (fbyVar == null || fbyVar.jc == 0) {
            this.zb.getWindow().getDecorView().setPadding(dc.zb(this.zb, f3), dc.zb(this.zb, f5), dc.zb(this.zb, f4), dc.zb(this.zb, f6));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb {
        private ycx ycx;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:17:0x0047 A[PHI: r2
          0x0047: PHI (r2v6 int) = (r2v2 int), (r2v1 int) binds: [B:25:0x0057, B:16:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
        public static int[] zb(Activity activity, View view, int i2, boolean z, boolean z2) {
            int paddingLeft;
            int paddingTop;
            int paddingRight;
            int paddingBottom;
            int i3;
            int[] iArr = new int[5];
            if (view != null) {
                paddingLeft = view.getPaddingLeft();
                paddingTop = view.getPaddingTop();
                paddingRight = view.getPaddingRight();
                paddingBottom = view.getPaddingBottom();
            } else {
                paddingLeft = 0;
                paddingTop = 0;
                paddingRight = 0;
                paddingBottom = 0;
            }
            if (activity == null || view == null || activity.getResources() == null || activity.getResources().getConfiguration() == null) {
                iArr[0] = paddingLeft;
                iArr[1] = paddingTop;
                iArr[2] = paddingRight;
                iArr[3] = paddingBottom;
                iArr[4] = 0;
                return iArr;
            }
            int i4 = activity.getResources().getConfiguration().orientation;
            int iYcx = (int) dc.ycx();
            if (i2 == 1) {
                if (i4 == 1) {
                    paddingTop += iYcx;
                    i3 = 1;
                } else {
                    paddingLeft += iYcx;
                    i3 = 0;
                }
            } else if (i2 != 2) {
                i3 = 0;
            } else if (i4 == 2) {
                if (z) {
                    paddingLeft += iYcx;
                    i3 = 1;
                } else {
                    i3 = 0;
                }
                if (z2) {
                    paddingTop += iYcx;
                    i3 = 1;
                }
            } else {
                paddingTop += iYcx;
                i3 = 0;
            }
            iArr[0] = paddingLeft;
            iArr[1] = paddingTop;
            iArr[2] = paddingRight;
            iArr[3] = paddingBottom;
            iArr[4] = i3;
            return iArr;
        }

        public void ycx(final Activity activity, final int i2, final float f) {
            if (this.ycx != null || activity == null || activity.getWindow() == null) {
                return;
            }
            try {
                if (com.bytedance.sdk.openadsdk.core.jc.zb.ycx.zb(activity)) {
                    return;
                }
                final boolean z = com.bytedance.sdk.openadsdk.core.pmi.dj().sz() == 1;
                final boolean zDj = dc.dj(activity);
                if (zDj || z) {
                    final View decorView = activity.getWindow().getDecorView();
                    ycx ycxVar = new ycx() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ok.zb.1
                        private boolean fby;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super();
                        }

                        private void ycx(Activity activity2, View view, int i3, float f2, boolean z2, boolean z3) {
                            View view2;
                            try {
                                if (ok.zb(activity2, i3) == 0) {
                                    int[] iArrZb = zb.zb(activity2, view, i3, z2, z3);
                                    if (iArrZb[4] == 1) {
                                        view2 = view;
                                        this.fby = zb.zb(view2, iArrZb[0], iArrZb[1], iArrZb[2], iArrZb[3], f2);
                                    } else {
                                        view2 = view;
                                    }
                                } else {
                                    view2 = view;
                                    if (this.fby) {
                                        zb.zb(view2);
                                        this.fby = false;
                                    }
                                }
                                view2.getPaddingLeft();
                                view2.getPaddingTop();
                                view2.getPaddingRight();
                                view2.getPaddingBottom();
                            } catch (Throwable th) {
                                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuRenhSlJnbvI5QEuXuDs0nFWIkfkClf6iSbBJ1tzZVZw1ieVfE=", "U+8jkQ+5WcaETt5TiyKlPHfhKpwAkmzQ", 376);
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.component.reward.ycx.ok.ycx
                        public void ycx(int i3, int i4) {
                            ycx(activity, decorView, i2, f, zDj, z);
                        }
                    };
                    this.ycx = ycxVar;
                    if (decorView != null) {
                        decorView.addOnLayoutChangeListener(ycxVar);
                    }
                }
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuRenhSlJnbvI5QEuXuDs0nFWIkfkClf6iSbBJ1tzZVZw1ie", "WuongBCoTcKDRcVrhRS3GFrqKZwNuw==", TTAdConstant.AD_ID_IS_NULL_CODE);
            }
        }

        public void ycx(Activity activity) {
            Window window;
            if (this.ycx == null || activity == null || (window = activity.getWindow()) == null) {
                return;
            }
            window.getDecorView().removeOnLayoutChangeListener(this.ycx);
            this.ycx = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static boolean zb(View view, int i2, int i3, int i4, int i5, float f) {
            if (view == null) {
                return false;
            }
            if (view.isAttachedToWindow()) {
                if (view.getPaddingLeft() != i2 || view.getPaddingTop() != i3 || view.getPaddingRight() != i4 || view.getPaddingBottom() != i5) {
                    view.setPadding(i2, i3, i4, i5);
                }
                if (f != 100.0f) {
                    return true;
                }
                view.setBackgroundColor(-16777216);
                return true;
            }
            view.isAttachedToWindow();
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static void zb(View view) {
            if (view == null) {
                return;
            }
            view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), view.getPaddingBottom());
        }
    }

    public ok(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        this(zbVar.yzp, zbVar.zb, zbVar.bba, zbVar.uz, zbVar);
    }

    public void ycx(tru truVar) {
        if (truVar == null) {
            return;
        }
        truVar.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ok.1
            @Override // java.lang.Runnable
            public void run() {
                View viewFindViewById;
                try {
                    View decorView = ok.this.zb.getWindow().getDecorView();
                    if (decorView == null || (viewFindViewById = decorView.findViewById(R.id.statusBarBackground)) == null) {
                        return;
                    }
                    viewFindViewById.setVisibility(8);
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuRenhSlJnbvI5QEuXuD0Q==", "Sfsj", 93);
                }
            }
        }, 300L);
    }

    private void ycx(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        zbVar.mp = zbVar.zb.oq();
        zbVar.bba = ycx(zbVar.yzp, zbVar.zb);
    }

    public static int ycx(Activity activity, tn tnVar) {
        if (26 == Build.VERSION.SDK_INT) {
            Resources resources = activity != null ? activity.getResources() : null;
            Configuration configuration = resources != null ? resources.getConfiguration() : null;
            return (configuration == null || configuration.orientation == 1) ? 1 : 2;
        }
        if (tnVar != null) {
            return tnVar.pvm();
        }
        return 1;
    }

    private static boolean ycx(int i2, int i3) {
        return i2 == 2 && i3 == 2;
    }

    public void ycx() {
        uh.ycx(this.zb, this.dj, this.lud, 1);
    }

    public float[] ycx(int i2) {
        boolean zZb = com.bytedance.sdk.openadsdk.core.jc.zb.ycx.zb(this.zb);
        Activity activity = this.zb;
        if (zZb) {
            return ycx(activity, i2, true);
        }
        return ycx(i2, activity, this.sya);
    }

    public static float[] ycx(int i2, Activity activity, tn tnVar) {
        return zb(i2, activity, tnVar);
    }

    public static float[] ycx(Activity activity, int i2, boolean z) {
        float[] fArr = {0.0f, 0.0f};
        if (activity != null && activity.getWindow() != null) {
            View decorView = activity.getWindow().getDecorView();
            int width = decorView.getWidth();
            int height = decorView.getHeight();
            boolean z2 = com.bytedance.sdk.openadsdk.core.pmi.dj().sz() == 1;
            boolean zDj = dc.dj(activity);
            int iYcx = (int) dc.ycx();
            boolean z3 = i2 == 1 || zDj || z2;
            if (width < 10 || height < 10) {
                Point pointZb = dc.zb((Context) activity);
                width = pointZb.x;
                height = pointZb.y;
            }
            int iMin = Math.min(width, height);
            if (z3) {
                iMin = Math.max(iMin - iYcx, 0);
            }
            if (z) {
                float f = iMin;
                fArr[0] = dc.sya(activity, f);
                fArr[1] = dc.sya(activity, f);
            } else {
                float f2 = iMin;
                fArr[0] = f2;
                fArr[1] = f2;
            }
        }
        return fArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int zb(Activity activity, int i2) {
        int i3 = activity.getResources().getConfiguration().orientation;
        View decorView = activity.getWindow().getDecorView();
        if (ycx(i2, i3)) {
            return Math.abs(dc.xkz(activity) - decorView.getWidth());
        }
        return Math.abs(dc.ry(activity) - decorView.getHeight());
    }

    public void zb() {
        dc.zb(this.zb);
        this.zb.getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new View.OnSystemUiVisibilityChangeListener() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ok.2
            @Override // android.view.View.OnSystemUiVisibilityChangeListener
            public void onSystemUiVisibilityChange(int i2) {
                if (i2 == 0) {
                    try {
                        if (ok.this.zb.isFinishing()) {
                            return;
                        }
                        ok.this.zb.getWindow().getDecorView().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.reward.ycx.ok.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                dc.zb(ok.this.zb);
                            }
                        }, 2500L);
                    } catch (Exception e) {
                        com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCHKEmWukohw==", "aes6lBG4T9KMRuRenhSlJnbvI5QEuXuD0g==", "VOAejBCobMq1Q+FUnxiiIVfnOYwgtGjJh08=", 242);
                        com.bytedance.sdk.component.utils.htf.sya("TTAD.RFSM", e.getMessage());
                    }
                }
            }
        });
    }
}
