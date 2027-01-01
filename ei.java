package defpackage;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.appcompat.app.AlertController$RecycleListView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.core.widget.NestedScrollView;
import com.newleaf.app.android.victor.R;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ei extends fu implements DialogInterface {
    public final ci f;

    public ei(ContextThemeWrapper contextThemeWrapper, int i2) {
        super(contextThemeWrapper, i(i2, contextThemeWrapper));
        this.f = new ci(getContext(), this, getWindow());
    }

    public static int i(int i2, Context context) {
        if (((i2 >>> 24) & 255) >= 1) {
            return i2;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // defpackage.fu, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i2;
        ListAdapter listAdapter;
        View viewFindViewById;
        super.onCreate(bundle);
        ci ciVar = this.f;
        ciVar.b.setContentView(ciVar.z);
        Context context = ciVar.a;
        Window window = ciVar.c;
        View viewFindViewById2 = window.findViewById(R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R.id.customPanel);
        View view = ciVar.g;
        if (view == null) {
            view = null;
        }
        boolean z = view != null;
        if (!z || !ci.a(view)) {
            window.setFlags(131072, 131072);
        }
        if (z) {
            FrameLayout frameLayout = (FrameLayout) window.findViewById(R.id.custom);
            frameLayout.addView(view, new ViewGroup.LayoutParams(-1, -1));
            if (ciVar.f445h) {
                frameLayout.setPadding(0, 0, 0, 0);
            }
            if (ciVar.f != null) {
                ((LinearLayout.LayoutParams) ((LinearLayoutCompat.LayoutParams) viewGroup.getLayoutParams())).weight = 0.0f;
            }
        } else {
            viewGroup.setVisibility(8);
        }
        View viewFindViewById6 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupB = ci.b(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupB2 = ci.b(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupB3 = ci.b(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        ciVar.r = nestedScrollView;
        nestedScrollView.setFocusable(false);
        ciVar.r.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupB2.findViewById(android.R.id.message);
        ciVar.v = textView;
        if (textView != null) {
            CharSequence charSequence = ciVar.e;
            if (charSequence != null) {
                textView.setText(charSequence);
            } else {
                textView.setVisibility(8);
                ciVar.r.removeView(ciVar.v);
                if (ciVar.f != null) {
                    ViewGroup viewGroup2 = (ViewGroup) ciVar.r.getParent();
                    int iIndexOfChild = viewGroup2.indexOfChild(ciVar.r);
                    viewGroup2.removeViewAt(iIndexOfChild);
                    viewGroup2.addView(ciVar.f, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
                } else {
                    viewGroupB2.setVisibility(8);
                }
            }
        }
        Button button = (Button) viewGroupB3.findViewById(android.R.id.button1);
        ciVar.f446i = button;
        g5 g5Var = ciVar.G;
        button.setOnClickListener(g5Var);
        boolean zIsEmpty = TextUtils.isEmpty(ciVar.j);
        Button button2 = ciVar.f446i;
        if (zIsEmpty) {
            button2.setVisibility(8);
            i2 = 0;
        } else {
            button2.setText(ciVar.j);
            ciVar.f446i.setVisibility(0);
            i2 = 1;
        }
        Button button3 = (Button) viewGroupB3.findViewById(android.R.id.button2);
        ciVar.l = button3;
        button3.setOnClickListener(g5Var);
        boolean zIsEmpty2 = TextUtils.isEmpty(ciVar.m);
        Button button4 = ciVar.l;
        if (zIsEmpty2) {
            button4.setVisibility(8);
        } else {
            button4.setText(ciVar.m);
            ciVar.l.setVisibility(0);
            i2 |= 2;
        }
        Button button5 = (Button) viewGroupB3.findViewById(android.R.id.button3);
        ciVar.o = button5;
        button5.setOnClickListener(g5Var);
        boolean zIsEmpty3 = TextUtils.isEmpty(ciVar.p);
        Button button6 = ciVar.o;
        if (zIsEmpty3) {
            button6.setVisibility(8);
        } else {
            button6.setText(ciVar.p);
            ciVar.o.setVisibility(0);
            i2 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i2 == 1) {
                Button button7 = ciVar.f446i;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button7.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button7.setLayoutParams(layoutParams);
            } else if (i2 == 2) {
                Button button8 = ciVar.l;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button8.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button8.setLayoutParams(layoutParams2);
            } else if (i2 == 4) {
                Button button9 = ciVar.o;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button9.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button9.setLayoutParams(layoutParams3);
            }
        }
        if (i2 == 0) {
            viewGroupB3.setVisibility(8);
        }
        if (ciVar.w != null) {
            viewGroupB.addView(ciVar.w, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            ciVar.t = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(ciVar.d) || !ciVar.E) {
                window.findViewById(R.id.title_template).setVisibility(8);
                ciVar.t.setVisibility(8);
                viewGroupB.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                ciVar.u = textView2;
                textView2.setText(ciVar.d);
                Drawable drawable = ciVar.s;
                if (drawable != null) {
                    ciVar.t.setImageDrawable(drawable);
                } else {
                    ciVar.u.setPadding(ciVar.t.getPaddingLeft(), ciVar.t.getPaddingTop(), ciVar.t.getPaddingRight(), ciVar.t.getPaddingBottom());
                    ciVar.t.setVisibility(8);
                }
            }
        }
        boolean z2 = viewGroup.getVisibility() != 8;
        int i3 = (viewGroupB == null || viewGroupB.getVisibility() == 8) ? 0 : 1;
        boolean z3 = viewGroupB3.getVisibility() != 8;
        if (!z3 && (viewFindViewById = viewGroupB2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i3 != 0) {
            NestedScrollView nestedScrollView2 = ciVar.r;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = (ciVar.e == null && ciVar.f == null) ? null : viewGroupB.findViewById(R.id.titleDividerNoCustom);
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupB2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = ciVar.f;
        if (alertController$RecycleListView != null && (!z3 || i3 == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i3 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.a, alertController$RecycleListView.getPaddingRight(), z3 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.b);
        }
        if (!z2) {
            View view2 = ciVar.f;
            if (view2 == null) {
                view2 = ciVar.r;
            }
            if (view2 != null) {
                int i4 = z3 ? 2 : 0;
                View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = d7b.a;
                s6b.d(view2, i3 | i4, 3);
                if (viewFindViewById11 != null) {
                    viewGroupB2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupB2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = ciVar.f;
        if (alertController$RecycleListView2 == null || (listAdapter = ciVar.x) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i5 = ciVar.y;
        if (i5 > -1) {
            alertController$RecycleListView2.setItemChecked(i5, true);
            alertController$RecycleListView2.setSelection(i5);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i2, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f.r;
        if (nestedScrollView == null || !nestedScrollView.g(keyEvent)) {
            return super.onKeyDown(i2, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i2, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f.r;
        if (nestedScrollView == null || !nestedScrollView.g(keyEvent)) {
            return super.onKeyUp(i2, keyEvent);
        }
        return true;
    }

    @Override // defpackage.fu, android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        ci ciVar = this.f;
        ciVar.d = charSequence;
        TextView textView = ciVar.u;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }
}
