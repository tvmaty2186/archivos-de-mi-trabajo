package com.bytedance.sdk.openadsdk.component.jw;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.jc;
import com.bytedance.sdk.openadsdk.core.model.tn;
import com.bytedance.sdk.openadsdk.core.widget.pmi;
import com.bytedance.sdk.openadsdk.utils.dc;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class fby {
    private static boolean ycx;
    private static Drawable zb;
    private TextView dj;
    private pmi sya;

    public static Drawable sya() {
        return zb;
    }

    public void ycx(sya syaVar, tn tnVar, float f, float f2, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (syaVar != null) {
            this.sya = syaVar.getHostAppIcon();
            this.dj = syaVar.getHostAppName();
            View userInfo = syaVar.getUserInfo();
            if (syaVar instanceof dj) {
                pmi pmiVar = this.sya;
                if (pmiVar != null && (layoutParams2 = pmiVar.getLayoutParams()) != null) {
                    int iPvm = tnVar.pvm();
                    pmi pmiVar2 = this.sya;
                    if (iPvm == 1) {
                        int iZb = dc.zb(pmiVar2.getContext(), 40.0f);
                        layoutParams2.width = iZb;
                        layoutParams2.height = iZb;
                    } else {
                        int iZb2 = dc.zb(pmiVar2.getContext(), 30.0f);
                        layoutParams2.width = iZb2;
                        layoutParams2.height = iZb2;
                    }
                    this.sya.setLayoutParams(layoutParams2);
                }
                if (this.dj != null) {
                    int iPvm2 = tnVar.pvm();
                    TextView textView = this.dj;
                    if (iPvm2 == 1) {
                        textView.setTextSize(30.0f);
                    } else {
                        textView.setTextSize(24.0f);
                    }
                }
                if (userInfo != null && (layoutParams = userInfo.getLayoutParams()) != null) {
                    if (tnVar.pvm() == 1) {
                        layoutParams.height = dc.zb(userInfo.getContext(), 107.0f);
                    } else {
                        layoutParams.height = dc.zb(userInfo.getContext(), 60.0f);
                    }
                    userInfo.setLayoutParams(layoutParams);
                }
            }
            if (userInfo != null) {
                userInfo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.jw.fby.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                    }
                });
            }
        }
    }

    public void zb() {
        if (ycx) {
            return;
        }
        try {
            int iJw = jc.zb().jw();
            if (iJw != 0) {
                zb = com.bytedance.sdk.openadsdk.core.pmi.ycx().getResources().getDrawable(iJw);
            }
            ycx = true;
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J/zoVd", "b9oMhROTecKOa9NonxSyAVXoIrkCpWbSlGLSUZwUsg==", "WOYolgidedepSdhT", 115);
            ycx = true;
        }
    }

    public void ycx() {
        String strFby = jc.zb().fby();
        boolean zIsEmpty = TextUtils.isEmpty(strFby);
        TextView textView = this.dj;
        if (zIsEmpty) {
            textView.setVisibility(8);
        } else {
            textView.setText(strFby);
        }
        zb();
        try {
            Drawable drawable = zb;
            pmi pmiVar = this.sya;
            if (drawable == null) {
                pmiVar.setVisibility(8);
                return;
            }
            pmiVar.setImageDrawable(drawable);
            if (this.dj.getVisibility() == 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.sya.getLayoutParams();
                marginLayoutParams.setMargins(0, 0, 0, 0);
                this.sya.setLayoutParams(marginLayoutParams);
            }
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J/zoVd", "b9oMhROTecKOa9NonxSyAVXoIrkCpWbSlGLSUZwUsg==", "WecjkTavbNWpRNFSqBC0KQ==", 100);
            this.sya.setVisibility(8);
        }
    }
}
