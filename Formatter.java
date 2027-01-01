package io.adjoe.utils.widget.notification.htmlparser.sequencerenderer;

import android.graphics.drawable.Drawable;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import defpackage.ij6;
import defpackage.qub;
import defpackage.v10;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/sequencerenderer/Formatter;", "", "Bold", "Color", "Image", "Lio/adjoe/utils/widget/notification/htmlparser/sequencerenderer/Formatter$Bold;", "Lio/adjoe/utils/widget/notification/htmlparser/sequencerenderer/Formatter$Color;", "Lio/adjoe/utils/widget/notification/htmlparser/sequencerenderer/Formatter$Image;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class Formatter {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\bJ$\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\bJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0019\u0010\b¨\u0006\u001a"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/sequencerenderer/Formatter$Bold;", "Lio/adjoe/utils/widget/notification/htmlparser/sequencerenderer/Formatter;", "", "start", TtmlNode.END, "<init>", "(II)V", "component1", "()I", "component2", "copy", "(II)Lio/adjoe/utils/widget/notification/htmlparser/sequencerenderer/Formatter$Bold;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getStart", "b", "getEnd", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Bold extends Formatter {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int start;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int end;

        public Bold(int i2, int i3) {
            this.start = i2;
            this.end = i3;
        }

        public static Bold copy$default(Bold bold, int i2, int i3, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = bold.start;
            }
            if ((i4 & 2) != 0) {
                i3 = bold.end;
            }
            bold.getClass();
            return new Bold(i2, i3);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        @NotNull
        public final Bold copy(int start, int end) {
            return new Bold(start, end);
        }

        public final boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bold)) {
                return false;
            }
            Bold bold = (Bold) other;
            return this.start == bold.start && this.end == bold.end;
        }

        public final int getEnd() {
            return this.end;
        }

        public final int getStart() {
            return this.start;
        }

        public final int hashCode() {
            return Integer.hashCode(this.end) + (Integer.hashCode(this.start) * 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("Bold(start=");
            sb.append(this.start);
            sb.append(", end=");
            return v10.g(sb, this.end, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0001\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\tJ\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\f¨\u0006 "}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/sequencerenderer/Formatter$Color;", "Lio/adjoe/utils/widget/notification/htmlparser/sequencerenderer/Formatter;", "", "start", TtmlNode.END, TtmlNode.ATTR_TTS_COLOR, "<init>", "(IILjava/lang/Integer;)V", "component1", "()I", "component2", "component3", "()Ljava/lang/Integer;", "copy", "(IILjava/lang/Integer;)Lio/adjoe/utils/widget/notification/htmlparser/sequencerenderer/Formatter$Color;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getStart", "b", "getEnd", "c", "Ljava/lang/Integer;", "getColor", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Color extends Formatter {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int start;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int end;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Integer color;

        public Color(int i2, int i3, @Nullable Integer num) {
            this.start = i2;
            this.end = i3;
            this.color = num;
        }

        public static Color copy$default(Color color, int i2, int i3, Integer num, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = color.start;
            }
            if ((i4 & 2) != 0) {
                i3 = color.end;
            }
            if ((i4 & 4) != 0) {
                num = color.color;
            }
            color.getClass();
            return new Color(i2, i3, num);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Integer getColor() {
            return this.color;
        }

        @NotNull
        public final Color copy(int start, int end, @Nullable Integer color) {
            return new Color(start, end, color);
        }

        public final boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Color)) {
                return false;
            }
            Color color = (Color) other;
            return this.start == color.start && this.end == color.end && Intrinsics.b(this.color, color.color);
        }

        @Nullable
        public final Integer getColor() {
            return this.color;
        }

        public final int getEnd() {
            return this.end;
        }

        public final int getStart() {
            return this.start;
        }

        public final int hashCode() {
            int iD = ij6.d(this.end, Integer.hashCode(this.start) * 31, 31);
            Integer num = this.color;
            return iD + (num == null ? 0 : num.hashCode());
        }

        @NotNull
        public final String toString() {
            StringBuilder sb = new StringBuilder("Color(start=");
            sb.append(this.start);
            sb.append(", end=");
            sb.append(this.end);
            sb.append(", color=");
            return qub.i(sb, this.color, ')');
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\f\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\nJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\r¨\u0006!"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/sequencerenderer/Formatter$Image;", "Lio/adjoe/utils/widget/notification/htmlparser/sequencerenderer/Formatter;", "", "start", TtmlNode.END, "Landroid/graphics/drawable/Drawable;", "drawable", "<init>", "(IILandroid/graphics/drawable/Drawable;)V", "component1", "()I", "component2", "component3", "()Landroid/graphics/drawable/Drawable;", "copy", "(IILandroid/graphics/drawable/Drawable;)Lio/adjoe/utils/widget/notification/htmlparser/sequencerenderer/Formatter$Image;", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "I", "getStart", "b", "getEnd", "c", "Landroid/graphics/drawable/Drawable;", "getDrawable", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Image extends Formatter {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int start;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int end;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Drawable drawable;

        public Image(int i2, int i3, @NotNull Drawable drawable) {
            drawable.getClass();
            this.start = i2;
            this.end = i3;
            this.drawable = drawable;
        }

        public static /* synthetic */ Image copy$default(Image image, int i2, int i3, Drawable drawable, int i4, Object obj) {
            if ((i4 & 1) != 0) {
                i2 = image.start;
            }
            if ((i4 & 2) != 0) {
                i3 = image.end;
            }
            if ((i4 & 4) != 0) {
                drawable = image.drawable;
            }
            return image.copy(i2, i3, drawable);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final int getStart() {
            return this.start;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final int getEnd() {
            return this.end;
        }

        @NotNull
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final Drawable getDrawable() {
            return this.drawable;
        }

        @NotNull
        public final Image copy(int start, int end, @NotNull Drawable drawable) {
            drawable.getClass();
            return new Image(start, end, drawable);
        }

        public final boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Image)) {
                return false;
            }
            Image image = (Image) other;
            return this.start == image.start && this.end == image.end && Intrinsics.b(this.drawable, image.drawable);
        }

        @NotNull
        public final Drawable getDrawable() {
            return this.drawable;
        }

        public final int getEnd() {
            return this.end;
        }

        public final int getStart() {
            return this.start;
        }

        public final int hashCode() {
            return this.drawable.hashCode() + ij6.d(this.end, Integer.hashCode(this.start) * 31, 31);
        }

        @NotNull
        public final String toString() {
            return "Image(start=" + this.start + ", end=" + this.end + ", drawable=" + this.drawable + ')';
        }
    }

    public Formatter(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
