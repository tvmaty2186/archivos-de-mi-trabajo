package com.bytedance.sdk.openadsdk.core.sya;

import android.graphics.Point;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.api.reward.BackupConstant;
import com.bytedance.sdk.openadsdk.core.pmi;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class sya implements View.OnClickListener, View.OnTouchListener {
    protected static int av = 8;
    protected View aeu;
    protected float htf = -1.0f;
    protected float thx = -1.0f;
    protected float wwx = -1.0f;
    protected float tn = -1.0f;
    protected long dv = -1;
    protected long oty = -1;
    protected int hf = -1;
    protected int tru = BackupConstant.UNFINISHED_FAIL_CODE;
    protected int bhi = -1;
    protected boolean rmf = true;
    public SparseArray<ycx> xz = new SparseArray<>();
    private float ycx = 0.0f;
    private float zb = 0.0f;
    private float sya = 0.0f;
    private float dj = 0.0f;
    private long lud = 0;
    private int lt = 0;
    private int ul = 0;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx {
        public long dj;
        public double sya;
        public int ycx;
        public double zb;

        public ycx(int i2, double d, double d2, long j) {
            this.ycx = i2;
            this.zb = d;
            this.sya = d2;
            this.dj = j;
        }
    }

    static {
        if (pmi.ycx() != null) {
            av = pmi.zb();
        }
    }

    private boolean ycx(View view, Point point) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i6 = 0; i6 < viewGroup.getChildCount(); i6++) {
                View childAt = viewGroup.getChildAt(i6);
                if (zb.sya(childAt)) {
                    int[] iArr = new int[2];
                    childAt.getLocationOnScreen(iArr);
                    return view.isShown() && (i2 = point.x) >= (i3 = iArr[0]) && i2 <= childAt.getWidth() + i3 && (i4 = point.y) >= (i5 = iArr[1]) && i4 <= childAt.getHeight() + i5;
                }
                if (ycx(childAt, point)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean lt() {
        return this.rmf;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.bytedance.sdk.openadsdk.core.settings.ul.ycx()) {
            ycx(view, this.htf, this.thx, this.wwx, this.tn, this.xz, this.rmf);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0072  */
    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        this.tru = motionEvent.getDeviceId();
        this.hf = motionEvent.getToolType(0);
        this.bhi = motionEvent.getSource();
        int actionMasked = motionEvent.getActionMasked();
        int i2 = 1;
        if (actionMasked != 0) {
            int i3 = 3;
            if (actionMasked == 1) {
                this.wwx = motionEvent.getRawX();
                this.tn = motionEvent.getRawY();
                this.oty = System.currentTimeMillis();
                if (Math.abs(this.wwx - this.lt) >= av || Math.abs(this.tn - this.ul) >= av) {
                    this.rmf = false;
                }
                Point point = new Point((int) this.wwx, (int) this.tn);
                if (view != null && !zb.sya(view) && ycx((View) view.getParent(), point)) {
                    return true;
                }
            } else if (actionMasked != 2) {
                i3 = actionMasked != 3 ? -1 : 4;
            } else {
                this.sya = Math.abs(motionEvent.getX() - this.ycx) + this.sya;
                this.dj = Math.abs(motionEvent.getY() - this.zb) + this.dj;
                this.ycx = motionEvent.getX();
                this.zb = motionEvent.getY();
                if (System.currentTimeMillis() - this.lud > 200) {
                    float f = this.sya;
                    int i4 = av;
                    if (f <= i4 && this.dj <= i4) {
                        i2 = 2;
                    }
                } else {
                    i2 = 2;
                }
                this.wwx = motionEvent.getRawX();
                this.tn = motionEvent.getRawY();
                if (Math.abs(this.wwx - this.lt) >= av || Math.abs(this.tn - this.ul) >= av) {
                    this.rmf = false;
                }
            }
            i2 = i3;
        } else {
            this.lt = (int) motionEvent.getRawX();
            this.ul = (int) motionEvent.getRawY();
            this.htf = motionEvent.getRawX();
            this.thx = motionEvent.getRawY();
            this.dv = System.currentTimeMillis();
            this.hf = motionEvent.getToolType(0);
            this.tru = motionEvent.getDeviceId();
            this.bhi = motionEvent.getSource();
            this.sya = 0.0f;
            this.dj = 0.0f;
            this.lud = System.currentTimeMillis();
            this.rmf = true;
            this.aeu = view;
            com.bytedance.sdk.openadsdk.core.ok.sya.ycx(motionEvent);
            this.ycx = motionEvent.getX();
            this.zb = motionEvent.getY();
            i2 = 0;
        }
        this.xz.put(motionEvent.getActionMasked(), new ycx(i2, motionEvent.getSize(), motionEvent.getPressure(), System.currentTimeMillis()));
        return false;
    }

    public abstract void ycx(View view, float f, float f2, float f3, float f4, SparseArray<ycx> sparseArray, boolean z);
}
