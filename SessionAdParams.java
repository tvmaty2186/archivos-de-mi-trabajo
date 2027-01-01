package io.bidmachine;

import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.explorestack.protobuf.Struct;
import com.explorestack.protobuf.Value;
import defpackage.az5;
import defpackage.rya;
import defpackage.sv8;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class SessionAdParams extends sv8 {
    private Integer sessionDuration;

    public void clear() {
        this.sessionDuration = null;
    }

    public void fillUserExtension(@NonNull Struct.Builder builder) {
        if (this.sessionDuration != null) {
            builder.putFields("sessionduration", Value.newBuilder().setNumberValue(this.sessionDuration.intValue()).build());
        }
    }

    @Nullable
    public Integer getSessionDuration() {
        return this.sessionDuration;
    }

    @Override // defpackage.sv8
    public void merge(@NonNull SessionAdParams sessionAdParams) {
        Integer num = this.sessionDuration;
        Integer num2 = sessionAdParams.sessionDuration;
        Handler handler = rya.a;
        if (num == null) {
            num = num2 != null ? num2 : null;
        }
        this.sessionDuration = num;
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: setClickRate, reason: merged with bridge method [inline-methods] */
    public SessionAdParams m716setClickRate(@Nullable Float f) {
        az5.h("The method setClickRate is no longer supported and has no effect.");
        return this;
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: setCompletionRate, reason: merged with bridge method [inline-methods] */
    public SessionAdParams m717setCompletionRate(@Nullable Float f) {
        az5.h("The method setCompletionRate is no longer supported and has no effect.");
        return this;
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: setImpressionCount, reason: merged with bridge method [inline-methods] */
    public SessionAdParams m718setImpressionCount(@Nullable Integer num) {
        az5.h("The method setImpressionCount is no longer supported and has no effect.");
        return this;
    }

    @NonNull
    @Deprecated
    /* JADX INFO: renamed from: setIsUserClickedOnLastAd, reason: merged with bridge method [inline-methods] */
    public SessionAdParams m719setIsUserClickedOnLastAd(@Nullable Boolean bool) {
        az5.h("The method setIsUserClickedOnLastAd is no longer supported and has no effect.");
        return this;
    }

    @NonNull
    /* JADX INFO: renamed from: setSessionDuration, reason: merged with bridge method [inline-methods] */
    public SessionAdParams m720setSessionDuration(@Nullable Integer num) {
        if (num == null || num.intValue() >= 0) {
            this.sessionDuration = num;
            return this;
        }
        az5.d.p("session duration shouldn't be negative");
        return this;
    }
}
