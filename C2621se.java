package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.Locale;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.se, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2621se extends LinearLayout {
    public final Bitmap A00;

    public C2621se(C1027Hi c1027Hi, EnumC2638sv enumC2638sv) {
        super(c1027Hi);
        this.A00 = AbstractC2507qo.A01(EnumC2506qn.AD_CHOICE_ICON);
        c1027Hi.A0F().ABk(enumC2638sv.name().toLowerCase(Locale.US));
        A00();
        setAdChoiceIcon(c1027Hi);
    }

    private void A00() {
        setOrientation(0);
        setPadding(AbstractC2452pv.A0K, AbstractC2452pv.A0K, AbstractC2452pv.A0K, AbstractC2452pv.A0K);
        setClipToPadding(false);
        setGravity(17);
        AbstractC2495qc.A0O(this, -859190839);
        AbstractC2495qc.A0F(AbstractC2452pv.A0D, this);
    }

    private void setAdChoiceIcon(C1027Hi c1027Hi) {
        ImageView imageView = new ImageView(c1027Hi);
        AbstractC2495qc.A0L(imageView);
        imageView.setImageBitmap(this.A00);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setAdjustViewBounds(true);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(-2, AbstractC2452pv.A0X));
        addView(imageView);
    }
}
