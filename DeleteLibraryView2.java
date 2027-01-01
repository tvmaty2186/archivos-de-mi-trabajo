package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import defpackage.a5;
import defpackage.g61;
import defpackage.goa;
import defpackage.h72;
import defpackage.ji1;
import defpackage.jx1;
import defpackage.kg;
import defpackage.lbb;
import defpackage.pe2;
import defpackage.u81;
import defpackage.xxa;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R#\u0010\u001b\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/newleaf/app/android/victor/view/DeleteLibraryView2;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lpe2;", "mOnDeleteListen", "", "setOnDeleteListen", "(Lpe2;)V", "", "isChecked", "setSelectAll", "(Z)V", "", "count", "setDeleteCount", "(I)V", "Llbb;", "kotlin.jvm.PlatformType", "s", "Lkotlin/Lazy;", "getMBinding", "()Llbb;", "mBinding", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeleteLibraryView2 extends ConstraintLayout {
    public static final /* synthetic */ int v = 0;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy mBinding;
    public pe2 t;
    public final g61 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteLibraryView2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.mBinding = kotlin.a.b(new a5(this, 27));
        g61 g61Var = new g61(this, 3);
        this.u = g61Var;
        lbb mBinding = getMBinding();
        setVisibility(4);
        mBinding.u.setOnClickListener(new h72(3));
        goa.n(new jx1(this, 4), mBinding.t);
        mBinding.w.setOnClickListener(new kg(mBinding, 25));
        mBinding.q.setOnCheckedChangeListener(g61Var);
    }

    private final lbb getMBinding() {
        return (lbb) this.mBinding.getValue();
    }

    public static void q(DeleteLibraryView2 deleteLibraryView2) {
        deleteLibraryView2.setVisibility(0);
        RelativeLayout relativeLayout = deleteLibraryView2.getMBinding().u;
        relativeLayout.getClass();
        relativeLayout.setVisibility(0);
    }

    public final void r() {
        lbb mBinding = getMBinding();
        mBinding.q.setOnCheckedChangeListener(null);
        CheckBox checkBox = mBinding.q;
        checkBox.setChecked(false);
        checkBox.setOnCheckedChangeListener(this.u);
        setDeleteCount(0);
        setVisibility(8);
        RelativeLayout relativeLayout = mBinding.u;
        relativeLayout.getClass();
        relativeLayout.setVisibility(8);
    }

    public final void s() {
        Context context = getContext();
        context.getClass();
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(xxa.a.Y() ? R.dimen.main_bottom_navigation_floating_occupied_height : R.dimen.main_bottom_navigation_height);
        ViewGroup.LayoutParams layoutParams = getMBinding().u.getLayoutParams();
        if (layoutParams.height != dimensionPixelSize) {
            layoutParams.height = dimensionPixelSize;
            getMBinding().u.setLayoutParams(layoutParams);
        }
        if (getMeasuredHeight() <= 0) {
            post(new u81(this, 24));
            return;
        }
        setVisibility(0);
        RelativeLayout relativeLayout = getMBinding().u;
        relativeLayout.getClass();
        relativeLayout.setVisibility(0);
    }

    public final void setDeleteCount(int count) {
        if (count <= 0) {
            getMBinding().v.setText(ji1.o(R.string.delete));
            getMBinding().v.setTextColor(ji1.g(R.color.color_ffffff_alpha_30));
            getMBinding().s.setImageResource(R.drawable.icon_dialog_delete_none);
            return;
        }
        TextView textView = getMBinding().v;
        Locale locale = Locale.ENGLISH;
        String string = getContext().getString(R.string.delete_count);
        string.getClass();
        textView.setText(String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(count)}, 1)));
        getMBinding().v.setTextColor(ji1.g(R.color.color_ffffff_alpha_90));
        getMBinding().s.setImageResource(R.drawable.icon_dialog_delete);
    }

    public final void setOnDeleteListen(@Nullable pe2 mOnDeleteListen) {
        this.t = mOnDeleteListen;
    }

    public final void setSelectAll(boolean isChecked) {
        getMBinding().q.setOnCheckedChangeListener(null);
        getMBinding().q.setChecked(isChecked);
        getMBinding().q.setOnCheckedChangeListener(this.u);
    }
}
