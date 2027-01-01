package defpackage;

import android.content.Context;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.crazymaple.reelshort.common.dialog.ExitRecommendDialog;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ObservableArrayList;
import com.newleaf.app.android.victor.player.bean.RecommendBook;
import com.newleaf.app.android.victor.view.ExpandableFlowLayout;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ue3 implements Function1 {
    public final /* synthetic */ int a;
    public final /* synthetic */ ExitRecommendDialog b;

    public /* synthetic */ ue3(ExitRecommendDialog exitRecommendDialog, int i2) {
        this.a = i2;
        this.b = exitRecommendDialog;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        qo5 qo5Var;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        ExpandableFlowLayout expandableFlowLayout;
        ExpandableFlowLayout expandableFlowLayout2;
        ImageView imageView;
        AppCompatTextView appCompatTextView;
        TextView textView;
        ObservableArrayList observableArrayList;
        int i2 = this.a;
        ExitRecommendDialog exitRecommendDialog = this.b;
        switch (i2) {
            case 0:
                ((v69) obj).getClass();
                try {
                    exitRecommendDialog.m(true);
                    exitRecommendDialog.y();
                    int i3 = exitRecommendDialog.r;
                    qo5 qo5Var2 = (qo5) exitRecommendDialog.c;
                    if (qo5Var2 != null && (recyclerView2 = qo5Var2.v) != null) {
                        q adapter = recyclerView2.getAdapter();
                        recyclerView2.getRecycledViewPool().a();
                        recyclerView2.setAdapter(null);
                        recyclerView2.setAdapter(adapter);
                    }
                    if (i3 >= 0 && (qo5Var = (qo5) exitRecommendDialog.c) != null && (recyclerView = qo5Var.v) != null) {
                        recyclerView.post(new s20(exitRecommendDialog, i3, 6));
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            case 1:
                if (((Integer) obj).intValue() == exitRecommendDialog.r) {
                    exitRecommendDialog.z("book_click");
                }
                break;
            default:
                int iIntValue = ((Integer) obj).intValue();
                exitRecommendDialog.r = iIntValue;
                np0 np0Var = exitRecommendDialog.o;
                RecommendBook recommendBook = (np0Var == null || (observableArrayList = np0Var.f3743i) == null) ? null : (RecommendBook) CollectionsKt.R(np0Var.a(iIntValue), observableArrayList);
                exitRecommendDialog.q = recommendBook;
                qo5 qo5Var3 = (qo5) exitRecommendDialog.c;
                if (qo5Var3 != null && (textView = qo5Var3.x) != null) {
                    textView.setText(recommendBook != null ? recommendBook.getBook_title() : null);
                }
                qo5 qo5Var4 = (qo5) exitRecommendDialog.c;
                if (qo5Var4 != null && (appCompatTextView = qo5Var4.z) != null) {
                    appCompatTextView.setText(((recommendBook == null || recommendBook.getBook_type() != 1) && (recommendBook == null || recommendBook.getBook_type() != 2)) ? R.string.read_now : R.string.earn_watch);
                }
                qo5 qo5Var5 = (qo5) exitRecommendDialog.c;
                if (qo5Var5 != null && (imageView = qo5Var5.s) != null) {
                    imageView.setImageResource(((recommendBook == null || recommendBook.getBook_type() != 1) && (recommendBook == null || recommendBook.getBook_type() != 2)) ? R.drawable.icon_book_16 : R.drawable.icon_play_16);
                }
                List<String> tag = recommendBook != null ? recommendBook.getTag() : null;
                Context context = exitRecommendDialog.getContext();
                if (context != null) {
                    qo5 qo5Var6 = (qo5) exitRecommendDialog.c;
                    if (qo5Var6 != null && (expandableFlowLayout2 = qo5Var6.w) != null) {
                        expandableFlowLayout2.setVisibility(tag != null ? tag.isEmpty() : true ? 4 : 0);
                    }
                    qo5 qo5Var7 = (qo5) exitRecommendDialog.c;
                    if (qo5Var7 != null && (expandableFlowLayout = qo5Var7.w) != null) {
                        expandableFlowLayout.post(new be(exitRecommendDialog, 24, tag, context));
                    }
                }
                String str = exitRecommendDialog.s ? "show" : "book_switch";
                RecommendBook recommendBook2 = exitRecommendDialog.q;
                np0 np0Var2 = exitRecommendDialog.o;
                exitRecommendDialog.A(str, recommendBook2, np0Var2 != null ? np0Var2.a(iIntValue) : 0);
                exitRecommendDialog.s = false;
                break;
        }
        return Unit.a;
    }
}
