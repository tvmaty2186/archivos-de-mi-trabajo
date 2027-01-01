package com.newleaf.app.android.victor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import defpackage.ob;
import defpackage.t50;
import defpackage.z69;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001!B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\"\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u0011\u0010\f\"\u0004\b\u0012\u0010\u000eR\"\u0010\u0017\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0015\u0010\f\"\u0004\b\u0016\u0010\u000eR*\u0010 \u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00188\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006\""}, d2 = {"Lcom/newleaf/app/android/victor/view/AutoPollRecyclerViewV2;", "Landroidx/recyclerview/widget/RecyclerView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "i", "J", "getFirstInterval", "()J", "setFirstInterval", "(J)V", "firstInterval", "j", "getAnimInterval", "setAnimInterval", "animInterval", CampaignEx.JSON_KEY_AD_K, "getResumeInterval", "setResumeInterval", "resumeInterval", "", "value", "l", "I", "getDistanceOnce", "()I", "setDistanceOnce", "(I)V", "distanceOnce", "t50", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class AutoPollRecyclerViewV2 extends RecyclerView {
    public t50 a;
    public final int b;
    public boolean c;
    public boolean d;
    public float e;
    public float f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2336h;

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public long firstInterval;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public long animInterval;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public long resumeInterval;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public int distanceOnce;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AutoPollRecyclerViewV2(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.a = new t50(this, z69.a(50.0f));
        this.b = ViewConfiguration.get(context).getScaledTouchSlop();
        this.firstInterval = 1000L;
        this.animInterval = 1000L;
        this.resumeInterval = 500L;
        this.distanceOnce = z69.a(50.0f);
        addOnScrollListener(new ob(this, 1));
    }

    public final long getAnimInterval() {
        return this.animInterval;
    }

    public final int getDistanceOnce() {
        return this.distanceOnce;
    }

    public final long getFirstInterval() {
        return this.firstInterval;
    }

    public final long getResumeInterval() {
        return this.resumeInterval;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x003c  */
    /* JADX WARN: Code duplicated, block: B:25:0x004d  */
    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005f  */
    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        motionEvent.getClass();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.e = motionEvent.getX();
            this.f = motionEvent.getY();
            this.g = false;
            this.f2336h = false;
            this.c = false;
            removeCallbacks(this.a);
            stopScroll();
        } else if (action == 1) {
            if (motionEvent.getAction() == 1 && !this.g) {
                super.performClick();
            }
            if (this.d) {
                if (this.g || getScrollState() == 0) {
                    if (this.c) {
                        this.c = false;
                        removeCallbacks(this.a);
                        stopScroll();
                    }
                    this.d = true;
                    this.c = true;
                    postDelayed(this.a, this.resumeInterval);
                } else {
                    this.f2336h = true;
                }
            }
        } else if (action == 2) {
            float fAbs = Math.abs(motionEvent.getX() - this.e);
            float f = this.b;
            if (fAbs > f || Math.abs(motionEvent.getY() - this.f) > f) {
                this.g = true;
            }
        } else if (action == 3 || action == 4) {
            if (motionEvent.getAction() == 1) {
                super.performClick();
            }
            if (this.d) {
                if (this.g) {
                    if (this.c) {
                        this.c = false;
                        removeCallbacks(this.a);
                        stopScroll();
                    }
                    this.d = true;
                    this.c = true;
                    postDelayed(this.a, this.resumeInterval);
                } else {
                    if (this.c) {
                        this.c = false;
                        removeCallbacks(this.a);
                        stopScroll();
                    }
                    this.d = true;
                    this.c = true;
                    postDelayed(this.a, this.resumeInterval);
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean performClick() {
        super.performClick();
        return true;
    }

    public final void setAnimInterval(long j) {
        this.animInterval = j;
    }

    public final void setDistanceOnce(int i2) {
        this.distanceOnce = i2;
        this.a = new t50(this, i2);
    }

    public final void setFirstInterval(long j) {
        this.firstInterval = j;
    }

    public final void setResumeInterval(long j) {
        this.resumeInterval = j;
    }
}
