package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.q;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.ItemViewDelegate;
import com.newleaf.app.android.victor.base.multitype.ObservableListMultiTypeAdapter;
import com.newleaf.app.android.victor.hall.bean.KoGradeContent;
import com.newleaf.app.android.victor.hall.bean.KoGradeTag;
import com.newleaf.app.android.victor.hall.bean.KoreanRating;
import com.newleaf.app.android.victor.player.view.SafeLinearLayoutManager;
import defpackage.aab;
import defpackage.goa;
import defpackage.pq1;
import defpackage.ql9;
import defpackage.qm5;
import defpackage.rm5;
import defpackage.uo4;
import defpackage.w7b;
import defpackage.xz8;
import defpackage.z02;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/newleaf/app/android/victor/view/KoLevelTagView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Laab;", "getMBinding", "()Laab;", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class KoLevelTagView extends ConstraintLayout {
    public static final /* synthetic */ int u = 0;
    public boolean s;
    public aab t;

    public /* synthetic */ KoLevelTagView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }

    private final aab getMBinding() {
        if (this.t == null) {
            w7b w7bVarC = z02.c(LayoutInflater.from(getContext()), R.layout.view_ko_level_tag_layout, this, true);
            w7bVarC.getClass();
            this.t = (aab) w7bVarC;
        }
        aab aabVar = this.t;
        aabVar.getClass();
        return aabVar;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getMBinding().r.getAdapter() != null) {
            return;
        }
        q();
        goa.n(new uo4(26), this);
    }

    public final void q() {
        aab aabVar = this.t;
        if (aabVar != null) {
            RecyclerView recyclerView = aabVar.r;
            Context context = getContext();
            context.getClass();
            recyclerView.setLayoutManager(new SafeLinearLayoutManager(context, 0, false));
            recyclerView.addItemDecoration(new ql9(0, 0, goa.e(4.0f), 0, 0, 0, null, 112));
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = new ObservableListMultiTypeAdapter();
            observableListMultiTypeAdapter.register(String.class, (ItemViewDelegate) new qm5(xz8.D(this), 4, R.layout.item_ko_level_tag_icon_layout));
            observableListMultiTypeAdapter.register(Integer.class, (ItemViewDelegate) new rm5(this, xz8.D(this)));
            recyclerView.setAdapter(observableListMultiTypeAdapter);
        }
    }

    public final void r(KoreanRating koreanRating, boolean z) {
        String gradeCompany;
        String gradeCompany2;
        if (getMBinding().r.getAdapter() == null) {
            q();
            goa.n(new uo4(27), this);
        }
        aab aabVar = this.t;
        if (aabVar != null) {
            ConstraintLayout constraintLayout = aabVar.q;
            AppCompatTextView appCompatTextView = aabVar.t;
            View view = aabVar.v;
            AppCompatTextView appCompatTextView2 = aabVar.u;
            this.s = z;
            if (z) {
                View view2 = aabVar.w;
                view2.getClass();
                view2.setVisibility(8);
            }
            String gradeApprovalNum = koreanRating.getGradeApprovalNum();
            if (gradeApprovalNum == null || gradeApprovalNum.length() == 0 || (gradeCompany2 = koreanRating.getGradeCompany()) == null || gradeCompany2.length() == 0 || !z) {
                view.getClass();
                view.setVisibility(8);
            } else {
                view.getClass();
                view.setVisibility(0);
            }
            AppCompatTextView appCompatTextView3 = aabVar.s;
            String gradeApprovalNum2 = koreanRating.getGradeApprovalNum();
            if (gradeApprovalNum2 == null) {
                gradeApprovalNum2 = "";
            }
            appCompatTextView3.setText(gradeApprovalNum2);
            String gradeCompany3 = koreanRating.getGradeCompany();
            if (gradeCompany3 == null) {
                gradeCompany3 = "";
            }
            appCompatTextView.setText(gradeCompany3);
            if (!z) {
                appCompatTextView.setVisibility(8);
            }
            String gradeApprovalNum3 = koreanRating.getGradeApprovalNum();
            if ((gradeApprovalNum3 == null || gradeApprovalNum3.length() == 0) && ((gradeCompany = koreanRating.getGradeCompany()) == null || gradeCompany.length() == 0)) {
                constraintLayout.getClass();
                constraintLayout.setVisibility(8);
            } else {
                constraintLayout.getClass();
                constraintLayout.setVisibility(0);
            }
            String gradeTips = koreanRating.getGradeTips();
            if (gradeTips == null) {
                gradeTips = "";
            }
            appCompatTextView2.setText(gradeTips);
            appCompatTextView2.setTextColor(pq1.getColor(appCompatTextView2.getContext(), z ? R.color.texticon_tertiary : R.color.texticon_secondary));
            appCompatTextView2.setVisibility(gradeTips.length() > 0 ? 0 : 8);
            ArrayList arrayList = new ArrayList();
            KoGradeTag gradeTag = koreanRating.getGradeTag();
            if (gradeTag != null) {
                String icon = gradeTag.getIcon();
                if (icon == null) {
                    icon = "";
                }
                arrayList.add(icon);
                List<KoGradeContent> gradeContent = koreanRating.getGradeContent();
                if (gradeContent != null && (!gradeContent.isEmpty())) {
                    arrayList.add(1);
                }
            }
            List<KoGradeContent> gradeContent2 = koreanRating.getGradeContent();
            if (gradeContent2 != null) {
                Iterator<T> it = gradeContent2.iterator();
                while (it.hasNext()) {
                    String icon2 = ((KoGradeContent) it.next()).getIcon();
                    if (icon2 == null) {
                        icon2 = "";
                    }
                    arrayList.add(icon2);
                }
            }
            q adapter = aabVar.r.getAdapter();
            ObservableListMultiTypeAdapter observableListMultiTypeAdapter = adapter instanceof ObservableListMultiTypeAdapter ? (ObservableListMultiTypeAdapter) adapter : null;
            if (observableListMultiTypeAdapter != null) {
                observableListMultiTypeAdapter.setItems(arrayList);
                observableListMultiTypeAdapter.notifyItemRangeChanged(0, observableListMultiTypeAdapter.getItems().size());
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KoLevelTagView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KoLevelTagView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KoLevelTagView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }
}
