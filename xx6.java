package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.c0;
import androidx.recyclerview.widget.q;
import com.google.android.material.internal.NavigationMenuItemView;
import com.newleaf.app.android.victor.R;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class xx6 extends q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ArrayList f4600i = new ArrayList();
    public qh6 j;
    public boolean k;
    public final /* synthetic */ fy6 l;

    public xx6(fy6 fy6Var) {
        this.l = fy6Var;
        a();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void a() {
        boolean z;
        if (this.k) {
            return;
        }
        this.k = true;
        ArrayList arrayList = this.f4600i;
        arrayList.clear();
        arrayList.add(new yx6());
        fy6 fy6Var = this.l;
        int size = fy6Var.c.m().size();
        boolean z2 = false;
        int i2 = -1;
        int i3 = 0;
        boolean z3 = false;
        int size2 = 0;
        while (i3 < size) {
            qh6 qh6Var = (qh6) fy6Var.c.m().get(i3);
            if (qh6Var.isChecked()) {
                b(qh6Var);
            }
            if (qh6Var.isCheckable()) {
                qh6Var.f(z2);
            }
            if (qh6Var.hasSubMenu()) {
                k0a k0aVar = qh6Var.o;
                if (k0aVar.hasVisibleItems()) {
                    if (i3 != 0) {
                        arrayList.add(new ay6(fy6Var.A, z2 ? 1 : 0));
                    }
                    arrayList.add(new by6(qh6Var));
                    int size3 = k0aVar.f.size();
                    int i4 = z2 ? 1 : 0;
                    int i5 = i4;
                    while (i4 < size3) {
                        qh6 qh6Var2 = (qh6) k0aVar.getItem(i4);
                        if (qh6Var2.isVisible()) {
                            if (i5 == 0 && qh6Var2.getIcon() != null) {
                                i5 = 1;
                            }
                            if (qh6Var2.isCheckable()) {
                                qh6Var2.f(z2);
                            }
                            if (qh6Var.isChecked()) {
                                b(qh6Var);
                            }
                            arrayList.add(new by6(qh6Var2));
                        }
                        i4++;
                        z2 = false;
                    }
                    if (i5 != 0) {
                        int size4 = arrayList.size();
                        for (int size5 = arrayList.size(); size5 < size4; size5++) {
                            ((by6) arrayList.get(size5)).b = true;
                        }
                    }
                }
                z = true;
            } else {
                int i6 = qh6Var.b;
                if (i6 != i2) {
                    size2 = arrayList.size();
                    z3 = qh6Var.getIcon() != null;
                    if (i3 != 0) {
                        size2++;
                        int i7 = fy6Var.A;
                        arrayList.add(new ay6(i7, i7));
                    }
                } else {
                    if (!z3 && qh6Var.getIcon() != null) {
                        int size6 = arrayList.size();
                        for (int i8 = size2; i8 < size6; i8++) {
                            ((by6) arrayList.get(i8)).b = true;
                        }
                        z = true;
                        z3 = true;
                    }
                    by6 by6Var = new by6(qh6Var);
                    by6Var.b = z3;
                    arrayList.add(by6Var);
                    i2 = i6;
                }
                z = true;
                by6 by6Var2 = new by6(qh6Var);
                by6Var2.b = z3;
                arrayList.add(by6Var2);
                i2 = i6;
            }
            i3++;
            z2 = false;
        }
        this.k = z2 ? 1 : 0;
    }

    public final void b(qh6 qh6Var) {
        if (this.j == qh6Var || !qh6Var.isCheckable()) {
            return;
        }
        qh6 qh6Var2 = this.j;
        if (qh6Var2 != null) {
            qh6Var2.setChecked(false);
        }
        this.j = qh6Var;
        qh6Var.setChecked(true);
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemCount() {
        return this.f4600i.size();
    }

    @Override // androidx.recyclerview.widget.q
    public final long getItemId(int i2) {
        return i2;
    }

    @Override // androidx.recyclerview.widget.q
    public final int getItemViewType(int i2) {
        zx6 zx6Var = (zx6) this.f4600i.get(i2);
        if (zx6Var instanceof ay6) {
            return 2;
        }
        if (zx6Var instanceof yx6) {
            return 3;
        }
        if (zx6Var instanceof by6) {
            return ((by6) zx6Var).a.hasSubMenu() ? 1 : 0;
        }
        my5.h("Unknown item type.");
        return 0;
    }

    @Override // androidx.recyclerview.widget.q
    public final void onBindViewHolder(c0 c0Var, int i2) {
        ey6 ey6Var = (ey6) c0Var;
        int itemViewType = getItemViewType(i2);
        ArrayList arrayList = this.f4600i;
        fy6 fy6Var = this.l;
        if (itemViewType != 0) {
            if (itemViewType != 1) {
                if (itemViewType != 2) {
                    return;
                }
                ay6 ay6Var = (ay6) arrayList.get(i2);
                ey6Var.itemView.setPadding(fy6Var.s, ay6Var.a, fy6Var.t, ay6Var.b);
                return;
            }
            TextView textView = (TextView) ey6Var.itemView;
            textView.setText(((by6) arrayList.get(i2)).a.e);
            textView.setTextAppearance(fy6Var.g);
            textView.setPadding(fy6Var.u, textView.getPaddingTop(), fy6Var.v, textView.getPaddingBottom());
            ColorStateList colorStateList = fy6Var.f2809h;
            if (colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
            d7b.o(textView, new wx6(this, i2, true));
            return;
        }
        NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) ey6Var.itemView;
        navigationMenuItemView.setIconTintList(fy6Var.l);
        navigationMenuItemView.setTextAppearance(fy6Var.f2810i);
        ColorStateList colorStateList2 = fy6Var.k;
        if (colorStateList2 != null) {
            navigationMenuItemView.setTextColor(colorStateList2);
        }
        Drawable drawable = fy6Var.m;
        Drawable drawableNewDrawable = drawable != null ? drawable.getConstantState().newDrawable() : null;
        WeakHashMap weakHashMap = d7b.a;
        navigationMenuItemView.setBackground(drawableNewDrawable);
        RippleDrawable rippleDrawable = fy6Var.n;
        if (rippleDrawable != null) {
            navigationMenuItemView.setForeground(rippleDrawable.getConstantState().newDrawable());
        }
        by6 by6Var = (by6) arrayList.get(i2);
        navigationMenuItemView.setNeedsEmptyIcon(by6Var.b);
        int i3 = fy6Var.o;
        int i4 = fy6Var.p;
        navigationMenuItemView.setPadding(i3, i4, i3, i4);
        navigationMenuItemView.setIconPadding(fy6Var.q);
        if (fy6Var.w) {
            navigationMenuItemView.setIconSize(fy6Var.r);
        }
        navigationMenuItemView.setMaxLines(fy6Var.y);
        qh6 qh6Var = by6Var.a;
        navigationMenuItemView.y = fy6Var.j;
        navigationMenuItemView.c(qh6Var);
        d7b.o(navigationMenuItemView, new wx6(this, i2, false));
    }

    @Override // androidx.recyclerview.widget.q
    public final c0 onCreateViewHolder(ViewGroup viewGroup, int i2) {
        fy6 fy6Var = this.l;
        if (i2 == 0) {
            LayoutInflater layoutInflater = fy6Var.f;
            g5 g5Var = fy6Var.C;
            dy6 dy6Var = new dy6(layoutInflater.inflate(R.layout.design_navigation_item, viewGroup, false));
            dy6Var.itemView.setOnClickListener(g5Var);
            return dy6Var;
        }
        if (i2 == 1) {
            return new vx6(fy6Var.f.inflate(R.layout.design_navigation_item_subheader, viewGroup, false));
        }
        if (i2 == 2) {
            return new vx6(fy6Var.f.inflate(R.layout.design_navigation_item_separator, viewGroup, false));
        }
        if (i2 != 3) {
            return null;
        }
        return new vx6(fy6Var.b);
    }

    @Override // androidx.recyclerview.widget.q
    public final void onViewRecycled(c0 c0Var) {
        ey6 ey6Var = (ey6) c0Var;
        if (ey6Var instanceof dy6) {
            NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) ey6Var.itemView;
            FrameLayout frameLayout = navigationMenuItemView.A;
            if (frameLayout != null) {
                frameLayout.removeAllViews();
            }
            navigationMenuItemView.z.setCompoundDrawables(null, null, null, null);
        }
    }
}
