package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import defpackage.s50;
import defpackage.z69;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\bB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u000f\u001a\u00020\b8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0017\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001b\u001a\u00020\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R*\u0010$\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/newleaf/app/android/victor/view/AutoPollRecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ls50;", "a", "Ls50;", "getAutoPollTask$app", "()Ls50;", "setAutoPollTask$app", "(Ls50;)V", "autoPollTask", "", "g", "J", "getFirstInterval", "()J", "setFirstInterval", "(J)V", "firstInterval", "h", "getAnimInterval", "setAnimInterval", "animInterval", "", "value", "i", "I", "getDistanceOnce", "()I", "setDistanceOnce", "(I)V", "distanceOnce", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AutoPollRecyclerView extends RecyclerView {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public s50 autoPollTask;
    public final int b;
    public boolean c;
    public boolean d;
    public float e;
    public float f;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public long firstInterval;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    public long animInterval;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final int distanceOnce;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoPollRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.b = ViewConfiguration.get(context).getScaledTouchSlop();
        this.firstInterval = 1000L;
        this.animInterval = 1000L;
        int iA = z69.a(50.0f);
        this.distanceOnce = iA;
        this.autoPollTask = new s50(this, iA);
    }

    public final long getAnimInterval() {
        return this.animInterval;
    }

    @NotNull
    /* JADX INFO: renamed from: getAutoPollTask$app, reason: from getter */
    public final s50 getAutoPollTask() {
        return this.autoPollTask;
    }

    public final int getDistanceOnce() {
        return this.distanceOnce;
    }

    public final long getFirstInterval() {
        return this.firstInterval;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0040  */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.e = motionEvent.getX();
            this.f = motionEvent.getY();
        } else if (action == 1) {
            if (this.d) {
                if (this.c) {
                    this.c = false;
                    removeCallbacks(this.autoPollTask);
                }
                this.d = true;
                this.c = true;
                post(this.autoPollTask);
            }
        } else if (action == 2) {
            float fAbs = Math.abs(motionEvent.getX() - this.e);
            float fAbs2 = Math.abs(motionEvent.getY() - this.f);
            float f = this.b;
            if (fAbs > f || fAbs2 > f) {
                this.c = false;
                removeCallbacks(this.autoPollTask);
            }
        } else if (action == 3 || action == 4) {
            if (this.d) {
                if (this.c) {
                    this.c = false;
                    removeCallbacks(this.autoPollTask);
                }
                this.d = true;
                this.c = true;
                post(this.autoPollTask);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    public final void setAnimInterval(long j) {
        this.animInterval = j;
    }

    public final void setAutoPollTask$app(@NotNull s50 s50Var) {
        s50Var.getClass();
        this.autoPollTask = s50Var;
    }

    public final void setDistanceOnce(int i2) {
        this.autoPollTask = new s50(this, i2);
    }

    public final void setFirstInterval(long j) {
        this.firstInterval = j;
    }
}
