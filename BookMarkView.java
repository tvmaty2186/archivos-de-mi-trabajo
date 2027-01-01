package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.hall.bean.BookMarkInfo;
import defpackage.ji1;
import defpackage.re8;
import defpackage.z69;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/newleaf/app/android/victor/view/BookMarkView;", "Landroidx/appcompat/widget/AppCompatTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class BookMarkView extends AppCompatTextView {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f2342h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f2343i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BookMarkView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.f2342h = z69.a(3.0f);
        this.f2343i = ji1.g(R.color.color_fc4383);
        TypedArray typedArrayObtainStyledAttributes = null;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, re8.e);
                this.f2342h = typedArrayObtainStyledAttributes.getDimension(1, z69.a(3.0f));
                this.f2343i = typedArrayObtainStyledAttributes.getColor(0, ji1.g(R.color.color_fc4383));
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

    public final void h(BookMarkInfo bookMarkInfo) {
        int i2 = this.f2343i;
        if (bookMarkInfo != null) {
            try {
                String text = bookMarkInfo.getText();
                if (text != null && text.length() > 0) {
                    int color = -1;
                    try {
                        String text_color = bookMarkInfo.getText_color();
                        if (text_color != null && text_color.length() > 0) {
                            color = Color.parseColor(bookMarkInfo.getText_color());
                        }
                    } catch (Exception unused) {
                    }
                    setTextColor(color);
                    setText(bookMarkInfo.getText());
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadius(this.f2342h);
                    try {
                        String color2 = bookMarkInfo.getColor();
                        if (color2 == null || color2.length() <= 0) {
                            gradientDrawable.setColor(i2);
                        } else {
                            gradientDrawable.setColor(Color.parseColor(bookMarkInfo.getColor()));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        gradientDrawable.setColor(i2);
                    }
                    setBackground(gradientDrawable);
                    setVisibility(0);
                    return;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                return;
            }
        }
        setVisibility(8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BookMarkView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        context.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BookMarkView(Context context) {
        this(context, null, 0, 6, null);
        context.getClass();
    }

    public /* synthetic */ BookMarkView(Context context, AttributeSet attributeSet, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i2);
    }
}
