package com.newleaf.app.android.victor.bean;

import com.newleaf.app.android.victor.base.BaseBean;
import defpackage.qub;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001b"}, d2 = {"Lcom/newleaf/app/android/victor/bean/EmailBindDialogConfig;", "Lcom/newleaf/app/android/victor/base/BaseBean;", "show_bind_email_toast", "", "has_email_bind_task", "email_bind_task_completed", "reward_coin", "", "<init>", "(ZZZI)V", "getShow_bind_email_toast", "()Z", "getHas_email_bind_task", "getEmail_bind_task_completed", "getReward_coin", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "toString", "", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public final /* data */ class EmailBindDialogConfig extends BaseBean {
    private final boolean email_bind_task_completed;
    private final boolean has_email_bind_task;
    private final int reward_coin;
    private final boolean show_bind_email_toast;

    public EmailBindDialogConfig(boolean z, boolean z2, boolean z3, int i2) {
        this.show_bind_email_toast = z;
        this.has_email_bind_task = z2;
        this.email_bind_task_completed = z3;
        this.reward_coin = i2;
    }

    public static /* synthetic */ EmailBindDialogConfig copy$default(EmailBindDialogConfig emailBindDialogConfig, boolean z, boolean z2, boolean z3, int i2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            z = emailBindDialogConfig.show_bind_email_toast;
        }
        if ((i3 & 2) != 0) {
            z2 = emailBindDialogConfig.has_email_bind_task;
        }
        if ((i3 & 4) != 0) {
            z3 = emailBindDialogConfig.email_bind_task_completed;
        }
        if ((i3 & 8) != 0) {
            i2 = emailBindDialogConfig.reward_coin;
        }
        return emailBindDialogConfig.copy(z, z2, z3, i2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getShow_bind_email_toast() {
        return this.show_bind_email_toast;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getHas_email_bind_task() {
        return this.has_email_bind_task;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getEmail_bind_task_completed() {
        return this.email_bind_task_completed;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getReward_coin() {
        return this.reward_coin;
    }

    @NotNull
    public final EmailBindDialogConfig copy(boolean show_bind_email_toast, boolean has_email_bind_task, boolean email_bind_task_completed, int reward_coin) {
        return new EmailBindDialogConfig(show_bind_email_toast, has_email_bind_task, email_bind_task_completed, reward_coin);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EmailBindDialogConfig)) {
            return false;
        }
        EmailBindDialogConfig emailBindDialogConfig = (EmailBindDialogConfig) other;
        return this.show_bind_email_toast == emailBindDialogConfig.show_bind_email_toast && this.has_email_bind_task == emailBindDialogConfig.has_email_bind_task && this.email_bind_task_completed == emailBindDialogConfig.email_bind_task_completed && this.reward_coin == emailBindDialogConfig.reward_coin;
    }

    public final boolean getEmail_bind_task_completed() {
        return this.email_bind_task_completed;
    }

    public final boolean getHas_email_bind_task() {
        return this.has_email_bind_task;
    }

    public final int getReward_coin() {
        return this.reward_coin;
    }

    public final boolean getShow_bind_email_toast() {
        return this.show_bind_email_toast;
    }

    public int hashCode() {
        return Integer.hashCode(this.reward_coin) + qub.a(qub.a(Boolean.hashCode(this.show_bind_email_toast) * 31, 31, this.has_email_bind_task), 31, this.email_bind_task_completed);
    }

    @NotNull
    public String toString() {
        return "EmailBindDialogConfig(show_bind_email_toast=" + this.show_bind_email_toast + ", has_email_bind_task=" + this.has_email_bind_task + ", email_bind_task_completed=" + this.email_bind_task_completed + ", reward_coin=" + this.reward_coin + ")";
    }
}
