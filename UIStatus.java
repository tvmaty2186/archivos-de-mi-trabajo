package com.newleaf.app.android.victor.base;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.a;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0013\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/base/UIStatus;", "", "<init>", "(Ljava/lang/String;I)V", "STATE_SHOW_LOADING", "STATE_HIDE_LOADING", "STATE_LOAD_SUCCESS", "STATE_REFRESH_FINISH", "STATE_REFRESH_ERROR", "STATE_LOAD_MORE_FINISH", "STATE_LOAD_MORE_ERROR", "STATE_ENABLE_REFRESH", "STATE_CLOSE_REFRESH", "STATE_ENABLE_LOADMORE", "STATE_CLOSE_LOADMORE", "STATE_EMPTY_DATA", "STATE_REQUEST_ERROR", "STATE_NET_ERROR", "STATE_SHOW_DIALOG_LOADING", "STATE_HIDE_DIALOG_LOADING", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public enum UIStatus {
    STATE_SHOW_LOADING,
    STATE_HIDE_LOADING,
    STATE_LOAD_SUCCESS,
    STATE_REFRESH_FINISH,
    STATE_REFRESH_ERROR,
    STATE_LOAD_MORE_FINISH,
    STATE_LOAD_MORE_ERROR,
    STATE_ENABLE_REFRESH,
    STATE_CLOSE_REFRESH,
    STATE_ENABLE_LOADMORE,
    STATE_CLOSE_LOADMORE,
    STATE_EMPTY_DATA,
    STATE_REQUEST_ERROR,
    STATE_NET_ERROR,
    STATE_SHOW_DIALOG_LOADING,
    STATE_HIDE_DIALOG_LOADING;

    private static final /* synthetic */ EnumEntries $ENTRIES = a.a(values());

    @NotNull
    public static EnumEntries getEntries() {
        return $ENTRIES;
    }
}
