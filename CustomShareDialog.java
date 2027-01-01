package com.newleaf.app.android.victor.share.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.share.bean.ShareBean;
import com.newleaf.app.android.victor.share.bean.ShareItem;
import com.newleaf.app.android.victor.share.bean.ShareReportParams;
import com.newleaf.app.android.victor.util.c;
import defpackage.b72;
import defpackage.goa;
import defpackage.hy1;
import defpackage.iy1;
import defpackage.ji1;
import defpackage.ky1;
import defpackage.qf;
import defpackage.rea;
import defpackage.rv;
import defpackage.u8b;
import defpackage.uj2;
import defpackage.xi9;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/share/ui/CustomShareDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Luj2;", "<init>", "()V", "com/newleaf/app/android/victor/share/ui/a", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CustomShareDialog extends BaseBottomDialog<uj2> {
    public boolean j;
    public String m;
    public ShareReportParams n;
    public Function1 o;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f2325h = kotlin.a.b(new iy1(this, 1));

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ObservableArrayList f2326i = new ObservableArrayList();
    public String k = "";
    public String l = "";

    public static final void A(CustomShareDialog customShareDialog, String str, boolean z) {
        Bundle arguments = customShareDialog.getArguments();
        if (arguments == null || !arguments.getBoolean("use_parent_dialog_toast")) {
            rea.j(str);
            return;
        }
        if (z) {
            customShareDialog.m = str;
            return;
        }
        customShareDialog.m = null;
        FragmentActivity activity = customShareDialog.getActivity();
        Dialog dialog = customShareDialog.getDialog();
        Handler handler = rea.a;
        if (dialog == null || str == null) {
            return;
        }
        rea.f(R.layout.toast_custom_layout, 17, 0, 2000, new qf(str, 13), activity, dialog, "showDialogSnackbarToast");
    }

    public static Activity B(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return B(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static final void y(CustomShareDialog customShareDialog, String str) {
        String shareUrl;
        String reportInfo;
        String userScene;
        String traceId;
        String tBookId;
        String chapterId;
        String bookId;
        String pageName;
        String sceneName;
        b72 b72Var = xi9.a;
        ShareReportParams shareReportParams = customShareDialog.n;
        String str2 = (shareReportParams == null || (sceneName = shareReportParams.getSceneName()) == null) ? "" : sceneName;
        ShareReportParams shareReportParams2 = customShareDialog.n;
        String str3 = (shareReportParams2 == null || (pageName = shareReportParams2.getPageName()) == null) ? "" : pageName;
        ShareReportParams shareReportParams3 = customShareDialog.n;
        String str4 = (shareReportParams3 == null || (bookId = shareReportParams3.getBookId()) == null) ? "" : bookId;
        ShareReportParams shareReportParams4 = customShareDialog.n;
        String str5 = (shareReportParams4 == null || (chapterId = shareReportParams4.getChapterId()) == null) ? "" : chapterId;
        ShareReportParams shareReportParams5 = customShareDialog.n;
        int chapOrder = shareReportParams5 != null ? shareReportParams5.getChapOrder() : -1;
        ShareReportParams shareReportParams6 = customShareDialog.n;
        String str6 = (shareReportParams6 == null || (tBookId = shareReportParams6.getTBookId()) == null) ? "" : tBookId;
        ShareReportParams shareReportParams7 = customShareDialog.n;
        String str7 = (shareReportParams7 == null || (traceId = shareReportParams7.getTraceId()) == null) ? "" : traceId;
        ShareReportParams shareReportParams8 = customShareDialog.n;
        String str8 = (shareReportParams8 == null || (userScene = shareReportParams8.getUserScene()) == null) ? "" : userScene;
        ShareReportParams shareReportParams9 = customShareDialog.n;
        String str9 = (shareReportParams9 == null || (reportInfo = shareReportParams9.getReportInfo()) == null) ? "" : reportInfo;
        ShareReportParams shareReportParams10 = customShareDialog.n;
        if (shareReportParams10 == null || (shareUrl = shareReportParams10.getShareUrl()) == null) {
            shareUrl = "";
        }
        String strA = xi9.a(shareUrl, str);
        ShareReportParams shareReportParams11 = customShareDialog.n;
        String watchListId = shareReportParams11 != null ? shareReportParams11.getWatchListId() : null;
        xi9.c("media_click", str2, str3, str4, str5, chapOrder, str6, str7, str8, str9, str, strA, 0, watchListId == null ? "" : watchListId);
    }

    public static final void z(CustomShareDialog customShareDialog) {
        ShareReportParams shareReportParams = customShareDialog.n;
        if (shareReportParams == null || shareReportParams.getIsH5Share()) {
            return;
        }
        Lazy lazy = c.a;
        c.c(null, "api/video/earn-reward/finishShare", new CustomShareDialog$shareEpisodesReport$1(null), new CustomShareDialog$shareEpisodesReport$2(null));
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        dialogInterface.getClass();
        super.onDismiss(dialogInterface);
        String str = this.m;
        if (str != null) {
            this.m = null;
            Fragment parentFragment = getParentFragment();
            DialogFragment dialogFragment = parentFragment instanceof DialogFragment ? (DialogFragment) parentFragment : null;
            Dialog dialog = dialogFragment != null ? dialogFragment.getDialog() : null;
            FragmentActivity activity = getActivity();
            Handler handler = rea.a;
            if (dialog != null) {
                rea.f(R.layout.toast_custom_layout, 17, 0, 2000, new qf(str, 13), activity, dialog, "showDialogSnackbarToast");
            }
        }
        Function1 function1 = this.o;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(this.j));
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        ShareReportParams shareReportParams;
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("share_title", "");
            string.getClass();
            this.k = string;
            String string2 = arguments.getString("share_content", "");
            string2.getClass();
            this.l = string2;
            if (Build.VERSION.SDK_INT >= 33) {
                shareReportParams = (ShareReportParams) arguments.getParcelable("share_report", ShareReportParams.class);
            } else {
                Parcelable parcelable = arguments.getParcelable("share_report");
                shareReportParams = parcelable instanceof ShareReportParams ? (ShareReportParams) parcelable : null;
            }
            this.n = shareReportParams;
        }
        rv.Y(this, new hy1(this, 0));
        ShareItem shareItem = ShareItem.FB;
        String string3 = getString(R.string.share_fb);
        string3.getClass();
        ShareBean shareBean = new ShareBean(shareItem, R.drawable.img_share_fb, string3);
        ShareItem shareItem2 = ShareItem.X;
        String string4 = getString(R.string.share_x);
        string4.getClass();
        ShareBean shareBean2 = new ShareBean(shareItem2, R.drawable.img_share_x, string4);
        ShareItem shareItem3 = ShareItem.COPY_LINK;
        String string5 = getString(R.string.share_copy_link);
        string5.getClass();
        ShareBean shareBean3 = new ShareBean(shareItem3, R.drawable.img_share_copy_link, string5);
        ShareItem shareItem4 = ShareItem.MORE;
        String string6 = getString(R.string.more);
        string6.getClass();
        ShareBean shareBean4 = new ShareBean(shareItem4, R.drawable.img_share_more, string6);
        ObservableArrayList observableArrayList = this.f2326i;
        observableArrayList.add(shareBean);
        if (ji1.c("com.twitter.android")) {
            observableArrayList.add(shareBean2);
        }
        observableArrayList.add(shareBean3);
        observableArrayList.add(shareBean4);
        uj2 uj2Var = (uj2) this.c;
        if (uj2Var != null) {
            RecyclerView recyclerView = uj2Var.r;
            int iM = m(false);
            View view = uj2Var.d;
            view.getClass();
            u8b.a(view, Integer.valueOf(iM), Integer.valueOf(goa.e(186.0f)));
            goa.n(new iy1(this, 0), uj2Var.q);
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter(observableArrayList);
            observableListMultiTypeAdapter.register(ShareBean.class, (ItemViewDelegate) new ky1(this, uj2Var.j));
            recyclerView.setAdapter(observableListMultiTypeAdapter);
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.dialog_custom_share;
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
