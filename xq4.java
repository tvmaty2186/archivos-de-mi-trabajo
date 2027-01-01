package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import io.bidmachine.iab.utils.IabElementStyle;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class xq4 {
    public final View.OnClickListener a;
    public View b;
    public IabElementStyle c;
    public boolean d = false;
    public final c6 e = new c6(this, 26);
    public final i5 f = new i5(this, 8);

    public xq4(View.OnClickListener onClickListener) {
        this.a = onClickListener;
    }

    public final void b(Context context, ViewGroup viewGroup, IabElementStyle iabElementStyle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        IabElementStyle iabElementStyle2;
        IabElementStyle iabElementStyleCopyWith = d(context, iabElementStyle).copyWith(iabElementStyle);
        if (!iabElementStyleCopyWith.isVisible().booleanValue()) {
            f();
            return;
        }
        if (viewGroup instanceof FrameLayout) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(new ViewGroup.MarginLayoutParams(iabElementStyleCopyWith.getWidth(context).intValue(), iabElementStyleCopyWith.getHeight(context).intValue()));
            iabElementStyleCopyWith.applyAlignment(layoutParams);
            marginLayoutParams = layoutParams;
        } else if (!(viewGroup instanceof RelativeLayout)) {
            zg0.p("Parent should be instance of FrameLayout or RelativeLayout");
            return;
        } else {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(new ViewGroup.MarginLayoutParams(iabElementStyleCopyWith.getWidth(context).intValue(), iabElementStyleCopyWith.getHeight(context).intValue()));
            iabElementStyleCopyWith.applyRelativeAlignment(layoutParams2);
            marginLayoutParams = layoutParams2;
        }
        iabElementStyleCopyWith.applyMargin(context, marginLayoutParams);
        if (this.b == null || (iabElementStyle2 = this.c) == null || !TextUtils.equals(iabElementStyle2.getStyle(), iabElementStyleCopyWith.getStyle())) {
            sya.h(this.b);
            View viewC = c(context, iabElementStyleCopyWith);
            this.b = viewC;
            viewGroup.addView(viewC, marginLayoutParams);
        } else {
            this.b.setLayoutParams(marginLayoutParams);
            this.b.setVisibility(0);
        }
        this.b.setAlpha(iabElementStyleCopyWith.getOpacity().floatValue());
        iabElementStyleCopyWith.applyPadding(context, this.b);
        this.b.setOnClickListener(this.a);
        this.c = iabElementStyleCopyWith;
        KeyEvent.Callback callback = this.b;
        if (callback instanceof wq4) {
            ((wq4) callback).setStyle(iabElementStyleCopyWith);
        }
        a(this.b, iabElementStyleCopyWith);
    }

    public abstract View c(Context context, IabElementStyle iabElementStyle);

    public abstract IabElementStyle d(Context context, IabElementStyle iabElementStyle);

    public final void e() {
        this.d = false;
        View view = this.b;
        if (view == null || this.c == null) {
            return;
        }
        view.animate().cancel();
        this.b.removeCallbacks(this.e);
        this.b.setClickable(true);
        this.b.setAlpha(this.c.getOpacity().floatValue());
    }

    public final void f() {
        if (this.b != null) {
            e();
            sya.h(this.b);
            this.b = null;
            this.c = null;
        }
    }

    public final void g(int i2) {
        View view = this.b;
        if (view != null) {
            view.setVisibility(i2);
        }
    }

    public void a(View view, IabElementStyle iabElementStyle) {
    }
}
