package com.bytedance.sdk.openadsdk.component.reward.zb;

import android.app.Activity;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.datastore.preferences.protobuf.DescriptorProtos$Edition;
import com.bytedance.sdk.component.utils.htf;
import com.bytedance.sdk.openadsdk.component.reward.view.fby;
import com.bytedance.sdk.openadsdk.component.reward.ycx.ry;
import com.bytedance.sdk.openadsdk.core.model.pmi;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.bytedance.sdk.openadsdk.utils.wie;
import com.bytedance.sdk.openadsdk.utils.xkz;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ul extends zb {
    private String dy;
    private final int ry;
    private com.bytedance.sdk.openadsdk.component.reward.view.lt syc;
    private ViewGroup xkz;

    public ul(com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar) {
        super(zbVar);
        this.dy = "fullscreen_interstitial_ad";
        this.ry = this.zb.pk();
    }

    private void av() {
        pmi pmiVar;
        List<pmi> listCu = this.zb.cu();
        if (listCu == null || listCu.size() <= 0 || (pmiVar = listCu.get(0)) == null) {
            return;
        }
        try {
            int iZb = pmiVar.zb();
            int iSya = pmiVar.sya();
            if (iZb != 0 && iSya != 0) {
                this.syc.setRatio(iZb / iSya);
                return;
            }
            int i2 = this.ry;
            if (i2 == 33) {
                this.syc.setRatio(1.0f);
                return;
            }
            com.bytedance.sdk.openadsdk.component.reward.view.lt ltVar = this.syc;
            if (i2 == 3) {
                ltVar.setRatio(1.91f);
            } else {
                ltVar.setRatio(0.56f);
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCBbk4Xg==", "aes6lBG4T9KMRuNEnBSJJVrpKA==", "S/wilgaveu6NS9BYvhC0IVQ=", 135);
            htf.sya("TTAD.RFTI", e.getMessage());
        }
    }

    private void bhi() {
        if (this.xkz == null) {
            return;
        }
        ycx((View) this.syc);
    }

    private boolean rmf() {
        tn tnVar = this.zb;
        return tnVar != null && tnVar.aq() == 2;
    }

    private com.bytedance.sdk.openadsdk.thx.ycx.ycx.sya sya(tn tnVar) {
        if (tnVar.liq() == 4) {
            return new com.bytedance.sdk.openadsdk.thx.ycx.ycx.zb(com.bytedance.sdk.openadsdk.core.pmi.ycx(), this.dy);
        }
        return null;
    }

    private void tru() {
        FrameLayout frameLayout = new FrameLayout(this.ycx.yzp);
        this.xkz = frameLayout;
        frameLayout.setId(wie.ulm);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        this.xkz.setLayoutParams(layoutParams);
        View viewOk = this.ycx.kgy.ok();
        if (viewOk != null) {
            layoutParams.bottomMargin = viewOk.getHeight();
        }
        com.bytedance.sdk.openadsdk.component.reward.view.lt ltVar = new com.bytedance.sdk.openadsdk.component.reward.view.lt(this.ycx.yzp);
        this.syc = ltVar;
        ltVar.setId(wie.tpg);
        FrameLayout.LayoutParams layoutParams2 = this.ycx.zb.pvm() == 1 ? new FrameLayout.LayoutParams(-1, -2) : new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        this.syc.setLayoutParams(layoutParams2);
        this.xkz.addView(this.syc);
        bhi();
    }

    private void zb(tn tnVar) {
        if (tnVar == null || this.syc == null) {
            return;
        }
        av();
        ycx((ImageView) this.syc);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.zb
    public boolean dj() {
        return rmf();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.zb
    public void ea() {
        if (com.bytedance.sdk.openadsdk.core.model.htf.dj(this.ycx.zb) || com.bytedance.sdk.openadsdk.core.model.htf.fby(this.ycx.zb)) {
            ycx(true, false, true, 70);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.zb
    public void lt() {
        if (com.bytedance.sdk.openadsdk.core.model.htf.zb(this.zb)) {
            this.lt.sya(8);
        }
        this.fby.sya(false);
        this.fby.dj(false);
        int iAq = this.zb.aq();
        ry ryVar = this.fby;
        if (iAq == 2) {
            ryVar.ycx(false);
            this.lt.ul(8);
            return;
        }
        ryVar.ycx(this.zb.kfb());
        if (this.ycx.wr) {
            Message messageObtain = Message.obtain();
            messageObtain.what = DescriptorProtos$Edition.EDITION_LEGACY_VALUE;
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
            int iDwi = (int) (zbVar.thx.dwi() * 1000.0d);
            zbVar.fby = iDwi;
            messageObtain.arg1 = iDwi;
            this.ycx.nji.sendMessage(messageObtain);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.zb
    public boolean lud() {
        return rmf();
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.zb
    public void ycx(fby fbyVar) {
        xkz xkzVar;
        boolean zZb = com.bytedance.sdk.openadsdk.core.model.htf.zb(this.zb);
        tn tnVar = this.zb;
        if (zZb) {
            dj.ycx(fbyVar, tnVar);
            com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar = this.ycx;
            xkz xkzVar2 = zbVar.giw;
            if (xkzVar2 != null) {
                xkzVar2.ycx(zbVar, (long) (zbVar.thx.dwi() * 1000.0d));
                return;
            }
            return;
        }
        if (!com.bytedance.sdk.openadsdk.core.model.htf.dj(tnVar) && !com.bytedance.sdk.openadsdk.core.model.htf.fby(this.zb)) {
            super.ycx(fbyVar);
            return;
        }
        dj.zb(fbyVar, this.zb);
        com.bytedance.sdk.openadsdk.component.reward.ycx.zb zbVar2 = this.ycx;
        if (zbVar2.sg || (xkzVar = zbVar2.giw) == null) {
            return;
        }
        xkzVar.ycx(zbVar2, (long) (zbVar2.thx.dwi() * 1000.0d));
    }

    public void ycx(View view) {
        if (view == null || this.ycx.yzp == null || this.zb == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.sya.zb ycxVar = this.ea;
        if (ycxVar == null) {
            Activity activity = this.ycx.yzp;
            tn tnVar = this.zb;
            String str = this.dy;
            ycxVar = new com.bytedance.sdk.openadsdk.core.sya.ycx(activity, tnVar, str, oby.ycx(str));
            ycxVar.ycx(sya(this.zb));
            HashMap map = new HashMap();
            map.put("click_scence", 1);
            ycxVar.ycx(map);
        }
        Activity activity2 = this.ycx.yzp;
        if (activity2 != null) {
            ycxVar.ycx(activity2);
        }
        view.setOnTouchListener(ycxVar);
        view.setOnClickListener(ycxVar);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.zb.zb
    public void ycx(FrameLayout frameLayout) {
        try {
            tru();
            zb(this.zb);
            frameLayout.addView(this.xkz);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J7wpdLxVnCBbk4Xg==", "aes6lBG4T9KMRuNEnBSJJVrpKA==", "WecjkSK4", 200);
            Log.e("TTAD.RFTI", "bindAd: ", e);
        }
    }

    private void ycx(ImageView imageView) {
        List<pmi> listCu;
        pmi pmiVar;
        tn tnVar = this.zb;
        if (tnVar == null || (listCu = tnVar.cu()) == null || listCu.size() <= 0 || (pmiVar = listCu.get(0)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.jc.dj.ycx(listCu.get(0)).sya(1).ycx(com.bytedance.sdk.openadsdk.jc.sya.ycx(this.zb, pmiVar.ycx(), imageView));
    }

    public static boolean ycx(tn tnVar) {
        return !tn.lud(tnVar) && tnVar.oq() == 100.0f;
    }
}
