package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Property;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.bean.ReportBean;
import com.newleaf.app.android.victor.bean.ShowPayMethodBean;
import com.newleaf.app.android.victor.paylib.dialog.PayRetentionPopupHelper$Variant;
import com.vungle.ads.internal.protos.Sdk;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.a;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class dn7 extends td0 {
    public static final float t = goa.e(17.0f);
    public static final float u = goa.e(33.0f);
    public static final float v = goa.e(47.0f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ReportBean f2632h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final yu0 f2633i;
    public final gn7 j;
    public final Function0 k;
    public final Function1 l;
    public final Function0 m;
    public final Lazy n;
    public final Handler o;
    public final Lazy p;
    public int q;
    public AnimatorSet r;
    public final zo6 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dn7(Context context, ReportBean reportBean, yu0 yu0Var, gn7 gn7Var, Function0 function0, Function1 function1, Function0 function2) {
        super(context, R.style.commonDialog);
        context.getClass();
        this.f2632h = reportBean;
        this.f2633i = yu0Var;
        this.j = gn7Var;
        this.k = function0;
        this.l = function1;
        this.m = function2;
        this.n = a.b(new xr2(this, 27));
        this.o = new Handler(Looper.getMainLooper());
        this.p = a.b(new bn7(this, 0));
        this.s = new zo6(this, 20);
    }

    public static void p(LinearLayout linearLayout, float f, float f2, float f3, float f4) {
        linearLayout.setTranslationY(f);
        linearLayout.setScaleX(f2);
        linearLayout.setScaleY(f2);
        linearLayout.setAlpha(f3);
        linearLayout.setZ(f4);
    }

    public static void q(ImageView imageView, TextView textView, cn7 cn7Var) {
        Integer numValueOf = Integer.valueOf(R.drawable.icon_default_head);
        textView.setText(cn7Var.b);
        String str = cn7Var.a;
        if (str == null || str.length() == 0) {
            imageView.setImageResource(R.drawable.icon_default_head);
        } else {
            Set set = x94.a;
            x94.c(cn7Var.a, imageView, numValueOf, numValueOf, new Pair(Integer.valueOf(goa.e(32.0f)), Integer.valueOf(goa.e(32.0f))), false, false, false, null, 8112);
        }
    }

    public static ObjectAnimator s(LinearLayout linearLayout, Property property, float f, float f2) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(linearLayout, (Property<LinearLayout, Float>) property, f, f2);
        objectAnimatorOfFloat.setDuration(500L);
        return objectAnimatorOfFloat;
    }

    @Override // defpackage.td0, android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        this.o.removeCallbacks(this.s);
        AnimatorSet animatorSet = this.r;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.r;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.r = null;
        super.dismiss();
    }

    @Override // defpackage.td0, defpackage.pk1, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int i2 = 1;
        requestWindowFeature(1);
        View view = u().d;
        view.getClass();
        setContentView(view);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        int i3 = 2;
        setOnShowListener(new zc0(this, i3));
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.addFlags(2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.65f;
            } else {
                attributes = null;
            }
            window.setAttributes(attributes);
        }
        gn7 gn7Var = this.j;
        PayRetentionPopupHelper$Variant payRetentionPopupHelper$Variant = gn7Var.a;
        List list = gn7Var.c;
        PayRetentionPopupHelper$Variant payRetentionPopupHelper$Variant2 = PayRetentionPopupHelper$Variant.FALLBACK;
        zo6 zo6Var = this.s;
        Handler handler = this.o;
        if (payRetentionPopupHelper$Variant == payRetentionPopupHelper$Variant2) {
            u().P.setText(R.string.pay_retention_abandon_checkout);
            LinearLayout linearLayout = u().B;
            linearLayout.getClass();
            linearLayout.setVisibility(8);
            FrameLayout frameLayout = u().w;
            frameLayout.getClass();
            frameLayout.setVisibility(0);
            if (t() != null) {
                r();
                v();
                handler.removeCallbacks(zo6Var);
                handler.postDelayed(zo6Var, 2000L);
            }
        } else {
            handler.removeCallbacks(zo6Var);
            AnimatorSet animatorSet = this.r;
            if (animatorSet != null) {
                animatorSet.removeAllListeners();
            }
            AnimatorSet animatorSet2 = this.r;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.r = null;
            u().P.setText(R.string.pay_retention_discard_offer);
            FrameLayout frameLayout2 = u().w;
            frameLayout2.getClass();
            frameLayout2.setVisibility(8);
            LinearLayout linearLayout2 = u().B;
            linearLayout2.getClass();
            linearLayout2.setVisibility(0);
            fn7 fn7Var = (fn7) CollectionsKt.R(1, list);
            LinearLayout linearLayout3 = u().C;
            linearLayout3.getClass();
            ImageView imageView = u().u;
            imageView.getClass();
            AppCompatTextView appCompatTextView = u().N;
            appCompatTextView.getClass();
            TextView textView = u().K;
            textView.getClass();
            fn7 fn7Var2 = (fn7) CollectionsKt.R(0, list);
            if (fn7Var2 == null) {
                goa.i(linearLayout3);
            } else {
                goa.s(linearLayout3);
                imageView.setImageResource(fn7Var2.b);
                appCompatTextView.setText(fn7Var2.c);
                textView.setText(R.string.pay_retention_exclusive_offer);
            }
            LinearLayout linearLayout4 = u().D;
            linearLayout4.getClass();
            ImageView imageView2 = u().v;
            imageView2.getClass();
            AppCompatTextView appCompatTextView2 = u().O;
            appCompatTextView2.getClass();
            TextView textView2 = u().L;
            textView2.getClass();
            if (fn7Var == null) {
                goa.i(linearLayout4);
            } else {
                goa.s(linearLayout4);
                imageView2.setImageResource(fn7Var.b);
                appCompatTextView2.setText(fn7Var.c);
                textView2.setText(R.string.pay_retention_exclusive_offer);
            }
            if (fn7Var == null) {
                TextView textView3 = u().M;
                textView3.getClass();
                textView3.setVisibility(8);
            } else {
                TextView textView4 = u().M;
                textView4.getClass();
                textView4.setVisibility(0);
            }
        }
        ReportBean reportBean = this.f2632h;
        if (reportBean != null) {
            String sceneName = reportBean.getSceneName();
            String pageName = reportBean.getPageName();
            String orderSrc = reportBean.getOrderSrc();
            String bookId = reportBean.getBookId();
            String chapterId = reportBean.getChapterId();
            Integer chapterOrderId = reportBean.getChapterOrderId();
            String tBookId = reportBean.getTBookId();
            String clipId = reportBean.getClipId();
            String clickClipId = reportBean.getClickClipId();
            String playTraceId = reportBean.getPlayTraceId();
            yu0 yu0Var = this.f2633i;
            bxb.L("close_retain_show", sceneName, pageName, orderSrc, bookId, chapterId, chapterOrderId, tBookId, clipId, clickClipId, playTraceId, yu0Var != null ? yu0Var.a : 0, yu0Var != null ? (ShowPayMethodBean) yu0Var.c : null, yu0Var != null ? (List) yu0Var.d : null, yu0Var != null ? Integer.valueOf(yu0Var.b) : null, Integer.valueOf(gn7Var.a.ordinal() + 1));
        }
        goa.n(new bn7(this, i2), u().F);
        goa.n(new bn7(this, i3), u().E);
        o(Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE, Sdk.SDKError.Reason.JSON_PARAMS_ENCODE_ERROR_VALUE);
    }

    public final void r() {
        ImageView imageView = u().t;
        imageView.getClass();
        TextView textView = u().J;
        textView.getClass();
        List listT = t();
        listT.getClass();
        int i2 = this.q;
        List listT2 = t();
        listT2.getClass();
        q(imageView, textView, (cn7) listT.get(i2 % listT2.size()));
        ImageView imageView2 = u().s;
        imageView2.getClass();
        TextView textView2 = u().I;
        textView2.getClass();
        List listT3 = t();
        listT3.getClass();
        int i3 = this.q + 1;
        List listT4 = t();
        listT4.getClass();
        q(imageView2, textView2, (cn7) listT3.get(i3 % listT4.size()));
        ImageView imageView3 = u().q;
        imageView3.getClass();
        TextView textView3 = u().G;
        textView3.getClass();
        List listT5 = t();
        listT5.getClass();
        int i4 = this.q + 2;
        List listT6 = t();
        listT6.getClass();
        q(imageView3, textView3, (cn7) listT5.get(i4 % listT6.size()));
        ImageView imageView4 = u().r;
        imageView4.getClass();
        TextView textView4 = u().H;
        textView4.getClass();
        List listT7 = t();
        listT7.getClass();
        int i5 = this.q + 3;
        List listT8 = t();
        listT8.getClass();
        q(imageView4, textView4, (cn7) listT7.get(i5 % listT8.size()));
    }

    public final List t() {
        return (List) this.p.getValue();
    }

    public final hl2 u() {
        return (hl2) this.n.getValue();
    }

    public final void v() {
        LinearLayout linearLayout = u().A;
        linearLayout.getClass();
        p(linearLayout, 0.0f, 1.0f, 1.0f, 4.0f);
        LinearLayout linearLayout2 = u().z;
        linearLayout2.getClass();
        p(linearLayout2, t, 0.9f, 1.0f, 3.0f);
        LinearLayout linearLayout3 = u().x;
        linearLayout3.getClass();
        p(linearLayout3, u, 0.8f, 0.6f, 2.0f);
        LinearLayout linearLayout4 = u().y;
        linearLayout4.getClass();
        p(linearLayout4, v, 0.7f, 0.0f, 1.0f);
    }

    @Override // defpackage.td0
    public final void k() {
    }
}
