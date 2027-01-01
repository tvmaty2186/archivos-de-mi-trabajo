package com.cicada.player.utils.webVtt;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.TypefaceSpan;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.cicada.player.utils.Logger;
import com.cicada.player.utils.ass.BorderedSpan;
import defpackage.k5c;
import defpackage.lhc;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class WebVttResolver {
    public static final float DEFAULT_ENLARGE_LINE_SPACE_FACTOR = 1.25f;
    private static final float DEFAULT_LINE_SPACE_FACTOR = 1.0f;
    private static final float DEFAULT_LINE_SPACE_PIXELS = 0.0f;
    private static final float DEFAULT_MAX_SHOWING_WIDTH_FACTOR = 0.7f;
    private static final int DEFAULT_VIDEO_HEIGHT = -1;
    private static final int DEFAULT_VIDEO_WIDTH = -1;
    private static final String TAG = "WebVttResolver";
    private Context mContext;
    private VttTextViewPool mTextViewPool;
    private Map<String, Typeface> mFontTypeface = new HashMap();
    private WebVttHeader mVttHeader = new WebVttHeader();
    private int videoDisplayWidth = -1;
    private int videoDisplayHeight = -1;

    public WebVttResolver(Context context) {
        this.mContext = context;
        this.mTextViewPool = new VttTextViewPool(context);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0059  */
    private void applyCueSettingToAttribute(VttLocationAttribute vttLocationAttribute, VttCueSetting vttCueSetting) {
        int i2;
        if (vttCueSetting.hasSettings) {
            if (vttCueSetting.line.getValue() > 0.0f) {
                vttLocationAttribute.posY = getPxFromLinePosition(vttCueSetting.line, vttCueSetting.lineAlign, this.videoDisplayHeight);
            }
            if (vttCueSetting.position.getValue() > 0.0f) {
                vttLocationAttribute.posX = getPxFromLinePosition(vttCueSetting.position, vttCueSetting.positionAlign, this.videoDisplayWidth);
            }
            VttCueSetting.WebVttAlign webVttAlign = vttCueSetting.align;
            vttLocationAttribute.align = webVttAlign;
            if (webVttAlign != VttCueSetting.WebVttAlign.INVALID) {
                if (webVttAlign == VttCueSetting.WebVttAlign.START || webVttAlign == VttCueSetting.WebVttAlign.LEFT) {
                    i2 = VttLocationAttribute.ALIGN_START;
                } else if (webVttAlign == VttCueSetting.WebVttAlign.CENTER) {
                    i2 = VttLocationAttribute.ALIGN_CENTER;
                } else if (webVttAlign == VttCueSetting.WebVttAlign.RIGHT || webVttAlign == VttCueSetting.WebVttAlign.END) {
                    i2 = VttLocationAttribute.ALIGN_END;
                } else {
                    i2 = VttLocationAttribute.ALIGN_START;
                }
                vttLocationAttribute.mAlignment = i2;
            }
            vttLocationAttribute.size = vttCueSetting.size;
        }
    }

    private void applyPseudoClassToAttribute(VttContentAttribute vttContentAttribute, String str) {
        int i2;
        if (str.equals("b")) {
            vttContentAttribute.mBold = true;
            i2 = vttContentAttribute.styleFlags | 32;
        } else {
            if (!str.equals("i")) {
                return;
            }
            vttContentAttribute.mItalic = true;
            i2 = vttContentAttribute.styleFlags | 16;
        }
        vttContentAttribute.styleFlags = i2;
    }

    private void applyRegionToAttribute(VttLocationAttribute vttLocationAttribute, VttRegion vttRegion) {
        float f = vttRegion.width;
        float f2 = this.videoDisplayWidth;
        float f3 = (f * f2) / 100.0f;
        float f4 = (f3 / 2.0f) - ((vttRegion.regionAnchorX * f3) / 100.0f);
        if (f3 > 0.0f) {
            vttLocationAttribute.posX = ((vttRegion.viewportAnchorX * f2) / 100.0f) + f4;
            vttLocationAttribute.mAlignment = VttLocationAttribute.ALIGN_TO_CENTER;
        }
        float f5 = vttRegion.lines * 0.0533f;
        float f6 = this.videoDisplayHeight;
        float f7 = f5 * f6;
        float f8 = (vttRegion.regionAnchorY * f7) / 100.0f;
        if (f7 > 0.0f) {
            vttLocationAttribute.posY = ((vttRegion.viewportAnchorY * f6) / 100.0f) - f8;
        }
        String str = TAG;
        Logger.d(str, "regionAnchorX: " + vttRegion.regionAnchorX + " regionAnchorY: " + vttRegion.regionAnchorY + " viewportAnchorX: " + vttRegion.viewportAnchorX + " viewportAnchorY: " + vttRegion.viewportAnchorY);
        StringBuilder sb = new StringBuilder("posX: ");
        sb.append(vttLocationAttribute.posX);
        sb.append(" posY: ");
        sb.append(vttLocationAttribute.posY);
        Logger.d(str, sb.toString());
    }

    private void applyStyleToAttribute(VttContentAttribute vttContentAttribute, VttCssStyle vttCssStyle) {
        float f;
        double d;
        if (vttCssStyle == null) {
            return;
        }
        int i2 = vttCssStyle.styleFlags;
        if (i2 == 0) {
            Logger.d(TAG, "appleStyleToAttributes return due to style not set any value");
            return;
        }
        if (isContentAttributesShouldApply(vttContentAttribute.styleFlags, i2, 1)) {
            vttContentAttribute.fontName = vttCssStyle.fontName;
            vttContentAttribute.styleFlags |= 1;
        }
        if (isContentAttributesShouldApply(vttContentAttribute.styleFlags, vttCssStyle.styleFlags, 2)) {
            int i3 = vttCssStyle.fontSizePx;
            if (i3 != 0) {
                d = i3;
            } else {
                float f2 = vttCssStyle.fontSizeEm;
                if (f2 != 0.0f) {
                    f = f2 * 0.0533f * this.videoDisplayHeight;
                } else {
                    float f3 = vttCssStyle.fontSizePercent;
                    if (f3 != 0.0f) {
                        f = ((f3 * 0.0533f) * this.videoDisplayHeight) / 100.0f;
                    }
                    vttContentAttribute.styleFlags |= 2;
                }
                d = f;
            }
            vttContentAttribute.fontSizePx = d;
            vttContentAttribute.styleFlags |= 2;
        }
        if (isContentAttributesShouldApply(vttContentAttribute.styleFlags, vttCssStyle.styleFlags, 4)) {
            vttContentAttribute.mPrimaryColour = vttCssStyle.fontColor;
            vttContentAttribute.styleFlags |= 4;
        }
        if (isContentAttributesShouldApply(vttContentAttribute.styleFlags, vttCssStyle.styleFlags, 16)) {
            vttContentAttribute.mItalic = vttCssStyle.mItalic;
            vttContentAttribute.styleFlags |= 16;
        }
        if (isContentAttributesShouldApply(vttContentAttribute.styleFlags, vttCssStyle.styleFlags, 32)) {
            vttContentAttribute.mBold = vttCssStyle.mBold;
            vttContentAttribute.styleFlags |= 32;
        }
        if (isContentAttributesShouldApply(vttContentAttribute.styleFlags, vttCssStyle.styleFlags, 64)) {
            vttContentAttribute.mOutlineColour = vttCssStyle.outlineColor;
            vttContentAttribute.styleFlags |= 64;
        }
        if (isContentAttributesShouldApply(vttContentAttribute.styleFlags, vttCssStyle.styleFlags, 256)) {
            vttContentAttribute.mOutlineWidthPx = vttCssStyle.outlineWidth;
            vttContentAttribute.styleFlags |= 256;
        }
        if (isContentAttributesShouldApply(vttContentAttribute.styleFlags, vttCssStyle.styleFlags, 512)) {
            vttContentAttribute.mShadowColor = vttCssStyle.shadowColor;
            vttContentAttribute.styleFlags |= 512;
        }
        if (isContentAttributesShouldApply(vttContentAttribute.styleFlags, vttCssStyle.styleFlags, VttCssStyle.STYLE_HAS_SHADOW_WIDTH)) {
            vttContentAttribute.mShadowWidthPx = vttCssStyle.shadowWidth;
            vttContentAttribute.mShadows = vttCssStyle.getShadows();
            vttContentAttribute.styleFlags |= VttCssStyle.STYLE_HAS_SHADOW_WIDTH;
        }
        if (isContentAttributesShouldApply(vttContentAttribute.styleFlags, vttCssStyle.styleFlags, 4096)) {
            vttContentAttribute.mBackColour = vttCssStyle.backgroundColor;
            vttContentAttribute.styleFlags |= 4096;
        }
    }

    private SpannableStringBuilder getFinalStr(LinkedList<VttContentAttribute> linkedList, int i2, AtomicBoolean atomicBoolean) {
        List<VttCssStyle.VttShadow> list;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        mergeListToOneIfSameStyle(linkedList);
        int length = 0;
        int length2 = 0;
        for (VttContentAttribute vttContentAttribute : linkedList) {
            String str = TAG;
            Logger.d(str, "getFinalStr, contentAttribute: " + vttContentAttribute.toString());
            if (!vttContentAttribute.text.isEmpty()) {
                boolean z = true;
                if (!atomicBoolean.get() && isContainsUpperGlyphCharacters(vttContentAttribute.text)) {
                    atomicBoolean.set(true);
                }
                if (vttContentAttribute.mOutlineWidthPx <= 0 && vttContentAttribute.mShadowWidthPx <= 0 && (((list = vttContentAttribute.mShadows) == null || list.isEmpty()) && vttContentAttribute.mBackColour == 0)) {
                    z = false;
                }
                if (z) {
                    vttContentAttribute.text = splitTextIntoLines(vttContentAttribute.text, i2, createTextPaint(vttContentAttribute));
                    Logger.d(str, "getFinalText after split: " + vttContentAttribute.text);
                }
                length2 += vttContentAttribute.text.length();
                spannableStringBuilder.append((CharSequence) vttContentAttribute.text);
                if (z) {
                    spannableStringBuilder.setSpan(createBorderSpan(createBorderStyle(vttContentAttribute, atomicBoolean.get())), length, length2, 33);
                }
                applyTextSpans(spannableStringBuilder, vttContentAttribute, length, length2);
                length += vttContentAttribute.text.length();
            }
        }
        return spannableStringBuilder;
    }

    private float getFonSizePxFromCueSetting(VttCueSetting vttCueSetting) {
        if (vttCueSetting.hasSettings && vttCueSetting.size.getValue() > 0.0f) {
            if (vttCueSetting.size.getType() == VttCueSetting.WebVttValueType.PERCENTAGE) {
                return (vttCueSetting.size.getValue() * this.videoDisplayHeight) / 100.0f;
            }
            if (vttCueSetting.size.getType() == VttCueSetting.WebVttValueType.LINE_NUMBER) {
                return vttCueSetting.size.getValue() * this.videoDisplayHeight * 0.0533f;
            }
            if (vttCueSetting.size.getType() == VttCueSetting.WebVttValueType.PX) {
                return vttCueSetting.size.getValue();
            }
        }
        return 0.0f;
    }

    private RelativeLayout.LayoutParams getLayoutParams(VttLocationAttribute vttLocationAttribute, float f, float f2) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        double d = vttLocationAttribute.posX;
        if (d > 0.0d || vttLocationAttribute.posY > 0.0d) {
            int i2 = vttLocationAttribute.mAlignment;
            if (d > 0.0d) {
                layoutParams.leftMargin = (i2 == VttLocationAttribute.ALIGN_START || i2 == VttLocationAttribute.ALIGN_CENTER || i2 == VttLocationAttribute.ALIGN_END || i2 != VttLocationAttribute.ALIGN_TO_CENTER) ? (int) d : (int) (d - ((double) (f / 2.0f)));
            }
            double d2 = vttLocationAttribute.posY;
            if (d2 > 0.0d) {
                layoutParams.topMargin = (int) d2;
            }
        }
        layoutParams.addRule(d <= 0.0d ? 14 : 9);
        if (vttLocationAttribute.posY <= 0.0d) {
            layoutParams.bottomMargin = (int) (this.videoDisplayHeight * 0.0533f);
            layoutParams.addRule(12);
        }
        float f3 = layoutParams.leftMargin + f;
        int i3 = this.videoDisplayWidth;
        if (f3 >= i3) {
            int i4 = i3 - ((int) f);
            if (i4 < 0) {
                i4 = 0;
            }
            layoutParams.leftMargin = i4;
        }
        if (layoutParams.leftMargin <= 0) {
            layoutParams.leftMargin = 0;
        }
        int i5 = layoutParams.topMargin;
        if (i5 <= 0 || i5 >= this.videoDisplayHeight) {
            layoutParams.bottomMargin = (int) (this.videoDisplayHeight * 0.0533f);
            layoutParams.addRule(12);
        }
        Logger.d(TAG, "layoutParams margin: L Top R Bottom ".concat(layoutParams.leftMargin + ":" + layoutParams.topMargin + ":" + layoutParams.rightMargin + ":" + layoutParams.bottomMargin));
        return layoutParams;
    }

    private float getPxFromAutoValue(VttCueSetting.WebVttAutoValue webVttAutoValue, int i2) {
        if (webVttAutoValue.getValue() <= 0.0f) {
            return 0.0f;
        }
        if (webVttAutoValue.getType() == VttCueSetting.WebVttValueType.PERCENTAGE) {
            return (webVttAutoValue.getValue() * i2) / 100.0f;
        }
        if (webVttAutoValue.getType() == VttCueSetting.WebVttValueType.PX) {
            return webVttAutoValue.getValue();
        }
        if (webVttAutoValue.getType() == VttCueSetting.WebVttValueType.LINE_NUMBER) {
            return webVttAutoValue.getValue() * 0.0533f * this.videoDisplayHeight;
        }
        return 0.0f;
    }

    private float getPxFromLinePosition(VttCueSetting.WebVttAutoValue webVttAutoValue, VttCueSetting.WebVttAlign webVttAlign, int i2) {
        float pxFromAutoValue;
        float f;
        if (webVttAutoValue.getValue() <= 0.0f) {
            return 0.0f;
        }
        if (webVttAlign == VttCueSetting.WebVttAlign.START || webVttAlign == VttCueSetting.WebVttAlign.LEFT) {
            return getPxFromAutoValue(webVttAutoValue, i2);
        }
        if (webVttAlign == VttCueSetting.WebVttAlign.CENTER) {
            pxFromAutoValue = getPxFromAutoValue(webVttAutoValue, i2);
            f = i2 / 2.0f;
        } else {
            if (webVttAlign != VttCueSetting.WebVttAlign.RIGHT && webVttAlign != VttCueSetting.WebVttAlign.END) {
                return getPxFromAutoValue(webVttAutoValue, i2);
            }
            pxFromAutoValue = getPxFromAutoValue(webVttAutoValue, i2);
            f = i2;
        }
        return pxFromAutoValue - f;
    }

    private static boolean isCJKExtendedCodePoint(int i2) {
        if (i2 >= 131072 && i2 <= 173791) {
            return true;
        }
        if (i2 >= 173824 && i2 <= 177983) {
            return true;
        }
        if (i2 >= 177984 && i2 <= 178207) {
            return true;
        }
        if (i2 < 178208 || i2 > 183983) {
            return i2 >= 183984 && i2 <= 191471;
        }
        return true;
    }

    private static boolean isContainsUpperGlyphCharacters(String str) {
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt >= 3584 && cCharAt <= 3711) {
                return true;
            }
        }
        return false;
    }

    private boolean isContentAttributesShouldApply(int i2, int i3, int i4) {
        return (i2 & i4) == 0 && (i3 & i4) != 0;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0033  */
    private static boolean isOnlyCJKAndPunctuation(String str) {
        int i2;
        int i3 = 0;
        while (i3 < str.length()) {
            char cCharAt = str.charAt(i3);
            if (Character.isHighSurrogate(cCharAt) && (i2 = i3 + 1) < str.length()) {
                char cCharAt2 = str.charAt(i2);
                if (!Character.isLowSurrogate(cCharAt2)) {
                    return cCharAt >= 12352 ? false : false;
                }
                if (!isCJKExtendedCodePoint(Character.toCodePoint(cCharAt, cCharAt2))) {
                    return false;
                }
                i3 = i2;
            } else if ((cCharAt >= 12352 || cCharAt > 12447) && ((cCharAt < 12448 || cCharAt > 12543) && ((cCharAt < 12784 || cCharAt > 12799) && ((cCharAt < 19968 || cCharAt > 40959) && ((cCharAt < 13312 || cCharAt > 19903) && ((cCharAt < 65280 || cCharAt > 65519) && ((cCharAt < 12592 || cCharAt > 12687) && ((cCharAt < 44032 || cCharAt > 55215) && ((cCharAt < 12288 || cCharAt > 12351) && ((cCharAt < 12800 || cCharAt > 13055) && ((cCharAt < 13056 || cCharAt > 13311) && ((cCharAt < 9728 || cCharAt > 9983) && ((cCharAt < 9984 || cCharAt > 10175) && ((cCharAt < 8960 || cCharAt > 9215) && ((cCharAt < 8192 || cCharAt > 8303) && ((cCharAt < 8448 || cCharAt > 8527) && ((cCharAt < 8592 || cCharAt > 8703) && "!@#$%^&*()_+-=[]{}|;':\\\",./<>?`~".indexOf(cCharAt) == -1 && !Character.isWhitespace(cCharAt) && Character.getType(cCharAt) != 24 && Character.getType(cCharAt) != 21 && Character.getType(cCharAt) != 22 && Character.getType(cCharAt) != 28))))))))))))))))) {
            }
            i3++;
        }
        return true;
    }

    private void solveAttributes(LinkedList<VttContentAttribute> linkedList, VttLocationAttribute vttLocationAttribute, WebVttDialogue webVttDialogue, WebVttHeader webVttHeader) {
        for (int i2 = 0; i2 < webVttDialogue.mSplitInfos.size(); i2++) {
            WebVttDialogue.SplitInfo splitInfo = webVttDialogue.mSplitInfos.get(i2);
            if (!TextUtils.isEmpty(splitInfo.content)) {
                VttContentAttribute vttContentAttribute = new VttContentAttribute();
                vttContentAttribute.text = splitInfo.content;
                for (int i3 = 0; i3 < splitInfo.styleIds.size(); i3++) {
                    vttContentAttribute.styleIds.add(splitInfo.styleIds.get(i3));
                }
                if (!webVttDialogue.mIdentifier.isEmpty()) {
                    vttContentAttribute.styleIds.clear();
                    vttContentAttribute.styleIds.add(webVttDialogue.mIdentifier);
                }
                solveContentAttribute(vttContentAttribute, webVttHeader);
                applyPseudoClassToAttribute(vttContentAttribute, splitInfo.pseudoClass);
                tryApplyDefaultContentAttribute(vttContentAttribute);
                linkedList.add(vttContentAttribute);
            }
        }
        solveLocationAttribute(vttLocationAttribute, webVttDialogue, webVttHeader);
        Logger.d(TAG, "locationAttribute: " + vttLocationAttribute.toString());
    }

    private void solveContentAttribute(VttContentAttribute vttContentAttribute, WebVttHeader webVttHeader) {
        if (webVttHeader == null) {
            Logger.d(TAG, "get a null header when solveContentAttribute");
            return;
        }
        Logger.d(TAG, "header: " + webVttHeader.toString());
        ArrayList<String> arrayList = vttContentAttribute.styleIds;
        int size = arrayList.size();
        boolean z = false;
        int i2 = 0;
        while (i2 < size) {
            String str = arrayList.get(i2);
            i2++;
            VttCssStyle style = webVttHeader.getStyle(str);
            if (style != null) {
                applyStyleToAttribute(vttContentAttribute, style);
                z = true;
            }
        }
        if (z) {
            return;
        }
        applyStyleToAttribute(vttContentAttribute, webVttHeader.mDefaultStyle);
    }

    private void solveLocationAttribute(VttLocationAttribute vttLocationAttribute, WebVttDialogue webVttDialogue, WebVttHeader webVttHeader) {
        VttCueSetting vttCueSetting = webVttDialogue.mCueSettings;
        if (vttCueSetting.hasSettings) {
            if (vttCueSetting.region.isEmpty() || webVttHeader.getRegion(webVttDialogue.mCueSettings.region) == null) {
                applyCueSettingToAttribute(vttLocationAttribute, webVttDialogue.mCueSettings);
            } else {
                applyRegionToAttribute(vttLocationAttribute, webVttHeader.getRegion(webVttDialogue.mCueSettings.region));
            }
        }
    }

    private void tryApplyDefaultContentAttribute(VttContentAttribute vttContentAttribute) {
        int i2 = vttContentAttribute.styleFlags;
        if ((i2 & 1) == 0) {
            vttContentAttribute.fontName = VttCssStyle.DEFAULT_FONT_NAME;
            vttContentAttribute.styleFlags = i2 | 1;
        }
        int i3 = vttContentAttribute.styleFlags;
        if ((i3 & 2) == 0) {
            vttContentAttribute.fontSizePx = this.videoDisplayHeight * 0.0533f;
            vttContentAttribute.styleFlags = i3 | 2;
        }
        int i4 = vttContentAttribute.styleFlags;
        if ((i4 & 4) == 0) {
            vttContentAttribute.mPrimaryColour = -1;
            vttContentAttribute.styleFlags = i4 | 4;
        }
    }

    public void applyLayoutParams(VttTextView vttTextView, RelativeLayout.LayoutParams layoutParams) {
        vttTextView.setLayoutParams(layoutParams);
    }

    public void applyLineSpacing(VttTextView vttTextView, boolean z) {
        if (!z) {
            vttTextView.setLineSpacing(0.0f, 1.0f);
        } else {
            Logger.d(TAG, "text hasUpperGlyph");
            vttTextView.setLineSpacing(getUpperGlyphLineSpacingPixels(), getUpperGlyphLineSpacingMultiplier());
        }
    }

    public void applyTextAlignment(VttTextView vttTextView) {
        vttTextView.setGravity(17);
    }

    public void applyTextContent(VttTextView vttTextView, SpannableStringBuilder spannableStringBuilder, int i2) {
        vttTextView.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
        vttTextView.setMaxWidth(i2);
        Logger.d(TAG, "maxWidth: " + vttTextView.getMaxWidth());
        applyTextWrapping(vttTextView);
        applyTextAlignment(vttTextView);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x003c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0043  */
    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    public void applyTextSpans(SpannableStringBuilder spannableStringBuilder, VttContentAttribute vttContentAttribute, int i2, int i3) {
        int i4;
        spannableStringBuilder.setSpan(new TypefaceSpan(vttContentAttribute.fontName), i2, i3, 33);
        spannableStringBuilder.setSpan(new AbsoluteSizeSpan((int) vttContentAttribute.fontSizePx), i2, i3, 33);
        spannableStringBuilder.setSpan(new ForegroundColorSpan(vttContentAttribute.mPrimaryColour), i2, i3, 33);
        boolean z = vttContentAttribute.mBold;
        if (z && vttContentAttribute.mItalic) {
            i4 = 3;
        } else {
            if (!z) {
                if (vttContentAttribute.mItalic) {
                    i4 = 2;
                }
                if (vttContentAttribute.mUnderline) {
                    lhc.b(spannableStringBuilder, i2, i3, 33);
                }
                if (vttContentAttribute.mStrikeOut) {
                    spannableStringBuilder.setSpan(new StrikethroughSpan(), i2, i3, 33);
                }
            }
            i4 = 1;
        }
        k5c.o(i4, spannableStringBuilder, i2, i3, 33);
        if (vttContentAttribute.mUnderline) {
            lhc.b(spannableStringBuilder, i2, i3, 33);
        }
        if (vttContentAttribute.mStrikeOut) {
            spannableStringBuilder.setSpan(new StrikethroughSpan(), i2, i3, 33);
        }
    }

    public void applyTextWrapping(VttTextView vttTextView) {
        vttTextView.setEllipsize(null);
        vttTextView.setSingleLine(false);
    }

    public int calculateMaxTextWidth() {
        return (int) (this.videoDisplayWidth * DEFAULT_MAX_SHOWING_WIDTH_FACTOR);
    }

    public BorderedSpan createBorderSpan(BorderedSpan.BorderStyle borderStyle) {
        return new BorderedSpan(borderStyle);
    }

    public BorderedSpan.BorderStyle createBorderStyle(VttContentAttribute vttContentAttribute, boolean z) {
        BorderedSpan.BorderStyle borderStyle = new BorderedSpan.BorderStyle();
        borderStyle.fontName = vttContentAttribute.fontName;
        borderStyle.fontSize = vttContentAttribute.fontSizePx;
        borderStyle.mPrimaryColour = vttContentAttribute.mPrimaryColour;
        borderStyle.mBackColor = vttContentAttribute.mBackColour;
        borderStyle.mSecondaryColour = vttContentAttribute.mSecondaryColour;
        borderStyle.mBold = vttContentAttribute.mBold;
        borderStyle.mItalic = vttContentAttribute.mItalic;
        borderStyle.mUnderline = vttContentAttribute.mUnderline;
        borderStyle.mStrikeOut = vttContentAttribute.mStrikeOut;
        borderStyle.mOutlineColour = vttContentAttribute.mOutlineColour;
        borderStyle.mOutlineWidth = vttContentAttribute.mOutlineWidthPx;
        borderStyle.isUpperGlyph = z;
        int i2 = vttContentAttribute.mShadowWidthPx;
        if (i2 > 0) {
            borderStyle.mShadowWidth = i2;
            borderStyle.mShadowColor = vttContentAttribute.mShadowColor;
        }
        borderStyle.mShadows = vttContentAttribute.mShadows;
        return borderStyle;
    }

    public RelativeLayout.LayoutParams createLayoutParams(VttLocationAttribute vttLocationAttribute, float f, float f2) {
        return getLayoutParams(vttLocationAttribute, f, f2);
    }

    public SpannableStringBuilder createStyledText(LinkedList<VttContentAttribute> linkedList, int i2, AtomicBoolean atomicBoolean) {
        return getFinalStr(linkedList, i2, atomicBoolean);
    }

    public Paint createTextPaint(VttContentAttribute vttContentAttribute) {
        Paint paint = new Paint();
        paint.setTextSize((float) vttContentAttribute.fontSizePx);
        return paint;
    }

    public void dismiss(VttTextView vttTextView) {
        if (vttTextView != null) {
            this.mTextViewPool.recycle(vttTextView);
        }
    }

    public float getUpperGlyphLineSpacingMultiplier() {
        return 1.25f;
    }

    public float getUpperGlyphLineSpacingPixels() {
        return 0.0f;
    }

    public WebVttHeader getVttHeader() {
        return this.mVttHeader;
    }

    public void measureTextView(VttTextView vttTextView, int i2) {
        vttTextView.measure(View.MeasureSpec.makeMeasureSpec(i2, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        float measuredWidth = vttTextView.getMeasuredWidth();
        float measuredHeight = vttTextView.getMeasuredHeight();
        Logger.d(TAG, "Initial measure - w: " + measuredWidth + ", h: " + measuredHeight);
        onTextViewMeasured(vttTextView, measuredWidth, measuredHeight);
    }

    public void mergeListToOneIfSameStyle(LinkedList<VttContentAttribute> linkedList) {
        String str;
        if (linkedList == null || linkedList.isEmpty() || linkedList.size() < 2) {
            return;
        }
        VttContentAttribute vttContentAttribute = null;
        for (VttContentAttribute vttContentAttribute2 : linkedList) {
            if (vttContentAttribute2 == null) {
                return;
            }
            String str2 = vttContentAttribute2.text;
            if (str2 != null && !str2.isEmpty() && !"\n".equals(str2)) {
                if (vttContentAttribute == null) {
                    vttContentAttribute = vttContentAttribute2;
                } else if (!vttContentAttribute.isSameStyle(vttContentAttribute2)) {
                    return;
                }
            }
        }
        if (vttContentAttribute == null) {
            return;
        }
        VttContentAttribute vttContentAttributeM338clone = vttContentAttribute.m338clone();
        StringBuilder sb = new StringBuilder();
        for (VttContentAttribute vttContentAttribute3 : linkedList) {
            if (vttContentAttribute3 != null && (str = vttContentAttribute3.text) != null) {
                sb.append(str);
            }
        }
        vttContentAttributeM338clone.text = sb.toString();
        linkedList.clear();
        linkedList.add(vttContentAttributeM338clone);
    }

    public void renderSubtitleContent(VttTextView vttTextView, LinkedList<VttContentAttribute> linkedList, VttLocationAttribute vttLocationAttribute) {
        int iCalculateMaxTextWidth = calculateMaxTextWidth();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        applyTextContent(vttTextView, customizeStyledTextSlot(linkedList, createStyledText(linkedList, iCalculateMaxTextWidth, atomicBoolean), iCalculateMaxTextWidth, atomicBoolean), iCalculateMaxTextWidth);
        applyLineSpacing(vttTextView, atomicBoolean.get());
        measureTextView(vttTextView, iCalculateMaxTextWidth);
        setupSubtitleLayout(vttTextView, vttLocationAttribute);
        customizeTextViewLayoutSlot(vttTextView, (RelativeLayout.LayoutParams) vttTextView.getLayoutParams(), vttLocationAttribute, linkedList);
    }

    public void setFontTypeMap(Map<String, Typeface> map) {
        this.mFontTypeface = map;
    }

    public void setVideoDisplaySize(int i2, int i3) {
        this.videoDisplayWidth = i2;
        this.videoDisplayHeight = i3;
    }

    public VttTextView setVttDialogue(String str) {
        VttTextView vttTextViewObtain = this.mTextViewPool.obtain();
        vttTextViewObtain.setContent(str);
        WebVttDialogue webVttDialogue = WebVttUtils.parseWebVttDialogue(this.mVttHeader, str);
        String str2 = TAG;
        Logger.d(str2, "vttDialogue:" + webVttDialogue.toString());
        if (shouldSkipRendering(webVttDialogue)) {
            return vttTextViewObtain;
        }
        LinkedList<VttContentAttribute> linkedList = new LinkedList<>();
        VttLocationAttribute vttLocationAttribute = new VttLocationAttribute();
        solveAttributes(linkedList, vttLocationAttribute, webVttDialogue, this.mVttHeader);
        Logger.d(str2, "contentAttributes: " + linkedList.toString());
        Logger.d(str2, "locationAttribute: " + vttLocationAttribute.toString());
        renderSubtitleContent(vttTextViewObtain, linkedList, vttLocationAttribute);
        return vttTextViewObtain;
    }

    public void setVttHeader(String str) {
        this.mVttHeader = WebVttUtils.parseWebVttHeader(str);
    }

    public void setupSubtitleLayout(VttTextView vttTextView, VttLocationAttribute vttLocationAttribute) {
        applyLayoutParams(vttTextView, createLayoutParams(vttLocationAttribute, vttTextView.getMeasuredWidth(), vttTextView.getMeasuredHeight()));
    }

    public boolean shouldSkipRendering(WebVttDialogue webVttDialogue) {
        if (!webVttDialogue.mContent.contains("{\\p0}")) {
            return false;
        }
        Logger.e(TAG, "DrawingCommands not support");
        return true;
    }

    public String splitTextIntoLines(String str, int i2, Paint paint) {
        if (str == null || str.isEmpty() || str.equals("\n")) {
            return str;
        }
        String[] strArrSplit = str.replace("\r\n", "\n").replace('\r', '\n').split("\n", -1);
        StringBuilder sb = new StringBuilder();
        int i3 = 0;
        while (i3 < strArrSplit.length) {
            String str2 = strArrSplit[i3];
            if (!str2.isEmpty()) {
                int length = str2.length();
                int i4 = 0;
                while (i4 < length) {
                    Paint paint2 = paint;
                    int iBreakText = paint2.breakText(str2, i4, length, true, i2, null);
                    if (iBreakText <= 0) {
                        iBreakText = 1;
                    }
                    int i5 = iBreakText + i4;
                    if (!isOnlyCJKAndPunctuation(str2) && i5 < length && !Character.isWhitespace(str2.charAt(i5))) {
                        int i6 = i5;
                        while (i6 > i4 && !Character.isWhitespace(str2.charAt(i6 - 1))) {
                            i6--;
                        }
                        if (i6 > i4) {
                            i5 = i6;
                        }
                    }
                    String strSubstring = str2.substring(i4, i5);
                    int length2 = strSubstring.length();
                    while (length2 > 0 && Character.isWhitespace(strSubstring.charAt(length2 - 1))) {
                        length2--;
                    }
                    sb.append(strSubstring.substring(0, length2));
                    if (i5 < length) {
                        sb.append('\n');
                    }
                    i4 = i5;
                    paint = paint2;
                }
            }
            Paint paint3 = paint;
            if (i3 < strArrSplit.length - 1) {
                sb.append('\n');
            }
            i3++;
            paint = paint3;
        }
        return sb.toString();
    }

    public void destroy() {
    }

    public void onTextViewMeasured(VttTextView vttTextView, float f, float f2) {
    }

    public SpannableStringBuilder customizeStyledTextSlot(LinkedList<VttContentAttribute> linkedList, SpannableStringBuilder spannableStringBuilder, int i2, AtomicBoolean atomicBoolean) {
        return spannableStringBuilder;
    }

    public void customizeTextViewLayoutSlot(VttTextView vttTextView, RelativeLayout.LayoutParams layoutParams, VttLocationAttribute vttLocationAttribute, LinkedList<VttContentAttribute> linkedList) {
    }
}
