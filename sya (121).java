package com.bytedance.sdk.component.fby.zb;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class sya implements Comparable<sya>, Runnable {
    public static final int EIGHTH_PRIORITY = 8;
    public static final int FIFTH_PRIORITY = 5;
    public static final int FOURTH_PRIORITY = 4;
    public static final int MAX_PRIORITY = 10;
    public static final int MIN_PRIORITY = 1;
    public static final int NINTH_PRIORITY = 9;
    public static final int SECOND_PRIORITY = 2;
    public static final int SEVENTH_PRIORITY = 7;
    public static final int SIXTH_PRIORITY = 6;
    public static final int THIRD_PRIORITY = 3;
    private long dj;
    private long lt;
    private long lud;
    private Runnable sya;
    private int ycx;
    private String zb;

    public sya(String str, Runnable runnable) {
        this.ycx = 5;
        this.zb = str;
        this.sya = runnable;
    }

    @Override // java.lang.Comparable
    public int compareTo(sya syaVar) {
        if (getPriority() < syaVar.getPriority()) {
            return 1;
        }
        return getPriority() >= syaVar.getPriority() ? -1 : 0;
    }

    public long getAfterTimestamp() {
        return this.lt;
    }

    public long getBeforeTimestamp() {
        return this.lud;
    }

    public String getName() {
        return this.zb;
    }

    public int getPriority() {
        return this.ycx;
    }

    public long getRunTime() {
        return this.lt - this.lud;
    }

    public long getSubmitTimestamp() {
        return this.dj;
    }

    public Runnable getTarget() {
        return this.sya;
    }

    public long getWaitTime() {
        return this.lud - this.dj;
    }

    public void setAfterTimestamp(long j) {
        this.lt = j;
    }

    public void setBeforeTimestamp(long j) {
        this.lud = j;
    }

    public void setPriority(int i2) {
        this.ycx = i2;
    }

    public void setSubmitTimestamp(long j) {
        this.dj = j;
    }

    public void setTarget(Runnable runnable) {
        this.sya = runnable;
    }

    public sya(String str, int i2) {
        this.ycx = i2;
        this.zb = str;
    }

    public sya(int i2, String str, Runnable runnable) {
        this.ycx = i2;
        this.zb = str;
        this.sya = runnable;
    }

    public sya(String str) {
        this.ycx = 5;
        this.zb = str;
    }
}
