package io.adjoe.utils.widget.notification.htmlparser.sequencemapper;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.tapjoy.TJAdUnitConstants;
import defpackage.cx8;
import defpackage.ij6;
import defpackage.v10;
import defpackage.xw8;
import io.adjoe.R;
import io.adjoe.utils.widget.notification.htmlparser.AdjoeHtmlParserParams;
import io.adjoe.utils.widget.notification.htmlparser.Sequence;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0011J'\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0010\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\r¨\u0006\u0012"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ImageSequenceMapper;", "Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/SequenceMapper;", "Landroid/app/Activity;", "activity", "Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;", TJAdUnitConstants.String.BEACON_PARAMS, "", "sequenceStart", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "mapSequence", "(Landroid/app/Activity;Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;I)Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "", "getStartTag", "()Ljava/lang/String;", "startTag", "getEndTag", "endTag", "MapperSequence", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ImageSequenceMapper extends SequenceMapper {

    @NotNull
    public static final ImageSequenceMapper INSTANCE = new ImageSequenceMapper();

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J<\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u000eJ\u0010\u0010\u0015\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0010J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u0010!\u001a\u0004\b$\u0010\u0010¨\u0006%"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ImageSequenceMapper$MapperSequence;", "", "Landroid/graphics/drawable/Drawable;", "drawable", "", "url", "", TJAdUnitConstants.String.WIDTH, TJAdUnitConstants.String.HEIGHT, "<init>", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;II)V", "component1", "()Landroid/graphics/drawable/Drawable;", "component2", "()Ljava/lang/String;", "component3", "()I", "component4", "copy", "(Landroid/graphics/drawable/Drawable;Ljava/lang/String;II)Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ImageSequenceMapper$MapperSequence;", "toString", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/graphics/drawable/Drawable;", "getDrawable", "b", "Ljava/lang/String;", "getUrl", "c", "I", "getWidth", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "getHeight", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class MapperSequence {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Drawable drawable;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String url;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int width;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final int height;

        public MapperSequence(@Nullable Drawable drawable, @Nullable String str, int i2, int i3) {
            this.drawable = drawable;
            this.url = str;
            this.width = i2;
            this.height = i3;
        }

        public static MapperSequence copy$default(MapperSequence mapperSequence, Drawable drawable, String str, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                drawable = mapperSequence.drawable;
            }
            if ((i4 & 2) != 0) {
                str = mapperSequence.url;
            }
            if ((i4 & 4) != 0) {
                i2 = mapperSequence.width;
            }
            if ((i4 & 8) != 0) {
                i3 = mapperSequence.height;
            }
            mapperSequence.getClass();
            return new MapperSequence(drawable, str, i2, i3);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Drawable getDrawable() {
            return this.drawable;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getWidth() {
            return this.width;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final int getHeight() {
            return this.height;
        }

        @NotNull
        public final MapperSequence copy(@Nullable Drawable drawable, @Nullable String url, int width, int height) {
            return new MapperSequence(drawable, url, width, height);
        }

        public final boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MapperSequence)) {
                return false;
            }
            MapperSequence mapperSequence = (MapperSequence) other;
            return Intrinsics.b(this.drawable, mapperSequence.drawable) && Intrinsics.b(this.url, mapperSequence.url) && this.width == mapperSequence.width && this.height == mapperSequence.height;
        }

        @Nullable
        public final Drawable getDrawable() {
            return this.drawable;
        }

        public final int getHeight() {
            return this.height;
        }

        @Nullable
        public final String getUrl() {
            return this.url;
        }

        public final int getWidth() {
            return this.width;
        }

        public final int hashCode() {
            Drawable drawable = this.drawable;
            int iHashCode = (drawable == null ? 0 : drawable.hashCode()) * 31;
            String str = this.url;
            return Integer.hashCode(this.height) + ij6.d(this.width, (iHashCode + (str != null ? str.hashCode() : 0)) * 31, 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("MapperSequence(drawable=");
            sb.append(this.drawable);
            sb.append(", url=");
            sb.append(this.url);
            sb.append(", width=");
            sb.append(this.width);
            sb.append(", height=");
            return v10.g(sb, this.height, ')');
        }
    }

    @Override // io.adjoe.utils.widget.notification.htmlparser.sequencemapper.SequenceMapper
    @NotNull
    public final String getEndTag() {
        return "/>";
    }

    @Override // io.adjoe.utils.widget.notification.htmlparser.sequencemapper.SequenceMapper
    @NotNull
    public final String getStartTag() {
        return "<img";
    }

    @Override // io.adjoe.utils.widget.notification.htmlparser.sequencemapper.SequenceMapper
    @NotNull
    public final Sequence mapSequence(@NotNull Activity activity, @NotNull AdjoeHtmlParserParams params, int sequenceStart) {
        int i2;
        activity.getClass();
        params.getClass();
        String str = params.com.tapjoy.TJAdUnitConstants.String.HTML java.lang.String;
        int i3 = 0;
        int iT = StringsKt.T(str, ">", sequenceStart, false, 4);
        if (iT == -1) {
            iT = str.length();
        }
        String strSubstring = str.substring(sequenceStart, iT);
        String strA = SequenceMapper.a("href", strSubstring);
        String strA2 = SequenceMapper.a(BidResponsed.KEY_TOKEN, strSubstring);
        String strA3 = SequenceMapper.a(TJAdUnitConstants.String.WIDTH, strSubstring);
        if (strA3 != null) {
            try {
                i2 = Integer.parseInt(strA3);
            } catch (Exception unused) {
                i2 = 0;
            }
        } else {
            i2 = 0;
        }
        String strA4 = SequenceMapper.a(TJAdUnitConstants.String.HEIGHT, strSubstring);
        if (strA4 != null) {
            try {
                i3 = Integer.parseInt(strA4);
            } catch (Exception unused2) {
            }
        }
        Drawable drawableA = null;
        if (strA2 != null) {
            INSTANCE.getClass();
            if (strA2.equals("coin")) {
                Resources resources = activity.getResources();
                int i4 = R.drawable.notification_coin_icon;
                ThreadLocal threadLocal = cx8.a;
                drawableA = xw8.a(resources, i4, null);
            }
        }
        return new Sequence.Image(new MapperSequence(drawableA, strA, i2, i3));
    }
}
