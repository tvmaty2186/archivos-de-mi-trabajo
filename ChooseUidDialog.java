package com.newleaf.app.android.victor.dialog;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.Account;
import com.newleaf.app.android.victor.bean.UpdateUidPopupInfo;
import com.newleaf.app.android.victor.bean.UserInfoDetail;
import com.newleaf.app.android.victor.dialog.ChooseUidDialog;
import defpackage.c0;
import defpackage.goa;
import defpackage.im0;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.op0;
import defpackage.p61;
import defpackage.qd0;
import defpackage.rv;
import defpackage.x94;
import defpackage.z69;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/newleaf/app/android/victor/dialog/ChooseUidDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lp61;", "<init>", "()V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ChooseUidDialog extends BaseBottomDialog<p61> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f1950h = kotlin.a.b(new qd0(this, 12));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public UserInfoDetail f1951i;

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        int i2;
        Integer numValueOf = Integer.valueOf(R.drawable.icon_default_head);
        final int i3 = 0;
        m(false);
        rv.Y(this, new op0(this, 5));
        setCancelable(false);
        final UpdateUidPopupInfo updateUidPopupInfo = (UpdateUidPopupInfo) this.f1950h.getValue();
        if (updateUidPopupInfo != null) {
            lt8.a.n0(updateUidPopupInfo.getPreLoginAccount().getUid(), "show");
            final p61 p61Var = (p61) this.c;
            if (p61Var != null) {
                ConstraintLayout constraintLayout = p61Var.q;
                TextView textView = p61Var.C;
                TextView textView2 = p61Var.H;
                p61Var.w.scrollTo(0, 0);
                p61Var.J.setText(updateUidPopupInfo.getTitle());
                p61Var.I.setText(updateUidPopupInfo.getContent());
                p61Var.F.setText(updateUidPopupInfo.getPreLoginAccount().getUname());
                p61Var.G.setText(ji1.o(R.string.user_id) + " " + updateUidPopupInfo.getPreLoginAccount().getUid());
                p61Var.D.setText(String.valueOf(updateUidPopupInfo.getPreLoginAccount().getBonus() + updateUidPopupInfo.getPreLoginAccount().getCoins()));
                Account account = updateUidPopupInfo.getPreLoginAccount().getAccount();
                if (account == null || account.getVip_status() != 1) {
                    textView2.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                }
                Set set = x94.a;
                String pic = updateUidPopupInfo.getPreLoginAccount().getPic();
                ImageView imageView = p61Var.u;
                imageView.getClass();
                x94.c(pic, imageView, numValueOf, numValueOf, new Pair(Integer.valueOf(z69.a(40.0f)), Integer.valueOf(z69.a(40.0f))), false, false, false, null, 8112);
                goa.n(new Function0() { // from class: o61
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i4 = i3;
                        UpdateUidPopupInfo updateUidPopupInfo2 = updateUidPopupInfo;
                        ChooseUidDialog chooseUidDialog = this;
                        p61 p61Var2 = p61Var;
                        switch (i4) {
                            case 0:
                                p61Var2.v.setImageResource(R.drawable.check_selected_white);
                                p61Var2.t.setImageResource(R.drawable.check_unselecte2);
                                p61Var2.r.setBackgroundResource(R.drawable.bg_background_3_boder_corner4);
                                p61Var2.q.setBackgroundResource(R.drawable.bg_background3_corner4);
                                chooseUidDialog.f1951i = updateUidPopupInfo2.getPreLoginAccount();
                                break;
                            default:
                                p61Var2.t.setImageResource(R.drawable.check_selected_white);
                                p61Var2.v.setImageResource(R.drawable.check_unselecte2);
                                p61Var2.q.setBackgroundResource(R.drawable.bg_background_3_boder_corner4);
                                p61Var2.r.setBackgroundResource(R.drawable.bg_background3_corner4);
                                chooseUidDialog.f1951i = updateUidPopupInfo2.getCurLoginAccount();
                                break;
                        }
                        return Unit.a;
                    }
                }, p61Var.r);
                p61Var.A.setText(updateUidPopupInfo.getCurLoginAccount().getUname());
                p61Var.B.setText(ji1.o(R.string.user_id) + " " + updateUidPopupInfo.getCurLoginAccount().getUid());
                p61Var.y.setText(String.valueOf(updateUidPopupInfo.getCurLoginAccount().getBonus() + updateUidPopupInfo.getCurLoginAccount().getCoins()));
                Account account2 = updateUidPopupInfo.getCurLoginAccount().getAccount();
                if (account2 != null) {
                    i2 = 1;
                    if (account2.getVip_status() == 1) {
                        textView.setVisibility(0);
                    }
                    String pic2 = updateUidPopupInfo.getCurLoginAccount().getPic();
                    final int i4 = i2;
                    ImageView imageView2 = p61Var.s;
                    imageView2.getClass();
                    x94.c(pic2, imageView2, numValueOf, numValueOf, new Pair(Integer.valueOf(z69.a(40.0f)), Integer.valueOf(z69.a(40.0f))), false, false, false, null, 8112);
                    p61Var.t.setImageResource(R.drawable.check_selected_white);
                    constraintLayout.setBackgroundResource(R.drawable.bg_background_3_boder_corner4);
                    goa.n(new Function0() { // from class: o61
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i5 = i4;
                            UpdateUidPopupInfo updateUidPopupInfo2 = updateUidPopupInfo;
                            ChooseUidDialog chooseUidDialog = this;
                            p61 p61Var2 = p61Var;
                            switch (i5) {
                                case 0:
                                    p61Var2.v.setImageResource(R.drawable.check_selected_white);
                                    p61Var2.t.setImageResource(R.drawable.check_unselecte2);
                                    p61Var2.r.setBackgroundResource(R.drawable.bg_background_3_boder_corner4);
                                    p61Var2.q.setBackgroundResource(R.drawable.bg_background3_corner4);
                                    chooseUidDialog.f1951i = updateUidPopupInfo2.getPreLoginAccount();
                                    break;
                                default:
                                    p61Var2.t.setImageResource(R.drawable.check_selected_white);
                                    p61Var2.v.setImageResource(R.drawable.check_unselecte2);
                                    p61Var2.q.setBackgroundResource(R.drawable.bg_background_3_boder_corner4);
                                    p61Var2.r.setBackgroundResource(R.drawable.bg_background3_corner4);
                                    chooseUidDialog.f1951i = updateUidPopupInfo2.getCurLoginAccount();
                                    break;
                            }
                            return Unit.a;
                        }
                    }, constraintLayout);
                    goa.n(new c0(22, this, updateUidPopupInfo), p61Var.x);
                } else {
                    i2 = 1;
                }
                textView.setVisibility(8);
                String pic3 = updateUidPopupInfo.getCurLoginAccount().getPic();
                final int i5 = i2;
                ImageView imageView3 = p61Var.s;
                imageView3.getClass();
                x94.c(pic3, imageView3, numValueOf, numValueOf, new Pair(Integer.valueOf(z69.a(40.0f)), Integer.valueOf(z69.a(40.0f))), false, false, false, null, 8112);
                p61Var.t.setImageResource(R.drawable.check_selected_white);
                constraintLayout.setBackgroundResource(R.drawable.bg_background_3_boder_corner4);
                goa.n(new Function0() { // from class: o61
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i6 = i5;
                        UpdateUidPopupInfo updateUidPopupInfo2 = updateUidPopupInfo;
                        ChooseUidDialog chooseUidDialog = this;
                        p61 p61Var2 = p61Var;
                        switch (i6) {
                            case 0:
                                p61Var2.v.setImageResource(R.drawable.check_selected_white);
                                p61Var2.t.setImageResource(R.drawable.check_unselecte2);
                                p61Var2.r.setBackgroundResource(R.drawable.bg_background_3_boder_corner4);
                                p61Var2.q.setBackgroundResource(R.drawable.bg_background3_corner4);
                                chooseUidDialog.f1951i = updateUidPopupInfo2.getPreLoginAccount();
                                break;
                            default:
                                p61Var2.t.setImageResource(R.drawable.check_selected_white);
                                p61Var2.v.setImageResource(R.drawable.check_unselecte2);
                                p61Var2.q.setBackgroundResource(R.drawable.bg_background_3_boder_corner4);
                                p61Var2.r.setBackgroundResource(R.drawable.bg_background3_corner4);
                                chooseUidDialog.f1951i = updateUidPopupInfo2.getCurLoginAccount();
                                break;
                        }
                        return Unit.a;
                    }
                }, constraintLayout);
                goa.n(new c0(22, this, updateUidPopupInfo), p61Var.x);
            }
        }
        y();
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.choose_uid_dialog_layout;
    }

    public final void y() {
        try {
            p61 p61Var = (p61) this.c;
            if (p61Var != null) {
                p61Var.d.post(new im0(6, p61Var, this));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
