package com.newleaf.app.android.victor.hall.discover.dialog;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.NegativeFeedBackInfo;
import com.newleaf.app.android.victor.bean.NegativeFeedBackPanelInfo;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.dialog.BaseBottomDialog;
import com.newleaf.app.android.victor.hall.bean.NegativeFeedBackBookInfo;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.view.MaxHeightRecyclerView;
import defpackage.f6c;
import defpackage.gb;
import defpackage.gi5;
import defpackage.goa;
import defpackage.h63;
import defpackage.ic0;
import defpackage.ks6;
import defpackage.l25;
import defpackage.lt8;
import defpackage.rv;
import defpackage.ts9;
import defpackage.u8b;
import defpackage.vk2;
import defpackage.yz0;
import defpackage.z69;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/newleaf/app/android/victor/hall/discover/dialog/NegativeFeedBackDialog;", "Lcom/newleaf/app/android/victor/dialog/BaseBottomDialog;", "Lvk2;", "<init>", "()V", "gc1", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class NegativeFeedBackDialog extends BaseBottomDialog<vk2> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Function0 f2013h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Function1 f2014i;
    public NegativeFeedBackBookInfo l;
    public int n;
    public String j = "";
    public String k = "";
    public List m = EmptyList.INSTANCE;

    public NegativeFeedBackDialog() {
        this.e = false;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        Function0 function0 = this.f2013h;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void q() {
        MaxHeightRecyclerView maxHeightRecyclerView;
        Object serializable;
        Map<String, String> mapD;
        v(false);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.j = arguments.getString("key_reason_title");
            this.k = arguments.getString("asian_drama");
            if (Build.VERSION.SDK_INT >= 33) {
                serializable = arguments.getSerializable(ModuleConfig.BOOK_INFO, NegativeFeedBackBookInfo.class);
            } else {
                Object serializable2 = arguments.getSerializable(ModuleConfig.BOOK_INFO);
                if (!(serializable2 instanceof NegativeFeedBackBookInfo)) {
                    serializable2 = null;
                }
                serializable = (NegativeFeedBackBookInfo) serializable2;
            }
            this.l = (NegativeFeedBackBookInfo) serializable;
            Serializable serializable3 = arguments.getSerializable("negative_feedback_options");
            List<NegativeFeedBackPanelInfo> list = serializable3 instanceof List ? (List) serializable3 : null;
            if (list == null) {
                list = EmptyList.INSTANCE;
            }
            NegativeFeedBackBookInfo negativeFeedBackBookInfo = this.l;
            ArrayList arrayList = new ArrayList();
            for (NegativeFeedBackPanelInfo negativeFeedBackPanelInfoCopy$default : list) {
                String value = negativeFeedBackPanelInfoCopy$default.getValue();
                if (value != null && negativeFeedBackPanelInfoCopy$default.getType() == 5) {
                    int bookGenre = negativeFeedBackBookInfo != null ? negativeFeedBackBookInfo.getBookGenre() : 0;
                    int bookSource = negativeFeedBackBookInfo != null ? negativeFeedBackBookInfo.getBookSource() : 0;
                    if (bookGenre != 1) {
                        NegativeFeedBackInfo bookFeedbackInfo = k.k.r().getBookFeedbackInfo();
                        if (bookFeedbackInfo == null || (mapD = bookFeedbackInfo.getBookGenre()) == null) {
                            mapD = kotlin.collections.b.d();
                        }
                        String str = mapD.get(String.valueOf(bookGenre));
                        if (str == null) {
                            str = "";
                        }
                        negativeFeedBackPanelInfoCopy$default = NegativeFeedBackPanelInfo.copy$default(negativeFeedBackPanelInfoCopy$default, 0, kotlin.text.d.u(value, "(%s)", yz0.h("(", str, ")"), false), 1, null);
                    } else {
                        negativeFeedBackPanelInfoCopy$default = bookSource == 2 ? NegativeFeedBackPanelInfo.copy$default(negativeFeedBackPanelInfoCopy$default, 0, kotlin.text.d.u(value, "(%s)", yz0.h("(", this.k, ")"), false), 1, null) : null;
                    }
                }
                if (negativeFeedBackPanelInfoCopy$default != null) {
                    arrayList.add(negativeFeedBackPanelInfoCopy$default);
                }
            }
            this.m = arrayList;
        }
        com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
        NegativeFeedBackBookInfo negativeFeedBackBookInfo2 = this.l;
        String pageName = negativeFeedBackBookInfo2 != null ? negativeFeedBackBookInfo2.getPageName() : null;
        NegativeFeedBackBookInfo negativeFeedBackBookInfo3 = this.l;
        String sceneName = negativeFeedBackBookInfo3 != null ? negativeFeedBackBookInfo3.getSceneName() : null;
        NegativeFeedBackBookInfo negativeFeedBackBookInfo4 = this.l;
        String bookId = negativeFeedBackBookInfo4 != null ? negativeFeedBackBookInfo4.getBookId() : null;
        NegativeFeedBackBookInfo negativeFeedBackBookInfo5 = this.l;
        int shelfId = negativeFeedBackBookInfo5 != null ? negativeFeedBackBookInfo5.getShelfId() : -1;
        NegativeFeedBackBookInfo negativeFeedBackBookInfo6 = this.l;
        int channelId = negativeFeedBackBookInfo6 != null ? negativeFeedBackBookInfo6.getChannelId() : -1;
        NegativeFeedBackBookInfo negativeFeedBackBookInfo7 = this.l;
        String sonChannelId = negativeFeedBackBookInfo7 != null ? negativeFeedBackBookInfo7.getSonChannelId() : null;
        NegativeFeedBackBookInfo negativeFeedBackBookInfo8 = this.l;
        String chapterId = negativeFeedBackBookInfo8 != null ? negativeFeedBackBookInfo8.getChapterId() : null;
        NegativeFeedBackBookInfo negativeFeedBackBookInfo9 = this.l;
        com.newleaf.app.android.victor.report.kissreport.c.E(cVar, "card_show", pageName, sceneName, bookId, chapterId, negativeFeedBackBookInfo9 != null ? negativeFeedBackBookInfo9.getChapterOrderId() : -1, channelId, sonChannelId, shelfId, 512);
        m(false);
        rv.Y(this, new ks6(this, 7));
        vk2 vk2Var = (vk2) this.c;
        if (vk2Var != null) {
            NegativeFeedBackBookInfo negativeFeedBackBookInfo10 = this.l;
            if (negativeFeedBackBookInfo10 != null) {
                f6c.A(vk2Var.r, negativeFeedBackBookInfo10.getBookPic(), Integer.valueOf(R.drawable.icon_poster_default), null, null, null, false, Integer.valueOf(goa.e(48.0f)), 6136);
                TextView textView = vk2Var.u;
                String bookTitle = negativeFeedBackBookInfo10.getBookTitle();
                textView.setText(bookTitle != null ? bookTitle : "");
            }
            vk2Var.v.setText(this.j);
            goa.n(new l25(this, 9), vk2Var.s);
        }
        vk2 vk2Var2 = (vk2) this.c;
        if (vk2Var2 != null && (maxHeightRecyclerView = vk2Var2.t) != null) {
            maxHeightRecyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
            maxHeightRecyclerView.setItemAnimator(null);
            maxHeightRecyclerView.addItemDecoration(new ts9(requireContext().getColor(R.color.line_divider), goa.g(0.5f), goa.g(16.0f), goa.g(16.0f)));
            maxHeightRecyclerView.setAdapter(new ic0(this.m, new h63(23, maxHeightRecyclerView, this)));
        }
        y();
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final int s() {
        return R.layout.dialog_negative_feedback_layout;
    }

    public final void y() {
        double d;
        double d2;
        vk2 vk2Var = (vk2) this.c;
        if (vk2Var != null) {
            MaxHeightRecyclerView maxHeightRecyclerView = vk2Var.t;
            View view = vk2Var.d;
            int iH = z69.h();
            FragmentActivity activity = getActivity();
            if (activity == null || !u8b.n(activity)) {
                d = iH;
                d2 = 0.75d;
            } else {
                d = iH;
                d2 = 0.8d;
            }
            this.n = (int) (d * d2);
            view.getClass();
            if (!view.isLaidOut() || view.isLayoutRequested()) {
                view.addOnLayoutChangeListener(new gb(1, vk2Var, this));
                return;
            }
            int measuredHeight = view.getMeasuredHeight();
            int measuredHeight2 = vk2Var.q.getMeasuredHeight();
            int measuredHeight3 = vk2Var.v.getMeasuredHeight();
            float fG = goa.g(16.0f);
            float fG2 = goa.g(16.0f);
            float fG3 = goa.g(8.0f);
            int iG = (int) ((((((((this.n - measuredHeight2) - fG) - measuredHeight3) - fG2) - fG3) - goa.g(8.0f)) - goa.g(16.0f)) - goa.g(34.0f));
            if (iG > 0) {
                maxHeightRecyclerView.setMaxHeight(iG);
            }
            maxHeightRecyclerView.setNestedScrollingEnabled(measuredHeight > this.n);
            view.post(new gi5(this, 10));
        }
    }

    @Override // com.newleaf.app.android.victor.dialog.BaseBottomDialog
    public final void p() {
    }
}
