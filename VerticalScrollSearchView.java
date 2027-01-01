package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.aliyun.sls.android.network_diagnosis.INetworkDiagnosis;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.manager.k;
import com.newleaf.app.android.victor.manager.o;
import defpackage.f6c;
import defpackage.fdb;
import defpackage.goa;
import defpackage.h2b;
import defpackage.ji1;
import defpackage.lt8;
import defpackage.re8;
import defpackage.u8b;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fR*\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R*\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0017\u0010\u0012\"\u0004\b\u0018\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/newleaf/app/android/victor/view/VerticalScrollSearchView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getCurrentData", "()Ljava/lang/String;", "Lkotlin/Function0;", "", "z", "Lkotlin/jvm/functions/Function0;", "getLogoClickAction", "()Lkotlin/jvm/functions/Function0;", "setLogoClickAction", "(Lkotlin/jvm/functions/Function0;)V", "logoClickAction", INetworkDiagnosis.DNS_TYPE_IPv4, "getFilterClickAction", "setFilterClickAction", "filterClickAction", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class VerticalScrollSearchView extends ConstraintLayout {
    public static final /* synthetic */ int B = 0;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public Function0 filterClickAction;
    public fdb s;
    public final int t;
    public final int u;
    public final int v;
    public final int w;
    public final int x;
    public final int y;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public Function0 logoClickAction;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VerticalScrollSearchView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.t = -16777216;
        this.u = 1000;
        this.v = 1000;
        setClipChildren(false);
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.A);
                this.t = typedArrayObtainStyledAttributes.getColor(5, -16777216);
                typedArrayObtainStyledAttributes.getInteger(6, 10);
                this.u = typedArrayObtainStyledAttributes.getInteger(0, 1000);
                this.v = typedArrayObtainStyledAttributes.getInteger(1, 20000);
                this.w = typedArrayObtainStyledAttributes.getResourceId(2, 0);
                this.x = (int) typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
                this.y = (int) typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Exception e) {
                e.printStackTrace();
                if (typedArrayObtainStyledAttributes != null) {
                    typedArrayObtainStyledAttributes.recycle();
                }
            }
        } catch (Throwable th) {
            if (typedArrayObtainStyledAttributes != null) {
                typedArrayObtainStyledAttributes.recycle();
            }
            throw th;
        }
    }

    @Nullable
    public final String getCurrentData() {
        if (this.s == null) {
            this.s = fdb.a(LayoutInflater.from(getContext()), this);
            r();
        }
        fdb fdbVar = this.s;
        if (fdbVar != null) {
            return ((VerticalRollingView) fdbVar.j).getCurrentText();
        }
        return null;
    }

    @Nullable
    public final Function0<Unit> getFilterClickAction() {
        return this.filterClickAction;
    }

    @Nullable
    public final Function0<Unit> getLogoClickAction() {
        return this.logoClickAction;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.s != null) {
            return;
        }
        this.s = fdb.a(LayoutInflater.from(getContext()), this);
        r();
    }

    public final void q() {
        if (this.s == null) {
            this.s = fdb.a(LayoutInflater.from(getContext()), this);
            r();
        }
        fdb fdbVar = this.s;
        if (fdbVar != null) {
            fdbVar.f.setVisibility(8);
        }
    }

    public final void r() {
        fdb fdbVar = this.s;
        if (fdbVar != null) {
            ImageView imageView = (ImageView) fdbVar.f2762h;
            TextView textView = fdbVar.e;
            VerticalRollingView verticalRollingView = (VerticalRollingView) fdbVar.j;
            int i2 = this.t;
            verticalRollingView.setTextColor(i2);
            verticalRollingView.setAnimDuration(this.u);
            verticalRollingView.setAnimInterval(this.v);
            textView.setTextColor(i2);
            textView.setHintTextColor(i2);
            textView.setVisibility(8);
            int i3 = this.w;
            if (i3 > 0) {
                imageView.setImageResource(i3);
            }
            u8b.a(imageView, Integer.valueOf(this.x), Integer.valueOf(this.y));
            t();
            s();
        }
    }

    public final void s() {
        if (this.s == null) {
            this.s = fdb.a(LayoutInflater.from(getContext()), this);
            r();
        }
        fdb fdbVar = this.s;
        if (fdbVar != null) {
            ImageView imageView = (ImageView) fdbVar.f2763i;
            TextView textView = fdbVar.f;
            imageView.setVisibility(0);
            goa.n(new h2b(this, 0), imageView);
            try {
                Lazy lazy = o.a;
                String strC = o.c();
                if (strC == null || strC.length() <= 0) {
                    textView.setVisibility(8);
                } else {
                    textView.setVisibility(0);
                    if (ji1.x()) {
                        strC = "\u202a" + strC + "\u202c";
                    }
                    textView.setText(strC);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            com.newleaf.app.android.victor.report.kissreport.c cVar = lt8.a;
            Lazy lazy2 = o.a;
            cVar.j1("appEntry_show", "discover_right_corner", o.d());
        }
    }

    public final void setFilterClickAction(@Nullable Function0<Unit> function0) {
        this.filterClickAction = function0;
    }

    public final void setLogoClickAction(@Nullable Function0<Unit> function0) {
        this.logoClickAction = function0;
    }

    public final void t() {
        fdb fdbVar = this.s;
        if (fdbVar != null) {
            ImageView imageView = fdbVar.c;
            LinearLayout linearLayout = fdbVar.d;
            ImageView imageView2 = fdbVar.b;
            imageView.setVisibility(0);
            fdbVar.k.setVisibility(0);
            imageView2.setVisibility(0);
            goa.r(linearLayout, null, Integer.valueOf(goa.e(4.0f)), null, Integer.valueOf(goa.e(4.0f)), 5);
            linearLayout.setPadding(ji1.x() ? 0 : goa.e(4.0f), 0, ji1.x() ? goa.e(4.0f) : 0, 0);
            linearLayout.setBackgroundResource(R.drawable.bg_rs_fills_default_fill_4_line_default_line_4_corner8);
            goa.r((FrameLayout) fdbVar.g, Integer.valueOf(ji1.x() ? 0 : goa.e(4.0f)), null, Integer.valueOf(ji1.x() ? goa.e(4.0f) : 0), null, 10);
            goa.r((ImageView) fdbVar.f2763i, Integer.valueOf(ji1.x() ? 0 : goa.e(12.0f)), null, Integer.valueOf(ji1.x() ? goa.e(12.0f) : 0), null, 10);
            fdbVar.e.setTextSize(14.0f);
            ((VerticalRollingView) fdbVar.j).setTextSize(14.0f);
            String iconUrl = k.k.r().getIconUrl();
            if (iconUrl == null) {
                iconUrl = "";
            }
            f6c.A(imageView, iconUrl, Integer.valueOf(R.drawable.icon_login_logo), null, null, null, false, null, 8184);
            goa.n(new h2b(this, 1), imageView);
            goa.n(new h2b(this, 2), imageView2);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VerticalScrollSearchView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VerticalScrollSearchView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ VerticalScrollSearchView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
