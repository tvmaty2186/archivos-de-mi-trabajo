package com.bytedance.adsdk.ugeno.ul;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.Scroller;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class ycx<T> extends FrameLayout implements com.bytedance.adsdk.ugeno.jw.sya.dj {
    private static final Interpolator av = new Interpolator() { // from class: com.bytedance.adsdk.ugeno.ul.ycx.1
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private final Runnable aeu;
    private boolean bhi;
    private int dj;
    private com.bytedance.adsdk.ugeno.ul.ycx.ycx dv;
    private boolean dy;
    private String ea;
    private int fby;
    private com.bytedance.adsdk.ugeno.ul.sya hf;
    private int htf;
    private int jc;
    private int jw;
    private int lt;
    private int lud;
    private float ok;
    private C0053ycx oty;
    private boolean pmi;
    private final Runnable rmf;
    private boolean ry;
    protected Context sya;
    private boolean syc;
    private int thx;
    private FrameLayout tn;
    private Scroller tru;
    private int uh;
    private int ul;
    private boolean wie;
    private int wwx;
    private boolean xkz;
    protected List<T> ycx;
    protected com.bytedance.adsdk.ugeno.jw.sya zb;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class sya extends com.bytedance.adsdk.ugeno.jw.sya {
        public sya(Context context) {
            super(context);
        }

        private MotionEvent ycx(MotionEvent motionEvent) {
            float width = getWidth();
            float height = getHeight();
            motionEvent.setLocation((motionEvent.getY() / height) * width, (motionEvent.getX() / width) * height);
            return motionEvent;
        }

        @Override // com.bytedance.adsdk.ugeno.jw.sya, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (!ycx.this.dy) {
                return false;
            }
            try {
                if (ycx.this.wwx != 1) {
                    return super.onInterceptTouchEvent(motionEvent);
                }
                boolean zOnInterceptTouchEvent = super.onInterceptTouchEvent(ycx(motionEvent));
                ycx(motionEvent);
                return zOnInterceptTouchEvent;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.jw.sya, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!ycx.this.dy) {
                return false;
            }
            try {
                return ycx.this.wwx == 1 ? super.onTouchEvent(ycx(motionEvent)) : super.onTouchEvent(motionEvent);
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
    }

    public ycx(Context context) {
        super(context);
        this.ycx = new CopyOnWriteArrayList();
        this.dj = -1;
        this.lud = 2000;
        this.lt = 500;
        this.ul = 500;
        this.fby = 0;
        this.jw = -1;
        this.jc = -1;
        this.ea = "normal";
        this.ok = 1.0f;
        this.ry = true;
        this.xkz = true;
        this.syc = true;
        this.dy = true;
        this.uh = 0;
        this.htf = 0;
        this.thx = 0;
        this.wwx = 0;
        this.bhi = true;
        this.rmf = new Runnable() { // from class: com.bytedance.adsdk.ugeno.ul.ycx.2
            @Override // java.lang.Runnable
            public void run() {
                int currentItem = ycx.this.zb.getCurrentItem() + 1;
                if (ycx.this.syc) {
                    ycx ycxVar = ycx.this;
                    if (currentItem >= 1024) {
                        ycxVar.zb.ycx(512, false);
                        return;
                    } else {
                        ycxVar.zb.ycx(currentItem, true);
                        return;
                    }
                }
                com.bytedance.adsdk.ugeno.jw.zb adapter = ycx.this.zb.getAdapter();
                if (adapter != null) {
                    int iYcx = adapter.ycx();
                    ycx ycxVar2 = ycx.this;
                    if (currentItem >= iYcx) {
                        ycxVar2.zb.ycx(0, false);
                    } else {
                        ycxVar2.zb.ycx(currentItem, true);
                    }
                }
            }
        };
        this.aeu = new Runnable() { // from class: com.bytedance.adsdk.ugeno.ul.ycx.3
            @Override // java.lang.Runnable
            public void run() {
                if (ycx.this.xkz) {
                    ycx.this.bhi = false;
                    int currentItem = ycx.this.zb.getCurrentItem() + 1;
                    if (ycx.this.syc) {
                        ycx ycxVar = ycx.this;
                        if (currentItem >= 1024) {
                            ycxVar.zb.ycx(512, false);
                        } else {
                            ycxVar.zb.ycx(currentItem, true);
                        }
                        ycx ycxVar2 = ycx.this;
                        ycxVar2.postDelayed(ycxVar2.aeu, ycx.this.lud);
                        return;
                    }
                    com.bytedance.adsdk.ugeno.jw.zb adapter = ycx.this.zb.getAdapter();
                    if (adapter != null) {
                        int iYcx = adapter.ycx();
                        ycx ycxVar3 = ycx.this;
                        if (currentItem >= iYcx) {
                            ycxVar3.zb.ycx(0, false);
                            ycx ycxVar4 = ycx.this;
                            ycxVar4.postDelayed(ycxVar4.aeu, ycx.this.lud);
                        } else {
                            ycxVar3.zb.ycx(currentItem, true);
                            ycx ycxVar5 = ycx.this;
                            ycxVar5.postDelayed(ycxVar5.aeu, ycx.this.lud);
                        }
                    }
                }
            }
        };
        this.sya = context;
        this.tn = new FrameLayout(context);
        this.zb = ycx();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        this.tn.addView(this.zb, layoutParams);
        addView(this.tn);
    }

    private boolean ul() {
        return this.ycx.size() <= 2 && this.syc;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.xkz) {
            int action = motionEvent.getAction();
            if (action == 1 || action == 3 || action == 4) {
                if (!this.wie) {
                    lud();
                }
            } else if (action == 0) {
                lt();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public ycx dj(boolean z) {
        this.dv.setLoop(z);
        if (this.syc != z) {
            int iYcx = dj.ycx(z, this.zb.getCurrentItem(), this.ycx.size());
            this.syc = z;
            C0053ycx c0053ycx = this.oty;
            if (c0053ycx != null) {
                c0053ycx.sya();
                this.zb.setCurrentItem(iYcx);
            }
        }
        return this;
    }

    public abstract View ea(int i2);

    public ycx fby(int i2) {
        this.fby = i2;
        ycx(this.ea, i2, this.jw, this.jc, true);
        return this;
    }

    public com.bytedance.adsdk.ugeno.jw.zb getAdapter() {
        return this.zb.getAdapter();
    }

    public int getCurrentItem() {
        return this.zb.getCurrentItem();
    }

    public com.bytedance.adsdk.ugeno.jw.sya getViewPager() {
        return this.zb;
    }

    public ycx jc(int i2) {
        this.jc = i2;
        ycx(this.ea, this.fby, this.jw, i2, true);
        return this;
    }

    public ycx<T> jw(int i2) {
        this.jw = i2;
        ycx(this.ea, this.fby, i2, this.jc, true);
        return this;
    }

    public ycx lt(int i2) {
        this.dv.setSelectedColor(i2);
        return this;
    }

    public void lud() {
        int i2;
        removeCallbacks(this.aeu);
        int i3 = this.lud;
        if (this.bhi && (i2 = this.dj) > 0) {
            i3 = i2;
        }
        postDelayed(this.aeu, i3);
    }

    @Override // com.bytedance.adsdk.ugeno.jw.sya.dj
    public void ok(int i2) {
        int i3;
        if (this.hf != null) {
            int iYcx = dj.ycx(this.syc, i2, this.ycx.size());
            i3 = i2;
            this.hf.ycx(this.syc, iYcx, i3, iYcx == 0, iYcx == this.ycx.size() - 1);
        } else {
            i3 = i2;
        }
        if (this.ry) {
            this.dv.ycx(i3);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.jw.sya.dj
    public void ry(int i2) {
        if (i2 == 1 && this.wie) {
            lt();
        }
        com.bytedance.adsdk.ugeno.ul.sya syaVar = this.hf;
        if (syaVar != null) {
            syaVar.ycx(this.syc, i2);
        }
    }

    public void setOnPageChangeListener(com.bytedance.adsdk.ugeno.ul.sya syaVar) {
        this.hf = syaVar;
    }

    public void setTwoItems(boolean z) {
        this.pmi = z;
    }

    public void sya() {
        ycx(this.ea, this.fby, this.jw, this.jc, true);
        if (this.oty == null) {
            this.oty = new C0053ycx();
            this.zb.ycx((com.bytedance.adsdk.ugeno.jw.sya.dj) this);
            this.zb.setAdapter(this.oty);
        }
        int i2 = this.uh;
        if (i2 < 0 || i2 >= this.ycx.size()) {
            this.uh = 0;
        }
        boolean z = this.syc;
        int i3 = this.uh;
        if (z) {
            i3 += 512;
        }
        this.zb.ycx(i3, true);
        if (!this.syc) {
            ok(i3);
        }
        if (this.xkz) {
            lud();
        }
    }

    public void xkz(int i2) {
        ycx(this.ea, this.fby, this.jw, this.jc, true);
        if (this.oty == null) {
            this.oty = new C0053ycx();
            this.zb.ycx((com.bytedance.adsdk.ugeno.jw.sya.dj) this);
            this.zb.setAdapter(this.oty);
        }
        if (!this.syc) {
            if (i2 < 0 || i2 >= this.ycx.size()) {
                return;
            }
            this.zb.ycx(i2, true);
            return;
        }
        com.bytedance.adsdk.ugeno.jw.sya syaVar = this.zb;
        if (i2 >= 1024) {
            syaVar.ycx(512, false);
        } else {
            syaVar.ycx(i2, true);
        }
    }

    public void ycx(String str, int i2, int i3, int i4, boolean z) {
        C0053ycx c0053ycx = this.oty;
        if (c0053ycx != null) {
            c0053ycx.sya();
        }
        this.zb.setPageMargin(i2);
        if (i3 > 0 || i4 > 0) {
            int i5 = this.wwx;
            com.bytedance.adsdk.ugeno.jw.sya syaVar = this.zb;
            if (i5 == 1) {
                syaVar.setPadding(0, i3 + i2, 0, i4 + i2);
            } else {
                syaVar.setPadding(i3 + i2, 0, i4 + i2, 0);
            }
            this.tn.setClipChildren(false);
            this.zb.setClipChildren(false);
            this.zb.setClipToPadding(false);
        }
        if (this.wwx == 1) {
            com.bytedance.adsdk.ugeno.ul.zb.dj djVar = new com.bytedance.adsdk.ugeno.ul.zb.dj();
            djVar.ycx(str);
            this.zb.ycx(true, (com.bytedance.adsdk.ugeno.jw.sya.lud) djVar);
            this.zb.setOverScrollMode(2);
        } else if (TextUtils.equals(str, "linear")) {
            this.zb.ycx(false, (com.bytedance.adsdk.ugeno.jw.sya.lud) new com.bytedance.adsdk.ugeno.ul.zb.sya());
        } else if (TextUtils.equals(str, "cube")) {
            this.zb.ycx(false, (com.bytedance.adsdk.ugeno.jw.sya.lud) new com.bytedance.adsdk.ugeno.ul.zb.ycx());
        } else {
            boolean zEquals = TextUtils.equals(str, "fade");
            com.bytedance.adsdk.ugeno.jw.sya syaVar2 = this.zb;
            if (zEquals) {
                syaVar2.ycx(false, (com.bytedance.adsdk.ugeno.jw.sya.lud) new com.bytedance.adsdk.ugeno.ul.zb.zb());
            } else {
                syaVar2.ycx(false, (com.bytedance.adsdk.ugeno.jw.sya.lud) null);
            }
        }
        this.zb.setOffscreenPageLimit((int) this.ok);
    }

    public ycx zb(float f) {
        this.dv.setIndicatorHeight((int) f);
        return this;
    }

    public void lt() {
        removeCallbacks(this.aeu);
    }

    public ycx zb() {
        this.dv.ycx();
        return this;
    }

    public ycx zb(String str) {
        this.dv.setIndicatorDirection(str);
        return this;
    }

    public ycx zb(int i2) {
        this.lt = i2;
        return this;
    }

    public ycx zb(boolean z) {
        this.dy = z;
        return this;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class zb extends Scroller {
        public zb(Context context, Interpolator interpolator) {
            super(context, interpolator);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i2, int i3, int i4, int i5, int i6) {
            super.startScroll(i2, i3, i4, i5, ycx.this.ul);
        }

        @Override // android.widget.Scroller
        public void startScroll(int i2, int i3, int i4, int i5) {
            super.startScroll(i2, i3, i4, i5, ycx.this.ul);
        }
    }

    public ycx ul(int i2) {
        this.dv.setUnSelectedColor(i2);
        return this;
    }

    public ycx lud(int i2) {
        if (i2 < 0) {
            i2 = this.lud;
        }
        this.dj = i2;
        lud();
        return this;
    }

    public ycx lud(float f) {
        this.ok = f;
        return this;
    }

    /* JADX INFO: renamed from: com.bytedance.adsdk.ugeno.ul.ycx$ycx, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class C0053ycx extends com.bytedance.adsdk.ugeno.jw.zb {
        public C0053ycx() {
        }

        @Override // com.bytedance.adsdk.ugeno.jw.zb
        public Object ycx(ViewGroup viewGroup, int i2) {
            View viewYcx = ycx.this.ycx(i2, dj.ycx(ycx.this.syc, i2, ycx.this.ycx.size()));
            viewGroup.addView(viewYcx);
            return viewYcx;
        }

        @Override // com.bytedance.adsdk.ugeno.jw.zb
        public boolean ycx(View view, Object obj) {
            return view == obj;
        }

        @Override // com.bytedance.adsdk.ugeno.jw.zb
        public int ycx() {
            if (ycx.this.syc) {
                return 1024;
            }
            return ycx.this.ycx.size();
        }

        @Override // com.bytedance.adsdk.ugeno.jw.zb
        public int ycx(Object obj) {
            return -2;
        }

        @Override // com.bytedance.adsdk.ugeno.jw.zb
        public void ycx(ViewGroup viewGroup, int i2, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // com.bytedance.adsdk.ugeno.jw.zb
        public float ycx(int i2) {
            if (ycx.this.ok <= 0.0f) {
                return 1.0f;
            }
            return 1.0f / ycx.this.ok;
        }
    }

    public ycx lud(boolean z) {
        this.wie = z;
        return this;
    }

    public ycx dj(float f) {
        this.dv.setIndicatorY(f);
        return this;
    }

    public ycx dj(int i2) {
        this.lud = i2;
        lud();
        return this;
    }

    public void dj() {
        lt();
        if (this.oty != null) {
            this.zb.zb((com.bytedance.adsdk.ugeno.jw.sya.dj) this);
            this.zb.setAdapter(null);
            this.oty = null;
            this.zb.removeAllViews();
            this.ycx.clear();
            this.dv.sya();
        }
    }

    public ycx sya(float f) {
        this.dv.setIndicatorX(f);
        return this;
    }

    public ycx sya(int i2) {
        this.ul = i2;
        if (this.tru == null) {
            this.tru = new zb(this.sya, av);
        }
        this.zb.setScroller(this.tru);
        return this;
    }

    public ycx sya(boolean z) {
        this.ry = z;
        return this;
    }

    public ycx sya(String str) {
        this.ea = str;
        ycx(str, this.fby, this.jw, this.jc, true);
        return this;
    }

    public com.bytedance.adsdk.ugeno.jw.sya ycx() {
        return new sya(getContext());
    }

    public ycx ycx(String str) {
        if (TextUtils.equals(str, "rectangle")) {
            this.dv = new com.bytedance.adsdk.ugeno.ul.ycx.sya(this.sya);
        } else {
            this.dv = new com.bytedance.adsdk.ugeno.ul.ycx.zb(this.sya);
        }
        addView(this.dv, new FrameLayout.LayoutParams(-2, -2));
        return this;
    }

    public ycx ycx(float f) {
        this.dv.setIndicatorWidth((int) f);
        return this;
    }

    public ycx ycx(int i2) {
        this.wwx = i2;
        return this;
    }

    public ycx ycx(boolean z) {
        this.xkz = z;
        lud();
        return this;
    }

    public View ycx(int i2, int i3) {
        if (this.ycx.size() == 0) {
            return new View(getContext());
        }
        View viewEa = ea(i3);
        FrameLayout frameLayout = new FrameLayout(getContext());
        if (viewEa instanceof ViewGroup) {
            frameLayout.setClipChildren(true);
        }
        if (ul()) {
            viewEa.setTag("two_items_tag");
        }
        if (viewEa.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewEa.getParent()).removeView(viewEa);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(viewEa, layoutParams);
        frameLayout.addView(new View(getContext()), new FrameLayout.LayoutParams(-1, -1));
        if (ul()) {
            frameLayout.setTag(Integer.valueOf(i2));
        }
        return frameLayout;
    }

    public ycx<T> ycx(T t) {
        if (t != null) {
            this.ycx.add(t);
            if (this.ry) {
                this.dv.zb();
            }
        }
        C0053ycx c0053ycx = this.oty;
        if (c0053ycx != null) {
            c0053ycx.sya();
            this.dv.ycx(this.uh, this.zb.getCurrentItem());
        }
        return this;
    }

    @Override // com.bytedance.adsdk.ugeno.jw.sya.dj
    public void ycx(int i2, float f, int i3) {
        com.bytedance.adsdk.ugeno.ul.sya syaVar = this.hf;
        if (syaVar != null) {
            boolean z = this.syc;
            syaVar.ycx(z, dj.ycx(z, i2, this.ycx.size()), f, i3);
        }
        if (ul()) {
            ycx(i2, findViewWithTag(Integer.valueOf(i2)));
            if (f > 0.0f) {
                int i4 = i2 + 1;
                ycx(i4, findViewWithTag(Integer.valueOf(i4)));
            }
        }
    }

    private void ycx(int i2, View view) {
        View viewFindViewWithTag;
        if ((view instanceof ViewGroup) && (viewFindViewWithTag = view.findViewWithTag("two_items_tag")) == null) {
            T t = this.ycx.get(dj.ycx(true, i2, this.ycx.size()));
            if (t == null) {
                return;
            }
            if (t instanceof com.bytedance.adsdk.ugeno.zb.sya) {
                viewFindViewWithTag = ((com.bytedance.adsdk.ugeno.zb.sya) t).ea();
            } else if (t instanceof View) {
                viewFindViewWithTag = (View) t;
            }
            if (viewFindViewWithTag == null) {
                return;
            }
            if (viewFindViewWithTag.getParent() instanceof ViewGroup) {
                ((ViewGroup) viewFindViewWithTag.getParent()).removeView(viewFindViewWithTag);
            }
            ((ViewGroup) view).addView(viewFindViewWithTag);
        }
    }
}
