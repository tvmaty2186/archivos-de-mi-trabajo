package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.interackPlayer.bean.InteractEntity;
import com.newleaf.app.android.victor.paylib.resume.ResumeSubscriptionPaymentDialog$State;
import com.newleaf.app.android.victor.report.kissreport.c;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.a;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class t31 extends td0 {
    public static final /* synthetic */ int m = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4168h = 1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f4169i;
    public final Serializable j;
    public Object k;
    public Function0 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t31(Context context, ResumeSubscriptionPaymentDialog$State resumeSubscriptionPaymentDialog$State, Function0 function0, Function0 function1) {
        super(context, R.style.commonDialog);
        context.getClass();
        resumeSubscriptionPaymentDialog$State.getClass();
        this.j = resumeSubscriptionPaymentDialog$State;
        this.k = function0;
        this.l = function1;
        this.f4169i = a.b(new nw7(this, 9));
    }

    public static void s(ViewGroup.LayoutParams layoutParams, int i2) {
        LinearLayout.LayoutParams layoutParams2 = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            layoutParams2.topMargin = z69.a(i2);
        }
    }

    @Override // defpackage.td0
    public final void h() {
        switch (this.f4168h) {
            case 0:
                o(0, 0);
                break;
            case 1:
                o(0, 0);
                break;
            default:
                if (((ResumeSubscriptionPaymentDialog$State) this.j) != ResumeSubscriptionPaymentDialog$State.PAYMENT_FAILED) {
                    o(0, 0);
                } else {
                    o(343, 360);
                }
                break;
        }
    }

    @Override // defpackage.td0
    public void k() {
        switch (this.f4168h) {
            case 2:
                dismiss();
                this.l.invoke();
                break;
            default:
                super.k();
                break;
        }
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i2 = this.f4168h;
        Serializable serializable = this.j;
        Lazy lazy = this.f4169i;
        final int i3 = 1;
        final int i4 = 0;
        switch (i2) {
            case 0:
                super.onCreate(bundle);
                ej2 ej2Var = (ej2) lazy.getValue();
                ConstraintLayout constraintLayout = ej2Var.q;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(Color.parseColor("#292929"));
                gradientDrawable.setCornerRadius(goa.e(12.0f));
                constraintLayout.setBackground(gradientDrawable);
                TextView textView = ej2Var.r;
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setColor(Color.parseColor("#1AFFFFFF"));
                gradientDrawable2.setCornerRadius(goa.e(4.0f));
                textView.setBackground(gradientDrawable2);
                TextView textView2 = ej2Var.s;
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setColor(Color.parseColor("#E52E2E"));
                gradientDrawable3.setCornerRadius(goa.e(4.0f));
                textView2.setBackground(gradientDrawable3);
                AppCompatTextView appCompatTextView = ej2Var.t;
                String string = this.d.getString(R.string.change_bind_email_subtitle);
                string.getClass();
                appCompatTextView.setText(String.format(string, Arrays.copyOf(new Object[]{(String) serializable, xxa.a.A()}, 2)));
                goa.n(new Function0(this) { // from class: s31
                    public final /* synthetic */ t31 b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i5 = i4;
                        t31 t31Var = this.b;
                        switch (i5) {
                            case 0:
                                hg9 hg9Var = (hg9) t31Var.l;
                                if (hg9Var != null) {
                                    hg9Var.invoke();
                                }
                                t31Var.dismiss();
                                break;
                            default:
                                c.i0(lt8.a, "close", "bound_change", "main_scene", (String) t31Var.k, null, 48);
                                t31Var.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                }, textView2);
                goa.n(new Function0(this) { // from class: s31
                    public final /* synthetic */ t31 b;

                    {
                        this.b = this;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        int i5 = i3;
                        t31 t31Var = this.b;
                        switch (i5) {
                            case 0:
                                hg9 hg9Var = (hg9) t31Var.l;
                                if (hg9Var != null) {
                                    hg9Var.invoke();
                                }
                                t31Var.dismiss();
                                break;
                            default:
                                c.i0(lt8.a, "close", "bound_change", "main_scene", (String) t31Var.k, null, 48);
                                t31Var.dismiss();
                                break;
                        }
                        return Unit.a;
                    }
                }, textView);
                o(0, 0);
                break;
            case 1:
                super.onCreate(bundle);
                setCancelable(false);
                setCanceledOnTouchOutside(false);
                setCancelable(false);
                fm2 fm2Var = (fm2) lazy.getValue();
                if (fm2Var != null) {
                    goa.n(new Function0(this) { // from class: us8
                        public final /* synthetic */ t31 b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i5 = i4;
                            t31 t31Var = this.b;
                            switch (i5) {
                                case 0:
                                    t31Var.dismiss();
                                    InteractEntity interactEntity = (InteractEntity) t31Var.j;
                                    if (interactEntity != null) {
                                        d94.A(interactEntity.getSerial_number(), "yes_click", interactEntity.getBook_id(), interactEntity.getChapter_id(), interactEntity.getT_book_id());
                                    }
                                    Function0 function0 = (Function0) t31Var.k;
                                    if (function0 != null) {
                                        function0.invoke();
                                    }
                                    break;
                                default:
                                    t31Var.dismiss();
                                    InteractEntity interactEntity2 = (InteractEntity) t31Var.j;
                                    if (interactEntity2 != null) {
                                        d94.A(interactEntity2.getSerial_number(), "no_click", interactEntity2.getBook_id(), interactEntity2.getChapter_id(), interactEntity2.getT_book_id());
                                    }
                                    Function0 function1 = t31Var.l;
                                    if (function1 != null) {
                                        function1.invoke();
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    }, fm2Var.q);
                    goa.n(new Function0(this) { // from class: us8
                        public final /* synthetic */ t31 b;

                        {
                            this.b = this;
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            int i5 = i3;
                            t31 t31Var = this.b;
                            switch (i5) {
                                case 0:
                                    t31Var.dismiss();
                                    InteractEntity interactEntity = (InteractEntity) t31Var.j;
                                    if (interactEntity != null) {
                                        d94.A(interactEntity.getSerial_number(), "yes_click", interactEntity.getBook_id(), interactEntity.getChapter_id(), interactEntity.getT_book_id());
                                    }
                                    Function0 function0 = (Function0) t31Var.k;
                                    if (function0 != null) {
                                        function0.invoke();
                                    }
                                    break;
                                default:
                                    t31Var.dismiss();
                                    InteractEntity interactEntity2 = (InteractEntity) t31Var.j;
                                    if (interactEntity2 != null) {
                                        d94.A(interactEntity2.getSerial_number(), "no_click", interactEntity2.getBook_id(), interactEntity2.getChapter_id(), interactEntity2.getT_book_id());
                                    }
                                    Function0 function1 = t31Var.l;
                                    if (function1 != null) {
                                        function1.invoke();
                                    }
                                    break;
                            }
                            return Unit.a;
                        }
                    }, fm2Var.r);
                }
                o(0, 0);
                break;
            default:
                ResumeSubscriptionPaymentDialog$State resumeSubscriptionPaymentDialog$State = (ResumeSubscriptionPaymentDialog$State) serializable;
                super.onCreate(bundle);
                setCanceledOnTouchOutside(false);
                hm2 hm2Var = (hm2) lazy.getValue();
                if (hm2Var != null) {
                    TextView textView3 = hm2Var.s;
                    TextView textView4 = hm2Var.v;
                    TextView textView5 = hm2Var.u;
                    TextView textView6 = hm2Var.t;
                    int i5 = xx8.$EnumSwitchMapping$0[resumeSubscriptionPaymentDialog$State.ordinal()];
                    if (i5 == 1) {
                        textView4.setText(R.string.resume_subscription_retry_title);
                        textView3.setText(R.string.resume_subscription_retry_description);
                        textView6.setText(R.string.resume_subscription_retry);
                        textView5.setText(R.string.resume_subscription_close);
                        q();
                    } else if (i5 == 2) {
                        textView4.setText(R.string.resume_subscription_retry_title);
                        textView3.setText(R.string.resume_subscription_retry_description);
                        textView6.setText(R.string.resume_subscription_switch_payment_method);
                        textView5.setText(R.string.resume_subscription_later);
                        p();
                    } else if (i5 == 3) {
                        textView4.setText(R.string.resume_subscription_confirm_title);
                        textView3.setText(R.string.resume_subscription_confirm_description);
                        textView6.setText(R.string.resume_subscription_paid);
                        textView5.setText(R.string.resume_subscription_pending);
                        p();
                    } else if (i5 != 4) {
                        l2c.g();
                    } else {
                        textView4.setText(R.string.resume_subscription_failed_title);
                        textView3.setText(R.string.resume_subscription_failed_description);
                        textView6.setText(R.string.resume_subscription_retry);
                        textView5.setText(R.string.resume_subscription_close);
                        q();
                    }
                    textView6.setOnClickListener(new View.OnClickListener(this) { // from class: wx8
                        public final /* synthetic */ t31 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i6 = i4;
                            t31 t31Var = this.b;
                            switch (i6) {
                                case 0:
                                    t31Var.dismiss();
                                    Function0 function0 = (Function0) t31Var.k;
                                    if (function0 != null) {
                                        function0.invoke();
                                    }
                                    break;
                                default:
                                    t31Var.dismiss();
                                    t31Var.l.invoke();
                                    break;
                            }
                        }
                    });
                    textView5.setOnClickListener(new View.OnClickListener(this) { // from class: wx8
                        public final /* synthetic */ t31 b;

                        {
                            this.b = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i6 = i3;
                            t31 t31Var = this.b;
                            switch (i6) {
                                case 0:
                                    t31Var.dismiss();
                                    Function0 function0 = (Function0) t31Var.k;
                                    if (function0 != null) {
                                        function0.invoke();
                                    }
                                    break;
                                default:
                                    t31Var.dismiss();
                                    t31Var.l.invoke();
                                    break;
                            }
                        }
                    });
                }
                if (resumeSubscriptionPaymentDialog$State != ResumeSubscriptionPaymentDialog$State.PAYMENT_FAILED) {
                    o(0, 0);
                } else {
                    o(343, 360);
                }
                break;
        }
    }

    public void p() {
        hm2 hm2Var = (hm2) this.f4169i.getValue();
        if (hm2Var != null) {
            TextView textView = hm2Var.u;
            TextView textView2 = hm2Var.t;
            TextView textView3 = hm2Var.v;
            TextView textView4 = hm2Var.s;
            LinearLayout linearLayout = hm2Var.q;
            linearLayout.setBackgroundResource(R.drawable.bg_dialog_background_3_corner16);
            linearLayout.setPadding(z69.a(24.0f), z69.a(24.0f), z69.a(24.0f), z69.a(24.0f));
            ImageView imageView = hm2Var.r;
            imageView.getClass();
            imageView.setVisibility(8);
            textView4.getClass();
            textView4.setVisibility(0);
            textView3.setTextAppearance(R.style.title3_bold);
            textView2.setTextAppearance(R.style.title3_bold);
            textView.setTextAppearance(R.style.title3_bold);
            ViewGroup.LayoutParams layoutParams = textView3.getLayoutParams();
            layoutParams.getClass();
            s(layoutParams, 0);
            ViewGroup.LayoutParams layoutParams2 = textView4.getLayoutParams();
            layoutParams2.getClass();
            s(layoutParams2, 8);
            ViewGroup.LayoutParams layoutParams3 = textView2.getLayoutParams();
            layoutParams3.getClass();
            s(layoutParams3, 24);
            ViewGroup.LayoutParams layoutParams4 = textView.getLayoutParams();
            layoutParams4.getClass();
            s(layoutParams4, 12);
        }
    }

    public void q() {
        hm2 hm2Var = (hm2) this.f4169i.getValue();
        if (hm2Var != null) {
            TextView textView = hm2Var.v;
            TextView textView2 = hm2Var.s;
            LinearLayout linearLayout = hm2Var.q;
            TextView textView3 = hm2Var.u;
            TextView textView4 = hm2Var.t;
            linearLayout.setBackgroundResource(R.drawable.bg_backgrounds_background_3_r12);
            linearLayout.setPadding(z69.a(16.0f), z69.a(24.0f), z69.a(16.0f), z69.a(16.0f));
            ImageView imageView = hm2Var.r;
            imageView.getClass();
            imageView.setVisibility(0);
            textView2.getClass();
            textView2.setVisibility(0);
            textView.setTextAppearance(R.style.title2_bold);
            textView4.setTextAppearance(R.style.body_bold);
            textView3.setTextAppearance(R.style.body_bold);
            textView4.setTextColor(pq1.getColor(getContext(), R.color.texticon_fixed_primary));
            textView3.setTextColor(pq1.getColor(getContext(), R.color.texticon_primary));
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.getClass();
            s(layoutParams, 16);
            ViewGroup.LayoutParams layoutParams2 = textView2.getLayoutParams();
            layoutParams2.getClass();
            s(layoutParams2, 8);
            ViewGroup.LayoutParams layoutParams3 = textView4.getLayoutParams();
            layoutParams3.getClass();
            s(layoutParams3, 24);
            ViewGroup.LayoutParams layoutParams4 = textView3.getLayoutParams();
            layoutParams4.getClass();
            s(layoutParams4, 8);
        }
    }

    public void r(Function0 function0) {
        this.l = function0;
    }

    @Override // defpackage.td0, android.app.Dialog
    public void show() {
        switch (this.f4168h) {
            case 0:
                super.show();
                c.i0(lt8.a, "show", "bound_change", "main_scene", (String) this.k, null, 48);
                break;
            case 1:
                super.show();
                InteractEntity interactEntity = (InteractEntity) this.j;
                if (interactEntity != null) {
                    d94.A(interactEntity.getSerial_number(), "show", interactEntity.getBook_id(), interactEntity.getChapter_id(), interactEntity.getT_book_id());
                }
                break;
            default:
                super.show();
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t31(Context context, InteractEntity interactEntity) {
        super(context, R.style.commonDialog);
        context.getClass();
        this.j = interactEntity;
        this.f4169i = a.b(new nw7(this, 8));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t31(Context context, String str, String str2) {
        super(context, R.style.commonDialog);
        context.getClass();
        str.getClass();
        this.j = str;
        this.k = str2;
        this.f4169i = a.b(new a5(this, 7));
    }
}
