package com.newleaf.app.android.victor.common.vote;

import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.dv9;
import defpackage.qub;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0007HÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0083\u0004J\n\u0010\u001b\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u001c\u001a\u00020\u0003HÖ\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/newleaf/app/android/victor/common/vote/VoteCommend;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "recommend_id", "", "pic", "text", "hot", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getRecommend_id", "()Ljava/lang/String;", "getPic", "getText", "getHot", "()I", "setHot", "(I)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class VoteCommend extends BaseBean {
    private int hot;

    @Nullable
    private final String pic;

    @Nullable
    private final String recommend_id;

    @Nullable
    private final String text;

    public VoteCommend(@Nullable String str, @Nullable String str2, @Nullable String str3, int i2) {
        this.recommend_id = str;
        this.pic = str2;
        this.text = str3;
        this.hot = i2;
    }

    public static /* synthetic */ VoteCommend copy$default(VoteCommend voteCommend, String str, String str2, String str3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = voteCommend.recommend_id;
        }
        if ((i3 & 2) != 0) {
            str2 = voteCommend.pic;
        }
        if ((i3 & 4) != 0) {
            str3 = voteCommend.text;
        }
        if ((i3 & 8) != 0) {
            i2 = voteCommend.hot;
        }
        return voteCommend.copy(str, str2, str3, i2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRecommend_id() {
        return this.recommend_id;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPic() {
        return this.pic;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getHot() {
        return this.hot;
    }

    @NotNull
    public final VoteCommend copy(@Nullable String recommend_id, @Nullable String pic, @Nullable String text, int hot) {
        return new VoteCommend(recommend_id, pic, text, hot);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VoteCommend)) {
            return false;
        }
        VoteCommend voteCommend = (VoteCommend) other;
        return Intrinsics.b(this.recommend_id, voteCommend.recommend_id) && Intrinsics.b(this.pic, voteCommend.pic) && Intrinsics.b(this.text, voteCommend.text) && this.hot == voteCommend.hot;
    }

    public final int getHot() {
        return this.hot;
    }

    @Nullable
    public final String getPic() {
        return this.pic;
    }

    @Nullable
    public final String getRecommend_id() {
        return this.recommend_id;
    }

    @Nullable
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        String str = this.recommend_id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pic;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.text;
        return Integer.hashCode(this.hot) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    public final void setHot(int i2) {
        this.hot = i2;
    }

    @NotNull
    public String toString() {
        String str = this.recommend_id;
        String str2 = this.pic;
        return qub.e(this.hot, this.text, ", hot=", ")", dv9.o("VoteCommend(recommend_id=", str, ", pic=", str2, ", text="));
    }
}
