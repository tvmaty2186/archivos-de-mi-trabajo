package com.newleaf.app.android.victor.dialog;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.widget.ProgressBar;
import android.widget.TextView;
import defpackage.b46;
import defpackage.c94;
import defpackage.km2;
import defpackage.os6;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.w7b;
import defpackage.xw5;
import defpackage.yi1;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ a(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ProgressBar progressBar;
        TextView textView;
        int i2 = this.a;
        Object obj = this.b;
        switch (i2) {
            case 0:
                yi1 yi1Var = (yi1) obj;
                ((xw5) yi1Var.n.getValue()).show();
                yi1.r(c94.H(yi1Var.l), "click");
                Lazy lazy = com.newleaf.app.android.victor.util.c.a;
                com.newleaf.app.android.victor.util.c.c(null, "api/video/sys/receiveNoticeRewards", new CompensationDialog$onCreate$4$1(yi1Var, null), new CompensationDialog$onCreate$4$2(yi1Var, null));
                break;
            case 1:
                c cVar = (c) obj;
                cVar.f1967i = true;
                Lazy lazy2 = com.newleaf.app.android.victor.util.c.a;
                pa2 pa2Var = ow2.a;
                com.newleaf.app.android.victor.util.c.b(b46.a, null, new DiscoverPullDownFilterPopup$closePopup$1(cVar, null), 5);
                break;
            default:
                ScoringDialog scoringDialog = (ScoringDialog) obj;
                w7b w7bVar = scoringDialog.c;
                w7bVar.getClass();
                com.newleaf.app.android.victor.util.e.a(((km2) w7bVar).d);
                if (scoringDialog.A() >= 5) {
                    scoringDialog.z(scoringDialog.k, "write_a_comment");
                    try {
                        scoringDialog.m = true;
                        scoringDialog.dismiss();
                        com.newleaf.app.android.victor.util.g gVar = com.newleaf.app.android.victor.util.g.a;
                        com.newleaf.app.android.victor.util.g.e0();
                        Activity activityD = os6.a.d();
                        if (activityD != null) {
                            activityD.startActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://play.google.com/store/apps/details?id=" + activityD.getPackageName())));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    scoringDialog.y(false);
                    km2 km2Var = (km2) scoringDialog.c;
                    if (km2Var != null && (textView = km2Var.E) != null) {
                        textView.setText("");
                    }
                    km2 km2Var2 = (km2) scoringDialog.c;
                    if (km2Var2 != null && (progressBar = km2Var2.w) != null) {
                        progressBar.setVisibility(0);
                    }
                    Lazy lazy3 = com.newleaf.app.android.victor.util.c.a;
                    com.newleaf.app.android.victor.util.c.c(null, "api/video/user/submitStoreScore", new ScoringDialog$initView$2$2$1(scoringDialog, null), new ScoringDialog$initView$2$2$2(scoringDialog, null));
                }
                break;
        }
        return Unit.a;
    }
}
