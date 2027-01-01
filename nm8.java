package defpackage;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.crazymaple.reelshort.novel.manager.ThemeColor;
import com.crazymaple.reelshort.novel.read.dialog.ReadSettingDialog;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class nm8 extends QuickMultiTypeViewHolder {
    public final /* synthetic */ ReadSettingDialog a;
    public final /* synthetic */ cl2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nm8(ReadSettingDialog readSettingDialog, cl2 cl2Var, ds5 ds5Var) {
        super(ds5Var, 0, R.layout.item_novel_color_layout);
        this.a = readSettingDialog;
        this.b = cl2Var;
    }

    @Override // com.newleaf.app.android.victor.base.multitype.QuickMultiTypeViewHolder
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(QuickMultiTypeViewHolder.Holder holder, ThemeColor themeColor) {
        holder.getClass();
        themeColor.getClass();
        super.onBindViewHolder(holder, themeColor);
        w7b dataBinding = holder.getDataBinding();
        vb5 vb5Var = dataBinding instanceof vb5 ? (vb5) dataBinding : null;
        if (vb5Var != null) {
            ConstraintLayout constraintLayout = vb5Var.q;
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(Color.parseColor(themeColor.getBg_color()));
            gradientDrawable.setCornerRadius(z69.a(4.0f));
            if (themeColor.isSelected()) {
                gradientDrawable.setStroke(goa.e(0.5f), themeColor.getBoard_bg_type() != 0 ? ji1.g(R.color.novel_line_outline) : ji1.g(R.color.texticon_primary));
            } else if (themeColor.getId() != 0) {
                gradientDrawable.setStroke(goa.e(0.5f), ji1.g(R.color.novel_line_divider));
            }
            constraintLayout.setBackground(gradientDrawable);
            vb5Var.r.setImageResource(themeColor.getId() == 0 ? R.drawable.icon_theme_color_night : R.drawable.icon_theme_color_custom);
            jr0.L(new ft6(themeColor, 15, this.a, this.b), constraintLayout);
        }
    }
}
