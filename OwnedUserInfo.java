package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\u0018\u00002\u00020\u0001B?\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/newleaf/app/android/victor/bean/OwnedUserInfo;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "uid", "", "sid", "", "pic", "", "text", "uname", "<init>", "(JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getUid", "()J", "setUid", "(J)V", "getSid", "()I", "setSid", "(I)V", "getPic", "()Ljava/lang/String;", "setPic", "(Ljava/lang/String;)V", "getText", "setText", "getUname", "setUname", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class OwnedUserInfo extends BaseBean {

    @Nullable
    private String pic;
    private int sid;

    @Nullable
    private String text;
    private long uid;

    @Nullable
    private String uname;

    public /* synthetic */ OwnedUserInfo(long j, int i2, String str, String str2, String str3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0L : j, (i3 & 2) != 0 ? 0 : i2, (i3 & 4) != 0 ? "" : str, (i3 & 8) != 0 ? "" : str2, (i3 & 16) != 0 ? "" : str3);
    }

    @Nullable
    public final String getPic() {
        return this.pic;
    }

    public final int getSid() {
        return this.sid;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public final long getUid() {
        return this.uid;
    }

    @Nullable
    public final String getUname() {
        return this.uname;
    }

    public final void setPic(@Nullable String str) {
        this.pic = str;
    }

    public final void setSid(int i2) {
        this.sid = i2;
    }

    public final void setText(@Nullable String str) {
        this.text = str;
    }

    public final void setUid(long j) {
        this.uid = j;
    }

    public final void setUname(@Nullable String str) {
        this.uname = str;
    }

    public OwnedUserInfo(long j, int i2, @Nullable String str, @Nullable String str2, @Nullable String str3) {
        this.uid = j;
        this.sid = i2;
        this.pic = str;
        this.text = str2;
        this.uname = str3;
    }

    public OwnedUserInfo() {
        this(0L, 0, null, null, null, 31, null);
    }
}
