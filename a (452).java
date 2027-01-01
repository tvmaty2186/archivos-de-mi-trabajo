package com.newleaf.app.android.victor.share.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.w;
import com.newleaf.app.android.victor.share.bean.ShareReportParams;
import com.newleaf.app.android.victor.util.c;
import defpackage.b72;
import defpackage.wd0;
import defpackage.xi9;
import defpackage.yz0;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class a {
    public static void a(AppCompatActivity appCompatActivity, String str, String str2, wd0 wd0Var, Function1 function1) {
        str.getClass();
        str2.getClass();
        ShareReportParams shareReportParams = new ShareReportParams(null, null, null, null, 0, null, null, null, null, null, false, null, 4095, null);
        function1.invoke(shareReportParams);
        CustomShareDialog customShareDialog = new CustomShareDialog();
        Bundle bundleC = yz0.c("share_title", str, "share_content", str2);
        bundleC.putParcelable("share_report", shareReportParams);
        customShareDialog.setArguments(bundleC);
        customShareDialog.o = wd0Var;
        customShareDialog.show(appCompatActivity.getSupportFragmentManager(), "Share");
        b72 b72Var = xi9.a;
        xi9.c("share_click", shareReportParams.getSceneName(), shareReportParams.getPageName(), shareReportParams.getBookId(), shareReportParams.getChapterId(), shareReportParams.getChapOrder(), shareReportParams.getTBookId(), shareReportParams.getTraceId(), shareReportParams.getUserScene(), shareReportParams.getReportInfo(), "", shareReportParams.getShareUrl(), 0, shareReportParams.getWatchListId());
        if (shareReportParams.getBookId().length() <= 0 || shareReportParams.getChapterId().length() <= 0) {
            return;
        }
        Lazy lazy = c.a;
        c.c(null, null, null, new CustomShareDialog$Companion$show$3(shareReportParams, null));
    }

    public static void b(w wVar, String str, String str2, Function1 function1, Function1 function2) {
        wVar.getClass();
        c(wVar, str, str2, function1, false, function2);
    }

    public static void c(w wVar, String str, String str2, Function1 function1, boolean z, Function1 function2) {
        wVar.getClass();
        ShareReportParams shareReportParams = new ShareReportParams(null, null, null, null, 0, null, null, null, null, null, false, null, 4095, null);
        function2.invoke(shareReportParams);
        CustomShareDialog customShareDialog = new CustomShareDialog();
        Bundle bundleC = yz0.c("share_title", str, "share_content", str2);
        bundleC.putParcelable("share_report", shareReportParams);
        bundleC.putBoolean("use_parent_dialog_toast", z);
        customShareDialog.setArguments(bundleC);
        customShareDialog.o = function1;
        customShareDialog.show(wVar, "Share");
        b72 b72Var = xi9.a;
        xi9.c("share_click", shareReportParams.getSceneName(), shareReportParams.getPageName(), shareReportParams.getBookId(), shareReportParams.getChapterId(), shareReportParams.getChapOrder(), shareReportParams.getTBookId(), shareReportParams.getTraceId(), shareReportParams.getUserScene(), shareReportParams.getReportInfo(), "", shareReportParams.getShareUrl(), 0, shareReportParams.getWatchListId());
        if (shareReportParams.getBookId().length() <= 0 || shareReportParams.getChapterId().length() <= 0) {
            return;
        }
        Lazy lazy = c.a;
        c.c(null, null, null, new CustomShareDialog$Companion$show$1(shareReportParams, null));
    }
}
