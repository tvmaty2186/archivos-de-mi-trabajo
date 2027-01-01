package io.adjoe.utils.widget.notification.htmlparser;

import android.app.Activity;
import com.tapjoy.TJAdUnitConstants;
import defpackage.cd1;
import defpackage.gha;
import io.adjoe.utils.widget.notification.htmlparser.sequencemapper.BoldSequenceMapper;
import io.adjoe.utils.widget.notification.htmlparser.sequencemapper.ColorSequenceMapper;
import io.adjoe.utils.widget.notification.htmlparser.sequencemapper.ImageSequenceMapper;
import io.adjoe.utils.widget.notification.htmlparser.sequencemapper.SequenceMapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001J#\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/SequenceParser;", "", "Landroid/app/Activity;", "activity", "Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;", TJAdUnitConstants.String.BEACON_PARAMS, "", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "parseSequence", "(Landroid/app/Activity;Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;)Ljava/util/List;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SequenceParser {

    @NotNull
    public static final SequenceParser INSTANCE = new SequenceParser();
    public static final SequenceMapper[] a = {ImageSequenceMapper.INSTANCE, BoldSequenceMapper.INSTANCE, ColorSequenceMapper.INSTANCE};

    public static ArrayList a(Activity activity, AdjoeHtmlParserParams adjoeHtmlParserParams, int i2) {
        ArrayList arrayList = new ArrayList();
        if (i2 != -1) {
            String str = adjoeHtmlParserParams.com.tapjoy.TJAdUnitConstants.String.HTML java.lang.String;
            HashMap map = new HashMap();
            SequenceMapper[] sequenceMapperArr = a;
            ArrayList arrayList2 = new ArrayList(sequenceMapperArr.length);
            int i3 = 0;
            for (SequenceMapper sequenceMapper : sequenceMapperArr) {
                arrayList2.add(Integer.valueOf(sequenceMapper.checkStartIndex(i2, str)));
            }
            int size = arrayList2.size();
            int i4 = 0;
            while (true) {
                Integer num = null;
                if (i4 >= size) {
                    Set setKeySet = map.keySet();
                    setKeySet.getClass();
                    if (!setKeySet.isEmpty()) {
                        Iterator it = setKeySet.iterator();
                        if (!it.hasNext()) {
                            gha.e();
                            return null;
                        }
                        Comparable comparable = (Comparable) it.next();
                        while (it.hasNext()) {
                            Comparable comparable2 = (Comparable) it.next();
                            if (comparable.compareTo(comparable2) > 0) {
                                comparable = comparable2;
                            }
                        }
                        num = (Integer) comparable;
                    }
                    if (num != null) {
                        SequenceMapper sequenceMapper2 = (SequenceMapper) map.get(num);
                        if (sequenceMapper2 == null) {
                            break;
                        }
                        arrayList.add(new Sequence.Text(str.substring(i2, num.intValue())));
                        arrayList.add(sequenceMapper2.mapSequence(activity, adjoeHtmlParserParams, i2));
                        SequenceParser sequenceParser = INSTANCE;
                        int iCheckEndIndex = sequenceMapper2.checkEndIndex(i2, str);
                        sequenceParser.getClass();
                        arrayList.addAll(a(activity, adjoeHtmlParserParams, iCheckEndIndex));
                        break;
                    }
                    arrayList.add(new Sequence.Text(str.substring(i2, str.length())));
                    return arrayList;
                }
                Object obj = arrayList2.get(i4);
                i4++;
                int i5 = i3 + 1;
                if (i3 < 0) {
                    cd1.n();
                    throw null;
                }
                int iIntValue = ((Number) obj).intValue();
                if (iIntValue != -1) {
                    map.put(Integer.valueOf(iIntValue), a[i3]);
                }
                i3 = i5;
            }
        }
        return arrayList;
    }

    @NotNull
    public final List<Sequence> parseSequence(@NotNull Activity activity, @NotNull AdjoeHtmlParserParams params) {
        activity.getClass();
        params.getClass();
        return a(activity, params, 0);
    }
}
