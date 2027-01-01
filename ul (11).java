package com.bytedance.sdk.openadsdk.component;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.tru;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.api.open.PAGAppOpenAdLoadListener;
import com.bytedance.sdk.openadsdk.core.jw;
import com.bytedance.sdk.openadsdk.core.model.aeu;
import com.bytedance.sdk.openadsdk.core.pmi;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.core.tn;
import com.bytedance.sdk.openadsdk.core.wwx;
import com.bytedance.sdk.openadsdk.utils.dwi;
import com.bytedance.sdk.openadsdk.utils.yzp;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul implements tru.ycx {
    private boolean ea;
    private int fby;
    private AdSlot lt;
    private final lt sya;
    private PAGAppOpenAdLoadListener ul;
    private final Context ycx;
    private final tn<com.bytedance.sdk.openadsdk.dj.ycx> zb;
    private final AtomicBoolean dj = new AtomicBoolean(false);
    private int lud = 0;
    private volatile int jw = 0;
    private final aeu jc = new aeu();

    public ul(Context context) {
        if (context != null) {
            this.ycx = context.getApplicationContext();
        } else {
            this.ycx = pmi.ycx();
        }
        this.zb = pmi.sya();
        this.sya = lt.ycx(this.ycx);
    }

    private void sya(final AdSlot adSlot) {
        final dwi dwiVarZb = dwi.zb();
        com.bytedance.sdk.openadsdk.core.model.tru truVar = new com.bytedance.sdk.openadsdk.core.model.tru();
        truVar.ea = this.jc;
        truVar.dj = 1;
        truVar.jw = 2;
        this.zb.ycx(adSlot, truVar, 3, new wwx() { // from class: com.bytedance.sdk.openadsdk.component.ul.1
            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.sya syaVar) {
                com.bytedance.sdk.openadsdk.core.model.tn tnVar;
                if (ycxVar != null && ycxVar.lud() != null && !ycxVar.lud().isEmpty() && (tnVar = ycxVar.lud().get(0)) != null) {
                    ul.this.ycx(tnVar);
                }
                ul.this.ycx(ycxVar, syaVar, adSlot, dwiVarZb);
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(int i2, String str) {
                ul.this.jw = 3;
                ul.this.ycx(new com.bytedance.sdk.openadsdk.component.lud.sya(2, 100, i2, str));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(final com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.sya syaVar, AdSlot adSlot, dwi dwiVar) {
        this.jw = 2;
        if (ycxVar == null || ycxVar.lud() == null || ycxVar.lud().size() == 0) {
            this.jw = 3;
            ycx(new com.bytedance.sdk.openadsdk.component.lud.sya(2, 100, Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, jw.ycx(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)));
            syaVar.ycx(-3);
            syaVar.sya(3);
            com.bytedance.sdk.openadsdk.core.model.sya.ycx(syaVar);
            return;
        }
        final com.bytedance.sdk.openadsdk.core.model.tn tnVar = ycxVar.lud().get(0);
        long jUi = tnVar.ui();
        aeu aeuVar = this.jc;
        aeuVar.zb = jUi;
        tnVar.dj(aeuVar.jc());
        boolean zUl = com.bytedance.sdk.openadsdk.core.model.tn.ul(tnVar);
        if (tnVar.aeu()) {
            ycx(new com.bytedance.sdk.openadsdk.component.lud.sya(1, 100, tnVar, ycxVar));
            return;
        }
        if (zUl || tnVar.oiz()) {
            ycx(new com.bytedance.sdk.openadsdk.component.lud.sya(1, 100, tnVar, ycxVar));
            if (com.bytedance.sdk.openadsdk.core.model.tn.lud(tnVar)) {
                ycx(tnVar, adSlot, false, ycxVar);
                return;
            } else {
                ycx(tnVar, false, ycxVar);
                return;
            }
        }
        if (!com.bytedance.sdk.openadsdk.core.model.tn.lud(tnVar)) {
            aeu aeuVar2 = this.jc;
            aeuVar2.zb = -1L;
            aeuVar2.ycx(3);
            ycx(new com.bytedance.sdk.openadsdk.component.lud.sya(1, 100, tnVar, ycxVar));
            ycx(tnVar, false, ycxVar);
            return;
        }
        boolean zLt = com.bytedance.sdk.openadsdk.component.ul.ycx.lt();
        aeu aeuVar3 = this.jc;
        if (zLt) {
            aeuVar3.zb = -1L;
            aeuVar3.ycx(3);
            ycx(new com.bytedance.sdk.openadsdk.component.lud.sya(1, 100, tnVar, ycxVar));
            ycx(tnVar, adSlot, false, ycxVar);
            return;
        }
        ycx(tnVar, adSlot, !aeuVar3.ycx, ycxVar);
        if (this.jc.ycx) {
            com.bytedance.sdk.openadsdk.dy.dj.ycx(tnVar, dwiVar.dj());
            if (jUi != 0) {
                syc.zb().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.component.ul.2
                    @Override // java.lang.Runnable
                    public void run() {
                        ul.this.jc.ycx(2);
                        ul.this.ycx(new com.bytedance.sdk.openadsdk.component.lud.sya(1, 100, tnVar, ycxVar));
                    }
                }, jUi);
            } else {
                this.jc.ycx(2);
                ycx(new com.bytedance.sdk.openadsdk.component.lud.sya(1, 100, tnVar, ycxVar));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zb() {
        final dwi dwiVarZb = dwi.zb();
        com.bytedance.sdk.openadsdk.core.model.tru truVar = new com.bytedance.sdk.openadsdk.core.model.tru();
        truVar.ea = this.jc;
        truVar.dj = 1;
        truVar.jw = 2;
        this.jw = 1;
        this.zb.ycx(this.lt, truVar, 3, new wwx() { // from class: com.bytedance.sdk.openadsdk.component.ul.4
            boolean ycx = false;

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.thx
            public boolean ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) throws Throwable {
                com.bytedance.sdk.openadsdk.core.model.tn tnVarUl;
                if (ycxVar != null && ycxVar.lt() && (tnVarUl = ycxVar.ul()) != null) {
                    boolean zLud = com.bytedance.sdk.openadsdk.core.model.tn.lud(tnVarUl);
                    if (tnVarUl.aeu() || !zLud || com.bytedance.sdk.openadsdk.component.ul.ycx.lt() || !TextUtils.isEmpty(ul.this.sya.ycx(tnVarUl))) {
                        this.ycx = !ul.this.sya.zb(tnVarUl.qn());
                    } else {
                        this.ycx = false;
                        com.bytedance.sdk.openadsdk.component.dj.zb.zb(ycxVar.ul());
                    }
                    com.bytedance.sdk.openadsdk.core.xkz.sya.dj.ycx(tnVarUl);
                }
                return this.ycx;
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.thx
            public String ycx() {
                if (!com.bytedance.sdk.openadsdk.component.ul.ycx.lud()) {
                    return ul.this.sya.sya(ul.this.lud);
                }
                com.bytedance.sdk.openadsdk.component.lud.zb zbVarYcx = com.bytedance.sdk.openadsdk.common.pmi.ycx().ycx(ul.this.lt);
                if (zbVarYcx == null) {
                    return null;
                }
                ul.this.lt.setCacheTime(zbVarYcx.dj());
                return zbVarYcx.zb();
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(int i2, String str) {
                ul.this.jw = 3;
                ul.this.ycx(new com.bytedance.sdk.openadsdk.component.lud.sya(2, 100, i2, str));
            }

            @Override // com.bytedance.sdk.openadsdk.core.wwx, com.bytedance.sdk.openadsdk.core.tn.ycx
            public void ycx(com.bytedance.sdk.openadsdk.core.model.ycx ycxVar, com.bytedance.sdk.openadsdk.core.model.sya syaVar) {
                com.bytedance.sdk.openadsdk.core.model.tn tnVarUl;
                if (ycxVar == null || (tnVarUl = ycxVar.ul()) == null) {
                    return;
                }
                ul.this.ycx(tnVarUl);
                tnVarUl.dj(ul.this.jc.jc());
                boolean z = this.ycx;
                ul ulVar = ul.this;
                if (z) {
                    ulVar.sya.ycx(tnVarUl.qn(), tnVarUl.ac());
                    ul.this.ycx(new com.bytedance.sdk.openadsdk.component.lud.sya(1, 101, tnVarUl, (com.bytedance.sdk.openadsdk.core.model.ycx) null));
                } else {
                    ulVar.ycx(ycxVar, syaVar, ulVar.lt, dwiVarZb);
                }
            }
        });
    }

    private void zb(@NonNull AdSlot adSlot) {
        this.jw = 1;
        sya(adSlot);
    }

    public static ul ycx(Context context) {
        return new ul(context);
    }

    public void ycx(@NonNull AdSlot adSlot, com.bytedance.sdk.openadsdk.common.ul ulVar, int i2) {
        if (ulVar == null) {
            return;
        }
        if (i2 <= 0) {
            i2 = com.bytedance.sdk.openadsdk.component.ul.ycx.ul();
        }
        this.lt = adSlot;
        adSlot.setCacheScene(0);
        this.jc.ycx = !TextUtils.isEmpty(this.lt.getBidAdm());
        if (ulVar instanceof PAGAppOpenAdLoadListener) {
            this.ul = (PAGAppOpenAdLoadListener) ulVar;
        }
        this.lud = ycx(this.lt);
        this.fby = i2;
        this.jc.ycx(dwi.zb());
        this.jc.zb(com.bytedance.sdk.openadsdk.component.ul.ycx.zb());
        this.jc.zb(com.bytedance.sdk.openadsdk.component.ul.ycx.sya());
        if (this.jc.ycx) {
            zb(this.lt);
        } else {
            new tru(syc.zb().getLooper(), this).sendEmptyMessageDelayed(1, i2);
            ycx();
        }
    }

    private void ycx() {
        yzp.sya((Runnable) new com.bytedance.sdk.component.fby.zb.sya("tryGetAppOpenAdFromCache") { // from class: com.bytedance.sdk.openadsdk.component.ul.3
            @Override // java.lang.Runnable
            public void run() {
                ul.this.zb();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(com.bytedance.sdk.openadsdk.core.model.tn tnVar) {
        if (tnVar.pj()) {
            com.bytedance.sdk.openadsdk.xkz.sya.ycx().ycx(tnVar);
        }
    }

    private void ycx(@NonNull final com.bytedance.sdk.openadsdk.core.model.tn tnVar, AdSlot adSlot, final boolean z, final com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        this.sya.ycx(tnVar, adSlot, this.jc, new lt.zb() { // from class: com.bytedance.sdk.openadsdk.component.ul.5
            @Override // com.bytedance.sdk.openadsdk.component.lt.zb
            public void ycx() {
                if (z) {
                    ul.this.jw = 4;
                    com.bytedance.sdk.openadsdk.component.lud.sya syaVar = new com.bytedance.sdk.openadsdk.component.lud.sya(1, 100, tnVar, ycxVar);
                    syaVar.ycx(true);
                    ul.this.ycx(syaVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.lt.zb
            public void ycx(int i2, String str) {
                if (z) {
                    ul.this.jw = 5;
                    ul.this.ycx(new com.bytedance.sdk.openadsdk.component.lud.sya(2, 100, 10003, jw.ycx(10003)));
                }
            }
        });
    }

    private void ycx(@NonNull final com.bytedance.sdk.openadsdk.core.model.tn tnVar, final boolean z, final com.bytedance.sdk.openadsdk.core.model.ycx ycxVar) {
        this.sya.ycx(tnVar, this.jc, new lt.ycx() { // from class: com.bytedance.sdk.openadsdk.component.ul.6
            @Override // com.bytedance.sdk.openadsdk.component.lt.ycx
            public void ycx(com.bytedance.sdk.openadsdk.htf.ycx.zb zbVar) {
                if (z) {
                    ul.this.jw = 4;
                    com.bytedance.sdk.openadsdk.component.lud.sya syaVar = new com.bytedance.sdk.openadsdk.component.lud.sya(1, 100, tnVar, ycxVar);
                    syaVar.ycx(true);
                    ul.this.ycx(syaVar);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.component.lt.ycx
            public void ycx() {
                if (z) {
                    ul.this.jw = 5;
                    ul.this.ycx(new com.bytedance.sdk.openadsdk.component.lud.sya(2, 100, 10003, jw.ycx(10003)));
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ycx(com.bytedance.sdk.openadsdk.component.lud.sya syaVar) {
        int iZb = syaVar.zb();
        int iSya = syaVar.sya();
        com.bytedance.sdk.openadsdk.component.dj.zb.ycx(this.jc, iSya, iZb);
        if (!this.dj.compareAndSet(false, true)) {
            if (iZb == 1 && iSya == 100 && !this.jc.ycx) {
                lt.ycx(pmi.ycx()).ycx(new com.bytedance.sdk.openadsdk.component.lud.ycx(this.lud, syaVar.dj(), syaVar.ycx()));
                if (this.ea) {
                    return;
                }
                com.bytedance.sdk.openadsdk.component.dj.zb.ycx(syaVar.dj(), 1, this.jc);
                return;
            }
            return;
        }
        if (iZb != 1) {
            if (iZb == 2 || iZb == 3) {
                PAGAppOpenAdLoadListener pAGAppOpenAdLoadListener = this.ul;
                if (pAGAppOpenAdLoadListener != null) {
                    pAGAppOpenAdLoadListener.onError(syaVar.lud(), syaVar.lt());
                }
                if (iZb == 3) {
                    com.bytedance.sdk.openadsdk.component.dj.zb.ycx(this.jw, this.fby, this.jc);
                    return;
                }
                return;
            }
            return;
        }
        if (iSya == 100 && !this.jc.ycx) {
            this.sya.ycx(new com.bytedance.sdk.openadsdk.component.lud.ycx(this.lud, syaVar.dj(), syaVar.ycx()));
        }
        if (this.ul != null) {
            this.ul.onAdLoaded(new dj(this.ycx, syaVar.dj(), iSya == 101, this.lt));
        }
        if (iSya == 101) {
            com.bytedance.sdk.openadsdk.component.dj.zb.ycx(syaVar.dj(), this.jc.ycx().dj());
        } else if (iSya == 100) {
            com.bytedance.sdk.openadsdk.component.dj.zb.ycx(syaVar.dj(), 0, this.jc);
            this.ea = true;
        }
    }

    public int ycx(@NonNull AdSlot adSlot) {
        try {
            return Integer.parseInt(adSlot.getCodeId());
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibFw==", "b9oMhROTecKOa9NxgxCkBVrgLJIGrg==", "WOYolgidZ8OnT8N+gxWlAV/IP5oOnW30jEXD", 458);
            return 0;
        }
    }

    @Override // com.bytedance.sdk.component.utils.tru.ycx
    public void ycx(Message message) {
        if (message.what != 1 || this.dj.get()) {
            return;
        }
        ycx(new com.bytedance.sdk.openadsdk.component.lud.sya(3, 102, 10002, jw.ycx(10002)));
    }
}
