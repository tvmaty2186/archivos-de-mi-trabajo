package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.newleaf.app.android.victor.R;
import defpackage.jna;
import defpackage.pe8;
import defpackage.sg0;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class LinearProgressIndicatorSpec extends sg0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1052h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1053i;
    public boolean j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        int i3 = LinearProgressIndicator.n;
        jna.e(context, attributeSet, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        int[] iArr = pe8.x;
        jna.k(context, attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, R.attr.linearProgressIndicatorStyle, R.style.Widget_MaterialComponents_LinearProgressIndicator);
        this.f1052h = typedArrayObtainStyledAttributes.getInt(0, 1);
        this.f1053i = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.k = Math.min(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0), this.a);
        typedArrayObtainStyledAttributes.recycle();
        a();
        this.j = this.f1053i == 1;
    }

    @Override // defpackage.sg0
    public final void a() {
        super.a();
        if (this.k < 0) {
            zg0.p("Stop indicator size must be >= 0.");
            return;
        }
        if (this.f1052h == 0) {
            if (this.b > 0 && this.g == 0) {
                zg0.p("Rounded corners without gap are not supported in contiguous indeterminate animation.");
            } else {
                if (this.c.length >= 3) {
                    return;
                }
                zg0.p("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }

    public LinearProgressIndicatorSpec(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.linearProgressIndicatorStyle);
    }
}
