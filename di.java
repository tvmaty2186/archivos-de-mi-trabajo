package defpackage;

import android.R;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertController$RecycleListView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class di {
    public final zh a;
    public final int b;

    public di(@NonNull Context context, int i2) {
        this.a = new zh(new ContextThemeWrapper(context, ei.i(i2, context)));
        this.b = i2;
    }

    @NonNull
    public ei create() {
        ListAdapter biVar;
        zh zhVar = this.a;
        ContextThemeWrapper contextThemeWrapper = zhVar.a;
        ContextThemeWrapper contextThemeWrapper2 = zhVar.a;
        ei eiVar = new ei(contextThemeWrapper, this.b);
        View view = zhVar.e;
        ci ciVar = eiVar.f;
        if (view != null) {
            ciVar.w = view;
        } else {
            CharSequence charSequence = zhVar.d;
            if (charSequence != null) {
                ciVar.d = charSequence;
                TextView textView = ciVar.u;
                if (textView != null) {
                    textView.setText(charSequence);
                }
            }
            Drawable drawable = zhVar.c;
            if (drawable != null) {
                ciVar.s = drawable;
                ImageView imageView = ciVar.t;
                if (imageView != null) {
                    imageView.setVisibility(0);
                    ciVar.t.setImageDrawable(drawable);
                }
            }
        }
        CharSequence charSequence2 = zhVar.f;
        if (charSequence2 != null) {
            ciVar.e = charSequence2;
            TextView textView2 = ciVar.v;
            if (textView2 != null) {
                textView2.setText(charSequence2);
            }
        }
        CharSequence charSequence3 = zhVar.g;
        if (charSequence3 != null) {
            ciVar.c(-1, charSequence3, zhVar.f4737h);
        }
        CharSequence charSequence4 = zhVar.f4738i;
        if (charSequence4 != null) {
            ciVar.c(-2, charSequence4, zhVar.j);
        }
        String str = zhVar.k;
        if (str != null) {
            ciVar.c(-3, str, zhVar.l);
        }
        if (zhVar.n != null || zhVar.o != null) {
            AlertController$RecycleListView alertController$RecycleListView = (AlertController$RecycleListView) zhVar.b.inflate(ciVar.A, (ViewGroup) null);
            if (zhVar.s) {
                biVar = new wh(zhVar, contextThemeWrapper2, ciVar.B, zhVar.n, alertController$RecycleListView);
            } else {
                int i2 = zhVar.t ? ciVar.C : ciVar.D;
                biVar = zhVar.o;
                if (biVar == null) {
                    biVar = new bi(contextThemeWrapper2, i2, R.id.text1, zhVar.n);
                }
            }
            ciVar.x = biVar;
            ciVar.y = zhVar.u;
            if (zhVar.p != null) {
                alertController$RecycleListView.setOnItemClickListener(new xh(zhVar, ciVar));
            } else if (zhVar.v != null) {
                alertController$RecycleListView.setOnItemClickListener(new yh(zhVar, alertController$RecycleListView, ciVar));
            }
            if (zhVar.t) {
                alertController$RecycleListView.setChoiceMode(1);
            } else if (zhVar.s) {
                alertController$RecycleListView.setChoiceMode(2);
            }
            ciVar.f = alertController$RecycleListView;
        }
        View view2 = zhVar.q;
        if (view2 != null) {
            ciVar.g = view2;
            ciVar.f445h = false;
        }
        eiVar.setCancelable(true);
        eiVar.setCanceledOnTouchOutside(true);
        eiVar.setOnCancelListener(null);
        eiVar.setOnDismissListener(null);
        ih6 ih6Var = zhVar.m;
        if (ih6Var != null) {
            eiVar.setOnKeyListener(ih6Var);
        }
        return eiVar;
    }

    @NonNull
    public Context getContext() {
        return this.a.a;
    }

    public di setNegativeButton(int i2, DialogInterface.OnClickListener onClickListener) {
        zh zhVar = this.a;
        zhVar.f4738i = zhVar.a.getText(i2);
        zhVar.j = onClickListener;
        return this;
    }

    public di setPositiveButton(int i2, DialogInterface.OnClickListener onClickListener) {
        zh zhVar = this.a;
        zhVar.g = zhVar.a.getText(i2);
        zhVar.f4737h = onClickListener;
        return this;
    }

    public di setTitle(@Nullable CharSequence charSequence) {
        this.a.d = charSequence;
        return this;
    }

    public di setView(View view) {
        this.a.q = view;
        return this;
    }

    public di(Context context) {
        this(context, ei.i(0, context));
    }
}
