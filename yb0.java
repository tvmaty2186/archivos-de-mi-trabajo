package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import com.google.android.material.badge.BadgeState$State;
import com.newleaf.app.android.victor.R;
import java.io.IOException;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class yb0 {
    public final BadgeState$State a;
    public final BadgeState$State b = new BadgeState$State();
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float f4616h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4617i;
    public final int j;
    public final int k;

    public yb0(Context context, BadgeState$State badgeState$State) {
        AttributeSet attributeSetAsAttributeSet;
        int styleAttribute;
        int next;
        badgeState$State = badgeState$State == null ? new BadgeState$State() : badgeState$State;
        int i2 = badgeState$State.badgeResId;
        if (i2 != 0) {
            try {
                XmlResourceParser xml = context.getResources().getXml(i2);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                if (!TextUtils.equals(xml.getName(), "badge")) {
                    throw new XmlPullParserException("Must have a <" + ((Object) "badge") + "> start tag");
                }
                attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                styleAttribute = attributeSetAsAttributeSet.getStyleAttribute();
            } catch (IOException | XmlPullParserException e) {
                Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i2));
                notFoundException.initCause(e);
                throw notFoundException;
            }
        } else {
            attributeSetAsAttributeSet = null;
            styleAttribute = 0;
        }
        TypedArray typedArrayL = jna.L(context, attributeSetAsAttributeSet, pe8.c, R.attr.badgeStyle, styleAttribute == 0 ? R.style.Widget_MaterialComponents_Badge : styleAttribute, new int[0]);
        Resources resources = context.getResources();
        this.c = typedArrayL.getDimensionPixelSize(4, -1);
        this.f4617i = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.d = typedArrayL.getDimensionPixelSize(14, -1);
        this.e = typedArrayL.getDimension(12, resources.getDimension(R.dimen.m3_badge_size));
        this.g = typedArrayL.getDimension(17, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f = typedArrayL.getDimension(3, resources.getDimension(R.dimen.m3_badge_size));
        this.f4616h = typedArrayL.getDimension(13, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.k = typedArrayL.getInt(24, 1);
        this.b.alpha = badgeState$State.alpha == -2 ? 255 : badgeState$State.alpha;
        if (badgeState$State.number != -2) {
            this.b.number = badgeState$State.number;
        } else {
            boolean zHasValue = typedArrayL.hasValue(23);
            BadgeState$State badgeState$State2 = this.b;
            if (zHasValue) {
                badgeState$State2.number = typedArrayL.getInt(23, 0);
            } else {
                badgeState$State2.number = -1;
            }
        }
        if (badgeState$State.text != null) {
            this.b.text = badgeState$State.text;
        } else if (typedArrayL.hasValue(7)) {
            this.b.text = typedArrayL.getString(7);
        }
        this.b.contentDescriptionForText = badgeState$State.contentDescriptionForText;
        this.b.contentDescriptionNumberless = badgeState$State.contentDescriptionNumberless == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : badgeState$State.contentDescriptionNumberless;
        this.b.contentDescriptionQuantityStrings = badgeState$State.contentDescriptionQuantityStrings == 0 ? R.plurals.mtrl_badge_content_description : badgeState$State.contentDescriptionQuantityStrings;
        this.b.contentDescriptionExceedsMaxBadgeNumberRes = badgeState$State.contentDescriptionExceedsMaxBadgeNumberRes == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : badgeState$State.contentDescriptionExceedsMaxBadgeNumberRes;
        this.b.isVisible = Boolean.valueOf(badgeState$State.isVisible == null || badgeState$State.isVisible.booleanValue());
        this.b.maxCharacterCount = badgeState$State.maxCharacterCount == -2 ? typedArrayL.getInt(21, -2) : badgeState$State.maxCharacterCount;
        this.b.maxNumber = badgeState$State.maxNumber == -2 ? typedArrayL.getInt(22, -2) : badgeState$State.maxNumber;
        this.b.badgeShapeAppearanceResId = Integer.valueOf(badgeState$State.badgeShapeAppearanceResId == null ? typedArrayL.getResourceId(5, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : badgeState$State.badgeShapeAppearanceResId.intValue());
        this.b.badgeShapeAppearanceOverlayResId = Integer.valueOf(badgeState$State.badgeShapeAppearanceOverlayResId == null ? typedArrayL.getResourceId(6, 0) : badgeState$State.badgeShapeAppearanceOverlayResId.intValue());
        this.b.badgeWithTextShapeAppearanceResId = Integer.valueOf(badgeState$State.badgeWithTextShapeAppearanceResId == null ? typedArrayL.getResourceId(15, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : badgeState$State.badgeWithTextShapeAppearanceResId.intValue());
        this.b.badgeWithTextShapeAppearanceOverlayResId = Integer.valueOf(badgeState$State.badgeWithTextShapeAppearanceOverlayResId == null ? typedArrayL.getResourceId(16, 0) : badgeState$State.badgeWithTextShapeAppearanceOverlayResId.intValue());
        this.b.backgroundColor = Integer.valueOf(badgeState$State.backgroundColor == null ? jr0.n(context, typedArrayL, 1).getDefaultColor() : badgeState$State.backgroundColor.intValue());
        this.b.badgeTextAppearanceResId = Integer.valueOf(badgeState$State.badgeTextAppearanceResId == null ? typedArrayL.getResourceId(8, R.style.TextAppearance_MaterialComponents_Badge) : badgeState$State.badgeTextAppearanceResId.intValue());
        if (badgeState$State.badgeTextColor != null) {
            this.b.badgeTextColor = badgeState$State.badgeTextColor;
        } else {
            boolean zHasValue2 = typedArrayL.hasValue(9);
            BadgeState$State badgeState$State3 = this.b;
            if (zHasValue2) {
                badgeState$State3.badgeTextColor = Integer.valueOf(jr0.n(context, typedArrayL, 9).getDefaultColor());
            } else {
                this.b.badgeTextColor = Integer.valueOf(new d9a(context, badgeState$State3.badgeTextAppearanceResId.intValue()).j.getDefaultColor());
            }
        }
        this.b.badgeGravity = Integer.valueOf(badgeState$State.badgeGravity == null ? typedArrayL.getInt(2, 8388661) : badgeState$State.badgeGravity.intValue());
        this.b.badgeHorizontalPadding = Integer.valueOf(badgeState$State.badgeHorizontalPadding == null ? typedArrayL.getDimensionPixelSize(11, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding)) : badgeState$State.badgeHorizontalPadding.intValue());
        this.b.badgeVerticalPadding = Integer.valueOf(badgeState$State.badgeVerticalPadding == null ? typedArrayL.getDimensionPixelSize(10, resources.getDimensionPixelSize(R.dimen.m3_badge_with_text_vertical_padding)) : badgeState$State.badgeVerticalPadding.intValue());
        this.b.horizontalOffsetWithoutText = Integer.valueOf(badgeState$State.horizontalOffsetWithoutText == null ? typedArrayL.getDimensionPixelOffset(18, 0) : badgeState$State.horizontalOffsetWithoutText.intValue());
        this.b.verticalOffsetWithoutText = Integer.valueOf(badgeState$State.verticalOffsetWithoutText == null ? typedArrayL.getDimensionPixelOffset(25, 0) : badgeState$State.verticalOffsetWithoutText.intValue());
        this.b.horizontalOffsetWithText = Integer.valueOf(badgeState$State.horizontalOffsetWithText == null ? typedArrayL.getDimensionPixelOffset(19, this.b.horizontalOffsetWithoutText.intValue()) : badgeState$State.horizontalOffsetWithText.intValue());
        this.b.verticalOffsetWithText = Integer.valueOf(badgeState$State.verticalOffsetWithText == null ? typedArrayL.getDimensionPixelOffset(26, this.b.verticalOffsetWithoutText.intValue()) : badgeState$State.verticalOffsetWithText.intValue());
        this.b.largeFontVerticalOffsetAdjustment = Integer.valueOf(badgeState$State.largeFontVerticalOffsetAdjustment == null ? typedArrayL.getDimensionPixelOffset(20, 0) : badgeState$State.largeFontVerticalOffsetAdjustment.intValue());
        this.b.additionalHorizontalOffset = Integer.valueOf(badgeState$State.additionalHorizontalOffset == null ? 0 : badgeState$State.additionalHorizontalOffset.intValue());
        this.b.additionalVerticalOffset = Integer.valueOf(badgeState$State.additionalVerticalOffset == null ? 0 : badgeState$State.additionalVerticalOffset.intValue());
        this.b.autoAdjustToWithinGrandparentBounds = Boolean.valueOf(badgeState$State.autoAdjustToWithinGrandparentBounds == null ? typedArrayL.getBoolean(0, false) : badgeState$State.autoAdjustToWithinGrandparentBounds.booleanValue());
        typedArrayL.recycle();
        Locale locale = badgeState$State.numberLocale;
        BadgeState$State badgeState$State4 = this.b;
        if (locale == null) {
            badgeState$State4.numberLocale = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            badgeState$State4.numberLocale = badgeState$State.numberLocale;
        }
        this.a = badgeState$State;
    }
}
