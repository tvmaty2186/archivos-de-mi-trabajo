package com.newleaf.app.android.victor.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.OwnedUserInfo;
import com.newleaf.app.android.victor.manager.l;
import com.newleaf.app.android.victor.view.UserAvatarView;
import defpackage.ib;
import defpackage.ji1;
import defpackage.om2;
import defpackage.td0;
import defpackage.xw5;
import defpackage.xxa;
import defpackage.z02;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i extends td0 {
    public static final /* synthetic */ int p = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f1970h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f1971i;
    public final OwnedUserInfo j;
    public final String k;
    public final Function0 l;
    public final Function0 m;
    public om2 n;
    public final Lazy o;

    public i(Context context, String str, String str2, OwnedUserInfo ownedUserInfo, String str3, Function0 function0, Function0 function1) {
        super(context, R.style.commonDialog);
        this.f1970h = str;
        this.f1971i = str2;
        this.j = ownedUserInfo;
        this.k = str3;
        this.l = function0;
        this.m = function1;
        this.o = kotlin.a.b(new ib(context, 16));
    }

    @Override // defpackage.td0
    public final void h() {
        View view;
        om2 om2Var = (om2) z02.c(getLayoutInflater(), R.layout.dialog_subscribe_interest_transfer_layout, null, false);
        this.n = om2Var;
        if (om2Var != null && (view = om2Var.d) != null) {
            setContentView(view);
        }
        p();
    }

    @Override // defpackage.td0
    public final void k() {
        super.k();
        Function0 function0 = this.m;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        View view;
        super.onCreate(bundle);
        om2 om2Var = (om2) z02.c(getLayoutInflater(), R.layout.dialog_subscribe_interest_transfer_layout, null, false);
        this.n = om2Var;
        if (om2Var != null && (view = om2Var.d) != null) {
            setContentView(view);
        }
        p();
    }

    public final void p() {
        om2 om2Var = this.n;
        if (om2Var != null) {
            UserAvatarView userAvatarView = om2Var.r;
            TextView textView = om2Var.w;
            TextView textView2 = om2Var.x;
            final int i2 = 0;
            om2Var.s.setOnClickListener(new View.OnClickListener(this) { // from class: com.newleaf.app.android.victor.dialog.h
                public final /* synthetic */ i b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i3 = i2;
                    i iVar = this.b;
                    switch (i3) {
                        case 0:
                            iVar.dismiss();
                            Function0 function0 = iVar.m;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                            com.newleaf.app.android.victor.util.c.c(null, null, null, new SubscribeInterestTransferDialog$reportEvent$1(iVar, "close", null));
                            break;
                        default:
                            OwnedUserInfo ownedUserInfo = iVar.j;
                            if (ownedUserInfo != null) {
                                ((xw5) iVar.o.getValue()).show();
                                Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                                com.newleaf.app.android.victor.util.c.c(null, "api/video/user/vipTransfer", new SubscribeInterestTransferDialog$transferVip$1$1(iVar, null), new SubscribeInterestTransferDialog$transferVip$1$2(ownedUserInfo, iVar, null));
                            }
                            Lazy lazy3 = com.newleaf.app.android.victor.util.c.a;
                            com.newleaf.app.android.victor.util.c.c(null, null, null, new SubscribeInterestTransferDialog$reportEvent$1(iVar, "confirm", null));
                            break;
                    }
                }
            });
            final int i3 = 1;
            om2Var.t.setOnClickListener(new View.OnClickListener(this) { // from class: com.newleaf.app.android.victor.dialog.h
                public final /* synthetic */ i b;

                {
                    this.b = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = i3;
                    i iVar = this.b;
                    switch (i4) {
                        case 0:
                            iVar.dismiss();
                            Function0 function0 = iVar.m;
                            if (function0 != null) {
                                function0.invoke();
                            }
                            Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                            com.newleaf.app.android.victor.util.c.c(null, null, null, new SubscribeInterestTransferDialog$reportEvent$1(iVar, "close", null));
                            break;
                        default:
                            OwnedUserInfo ownedUserInfo = iVar.j;
                            if (ownedUserInfo != null) {
                                ((xw5) iVar.o.getValue()).show();
                                Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                                com.newleaf.app.android.victor.util.c.c(null, "api/video/user/vipTransfer", new SubscribeInterestTransferDialog$transferVip$1$1(iVar, null), new SubscribeInterestTransferDialog$transferVip$1$2(ownedUserInfo, iVar, null));
                            }
                            Lazy lazy3 = com.newleaf.app.android.victor.util.c.a;
                            com.newleaf.app.android.victor.util.c.c(null, null, null, new SubscribeInterestTransferDialog$reportEvent$1(iVar, "confirm", null));
                            break;
                    }
                }
            });
            OwnedUserInfo ownedUserInfo = this.j;
            if (ownedUserInfo != null) {
                String text = ownedUserInfo.getText();
                if (text != null && text.length() > 0) {
                    om2Var.u.setText(ownedUserInfo.getText());
                }
                userAvatarView.getClass();
                UserAvatarView.a(userAvatarView, ownedUserInfo.getPic(), R.drawable.icon_vip_avatar_frame, R.drawable.icon_user_head_gery, 6);
                String uname = ownedUserInfo.getUname();
                if (uname == null) {
                    uname = "";
                }
                textView.setText(uname);
                textView2.getClass();
                textView2.setVisibility(0);
            } else {
                userAvatarView.getClass();
                UserAvatarView.a(userAvatarView, null, 0, 0, 29);
                textView.getClass();
                textView.setVisibility(8);
                textView2.getClass();
                textView2.setVisibility(0);
                textView2.setTextColor(ji1.g(R.color.color_ffffff_alpha_90));
            }
            UserAvatarView userAvatarView2 = om2Var.q;
            userAvatarView2.getClass();
            l lVar = xxa.a;
            UserAvatarView.a(userAvatarView2, lVar.E(), lVar.p0() ? R.drawable.icon_vip_avatar_frame : 0, R.drawable.icon_user_head_gery, 6);
            om2Var.v.setText(lVar.D().length() > 0 ? lVar.D() : ji1.o(R.string.guest));
        }
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        Lazy lazy = com.newleaf.app.android.victor.util.c.a;
        com.newleaf.app.android.victor.util.c.c(null, null, null, new SubscribeInterestTransferDialog$reportEvent$1(this, "show", null));
    }
}
