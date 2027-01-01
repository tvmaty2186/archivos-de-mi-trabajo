package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import defpackage.a5;
import defpackage.b52;
import defpackage.goa;
import defpackage.h72;
import defpackage.ji1;
import defpackage.kg;
import defpackage.me2;
import defpackage.ne2;
import defpackage.oe2;
import defpackage.u8b;
import defpackage.z7b;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\bB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014R#\u0010\u001b\u001a\n \u0016*\u0004\u0018\u00010\u00150\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, d2 = {"Lcom/newleaf/app/android/victor/view/DeleteLibraryView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Loe2;", "mOnDeleteListen", "", "setOnDeleteListen", "(Loe2;)V", "", "isChecked", "setSelectAll", "(Z)V", "", "count", "setDeleteCount", "(I)V", "Lz7b;", "kotlin.jvm.PlatformType", "s", "Lkotlin/Lazy;", "getMBinding", "()Lz7b;", "mBinding", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class DeleteLibraryView extends ConstraintLayout {
    public static final /* synthetic */ int u = 0;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy mBinding;
    public final me2 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeleteLibraryView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.mBinding = kotlin.a.b(new a5(this, 26));
        me2 me2Var = new me2(this);
        this.t = me2Var;
        z7b mBinding = getMBinding();
        setVisibility(4);
        goa.n(new ne2(this, 0), mBinding.x);
        mBinding.u.setOnClickListener(new h72(2));
        goa.n(new b52(this), mBinding.t);
        mBinding.v.setOnClickListener(new h72(2));
        mBinding.z.setOnClickListener(new kg(mBinding, 24));
        mBinding.q.setOnCheckedChangeListener(me2Var);
    }

    private final z7b getMBinding() {
        return (z7b) this.mBinding.getValue();
    }

    public final void q() {
        z7b mBinding = getMBinding();
        mBinding.q.setOnCheckedChangeListener(null);
        CheckBox checkBox = mBinding.q;
        checkBox.setChecked(false);
        checkBox.setOnCheckedChangeListener(this.t);
        setDeleteCount(0);
        RelativeLayout relativeLayout = mBinding.u;
        relativeLayout.getClass();
        u8b.h(relativeLayout, new ne2(this, 1));
        RelativeLayout relativeLayout2 = mBinding.v;
        relativeLayout2.getClass();
        u8b.i(relativeLayout2, 300L);
    }

    public final void setDeleteCount(int count) {
        if (count <= 0) {
            getMBinding().y.setText(ji1.o(R.string.delete));
            getMBinding().y.setTextColor(ji1.g(R.color.color_ffffff_alpha_30));
            getMBinding().s.setImageResource(R.drawable.icon_dialog_delete_none);
            return;
        }
        TextView textView = getMBinding().y;
        Locale locale = Locale.ENGLISH;
        String string = getContext().getString(R.string.delete_count);
        string.getClass();
        textView.setText(String.format(locale, string, Arrays.copyOf(new Object[]{Integer.valueOf(count)}, 1)));
        getMBinding().y.setTextColor(ji1.g(R.color.color_ffffff_alpha_90));
        getMBinding().s.setImageResource(R.drawable.icon_dialog_delete);
    }

    public final void setSelectAll(boolean isChecked) {
        getMBinding().q.setOnCheckedChangeListener(null);
        getMBinding().q.setChecked(isChecked);
        getMBinding().q.setOnCheckedChangeListener(this.t);
    }

    public final void setOnDeleteListen(@Nullable oe2 mOnDeleteListen) {
    }
}
