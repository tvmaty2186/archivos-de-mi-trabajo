package defpackage;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import com.google.android.material.chip.Chip;
import com.newleaf.app.android.victor.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class j61 extends wg3 {
    public final /* synthetic */ Chip q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j61(Chip chip, Chip chip2) {
        super(chip2);
        this.q = chip;
    }

    @Override // defpackage.wg3
    public final int p(float f, float f2) {
        Rect rect = Chip.x;
        Chip chip = this.q;
        return (chip.d() && chip.getCloseIconTouchBounds().contains(f, f2)) ? 1 : 0;
    }

    @Override // defpackage.wg3
    public final void q(ArrayList arrayList) {
        k61 k61Var;
        arrayList.add(0);
        Rect rect = Chip.x;
        Chip chip = this.q;
        if (!chip.d() || (k61Var = chip.e) == null || !k61Var.L || chip.f1021h == null) {
            return;
        }
        arrayList.add(1);
    }

    @Override // defpackage.wg3
    public final boolean v(int i2, int i3, Bundle bundle) {
        boolean z = false;
        if (i3 == 16) {
            Chip chip = this.q;
            if (i2 == 0) {
                return chip.performClick();
            }
            if (i2 == 1) {
                chip.playSoundEffect(0);
                View.OnClickListener onClickListener = chip.f1021h;
                if (onClickListener != null) {
                    onClickListener.onClick(chip);
                    z = true;
                }
                if (chip.t) {
                    chip.s.A(1, 1);
                }
            }
        }
        return z;
    }

    @Override // defpackage.wg3
    public final void w(l4 l4Var) {
        Chip chip = this.q;
        k61 k61Var = chip.e;
        l4Var.p(k61Var != null && k61Var.R);
        l4Var.r(chip.isClickable());
        l4Var.q(chip.getAccessibilityClassName());
        l4Var.D(chip.getText());
    }

    @Override // defpackage.wg3
    public final void x(int i2, l4 l4Var) {
        if (i2 != 1) {
            l4Var.u("");
            l4Var.o(Chip.x);
            return;
        }
        Chip chip = this.q;
        CharSequence closeIconContentDescription = chip.getCloseIconContentDescription();
        if (closeIconContentDescription != null) {
            l4Var.u(closeIconContentDescription);
        } else {
            CharSequence text = chip.getText();
            l4Var.u(chip.getContext().getString(R.string.mtrl_chip_close_icon_content_description, TextUtils.isEmpty(text) ? "" : text).trim());
        }
        l4Var.o(chip.getCloseIconTouchBoundsInt());
        l4Var.b(f4.g);
        l4Var.a.setEnabled(chip.isEnabled());
    }

    @Override // defpackage.wg3
    public final void y(int i2, boolean z) {
        if (i2 == 1) {
            Chip chip = this.q;
            chip.n = z;
            chip.refreshDrawableState();
        }
    }
}
