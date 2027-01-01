package com.crazymaple.im.subscription;

import com.crazymaple.im.model.FilterNode;
import com.crazymaple.im.model.StreamPosition;
import com.crazymaple.im.token.SubscriptionTokenGetter;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0015\u001a\u00020\b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\r\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b\u001d\u0010\u0019J\u0015\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010\u001cJ\r\u0010!\u001a\u00020 ¢\u0006\u0004\b!\u0010\"J\u0015\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020 ¢\u0006\u0004\b$\u0010%J\r\u0010&\u001a\u00020 ¢\u0006\u0004\b&\u0010\"J\u0015\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020 ¢\u0006\u0004\b(\u0010%J\r\u0010)\u001a\u00020 ¢\u0006\u0004\b)\u0010\"J\u0015\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020 ¢\u0006\u0004\b+\u0010%J\r\u0010,\u001a\u00020\u0004¢\u0006\u0004\b,\u0010\u0006J\u0017\u0010.\u001a\u00020\b2\b\u0010-\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b.\u0010\nJ\u000f\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b0\u00101J\u0017\u00103\u001a\u00020\b2\b\u00102\u001a\u0004\u0018\u00010/¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b6\u00107J\u0017\u00109\u001a\u00020\b2\b\u00108\u001a\u0004\u0018\u000105¢\u0006\u0004\b9\u0010:J\u0017\u0010=\u001a\u00020\b2\b\u0010<\u001a\u0004\u0018\u00010;¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u0004\u0018\u00010;¢\u0006\u0004\b?\u0010@R\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010A¨\u0006B"}, d2 = {"Lcom/crazymaple/im/subscription/SubscriptionOptions;", "", "<init>", "()V", "", "getToken", "()Ljava/lang/String;", BidResponsed.KEY_TOKEN, "", "setToken", "(Ljava/lang/String;)V", "Lcom/crazymaple/im/token/SubscriptionTokenGetter;", "getTokenGetter", "()Lcom/crazymaple/im/token/SubscriptionTokenGetter;", "tokenGetter", "setTokenGetter", "(Lcom/crazymaple/im/token/SubscriptionTokenGetter;)V", "", "getData", "()[B", "data", "setData", "([B)V", "", "getMinResubscribeDelay", "()I", "minResubscribeDelay", "setMinResubscribeDelay", "(I)V", "getMaxResubscribeDelay", "maxResubscribeDelay", "setMaxResubscribeDelay", "", "isPositioned", "()Z", "positioned", "setPositioned", "(Z)V", "isRecoverable", "recoverable", "setRecoverable", "isJoinLeave", "joinLeave", "setJoinLeave", "getDelta", "delta", "setDelta", "Lcom/crazymaple/im/model/FilterNode;", "getTagsFilter", "()Lcom/crazymaple/im/model/FilterNode;", "tagsFilter", "setTagsFilter", "(Lcom/crazymaple/im/model/FilterNode;)V", "Lcom/crazymaple/im/subscription/SubscriptionStateGetter;", "getStateGetter", "()Lcom/crazymaple/im/subscription/SubscriptionStateGetter;", "stateGetter", "setStateGetter", "(Lcom/crazymaple/im/subscription/SubscriptionStateGetter;)V", "Lcom/crazymaple/im/model/StreamPosition;", "streamPosition", "setSince", "(Lcom/crazymaple/im/model/StreamPosition;)V", "getSince", "()Lcom/crazymaple/im/model/StreamPosition;", "Lcom/crazymaple/im/token/SubscriptionTokenGetter;", "module_im_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class SubscriptionOptions {
    public byte[] b;
    public boolean e;
    public boolean f;
    public boolean g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public FilterNode f789i;
    public SubscriptionStateGetter j;
    public StreamPosition k;

    @Nullable
    public SubscriptionTokenGetter tokenGetter;
    public String a = "";
    public int c = 500;
    public int d = 20000;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f788h = "";

    @Nullable
    /* JADX INFO: renamed from: getData, reason: from getter */
    public final byte[] getB() {
        return this.b;
    }

    @NotNull
    /* JADX INFO: renamed from: getDelta, reason: from getter */
    public final String getF788h() {
        return this.f788h;
    }

    /* JADX INFO: renamed from: getMaxResubscribeDelay, reason: from getter */
    public final int getD() {
        return this.d;
    }

    /* JADX INFO: renamed from: getMinResubscribeDelay, reason: from getter */
    public final int getC() {
        return this.c;
    }

    @Nullable
    /* JADX INFO: renamed from: getSince, reason: from getter */
    public final StreamPosition getK() {
        return this.k;
    }

    @Nullable
    /* JADX INFO: renamed from: getStateGetter, reason: from getter */
    public final SubscriptionStateGetter getJ() {
        return this.j;
    }

    @Nullable
    /* JADX INFO: renamed from: getTagsFilter, reason: from getter */
    public final FilterNode getF789i() {
        return this.f789i;
    }

    @NotNull
    /* JADX INFO: renamed from: getToken, reason: from getter */
    public final String getA() {
        return this.a;
    }

    @Nullable
    public final SubscriptionTokenGetter getTokenGetter() {
        return this.tokenGetter;
    }

    /* JADX INFO: renamed from: isJoinLeave, reason: from getter */
    public final boolean getG() {
        return this.g;
    }

    /* JADX INFO: renamed from: isPositioned, reason: from getter */
    public final boolean getE() {
        return this.e;
    }

    /* JADX INFO: renamed from: isRecoverable, reason: from getter */
    public final boolean getF() {
        return this.f;
    }

    public final void setData(@Nullable byte[] data) {
        this.b = data;
    }

    public final void setDelta(@Nullable String delta) {
        if (delta == null) {
            delta = "";
        }
        this.f788h = delta;
    }

    public final void setJoinLeave(boolean joinLeave) {
        this.g = joinLeave;
    }

    public final void setMaxResubscribeDelay(int maxResubscribeDelay) {
        this.d = maxResubscribeDelay;
    }

    public final void setMinResubscribeDelay(int minResubscribeDelay) {
        this.c = minResubscribeDelay;
    }

    public final void setPositioned(boolean positioned) {
        this.e = positioned;
    }

    public final void setRecoverable(boolean recoverable) {
        this.f = recoverable;
    }

    public final void setSince(@Nullable StreamPosition streamPosition) {
        this.k = streamPosition;
    }

    public final void setStateGetter(@Nullable SubscriptionStateGetter stateGetter) {
        this.j = stateGetter;
    }

    public final void setTagsFilter(@Nullable FilterNode tagsFilter) {
        this.f789i = tagsFilter;
    }

    public final void setToken(@Nullable String token) {
        if (token == null) {
            token = "";
        }
        this.a = token;
    }

    public final void setTokenGetter(@Nullable SubscriptionTokenGetter tokenGetter) {
        this.tokenGetter = tokenGetter;
    }
}
