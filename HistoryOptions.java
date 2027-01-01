package com.crazymaple.im.model;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0010B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000b\u001a\u00020\u0006J\u0006\u0010\f\u001a\u00020\bJ\b\u0010\r\u001a\u0004\u0018\u00010\nJ\b\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/crazymaple/im/model/HistoryOptions;", "", "builder", "Lcom/crazymaple/im/model/HistoryOptions$Builder;", "(Lcom/crazymaple/im/model/HistoryOptions$Builder;)V", "limit", "", "reverse", "", "since", "Lcom/crazymaple/im/model/StreamPosition;", "getLimit", "getReverse", "getSince", "toString", "", "Builder", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HistoryOptions {
    private final int limit;
    private final boolean reverse;

    @Nullable
    private final StreamPosition since;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nJ\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u001a"}, d2 = {"Lcom/crazymaple/im/model/HistoryOptions$Builder;", "", "()V", "limit", "", "getLimit", "()I", "setLimit", "(I)V", "reverse", "", "getReverse", "()Z", "setReverse", "(Z)V", "since", "Lcom/crazymaple/im/model/StreamPosition;", "getSince", "()Lcom/crazymaple/im/model/StreamPosition;", "setSince", "(Lcom/crazymaple/im/model/StreamPosition;)V", "build", "Lcom/crazymaple/im/model/HistoryOptions;", "withLimit", "withReverse", "withSince", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Builder {
        private int limit;
        private boolean reverse;

        @Nullable
        private StreamPosition since;

        @NotNull
        public final HistoryOptions build() {
            return new HistoryOptions(this, null);
        }

        public final int getLimit() {
            return this.limit;
        }

        public final boolean getReverse() {
            return this.reverse;
        }

        @Nullable
        public final StreamPosition getSince() {
            return this.since;
        }

        public final void setLimit(int i2) {
            this.limit = i2;
        }

        public final void setReverse(boolean z) {
            this.reverse = z;
        }

        public final void setSince(@Nullable StreamPosition streamPosition) {
            this.since = streamPosition;
        }

        @NotNull
        public final Builder withLimit(int limit) {
            this.limit = limit;
            return this;
        }

        @NotNull
        public final Builder withReverse(boolean reverse) {
            this.reverse = reverse;
            return this;
        }

        @NotNull
        public final Builder withSince(@Nullable StreamPosition since) {
            this.since = since;
            return this;
        }
    }

    private HistoryOptions(Builder builder) {
        this.limit = builder.getLimit();
        this.since = builder.getSince();
        this.reverse = builder.getReverse();
    }

    public final int getLimit() {
        return this.limit;
    }

    public final boolean getReverse() {
        return this.reverse;
    }

    @Nullable
    public final StreamPosition getSince() {
        return this.since;
    }

    @NotNull
    public String toString() {
        return "HistoryOptions: " + this.limit + ", " + this.since + ", reverse " + this.reverse;
    }

    public /* synthetic */ HistoryOptions(Builder builder, DefaultConstructorMarker defaultConstructorMarker) {
        this(builder);
    }
}
