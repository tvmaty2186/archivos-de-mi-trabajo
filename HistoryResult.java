package com.crazymaple.im.model;

import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\n\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u000b\u001a\u00020\u0006J\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bJ\u0010\u0010\r\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u0006J\u0016\u0010\u0010\u001a\u00020\u000e2\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bR\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/crazymaple/im/model/HistoryResult;", "", "()V", "epoch", "", "offset", "", "publications", "", "Lcom/crazymaple/im/model/Publication;", "getEpoch", "getOffset", "getPublications", "setEpoch", "", "setOffset", "setPublications", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class HistoryResult {

    @Nullable
    private String epoch;
    private long offset;

    @Nullable
    private List<Publication> publications;

    @Nullable
    public final String getEpoch() {
        return this.epoch;
    }

    public final long getOffset() {
        return this.offset;
    }

    @Nullable
    public final List<Publication> getPublications() {
        return this.publications;
    }

    public final void setEpoch(@Nullable String epoch) {
        this.epoch = epoch;
    }

    public final void setOffset(long offset) {
        this.offset = offset;
    }

    public final void setPublications(@Nullable List<Publication> publications) {
        this.publications = publications;
    }
}
