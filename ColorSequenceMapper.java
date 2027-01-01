package io.adjoe.utils.widget.notification.htmlparser.sequencemapper;

import android.app.Activity;
import android.graphics.Color;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import defpackage.jl5;
import io.adjoe.utils.widget.notification.htmlparser.AdjoeHtmlParserParams;
import io.adjoe.utils.widget.notification.htmlparser.Sequence;
import io.adjoe.utils.widget.notification.htmlparser.SequenceParser;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u0012"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ColorSequenceMapper;", "Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/SequenceMapper;", "Landroid/app/Activity;", "activity", "Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;", TJAdUnitConstants.String.BEACON_PARAMS, "", "sequenceStart", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "mapSequence", "(Landroid/app/Activity;Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;I)Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "", "getStartTag", "()Ljava/lang/String;", "startTag", "getEndTag", "endTag", "MapperSequence", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ColorSequenceMapper extends SequenceMapper {

    @NotNull
    public static final ColorSequenceMapper INSTANCE = new ColorSequenceMapper();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ,\u0010\r\u001a\u00020\u00002\n\b\u0003\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\nR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\f¨\u0006\u001e"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ColorSequenceMapper$MapperSequence;", "", "", TtmlNode.ATTR_TTS_COLOR, "", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "sequenceList", "<init>", "(Ljava/lang/Integer;Ljava/util/List;)V", "component1", "()Ljava/lang/Integer;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ColorSequenceMapper$MapperSequence;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/Integer;", "getColor", "b", "Ljava/util/List;", "getSequenceList", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MapperSequence {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Integer color;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final List sequenceList;

        public MapperSequence(@Nullable Integer num, @NotNull List<? extends Sequence> list) {
            list.getClass();
            this.color = num;
            this.sequenceList = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ MapperSequence copy$default(MapperSequence mapperSequence, Integer num, List list, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                num = mapperSequence.color;
            }
            if ((i2 & 2) != 0) {
                list = mapperSequence.sequenceList;
            }
            return mapperSequence.copy(num, list);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Integer getColor() {
            return this.color;
        }

        @NotNull
        public final List<Sequence> component2() {
            return this.sequenceList;
        }

        @NotNull
        public final MapperSequence copy(@Nullable Integer color, @NotNull List<? extends Sequence> sequenceList) {
            sequenceList.getClass();
            return new MapperSequence(color, sequenceList);
        }

        public final boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MapperSequence)) {
                return false;
            }
            MapperSequence mapperSequence = (MapperSequence) other;
            return Intrinsics.b(this.color, mapperSequence.color) && Intrinsics.b(this.sequenceList, mapperSequence.sequenceList);
        }

        @Nullable
        public final Integer getColor() {
            return this.color;
        }

        @NotNull
        public final List<Sequence> getSequenceList() {
            return this.sequenceList;
        }

        public final int hashCode() {
            Integer num = this.color;
            return this.sequenceList.hashCode() + ((num == null ? 0 : num.hashCode()) * 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("MapperSequence(color=");
            sb.append(this.color);
            sb.append(", sequenceList=");
            return jl5.k(sb, this.sequenceList, ')');
        }
    }

    @Override // io.adjoe.utils.widget.notification.htmlparser.sequencemapper.SequenceMapper
    @NotNull
    public final String getEndTag() {
        return "</color>";
    }

    @Override // io.adjoe.utils.widget.notification.htmlparser.sequencemapper.SequenceMapper
    @NotNull
    public final String getStartTag() {
        return "<color";
    }

    @Override // io.adjoe.utils.widget.notification.htmlparser.sequencemapper.SequenceMapper
    @NotNull
    public final Sequence mapSequence(@NotNull Activity activity, @NotNull AdjoeHtmlParserParams params, int sequenceStart) {
        Integer numValueOf;
        activity.getClass();
        params.getClass();
        String str = params.com.tapjoy.TJAdUnitConstants.String.HTML java.lang.String;
        int iT = StringsKt.T(str, ">", sequenceStart, false, 4) + 1;
        int iT2 = StringsKt.T(str, "</color>", sequenceStart, false, 4);
        if (iT2 == -1) {
            iT2 = str.length();
        }
        String strSubstring = str.substring(sequenceStart, iT2);
        String strSubstring2 = str.substring(iT, iT2);
        SequenceParser sequenceParser = SequenceParser.INSTANCE;
        AdjoeHtmlParserParams adjoeHtmlParserParamsClone = params.clone(strSubstring2);
        sequenceParser.getClass();
        ArrayList arrayListA = SequenceParser.a(activity, adjoeHtmlParserParamsClone, 0);
        String strA = SequenceMapper.a("hex", strSubstring);
        String strA2 = SequenceMapper.a(BidResponsed.KEY_TOKEN, strSubstring);
        Integer num = null;
        if (strA != null) {
            try {
                numValueOf = Integer.valueOf(Color.parseColor(strA));
            } catch (Exception unused) {
                numValueOf = null;
            }
        } else {
            numValueOf = null;
        }
        if (strA2 != null) {
            INSTANCE.getClass();
            if (strA2.equals("primary_color")) {
                num = params.primaryColor;
            }
        } else {
            num = numValueOf;
        }
        return new Sequence.Color(new MapperSequence(num, arrayListA));
    }
}
