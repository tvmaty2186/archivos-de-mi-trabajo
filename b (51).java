package io.bidmachine.rendering.internal.view.privacy;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Insets;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.widget.FrameLayout;
import defpackage.g78;
import defpackage.h72;
import defpackage.sz9;
import defpackage.x20;
import io.bidmachine.rendering.internal.view.privacy.b;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class b extends FrameLayout {
    public static final /* synthetic */ int c = 0;
    public final Lazy a;
    public Function0 b;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class a extends Lambda implements Function0 {
        public a() {
            super(0);
        }

        public final void a() {
            b.this.getOnCloseClickListener().invoke();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class c extends Lambda implements Function0 {
        final /* synthetic */ Context a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Context context) {
            super(0);
            this.a = context;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final io.bidmachine.rendering.internal.view.privacy.c invoke() {
            io.bidmachine.rendering.internal.view.privacy.c cVar = new io.bidmachine.rendering.internal.view.privacy.c(this.a);
            cVar.setOnClickListener(new h72(7));
            return cVar;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class d extends Lambda implements Function0 {
        final /* synthetic */ Function1 a;
        final /* synthetic */ g78 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(Function1 function1, g78 g78Var) {
            super(0);
            this.a = function1;
            this.b = g78Var;
        }

        public final void a() {
            this.a.invoke(this.b);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Context context) {
        super(context);
        context.getClass();
        this.a = kotlin.a.b(new c(context));
        this.b = C0482b.a;
        setOnClickListener(new sz9(this, 12));
        io.bidmachine.rendering.internal.view.privacy.c privacySheetView = getPrivacySheetView();
        privacySheetView.setOnCloseButtonClickListener(new a());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        Unit unit = Unit.a;
        addView(privacySheetView, layoutParams);
        final int paddingBottom = getPrivacySheetView().getPaddingBottom();
        setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: f0c
            @Override // android.view.View.OnApplyWindowInsetsListener
            public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                b.a(this.a, paddingBottom, view, windowInsets);
                return windowInsets;
            }
        });
    }

    public static void a(b bVar, int i2, View view, WindowInsets windowInsets) {
        Rect rect;
        view.getClass();
        windowInsets.getClass();
        if (Build.VERSION.SDK_INT >= 30) {
            Insets insets = windowInsets.getInsets(WindowInsets.Type.systemBars());
            rect = new Rect(insets.left, insets.top, insets.right, insets.bottom);
        } else {
            rect = new Rect(windowInsets.getSystemWindowInsetLeft(), windowInsets.getSystemWindowInsetTop(), windowInsets.getSystemWindowInsetRight(), windowInsets.getSystemWindowInsetBottom());
        }
        bVar.getPrivacySheetView().setPadding(bVar.getPrivacySheetView().getPaddingLeft(), bVar.getPrivacySheetView().getPaddingTop(), bVar.getPrivacySheetView().getPaddingRight(), i2 + rect.bottom);
        bVar.setPadding(0, rect.top, 0, 0);
    }

    private final io.bidmachine.rendering.internal.view.privacy.c getPrivacySheetView() {
        return (io.bidmachine.rendering.internal.view.privacy.c) this.a.getValue();
    }

    public final void b(String str, String str2) {
        getPrivacySheetView().c(str, str2);
    }

    public final void c(ArrayList arrayList, Function1 function1) {
        BitmapDrawable bitmapDrawable;
        getPrivacySheetView().a();
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            g78 g78Var = (g78) obj;
            String str = g78Var.b;
            Bitmap bitmap = g78Var.d;
            if (bitmap != null) {
                Resources resources = getResources();
                resources.getClass();
                bitmapDrawable = new BitmapDrawable(resources, bitmap);
            } else {
                bitmapDrawable = null;
            }
            d dVar = new d(function1, g78Var);
            str.getClass();
            getPrivacySheetView().b(str, bitmapDrawable, dVar);
        }
    }

    @NotNull
    public final Function0<Unit> getOnCloseClickListener() {
        return this.b;
    }

    @Override // android.view.ViewGroup
    public final void measureChildWithMargins(View view, int i2, int i3, int i4, int i5) {
        view.getClass();
        int size = View.MeasureSpec.getSize(i2);
        Context context = getContext();
        context.getClass();
        int iJ = x20.j(context, 600.0f);
        Context context2 = getContext();
        context2.getClass();
        if (size >= x20.j(context2, 32.0f) + iJ) {
            i2 = View.MeasureSpec.makeMeasureSpec(iJ, 1073741824);
        }
        super.measureChildWithMargins(view, i2, i3, i4, i5);
    }

    public final void setOnCloseClickListener(@NotNull Function0<Unit> function0) {
        function0.getClass();
        this.b = function0;
    }

    public final void setSubtitle(@NotNull String str) {
        str.getClass();
        getPrivacySheetView().setSubtitle(str);
    }

    public final void setTitle(@NotNull String str) {
        str.getClass();
        getPrivacySheetView().setTitle(str);
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.view.privacy.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class C0482b extends Lambda implements Function0 {
        public static final C0482b a = new C0482b();

        public C0482b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            a();
            return Unit.a;
        }

        public final void a() {
        }
    }
}
