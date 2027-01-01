package io.bidmachine.util;

import android.content.Context;
import android.graphics.Canvas;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.widget.TextView;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.ci2;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B\u001d\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B%\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, d2 = {"Lio/bidmachine/util/AutoSizeTextView;", "Landroid/widget/TextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", TtmlNode.ATTR_TTS_COLOR, "", "setTextColor", "(I)V", "bidmachine-android-sdk_bd_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public class AutoSizeTextView extends TextView {
    public final CopyOnWriteArrayList a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final float e;
    public final float f;

    public AutoSizeTextView(Context context) {
        super(context);
        this.a = new CopyOnWriteArrayList();
        this.b = true;
        this.c = true;
        this.d = true;
        this.e = 2.0f;
        this.f = 0.02f;
        Context context2 = getContext();
        context2.getClass();
        this.e = ci2.e(context2).density;
        getPaint().setColor(getCurrentTextColor());
        getPaint().setAntiAlias(true);
        getPaint().setSubpixelText(true);
    }

    public final StaticLayout a(int i2, CharSequence charSequence, TextPaint textPaint) {
        StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i2).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(getLineSpacingExtra(), getLineSpacingMultiplier()).setIncludePad(false).build();
        staticLayoutBuild.getClass();
        return staticLayoutBuild;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x0125  */
    /* JADX WARN: Code duplicated, block: B:56:0x0131  */
    /* JADX WARN: Code duplicated, block: B:60:0x0151  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r19v0, types: [android.widget.TextView, io.bidmachine.util.AutoSizeTextView] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public final void b(int i2, int i3) {
        float f;
        ?? arrayList;
        int lineCount;
        int i4;
        String string;
        String string2;
        boolean z;
        if (i2 <= 0 || i3 <= 0) {
            return;
        }
        CharSequence text = getText();
        text.getClass();
        TextPaint paint = getPaint();
        paint.setTextScaleX(1.0f);
        TextPaint textPaint = new TextPaint(paint);
        float f2 = i3;
        StaticLayout staticLayoutA = null;
        while (true) {
            f = 0.0f;
            if (f2 <= 0.0f) {
                break;
            }
            textPaint.setTextSize(f2);
            staticLayoutA = a(i2, text, textPaint);
            if (staticLayoutA.getHeight() <= i3) {
                break;
            } else {
                f2 -= this.e;
            }
        }
        if (staticLayoutA == null) {
            return;
        }
        if (this.b) {
            int lineCount2 = staticLayoutA.getLineCount();
            if (lineCount2 == 0) {
                return;
            }
            float height = ((i3 - staticLayoutA.getHeight()) / lineCount2) + f2;
            if (height == 0.0f) {
                return;
            }
            paint.setTextScaleX(f2 / height);
            f2 = height;
        }
        paint.setTextSize(f2);
        CopyOnWriteArrayList copyOnWriteArrayList = this.a;
        copyOnWriteArrayList.clear();
        StaticLayout staticLayoutA2 = a(i2, text, paint);
        if (this.d) {
            CharSequence text2 = staticLayoutA2.getText();
            text2.getClass();
            TextPaint paint2 = staticLayoutA2.getPaint();
            paint2.getClass();
            int lineCount3 = staticLayoutA2.getLineCount();
            boolean z2 = true;
            if (lineCount3 <= 1) {
                arrayList = kotlin.collections.a.b(text2.toString());
            } else {
                List<String> listSplit$default = StringsKt__StringsKt.split$default(text2, new String[]{" "}, false, 0, 6, null);
                if (listSplit$default.size() <= lineCount3) {
                    arrayList = listSplit$default;
                } else {
                    float fMeasureText = paint2.measureText(text2, 0, text2.length()) / lineCount3;
                    float fMeasureText2 = paint2.measureText(" ");
                    ArrayList arrayList2 = new ArrayList();
                    StringBuilder sb = new StringBuilder();
                    for (String str : listSplit$default) {
                        float fMeasureText3 = paint2.measureText(str);
                        if (sb.length() <= 0 || f + fMeasureText2 + fMeasureText3 <= fMeasureText) {
                            z = z2;
                        } else {
                            z = z2;
                            if (arrayList2.size() < lineCount3 - 1) {
                                arrayList2.add(sb.toString());
                                sb = new StringBuilder(str);
                                f = fMeasureText3;
                            }
                            z2 = z;
                        }
                        if (sb.length() > 0) {
                            sb.append(' ');
                            f += fMeasureText2;
                        }
                        sb.append(str);
                        f += fMeasureText3;
                        z2 = z;
                    }
                    if (sb.length() > 0) {
                        arrayList2.add(sb.toString());
                    }
                    arrayList = arrayList2;
                }
            }
            if (arrayList.size() != staticLayoutA2.getLineCount()) {
                arrayList = new ArrayList();
                lineCount = staticLayoutA2.getLineCount();
                for (i4 = 0; i4 < lineCount; i4++) {
                    if (i4 >= 0 || i4 >= staticLayoutA2.getLineCount()) {
                        string = null;
                    } else {
                        CharSequence text3 = staticLayoutA2.getText();
                        text3.getClass();
                        string = text3.subSequence(staticLayoutA2.getLineStart(i4), staticLayoutA2.getLineEnd(i4)).toString();
                    }
                    if (string == null && (string2 = StringsKt.x0(string).toString()) != null) {
                        arrayList.add(string2);
                    }
                }
            }
        } else {
            arrayList = new ArrayList();
            lineCount = staticLayoutA2.getLineCount();
            while (i4 < lineCount) {
                if (i4 >= 0) {
                    string = null;
                } else {
                    string = null;
                }
                if (string == null) {
                }
            }
        }
        for (String str2 : (Iterable) arrayList) {
            TextPaint textPaint2 = new TextPaint(paint);
            if (this.c) {
                float textScaleX = textPaint2.getTextScaleX();
                float f3 = i2;
                float fMeasureText4 = f3 / textPaint2.measureText(str2);
                float f4 = this.f * fMeasureText4;
                textPaint2.setTextScaleX(fMeasureText4);
                while (textPaint2.measureText(str2) > f3) {
                    fMeasureText4 -= f4;
                    textPaint2.setTextScaleX(fMeasureText4);
                }
                textPaint2.setTextScaleX(textScaleX);
                textPaint2.setTextScaleX(fMeasureText4);
            }
            copyOnWriteArrayList.add(a(i2, str2, textPaint2));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.getClass();
        CopyOnWriteArrayList<StaticLayout> copyOnWriteArrayList = this.a;
        if (copyOnWriteArrayList.isEmpty()) {
            super.onDraw(canvas);
            return;
        }
        int iSave = canvas.save();
        try {
            for (StaticLayout staticLayout : copyOnWriteArrayList) {
                staticLayout.getClass();
                int lineCount = staticLayout.getLineCount();
                float f = 0.0f;
                for (int i2 = 0; i2 < lineCount; i2++) {
                    float lineWidth = staticLayout.getLineWidth(i2);
                    if (lineWidth > f) {
                        f = lineWidth;
                    }
                }
                float width = f < ((float) staticLayout.getWidth()) ? (staticLayout.getWidth() - f) / 2.0f : 0.0f;
                canvas.translate(width, 0.0f);
                staticLayout.draw(canvas);
                canvas.translate(-width, staticLayout.getHeight());
            }
        } finally {
            canvas.restoreToCount(iSave);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        if (z) {
            b(((i4 - i2) - getPaddingLeft()) - getPaddingRight(), ((i5 - i3) - getPaddingBottom()) - getPaddingTop());
        }
        super.onLayout(z, i2, i3, i4, i5);
    }

    @Override // android.widget.TextView
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        super.onTextChanged(charSequence, i2, i3, i4);
        b((getWidth() - getPaddingLeft()) - getPaddingRight(), (getHeight() - getPaddingBottom()) - getPaddingTop());
    }

    @Override // android.widget.TextView
    public void setTextColor(int color) {
        super.setTextColor(color);
        getPaint().setColor(color);
    }

    public AutoSizeTextView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new CopyOnWriteArrayList();
        this.b = true;
        this.c = true;
        this.d = true;
        this.e = 2.0f;
        this.f = 0.02f;
        Context context2 = getContext();
        context2.getClass();
        this.e = ci2.e(context2).density;
        getPaint().setColor(getCurrentTextColor());
        getPaint().setAntiAlias(true);
        getPaint().setSubpixelText(true);
    }

    public AutoSizeTextView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = new CopyOnWriteArrayList();
        this.b = true;
        this.c = true;
        this.d = true;
        this.e = 2.0f;
        this.f = 0.02f;
        Context context2 = getContext();
        context2.getClass();
        this.e = ci2.e(context2).density;
        getPaint().setColor(getCurrentTextColor());
        getPaint().setAntiAlias(true);
        getPaint().setSubpixelText(true);
    }
}
