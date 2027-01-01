package io.adjoe.utils.widget.notification.htmlparser;

import com.tapjoy.TJAdUnitConstants;
import io.adjoe.internal.imageloader.AdjoeImageLoader;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.d;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0018J\u0015\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u0019\u0010\u0011\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;", "", "", TJAdUnitConstants.String.HTML, "clone", "(Ljava/lang/String;)Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;", "a", "Ljava/lang/String;", "getHtml", "()Ljava/lang/String;", "setHtml", "(Ljava/lang/String;)V", "", "b", "Ljava/lang/Integer;", "getPrimaryColor", "()Ljava/lang/Integer;", "primaryColor", "Lio/adjoe/internal/imageloader/AdjoeImageLoader;", "c", "Lio/adjoe/internal/imageloader/AdjoeImageLoader;", "getImageLoader", "()Lio/adjoe/internal/imageloader/AdjoeImageLoader;", "imageLoader", "Builder", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class AdjoeHtmlParserParams {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public String html;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Integer primaryColor;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final AdjoeImageLoader imageLoader;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\n\u001a\u00020\u00002\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams$Builder;", "", "<init>", "()V", "", TJAdUnitConstants.String.HTML, "setHtml", "(Ljava/lang/String;)Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams$Builder;", "", "primaryColor", "setPrimaryColor", "(Ljava/lang/Integer;)Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams$Builder;", "Lio/adjoe/internal/imageloader/AdjoeImageLoader;", "imageLoader", "setImageLoader", "(Lio/adjoe/internal/imageloader/AdjoeImageLoader;)Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams$Builder;", "Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;", "build", "()Lio/adjoe/utils/widget/notification/htmlparser/AdjoeHtmlParserParams;", "foundation_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {
        public String a = "";
        public Integer b;
        public AdjoeImageLoader c;

        @NotNull
        public final AdjoeHtmlParserParams build() {
            return new AdjoeHtmlParserParams(this.a, this.b, this.c, null);
        }

        @NotNull
        public final Builder setHtml(@NotNull String html) {
            html.getClass();
            this.a = d.u(html, "<br />", "\n", false);
            return this;
        }

        @NotNull
        public final Builder setImageLoader(@Nullable AdjoeImageLoader imageLoader) {
            this.c = imageLoader;
            return this;
        }

        @NotNull
        public final Builder setPrimaryColor(@Nullable Integer primaryColor) {
            this.b = primaryColor;
            return this;
        }
    }

    public AdjoeHtmlParserParams(String str, Integer num, AdjoeImageLoader adjoeImageLoader) {
        this.html = str;
        this.primaryColor = num;
        this.imageLoader = adjoeImageLoader;
    }

    @NotNull
    public final AdjoeHtmlParserParams clone(@NotNull String html) {
        html.getClass();
        return new AdjoeHtmlParserParams(html, this.primaryColor, this.imageLoader);
    }

    @NotNull
    public final String getHtml() {
        return this.html;
    }

    @Nullable
    public final AdjoeImageLoader getImageLoader() {
        return this.imageLoader;
    }

    @Nullable
    public final Integer getPrimaryColor() {
        return this.primaryColor;
    }

    public final void setHtml(@NotNull String str) {
        str.getClass();
        this.html = str;
    }

    public AdjoeHtmlParserParams(String str, Integer num, AdjoeImageLoader adjoeImageLoader, DefaultConstructorMarker defaultConstructorMarker) {
        this.html = str;
        this.primaryColor = num;
        this.imageLoader = adjoeImageLoader;
    }
}
