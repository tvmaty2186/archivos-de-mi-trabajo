package com.cicada.player.utils.webVtt;

import defpackage.v10;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class VttContentAttribute {
    public String fontName;
    public double fontSizePx;
    public int mBackColour;
    public boolean mBold;
    public int mBorderStyle;
    public boolean mItalic;
    public int mOutlineColour;
    public int mOutlineWidthPx;
    public int mPrimaryColour;
    public int mSecondaryColour;
    public int mShadowColor;
    public int mShadowWidthPx;
    public List<VttCssStyle.VttShadow> mShadows;
    public boolean mStrikeOut;
    public boolean mUnderline;
    public String moniFontName;
    public int styleFlags;
    public ArrayList<String> styleIds = new ArrayList<>();
    public String text;

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public VttContentAttribute m338clone() {
        VttContentAttribute vttContentAttribute = new VttContentAttribute();
        vttContentAttribute.text = this.text;
        ArrayList<String> arrayList = new ArrayList<>();
        vttContentAttribute.styleIds = arrayList;
        arrayList.addAll(this.styleIds);
        vttContentAttribute.styleFlags = this.styleFlags;
        vttContentAttribute.fontName = this.fontName;
        vttContentAttribute.fontSizePx = this.fontSizePx;
        vttContentAttribute.mPrimaryColour = this.mPrimaryColour;
        vttContentAttribute.mSecondaryColour = this.mSecondaryColour;
        vttContentAttribute.mBold = this.mBold;
        vttContentAttribute.mItalic = this.mItalic;
        vttContentAttribute.mUnderline = this.mUnderline;
        vttContentAttribute.mOutlineColour = this.mOutlineColour;
        vttContentAttribute.mOutlineWidthPx = this.mOutlineWidthPx;
        vttContentAttribute.mShadowColor = this.mShadowColor;
        vttContentAttribute.mShadowWidthPx = this.mShadowWidthPx;
        vttContentAttribute.mShadows = this.mShadows;
        vttContentAttribute.mBackColour = this.mBackColour;
        vttContentAttribute.mStrikeOut = this.mStrikeOut;
        vttContentAttribute.mBorderStyle = this.mBorderStyle;
        return vttContentAttribute;
    }

    public boolean isSameStyle(VttContentAttribute vttContentAttribute) {
        return vttContentAttribute != null && this.styleIds.equals(vttContentAttribute.styleIds) && this.fontName.equals(vttContentAttribute.fontName) && this.fontSizePx == vttContentAttribute.fontSizePx && this.mPrimaryColour == vttContentAttribute.mPrimaryColour && this.mSecondaryColour == vttContentAttribute.mSecondaryColour && this.mBold == vttContentAttribute.mBold && this.mItalic == vttContentAttribute.mItalic && this.mUnderline == vttContentAttribute.mUnderline && this.mStrikeOut == vttContentAttribute.mStrikeOut && this.mOutlineColour == vttContentAttribute.mOutlineColour && this.mOutlineWidthPx == vttContentAttribute.mOutlineWidthPx && this.mShadowColor == vttContentAttribute.mShadowColor && this.mShadowWidthPx == vttContentAttribute.mShadowWidthPx && this.mBackColour == vttContentAttribute.mBackColour && this.mBorderStyle == vttContentAttribute.mBorderStyle;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ContentAttribute{text='");
        sb.append(this.text);
        sb.append("', overrideStyle='");
        sb.append(this.styleIds.toString());
        sb.append("', fontName='");
        sb.append(this.fontName);
        sb.append("', fontSizePx=");
        sb.append(this.fontSizePx);
        sb.append(", mPrimaryColour=");
        sb.append(this.mPrimaryColour);
        sb.append(", mSecondaryColour=");
        sb.append(this.mSecondaryColour);
        sb.append(", mBold=");
        sb.append(this.mBold);
        sb.append(", mItalic=");
        sb.append(this.mItalic);
        sb.append(", mUnderline=");
        sb.append(this.mUnderline);
        sb.append(", mStrikeOut=");
        sb.append(this.mStrikeOut);
        sb.append(", mOutlineColour=");
        sb.append(this.mOutlineColour);
        sb.append(", mOutlineWidthPx=");
        sb.append(this.mOutlineWidthPx);
        sb.append(", mBorderStyle=");
        sb.append(this.mBorderStyle);
        sb.append(", mBackColour=");
        sb.append(this.mBackColour);
        sb.append(", mShadowColor=");
        sb.append(this.mShadowColor);
        sb.append(", mShadowWidthPx=");
        return v10.g(sb, this.mShadowWidthPx, '}');
    }
}
