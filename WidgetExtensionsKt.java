package io.adjoe.utils.widget;

import android.net.Uri;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import defpackage.yrb;
import io.adjoe.utils.widget.WidgetExtensionsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$FloatRef;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\u001aP\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00062\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u0006\u001a#\u0010\t\u001a\u00020\u0001*\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000f\u001a\u0014\u0010\u0010\u001a\u00020\u0001*\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013\u001a\u0014\u0010\u0010\u001a\u00020\u0001*\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0014¨\u0006\u0015"}, d2 = {"enableSwipeUpToDismiss", "", "Landroid/view/View;", "dismissThresholdDp", "", "onDismiss", "Lkotlin/Function1;", "onPanningStart", "onPanningEnd", "loadImageOrHide", "Landroid/widget/ImageView;", "imageUri", "Landroid/net/Uri;", "fallbackRes", "", "(Landroid/widget/ImageView;Landroid/net/Uri;Ljava/lang/Integer;)V", "setTextOrHide", "Landroid/widget/TextView;", "value", "Landroid/text/SpannableString;", "", "foundation_productionRelease"}, k = 2, mv = {1, 9, 0}, xi = 48)
public final class WidgetExtensionsKt {
    public static final boolean a(Ref$FloatRef ref$FloatRef, Ref$FloatRef ref$FloatRef2, Ref$BooleanRef ref$BooleanRef, float f, Function1 function1, float f2, Function1 function2, Function1 function3, View view, MotionEvent motionEvent) {
        ref$FloatRef.getClass();
        ref$FloatRef2.getClass();
        ref$BooleanRef.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        view.performClick();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            ref$FloatRef.element = motionEvent.getRawY();
            ref$FloatRef2.element = view.getTranslationY();
            ref$BooleanRef.element = false;
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked == 2) {
                float rawY = motionEvent.getRawY() - ref$FloatRef.element;
                float f3 = ref$FloatRef2.element;
                view.setTranslationY(Math.min(f3 + rawY, f3));
                if (!ref$BooleanRef.element && Math.abs(rawY) > 6.0f * f) {
                    ref$BooleanRef.element = true;
                }
                function1.invoke(view);
                return true;
            }
            if (actionMasked != 3) {
                return false;
            }
        }
        boolean z = ref$FloatRef2.element - view.getTranslationY() > f2;
        function2.invoke(view);
        if (z) {
            view.animate().translationY(ref$FloatRef2.element - (view.getHeight() * 1.2f)).alpha(0.0f).setDuration(160L).withEndAction(new yrb(0, function3, view)).start();
            return true;
        }
        view.animate().translationY(ref$FloatRef2.element).setDuration(140L).start();
        return true;
    }

    public static final void enableSwipeUpToDismiss(@NotNull View view, float f, @NotNull final Function1<? super View, Unit> function1, @NotNull final Function1<? super View, Unit> function2, @NotNull final Function1<? super View, Unit> function3) {
        view.getClass();
        function1.getClass();
        function2.getClass();
        function3.getClass();
        final float f2 = view.getResources().getDisplayMetrics().density;
        final float f3 = f * f2;
        final Ref$FloatRef ref$FloatRef = new Ref$FloatRef();
        final Ref$FloatRef ref$FloatRef2 = new Ref$FloatRef();
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        view.setOnTouchListener(new View.OnTouchListener() { // from class: zrb
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                return WidgetExtensionsKt.a(ref$FloatRef, ref$FloatRef2, ref$BooleanRef, f2, function2, f3, function3, function1, view2, motionEvent);
            }
        });
    }

    public static /* synthetic */ void enableSwipeUpToDismiss$default(View view, float f, Function1 function1, Function1 function2, Function1 function3, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            f = 24.0f;
        }
        enableSwipeUpToDismiss(view, f, function1, function2, function3);
    }

    public static final void loadImageOrHide(@NotNull ImageView imageView, @Nullable Uri uri, @Nullable Integer num) {
        imageView.getClass();
        if (uri != null) {
            imageView.setImageURI(uri);
        } else if (num != null) {
            imageView.setImageResource(num.intValue());
        } else {
            imageView.setVisibility(8);
        }
    }

    public static final void setTextOrHide(@NotNull TextView textView, @Nullable String str) {
        textView.getClass();
        if (str == null || StringsKt.V(str)) {
            textView.setVisibility(8);
        } else {
            textView.setText(str);
            textView.setVisibility(0);
        }
    }

    public static final void setTextOrHide(@NotNull TextView textView, @Nullable SpannableString spannableString) {
        textView.getClass();
        if (spannableString != null && !StringsKt.V(spannableString)) {
            textView.setText(spannableString);
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    public static final void a(Function1 function1, View view) {
        function1.getClass();
        view.getClass();
        function1.invoke(view);
    }
}
