package com.bytedance.sdk.openadsdk.activity.single;

import android.R;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.sdk.component.utils.wwx;
import com.bytedance.sdk.openadsdk.common.TTAdDislikeToast;
import com.bytedance.sdk.openadsdk.common.uh;
import com.bytedance.sdk.openadsdk.core.av;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.wie;
import com.bytedance.sdk.openadsdk.utils.yzp;
import defpackage.lx2;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class TTHistoryActivity extends TTBaseActivity {
    private com.bytedance.sdk.openadsdk.core.lt.dj dj;
    private com.bytedance.sdk.openadsdk.core.lt.lud ea;
    private String fby;
    private com.bytedance.sdk.openadsdk.xkz.ycx.zb.zb jc;
    private String lt;
    private String lud;
    private FrameLayout ok;
    private com.bytedance.sdk.openadsdk.xkz.ycx.zb ry;
    private com.bytedance.sdk.openadsdk.core.lt.dj sya;
    private boolean syc;
    private String ul;
    private tn xkz;
    private com.bytedance.sdk.openadsdk.core.lt.sya zb;
    private ArrayList<com.bytedance.sdk.openadsdk.xkz.ycx.ycx> jw = new ArrayList<>();
    private final String dy = "is_new_style";
    int ycx = -1;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.activity.single.TTHistoryActivity$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class AnonymousClass7 implements com.bytedance.sdk.openadsdk.core.widget.zb.InterfaceC0123zb {
        final /* synthetic */ com.bytedance.sdk.openadsdk.core.widget.zb ycx;

        public AnonymousClass7(com.bytedance.sdk.openadsdk.core.widget.zb zbVar) {
            this.ycx = zbVar;
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.zb.InterfaceC0123zb
        public void ycx() {
            try {
                com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.ycx().ycx(new com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTHistoryActivity.7.1
                    @Override // com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.ycx
                    public void ycx() {
                        TTHistoryActivity.this.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTHistoryActivity.7.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                TTHistoryActivity.this.jw.clear();
                                if (com.bytedance.sdk.openadsdk.dv.lud.ycx("lp_iab_cookie", true)) {
                                    TTAdDislikeToast tTAdDislikeToast = new TTAdDislikeToast(TTHistoryActivity.this);
                                    ((FrameLayout) TTHistoryActivity.this.findViewById(R.id.content)).addView(tTAdDislikeToast);
                                    TTHistoryActivity tTHistoryActivity = TTHistoryActivity.this;
                                    tTAdDislikeToast.show(tTHistoryActivity.getString(wwx.zb(tTHistoryActivity, "tt_history_delete_successful")));
                                } else {
                                    TTHistoryActivity tTHistoryActivity2 = TTHistoryActivity.this;
                                    Toast.makeText(tTHistoryActivity2, tTHistoryActivity2.getString(wwx.zb(tTHistoryActivity2, "tt_history_delete_successful")), 0).show();
                                }
                                TTHistoryActivity.this.lud();
                            }
                        });
                        TTHistoryActivity.this.xkz = com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.ycx().sya();
                        if (TTHistoryActivity.this.xkz != null) {
                            com.bytedance.sdk.openadsdk.dj.sya.ycx(System.currentTimeMillis(), TTHistoryActivity.this.xkz, "landingpage", "iab_clear_history_all");
                        }
                    }

                    @Override // com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.ycx
                    public void ycx(Exception exc) {
                        exc.getMessage();
                    }
                });
            } catch (Exception e) {
                com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oFnBCoZtWZa9RJhQepPEKqeg==", "VOAdmhC1fc6WT/RRhRKr", 360);
                e.getMessage();
            }
            this.ycx.dismiss();
        }

        @Override // com.bytedance.sdk.openadsdk.core.widget.zb.InterfaceC0123zb
        public void zb() {
            this.ycx.dismiss();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lt() {
        com.bytedance.sdk.openadsdk.core.widget.zb zbVar = new com.bytedance.sdk.openadsdk.core.widget.zb(this);
        try {
            this.lud = getString(wwx.zb(this, "tt_history_confirm_maintitle"));
            this.lt = getString(wwx.zb(this, "tt_history_confirm_subtitle"));
            this.ul = getString(wwx.zb(this, "tt_history_cancel"));
            this.fby = getString(wwx.zb(this, "tt_history_delete"));
            zbVar.zb(this.lud).ycx(this.lt).sya(this.fby).dj(this.ul);
            zbVar.ycx(new AnonymousClass7(zbVar)).show();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oFnBCoZtWZa9RJhQepPEI=", "SOYigie5ZcKUT/NUjR2vLw==", 374);
            th.getMessage();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lud() {
        if (this.jw.isEmpty()) {
            com.bytedance.sdk.openadsdk.xkz.ycx.zb.zb zbVar = this.jc;
            if (zbVar != null) {
                zbVar.ycx();
                this.jc.setVisibility(0);
            }
            this.sya.setVisibility(8);
        } else {
            this.sya.setVisibility(0);
            this.ok.setVisibility(0);
            com.bytedance.sdk.openadsdk.xkz.ycx.zb.zb zbVar2 = this.jc;
            if (zbVar2 != null) {
                zbVar2.setVisibility(8);
            }
        }
        com.bytedance.sdk.openadsdk.xkz.ycx.zb zbVar3 = this.ry;
        if (zbVar3 != null) {
            zbVar3.ycx(this.jw);
        }
    }

    private void sya() {
        com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.ycx().ycx(new com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTHistoryActivity.5
            @Override // com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.zb
            public void ycx(List<com.bytedance.sdk.openadsdk.xkz.ycx.ycx> list) {
                if (list != null) {
                    TTHistoryActivity.this.jw.addAll(list);
                    TTHistoryActivity.this.runOnUiThread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTHistoryActivity.5.1
                        @Override // java.lang.Runnable
                        public void run() {
                            TTHistoryActivity.this.lud();
                        }
                    });
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(String str, final String str2, final int i2) {
        if (TextUtils.isEmpty(str) || i2 < 0) {
            finish();
        } else {
            com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.ycx().ycx(str, new com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.InterfaceC0149sya() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTHistoryActivity.4
                @Override // com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.InterfaceC0149sya
                public void ycx(final String str3) {
                    yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTHistoryActivity.4.1
                        @Override // java.lang.Runnable
                        public void run() {
                            int i3;
                            List<tn> listZb = com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.zb(str3);
                            tn tnVar = (listZb == null || (i3 = i2) < 0 || i3 >= listZb.size()) ? null : listZb.get(i2);
                            AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                            if (tnVar == null) {
                                TTHistoryActivity.this.finish();
                            } else {
                                IABLandingPageActivity.zb(TTHistoryActivity.this, tnVar, str2);
                            }
                        }
                    });
                }

                @Override // com.bytedance.sdk.openadsdk.xkz.ycx.ycx.sya.InterfaceC0149sya
                public void zb(String str3) {
                    yzp.ycx(new Runnable() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTHistoryActivity.4.2
                        @Override // java.lang.Runnable
                        public void run() {
                            TTHistoryActivity.this.finish();
                        }
                    });
                }
            });
        }
    }

    private View zb() {
        com.bytedance.sdk.openadsdk.core.lt.sya syaVar = new com.bytedance.sdk.openadsdk.core.lt.sya(this);
        if (Build.VERSION.SDK_INT >= 35) {
            syaVar.setFitsSystemWindows(true);
        }
        com.bytedance.sdk.openadsdk.core.lt.lud ludVar = new com.bytedance.sdk.openadsdk.core.lt.lud(this);
        this.ea = ludVar;
        ludVar.setOrientation(1);
        syaVar.addView(this.ea, new FrameLayout.LayoutParams(-1, -1));
        this.ea.setId(wie.ur);
        this.ea.setPadding(0, dc.zb(this, 12.0f), 0, 0);
        this.zb = new uh(this);
        this.ea.addView(this.zb, new LinearLayout.LayoutParams(-1, dc.zb(this, 44.0f)));
        FrameLayout frameLayout = new FrameLayout(this);
        this.ok = frameLayout;
        frameLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        RecyclerView recyclerView = new RecyclerView(this);
        recyclerView.setId(wie.wr);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        com.bytedance.sdk.openadsdk.xkz.ycx.zb zbVar = new com.bytedance.sdk.openadsdk.xkz.ycx.zb(this);
        this.ry = zbVar;
        recyclerView.setAdapter(zbVar);
        recyclerView.addItemDecoration(new lx2(this));
        this.ok.addView(recyclerView, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.xkz.ycx.zb.zb zbVar2 = new com.bytedance.sdk.openadsdk.xkz.ycx.zb.zb(this);
        this.jc = zbVar2;
        zbVar2.setId(wie.aq);
        this.ok.addView(this.jc, new FrameLayout.LayoutParams(-1, -1));
        this.ea.addView(this.ok);
        return syaVar;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity
    public boolean a_() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.activity.single.TTBaseActivity, android.app.Activity
    @SuppressLint({"ClickableViewAccessibility"})
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (!syc.lud()) {
            finish();
            return;
        }
        try {
            pmi.zb(this);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oFnBCoZtWZa9RJhQepPEI=", "VOAOhwa9fcI=", 95);
        }
        try {
            setContentView(zb());
            Intent intent = getIntent();
            this.syc = intent.getBooleanExtra("is_new_style", false);
            this.xkz = av.ycx().ycx(av.ycx(intent));
            if (bundle != null) {
                try {
                    int i2 = bundle.getInt("meta_index", -1);
                    this.ycx = i2;
                    if (i2 >= 0) {
                        this.xkz = av.ycx().ycx(this.ycx);
                    }
                } catch (Throwable th2) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th2, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oFnBCoZtWZa9RJhQepPEI=", "VOAOhwa9fcI=", 113);
                }
            }
            com.bytedance.sdk.openadsdk.component.reward.ycx.uh.zb(this, 3);
            this.sya = (com.bytedance.sdk.openadsdk.core.lt.dj) this.zb.findViewById(wie.sg);
            this.dj = (com.bytedance.sdk.openadsdk.core.lt.dj) this.zb.findViewById(520093720);
            this.jc.findViewById(wie.aq);
            this.sya.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTHistoryActivity.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTHistoryActivity.this.ycx(view);
                }
            });
            this.dj.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTHistoryActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TTHistoryActivity.this.finish();
                }
            });
            com.bytedance.sdk.openadsdk.xkz.ycx.zb zbVar = this.ry;
            if (zbVar != null) {
                zbVar.ycx(new com.bytedance.sdk.openadsdk.xkz.ycx.zb.InterfaceC0150zb() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTHistoryActivity.3
                    @Override // com.bytedance.sdk.openadsdk.xkz.ycx.zb.InterfaceC0150zb
                    public void ycx(com.bytedance.sdk.openadsdk.xkz.ycx.ycx ycxVar) {
                        boolean z = TTHistoryActivity.this.syc;
                        TTHistoryActivity tTHistoryActivity = TTHistoryActivity.this;
                        if (z) {
                            tTHistoryActivity.ycx(ycxVar.ul(), ycxVar.lud(), ycxVar.zb());
                        } else {
                            TTHistoryLandingPageActivity.ycx(tTHistoryActivity, ycxVar.ul(), ycxVar.lud(), ycxVar.zb());
                        }
                        TTHistoryActivity.this.finish();
                    }
                });
            }
            sya();
            lud();
        } catch (Throwable th3) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th3, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oFnBCoZtWZa9RJhQepPEI=", "VOAOhwa9fcI=", 99);
            finish();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        if (bundle == null) {
            bundle = new Bundle();
        }
        try {
            int iYcx = this.xkz != null ? av.ycx().ycx(this.xkz) : -1;
            this.ycx = iYcx;
            bundle.putInt("meta_index", iYcx);
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE40StCFN5zmMTa9gyYdG0g==", "b9oFnBCoZtWZa9RJhQepPEI=", "VOAelBW5QMmTXtZTjxSTPFr6KA==", 388);
        }
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.Activity
    public void onStart() {
        super.onStart();
        if (this.ycx >= 0) {
            av.ycx().sya(this.ycx);
            this.ycx = -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(View view) {
        final com.bytedance.sdk.openadsdk.xkz.ycx.zb.ycx ycxVar = new com.bytedance.sdk.openadsdk.xkz.ycx.zb.ycx(this);
        ycxVar.setOnMenuItemClickListener(new com.bytedance.sdk.openadsdk.xkz.ycx.zb.ycx.InterfaceC0151ycx() { // from class: com.bytedance.sdk.openadsdk.activity.single.TTHistoryActivity.6
            @Override // com.bytedance.sdk.openadsdk.xkz.ycx.zb.ycx.InterfaceC0151ycx
            public void ycx() {
                TTHistoryActivity.this.lt();
                ycxVar.ycx();
            }

            @Override // com.bytedance.sdk.openadsdk.xkz.ycx.zb.ycx.InterfaceC0151ycx
            public void zb() {
                ycxVar.ycx();
            }
        });
        ycxVar.ycx(view);
    }
}
