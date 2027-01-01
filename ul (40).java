package com.bytedance.sdk.component.adexpress.dynamic.sya.ycx;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.SoftReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ul implements View.OnTouchListener {
    private static int sya = 10;
    private com.bytedance.sdk.component.adexpress.dynamic.sya.fby dj;
    private int lud;
    private float ycx;
    private float zb;
    private RectF lt = new RectF();
    private long ul = 0;
    private final int fby = 200;
    private final int jw = 3;
    private SoftReference<View> jc = new SoftReference<>(null);

    public ul(com.bytedance.sdk.component.adexpress.dynamic.sya.fby fbyVar, int i2, final ViewGroup viewGroup) {
        this.lud = sya;
        this.dj = fbyVar;
        if (i2 > 0) {
            this.lud = i2;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.sya.ycx.ul.1
                @Override // java.lang.Runnable
                public void run() {
                    View viewFindViewById = viewGroup.findViewById(2097610746);
                    ul.this.jc = new SoftReference(viewFindViewById);
                }
            });
        }
    }

    private RectF ycx(View view) {
        if (view == null) {
            return new RectF();
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i2 = iArr[0];
        return new RectF(i2, iArr[1], view.getWidth() + i2, view.getHeight() + iArr[1]);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.sya.fby fbyVar;
        com.bytedance.sdk.component.adexpress.dynamic.sya.fby fbyVar2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.lt = ycx(this.jc.get());
            this.ycx = motionEvent.getRawX();
            this.zb = motionEvent.getRawY();
            this.ul = System.currentTimeMillis();
        } else if (action == 1) {
            RectF rectF = this.lt;
            if (rectF != null && !rectF.contains(this.ycx, this.zb)) {
                return false;
            }
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float fAbs = Math.abs(rawX - this.ycx);
            float fAbs2 = Math.abs(rawY - this.zb);
            int iZb = com.bytedance.sdk.component.adexpress.dj.ul.zb(com.bytedance.sdk.component.adexpress.dj.ycx(), Math.abs(rawX - this.ycx));
            int i2 = sya;
            if (fAbs < i2 || fAbs2 < i2) {
                if ((System.currentTimeMillis() - this.ul < 200 || (fAbs < 3.0f && fAbs2 < 3.0f)) && (fbyVar = this.dj) != null) {
                    fbyVar.ycx();
                }
            } else if (rawX > this.ycx && iZb > this.lud && (fbyVar2 = this.dj) != null) {
                fbyVar2.ycx();
            }
        }
        return true;
    }
}
