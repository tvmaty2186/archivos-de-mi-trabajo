package androidx.compose.ui.text.android;

import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import defpackage.naa;
import defpackage.s51;
import defpackage.v54;
import defpackage.wq5;
import defpackage.xq5;
import java.text.BreakIterator;
import java.util.PriorityQueue;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;

    public a(final int i2, final CharSequence charSequence, final TextPaint textPaint) {
        charSequence.getClass();
        textPaint.getClass();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.a = kotlin.a.a(lazyThreadSafetyMode, new Function0<BoringLayout.Metrics>() { // from class: androidx.compose.ui.text.android.LayoutIntrinsics$boringMetrics$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final BoringLayout.Metrics invoke() {
                TextDirectionHeuristic textDirectionHeuristicA = naa.a(i2);
                CharSequence charSequence2 = charSequence;
                TextPaint textPaint2 = textPaint;
                charSequence2.getClass();
                textDirectionHeuristicA.getClass();
                if (textDirectionHeuristicA.isRtl(charSequence2, 0, charSequence2.length())) {
                    return null;
                }
                return BoringLayout.isBoring(charSequence2, textPaint2, null);
            }
        });
        this.b = kotlin.a.a(lazyThreadSafetyMode, new Function0<Float>() { // from class: androidx.compose.ui.text.android.LayoutIntrinsics$minIntrinsicWidth$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Float invoke() {
                CharSequence charSequence2 = charSequence;
                TextPaint textPaint2 = textPaint;
                charSequence2.getClass();
                textPaint2.getClass();
                BreakIterator lineInstance = BreakIterator.getLineInstance(textPaint2.getTextLocale());
                lineInstance.setText(new s51(charSequence2, charSequence2.length()));
                PriorityQueue<Pair> priorityQueue = new PriorityQueue(10, new v54(2));
                int i3 = 0;
                for (int next = lineInstance.next(); next != -1; next = lineInstance.next()) {
                    if (priorityQueue.size() < 10) {
                        priorityQueue.add(new Pair(Integer.valueOf(i3), Integer.valueOf(next)));
                    } else {
                        Pair pair = (Pair) priorityQueue.peek();
                        if (pair != null && ((Number) pair.getSecond()).intValue() - ((Number) pair.getFirst()).intValue() < next - i3) {
                            priorityQueue.poll();
                            priorityQueue.add(new Pair(Integer.valueOf(i3), Integer.valueOf(next)));
                        }
                    }
                    i3 = next;
                }
                float fMax = 0.0f;
                for (Pair pair2 : priorityQueue) {
                    fMax = Math.max(fMax, Layout.getDesiredWidth(charSequence2, ((Number) pair2.component1()).intValue(), ((Number) pair2.component2()).intValue(), textPaint2));
                }
                return Float.valueOf(fMax);
            }
        });
        this.c = kotlin.a.a(lazyThreadSafetyMode, new Function0<Float>() { // from class: androidx.compose.ui.text.android.LayoutIntrinsics$maxIntrinsicWidth$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Code duplicated, block: B:18:0x0057  */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final Float invoke() {
                float desiredWidth;
                BoringLayout.Metrics metrics = (BoringLayout.Metrics) this.this$0.a.getValue();
                if (metrics != null) {
                    desiredWidth = metrics.width;
                } else {
                    CharSequence charSequence2 = charSequence;
                    desiredWidth = Layout.getDesiredWidth(charSequence2, 0, charSequence2.length(), textPaint);
                }
                CharSequence charSequence3 = charSequence;
                TextPaint textPaint2 = textPaint;
                if (desiredWidth != 0.0f && (charSequence3 instanceof Spanned)) {
                    if (textPaint2.getLetterSpacing() == 0.0f) {
                        Spanned spanned = (Spanned) charSequence3;
                        if (spanned.nextSpanTransition(-1, spanned.length(), xq5.class) != spanned.length() || spanned.nextSpanTransition(-1, spanned.length(), wq5.class) != spanned.length()) {
                            desiredWidth += 0.5f;
                        }
                    } else {
                        desiredWidth += 0.5f;
                    }
                }
                return Float.valueOf(desiredWidth);
            }
        });
    }
}
