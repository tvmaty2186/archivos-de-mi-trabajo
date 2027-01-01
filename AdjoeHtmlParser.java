package io.adjoe.utils.widget.notification.htmlparser;

import android.app.Activity;
import android.text.SpannableString;
import com.tapjoy.TJAdUnitConstants;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.utils.widget.notification.htmlparser.sequencerenderer.SequenceRenderer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001J9\u0010\f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParser;", "", "Landroid/app/Activity;", "activity", "Lio/adjoe/executor/JoExecutorScope;", "exec", "Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;", TJAdUnitConstants.String.BEACON_PARAMS, "Lkotlin/Function1;", "Landroid/text/SpannableString;", "", "onRender", "parseHtml", "(Landroid/app/Activity;Lio/adjoe/executor/JoExecutorScope;Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;Lkotlin/jvm/functions/Function1;)V", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AdjoeHtmlParser {

    @NotNull
    public static final AdjoeHtmlParser INSTANCE = new AdjoeHtmlParser();

    public final void parseHtml(@NotNull Activity activity, @NotNull JoExecutorScope exec, @NotNull AdjoeHtmlParserParams params, @NotNull Function1<? super SpannableString, Unit> onRender) {
        activity.getClass();
        exec.getClass();
        params.getClass();
        onRender.getClass();
        new SequenceRenderer(SequenceParser.INSTANCE.parseSequence(activity, params), params.imageLoader, exec, onRender).renderSequence(activity);
    }
}
