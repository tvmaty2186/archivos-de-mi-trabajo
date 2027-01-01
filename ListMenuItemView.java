package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.TextView;
import defpackage.ef8;
import defpackage.ei6;
import defpackage.hh6;
import defpackage.jw;
import defpackage.qh6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ListMenuItemView extends LinearLayout implements ei6, AbsListView.SelectionBoundsAdjuster {
    public qh6 a;
    public ImageView b;
    public RadioButton c;
    public TextView d;
    public CheckBox e;
    public TextView f;
    public ImageView g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ImageView f83h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f84i;
    public final Drawable j;
    public final int k;
    public final Context l;
    public boolean m;
    public final Drawable n;
    public final boolean o;
    public LayoutInflater p;
    public boolean q;

    public ListMenuItemView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet);
        jw jwVarQ = jw.q(getContext(), attributeSet, ef8.t, i2);
        this.j = jwVarQ.h(5);
        TypedArray typedArray = (TypedArray) jwVarQ.b;
        this.k = typedArray.getResourceId(1, -1);
        this.m = typedArray.getBoolean(7, false);
        this.l = context;
        this.n = jwVarQ.h(8);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, new int[]{R.attr.divider}, com.newleaf.app.android.victor.R.attr.dropDownListViewStyle, 0);
        this.o = typedArrayObtainStyledAttributes.hasValue(0);
        jwVarQ.r();
        typedArrayObtainStyledAttributes.recycle();
    }

    private LayoutInflater getInflater() {
        if (this.p == null) {
            this.p = LayoutInflater.from(getContext());
        }
        return this.p;
    }

    private void setSubMenuArrowVisible(boolean z) {
        ImageView imageView = this.g;
        if (imageView != null) {
            imageView.setVisibility(z ? 0 : 8);
        }
    }

    @Override // android.widget.AbsListView.SelectionBoundsAdjuster
    public final void adjustListItemSelectionBounds(Rect rect) {
        ImageView imageView = this.f83h;
        if (imageView == null || imageView.getVisibility() != 0) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f83h.getLayoutParams();
        rect.top = this.f83h.getHeight() + layoutParams.topMargin + layoutParams.bottomMargin + rect.top;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x0053  */
    @Override // defpackage.ei6
    public final void c(qh6 qh6Var) {
        boolean z;
        int i2;
        String string;
        this.a = qh6Var;
        boolean zIsVisible = qh6Var.isVisible();
        hh6 hh6Var = qh6Var.n;
        setVisibility(zIsVisible ? 0 : 8);
        setTitle(qh6Var.e);
        setCheckable(qh6Var.isCheckable());
        if (hh6Var.p()) {
            if ((hh6Var.o() ? qh6Var.j : qh6Var.f3966h) != 0) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        hh6Var.o();
        if (z) {
            qh6 qh6Var2 = this.a;
            hh6 hh6Var2 = qh6Var2.n;
            if (hh6Var2.p()) {
                i2 = (hh6Var2.o() ? qh6Var2.j : qh6Var2.f3966h) == 0 ? 8 : 0;
            }
        }
        if (i2 == 0) {
            TextView textView = this.f;
            qh6 qh6Var3 = this.a;
            hh6 hh6Var3 = qh6Var3.n;
            Context context = hh6Var3.a;
            char c = hh6Var3.o() ? qh6Var3.j : qh6Var3.f3966h;
            if (c == 0) {
                string = "";
            } else {
                Resources resources = context.getResources();
                StringBuilder sb = new StringBuilder();
                if (ViewConfiguration.get(context).hasPermanentMenuKey()) {
                    sb.append(resources.getString(com.newleaf.app.android.victor.R.string.abc_prepend_shortcut_label));
                }
                int i3 = hh6Var3.o() ? qh6Var3.k : qh6Var3.f3967i;
                qh6.c(i3, 65536, resources.getString(com.newleaf.app.android.victor.R.string.abc_menu_meta_shortcut_label), sb);
                qh6.c(i3, 4096, resources.getString(com.newleaf.app.android.victor.R.string.abc_menu_ctrl_shortcut_label), sb);
                qh6.c(i3, 2, resources.getString(com.newleaf.app.android.victor.R.string.abc_menu_alt_shortcut_label), sb);
                qh6.c(i3, 1, resources.getString(com.newleaf.app.android.victor.R.string.abc_menu_shift_shortcut_label), sb);
                qh6.c(i3, 4, resources.getString(com.newleaf.app.android.victor.R.string.abc_menu_sym_shortcut_label), sb);
                qh6.c(i3, 8, resources.getString(com.newleaf.app.android.victor.R.string.abc_menu_function_shortcut_label), sb);
                if (c == '\b') {
                    sb.append(resources.getString(com.newleaf.app.android.victor.R.string.abc_menu_delete_shortcut_label));
                } else if (c == '\n') {
                    sb.append(resources.getString(com.newleaf.app.android.victor.R.string.abc_menu_enter_shortcut_label));
                } else if (c != ' ') {
                    sb.append(c);
                } else {
                    sb.append(resources.getString(com.newleaf.app.android.victor.R.string.abc_menu_space_shortcut_label));
                }
                string = sb.toString();
            }
            textView.setText(string);
        }
        if (this.f.getVisibility() != i2) {
            this.f.setVisibility(i2);
        }
        setIcon(qh6Var.getIcon());
        setEnabled(qh6Var.isEnabled());
        setSubMenuArrowVisible(qh6Var.hasSubMenu());
        setContentDescription(qh6Var.q);
    }

    @Override // defpackage.ei6
    public qh6 getItemData() {
        return this.a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        setBackground(this.j);
        TextView textView = (TextView) findViewById(com.newleaf.app.android.victor.R.id.title);
        this.d = textView;
        int i2 = this.k;
        if (i2 != -1) {
            textView.setTextAppearance(this.l, i2);
        }
        this.f = (TextView) findViewById(com.newleaf.app.android.victor.R.id.shortcut);
        ImageView imageView = (ImageView) findViewById(com.newleaf.app.android.victor.R.id.submenuarrow);
        this.g = imageView;
        if (imageView != null) {
            imageView.setImageDrawable(this.n);
        }
        this.f83h = (ImageView) findViewById(com.newleaf.app.android.victor.R.id.group_divider);
        this.f84i = (LinearLayout) findViewById(com.newleaf.app.android.victor.R.id.content);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i2, int i3) {
        if (this.b != null && this.m) {
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.b.getLayoutParams();
            int i4 = layoutParams.height;
            if (i4 > 0 && layoutParams2.width <= 0) {
                layoutParams2.width = i4;
            }
        }
        super.onMeasure(i2, i3);
    }

    public void setCheckable(boolean z) {
        CompoundButton compoundButton;
        View view;
        if (!z && this.c == null && this.e == null) {
            return;
        }
        if ((this.a.x & 4) != 0) {
            if (this.c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(com.newleaf.app.android.victor.R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.c = radioButton;
                LinearLayout linearLayout = this.f84i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.c;
            view = this.e;
        } else {
            if (this.e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(com.newleaf.app.android.victor.R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.e = checkBox;
                LinearLayout linearLayout2 = this.f84i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.e;
            view = this.c;
        }
        if (z) {
            compoundButton.setChecked(this.a.isChecked());
            if (compoundButton.getVisibility() != 0) {
                compoundButton.setVisibility(0);
            }
            if (view == null || view.getVisibility() == 8) {
                return;
            }
            view.setVisibility(8);
            return;
        }
        CheckBox checkBox2 = this.e;
        if (checkBox2 != null) {
            checkBox2.setVisibility(8);
        }
        RadioButton radioButton2 = this.c;
        if (radioButton2 != null) {
            radioButton2.setVisibility(8);
        }
    }

    public void setChecked(boolean z) {
        CompoundButton compoundButton;
        if ((this.a.x & 4) != 0) {
            if (this.c == null) {
                RadioButton radioButton = (RadioButton) getInflater().inflate(com.newleaf.app.android.victor.R.layout.abc_list_menu_item_radio, (ViewGroup) this, false);
                this.c = radioButton;
                LinearLayout linearLayout = this.f84i;
                if (linearLayout != null) {
                    linearLayout.addView(radioButton, -1);
                } else {
                    addView(radioButton, -1);
                }
            }
            compoundButton = this.c;
        } else {
            if (this.e == null) {
                CheckBox checkBox = (CheckBox) getInflater().inflate(com.newleaf.app.android.victor.R.layout.abc_list_menu_item_checkbox, (ViewGroup) this, false);
                this.e = checkBox;
                LinearLayout linearLayout2 = this.f84i;
                if (linearLayout2 != null) {
                    linearLayout2.addView(checkBox, -1);
                } else {
                    addView(checkBox, -1);
                }
            }
            compoundButton = this.e;
        }
        compoundButton.setChecked(z);
    }

    public void setForceShowIcon(boolean z) {
        this.q = z;
        this.m = z;
    }

    public void setGroupDividerEnabled(boolean z) {
        ImageView imageView = this.f83h;
        if (imageView != null) {
            imageView.setVisibility((this.o || !z) ? 8 : 0);
        }
    }

    public void setIcon(Drawable drawable) {
        hh6 hh6Var = this.a.n;
        boolean z = this.q;
        if (z || this.m) {
            ImageView imageView = this.b;
            if (imageView == null && drawable == null && !this.m) {
                return;
            }
            if (imageView == null) {
                ImageView imageView2 = (ImageView) getInflater().inflate(com.newleaf.app.android.victor.R.layout.abc_list_menu_item_icon, (ViewGroup) this, false);
                this.b = imageView2;
                LinearLayout linearLayout = this.f84i;
                if (linearLayout != null) {
                    linearLayout.addView(imageView2, 0);
                } else {
                    addView(imageView2, 0);
                }
            }
            if (drawable == null && !this.m) {
                this.b.setVisibility(8);
                return;
            }
            ImageView imageView3 = this.b;
            if (!z) {
                drawable = null;
            }
            imageView3.setImageDrawable(drawable);
            if (this.b.getVisibility() != 0) {
                this.b.setVisibility(0);
            }
        }
    }

    public void setTitle(CharSequence charSequence) {
        TextView textView = this.d;
        if (charSequence == null) {
            if (textView.getVisibility() != 8) {
                this.d.setVisibility(8);
            }
        } else {
            textView.setText(charSequence);
            if (this.d.getVisibility() != 0) {
                this.d.setVisibility(0);
            }
        }
    }

    public ListMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.newleaf.app.android.victor.R.attr.listMenuViewStyle);
    }
}
