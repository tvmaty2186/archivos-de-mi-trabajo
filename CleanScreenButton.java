package com.newleaf.app.android.victor.player.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import defpackage.kg;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR0\u0010\u0014\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/newleaf/app/android/victor/player/view/CleanScreenButton;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "isCheck", "", "setCheck", "(Z)V", "Lkotlin/Function1;", "b", "Lkotlin/jvm/functions/Function1;", "getOnCheckClickListener", "()Lkotlin/jvm/functions/Function1;", "setOnCheckClickListener", "(Lkotlin/jvm/functions/Function1;)V", "onCheckClickListener", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class CleanScreenButton extends FrameLayout {
    public static final /* synthetic */ int g = 0;
    public boolean a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public Function1 onCheckClickListener;
    public final ImageView c;
    public final ImageView d;
    public final LinearInterpolator e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanScreenButton(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.e = new LinearInterpolator();
        setClipChildren(false);
        setClipToPadding(false);
        ImageView imageView = new ImageView(context);
        imageView.setAlpha(this.a ? 0.0f : 1.0f);
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_CROP;
        imageView.setScaleType(scaleType);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        imageView.setImageResource(R.drawable.icon_player_expand);
        this.c = imageView;
        ImageView imageView2 = new ImageView(context);
        imageView2.setAlpha(this.a ? 1.0f : 0.0f);
        imageView2.setScaleType(scaleType);
        imageView2.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        imageView2.setImageResource(R.drawable.icon_player_collapse);
        this.d = imageView2;
        addView(imageView);
        addView(imageView2);
        setOnClickListener(new kg(this, 4));
    }

    @Nullable
    public final Function1<Boolean, Unit> getOnCheckClickListener() {
        return this.onCheckClickListener;
    }

    public final void setCheck(boolean isCheck) {
        this.a = isCheck;
        if (this.f) {
            return;
        }
        this.c.setAlpha(isCheck ? 0.0f : 1.0f);
        this.d.setAlpha(isCheck ? 1.0f : 0.0f);
    }

    public final void setOnCheckClickListener(@Nullable Function1<? super Boolean, Unit> function1) {
        this.onCheckClickListener = function1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CleanScreenButton(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        context.getClass();
    }

    public /* synthetic */ CleanScreenButton(Context context, AttributeSet attributeSet, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet);
    }
}
