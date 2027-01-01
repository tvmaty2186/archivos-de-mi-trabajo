package com.newleaf.app.android.victor.view.roundview;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.lb0;
import defpackage.m09;
import defpackage.vc8;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B'\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u0017\u0010\u0014\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0015\u0010\u000fJ\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\u000fJ\u0017\u0010\u0017\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0017\u0010\u000fJ\u0017\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u000fJ\u0017\u0010\u001b\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/newleaf/app/android/victor/view/roundview/RoundConstraintLayout;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "radiusDp", "", "setRadius", "(F)V", "setRadiusLeft", "setRadiusRight", "setRadiusTop", "setRadiusBottom", "setRadiusTopLeft", "setRadiusTopRight", "setRadiusBottomLeft", "setRadiusBottomRight", "widthDp", "setStrokeWidth", TtmlNode.ATTR_TTS_COLOR, "setStrokeColor", "(I)V", "Lm09;", "s", "Lkotlin/Lazy;", "getMHelper", "()Lm09;", "mHelper", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public class RoundConstraintLayout extends ConstraintLayout {
    public static final /* synthetic */ int t = 0;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy mHelper;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RoundConstraintLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.mHelper = a.b(new vc8(20));
        getMHelper().b(context, attributeSet, this);
    }

    private final m09 getMHelper() {
        return (m09) this.mHelper.getValue();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        canvas.getClass();
        canvas.saveLayer(getMHelper().d, null, 31);
        super.draw(canvas);
        getMHelper().a(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        getMHelper().c(i2, i3);
    }

    public final void q(float f, float f2) {
        getMHelper().e(f, f2, 0.0f, 0.0f);
    }

    public void setRadius(float radiusDp) {
        getMHelper().d(radiusDp);
    }

    public void setRadiusBottom(float radiusDp) {
        getMHelper().f(radiusDp);
    }

    public void setRadiusBottomLeft(float radiusDp) {
        m09 mHelper = getMHelper();
        Context context = mHelper.a;
        if (context == null) {
            return;
        }
        mHelper.r = lb0.o(context, radiusDp);
        if (mHelper.b != null) {
            mHelper.c(mHelper.l, mHelper.m);
            mHelper.b.invalidate();
        }
    }

    public void setRadiusBottomRight(float radiusDp) {
        m09 mHelper = getMHelper();
        Context context = mHelper.a;
        if (context == null) {
            return;
        }
        mHelper.s = lb0.o(context, radiusDp);
        if (mHelper.b != null) {
            mHelper.c(mHelper.l, mHelper.m);
            mHelper.b.invalidate();
        }
    }

    public void setRadiusLeft(float radiusDp) {
        m09 mHelper = getMHelper();
        Context context = mHelper.a;
        if (context == null) {
            return;
        }
        float fO = lb0.o(context, radiusDp);
        mHelper.p = fO;
        mHelper.r = fO;
        if (mHelper.b != null) {
            mHelper.c(mHelper.l, mHelper.m);
            mHelper.b.invalidate();
        }
    }

    public void setRadiusRight(float radiusDp) {
        m09 mHelper = getMHelper();
        Context context = mHelper.a;
        if (context == null) {
            return;
        }
        float fO = lb0.o(context, radiusDp);
        mHelper.q = fO;
        mHelper.s = fO;
        if (mHelper.b != null) {
            mHelper.c(mHelper.l, mHelper.m);
            mHelper.b.invalidate();
        }
    }

    public void setRadiusTop(float radiusDp) {
        m09 mHelper = getMHelper();
        Context context = mHelper.a;
        if (context == null) {
            return;
        }
        float fO = lb0.o(context, radiusDp);
        mHelper.p = fO;
        mHelper.q = fO;
        if (mHelper.b != null) {
            mHelper.c(mHelper.l, mHelper.m);
            mHelper.b.invalidate();
        }
    }

    public void setRadiusTopLeft(float radiusDp) {
        m09 mHelper = getMHelper();
        Context context = mHelper.a;
        if (context == null) {
            return;
        }
        mHelper.p = lb0.o(context, radiusDp);
        if (mHelper.b != null) {
            mHelper.c(mHelper.l, mHelper.m);
            mHelper.b.invalidate();
        }
    }

    public void setRadiusTopRight(float radiusDp) {
        m09 mHelper = getMHelper();
        Context context = mHelper.a;
        if (context == null) {
            return;
        }
        mHelper.q = lb0.o(context, radiusDp);
        if (mHelper.b != null) {
            mHelper.c(mHelper.l, mHelper.m);
            mHelper.b.invalidate();
        }
    }

    public void setStrokeColor(int color) {
        m09 mHelper = getMHelper();
        mHelper.n = color;
        if (mHelper.b != null) {
            mHelper.c(mHelper.l, mHelper.m);
            mHelper.b.invalidate();
        }
    }

    public void setStrokeWidth(float widthDp) {
        m09 mHelper = getMHelper();
        Context context = mHelper.a;
        if (context == null) {
            return;
        }
        mHelper.o = lb0.o(context, widthDp);
        if (mHelper.b != null) {
            mHelper.c(mHelper.l, mHelper.m);
            mHelper.b.invalidate();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundConstraintLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RoundConstraintLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ RoundConstraintLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
