package com.newleaf.app.android.victor.hall.foryou.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import defpackage.cdb;
import defpackage.e46;
import defpackage.goa;
import defpackage.l25;
import defpackage.nw7;
import defpackage.yz7;
import defpackage.zi3;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR#\u0010\u0010\u001a\n \u000b*\u0004\u0018\u00010\n0\n8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/newleaf/app/android/victor/hall/foryou/view/PreferenceSavedTipView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lcdb;", "kotlin.jvm.PlatformType", "s", "Lkotlin/Lazy;", "getBinding", "()Lcdb;", "binding", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PreferenceSavedTipView extends ConstraintLayout {
    public static final /* synthetic */ int B = 0;
    public boolean A;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public final Lazy binding;
    public Function0 t;
    public e46 u;
    public final yz7 v;
    public final int w;
    public float x;
    public float y;
    public boolean z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreferenceSavedTipView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.binding = a.b(new nw7(this, 2));
        this.v = new yz7(this, 1);
        this.w = ViewConfiguration.get(context).getScaledTouchSlop();
        setClickable(true);
        setImportantForAccessibility(2);
        setBackgroundResource(R.drawable.bg_mask_toast_r4);
        setPadding(goa.e(12.0f), goa.e(12.0f), goa.e(12.0f), goa.e(12.0f));
        goa.n(new l25(this, 29), getBinding().s);
    }

    private final cdb getBinding() {
        return (cdb) this.binding.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.x = motionEvent.getX();
            this.y = motionEvent.getY();
        } else if (actionMasked == 1) {
            float x = motionEvent.getX() - this.x;
            float y = motionEvent.getY() - this.y;
            if (y > this.w && y > Math.abs(x)) {
                MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                motionEventObtain.setAction(3);
                super.dispatchTouchEvent(motionEventObtain);
                motionEventObtain.recycle();
                r();
                return true;
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        removeCallbacks(this.v);
        this.t = null;
        this.u = null;
        q();
        this.z = true;
        setVisibility(8);
        setAlpha(1.0f);
        setTranslationY(0.0f);
        super.onDetachedFromWindow();
    }

    public final void q() {
        animate().setListener(null).cancel();
        clearAnimation();
    }

    public final void r() {
        if (this.z) {
            return;
        }
        removeCallbacks(this.v);
        if (!isAttachedToWindow()) {
            s();
            return;
        }
        this.z = true;
        q();
        animate().alpha(0.0f).translationY(goa.e(12.0f)).setDuration(300L).setListener(new zi3(this)).start();
    }

    public final void s() {
        if (this.A) {
            return;
        }
        this.A = true;
        removeCallbacks(this.v);
        this.t = null;
        this.u = null;
        q();
        ViewParent parent = getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreferenceSavedTipView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        context.getClass();
    }

    public /* synthetic */ PreferenceSavedTipView(Context context, AttributeSet attributeSet, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, 0);
    }
}
