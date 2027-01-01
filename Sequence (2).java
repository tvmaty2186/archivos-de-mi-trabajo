package io.adjoe.utils.widget.notification.htmlparser;

import defpackage.ij6;
import io.adjoe.utils.widget.notification.htmlparser.sequencemapper.BoldSequenceMapper;
import io.adjoe.utils.widget.notification.htmlparser.sequencemapper.ColorSequenceMapper;
import io.adjoe.utils.widget.notification.htmlparser.sequencemapper.ImageSequenceMapper;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\n"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "", "Bold", "Color", "Image", "Text", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence$Bold;", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence$Color;", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence$Image;", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence$Text;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public abstract class Sequence {

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/Sequence$Bold;", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/BoldSequenceMapper$MapperSequence;", "value", "<init>", "(Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/BoldSequenceMapper$MapperSequence;)V", "component1", "()Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/BoldSequenceMapper$MapperSequence;", "copy", "(Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/BoldSequenceMapper$MapperSequence;)Lio/adjoe/utils/widget/notification/htmlparser/Sequence$Bold;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/BoldSequenceMapper$MapperSequence;", "getValue", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Bold extends Sequence {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final BoldSequenceMapper.MapperSequence value;

        public Bold(@NotNull BoldSequenceMapper.MapperSequence mapperSequence) {
            mapperSequence.getClass();
            this.value = mapperSequence;
        }

        public static /* synthetic */ Bold copy$default(Bold bold, BoldSequenceMapper.MapperSequence mapperSequence, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                mapperSequence = bold.value;
            }
            return bold.copy(mapperSequence);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final BoldSequenceMapper.MapperSequence getValue() {
            return this.value;
        }

        @NotNull
        public final Bold copy(@NotNull BoldSequenceMapper.MapperSequence value) {
            value.getClass();
            return new Bold(value);
        }

        public final boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Bold) && Intrinsics.b(this.value, ((Bold) other).value);
        }

        @NotNull
        public final BoldSequenceMapper.MapperSequence getValue() {
            return this.value;
        }

        public final int hashCode() {
            return this.value.sequenceList.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Bold(value=" + this.value + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/Sequence$Color;", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ColorSequenceMapper$MapperSequence;", "value", "<init>", "(Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ColorSequenceMapper$MapperSequence;)V", "component1", "()Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ColorSequenceMapper$MapperSequence;", "copy", "(Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ColorSequenceMapper$MapperSequence;)Lio/adjoe/utils/widget/notification/htmlparser/Sequence$Color;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ColorSequenceMapper$MapperSequence;", "getValue", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Color extends Sequence {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final ColorSequenceMapper.MapperSequence value;

        public Color(@NotNull ColorSequenceMapper.MapperSequence mapperSequence) {
            mapperSequence.getClass();
            this.value = mapperSequence;
        }

        public static /* synthetic */ Color copy$default(Color color, ColorSequenceMapper.MapperSequence mapperSequence, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                mapperSequence = color.value;
            }
            return color.copy(mapperSequence);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ColorSequenceMapper.MapperSequence getValue() {
            return this.value;
        }

        @NotNull
        public final Color copy(@NotNull ColorSequenceMapper.MapperSequence value) {
            value.getClass();
            return new Color(value);
        }

        public final boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Color) && Intrinsics.b(this.value, ((Color) other).value);
        }

        @NotNull
        public final ColorSequenceMapper.MapperSequence getValue() {
            return this.value;
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Color(value=" + this.value + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0007¨\u0006\u0018"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/Sequence$Image;", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ImageSequenceMapper$MapperSequence;", "value", "<init>", "(Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ImageSequenceMapper$MapperSequence;)V", "component1", "()Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ImageSequenceMapper$MapperSequence;", "copy", "(Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ImageSequenceMapper$MapperSequence;)Lio/adjoe/utils/widget/notification/htmlparser/Sequence$Image;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lio/adjoe/utils/widget/notification/htmlparser/sequencemapper/ImageSequenceMapper$MapperSequence;", "getValue", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Image extends Sequence {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final ImageSequenceMapper.MapperSequence value;

        public Image(@NotNull ImageSequenceMapper.MapperSequence mapperSequence) {
            mapperSequence.getClass();
            this.value = mapperSequence;
        }

        public static /* synthetic */ Image copy$default(Image image, ImageSequenceMapper.MapperSequence mapperSequence, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                mapperSequence = image.value;
            }
            return image.copy(mapperSequence);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ImageSequenceMapper.MapperSequence getValue() {
            return this.value;
        }

        @NotNull
        public final Image copy(@NotNull ImageSequenceMapper.MapperSequence value) {
            value.getClass();
            return new Image(value);
        }

        public final boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Image) && Intrinsics.b(this.value, ((Image) other).value);
        }

        @NotNull
        public final ImageSequenceMapper.MapperSequence getValue() {
            return this.value;
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public final String toString() {
            return "Image(value=" + this.value + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u0007J\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0007¨\u0006\u0016"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/Sequence$Text;", "Lio/adjoe/utils/widget/notification/htmlparser/Sequence;", "", "value", "<init>", "(Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lio/adjoe/utils/widget/notification/htmlparser/Sequence$Text;", "toString", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getValue", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final /* data */ class Text extends Sequence {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String value;

        public Text(@NotNull String str) {
            str.getClass();
            this.value = str;
        }

        public static /* synthetic */ Text copy$default(Text text, String str, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = text.value;
            }
            return text.copy(str);
        }

        @NotNull
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        @NotNull
        public final Text copy(@NotNull String value) {
            value.getClass();
            return new Text(value);
        }

        public final boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Text) && Intrinsics.b(this.value, ((Text) other).value);
        }

        @NotNull
        public final String getValue() {
            return this.value;
        }

        public final int hashCode() {
            return this.value.hashCode();
        }

        @NotNull
        public final String toString() {
            return ij6.i(')', this.value, new StringBuilder("Text(value="));
        }
    }

    public Sequence(DefaultConstructorMarker defaultConstructorMarker) {
    }
}
