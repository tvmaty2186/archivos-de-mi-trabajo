package com.facebook.react.views.switchview;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import androidx.appcompat.widget.SwitchCompat;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0005\u0010\fJ\u0017\u0010\r\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\fJ\u0015\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000f\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0010\u0010\fJ\u0017\u0010\u0011\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\f¨\u0006\u0012"}, d2 = {"Lcom/facebook/react/views/switchview/ReactSwitch;", "Landroidx/appcompat/widget/SwitchCompat;", "", "checked", "", "setTrackColor", "(Z)V", "setChecked", "", TtmlNode.ATTR_TTS_COLOR, "setBackgroundColor", "(I)V", "(Ljava/lang/Integer;)V", "setThumbColor", TJAdUnitConstants.String.SPLIT_VIEW_TRIGGER_ON, "setOn", "setTrackColorForTrue", "setTrackColorForFalse", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactSwitch extends SwitchCompat {
    public boolean T;
    public Integer U;
    public Integer V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReactSwitch(Context context) {
        super(context);
        context.getClass();
        this.T = true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        setBackground(new RippleDrawable(new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}}, new int[]{color}), new ColorDrawable(color), null));
    }

    @Override // androidx.appcompat.widget.SwitchCompat, android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean checked) {
        if (!this.T || isChecked() == checked) {
            super.setChecked(isChecked());
            return;
        }
        this.T = false;
        super.setChecked(checked);
        setTrackColor(checked);
    }

    public final void setOn(boolean on) {
        if (isChecked() != on) {
            super.setChecked(on);
            setTrackColor(on);
        }
        this.T = true;
    }

    public final void setThumbColor(@Nullable Integer color) {
        Drawable thumbDrawable = super.getThumbDrawable();
        thumbDrawable.getClass();
        if (color == null) {
            thumbDrawable.clearColorFilter();
        } else {
            thumbDrawable.setColorFilter(new PorterDuffColorFilter(color.intValue(), PorterDuff.Mode.MULTIPLY));
        }
        if (color == null || !(getBackground() instanceof RippleDrawable)) {
            return;
        }
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{R.attr.state_pressed}}, new int[]{color.intValue()});
        Drawable background = getBackground();
        background.getClass();
        ((RippleDrawable) background).setColor(colorStateList);
    }

    public final void setTrackColor(@Nullable Integer color) {
        Drawable trackDrawable = super.getTrackDrawable();
        trackDrawable.getClass();
        if (color == null) {
            trackDrawable.clearColorFilter();
        } else {
            trackDrawable.setColorFilter(new PorterDuffColorFilter(color.intValue(), PorterDuff.Mode.MULTIPLY));
        }
    }

    public final void setTrackColorForFalse(@Nullable Integer color) {
        if (Intrinsics.b(color, this.U)) {
            return;
        }
        this.U = color;
        if (isChecked()) {
            return;
        }
        setTrackColor(this.U);
    }

    public final void setTrackColorForTrue(@Nullable Integer color) {
        if (Intrinsics.b(color, this.V)) {
            return;
        }
        this.V = color;
        if (isChecked()) {
            setTrackColor(this.V);
        }
    }

    private final void setTrackColor(boolean checked) {
        Integer num = this.V;
        if (num == null && this.U == null) {
            return;
        }
        if (!checked) {
            num = this.U;
        }
        setTrackColor(num);
    }
}
