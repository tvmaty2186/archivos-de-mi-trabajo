package defpackage;

import android.content.Context;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import com.crazymaple.common.base.AppConfig;
import com.crazymaple.reelshort.common.bean.BookChapterEntity;
import com.crazymaple.reelshort.novel.htmltext.HtmlTextView;
import com.newleaf.app.android.victor.R;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class lj7 {
    public final int a;
    public final float b;
    public final float c;
    public final TextPaint d;
    public final ArrayList e;
    public final HtmlTextView f;
    public final boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final BookChapterEntity f3567h;

    public lj7(BookChapterEntity bookChapterEntity) {
        int iE;
        int i2;
        bookChapterEntity.getClass();
        int i3 = z69.i() - goa.e(48.0f);
        SpannableStringBuilder builder = bookChapterEntity.getBuilder();
        this.e = new ArrayList();
        String chapter_name = bookChapterEntity.getChapter_name();
        if (chapter_name == null || chapter_name.length() == 0) {
            iE = goa.e(100.0f);
        } else {
            int i4 = z69.i() - goa.e(48.0f);
            int iC = nba.c() + 4;
            Context contextD = os6.a.d();
            HtmlTextView htmlTextView = new HtmlTextView(contextD == null ? AppConfig.INSTANCE.getApplication() : contextD);
            htmlTextView.setTypeface(cx8.b(R.font.noto_sans_0, AppConfig.INSTANCE.getApplication()));
            htmlTextView.setTextSize(2, iC);
            StaticLayout staticLayoutBuild = StaticLayout.Builder.obtain(chapter_name, 0, chapter_name.length(), htmlTextView.getPaint(), i4).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(htmlTextView.getLineSpacingExtra(), htmlTextView.getLineSpacingMultiplier()).setIncludePad(htmlTextView.getIncludeFontPadding()).build();
            staticLayoutBuild.getClass();
            iE = goa.e(84.0f) + staticLayoutBuild.getLineBottom(staticLayoutBuild.getLineCount() - 1);
        }
        int iF = z69.f();
        this.a = iF;
        int iE2 = (iF - iE) - goa.e(32.0f);
        this.f3567h = bookChapterEntity;
        int iC2 = nba.c();
        Context contextD2 = os6.a.d();
        HtmlTextView htmlTextView2 = new HtmlTextView(contextD2 == null ? AppConfig.INSTANCE.getApplication() : contextD2);
        this.f = htmlTextView2;
        htmlTextView2.setTypeface(cx8.b(R.font.noto_sans_2, AppConfig.INSTANCE.getApplication()));
        HtmlTextView htmlTextView3 = this.f;
        if (htmlTextView3 != null) {
            htmlTextView3.setTextSize(2, iC2);
        }
        HtmlTextView htmlTextView4 = this.f;
        if (htmlTextView4 != null) {
            htmlTextView4.setLineSpacing(0.0f, 1.3f);
        }
        HtmlTextView htmlTextView5 = this.f;
        this.d = htmlTextView5 != null ? htmlTextView5.getPaint() : null;
        HtmlTextView htmlTextView6 = this.f;
        this.b = htmlTextView6 != null ? htmlTextView6.getLineSpacingMultiplier() : 0.0f;
        HtmlTextView htmlTextView7 = this.f;
        this.c = htmlTextView7 != null ? htmlTextView7.getLineSpacingExtra() : 0.0f;
        HtmlTextView htmlTextView8 = this.f;
        this.g = htmlTextView8 != null ? htmlTextView8.getIncludeFontPadding() : false;
        if (builder == null) {
            return;
        }
        int length = builder.length();
        TextPaint textPaint = this.d;
        textPaint.getClass();
        StaticLayout staticLayoutBuild2 = StaticLayout.Builder.obtain(builder, 0, length, textPaint, i3).setAlignment(Layout.Alignment.ALIGN_NORMAL).setLineSpacing(this.c, this.b).setIncludePad(this.g).build();
        staticLayoutBuild2.getClass();
        ArrayList arrayList = new ArrayList();
        int lineCount = staticLayoutBuild2.getLineCount();
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = true;
        int i5 = 0;
        int lineStart = 0;
        int i6 = 0;
        while (i5 < lineCount) {
            if (staticLayoutBuild2.getLineBottom(i5) > iE2) {
                fa7 fa7Var = new fa7(bookChapterEntity.getBook_id() + "_" + bookChapterEntity.getChapter_id() + "_" + i6, z, (SpannableStringBuilder) a(builder, lineStart, staticLayoutBuild2.getLineStart(i5)), this.f3567h, i6, jCurrentTimeMillis);
                fa7Var.a = lineStart;
                arrayList.add(fa7Var);
                lineStart = staticLayoutBuild2.getLineStart(i5);
                i2 = iE2 + this.a;
                i6++;
                z = false;
            } else {
                i2 = iE2;
            }
            int i7 = lineStart;
            if (i5 == lineCount - 1 && i7 < builder.length()) {
                fa7 fa7Var2 = new fa7(bookChapterEntity.getBook_id() + "_" + bookChapterEntity.getChapter_id() + "_" + i6, z, (SpannableStringBuilder) a(builder, i7, builder.length()), this.f3567h, i6, jCurrentTimeMillis);
                fa7Var2.a = i7;
                arrayList.add(fa7Var2);
                i6++;
            }
            i5++;
            lineStart = i7;
            iE2 = i2;
        }
        int size = arrayList.size();
        int i8 = 0;
        while (i8 < size) {
            Object obj = arrayList.get(i8);
            i8++;
            ((fa7) obj).g = arrayList.size();
        }
        this.e.addAll(arrayList);
    }

    public static CharSequence a(SpannableStringBuilder spannableStringBuilder, int i2, int i3) {
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(spannableStringBuilder.subSequence(i2, i3));
        Object[] spans = spannableStringBuilder.getSpans(i2, i3, Object.class);
        spans.getClass();
        for (Object obj : spans) {
            int spanStart = spannableStringBuilder.getSpanStart(obj);
            int spanEnd = spannableStringBuilder.getSpanEnd(obj);
            int spanFlags = spannableStringBuilder.getSpanFlags(obj);
            if (spanStart < i3 && spanEnd > i2) {
                int i4 = spanStart - i2;
                if (i4 < 0) {
                    i4 = 0;
                }
                int i5 = spanEnd - i2;
                int i6 = i3 - i2;
                if (i5 > i6) {
                    i5 = i6;
                }
                spannableStringBuilder2.setSpan(obj, i4, i5, spanFlags);
            }
        }
        return spannableStringBuilder2;
    }
}
