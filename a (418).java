package com.newleaf.app.android.victor.dialog.vip;

import androidx.appcompat.app.AppCompatActivity;
import com.newleaf.app.android.victor.player.view.h;
import com.newleaf.app.android.victor.util.c;
import defpackage.kk9;
import defpackage.xw5;
import defpackage.ya;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public abstract class a {
    public static void a(AppCompatActivity appCompatActivity, String str, String str2, String str3, Function1 function1) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        xw5 xw5Var = new xw5(appCompatActivity);
        xw5Var.show();
        Lazy lazy = c.a;
        xw5Var.setOnCancelListener(new kk9(c.c(null, null, new ShowSubscribeVipDialogHelper$showDialog$job$1(appCompatActivity, xw5Var, function1, null), new ShowSubscribeVipDialogHelper$showDialog$job$2(str, str2, str3, function1, appCompatActivity, xw5Var, null)), 0));
    }

    public static void b(AppCompatActivity appCompatActivity, h hVar, ya yaVar) {
        xw5 xw5Var = new xw5(appCompatActivity);
        xw5Var.show();
        Lazy lazy = c.a;
        xw5Var.setOnCancelListener(new kk9(c.c(null, null, new ShowSubscribeVipDialogHelper$showDialog2$job$1(appCompatActivity, xw5Var, yaVar, null), new ShowSubscribeVipDialogHelper$showDialog2$job$2(hVar, "my_vip", "player", "chap_play_scene", yaVar, appCompatActivity, xw5Var, null)), 1));
    }
}
