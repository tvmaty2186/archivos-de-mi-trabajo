package com.newleaf.app.android.victor.profile.record;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.crazymaple.eventtracking.internal.db.DynamicRoomEventStore;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.do3;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.qub;
import defpackage.v10;
import defpackage.y02;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\bK\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B·\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\u0005\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0005\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0005HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003J\t\u0010E\u001a\u00020\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0005HÆ\u0003J\t\u0010G\u001a\u00020\u0005HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\t\u0010J\u001a\u00020\u0005HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0005HÆ\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003HÆ\u0003J¿\u0001\u0010O\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u00052\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010P\u001a\u00020Q2\b\u0010R\u001a\u0004\u0018\u00010SHÖ\u0083\u0004J\n\u0010T\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010U\u001a\u00020\u0003HÖ\u0081\u0004R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0019\"\u0004\b!\u0010\u001bR\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0019\"\u0004\b#\u0010\u001bR\u001a\u0010\b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\u001a\u0010\t\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001d\"\u0004\b'\u0010\u001fR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001fR\u001a\u0010\u000b\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010\u001bR\u001a\u0010\r\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001d\"\u0004\b/\u0010\u001fR\u001a\u0010\u000e\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001d\"\u0004\b1\u0010\u001fR\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0019\"\u0004\b3\u0010\u001bR\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u0019\"\u0004\b5\u0010\u001bR\u001a\u0010\u0011\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001d\"\u0004\b7\u0010\u001fR\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0019\"\u0004\b9\u0010\u001bR\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\u0019R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\u001dR\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b<\u0010\u0019¨\u0006V"}, d2 = {"Lcom/newleaf/app/android/victor/profile/record/RecordDetail;", "Lcom/newleaf/app/android/victor/base/BaseBean;", DynamicRoomEventStore.ID_COLUMN, "", "uid", "", "channel_id", "client_ver", "type", "opt", "num", "optime", "remark", "new", "old", "updated_at", "created_at", "bonus_expire_time", "title", RewardPlus.ICON, "expires_on", "type_name", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIIILjava/lang/String;IILjava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V", "get_id", "()Ljava/lang/String;", "set_id", "(Ljava/lang/String;)V", "getUid", "()I", "setUid", "(I)V", "getChannel_id", "setChannel_id", "getClient_ver", "setClient_ver", "getType", "setType", "getOpt", "setOpt", "getNum", "setNum", "getOptime", "setOptime", "getRemark", "setRemark", "getNew", "setNew", "getOld", "setOld", "getUpdated_at", "setUpdated_at", "getCreated_at", "setCreated_at", "getBonus_expire_time", "setBonus_expire_time", "getTitle", "setTitle", "getIcon", "getExpires_on", "getType_name", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "", "other", "", "hashCode", "toString", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class RecordDetail extends BaseBean {

    @NotNull
    private String _id;
    private int bonus_expire_time;

    @NotNull
    private String channel_id;

    @NotNull
    private String client_ver;

    @NotNull
    private String created_at;
    private final int expires_on;

    @NotNull
    private final String icon;
    private int new;
    private int num;
    private int old;
    private int opt;
    private int optime;

    @NotNull
    private String remark;

    @NotNull
    private String title;
    private int type;

    @Nullable
    private final String type_name;
    private int uid;

    @NotNull
    private String updated_at;

    public /* synthetic */ RecordDetail(String str, int i2, String str2, String str3, int i3, int i4, int i5, int i6, String str4, int i7, int i8, String str5, String str6, int i9, String str7, String str8, int i10, String str9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? 0 : i2, (i11 & 4) != 0 ? "" : str2, (i11 & 8) != 0 ? "" : str3, (i11 & 16) != 0 ? 0 : i3, (i11 & 32) != 0 ? 0 : i4, (i11 & 64) != 0 ? 0 : i5, (i11 & 128) != 0 ? 0 : i6, (i11 & 256) != 0 ? "" : str4, (i11 & 512) != 0 ? 0 : i7, (i11 & 1024) != 0 ? 0 : i8, (i11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? "" : str5, (i11 & 4096) != 0 ? "" : str6, i9, (i11 & 16384) != 0 ? "" : str7, (i11 & 32768) != 0 ? "" : str8, i10, str9);
    }

    public static /* synthetic */ RecordDetail copy$default(RecordDetail recordDetail, String str, int i2, String str2, String str3, int i3, int i4, int i5, int i6, String str4, int i7, int i8, String str5, String str6, int i9, String str7, String str8, int i10, String str9, int i11, Object obj) {
        String str10;
        int i12;
        String str11 = (i11 & 1) != 0 ? recordDetail._id : str;
        int i13 = (i11 & 2) != 0 ? recordDetail.uid : i2;
        String str12 = (i11 & 4) != 0 ? recordDetail.channel_id : str2;
        String str13 = (i11 & 8) != 0 ? recordDetail.client_ver : str3;
        int i14 = (i11 & 16) != 0 ? recordDetail.type : i3;
        int i15 = (i11 & 32) != 0 ? recordDetail.opt : i4;
        int i16 = (i11 & 64) != 0 ? recordDetail.num : i5;
        int i17 = (i11 & 128) != 0 ? recordDetail.optime : i6;
        String str14 = (i11 & 256) != 0 ? recordDetail.remark : str4;
        int i18 = (i11 & 512) != 0 ? recordDetail.new : i7;
        int i19 = (i11 & 1024) != 0 ? recordDetail.old : i8;
        String str15 = (i11 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) != 0 ? recordDetail.updated_at : str5;
        String str16 = (i11 & 4096) != 0 ? recordDetail.created_at : str6;
        int i20 = (i11 & 8192) != 0 ? recordDetail.bonus_expire_time : i9;
        String str17 = str11;
        String str18 = (i11 & 16384) != 0 ? recordDetail.title : str7;
        String str19 = (i11 & 32768) != 0 ? recordDetail.icon : str8;
        int i21 = (i11 & 65536) != 0 ? recordDetail.expires_on : i10;
        if ((i11 & 131072) != 0) {
            i12 = i21;
            str10 = recordDetail.type_name;
        } else {
            str10 = str9;
            i12 = i21;
        }
        return recordDetail.copy(str17, i13, str12, str13, i14, i15, i16, i17, str14, i18, i19, str15, str16, i20, str18, str19, i12, str10);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String get_id() {
        return this._id;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getNew() {
        return this.new;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getOld() {
        return this.old;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getUpdated_at() {
        return this.updated_at;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getCreated_at() {
        return this.created_at;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getBonus_expire_time() {
        return this.bonus_expire_time;
    }

    @NotNull
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final String getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getExpires_on() {
        return this.expires_on;
    }

    @Nullable
    /* JADX INFO: renamed from: component18, reason: from getter */
    public final String getType_name() {
        return this.type_name;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getUid() {
        return this.uid;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getChannel_id() {
        return this.channel_id;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getClient_ver() {
        return this.client_ver;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getOpt() {
        return this.opt;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getNum() {
        return this.num;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getOptime() {
        return this.optime;
    }

    @NotNull
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getRemark() {
        return this.remark;
    }

    @NotNull
    public final RecordDetail copy(@NotNull String _id, int uid, @NotNull String channel_id, @NotNull String client_ver, int type, int opt, int num, int optime, @NotNull String remark, int i2, int old, @NotNull String updated_at, @NotNull String created_at, int bonus_expire_time, @NotNull String title, @NotNull String icon, int expires_on, @Nullable String type_name) {
        do3.r(_id, channel_id, client_ver, remark, updated_at);
        created_at.getClass();
        title.getClass();
        icon.getClass();
        return new RecordDetail(_id, uid, channel_id, client_ver, type, opt, num, optime, remark, i2, old, updated_at, created_at, bonus_expire_time, title, icon, expires_on, type_name);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecordDetail)) {
            return false;
        }
        RecordDetail recordDetail = (RecordDetail) other;
        return Intrinsics.b(this._id, recordDetail._id) && this.uid == recordDetail.uid && Intrinsics.b(this.channel_id, recordDetail.channel_id) && Intrinsics.b(this.client_ver, recordDetail.client_ver) && this.type == recordDetail.type && this.opt == recordDetail.opt && this.num == recordDetail.num && this.optime == recordDetail.optime && Intrinsics.b(this.remark, recordDetail.remark) && this.new == recordDetail.new && this.old == recordDetail.old && Intrinsics.b(this.updated_at, recordDetail.updated_at) && Intrinsics.b(this.created_at, recordDetail.created_at) && this.bonus_expire_time == recordDetail.bonus_expire_time && Intrinsics.b(this.title, recordDetail.title) && Intrinsics.b(this.icon, recordDetail.icon) && this.expires_on == recordDetail.expires_on && Intrinsics.b(this.type_name, recordDetail.type_name);
    }

    public final int getBonus_expire_time() {
        return this.bonus_expire_time;
    }

    @NotNull
    public final String getChannel_id() {
        return this.channel_id;
    }

    @NotNull
    public final String getClient_ver() {
        return this.client_ver;
    }

    @NotNull
    public final String getCreated_at() {
        return this.created_at;
    }

    public final int getExpires_on() {
        return this.expires_on;
    }

    @NotNull
    public final String getIcon() {
        return this.icon;
    }

    public final int getNew() {
        return this.new;
    }

    public final int getNum() {
        return this.num;
    }

    public final int getOld() {
        return this.old;
    }

    public final int getOpt() {
        return this.opt;
    }

    public final int getOptime() {
        return this.optime;
    }

    @NotNull
    public final String getRemark() {
        return this.remark;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    @Nullable
    public final String getType_name() {
        return this.type_name;
    }

    public final int getUid() {
        return this.uid;
    }

    @NotNull
    public final String getUpdated_at() {
        return this.updated_at;
    }

    @NotNull
    public final String get_id() {
        return this._id;
    }

    public int hashCode() {
        int iD = ij6.d(this.expires_on, y02.d(y02.d(ij6.d(this.bonus_expire_time, y02.d(y02.d(ij6.d(this.old, ij6.d(this.new, y02.d(ij6.d(this.optime, ij6.d(this.num, ij6.d(this.opt, ij6.d(this.type, y02.d(y02.d(ij6.d(this.uid, this._id.hashCode() * 31, 31), 31, this.channel_id), 31, this.client_ver), 31), 31), 31), 31), 31, this.remark), 31), 31), 31, this.updated_at), 31, this.created_at), 31), 31, this.title), 31, this.icon), 31);
        String str = this.type_name;
        return iD + (str == null ? 0 : str.hashCode());
    }

    public final void setBonus_expire_time(int i2) {
        this.bonus_expire_time = i2;
    }

    public final void setChannel_id(@NotNull String str) {
        str.getClass();
        this.channel_id = str;
    }

    public final void setClient_ver(@NotNull String str) {
        str.getClass();
        this.client_ver = str;
    }

    public final void setCreated_at(@NotNull String str) {
        str.getClass();
        this.created_at = str;
    }

    public final void setNew(int i2) {
        this.new = i2;
    }

    public final void setNum(int i2) {
        this.num = i2;
    }

    public final void setOld(int i2) {
        this.old = i2;
    }

    public final void setOpt(int i2) {
        this.opt = i2;
    }

    public final void setOptime(int i2) {
        this.optime = i2;
    }

    public final void setRemark(@NotNull String str) {
        str.getClass();
        this.remark = str;
    }

    public final void setTitle(@NotNull String str) {
        str.getClass();
        this.title = str;
    }

    public final void setType(int i2) {
        this.type = i2;
    }

    public final void setUid(int i2) {
        this.uid = i2;
    }

    public final void setUpdated_at(@NotNull String str) {
        str.getClass();
        this.updated_at = str;
    }

    public final void set_id(@NotNull String str) {
        str.getClass();
        this._id = str;
    }

    @NotNull
    public String toString() {
        String str = this._id;
        int i2 = this.uid;
        String str2 = this.channel_id;
        String str3 = this.client_ver;
        int i3 = this.type;
        int i4 = this.opt;
        int i5 = this.num;
        int i6 = this.optime;
        String str4 = this.remark;
        int i7 = this.new;
        int i8 = this.old;
        String str5 = this.updated_at;
        String str6 = this.created_at;
        int i9 = this.bonus_expire_time;
        String str7 = this.title;
        String str8 = this.icon;
        int i10 = this.expires_on;
        String str9 = this.type_name;
        StringBuilder sbL = v10.l(i2, "RecordDetail(_id=", str, ", uid=", ", channel_id=");
        dv9.x(sbL, str2, ", client_ver=", str3, ", type=");
        dv9.r(i3, i4, ", opt=", ", num=", sbL);
        dv9.r(i5, i6, ", optime=", ", remark=", sbL);
        yz0.l(i7, str4, ", new=", ", old=", sbL);
        y02.p(i8, ", updated_at=", str5, ", created_at=", sbL);
        yz0.l(i9, str6, ", bonus_expire_time=", ", title=", sbL);
        dv9.x(sbL, str7, ", icon=", str8, ", expires_on=");
        sbL.append(i10);
        sbL.append(", type_name=");
        sbL.append(str9);
        sbL.append(")");
        return sbL.toString();
    }

    public RecordDetail(@NotNull String str, int i2, @NotNull String str2, @NotNull String str3, int i3, int i4, int i5, int i6, @NotNull String str4, int i7, int i8, @NotNull String str5, @NotNull String str6, int i9, @NotNull String str7, @NotNull String str8, int i10, @Nullable String str9) {
        do3.r(str, str2, str3, str4, str5);
        qub.D(str6, str7, str8);
        this._id = str;
        this.uid = i2;
        this.channel_id = str2;
        this.client_ver = str3;
        this.type = i3;
        this.opt = i4;
        this.num = i5;
        this.optime = i6;
        this.remark = str4;
        this.new = i7;
        this.old = i8;
        this.updated_at = str5;
        this.created_at = str6;
        this.bonus_expire_time = i9;
        this.title = str7;
        this.icon = str8;
        this.expires_on = i10;
        this.type_name = str9;
    }
}
