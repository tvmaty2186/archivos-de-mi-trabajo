package com.newleaf.app.android.victor.login.phone.dialog;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.tiktok.appevents.contents.TTContentsEventConstants;
import defpackage.ae;
import defpackage.b0;
import defpackage.db;
import defpackage.goa;
import defpackage.qh;
import defpackage.rh;
import defpackage.rv;
import defpackage.wi2;
import defpackage.x94;
import java.util.Set;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/login/phone/dialog/AisVipActivateDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lwi2;", "<init>", "()V", "k53", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AisVipActivateDialog extends BaseBottomDialog<wi2> {
    public AisVipActivateDialog() {
        this.e = false;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        String string;
        String string2;
        wi2 wi2Var = (wi2) this.c;
        int i2 = 0;
        if (wi2Var != null) {
            TextView textView = wi2Var.s;
            TextView textView2 = wi2Var.u;
            View view = wi2Var.w;
            view.getClass();
            view.setBackground(new rh(goa.g(16.0f)));
            Bundle arguments = getArguments();
            String string3 = arguments != null ? arguments.getString("title") : null;
            Bundle arguments2 = getArguments();
            String string4 = arguments2 != null ? arguments2.getString(TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION) : null;
            textView2.setText(string3);
            int i3 = 8;
            textView2.setVisibility((string3 == null || StringsKt.V(string3)) ? 8 : 0);
            textView.setText(string4);
            if (string4 != null && !StringsKt.V(string4)) {
                i3 = 0;
            }
            textView.setVisibility(i3);
            Bundle arguments3 = getArguments();
            if (arguments3 != null && (string = arguments3.getString("logo_url")) != null && (string2 = StringsKt.x0(string).toString()) != null) {
                String str = string2.length() > 0 ? string2 : null;
                if (str != null) {
                    Set set = x94.a;
                    AppCompatImageView appCompatImageView = wi2Var.q;
                    appCompatImageView.getClass();
                    x94.g(str, appCompatImageView, null, null, null, null, false, false, false, null, 8188);
                }
            }
            goa.n(new db(this, 9), wi2Var.t);
            View view2 = wi2Var.d;
            view2.getClass();
            if (!view2.isLaidOut() || view2.isLayoutRequested()) {
                view2.addOnLayoutChangeListener(new qh(this, i2));
            } else {
                u();
            }
        }
        m(false);
        y();
        rv.Y(this, new b0(this, 10));
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.dialog_ais_vip_activate;
    }

    public final void y() {
        try {
            wi2 wi2Var = (wi2) this.c;
            if (wi2Var != null) {
                wi2Var.d.post(new ae(4, this, wi2Var));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
