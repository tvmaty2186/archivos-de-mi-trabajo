package com.cicada.player.utils.ass;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.style.ReplacementSpan;
import com.cicada.player.utils.Logger;
import com.cicada.player.utils.webVtt.VttCssStyle;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class BorderedSpan extends ReplacementSpan {
    private static final String TAG = "WebVttResolver";
    final Paint mBorderPaint = createBorderPaint();
    private BorderStyle mBorderStyle;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class BorderStyle {
        public String fontName;
        public double fontSize;
        public int mBackColor;
        public boolean mBold;
        public boolean mItalic;
        public int mOutlineColour;
        public double mOutlineWidth;
        public int mPrimaryColour;
        public int mSecondaryColour;
        public int mShadowColor;
        public double mShadowWidth;
        public List<VttCssStyle.VttShadow> mShadows;
        public boolean mStrikeOut;
        public boolean mUnderline;
        public boolean isUpperGlyph = false;
        public float cornerRadius = 0.0f;
        public int paddingHorizontal = 0;
        public int paddingVertical = 0;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class DrawContext {
        public int bottom;
        public Canvas canvas;
        public int end;
        public float italicOffset;
        public Paint paint;
        public int start;
        public CharSequence text;
        public RectF textBounds;
        public float textWidth;
        public int top;
        public float x;
        public int y;
    }

    public BorderedSpan(BorderStyle borderStyle) {
        this.mBorderStyle = borderStyle;
        onInitialized(borderStyle);
    }

    public void applyOutlineStyle(Paint paint) {
        applyTextStyle(paint);
        paint.setStrokeWidth((float) this.mBorderStyle.mOutlineWidth);
        paint.setColor(this.mBorderStyle.mOutlineColour);
        paint.setStyle(Paint.Style.STROKE);
    }

    public void applyTextStyle(Paint paint) {
        paint.setTypeface(createTypeface());
        paint.setTextSize((float) this.mBorderStyle.fontSize);
        paint.setColor(this.mBorderStyle.mPrimaryColour);
        paint.setUnderlineText(this.mBorderStyle.mUnderline);
        paint.setStrikeThruText(this.mBorderStyle.mStrikeOut);
        paint.setFakeBoldText(this.mBorderStyle.mBold);
        paint.setTextSkewX(this.mBorderStyle.mItalic ? getItalicSkewX() : 0.0f);
        paint.setAntiAlias(true);
    }

    public float calculateFinalWidth(float f, float f2) {
        return f + f2 + (this.mBorderStyle.paddingHorizontal * 2);
    }

    public void calculateFontMetrics(Paint paint, Paint.FontMetricsInt fontMetricsInt) {
        if (this.mBorderStyle.isUpperGlyph) {
            calculateUpperGlyphFontMetrics(paint, fontMetricsInt);
        } else {
            calculateNormalFontMetrics(paint, fontMetricsInt);
        }
    }

    public float calculateItalicOffset(float f) {
        if (this.mBorderStyle.mItalic) {
            return getItalicOffsetFactor() * f;
        }
        return 0.0f;
    }

    public void calculateNormalFontMetrics(Paint paint, Paint.FontMetricsInt fontMetricsInt) {
        fontMetricsInt.ascent = (int) paint.ascent();
        fontMetricsInt.descent = (int) paint.descent();
        fontMetricsInt.top = (int) paint.ascent();
        fontMetricsInt.bottom = (int) paint.descent();
    }

    public RectF calculateTextBounds(DrawContext drawContext) {
        RectF rectF = new RectF();
        BorderStyle borderStyle = this.mBorderStyle;
        if (!borderStyle.isUpperGlyph) {
            rectF.left = drawContext.x - borderStyle.paddingHorizontal;
            float fAscent = drawContext.paint.ascent() + drawContext.y;
            BorderStyle borderStyle2 = this.mBorderStyle;
            rectF.top = fAscent - borderStyle2.paddingVertical;
            rectF.right = drawContext.x + drawContext.textWidth + drawContext.italicOffset + borderStyle2.paddingHorizontal;
            rectF.bottom = drawContext.paint.descent() + drawContext.y + this.mBorderStyle.paddingVertical;
            return rectF;
        }
        Paint.FontMetrics fontMetrics = drawContext.paint.getFontMetrics();
        float upperGlyphExtraPadding = getUpperGlyphExtraPadding(drawContext.paint);
        float f = drawContext.x;
        BorderStyle borderStyle3 = this.mBorderStyle;
        float f2 = borderStyle3.paddingHorizontal;
        rectF.left = f - f2;
        float f3 = drawContext.y;
        float f4 = (fontMetrics.top + f3) - upperGlyphExtraPadding;
        float f5 = borderStyle3.paddingVertical;
        rectF.top = f4 - f5;
        rectF.right = f + drawContext.textWidth + drawContext.italicOffset + f2;
        rectF.bottom = f3 + fontMetrics.bottom + upperGlyphExtraPadding + f5;
        return rectF;
    }

    public void calculateUpperGlyphFontMetrics(Paint paint, Paint.FontMetricsInt fontMetricsInt) {
        int textSize = (int) (paint.getTextSize() * 0.25f);
        fontMetricsInt.ascent = (int) paint.ascent();
        fontMetricsInt.descent = (int) paint.descent();
        fontMetricsInt.top = ((int) paint.getFontMetrics().top) - textSize;
        fontMetricsInt.bottom = ((int) paint.getFontMetrics().bottom) + textSize;
    }

    public Paint createBackgroundPaint() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.mBorderStyle.mBackColor);
        paint.setAntiAlias(true);
        return paint;
    }

    public Paint createBorderPaint() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        return paint;
    }

    public DrawContext createDrawContext(Canvas canvas, CharSequence charSequence, int i2, int i3, float f, int i4, int i5, int i6, Paint paint) {
        DrawContext drawContext = new DrawContext();
        drawContext.canvas = canvas;
        drawContext.text = charSequence;
        drawContext.start = i2;
        drawContext.end = i3;
        drawContext.x = f;
        drawContext.top = i4;
        drawContext.y = i5;
        drawContext.bottom = i6;
        drawContext.paint = paint;
        float fMeasureTextWidth = measureTextWidth(paint, charSequence, i2, i3);
        drawContext.textWidth = fMeasureTextWidth;
        drawContext.italicOffset = calculateItalicOffset(fMeasureTextWidth);
        drawContext.textBounds = calculateTextBounds(drawContext);
        return drawContext;
    }

    public Paint createShadowPaint() {
        Paint paint = new Paint();
        applyTextStyle(paint);
        paint.setShadowLayer((float) this.mBorderStyle.mShadowWidth, getShadowOffsetX(), getShadowOffsetY(), this.mBorderStyle.mShadowColor);
        return paint;
    }

    public Typeface createTypeface() {
        return Typeface.create(this.mBorderStyle.fontName, 0);
    }

    @Override // android.text.style.ReplacementSpan
    public void draw(Canvas canvas, CharSequence charSequence, int i2, int i3, float f, int i4, int i5, int i6, Paint paint) {
        performDraw(createDrawContext(canvas, charSequence, i2, i3, f, i4, i5, i6, paint));
    }

    public void drawBackground(DrawContext drawContext) {
        if (this.mBorderStyle.mBackColor != 0) {
            drawBackgroundInternal(drawContext, createBackgroundPaint());
        }
    }

    public void drawBackgroundInternal(DrawContext drawContext, Paint paint) {
        drawContext.canvas.drawRect(drawContext.textBounds, paint);
    }

    public void drawOutline(DrawContext drawContext) {
        if (this.mBorderStyle.mOutlineWidth > 0.0d) {
            applyOutlineStyle(this.mBorderPaint);
            drawContext.canvas.drawText(drawContext.text, drawContext.start, drawContext.end, drawContext.x, drawContext.y, this.mBorderPaint);
        }
    }

    public void drawShadow(DrawContext drawContext) {
        List<VttCssStyle.VttShadow> list = this.mBorderStyle.mShadows;
        if (list == null || list.isEmpty()) {
            if (this.mBorderStyle.mShadowWidth > 0.0d) {
                drawContext.canvas.drawText(drawContext.text, drawContext.start, drawContext.end, drawContext.x, drawContext.y, createShadowPaint());
                return;
            }
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            drawShadowLayer(drawContext, list.get(size));
        }
    }

    public void drawShadowLayer(DrawContext drawContext, VttCssStyle.VttShadow vttShadow) {
        Canvas canvas;
        CharSequence charSequence;
        int i2;
        int i3;
        float f;
        int i4;
        Paint paint = new Paint();
        applyTextStyle(paint);
        int i5 = vttShadow.blurRadius;
        if (i5 > 0) {
            paint.setShadowLayer(i5, vttShadow.offsetX, vttShadow.offsetY, vttShadow.color);
            canvas = drawContext.canvas;
            charSequence = drawContext.text;
            i2 = drawContext.start;
            i3 = drawContext.end;
            f = drawContext.x;
            i4 = drawContext.y;
        } else {
            paint.clearShadowLayer();
            paint.setColor(vttShadow.color);
            canvas = drawContext.canvas;
            charSequence = drawContext.text;
            i2 = drawContext.start;
            i3 = drawContext.end;
            f = vttShadow.offsetX + drawContext.x;
            i4 = drawContext.y + vttShadow.offsetY;
        }
        canvas.drawText(charSequence, i2, i3, f, i4, paint);
    }

    public void drawText(DrawContext drawContext) {
        applyTextStyle(drawContext.paint);
        drawContext.canvas.drawText(drawContext.text, drawContext.start, drawContext.end, drawContext.x, drawContext.y, drawContext.paint);
    }

    public BorderStyle getBorderStyle() {
        return this.mBorderStyle;
    }

    public float getItalicOffsetFactor() {
        return 0.1f;
    }

    public float getItalicSkewX() {
        return -0.25f;
    }

    public float getShadowOffsetX() {
        return 0.0f;
    }

    public float getShadowOffsetY() {
        return 0.0f;
    }

    @Override // android.text.style.ReplacementSpan
    public int getSize(Paint paint, CharSequence charSequence, int i2, int i3, Paint.FontMetricsInt fontMetricsInt) {
        applyTextStyle(paint);
        float fMeasureTextWidth = measureTextWidth(paint, charSequence, i2, i3);
        float fCalculateItalicOffset = calculateItalicOffset(fMeasureTextWidth);
        if (fontMetricsInt != null) {
            calculateFontMetrics(paint, fontMetricsInt);
        }
        float fCalculateFinalWidth = calculateFinalWidth(fMeasureTextWidth, fCalculateItalicOffset);
        Logger.d(TAG, "borderedSpan get width: " + fCalculateFinalWidth);
        return (int) fCalculateFinalWidth;
    }

    public float getUpperGlyphExtraPadding(Paint paint) {
        return paint.getTextSize() * 0.08f;
    }

    public float measureTextWidth(Paint paint, CharSequence charSequence, int i2, int i3) {
        return paint.measureText(charSequence, i2, i3);
    }

    public void performDraw(DrawContext drawContext) {
        drawBackground(drawContext);
        drawShadow(drawContext);
        drawOutline(drawContext);
        drawText(drawContext);
    }

    public void setBorderStyle(BorderStyle borderStyle) {
        this.mBorderStyle = borderStyle;
        onBorderStyleChanged(borderStyle);
    }

    public void onBorderStyleChanged(BorderStyle borderStyle) {
    }

    public void onInitialized(BorderStyle borderStyle) {
    }
}
