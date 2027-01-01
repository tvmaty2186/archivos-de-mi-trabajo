package com.bytedance.sdk.openadsdk.core.jc;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.single.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.rmf;
import com.bytedance.sdk.openadsdk.utils.dc;
import com.bytedance.sdk.openadsdk.utils.oby;
import com.vungle.ads.internal.protos.Sdk;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class ycx extends com.bytedance.sdk.openadsdk.core.lt.sya {
    protected com.bytedance.sdk.openadsdk.sya.sya dj;
    protected String ea;
    protected int fby;
    protected boolean jc;
    protected boolean jw;
    protected String lt;
    protected TTDislikeDialogAbstract lud;
    protected com.bytedance.sdk.openadsdk.core.model.tn sya;
    protected int ul;
    private com.bytedance.sdk.openadsdk.dj.ul ycx;
    protected Context zb;

    public ycx(@NonNull Context context) {
        super(context);
        this.lt = "embeded_ad";
        this.jw = true;
        this.jc = true;
        setTag("tt_express_backup_fl_tag_26");
    }

    public String getDescription() {
        boolean zIsEmpty = TextUtils.isEmpty(this.sya.spv());
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.sya;
        if (zIsEmpty) {
            return !TextUtils.isEmpty(tnVar.xh()) ? this.sya.xh() : "";
        }
        return tnVar.spv();
    }

    public String getNameOrSource() {
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.sya;
        if (tnVar == null) {
            return "";
        }
        if (tnVar.znc() == null || TextUtils.isEmpty(this.sya.znc().zb())) {
            return !TextUtils.isEmpty(this.sya.sp()) ? this.sya.sp() : "";
        }
        return this.sya.znc().zb();
    }

    public float getRealHeight() {
        return dc.sya(this.zb, this.fby);
    }

    public float getRealWidth() {
        return dc.sya(this.zb, this.ul);
    }

    @Override // android.view.View
    public Object getTag() {
        return "tt_express_backup_fl_tag_26";
    }

    public String getTitle() {
        if (this.sya.znc() != null && !TextUtils.isEmpty(this.sya.znc().zb())) {
            return this.sya.znc().zb();
        }
        boolean zIsEmpty = TextUtils.isEmpty(this.sya.sp());
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.sya;
        if (zIsEmpty) {
            return !TextUtils.isEmpty(tnVar.spv()) ? this.sya.spv() : "";
        }
        return tnVar.sp();
    }

    public com.bytedance.sdk.openadsdk.core.syc.zb.lt getVideoView() {
        com.bytedance.sdk.openadsdk.core.syc.zb.lt ltVar;
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.sya;
        if (tnVar != null && this.zb != null) {
            if (com.bytedance.sdk.openadsdk.core.model.tn.lud(tnVar)) {
                try {
                    ltVar = new com.bytedance.sdk.openadsdk.core.syc.zb.lt(this.zb, this.sya, this.lt, true, false, this.ycx);
                    ltVar.setVideoCacheUrl(this.ea);
                    ltVar.setControllerStatusCallBack(new com.bytedance.sdk.openadsdk.core.syc.zb.lt.zb() { // from class: com.bytedance.sdk.openadsdk.core.jc.ycx.2
                        @Override // com.bytedance.sdk.openadsdk.core.syc.zb.lt.zb
                        public void ycx(boolean z, long j, long j2, long j3, boolean z2) {
                        }
                    });
                    ltVar.setIsAutoPlay(this.jw);
                    ltVar.ycx(this.jc, "bannerGetVideoView");
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V4CyBCqpswphaxVifAg==", "ee8unhasX86FXQ==", "XOs5owq4bMi2Q9JK", Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE);
                    ltVar = null;
                }
            } else {
                ltVar = null;
            }
            if (com.bytedance.sdk.openadsdk.core.model.tn.lud(this.sya) && ltVar != null && ltVar.ycx(0L, true, false)) {
                return ltVar;
            }
        }
        return null;
    }

    public void setDislikeInner(rmf rmfVar) {
        if (rmfVar instanceof com.bytedance.sdk.openadsdk.sya.sya) {
            this.dj = (com.bytedance.sdk.openadsdk.sya.sya) rmfVar;
        }
    }

    public void setDislikeOuter(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        com.bytedance.sdk.openadsdk.core.model.tn tnVar;
        if (tTDislikeDialogAbstract != null && (tnVar = this.sya) != null) {
            tTDislikeDialogAbstract.setMaterialMeta(tnVar.pks(), this.sya.hti());
        }
        this.lud = tTDislikeDialogAbstract;
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag("tt_express_backup_fl_tag_26");
    }

    public abstract void ycx(View view, int i2, com.bytedance.sdk.openadsdk.core.model.dy dyVar);

    public void ycx(View view, boolean z) {
        com.bytedance.sdk.openadsdk.core.sya.zb zbVar;
        if (view == null) {
            return;
        }
        if (z) {
            Context context = this.zb;
            com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.sya;
            String str = this.lt;
            zbVar = new com.bytedance.sdk.openadsdk.core.sya.ycx(context, tnVar, str, oby.ycx(str));
        } else {
            Context context2 = this.zb;
            com.bytedance.sdk.openadsdk.core.model.tn tnVar2 = this.sya;
            String str2 = this.lt;
            zbVar = new com.bytedance.sdk.openadsdk.core.sya.zb(context2, tnVar2, str2, oby.ycx(str2));
        }
        view.setOnTouchListener(zbVar);
        view.setOnClickListener(zbVar);
        zbVar.ycx(new zb() { // from class: com.bytedance.sdk.openadsdk.core.jc.ycx.1
            @Override // com.bytedance.sdk.openadsdk.core.jc.zb
            public void ycx(View view2, int i2, com.bytedance.sdk.openadsdk.core.model.dy dyVar) {
                ycx.this.ycx(view2, i2, dyVar);
            }
        });
    }

    public void ycx() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.lud;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.sya.sya syaVar = this.dj;
        if (syaVar != null) {
            syaVar.ycx();
        } else {
            TTDelegateActivity.ycx(this.sya, (String) null);
        }
    }

    public void ycx(View view) {
        com.bytedance.sdk.openadsdk.core.model.tn tnVar = this.sya;
        if (tnVar == null || tnVar.ci() == null || view == null) {
            return;
        }
        ycx(view, this.sya.xf() == 1 && this.jw);
    }
}
