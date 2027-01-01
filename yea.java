package defpackage;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.facebook.login.widget.LoginButton;
import com.facebook.login.widget.ToolTipPopup$Style;
import com.newleaf.app.android.victor.R;
import java.lang.ref.WeakReference;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class yea {
    public final String a;
    public final WeakReference b;
    public final Context c;
    public xea d;
    public PopupWindow e;
    public ToolTipPopup$Style f;
    public long g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final nb f4624h;

    public yea(String str, LoginButton loginButton) {
        str.getClass();
        this.a = str;
        this.b = new WeakReference(loginButton);
        Context context = loginButton.getContext();
        context.getClass();
        this.c = context;
        this.f = ToolTipPopup$Style.BLUE;
        this.g = 6000L;
        this.f4624h = new nb(this, 3);
    }

    public final void a() {
        if (st1.a.contains(this)) {
            return;
        }
        try {
            c();
            PopupWindow popupWindow = this.e;
            if (popupWindow != null) {
                popupWindow.dismiss();
            }
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }

    public final void b() {
        ViewTreeObserver viewTreeObserver;
        Context context = this.c;
        WeakReference weakReference = this.b;
        Set set = st1.a;
        if (set.contains(this)) {
            return;
        }
        try {
            if (weakReference.get() != null) {
                xea xeaVar = new xea(context);
                ImageView imageView = xeaVar.d;
                ImageView imageView2 = xeaVar.a;
                ImageView imageView3 = xeaVar.b;
                this.d = xeaVar;
                View viewFindViewById = xeaVar.findViewById(R.id.com_facebook_tooltip_bubble_view_text_body);
                viewFindViewById.getClass();
                ((TextView) viewFindViewById).setText(this.a);
                ToolTipPopup$Style toolTipPopup$Style = this.f;
                ToolTipPopup$Style toolTipPopup$Style2 = ToolTipPopup$Style.BLUE;
                View view = xeaVar.c;
                if (toolTipPopup$Style == toolTipPopup$Style2) {
                    view.setBackgroundResource(2131231343);
                    imageView3.setImageResource(2131231344);
                    imageView2.setImageResource(2131231345);
                    imageView.setImageResource(2131231346);
                } else {
                    view.setBackgroundResource(2131231339);
                    imageView3.setImageResource(2131231340);
                    imageView2.setImageResource(2131231341);
                    imageView.setImageResource(2131231342);
                }
                View decorView = ((Activity) context).getWindow().getDecorView();
                decorView.getClass();
                int width = decorView.getWidth();
                int height = decorView.getHeight();
                if (!set.contains(this)) {
                    try {
                        c();
                        View view2 = (View) weakReference.get();
                        if (view2 != null && (viewTreeObserver = view2.getViewTreeObserver()) != null) {
                            viewTreeObserver.addOnScrollChangedListener(this.f4624h);
                        }
                    } catch (Throwable th) {
                        st1.a(this, th);
                    }
                }
                xeaVar.measure(View.MeasureSpec.makeMeasureSpec(width, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(height, Integer.MIN_VALUE));
                PopupWindow popupWindow = new PopupWindow(xeaVar, xeaVar.getMeasuredWidth(), xeaVar.getMeasuredHeight());
                this.e = popupWindow;
                popupWindow.showAsDropDown((View) weakReference.get());
                if (!st1.a.contains(this)) {
                    try {
                        PopupWindow popupWindow2 = this.e;
                        if (popupWindow2 != null && popupWindow2.isShowing()) {
                            boolean zIsAboveAnchor = popupWindow2.isAboveAnchor();
                            xea xeaVar2 = this.d;
                            if (zIsAboveAnchor) {
                                if (xeaVar2 != null) {
                                    xeaVar2.a.setVisibility(4);
                                    xeaVar2.b.setVisibility(0);
                                }
                            } else if (xeaVar2 != null) {
                                xeaVar2.a.setVisibility(0);
                                xeaVar2.b.setVisibility(4);
                            }
                        }
                    } catch (Throwable th2) {
                        st1.a(this, th2);
                    }
                }
                long j = this.g;
                if (j > 0) {
                    xeaVar.postDelayed(new rz9(this, 11), j);
                }
                popupWindow.setTouchable(true);
                xeaVar.setOnClickListener(new sz9(this, 6));
            }
        } catch (Throwable th3) {
            st1.a(this, th3);
        }
    }

    public final void c() {
        ViewTreeObserver viewTreeObserver;
        if (st1.a.contains(this)) {
            return;
        }
        try {
            View view = (View) this.b.get();
            if (view == null || (viewTreeObserver = view.getViewTreeObserver()) == null) {
                return;
            }
            viewTreeObserver.removeOnScrollChangedListener(this.f4624h);
        } catch (Throwable th) {
            st1.a(this, th);
        }
    }
}
