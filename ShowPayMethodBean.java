package com.newleaf.app.android.victor.bean;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u000b\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000f¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/bean/ShowPayMethodBean;", "Ljava/io/Serializable;", "<init>", "()V", "channel_list", "", "", "getChannel_list", "()Ljava/util/List;", "setChannel_list", "(Ljava/util/List;)V", "show_num", "getShow_num", "()Ljava/lang/Integer;", "setShow_num", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "show_more", "getShow_more", "setShow_more", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class ShowPayMethodBean implements Serializable {

    @NotNull
    private List<Integer> channel_list = new ArrayList();

    @Nullable
    private Integer show_num = 0;

    @Nullable
    private Integer show_more = 0;

    @NotNull
    public final List<Integer> getChannel_list() {
        return this.channel_list;
    }

    @Nullable
    public final Integer getShow_more() {
        return this.show_more;
    }

    @Nullable
    public final Integer getShow_num() {
        return this.show_num;
    }

    public final void setChannel_list(@NotNull List<Integer> list) {
        list.getClass();
        this.channel_list = list;
    }

    public final void setShow_more(@Nullable Integer num) {
        this.show_more = num;
    }

    public final void setShow_num(@Nullable Integer num) {
        this.show_num = num;
    }
}
