package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012&\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000b\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003J3\u0010\f\u001a\u00020\u00002(\b\u0002\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0083\u0004J\n\u0010\u0011\u001a\u00020\u0012HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0004HÖ\u0081\u0004R:\u0010\u0002\u001a\"\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/newleaf/app/android/victor/bean/QueryData;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "user", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "<init>", "(Ljava/util/HashMap;)V", "getUser", "()Ljava/util/HashMap;", "setUser", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class QueryData extends BaseBean {

    @Nullable
    private HashMap<String, String> user;

    public QueryData(@Nullable HashMap<String, String> map) {
        this.user = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ QueryData copy$default(QueryData queryData, HashMap map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            map = queryData.user;
        }
        return queryData.copy(map);
    }

    @Nullable
    public final HashMap<String, String> component1() {
        return this.user;
    }

    @NotNull
    public final QueryData copy(@Nullable HashMap<String, String> user) {
        return new QueryData(user);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof QueryData) && Intrinsics.b(this.user, ((QueryData) other).user);
    }

    @Nullable
    public final HashMap<String, String> getUser() {
        return this.user;
    }

    public int hashCode() {
        HashMap<String, String> map = this.user;
        if (map == null) {
            return 0;
        }
        return map.hashCode();
    }

    public final void setUser(@Nullable HashMap<String, String> map) {
        this.user = map;
    }

    @NotNull
    public String toString() {
        return "QueryData(user=" + this.user + ")";
    }
}
