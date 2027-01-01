package io.adjoe.utils.widget.bottomsheet;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.cardview.widget.CardView;
import com.newleaf.app.android.victor.R;
import defpackage.bh9;
import defpackage.cx8;
import defpackage.de;
import defpackage.f94;
import defpackage.g96;
import defpackage.h0;
import defpackage.hr0;
import defpackage.ig;
import defpackage.jg;
import defpackage.k53;
import defpackage.lu0;
import defpackage.x09;
import io.adjoe.utils.DensityKt;
import io.adjoe.utils.widget.WidgetExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheet;", "", "Landroid/app/Activity;", "activity", "Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam;", "param", "Lhr0;", "show", "(Landroid/app/Activity;Lio/adjoe/utils/widget/bottomsheet/AdjoeBottomSheetParam;)Lhr0;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AdjoeBottomSheet {

    @NotNull
    public static final AdjoeBottomSheet INSTANCE = new AdjoeBottomSheet();

    public static void a(TextView textView, String str, int i2, int i3, Function0 function0) {
        if (textView != null) {
            WidgetExtensionsKt.setTextOrHide(textView, str);
            textView.setTextColor(i2);
            textView.setBackgroundTintList(ColorStateList.valueOf(i3));
            textView.setOnClickListener(new ig(0, function0));
        }
    }

    public static final float b(RectF rectF) {
        rectF.getClass();
        return DensityKt.toDp(20);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x00a1  */
    @NotNull
    public final hr0 show(@NotNull Activity activity, @NotNull final AdjoeBottomSheetParam param) {
        int i2;
        int i3;
        activity.getClass();
        param.getClass();
        activity.setRequestedOrientation(14);
        final hr0 hr0Var = new hr0(activity, 0);
        hr0Var.o = hr0Var.getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge}).getBoolean(0, false);
        hr0Var.j = true;
        hr0Var.setCancelable(param.cancelable);
        hr0Var.setCanceledOnTouchOutside(param.cancelable);
        hr0Var.j().K = param.cancelable;
        hr0Var.j().J = true;
        hr0Var.j().L(param.cancelable);
        hr0Var.setOnDismissListener(new jg(param, activity, 0));
        hr0Var.j().N(3);
        ColorDrawable colorDrawable = new ColorDrawable(Color.parseColor(AdjoeBottomSheetConstant.WINDOW_BACKGROUND_COLOR));
        colorDrawable.setAlpha(AdjoeBottomSheetConstant.WINDOW_BACKGROUND_ALPHA);
        Window window = hr0Var.getWindow();
        if (window != null) {
            window.setBackgroundDrawable(colorDrawable);
        }
        Window window2 = hr0Var.getWindow();
        if (window2 != null) {
            window2.setDimAmount(0.0f);
        }
        LayoutInflater layoutInflater = activity.getLayoutInflater();
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(io.adjoe.R.layout.foundation_adjoe_bottom_sheet_layout, (ViewGroup) null);
        hr0Var.setContentView(viewInflate);
        FrameLayout frameLayout = (FrameLayout) hr0Var.findViewById(R.id.design_bottom_sheet);
        if (frameLayout == null) {
            i3 = 0;
            i2 = -1;
        } else {
            frameLayout.setBackground(null);
            FrameLayout frameLayout2 = (FrameLayout) hr0Var.findViewById(io.adjoe.R.id.bottom_sheet_container);
            if (frameLayout2 == null) {
                i3 = 0;
                i2 = -1;
            } else {
                g96 g96Var = new g96();
                x09 x09Var = new x09();
                x09 x09Var2 = new x09();
                h0 h0Var = new h0(0.0f);
                h0 h0Var2 = new h0(0.0f);
                k53 k53Var = new k53(0);
                k53 k53Var2 = new k53(0);
                k53 k53Var3 = new k53(0);
                i2 = -1;
                k53 k53Var4 = new k53(0);
                i3 = 0;
                float dp = DensityKt.toDp(20.0f);
                f94 f94VarQ = lu0.q(0);
                h0 h0Var3 = new h0(dp);
                float dp2 = DensityKt.toDp(20.0f);
                f94 f94VarQ2 = lu0.q(0);
                h0 h0Var4 = new h0(dp2);
                bh9 bh9Var = new bh9();
                bh9Var.a = f94VarQ;
                bh9Var.b = f94VarQ2;
                bh9Var.c = x09Var;
                bh9Var.d = x09Var2;
                bh9Var.e = h0Var3;
                bh9Var.f = h0Var4;
                bh9Var.g = h0Var;
                bh9Var.f353h = h0Var2;
                bh9Var.f354i = k53Var;
                bh9Var.j = k53Var2;
                bh9Var.k = k53Var3;
                bh9Var.l = k53Var4;
                g96Var.setShapeAppearanceModel(bh9Var);
                g96Var.n(ColorStateList.valueOf(-1));
                frameLayout2.setBackground(g96Var);
            }
        }
        View viewFindViewById = viewInflate.findViewById(io.adjoe.R.id.title_textview);
        viewFindViewById.getClass();
        TextView textView = (TextView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(io.adjoe.R.id.description_textview);
        viewFindViewById2.getClass();
        TextView textView2 = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(io.adjoe.R.id.primary_action);
        viewFindViewById3.getClass();
        TextView textView3 = (TextView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(io.adjoe.R.id.secondary_action);
        viewFindViewById4.getClass();
        TextView textView4 = (TextView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(io.adjoe.R.id.header_image);
        viewFindViewById5.getClass();
        ImageView imageView = (ImageView) viewFindViewById5;
        View viewFindViewById6 = viewInflate.findViewById(io.adjoe.R.id.login_card_view);
        viewFindViewById6.getClass();
        x09 x09Var3 = new x09();
        x09 x09Var4 = new x09();
        h0 h0Var5 = new h0(0.0f);
        h0 h0Var6 = new h0(0.0f);
        int i4 = i3;
        k53 k53Var5 = new k53(i4);
        k53 k53Var6 = new k53(i4);
        k53 k53Var7 = new k53(i4);
        k53 k53Var8 = new k53(i4);
        de deVar = new de(20);
        f94 f94VarQ3 = lu0.q(i3);
        de deVar2 = new de(21);
        f94 f94VarQ4 = lu0.q(i3);
        bh9 bh9Var2 = new bh9();
        bh9Var2.a = f94VarQ3;
        bh9Var2.b = f94VarQ4;
        bh9Var2.c = x09Var3;
        bh9Var2.d = x09Var4;
        bh9Var2.e = deVar;
        bh9Var2.f = deVar2;
        bh9Var2.g = h0Var5;
        bh9Var2.f353h = h0Var6;
        bh9Var2.f354i = k53Var5;
        bh9Var2.j = k53Var6;
        bh9Var2.k = k53Var7;
        bh9Var2.l = k53Var8;
        ((CardView) viewFindViewById6).setBackground(new g96(bh9Var2));
        Uri uri = param.imageURI;
        Integer num = param.imageResource;
        if (uri != null) {
            imageView.setImageURI(uri);
        } else if (num != null) {
            imageView.setImageResource(num.intValue());
        } else {
            imageView.setVisibility(8);
        }
        WidgetExtensionsKt.setTextOrHide(textView, param.title);
        String str = param.com.tiktok.appevents.contents.TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION java.lang.String;
        if (str != null) {
            int iT = StringsKt.T(str, AdjoeBottomSheetConstant.BOLD_TEXT, 0, false, 6);
            if (iT != i2) {
                SpannableString spannableString = new SpannableString(param.com.tiktok.appevents.contents.TTContentsEventConstants.Params.EVENT_PROPERTY_DESCRIPTION java.lang.String);
                Typeface typefaceB = cx8.b(io.adjoe.R.font.bold, activity);
                if (typefaceB != null) {
                    spannableString.setSpan(new StyleSpan(typefaceB.getStyle()), iT, iT + 15, 33);
                }
                textView2.setText(spannableString);
            } else {
                WidgetExtensionsKt.setTextOrHide(textView2, str);
            }
        }
        a(textView3, param.primaryActionTitle, -1, param.primaryColor, new Function0<Unit>() { // from class: io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheet.show.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m693invoke() {
                param.primaryAction.invoke();
                if (param.dismissOnPrimary) {
                    hr0Var.dismiss();
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m693invoke();
                return Unit.a;
            }
        });
        a(textView4, param.secondaryActionTitle, param.primaryColor, 0, new Function0<Unit>() { // from class: io.adjoe.utils.widget.bottomsheet.AdjoeBottomSheet.show.5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
            public final void m694invoke() {
                param.secondaryAction.invoke();
                if (param.dismissOnSecondary) {
                    hr0Var.dismiss();
                }
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                m694invoke();
                return Unit.a;
            }
        });
        hr0Var.show();
        return hr0Var;
    }

    public static final float a(RectF rectF) {
        rectF.getClass();
        return DensityKt.toDp(20);
    }

    public static final void a(AdjoeBottomSheetParam adjoeBottomSheetParam, Activity activity, DialogInterface dialogInterface) {
        adjoeBottomSheetParam.getClass();
        activity.getClass();
        Function0 function0 = adjoeBottomSheetParam.onDismiss;
        if (function0 != null) {
            function0.invoke();
        }
        activity.setRequestedOrientation(4);
    }

    public static final void a(Function0 function0, View view) {
        function0.getClass();
        function0.invoke();
    }
}
