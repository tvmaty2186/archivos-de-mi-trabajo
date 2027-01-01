package io.bidmachine.rendering.internal.view.privacy;

import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.newleaf.app.android.victor.R;
import defpackage.ig;
import defpackage.x20;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class c extends LinearLayout {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f3266h = 0;
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class a extends Lambda implements Function0 {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LinearLayout invoke() {
            return (LinearLayout) c.this.findViewById(R.id.bmPrivacySheetActionButtonsContainer);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class b extends Lambda implements Function0 {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final View invoke() {
            return c.this.findViewById(R.id.bmPrivacySheetClose);
        }
    }

    /* JADX INFO: renamed from: io.bidmachine.rendering.internal.view.privacy.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class C0483c extends Lambda implements Function0 {
        public C0483c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LinearLayout invoke() {
            return (LinearLayout) c.this.findViewById(R.id.bmPrivacySheetFooterContainer);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class d extends Lambda implements Function0 {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) c.this.findViewById(R.id.bmPrivacySheetFooterText);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class e extends Lambda implements Function0 {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) c.this.findViewById(R.id.bmPrivacySheetFooterTitle);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class f extends Lambda implements Function0 {
        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) c.this.findViewById(R.id.bmPrivacySheetSubtitle);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    final class g extends Lambda implements Function0 {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TextView invoke() {
            return (TextView) c.this.findViewById(R.id.bmPrivacySheetTitle);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(Context context) {
        super(context);
        context.getClass();
        this.a = kotlin.a.b(new g());
        this.b = kotlin.a.b(new f());
        this.c = kotlin.a.b(new b());
        this.d = kotlin.a.b(new a());
        this.e = kotlin.a.b(new C0483c());
        this.f = kotlin.a.b(new e());
        this.g = kotlin.a.b(new d());
        View.inflate(context, R.layout.bm_privacy_sheet, this);
        setOrientation(1);
        setBackgroundResource(R.drawable.bm_bg_privacy_sheet);
        int iJ = x20.j(context, 16.0f);
        setPadding(iJ, iJ, iJ, 0);
    }

    private final LinearLayout getActionButtonsContainer() {
        Object value = this.d.getValue();
        value.getClass();
        return (LinearLayout) value;
    }

    private final View getCloseButton() {
        Object value = this.c.getValue();
        value.getClass();
        return (View) value;
    }

    private final LinearLayout getFooterContainer() {
        Object value = this.e.getValue();
        value.getClass();
        return (LinearLayout) value;
    }

    private final TextView getFooterTextTextView() {
        Object value = this.g.getValue();
        value.getClass();
        return (TextView) value;
    }

    private final TextView getFooterTitleTextView() {
        Object value = this.f.getValue();
        value.getClass();
        return (TextView) value;
    }

    private final TextView getSubtitleTextView() {
        Object value = this.b.getValue();
        value.getClass();
        return (TextView) value;
    }

    private final TextView getTitleTextView() {
        Object value = this.a.getValue();
        value.getClass();
        return (TextView) value;
    }

    public final void a() {
        getActionButtonsContainer().removeAllViews();
        io.bidmachine.util.e.g(getActionButtonsContainer());
    }

    public final void b(String str, BitmapDrawable bitmapDrawable, Function0 function0) {
        str.getClass();
        LinearLayout actionButtonsContainer = getActionButtonsContainer();
        Context context = getContext();
        context.getClass();
        io.bidmachine.rendering.internal.view.privacy.a aVar = new io.bidmachine.rendering.internal.view.privacy.a(context);
        aVar.setAllCaps(false);
        aVar.setMinHeight(x20.j(context, 40.0f));
        aVar.setMinWidth(0);
        aVar.setGravity(8388627);
        aVar.setIncludeFontPadding(false);
        aVar.setElevation(0.0f);
        aVar.setStateListAnimator(null);
        int iJ = x20.j(context, 24.0f);
        int iJ2 = x20.j(context, 10.0f);
        int iJ3 = x20.j(context, 8.0f);
        aVar.setPadding(iJ, iJ2, iJ, iJ2);
        aVar.setCompoundDrawablePadding(iJ3);
        aVar.setBackgroundResource(R.drawable.bm_bg_privacy_button);
        aVar.setTextColor(context.getColor(R.color.bm_privacy_button_text_color));
        aVar.setText(str);
        aVar.setActionIcon(bitmapDrawable);
        aVar.setOnClickListener(new ig(3, function0));
        actionButtonsContainer.addView(aVar, -1, -2);
        io.bidmachine.util.e.j(getActionButtonsContainer());
    }

    public final void c(String str, String str2) {
        boolean z = true;
        boolean z2 = str == null || str.length() == 0;
        if (str2 != null && str2.length() != 0) {
            z = false;
        }
        if (z2 && z) {
            io.bidmachine.util.e.g(getFooterContainer());
            return;
        }
        if (z2) {
            io.bidmachine.util.e.g(getFooterTitleTextView());
        } else {
            getFooterTitleTextView().setText(str);
            io.bidmachine.util.e.j(getFooterTitleTextView());
        }
        if (z) {
            io.bidmachine.util.e.g(getFooterTextTextView());
        } else {
            getFooterTextTextView().setText(str2);
            io.bidmachine.util.e.j(getFooterTextTextView());
        }
        io.bidmachine.util.e.j(getFooterContainer());
    }

    public final void setOnCloseButtonClickListener(@NotNull Function0<Unit> function0) {
        function0.getClass();
        getCloseButton().setOnClickListener(new ig(2, function0));
    }

    public final void setSubtitle(@NotNull String str) {
        str.getClass();
        getSubtitleTextView().setText(str);
    }

    public final void setTitle(@NotNull String str) {
        str.getClass();
        getTitleTextView().setText(str);
    }
}
