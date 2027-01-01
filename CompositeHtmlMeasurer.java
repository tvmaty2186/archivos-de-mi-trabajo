package io.bidmachine.rendering.measurer;

import android.webkit.WebView;
import com.tapjoy.TJAdUnitConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0002B\u0013\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\n"}, d2 = {"Lio/bidmachine/rendering/measurer/CompositeHtmlMeasurer;", "Lio/bidmachine/rendering/measurer/BaseCompositeMeasurer;", "Lio/bidmachine/rendering/measurer/HtmlMeasurer;", "Landroid/webkit/WebView;", "measurerList", "", "(Ljava/util/List;)V", "prepareCreativeForMeasure", "", TJAdUnitConstants.String.HTML, "bidmachine-android-sdk_bb_3_8_0"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class CompositeHtmlMeasurer extends BaseCompositeMeasurer<HtmlMeasurer, WebView> implements HtmlMeasurer {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompositeHtmlMeasurer(@NotNull List<? extends HtmlMeasurer> list) {
        super(list);
        list.getClass();
    }

    @Override // io.bidmachine.rendering.measurer.HtmlMeasurer
    @NotNull
    public String prepareCreativeForMeasure(@NotNull String html) {
        html.getClass();
        Iterator<T> it = getMeasurerList().iterator();
        while (it.hasNext()) {
            html = ((HtmlMeasurer) it.next()).prepareCreativeForMeasure(html);
        }
        return html;
    }
}
