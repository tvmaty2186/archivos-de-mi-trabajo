package com.bytedance.sdk.openadsdk.activity.single;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import androidx.recyclerview.widget.s;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.component.reward.top.TopLayoutDislike2;
import com.bytedance.sdk.openadsdk.component.reward.ycx.ok;
import com.bytedance.sdk.openadsdk.core.model.av;
import com.bytedance.sdk.openadsdk.core.model.hf;
import com.bytedance.sdk.openadsdk.core.model.oty;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.model.tru;
import com.bytedance.sdk.openadsdk.core.model.xz;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.tapjoy.TJAdUnitConstants;
import defpackage.hj7;
import defpackage.rp8;
import defpackage.wp8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj extends com.bytedance.sdk.openadsdk.activity.single.sya implements Handler.Callback {
    private fby aeu;
    private boolean av;
    private long bba;
    private boolean bhi;
    private boolean dc;
    private long dqs;
    private boolean duz;
    private boolean dv;
    private oty.ycx dwi;
    private final boolean dy;
    private final FrameLayout ea;
    private final LinearLayoutManager fby;
    private boolean hf;
    private View hpv;
    private final boolean htf;
    private com.bytedance.sdk.openadsdk.activity.single.lud ifb;
    private boolean iq;
    private final Handler jc;
    private final TopLayoutDislike2 jw;
    private int kgy;
    private final RecyclerView lt;
    private lt lv;
    private boolean mp;
    private JSONObject nji;
    private int oby;
    private final boolean ok;
    private int oty;
    private final PAGLogoView pmi;
    private JSONObject rl;
    private int rmf;
    private int rmy;
    private final AtomicBoolean ry;
    private final boolean syc;
    private FrameLayout sz;
    private boolean thx;
    private int tn;
    private int tru;
    private boolean uf;
    private final ArrayList<Message> uh;
    private boolean ui;
    private final ycx ul;
    private boolean ur;
    private Message uz;
    private final HashSet<Integer> wie;
    private int wwx;
    private final HashSet<String> xkz;
    private JSONObject xym;
    private com.bytedance.sdk.openadsdk.activity.single.zb.lud xz;
    private boolean yi;
    private boolean yzp;
    private long zr;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class lt implements Runnable {
        private long dj;
        private long lud;
        private long sya;
        private final Handler ycx = new Handler(Looper.getMainLooper());
        private final long zb;

        public lt(long j) {
            this.zb = j;
        }

        public void dj() {
            this.ycx.removeCallbacks(this);
        }

        public long lt() {
            long j;
            long j2 = this.sya;
            long j3 = this.lud;
            long jElapsedRealtime = this.zb;
            if (j2 > j3) {
                jElapsedRealtime -= SystemClock.elapsedRealtime() - this.sya;
                j = this.dj;
            } else {
                j = this.dj;
            }
            long j4 = jElapsedRealtime - j;
            if (j4 < 0) {
                return 0L;
            }
            return j4;
        }

        public void lud() {
            this.ycx.postDelayed(this, this.zb);
            this.sya = SystemClock.elapsedRealtime();
        }

        @Override // java.lang.Runnable
        public void run() {
            ycx();
        }

        public void sya() {
            long j = this.zb - this.dj;
            if (j < 0) {
                return;
            }
            this.ycx.removeCallbacks(this);
            this.ycx.postDelayed(this, j);
            this.sya = SystemClock.elapsedRealtime();
        }

        public abstract void ycx();

        public void zb() {
            this.ycx.removeCallbacks(this);
            if (this.lud > this.sya) {
                return;
            }
            this.dj = (SystemClock.elapsedRealtime() - this.sya) + this.dj;
            this.lud = SystemClock.elapsedRealtime();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static abstract class lud extends c0 {
        public lud(@NonNull View view) {
            super(view);
        }

        public abstract void ycx(dj djVar, C0085dj c0085dj, int i2);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class sya extends lud {
        private final TextView ycx;

        public sya(@NonNull View view) {
            super(view);
            com.bytedance.sdk.openadsdk.core.lt.fby fbyVar = new com.bytedance.sdk.openadsdk.core.lt.fby(view.getContext());
            this.ycx = fbyVar;
            fbyVar.setTextColor(Color.parseColor("#99FFFFFF"));
            fbyVar.setTextSize(14.0f);
            fbyVar.setGravity(17);
            fbyVar.setPadding(0, 24, 0, 24);
            ((FrameLayout) view).addView(fbyVar, new FrameLayout.LayoutParams(-1, -2));
        }

        @Override // com.bytedance.sdk.openadsdk.activity.single.dj.lud
        public void ycx(dj djVar, C0085dj c0085dj, int i2) {
            this.ycx.setText(c0085dj.sya);
        }
    }

    public dj(final Activity activity, final tn tnVar, final com.bytedance.sdk.openadsdk.activity.single.zb zbVar) {
        oty otyVarEa;
        super(activity, tnVar, zbVar);
        this.jc = new Handler(Looper.getMainLooper(), this);
        boolean z = false;
        this.ry = new AtomicBoolean(false);
        this.xkz = new HashSet<>();
        this.wie = new HashSet<>();
        this.uh = new ArrayList<>();
        this.wwx = 5;
        this.tn = 3;
        this.rmf = -1;
        int i2 = 1;
        this.xz = new com.bytedance.sdk.openadsdk.activity.single.zb.lud(1, null);
        boolean z2 = tnVar.iq() == 44;
        this.syc = z2;
        boolean zUm = tnVar.um();
        this.ok = zUm;
        this.dy = ok.ycx(activity, tnVar) == 1;
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar = new com.bytedance.sdk.openadsdk.core.lt.sya(activity) { // from class: com.bytedance.sdk.openadsdk.activity.single.dj.1
            @Override // android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                dj.this.xym = null;
                try {
                    return super.dispatchTouchEvent(motionEvent);
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "eO8/kRCQaN6PX8NwjR+hL178acQ=", "X+c+hQKoas+0RcJehDS2LVX6", 191);
                    return false;
                }
            }
        };
        this.ea = syaVar;
        if (Build.VERSION.SDK_INT >= 35) {
            syaVar.setFitsSystemWindows(true);
        }
        activity.setContentView(syaVar);
        this.lud = String.valueOf(activity.hashCode());
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVarDj = tnVar.dj();
        if (ycxVarDj != null && (otyVarEa = ycxVarDj.ea()) != null) {
            this.yzp = otyVarEa.syc();
            this.dwi = otyVarEa.lt();
            int iMax = Math.max(0, otyVarEa.jw());
            this.rmy = iMax;
            this.kgy = iMax;
            this.bhi = otyVarEa.xkz();
            this.hf = otyVarEa.ea();
            this.oty = otyVarEa.fby();
            this.nji = otyVarEa.ok();
            this.dv = otyVarEa.jc();
            this.thx = otyVarEa.ycx();
            this.dc = this.oty > 0;
            this.wwx = otyVarEa.dj();
            this.tn = otyVarEa.lud();
            this.xym = otyVarEa.zb();
            this.rl = otyVarEa.sya();
            if (!this.hf) {
                this.yzp = false;
            }
        }
        if (zUm) {
            int iBjp = tnVar.bjp();
            this.tru = (int) ((1.0f - (Math.max(0, Math.min(100, iBjp < 0 ? pmi.dj().tru(String.valueOf(tnVar.ksy())).lt : iBjp)) / 100.0f)) * this.rmy);
        }
        RecyclerView recyclerView = new RecyclerView(activity);
        this.lt = recyclerView;
        oty.ycx ycxVar = this.dwi;
        if (ycxVar != null) {
            int iSya = ycxVar.sya();
            int iDj = this.dwi.dj();
            if (iSya > 0 || iDj > 0) {
                recyclerView.setPadding(dc.zb(activity, iSya), 0, dc.zb(activity, iDj), 0);
            }
            int iZb = this.dwi.zb();
            int iYcx = this.dwi.ycx();
            int iLud = this.dwi.lud();
            if (iZb > 0 || iLud > 0 || iYcx > 0) {
                final int iZb2 = dc.zb(activity, iZb);
                final int iZb3 = dc.zb(activity, iYcx);
                final int iZb4 = dc.zb(activity, iLud);
                recyclerView.addItemDecoration(new s() { // from class: com.bytedance.sdk.openadsdk.activity.single.dj.11
                    @Override // androidx.recyclerview.widget.s
                    public void getItemOffsets(@NonNull Rect rect, @NonNull View view, @NonNull RecyclerView recyclerView2, @NonNull wp8 wp8Var) {
                        int childAdapterPosition = recyclerView2.getChildAdapterPosition(view);
                        int itemCount = recyclerView2.getAdapter().getItemCount();
                        if (childAdapterPosition == 0) {
                            rect.top = iZb2;
                        } else {
                            rect.top = iZb4 / 2;
                        }
                        if (childAdapterPosition == itemCount - 1) {
                            rect.bottom = iZb3;
                        } else {
                            rect.bottom = iZb4 / 2;
                        }
                    }
                });
            }
        }
        syaVar.addView(recyclerView, new FrameLayout.LayoutParams(-1, -1));
        TopLayoutDislike2 topLayoutDislike2 = new TopLayoutDislike2(activity);
        this.jw = topLayoutDislike2;
        syaVar.addView(topLayoutDislike2, new FrameLayout.LayoutParams(-1, -2));
        topLayoutDislike2.load(tnVar);
        topLayoutDislike2.setShowDislike(true);
        topLayoutDislike2.setShowSound(true);
        boolean zPmi = pmi.dj().pmi(String.valueOf(tnVar.ksy()));
        this.av = zPmi;
        topLayoutDislike2.setSoundMute(zPmi);
        topLayoutDislike2.setListener(new com.bytedance.sdk.openadsdk.component.reward.top.zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.dj.12
            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void sya(View view) {
                zbVar.lt();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void ycx(View view) {
                com.bytedance.sdk.openadsdk.core.xkz.dj djVarYcx;
                tn tnVar2 = tnVar;
                com.bytedance.sdk.openadsdk.dj.sya.ycx("skip", tnVar2, tnVar2.lud(), (Map<String, Object>) null);
                com.bytedance.sdk.openadsdk.core.model.dj djVarQye = tnVar.qye();
                if (djVarQye != null && (djVarYcx = djVarQye.ycx()) != null) {
                    djVarYcx.lt(0L);
                    djVarYcx.lud(0L);
                }
                dj.this.oty();
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void zb(View view) {
                if (dj.this.aeu != null) {
                    dj.this.aeu.f_();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void dj(View view) {
            }

            @Override // com.bytedance.sdk.openadsdk.component.reward.top.zb
            public void ycx(View view, String str) {
                if (dj.this.aeu != null) {
                    dj.this.aeu.ycx(str);
                    dj djVar = dj.this;
                    djVar.av = !djVar.av;
                }
            }
        });
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(activity, i2, z) { // from class: com.bytedance.sdk.openadsdk.activity.single.dj.13
            @Override // androidx.recyclerview.widget.LinearLayoutManager
            public void calculateExtraLayoutSpace(@NonNull wp8 wp8Var, @NonNull int[] iArr) {
                super.calculateExtraLayoutSpace(wp8Var, iArr);
                int height = dj.this.lt.getHeight();
                iArr[0] = height;
                iArr[1] = height;
            }
        };
        this.fby = linearLayoutManager;
        recyclerView.setLayoutManager(linearLayoutManager);
        ycx ycxVar2 = new ycx(this, tnVar.szb());
        this.ul = ycxVar2;
        recyclerView.setAdapter(ycxVar2);
        if (!this.dc && !this.dv) {
            ycxVar2.ycx(wwx.ycx(activity, "tt_list_end_tip"));
        }
        if (z2) {
            new hj7().attachToRecyclerView(recyclerView);
        } else if (this.hf) {
            new com.bytedance.sdk.openadsdk.component.reward.view.ycx().attachToRecyclerView(recyclerView);
        }
        recyclerView.addOnScrollListener(new rp8() { // from class: com.bytedance.sdk.openadsdk.activity.single.dj.14
            private int lud;
            private final Rect sya = new Rect();
            private int dj = -1;

            /* JADX WARN: Code duplicated, block: B:22:0x006d  */
            /* JADX WARN: Code duplicated, block: B:24:0x007b  */
            /* JADX WARN: Code duplicated, block: B:26:0x0083  */
            /* JADX WARN: Code duplicated, block: B:29:0x008e  */
            /* JADX WARN: Code duplicated, block: B:37:0x0090 A[SYNTHETIC] */
            private void ycx() {
                int iDj2;
                View viewFindViewByPosition;
                c0 c0VarFindViewHolderForAdapterPosition;
                zb zbVar2;
                if (dj.this.thx && (iDj2 = dj.this.ul.dj()) != 0) {
                    int iFindFirstVisibleItemPosition = dj.this.fby.findFirstVisibleItemPosition();
                    int iFindLastVisibleItemPosition = dj.this.fby.findLastVisibleItemPosition();
                    if (iFindLastVisibleItemPosition % iDj2 > this.dj) {
                        for (int i3 = iFindFirstVisibleItemPosition; i3 <= iFindLastVisibleItemPosition; i3++) {
                            int i4 = i3 % iDj2;
                            if (i4 > this.dj) {
                                if ((i3 == iFindFirstVisibleItemPosition || i3 == iFindLastVisibleItemPosition) && (viewFindViewByPosition = dj.this.fby.findViewByPosition(i3)) != null) {
                                    this.sya.setEmpty();
                                    viewFindViewByPosition.getGlobalVisibleRect(this.sya);
                                    int height = viewFindViewByPosition.getHeight();
                                    if (height > 0 && (this.sya.height() * 1.0f) / height >= 0.5f) {
                                        c0VarFindViewHolderForAdapterPosition = dj.this.lt.findViewHolderForAdapterPosition(i3);
                                        if (c0VarFindViewHolderForAdapterPosition instanceof zb) {
                                            zbVar2 = (zb) c0VarFindViewHolderForAdapterPosition;
                                            if (zbVar2.sya != null) {
                                                zbVar2.sya.dqs();
                                            }
                                        }
                                        if (i4 > this.dj) {
                                            this.dj = i4;
                                        }
                                    }
                                } else {
                                    c0VarFindViewHolderForAdapterPosition = dj.this.lt.findViewHolderForAdapterPosition(i3);
                                    if (c0VarFindViewHolderForAdapterPosition instanceof zb) {
                                        zbVar2 = (zb) c0VarFindViewHolderForAdapterPosition;
                                        if (zbVar2.sya != null) {
                                            zbVar2.sya.dqs();
                                        }
                                    }
                                    if (i4 > this.dj) {
                                        this.dj = i4;
                                    }
                                }
                            }
                        }
                    }
                }
            }

            @Override // defpackage.rp8
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView2, int i3) {
                if (com.bytedance.sdk.component.utils.zb.ycx(activity)) {
                    return;
                }
                int iFindFirstCompletelyVisibleItemPosition = dj.this.fby.findFirstCompletelyVisibleItemPosition();
                dj.this.fby.findFirstVisibleItemPosition();
                int iFindLastVisibleItemPosition = dj.this.fby.findLastVisibleItemPosition();
                if (iFindFirstCompletelyVisibleItemPosition < 0) {
                    return;
                }
                if (i3 == 0 && iFindFirstCompletelyVisibleItemPosition != dj.this.rmf) {
                    boolean z3 = iFindFirstCompletelyVisibleItemPosition == dj.this.oby;
                    dj djVar = dj.this;
                    djVar.ycx(iFindFirstCompletelyVisibleItemPosition, djVar.yzp && z3);
                    if (dj.this.yzp && !z3 && dj.this.bhi) {
                        dj.this.yzp = false;
                    }
                    if (dj.this.lv != null) {
                        dj.this.lv.dj();
                        dj.this.lv = null;
                    }
                }
                if (i3 == 0) {
                    dj.this.oby = -1;
                }
                if (!dj.this.dc || dj.this.oty <= 0 || iFindLastVisibleItemPosition < dj.this.ul.ycx() - dj.this.oty) {
                    return;
                }
                dj.this.wwx();
            }

            @Override // defpackage.rp8
            public void onScrolled(@NonNull RecyclerView recyclerView2, int i3, int i4) {
                if (i4 == 0 || com.bytedance.sdk.component.utils.zb.ycx(activity)) {
                    return;
                }
                ycx();
                int iFindLastVisibleItemPosition = dj.this.fby.findLastVisibleItemPosition();
                if (i4 > 0 && dj.this.dc && dj.this.oty > 0 && iFindLastVisibleItemPosition >= dj.this.ul.ycx() - dj.this.oty) {
                    dj.this.wwx();
                }
                if (this.lud != iFindLastVisibleItemPosition) {
                    this.lud = iFindLastVisibleItemPosition;
                    if (!dj.this.wie.isEmpty() && dj.this.wie.contains(Integer.valueOf(iFindLastVisibleItemPosition))) {
                        dj.this.wie.remove(Integer.valueOf(iFindLastVisibleItemPosition));
                        c0 c0VarFindViewHolderForAdapterPosition = recyclerView2.findViewHolderForAdapterPosition(iFindLastVisibleItemPosition);
                        if (c0VarFindViewHolderForAdapterPosition instanceof zb) {
                            zb zbVar2 = (zb) c0VarFindViewHolderForAdapterPosition;
                            zbVar2.sya.lud(true);
                            zbVar2.sya.tru();
                            return;
                        }
                        return;
                    }
                    if (dj.this.uf) {
                        dj.this.uf = false;
                        c0 c0VarFindViewHolderForAdapterPosition2 = recyclerView2.findViewHolderForAdapterPosition(iFindLastVisibleItemPosition);
                        if (c0VarFindViewHolderForAdapterPosition2 instanceof zb) {
                            zb zbVar3 = (zb) c0VarFindViewHolderForAdapterPosition2;
                            if (zbVar3.sya != null) {
                                zbVar3.sya.lud(true);
                                zbVar3.sya.hf();
                            }
                        }
                    }
                }
            }
        });
        aeu();
        final int iThx = thx();
        recyclerView.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.dj.15
            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.component.utils.zb.ycx(activity)) {
                    return;
                }
                dj.this.ycx(iThx, true);
            }
        });
        PAGLogoView pAGLogoViewCreatePAGLogoViewByMaterial = PAGLogoView.createPAGLogoViewByMaterial(activity, tnVar);
        this.pmi = pAGLogoViewCreatePAGLogoViewByMaterial;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 83;
        layoutParams.leftMargin = dc.zb(activity, 16.0f);
        syaVar.addView(pAGLogoViewCreatePAGLogoViewByMaterial, layoutParams);
        pAGLogoViewCreatePAGLogoViewByMaterial.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.dj.16
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (com.bytedance.sdk.openadsdk.utils.zb.lud() && pmi.dj().av()) {
                    Context context = view.getContext();
                    tn tnVar2 = tnVar;
                    IABLandingPageActivity.ycx(context, tnVar2, tnVar2.lud());
                } else {
                    Context context2 = view.getContext();
                    tn tnVar3 = tnVar;
                    TTWebsiteActivity.ycx(context2, tnVar3, tnVar3.lud());
                }
            }
        });
        this.htf = com.bytedance.sdk.openadsdk.dv.lud.ycx("draw_feed_item_reuse", 0) == 1;
    }

    private void aeu() {
        oty otyVarEa;
        com.bytedance.sdk.openadsdk.core.model.ycx ycxVarDj = this.zb.dj();
        if (ycxVarDj == null || (otyVarEa = ycxVarDj.ea()) == null || TextUtils.isEmpty(otyVarEa.ul())) {
            return;
        }
        this.ifb = new com.bytedance.sdk.openadsdk.activity.single.lud(this.dj, this.zb, -1, 1, false, false, true);
    }

    private void av() {
        if (this.xym == null) {
            return;
        }
        new com.bytedance.sdk.openadsdk.core.ry.jw.ycx(this.ycx).ycx(this.xym, com.bytedance.sdk.openadsdk.core.jc.zb.sya.zb(), this.rl, new com.bytedance.sdk.openadsdk.core.ry.ul.dj() { // from class: com.bytedance.sdk.openadsdk.activity.single.dj.8
            @Override // com.bytedance.sdk.openadsdk.core.ry.ul.dj
            public void ycx(com.bytedance.adsdk.ugeno.zb.sya<View> syaVar) {
                View viewEa = syaVar.ea();
                ViewGroup viewGroup = (ViewGroup) viewEa.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(viewEa);
                }
                dj.this.hpv = viewEa;
                if (dj.this.sz != null) {
                    dj.this.sz.addView(viewEa, new FrameLayout.LayoutParams(-1, -1));
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ry.ul.dj
            public void ycx(int i2, String str) {
                dj.this.iq = true;
            }
        });
    }

    private void bhi() {
        if (this.yi || this.xym == null) {
            return;
        }
        this.jc.removeMessages(3);
        this.jc.sendEmptyMessageDelayed(3, ((long) this.wwx) * 1000);
    }

    private void dv() {
        yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.dj.4
            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.component.utils.zb.ycx(dj.this.ycx)) {
                    return;
                }
                dj.this.ry.set(false);
                boolean z = dj.this.dv;
                dj djVar = dj.this;
                if (!z) {
                    djVar.ul.ycx(wwx.ycx(pmi.ycx(), "tt_list_end_tip"));
                } else {
                    djVar.ul.ycx("");
                    dj.this.tn();
                }
            }
        });
    }

    private void hf() {
        FrameLayout frameLayout = this.sz;
        if (frameLayout == null) {
            return;
        }
        ViewParent parent = frameLayout.getParent();
        if (parent instanceof ViewGroup) {
            ((ViewGroup) parent).removeView(this.sz);
        }
        this.sz = null;
        fby fbyVar = this.aeu;
        if (fbyVar instanceof com.bytedance.sdk.openadsdk.activity.single.ycx) {
            ((com.bytedance.sdk.openadsdk.activity.single.ycx) fbyVar).av();
        }
        rmy();
        Message message = this.uz;
        if (message != null) {
            handleMessage(message);
            this.uz = null;
        }
    }

    private void kgy() {
        if (this.ur) {
            this.dqs = System.currentTimeMillis();
        }
        this.jc.removeMessages(1);
        lt ltVar = this.lv;
        if (ltVar != null) {
            ltVar.zb();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oty() {
        com.bytedance.sdk.openadsdk.activity.single.lud ludVar = this.ifb;
        if (ludVar == null || !ludVar.tn()) {
            this.dj.lt();
            return;
        }
        zb(this.ifb);
        this.ea.removeView(this.lt);
        this.jw.setVisibility(8);
        this.pmi.setVisibility(8);
    }

    private void rmf() {
        if (this.sz != null || this.xym == null || this.iq) {
            return;
        }
        this.yi = true;
        this.sz = new com.bytedance.sdk.openadsdk.core.lt.sya(this.ycx) { // from class: com.bytedance.sdk.openadsdk.activity.single.dj.9
            @Override // android.view.ViewGroup, android.view.View
            public boolean dispatchTouchEvent(MotionEvent motionEvent) {
                dj.this.jc.removeMessages(4);
                dj.this.jc.sendEmptyMessage(4);
                try {
                    return super.dispatchTouchEvent(motionEvent);
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "eO8/kRCQaN6PX8NwjR+hL178acRU", "X+c+hQKoas+0RcJehDS2LVX6", 1221);
                    return false;
                }
            }
        };
        View view = this.hpv;
        if (view != null && view.getParent() == null) {
            this.sz.addView(this.hpv, new FrameLayout.LayoutParams(-1, -1));
        }
        this.ea.addView(this.sz, new FrameLayout.LayoutParams(-1, -1));
        this.jc.sendEmptyMessageDelayed(4, ((long) this.tn) * 1000);
        fby fbyVar = this.aeu;
        if (fbyVar instanceof com.bytedance.sdk.openadsdk.activity.single.ycx) {
            ((com.bytedance.sdk.openadsdk.activity.single.ycx) fbyVar).bhi();
        }
        kgy();
    }

    private void rmy() {
        if (this.dqs != 0) {
            fby fbyVar = this.aeu;
            if (fbyVar != null && av.zb(fbyVar.lt)) {
                int iCurrentTimeMillis = this.rmy - ((int) ((System.currentTimeMillis() - this.dqs) / 1000));
                this.rmy = iCurrentTimeMillis;
                if (iCurrentTimeMillis < 0) {
                    this.rmy = 0;
                }
            }
            this.dqs = 0L;
        }
        if (this.rmy >= 0) {
            this.jc.removeMessages(1);
            this.jc.sendEmptyMessage(1);
        }
        lt ltVar = this.lv;
        if (ltVar != null) {
            ltVar.sya();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sya(fby fbyVar) {
        fby fbyVar2 = this.aeu;
        if (fbyVar != fbyVar2) {
            return;
        }
        if (this.yzp) {
            if (this.rmf < this.ul.ycx() - 1) {
                int i2 = this.rmf + 1;
                this.oby = i2;
                if (this.syc) {
                    this.lt.smoothScrollToPosition(i2);
                } else {
                    zb(i2);
                }
            } else {
                this.oby = 0;
                this.lt.scrollToPosition(0);
                this.lt.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.dj.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.bytedance.sdk.component.utils.zb.ycx(dj.this.ycx)) {
                            return;
                        }
                        dj djVar = dj.this;
                        djVar.ycx(djVar.oby, true);
                    }
                });
            }
        } else if (this.ui) {
            fbyVar2.sya();
        } else {
            fbyVar2.ifb();
        }
        this.lv = null;
        this.ui = false;
    }

    private int thx() {
        if (!this.dv || this.ul.sya() || this.ry.get() || this.dc) {
            return 0;
        }
        int iYcx = ycx(this.rmf, this.ul.dj(), 1073741823);
        this.ul.ycx(this.rmf, iYcx);
        if (this.rmf < 0) {
            this.lt.scrollToPosition(iYcx);
            return iYcx;
        }
        this.rmf = iYcx;
        return iYcx;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tn() {
        if (this.dc) {
            return;
        }
        if (this.dv) {
            thx();
        } else {
            yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.dj.18
                @Override // java.lang.Runnable
                public void run() {
                    if (com.bytedance.sdk.component.utils.zb.ycx(dj.this.ycx)) {
                        return;
                    }
                    dj.this.ul.ycx(wwx.ycx(pmi.ycx(), "tt_list_end_tip"));
                }
            });
        }
    }

    private void tru() {
        fby fbyVar;
        if (!this.ok || this.dj.dy() || (fbyVar = this.aeu) == null) {
            return;
        }
        fbyVar.bba();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wwx() {
        if (this.ry.compareAndSet(false, true)) {
            AdSlot adSlotQn = this.zb.qn();
            tru truVar = new tru();
            truVar.lt = true;
            if (this.zb.jp() != null || this.zb.nc() != null) {
                truVar.jw = 2;
            }
            truVar.ul = this.nji;
            this.ul.ycx(wwx.ycx(this.ycx, "tt_loading_more"));
            pmi.sya().ycx(adSlotQn, truVar, this.zb.tz(), new com.bytedance.sdk.openadsdk.core.wwx() { // from class: com.bytedance.sdk.openadsdk.activity.single.dj.17
                @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
                public void ycx(int i2, String str) {
                    dj.this.ycx(i2, str);
                }

                @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
                public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.sya syaVar) {
                    dj.this.ycx(ycxVar, syaVar);
                }
            });
        }
    }

    private boolean xz() {
        FrameLayout frameLayout = this.sz;
        return (frameLayout == null || frameLayout.getParent() == null) ? false : true;
    }

    private void zb(fby fbyVar) {
        ArrayList<fby> arrayListZb = this.ul.zb();
        int size = arrayListZb.size();
        int i2 = 0;
        while (i2 < size) {
            fby fbyVar2 = arrayListZb.get(i2);
            i2++;
            fby fbyVar3 = fbyVar2;
            if (fbyVar3 != fbyVar) {
                fbyVar3.ycx(this.aeu, fbyVar, this.xz);
            }
        }
        com.bytedance.sdk.openadsdk.activity.single.lud ludVar = this.ifb;
        if (ludVar != null && ludVar != fbyVar) {
            ludVar.ycx(this.aeu, fbyVar, this.xz);
        }
        fby fbyVar4 = this.aeu;
        this.aeu = fbyVar;
        if (fbyVar4 != null) {
            fbyVar4.ok = false;
            fbyVar4.xkz();
            fbyVar4.dj();
        }
        fbyVar.ok = true;
        fbyVar.zb(this.ycx, new com.bytedance.sdk.openadsdk.activity.single.zb.lud(1, null));
        com.bytedance.sdk.openadsdk.component.reward.view.fby fbyVarYcx = fbyVar.ycx();
        if (fbyVarYcx.getVisibility() != 0) {
            fbyVarYcx.setVisibility(0);
        }
        if (fbyVarYcx.getParent() == null) {
            this.ea.addView(fbyVarYcx, new FrameLayout.LayoutParams(-1, -1));
        }
        this.dj.zb(fbyVar);
        if (fbyVar.g_() != this.av) {
            fbyVar.ycx("card_sync");
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public boolean dj() {
        return this.ifb != null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void dy() {
        if (this.mp) {
            return;
        }
        this.mp = true;
        final long jElapsedRealtime = SystemClock.elapsedRealtime() - this.bba;
        long jCurrentTimeMillis = System.currentTimeMillis();
        tn tnVar = this.zb;
        com.bytedance.sdk.openadsdk.dj.sya.ycx(jCurrentTimeMillis, tnVar, tnVar.lud(), "first_ad_loaded", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.dj.10
            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
            public JSONObject zb() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("duration", jElapsedRealtime);
                    return jSONObject;
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "eO8/kRCQaN6PX8NwjR+hL178acRb", "XOs5sBuoQ9SPRA==", 1412);
                    return jSONObject;
                }
            }
        });
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message message) {
        if (this.duz) {
            this.uh.add(this.jc.obtainMessage(message.what, message.arg1, message.arg2, message.obj));
            return false;
        }
        int i2 = message.what;
        if (i2 == 1) {
            int i3 = this.rmy;
            if (i3 > 0) {
                if (i3 <= this.tru) {
                    tru();
                }
                int i4 = this.kgy;
                int i5 = (int) ((((double) (i4 - this.rmy)) * 100.0d) / ((double) i4));
                TopLayoutDislike2 topLayoutDislike2 = this.jw;
                StringBuilder sb = new StringBuilder();
                int i6 = this.rmy;
                this.rmy = i6 - 1;
                sb.append(i6);
                sb.append("s");
                topLayoutDislike2.setCountDownFor1InN(sb.toString(), i5);
                if (this.rmy >= 0) {
                    this.jc.removeMessages(message.what);
                    this.jc.sendEmptyMessageDelayed(message.what, 1000L);
                }
            } else {
                tru();
                boolean zDj = dj();
                TopLayoutDislike2 topLayoutDislike3 = this.jw;
                if (zDj) {
                    topLayoutDislike3.showSkipButton();
                } else {
                    topLayoutDislike3.showCloseButton();
                }
            }
        } else if (i2 == 3) {
            rmf();
        } else if (i2 == 4) {
            hf();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    /* JADX INFO: renamed from: htf, reason: merged with bridge method [inline-methods] */
    public com.bytedance.sdk.openadsdk.activity.single.ycx ry() {
        c0 c0VarFindViewHolderForAdapterPosition = this.lt.findViewHolderForAdapterPosition(this.rmf + 1);
        if (!(c0VarFindViewHolderForAdapterPosition instanceof zb)) {
            return null;
        }
        fby fbyVarYcx = ((zb) c0VarFindViewHolderForAdapterPosition).ycx();
        if (fbyVarYcx instanceof com.bytedance.sdk.openadsdk.activity.single.ycx) {
            return (com.bytedance.sdk.openadsdk.activity.single.ycx) fbyVarYcx;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public int jc() {
        return this.xkz.size();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public List<tn> syc() {
        return this.ul.lud();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void wie() {
        super.wie();
        this.ur = true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(Map<String, Object> map, fby fbyVar, float f, float f2) {
        Object jSONObject = map.get("pag_json_data");
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (jSONObject instanceof JSONObject) {
            try {
                com.bytedance.sdk.openadsdk.component.reward.view.fby fbyVarYcx = fbyVar.ycx();
                ((JSONObject) jSONObject).put(TJAdUnitConstants.String.WIDTH, fbyVarYcx.getWidth());
                ((JSONObject) jSONObject).put(TJAdUnitConstants.String.HEIGHT, fbyVarYcx.getHeight());
                int i2 = fbyVar.jc;
                ((JSONObject) jSONObject).put("click_feed_top", i2 == this.fby.findFirstVisibleItemPosition() ? 1 : 0);
                ((JSONObject) jSONObject).put("click_on_final", i2 == this.ul.dj() ? 1 : 0);
                ((JSONObject) jSONObject).put("click_countdown_remaining", this.rmy);
                ((JSONObject) jSONObject).put("click_user_remaining", i2 == this.rmf ? (SystemClock.elapsedRealtime() - this.zr) / 1000 : 0L);
                map.put("pag_json_data", jSONObject.toString());
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "eO8/kRCQaN6PX8NwjR+hL178", "VOAOmQq/YuKWT9lJ", 1447);
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public fby ea() {
        return this.aeu;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public int fby() {
        return this.rmy;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public boolean lud() {
        return this.av;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public com.bytedance.sdk.openadsdk.component.reward.top.sya ok() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void pmi() {
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void uh() {
    }

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.single.dj$dj, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class C0085dj {
        public String sya;
        public int ycx = 0;
        public tn zb;

        public C0085dj(tn tnVar) {
            this.zb = tnVar;
        }

        public C0085dj(String str) {
            this.sya = str;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class ycx extends q {
        private boolean dj;
        private boolean lud;
        private final dj sya;
        private final ArrayList<C0085dj> ycx = new ArrayList<>();
        private final ArrayList<fby> zb = new ArrayList<>();

        public ycx(dj djVar, List<tn> list) {
            this.sya = djVar;
            for (int i2 = 0; i2 < list.size(); i2++) {
                tn tnVar = list.get(i2);
                if (tnVar != null && djVar != null) {
                    tnVar.dwi(djVar.lud);
                }
                this.ycx.add(new C0085dj(tnVar));
            }
        }

        public int dj() {
            boolean z = this.dj;
            int size = this.ycx.size();
            return z ? size - 1 : size;
        }

        @Override // androidx.recyclerview.widget.q
        public int getItemCount() {
            if (this.lud) {
                return Integer.MAX_VALUE;
            }
            return this.ycx.size();
        }

        @Override // androidx.recyclerview.widget.q
        public int getItemViewType(int i2) {
            C0085dj c0085dj = this.ycx.get(i2 % this.ycx.size());
            if (c0085dj.ycx != 0) {
                return -1;
            }
            xz xzVarNc = c0085dj.zb.nc();
            if (xzVarNc == null) {
                return 1;
            }
            return (xzVarNc.ycx() + xzVarNc.zb()).hashCode();
        }

        public List<tn> lud() {
            ArrayList arrayList = new ArrayList();
            ArrayList<C0085dj> arrayList2 = this.ycx;
            int size = arrayList2.size();
            int i2 = 0;
            while (i2 < size) {
                C0085dj c0085dj = arrayList2.get(i2);
                i2++;
                C0085dj c0085dj2 = c0085dj;
                if (c0085dj2.ycx == 0) {
                    arrayList.add(c0085dj2.zb);
                }
            }
            return arrayList;
        }

        @Override // androidx.recyclerview.widget.q
        /* JADX INFO: renamed from: sya, reason: merged with bridge method [inline-methods] */
        public void onViewRecycled(@NonNull lud ludVar) {
            super.onViewRecycled(ludVar);
            if (ludVar instanceof zb) {
                zb zbVar = (zb) ludVar;
                com.bytedance.sdk.openadsdk.activity.single.ycx ycxVar = zbVar.sya;
                if (!this.sya.htf) {
                    ycx(zbVar, false);
                    return;
                }
                boolean zZb = zb(ycxVar);
                if (ycxVar != null) {
                    ycx(zbVar, zZb);
                }
            }
        }

        @Override // androidx.recyclerview.widget.q
        @NonNull
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public lud onCreateViewHolder(@NonNull ViewGroup viewGroup, int i2) {
            if (i2 == -1) {
                com.bytedance.sdk.openadsdk.core.lt.sya syaVar = new com.bytedance.sdk.openadsdk.core.lt.sya(viewGroup.getContext());
                syaVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                return new sya(syaVar);
            }
            com.bytedance.sdk.openadsdk.component.reward.view.zb zbVar = new com.bytedance.sdk.openadsdk.component.reward.view.zb(viewGroup.getContext(), this.sya.dy, this.sya.syc, dc.zb(viewGroup.getContext(), 10.0f));
            zbVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            return new zb(this, zbVar);
        }

        @Override // androidx.recyclerview.widget.q
        /* JADX INFO: renamed from: zb, reason: merged with bridge method [inline-methods] */
        public void onViewDetachedFromWindow(@NonNull lud ludVar) {
            com.bytedance.sdk.openadsdk.activity.single.ycx ycxVar;
            super.onViewDetachedFromWindow(ludVar);
            if (!(ludVar instanceof zb) || (ycxVar = ((zb) ludVar).sya) == null) {
                return;
            }
            ycxVar.dv().thx.xym();
        }

        private boolean zb(fby fbyVar) {
            return fbyVar != null && fbyVar.aeu();
        }

        public ArrayList<fby> zb() {
            return this.zb;
        }

        public boolean sya() {
            return this.lud;
        }

        @Override // androidx.recyclerview.widget.q
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public void onBindViewHolder(@NonNull lud ludVar, int i2) {
            if (i2 >= this.ycx.size()) {
                i2 %= this.ycx.size();
            }
            ludVar.ycx(this.sya, this.ycx.get(i2), i2);
        }

        @Override // androidx.recyclerview.widget.q
        /* JADX INFO: renamed from: ycx, reason: merged with bridge method [inline-methods] */
        public void onViewAttachedToWindow(@NonNull lud ludVar) {
            super.onViewAttachedToWindow(ludVar);
        }

        public int ycx() {
            int itemCount = getItemCount();
            return this.dj ? itemCount - 1 : itemCount;
        }

        public void ycx(String str) {
            int size = this.ycx.size();
            C0085dj c0085dj = size > 0 ? this.ycx.get(size - 1) : null;
            boolean zIsEmpty = TextUtils.isEmpty(str);
            if (c0085dj == null || c0085dj.ycx != 1) {
                if (zIsEmpty) {
                    return;
                }
                this.ycx.add(new C0085dj(str));
                notifyItemInserted(size);
                this.dj = true;
                return;
            }
            if (!zIsEmpty) {
                c0085dj.sya = str;
                notifyItemChanged(size - 1);
            } else {
                this.ycx.remove(c0085dj);
                notifyItemRemoved(size - 1);
                this.dj = false;
            }
        }

        public void ycx(fby fbyVar) {
            this.zb.add(fbyVar);
        }

        public void ycx(List<tn> list) {
            dj djVar;
            int size = this.ycx.size();
            if (this.dj) {
                size--;
            }
            for (int i2 = 0; i2 < list.size(); i2++) {
                tn tnVar = list.get(i2);
                if (tnVar != null && (djVar = this.sya) != null) {
                    tnVar.dwi(djVar.lud);
                }
                this.ycx.add(size + i2, new C0085dj(tnVar));
                tnVar.zq();
            }
            notifyItemRangeInserted(size, list.size());
        }

        public void ycx(int i2, int i3) {
            if (this.lud) {
                return;
            }
            this.lud = true;
            if (i2 < 0) {
                i2 = 0;
            }
            int size = this.ycx.size();
            notifyItemRangeInserted(size, (Integer.MAX_VALUE - i3) - (size - i2));
            notifyItemRangeInserted(0, i3 - i2);
        }

        public void ycx(zb zbVar, boolean z) {
            if (zbVar.sya == null) {
                return;
            }
            this.zb.remove(zbVar.sya);
            zbVar.ycx(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void sya() {
        super.sya();
        this.duz = true;
        fby fbyVar = this.aeu;
        if (fbyVar != null) {
            fbyVar.xkz();
        }
        kgy();
        this.ui = this.lv != null;
        this.jc.removeMessages(3);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void zb(Activity activity) {
        super.zb(activity);
        dc.zb(activity);
    }

    private void zb(int i2) {
        c0 c0VarFindViewHolderForAdapterPosition;
        int iFindFirstVisibleItemPosition = this.fby.findFirstVisibleItemPosition();
        int iFindLastVisibleItemPosition = this.fby.findLastVisibleItemPosition();
        if (i2 < iFindFirstVisibleItemPosition) {
            this.lt.smoothScrollToPosition(i2);
            return;
        }
        RecyclerView recyclerView = this.lt;
        if (i2 <= iFindLastVisibleItemPosition) {
            int i3 = i2 - iFindFirstVisibleItemPosition;
            int childCount = recyclerView.getChildCount();
            if (i3 <= 0 || i3 >= childCount || (c0VarFindViewHolderForAdapterPosition = this.lt.findViewHolderForAdapterPosition(i2 - 1)) == null) {
                return;
            }
            this.lt.smoothScrollBy(0, c0VarFindViewHolderForAdapterPosition.itemView.getBottom());
            return;
        }
        recyclerView.smoothScrollToPosition(this.oby);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void zb() {
        super.zb();
        int i2 = 0;
        this.duz = false;
        this.ur = false;
        fby fbyVar = this.aeu;
        if (fbyVar != null && !this.ui) {
            fbyVar.sya();
        }
        if (this.bba == 0) {
            this.bba = SystemClock.elapsedRealtime();
        }
        rmy();
        bhi();
        ArrayList<Message> arrayList = this.uh;
        int size = arrayList.size();
        while (i2 < size) {
            Message message = arrayList.get(i2);
            i2++;
            handleMessage(message);
        }
        this.uh.clear();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void zb(fby fbyVar, int i2) {
        fby fbyVar2 = this.aeu;
        if (fbyVar != fbyVar2) {
            return;
        }
        if (i2 == 2) {
            kgy();
            return;
        }
        if (i2 == 1) {
            if (xz()) {
                fby fbyVar3 = this.aeu;
                if (fbyVar3 instanceof com.bytedance.sdk.openadsdk.activity.single.ycx) {
                    ((com.bytedance.sdk.openadsdk.activity.single.ycx) fbyVar3).bhi();
                    return;
                }
                return;
            }
            rmy();
            return;
        }
        if (i2 == 3 || i2 == 4) {
            try {
                fbyVar2.dv().thx.xz();
            } catch (Throwable th) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "eO8/kRCQaN6PX8NwjR+hL178", "VeE5nAWlWcuBU9JPvwWhPF7NJZQNu2zD", 1352);
                htf.sya("CardsLayoutManager", th);
            }
        }
    }

    private static int ycx(int i2, int i3, int i4) {
        if (i2 < 0) {
            i2 = 0;
        }
        for (int i5 = 0; i5 < i3; i5++) {
            int i6 = i4 + i5;
            if (i6 % i3 == i2) {
                return i6;
            }
            int i7 = i4 - i5;
            if (i7 % i3 == i2) {
                return i7;
            }
        }
        return i4;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(Bundle bundle) {
        super.ycx(bundle);
        av();
        com.bytedance.sdk.openadsdk.tn.ycx.ycx.ycx(this.ycx, this.ea, com.bytedance.sdk.openadsdk.tn.ycx.ycx.ycx(this.zb.ac()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(int i2, String str) {
        this.dc = false;
        dv();
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class zb extends lud {
        private com.bytedance.sdk.openadsdk.activity.single.ycx sya;
        private final ycx ycx;
        private final com.bytedance.sdk.openadsdk.component.reward.view.zb zb;

        public zb(ycx ycxVar, @NonNull View view) {
            super(view);
            this.ycx = ycxVar;
            this.zb = (com.bytedance.sdk.openadsdk.component.reward.view.zb) view;
        }

        @Override // com.bytedance.sdk.openadsdk.activity.single.dj.lud
        public void ycx(dj djVar, C0085dj c0085dj, int i2) {
            int bindingAdapterPosition = getBindingAdapterPosition();
            Activity activity = djVar.ycx;
            if (com.bytedance.sdk.component.utils.zb.ycx(activity)) {
                return;
            }
            tn tnVar = c0085dj.zb;
            com.bytedance.sdk.openadsdk.activity.single.ycx ycxVar = this.sya;
            if (ycxVar != null) {
                if (ycx(ycxVar, tnVar)) {
                    this.sya.ycx(tnVar, bindingAdapterPosition, i2);
                } else {
                    this.ycx.ycx(this, false);
                }
            }
            com.bytedance.sdk.openadsdk.activity.single.zb zbVar = djVar.dj;
            if (this.sya == null) {
                this.sya = tnVar.um() ? new ul(zbVar, tnVar, bindingAdapterPosition, i2, false) : new com.bytedance.sdk.openadsdk.activity.single.lt(zbVar, tnVar, bindingAdapterPosition, i2, false);
            }
            com.bytedance.sdk.openadsdk.activity.single.zb.lud ludVar = new com.bytedance.sdk.openadsdk.activity.single.zb.lud(1, null);
            ludVar.dj = djVar.av;
            this.sya.zb(activity, ludVar);
            this.ycx.ycx(this.sya);
            com.bytedance.sdk.openadsdk.component.reward.view.fby fbyVarYcx = this.sya.ycx();
            if (fbyVarYcx == null) {
                return;
            }
            ViewParent parent = fbyVarYcx.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(fbyVarYcx);
            }
            if (!djVar.syc) {
                float fVb = tnVar.vb();
                com.bytedance.sdk.openadsdk.component.reward.view.zb zbVar2 = this.zb;
                if (fVb > 0.0f) {
                    zbVar2.setWidthAndHeightRatio(fVb);
                } else {
                    zbVar2.setWidthOrHeightInParentRatio(0.8f);
                }
            }
            this.zb.ycx(fbyVarYcx, new FrameLayout.LayoutParams(-1, -1));
            this.zb.setScene(this.sya);
        }

        public fby ycx() {
            return this.sya;
        }

        private boolean ycx(fby fbyVar, tn tnVar) {
            xz xzVarNc;
            if (fbyVar.aeu() && (xzVarNc = fbyVar.lt.nc()) != null) {
                xz xzVarNc2 = tnVar.nc();
                if (TextUtils.equals(xzVarNc.ycx(), xzVarNc2.ycx()) && TextUtils.equals(xzVarNc.zb(), xzVarNc2.zb()) && fbyVar.xz()) {
                    return true;
                }
            }
            return false;
        }

        public void ycx(boolean z) {
            com.bytedance.sdk.openadsdk.activity.single.ycx ycxVar = this.sya;
            if (ycxVar == null) {
                return;
            }
            ycxVar.lt(z);
            this.sya.uh();
            if (!z) {
                this.sya = null;
            }
            this.zb.ycx();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.sya syaVar) {
        this.dc = false;
        if (ycxVar.lud() != null && !ycxVar.lud().isEmpty()) {
            ycx(ycxVar);
            return;
        }
        syaVar.ycx(-3);
        syaVar.sya(1);
        com.bytedance.sdk.openadsdk.core.model.sya.ycx(syaVar);
        dv();
    }

    private void ycx(final com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        oty otyVarEa = ycxVar.ea();
        if (otyVarEa != null) {
            this.nji = otyVarEa.ok();
            this.dc = otyVarEa.ry();
        }
        if (!this.syc) {
            for (tn tnVar : ycxVar.lud()) {
                if (tnVar.ci() != null && tn.lud(tnVar)) {
                    com.bytedance.sdk.openadsdk.core.syc.ycx.zb zbVarLt = tn.lt(tnVar);
                    zbVarLt.ycx("material_meta", tnVar);
                    zbVarLt.ycx("ad_slot", tnVar.qn());
                    com.bytedance.sdk.openadsdk.core.syc.lud.ycx.ycx(zbVarLt, new com.bykv.vk.openvk.ycx.ycx.ycx.lud.zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.dj.2
                        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
                        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, int i2, String str) {
                        }

                        @Override // com.bykv.vk.openvk.ycx.ycx.ycx.lud.ycx.InterfaceC0043ycx
                        public void ycx(com.bykv.vk.openvk.ycx.ycx.ycx.sya.sya syaVar, int i2) {
                        }
                    });
                }
            }
        }
        yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.dj.3
            @Override // java.lang.Runnable
            public void run() {
                if (com.bytedance.sdk.component.utils.zb.ycx(dj.this.ycx)) {
                    return;
                }
                dj.this.ry.set(false);
                dj.this.ul.ycx("");
                dj.this.ul.ycx(ycxVar.lud());
                dj.this.tn();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(int i2, boolean z) {
        int i3;
        c0 c0VarFindViewHolderForAdapterPosition = this.lt.findViewHolderForAdapterPosition(i2);
        if (c0VarFindViewHolderForAdapterPosition == null || !(c0VarFindViewHolderForAdapterPosition instanceof zb) || (i3 = this.rmf) == i2) {
            return;
        }
        ycx(i3, i2, z);
        this.rmf = i2;
        this.zr = SystemClock.elapsedRealtime();
        fby fbyVarYcx = ((zb) c0VarFindViewHolderForAdapterPosition).ycx();
        if (fbyVarYcx == null) {
            return;
        }
        zb(fbyVarYcx);
        this.xkz.add(fbyVarYcx.lt.zr());
        if (this.dc && this.oty > 0 && this.rmf >= this.ul.ycx() - this.oty) {
            wwx();
        }
        com.bytedance.sdk.openadsdk.activity.single.ycx ycxVarRy = ry();
        if (ycxVarRy != null) {
            if (!this.syc && this.fby.findLastVisibleItemPosition() >= this.rmf + 1) {
                ycxVarRy.lud(true);
            }
            this.wie.add(Integer.valueOf(this.rmf + 1));
            ycxVarRy.hf();
            this.uf = false;
            return;
        }
        this.uf = true;
    }

    private void ycx(int i2, int i3, boolean z) {
        String str;
        if (i2 < 0 || i3 < 0 || i2 == i3) {
            return;
        }
        if (z) {
            str = "auto_down";
        } else {
            str = i3 > i2 ? "down" : "up";
        }
        final String str2 = str;
        final long jElapsedRealtime = (SystemClock.elapsedRealtime() - this.zr) / 1000;
        List<tn> listLud = this.ul.lud();
        final int size = i2 % listLud.size();
        final int size2 = i3 % listLud.size();
        tn tnVar = listLud.get(size);
        com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), tnVar, tnVar.lud(), "slide", new com.bytedance.sdk.openadsdk.dy.zb.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.dj.5
            @Override // com.bytedance.sdk.openadsdk.dy.zb.ycx, com.bytedance.sdk.openadsdk.dy.zb.zb
            public JSONObject ycx() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("from", size + 1);
                    jSONObject.put(TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_TO, size2 + 1);
                    jSONObject.put("direction", str2);
                    jSONObject.put("click_user_remaining", jElapsedRealtime);
                    return jSONObject;
                } catch (Exception e) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "eO8/kRCQaN6PX8NwjR+hL178acRQ", "XOs5pQK7Q9SPRPNcmBA=", 860);
                    return null;
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(final fby fbyVar, fby fbyVar2, com.bytedance.sdk.openadsdk.activity.single.zb.lud ludVar) {
        long jDj;
        if (fbyVar != this.aeu) {
            return;
        }
        if (fbyVar.oty() || av.zb(fbyVar.lt)) {
            jDj = 500;
        } else {
            hf hfVarLn = fbyVar.lt.ln();
            jDj = hfVarLn != null ? ((long) hfVarLn.dj()) * 1000 : 0L;
        }
        lt ltVar = this.lv;
        if (ltVar != null) {
            ltVar.dj();
        }
        lt ltVar2 = new lt(Math.max(500L, jDj)) { // from class: com.bytedance.sdk.openadsdk.activity.single.dj.6
            @Override // com.bytedance.sdk.openadsdk.activity.single.dj.lt
            public void ycx() {
                if (com.bytedance.sdk.component.utils.zb.ycx(dj.this.ycx)) {
                    return;
                }
                dj.this.sya(fbyVar);
            }
        };
        this.lv = ltVar2;
        ltVar2.lud();
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(boolean z) {
        super.ycx(z);
        fby fbyVar = this.aeu;
        if (fbyVar != null) {
            fbyVar.sya(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public boolean ycx(fby fbyVar, int i2) {
        com.bytedance.sdk.openadsdk.activity.single.lud ludVar = this.ifb;
        return ludVar != null && ludVar == fbyVar;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(View view) {
        super.ycx(view);
        if (view.getParent() != null) {
            return;
        }
        view.setVisibility(4);
        this.ea.addView(view, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(Activity activity) {
        super.ycx(activity);
        fby fbyVar = this.aeu;
        if (fbyVar != null) {
            fbyVar.zb(activity);
        }
        com.bytedance.sdk.openadsdk.activity.single.lud ludVar = this.ifb;
        if (ludVar != null) {
            ludVar.uh();
        }
        ArrayList<fby> arrayListZb = this.ul.zb();
        int size = arrayListZb.size();
        int i2 = 0;
        while (i2 < size) {
            fby fbyVar2 = arrayListZb.get(i2);
            i2++;
            fbyVar2.uh();
        }
        this.jc.removeCallbacksAndMessages(null);
        lt ltVar = this.lv;
        if (ltVar != null) {
            ltVar.dj();
            this.lv = null;
        }
        fby fbyVar3 = this.aeu;
        if (fbyVar3 == null || fbyVar3.wwx() || this.zb.oiz()) {
            return;
        }
        syc.zb().post(new com.bytedance.sdk.openadsdk.activity.single.zb.sya(this.zb));
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.sya
    public void ycx(int i2) {
    }
}
