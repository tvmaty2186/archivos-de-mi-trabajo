package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class n67 extends td0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f3707h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f3708i;
    public final int j;
    public final Lazy k;
    public Function0 l;
    public Function0 m;
    public Function0 n;
    public q67 o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n67(Context context, int i2, int i3, int i4) {
        super(context, R.style.commonDialog);
        context.getClass();
        this.f3707h = i2;
        this.f3708i = i3;
        this.j = i4;
        this.k = a.b(new xr2(this, 25));
    }

    @Override // defpackage.td0
    public final void h() {
        Lazy lazy = this.k;
        n(((al2) lazy.getValue()).t, ((al2) lazy.getValue()).q, 0);
    }

    @Override // defpackage.td0
    public final void k() {
        dismiss();
        Function0 function0 = this.n;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Lazy lazy = this.k;
        al2 al2Var = (al2) lazy.getValue();
        AppCompatImageView appCompatImageView = al2Var.t;
        TextView textView = al2Var.A;
        ImageView imageView = al2Var.u;
        TextView textView2 = al2Var.w;
        TextView textView3 = al2Var.z;
        TextView textView4 = al2Var.v;
        TextView textView5 = al2Var.y;
        FrameLayout frameLayout = al2Var.s;
        TextView textView6 = al2Var.x;
        FrameLayout frameLayout2 = al2Var.r;
        final int i2 = 0;
        n(appCompatImageView, al2Var.q, 0);
        final int i3 = 1;
        int i4 = ji1.x() ? 3 : 1;
        goa.n(new Function0(this) { // from class: m67
            public final /* synthetic */ n67 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i2;
                n67 n67Var = this.b;
                switch (i5) {
                    case 0:
                        int i6 = n67Var.f3707h;
                        if (i6 == 4 || i6 == 5) {
                            lt8.a.G("chap_play_scene", "player", "reserve_now", n67Var.r(), n67Var.q());
                        } else {
                            lt8.a.G(n67Var.s(), n67Var.p(), "set_notification", n67Var.r(), n67Var.q());
                        }
                        Function0 function0 = n67Var.l;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        break;
                    case 1:
                        if (n67Var.f3707h == 4) {
                            lt8.a.G(n67Var.s(), n67Var.p(), "set_notification", n67Var.r(), n67Var.q());
                        } else {
                            lt8.a.G(n67Var.s(), n67Var.p(), "set_reminder", n67Var.r(), n67Var.q());
                        }
                        Function0 function1 = n67Var.m;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        break;
                    case 2:
                        n67Var.dismiss();
                        Function0 function2 = n67Var.n;
                        if (function2 != null) {
                            function2.invoke();
                        }
                        lt8.a.G(n67Var.s(), n67Var.p(), "close", n67Var.r(), n67Var.q());
                        break;
                    case 3:
                        n67Var.dismiss();
                        q67 q67Var = n67Var.o;
                        if (q67Var != null) {
                            q67Var.invoke();
                        }
                        lt8.a.G(n67Var.s(), n67Var.p(), "maybe_later", n67Var.r(), n67Var.q());
                        break;
                    default:
                        n67Var.dismiss();
                        q67 q67Var2 = n67Var.o;
                        if (q67Var2 != null) {
                            q67Var2.invoke();
                        }
                        lt8.a.G(n67Var.s(), n67Var.p(), "maybe_later", n67Var.r(), n67Var.q());
                        break;
                }
                return Unit.a;
            }
        }, frameLayout);
        goa.n(new Function0(this) { // from class: m67
            public final /* synthetic */ n67 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i5 = i3;
                n67 n67Var = this.b;
                switch (i5) {
                    case 0:
                        int i6 = n67Var.f3707h;
                        if (i6 == 4 || i6 == 5) {
                            lt8.a.G("chap_play_scene", "player", "reserve_now", n67Var.r(), n67Var.q());
                        } else {
                            lt8.a.G(n67Var.s(), n67Var.p(), "set_notification", n67Var.r(), n67Var.q());
                        }
                        Function0 function0 = n67Var.l;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        break;
                    case 1:
                        if (n67Var.f3707h == 4) {
                            lt8.a.G(n67Var.s(), n67Var.p(), "set_notification", n67Var.r(), n67Var.q());
                        } else {
                            lt8.a.G(n67Var.s(), n67Var.p(), "set_reminder", n67Var.r(), n67Var.q());
                        }
                        Function0 function1 = n67Var.m;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        break;
                    case 2:
                        n67Var.dismiss();
                        Function0 function2 = n67Var.n;
                        if (function2 != null) {
                            function2.invoke();
                        }
                        lt8.a.G(n67Var.s(), n67Var.p(), "close", n67Var.r(), n67Var.q());
                        break;
                    case 3:
                        n67Var.dismiss();
                        q67 q67Var = n67Var.o;
                        if (q67Var != null) {
                            q67Var.invoke();
                        }
                        lt8.a.G(n67Var.s(), n67Var.p(), "maybe_later", n67Var.r(), n67Var.q());
                        break;
                    default:
                        n67Var.dismiss();
                        q67 q67Var2 = n67Var.o;
                        if (q67Var2 != null) {
                            q67Var2.invoke();
                        }
                        lt8.a.G(n67Var.s(), n67Var.p(), "maybe_later", n67Var.r(), n67Var.q());
                        break;
                }
                return Unit.a;
            }
        }, frameLayout2);
        final int i5 = 2;
        goa.n(new Function0(this) { // from class: m67
            public final /* synthetic */ n67 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i6 = i5;
                n67 n67Var = this.b;
                switch (i6) {
                    case 0:
                        int i7 = n67Var.f3707h;
                        if (i7 == 4 || i7 == 5) {
                            lt8.a.G("chap_play_scene", "player", "reserve_now", n67Var.r(), n67Var.q());
                        } else {
                            lt8.a.G(n67Var.s(), n67Var.p(), "set_notification", n67Var.r(), n67Var.q());
                        }
                        Function0 function0 = n67Var.l;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        break;
                    case 1:
                        if (n67Var.f3707h == 4) {
                            lt8.a.G(n67Var.s(), n67Var.p(), "set_notification", n67Var.r(), n67Var.q());
                        } else {
                            lt8.a.G(n67Var.s(), n67Var.p(), "set_reminder", n67Var.r(), n67Var.q());
                        }
                        Function0 function1 = n67Var.m;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        break;
                    case 2:
                        n67Var.dismiss();
                        Function0 function2 = n67Var.n;
                        if (function2 != null) {
                            function2.invoke();
                        }
                        lt8.a.G(n67Var.s(), n67Var.p(), "close", n67Var.r(), n67Var.q());
                        break;
                    case 3:
                        n67Var.dismiss();
                        q67 q67Var = n67Var.o;
                        if (q67Var != null) {
                            q67Var.invoke();
                        }
                        lt8.a.G(n67Var.s(), n67Var.p(), "maybe_later", n67Var.r(), n67Var.q());
                        break;
                    default:
                        n67Var.dismiss();
                        q67 q67Var2 = n67Var.o;
                        if (q67Var2 != null) {
                            q67Var2.invoke();
                        }
                        lt8.a.G(n67Var.s(), n67Var.p(), "maybe_later", n67Var.r(), n67Var.q());
                        break;
                }
                return Unit.a;
            }
        }, al2Var.t);
        final int i6 = 3;
        goa.n(new Function0(this) { // from class: m67
            public final /* synthetic */ n67 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i7 = i6;
                n67 n67Var = this.b;
                switch (i7) {
                    case 0:
                        int i8 = n67Var.f3707h;
                        if (i8 == 4 || i8 == 5) {
                            lt8.a.G("chap_play_scene", "player", "reserve_now", n67Var.r(), n67Var.q());
                        } else {
                            lt8.a.G(n67Var.s(), n67Var.p(), "set_notification", n67Var.r(), n67Var.q());
                        }
                        Function0 function0 = n67Var.l;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        break;
                    case 1:
                        if (n67Var.f3707h == 4) {
                            lt8.a.G(n67Var.s(), n67Var.p(), "set_notification", n67Var.r(), n67Var.q());
                        } else {
                            lt8.a.G(n67Var.s(), n67Var.p(), "set_reminder", n67Var.r(), n67Var.q());
                        }
                        Function0 function1 = n67Var.m;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        break;
                    case 2:
                        n67Var.dismiss();
                        Function0 function2 = n67Var.n;
                        if (function2 != null) {
                            function2.invoke();
                        }
                        lt8.a.G(n67Var.s(), n67Var.p(), "close", n67Var.r(), n67Var.q());
                        break;
                    case 3:
                        n67Var.dismiss();
                        q67 q67Var = n67Var.o;
                        if (q67Var != null) {
                            q67Var.invoke();
                        }
                        lt8.a.G(n67Var.s(), n67Var.p(), "maybe_later", n67Var.r(), n67Var.q());
                        break;
                    default:
                        n67Var.dismiss();
                        q67 q67Var2 = n67Var.o;
                        if (q67Var2 != null) {
                            q67Var2.invoke();
                        }
                        lt8.a.G(n67Var.s(), n67Var.p(), "maybe_later", n67Var.r(), n67Var.q());
                        break;
                }
                return Unit.a;
            }
        }, textView3);
        final int i7 = 4;
        goa.n(new Function0(this) { // from class: m67
            public final /* synthetic */ n67 b;

            {
                this.b = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                int i8 = i7;
                n67 n67Var = this.b;
                switch (i8) {
                    case 0:
                        int i9 = n67Var.f3707h;
                        if (i9 == 4 || i9 == 5) {
                            lt8.a.G("chap_play_scene", "player", "reserve_now", n67Var.r(), n67Var.q());
                        } else {
                            lt8.a.G(n67Var.s(), n67Var.p(), "set_notification", n67Var.r(), n67Var.q());
                        }
                        Function0 function0 = n67Var.l;
                        if (function0 != null) {
                            function0.invoke();
                        }
                        break;
                    case 1:
                        if (n67Var.f3707h == 4) {
                            lt8.a.G(n67Var.s(), n67Var.p(), "set_notification", n67Var.r(), n67Var.q());
                        } else {
                            lt8.a.G(n67Var.s(), n67Var.p(), "set_reminder", n67Var.r(), n67Var.q());
                        }
                        Function0 function1 = n67Var.m;
                        if (function1 != null) {
                            function1.invoke();
                        }
                        break;
                    case 2:
                        n67Var.dismiss();
                        Function0 function2 = n67Var.n;
                        if (function2 != null) {
                            function2.invoke();
                        }
                        lt8.a.G(n67Var.s(), n67Var.p(), "close", n67Var.r(), n67Var.q());
                        break;
                    case 3:
                        n67Var.dismiss();
                        q67 q67Var = n67Var.o;
                        if (q67Var != null) {
                            q67Var.invoke();
                        }
                        lt8.a.G(n67Var.s(), n67Var.p(), "maybe_later", n67Var.r(), n67Var.q());
                        break;
                    default:
                        n67Var.dismiss();
                        q67 q67Var2 = n67Var.o;
                        if (q67Var2 != null) {
                            q67Var2.invoke();
                        }
                        lt8.a.G(n67Var.s(), n67Var.p(), "maybe_later", n67Var.r(), n67Var.q());
                        break;
                }
                return Unit.a;
            }
        }, textView2);
        int i8 = this.f3707h;
        if (i8 == 1) {
            textView3.getClass();
            textView3.setVisibility(0);
            frameLayout2.getClass();
            frameLayout2.setVisibility(8);
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            layoutParams.getClass();
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams)).topMargin = z69.a(40.0f);
            frameLayout.setLayoutParams(layoutParams);
            textView6.setText(getContext().getString(R.string.notice_subscribe_content_desc3));
        } else if (i8 == 2) {
            textView2.getClass();
            textView2.setVisibility(0);
            frameLayout.getClass();
            frameLayout.setVisibility(8);
            ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
            layoutParams2.getClass();
            ((ViewGroup.MarginLayoutParams) ((ConstraintLayout.LayoutParams) layoutParams2)).topMargin = z69.a(40.0f);
            frameLayout2.setLayoutParams(layoutParams2);
            textView6.setText(getContext().getString(R.string.notice_subscribe_content_desc2));
        } else if (i8 == 3) {
            frameLayout2.setBackgroundResource(R.drawable.shape_solid_transparen_stroke_e83a57_corners_5);
            textView6.setText(getContext().getString(R.string.notice_subscribe_content_desc1));
        } else if (i8 == 4) {
            textView5.setText(getContext().getString(R.string.reserve_now));
            w34.L(textView5, R.drawable.icon_reserve_now, i4);
            textView4.setText(getContext().getString(R.string.notice_set_notification));
            w34.L(textView4, R.drawable.icon_notification, i4);
            frameLayout2.setBackgroundResource(R.drawable.shape_solid_transparen_stroke_e83a57_corners_5);
            textView6.setText(getContext().getString(R.string.notice_subscribe_content_desc3));
        } else if (i8 == 5) {
            textView5.setText(getContext().getString(R.string.reserve_now));
            w34.L(textView5, R.drawable.icon_reserve_now, i4);
            textView4.setText(getContext().getString(R.string.notice_set_reminder));
            w34.L(textView4, R.drawable.icon_calendar, i4);
            frameLayout2.setBackgroundResource(R.drawable.shape_solid_transparen_stroke_e83a57_corners_5);
            textView6.setText(getContext().getString(R.string.notice_subscribe_content_desc2));
        }
        int i9 = this.j;
        if (i9 == 0) {
            imageView.setImageResource(R.drawable.img_not_coupon_notice_subscribe_dialog);
            textView.setText(getContext().getString(R.string.notice_subscribe_dialog_title));
        } else if (i9 == 1 || i9 == 2 || i9 == 3) {
            imageView.setImageResource(R.drawable.img_notice_subscribe_dialog);
            textView.setText(getContext().getString(R.string.reserve_and_get_coupon));
            textView6.setText(getContext().getString(R.string.reserve_and_get_coupon_content_desc));
        }
        n(((al2) lazy.getValue()).t, ((al2) lazy.getValue()).q, 0);
    }

    public final String p() {
        switch (this.f3708i) {
            case 1:
            case 3:
            case 4:
                return "discover";
            case 2:
            case 5:
                return "player";
            case 6:
                return "for_you";
            case 7:
                return "my_vip";
            case 8:
                return "sub_cancel";
            case 9:
                return "store";
            case 10:
                return "earn_rewards";
            case 11:
                return Intrinsics.b(lt8.a.a, "discover") ? "discover" : "ranking_vote_page";
            default:
                return "discover";
        }
    }

    public final boolean q() {
        int i2 = this.j;
        if (i2 != 0) {
            return i2 == 1 || i2 == 2 || i2 == 3;
        }
        return false;
    }

    public final String r() {
        int i2 = this.f3707h;
        if (i2 == 1) {
            return "set_notification";
        }
        if (i2 == 2) {
            return "set_reminder";
        }
        if (i2 == 3) {
            return "both";
        }
        if (i2 != 4) {
            return i2 != 5 ? "" : "set_reminder";
        }
        return "set_notification";
    }

    public final String s() {
        switch (this.f3708i) {
            case 1:
            case 3:
            case 4:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                return "main_scene";
            case 2:
            case 5:
                return "chap_play_scene";
            default:
                return "main_scene";
        }
    }

    @Override // defpackage.td0, android.app.Dialog
    public final void show() {
        super.show();
        lt8.a.G(s(), p(), "show", r(), q());
    }
}
