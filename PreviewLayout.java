package com.newleaf.app.android.victor.player.widgetView;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.view.CustomBackgroundLinearDrawable$Angle;
import defpackage.cd1;
import defpackage.goa;
import defpackage.nw7;
import defpackage.py7;
import defpackage.qv7;
import defpackage.qx1;
import defpackage.rx1;
import defpackage.u58;
import defpackage.xx1;
import defpackage.y02;
import defpackage.z69;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR#\u0010\u0016\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/newleaf/app/android/victor/player/widgetView/PreviewLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "mContext", "Landroid/util/AttributeSet;", "attr", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "a", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "Lpy7;", "kotlin.jvm.PlatformType", "b", "Lkotlin/Lazy;", "getMBinding", "()Lpy7;", "mBinding", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class PreviewLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public Context mContext;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy mBinding;
    public qv7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewLayout(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.mContext = context;
        this.mBinding = a.b(new nw7(this, 3));
        getMBinding();
        goa.n(new u58(this, 1), getMBinding().v);
        View view = getMBinding().w;
        ArrayList arrayListK = cd1.k(new qx1(Color.parseColor("#80B07237"), 0.0f), new qx1(Color.parseColor("#00B07237"), 0.3f));
        CustomBackgroundLinearDrawable$Angle customBackgroundLinearDrawable$Angle = CustomBackgroundLinearDrawable$Angle.RIGHT_TO_LEFT;
        view.setBackground(new xx1(cd1.k(new rx1(arrayListK, customBackgroundLinearDrawable$Angle)), goa.e(4.0f), new rx1(cd1.k(new qx1(Color.parseColor("#D99059"), 0.0f), new qx1(Color.parseColor("#003D301A"), 0.1f)), customBackgroundLinearDrawable$Angle), z69.a(0.5f), 0.0f, null, 0.0f, 0.0f, 496));
    }

    private final py7 getMBinding() {
        return (py7) this.mBinding.getValue();
    }

    public final void a() {
        if (goa.k(this)) {
            setVisibility(8);
        }
    }

    public final void b(long j) {
        if (j < 0) {
            return;
        }
        long j2 = j / 3600;
        long j3 = j - (3600 * j2);
        long j4 = j3 / 60;
        long j5 = j3 - (60 * j4);
        if (j4 < 0) {
            j4 = 0;
        }
        long j6 = j5 >= 0 ? j5 : 0L;
        String[] strArr = new String[3];
        if (j2 < 10) {
            strArr[0] = y02.i(j2, MBridgeConstans.ENDCARD_URL_TYPE_PL);
        } else {
            strArr[0] = String.valueOf(j2);
        }
        if (j4 < 10) {
            strArr[1] = y02.i(j4, MBridgeConstans.ENDCARD_URL_TYPE_PL);
        } else {
            strArr[1] = String.valueOf(j4);
        }
        if (j6 < 10) {
            strArr[2] = y02.i(j6, MBridgeConstans.ENDCARD_URL_TYPE_PL);
        } else {
            strArr[2] = String.valueOf(j6);
        }
        getMBinding().r.setText(strArr[1]);
        getMBinding().s.setText(strArr[2]);
    }

    @NotNull
    public final Context getMContext() {
        return this.mContext;
    }

    public final void setMContext(@NotNull Context context) {
        context.getClass();
        this.mContext = context;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewLayout(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PreviewLayout(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ PreviewLayout(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
