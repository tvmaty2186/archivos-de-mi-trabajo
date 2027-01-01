package com.newleaf.app.android.victor.bean;

import com.cicada.player.utils.webVtt.VttCssStyle;
import com.newleaf.app.android.victor.base.BaseBean;
import com.tiktok.open.sdk.auth.constants.Keys;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.v10;
import defpackage.yz0;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\bD\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B«\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0007\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001aJ\u0010\u0010=\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u001fJ\u000b\u0010>\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010F\u001a\u00020\u0007HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010H\u001a\u00020\u0003HÆ\u0003J²\u0001\u0010I\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010JJ\u0014\u0010K\u001a\u00020L2\b\u0010M\u001a\u0004\u0018\u00010NHÖ\u0083\u0004J\n\u0010O\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010P\u001a\u00020\u0003HÖ\u0081\u0004R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\"\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010\u0018R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0016\"\u0004\b&\u0010\u0018R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0016\"\u0004\b(\u0010\u0018R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0016\"\u0004\b*\u0010\u0018R\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0016\"\u0004\b,\u0010\u0018R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0016\"\u0004\b.\u0010\u0018R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u0010\u0018R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u0016\"\u0004\b2\u0010\u0018R\u001a\u0010\u0010\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0016\"\u0004\b8\u0010\u0018R\u001a\u0010\u0012\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\u0016\"\u0004\b:\u0010\u0018¨\u0006Q"}, d2 = {"Lcom/newleaf/app/android/victor/bean/ClientToken;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "ver", "", "uid", "", "time", "", "sign", "session", "channelId", "clientVer", Keys.WebAuth.QUERY_LANGUAGE, "apiVersion", "devId", "devModel", "sid", "clientSignature", "processId", "<init>", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getVer", "()Ljava/lang/String;", "setVer", "(Ljava/lang/String;)V", "getUid", "()Ljava/lang/Long;", "setUid", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "getTime", "()Ljava/lang/Integer;", "setTime", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getSign", "setSign", "getSession", "setSession", "getChannelId", "setChannelId", "getClientVer", "setClientVer", "getLang", "setLang", "getApiVersion", "setApiVersion", "getDevId", "setDevId", "getDevModel", "setDevModel", "getSid", "()I", "setSid", "(I)V", "getClientSignature", "setClientSignature", "getProcessId", "setProcessId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)Lcom/newleaf/app/android/victor/bean/ClientToken;", "equals", "", "other", "", "hashCode", "toString", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class ClientToken extends BaseBean {

    @Nullable
    private String apiVersion;

    @Nullable
    private String channelId;

    @Nullable
    private String clientSignature;

    @Nullable
    private String clientVer;

    @Nullable
    private String devId;

    @Nullable
    private String devModel;

    @Nullable
    private String lang;

    @NotNull
    private String processId;

    @Nullable
    private String session;
    private int sid;

    @Nullable
    private String sign;

    @Nullable
    private Integer time;

    @Nullable
    private Long uid;

    @Nullable
    private String ver;

    public /* synthetic */ ClientToken(String str, Long l, Integer num, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i2, String str10, String str11, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? null : str, (i3 & 2) != 0 ? null : l, (i3 & 4) != 0 ? 0 : num, (i3 & 8) != 0 ? null : str2, (i3 & 16) != 0 ? null : str3, (i3 & 32) != 0 ? null : str4, (i3 & 64) != 0 ? null : str5, (i3 & 128) != 0 ? null : str6, (i3 & 256) != 0 ? null : str7, (i3 & 512) != 0 ? null : str8, (i3 & 1024) == 0 ? str9 : null, (i3 & VttCssStyle.STYLE_HAS_SHADOW_WIDTH) == 0 ? i2 : 0, (i3 & 4096) != 0 ? "" : str10, (i3 & 8192) != 0 ? "" : str11);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getVer() {
        return this.ver;
    }

    @Nullable
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDevId() {
        return this.devId;
    }

    @Nullable
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDevModel() {
        return this.devModel;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getSid() {
        return this.sid;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getClientSignature() {
        return this.clientSignature;
    }

    @NotNull
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getProcessId() {
        return this.processId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long getUid() {
        return this.uid;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getTime() {
        return this.time;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSign() {
        return this.sign;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getSession() {
        return this.session;
    }

    @Nullable
    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getChannelId() {
        return this.channelId;
    }

    @Nullable
    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getClientVer() {
        return this.clientVer;
    }

    @Nullable
    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getLang() {
        return this.lang;
    }

    @Nullable
    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getApiVersion() {
        return this.apiVersion;
    }

    @NotNull
    public final ClientToken copy(@Nullable String ver, @Nullable Long uid, @Nullable Integer time, @Nullable String sign, @Nullable String session, @Nullable String channelId, @Nullable String clientVer, @Nullable String lang, @Nullable String apiVersion, @Nullable String devId, @Nullable String devModel, int sid, @Nullable String clientSignature, @NotNull String processId) {
        processId.getClass();
        return new ClientToken(ver, uid, time, sign, session, channelId, clientVer, lang, apiVersion, devId, devModel, sid, clientSignature, processId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClientToken)) {
            return false;
        }
        ClientToken clientToken = (ClientToken) other;
        return Intrinsics.b(this.ver, clientToken.ver) && Intrinsics.b(this.uid, clientToken.uid) && Intrinsics.b(this.time, clientToken.time) && Intrinsics.b(this.sign, clientToken.sign) && Intrinsics.b(this.session, clientToken.session) && Intrinsics.b(this.channelId, clientToken.channelId) && Intrinsics.b(this.clientVer, clientToken.clientVer) && Intrinsics.b(this.lang, clientToken.lang) && Intrinsics.b(this.apiVersion, clientToken.apiVersion) && Intrinsics.b(this.devId, clientToken.devId) && Intrinsics.b(this.devModel, clientToken.devModel) && this.sid == clientToken.sid && Intrinsics.b(this.clientSignature, clientToken.clientSignature) && Intrinsics.b(this.processId, clientToken.processId);
    }

    @Nullable
    public final String getApiVersion() {
        return this.apiVersion;
    }

    @Nullable
    public final String getChannelId() {
        return this.channelId;
    }

    @Nullable
    public final String getClientSignature() {
        return this.clientSignature;
    }

    @Nullable
    public final String getClientVer() {
        return this.clientVer;
    }

    @Nullable
    public final String getDevId() {
        return this.devId;
    }

    @Nullable
    public final String getDevModel() {
        return this.devModel;
    }

    @Nullable
    public final String getLang() {
        return this.lang;
    }

    @NotNull
    public final String getProcessId() {
        return this.processId;
    }

    @Nullable
    public final String getSession() {
        return this.session;
    }

    public final int getSid() {
        return this.sid;
    }

    @Nullable
    public final String getSign() {
        return this.sign;
    }

    @Nullable
    public final Integer getTime() {
        return this.time;
    }

    @Nullable
    public final Long getUid() {
        return this.uid;
    }

    @Nullable
    public final String getVer() {
        return this.ver;
    }

    public int hashCode() {
        String str = this.ver;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.uid;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.time;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.sign;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.session;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.channelId;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.clientVer;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.lang;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.apiVersion;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.devId;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.devModel;
        int iD = ij6.d(this.sid, (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31, 31);
        String str10 = this.clientSignature;
        return this.processId.hashCode() + ((iD + (str10 != null ? str10.hashCode() : 0)) * 31);
    }

    public final void setApiVersion(@Nullable String str) {
        this.apiVersion = str;
    }

    public final void setChannelId(@Nullable String str) {
        this.channelId = str;
    }

    public final void setClientSignature(@Nullable String str) {
        this.clientSignature = str;
    }

    public final void setClientVer(@Nullable String str) {
        this.clientVer = str;
    }

    public final void setDevId(@Nullable String str) {
        this.devId = str;
    }

    public final void setDevModel(@Nullable String str) {
        this.devModel = str;
    }

    public final void setLang(@Nullable String str) {
        this.lang = str;
    }

    public final void setProcessId(@NotNull String str) {
        str.getClass();
        this.processId = str;
    }

    public final void setSession(@Nullable String str) {
        this.session = str;
    }

    public final void setSid(int i2) {
        this.sid = i2;
    }

    public final void setSign(@Nullable String str) {
        this.sign = str;
    }

    public final void setTime(@Nullable Integer num) {
        this.time = num;
    }

    public final void setUid(@Nullable Long l) {
        this.uid = l;
    }

    public final void setVer(@Nullable String str) {
        this.ver = str;
    }

    @NotNull
    public String toString() {
        String str = this.ver;
        Long l = this.uid;
        Integer num = this.time;
        String str2 = this.sign;
        String str3 = this.session;
        String str4 = this.channelId;
        String str5 = this.clientVer;
        String str6 = this.lang;
        String str7 = this.apiVersion;
        String str8 = this.devId;
        String str9 = this.devModel;
        int i2 = this.sid;
        String str10 = this.clientSignature;
        String str11 = this.processId;
        StringBuilder sb = new StringBuilder("ClientToken(ver=");
        sb.append(str);
        sb.append(", uid=");
        sb.append(l);
        sb.append(", time=");
        sb.append(num);
        sb.append(", sign=");
        sb.append(str2);
        sb.append(", session=");
        dv9.x(sb, str3, ", channelId=", str4, ", clientVer=");
        dv9.x(sb, str5, ", lang=", str6, ", apiVersion=");
        dv9.x(sb, str7, ", devId=", str8, ", devModel=");
        yz0.l(i2, str9, ", sid=", ", clientSignature=", sb);
        return v10.j(sb, str10, ", processId=", str11, ")");
    }

    public ClientToken(@Nullable String str, @Nullable Long l, @Nullable Integer num, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable String str6, @Nullable String str7, @Nullable String str8, @Nullable String str9, int i2, @Nullable String str10, @NotNull String str11) {
        str11.getClass();
        this.ver = str;
        this.uid = l;
        this.time = num;
        this.sign = str2;
        this.session = str3;
        this.channelId = str4;
        this.clientVer = str5;
        this.lang = str6;
        this.apiVersion = str7;
        this.devId = str8;
        this.devModel = str9;
        this.sid = i2;
        this.clientSignature = str10;
        this.processId = str11;
    }

    public ClientToken() {
        this(null, null, null, null, null, null, null, null, null, null, null, 0, null, null, 16383, null);
    }
}
