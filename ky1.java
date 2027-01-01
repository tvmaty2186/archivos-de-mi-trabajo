package defpackage;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;
import com.newleaf.app.android.victor.share.ShareManager$ShareType;
import com.newleaf.app.android.victor.share.bean.ShareBean;
import com.newleaf.app.android.victor.share.ui.CustomShareDialog;
import defpackage.b72;
import defpackage.hy1;
import defpackage.jy1;
import defpackage.ki1;
import defpackage.l2c;
import defpackage.xi9;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class ky1 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ CustomShareDialog a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ky1(CustomShareDialog customShareDialog, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_custom_share_layout);
        this.a = customShareDialog;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, final ShareBean shareBean) {
        holder.getClass();
        shareBean.getClass();
        super.onBindViewHolder(holder, shareBean);
        w7b dataBinding = holder.getDataBinding();
        n75 n75Var = dataBinding instanceof n75 ? (n75) dataBinding : null;
        if (n75Var != null) {
            n75Var.r.setImageResource(shareBean.getImg());
            n75Var.s.setText(shareBean.getName());
            ConstraintLayout constraintLayout = n75Var.q;
            final CustomShareDialog customShareDialog = this.a;
            goa.n(new Function0() { // from class: com.newleaf.app.android.victor.share.ui.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    int i2 = jy1.$EnumSwitchMapping$0[shareBean.getId().ordinal()];
                    CustomShareDialog customShareDialog2 = customShareDialog;
                    if (i2 == 1) {
                        Activity activityB = CustomShareDialog.B(customShareDialog2.getContext());
                        if (activityB != null) {
                            customShareDialog2.j = true;
                            b72 b72Var = xi9.a;
                            xi9.d(activityB, ShareManager$ShareType.FACEBOOK, customShareDialog2.k, customShareDialog2.l, customShareDialog2.n, new hy1(customShareDialog2, 1));
                            ki1.C(androidx.lifecycle.b.a(customShareDialog2), null, null, new CustomShareDialog$initView$3$2$1$onBindViewHolder$1$1$1$2(customShareDialog2, null), 3);
                        }
                        CustomShareDialog.y(customShareDialog2, "fb");
                    } else if (i2 == 2) {
                        Activity activityB2 = CustomShareDialog.B(customShareDialog2.getContext());
                        if (activityB2 != null) {
                            customShareDialog2.j = true;
                            b72 b72Var2 = xi9.a;
                            xi9.d(activityB2, ShareManager$ShareType.TWITTER, customShareDialog2.k, customShareDialog2.l, customShareDialog2.n, new hy1(customShareDialog2, 2));
                            ki1.C(androidx.lifecycle.b.a(customShareDialog2), null, null, new CustomShareDialog$initView$3$2$1$onBindViewHolder$1$1$2$2(customShareDialog2, null), 3);
                        }
                        CustomShareDialog.y(customShareDialog2, "tw");
                    } else if (i2 == 3) {
                        try {
                            customShareDialog2.j = true;
                            ClipData clipDataNewPlainText = ClipData.newPlainText("ShareLinkCopy", customShareDialog2.l);
                            ClipboardManager clipboardManager = (ClipboardManager) customShareDialog2.f2325h.getValue();
                            if (clipboardManager != null) {
                                clipboardManager.setPrimaryClip(clipDataNewPlainText);
                            }
                            String string = customShareDialog2.getString(R.string.share_copy_link_success);
                            string.getClass();
                            CustomShareDialog.A(customShareDialog2, string, true);
                            CustomShareDialog.z(customShareDialog2);
                            CustomShareDialog.y(customShareDialog2, "link");
                            customShareDialog2.dismissAllowingStateLoss();
                        } catch (Exception e) {
                            e.printStackTrace();
                            customShareDialog2.j = false;
                            String string2 = customShareDialog2.getString(R.string.no_clipboard_permission);
                            string2.getClass();
                            CustomShareDialog.A(customShareDialog2, string2, false);
                        }
                    } else {
                        if (i2 != 4) {
                            l2c.g();
                            return null;
                        }
                        Activity activityB3 = CustomShareDialog.B(customShareDialog2.getContext());
                        if (activityB3 != null) {
                            customShareDialog2.j = true;
                            b72 b72Var3 = xi9.a;
                            xi9.d(activityB3, ShareManager$ShareType.SYSTEM, customShareDialog2.k, customShareDialog2.l, customShareDialog2.n, new hy1(customShareDialog2, 3));
                        }
                        CustomShareDialog.y(customShareDialog2, "more");
                        customShareDialog2.dismissAllowingStateLoss();
                    }
                    return Unit.a;
                }
            }, constraintLayout);
        }
    }
}
