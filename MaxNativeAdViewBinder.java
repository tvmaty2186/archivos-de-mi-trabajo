package com.applovin.mediation.nativeAds;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class MaxNativeAdViewBinder {
    protected final int advertiserTextViewId;
    protected final int bodyTextViewId;
    protected final int callToActionButtonId;
    protected final int iconContentViewId;
    protected final int iconImageViewId;
    protected final int layoutResourceId;
    protected final View mainView;
    protected final int mediaContentFrameLayoutId;
    protected final int mediaContentViewGroupId;
    protected final int optionsContentFrameLayoutId;
    protected final int optionsContentViewGroupId;
    protected final int starRatingContentViewGroupId;
    protected final String templateType;
    protected final int titleTextViewId;

    private MaxNativeAdViewBinder(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, String str) {
        this.mainView = view;
        this.layoutResourceId = i2;
        this.titleTextViewId = i3;
        this.advertiserTextViewId = i4;
        this.bodyTextViewId = i5;
        this.iconImageViewId = i6;
        this.iconContentViewId = i7;
        this.starRatingContentViewGroupId = i8;
        this.optionsContentViewGroupId = i9;
        this.optionsContentFrameLayoutId = i10;
        this.mediaContentViewGroupId = i11;
        this.mediaContentFrameLayoutId = i12;
        this.callToActionButtonId = i13;
        this.templateType = str;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class Builder {
        private final View a;
        private final int b;
        private int c;
        private int d;
        private int e;
        private int f;
        private int g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f708h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f709i;
        private int j;
        private int k;
        private int l;
        private int m;
        private String n;

        private Builder(int i2, View view) {
            this.c = -1;
            this.d = -1;
            this.e = -1;
            this.f = -1;
            this.g = -1;
            this.f708h = -1;
            this.f709i = -1;
            this.j = -1;
            this.k = -1;
            this.l = -1;
            this.m = -1;
            this.b = i2;
            this.a = view;
        }

        public MaxNativeAdViewBinder build() {
            return new MaxNativeAdViewBinder(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.j, this.f708h, this.f709i, this.k, this.l, this.m, this.n);
        }

        public Builder setAdvertiserTextViewId(int i2) {
            this.d = i2;
            return this;
        }

        public Builder setBodyTextViewId(int i2) {
            this.e = i2;
            return this;
        }

        public Builder setCallToActionButtonId(int i2) {
            this.m = i2;
            return this;
        }

        @Deprecated
        public Builder setIconContentViewId(int i2) {
            this.g = i2;
            return this;
        }

        public Builder setIconImageViewId(int i2) {
            this.f = i2;
            return this;
        }

        @Deprecated
        public Builder setMediaContentFrameLayoutId(int i2) {
            this.l = i2;
            return this;
        }

        public Builder setMediaContentViewGroupId(int i2) {
            this.k = i2;
            return this;
        }

        @Deprecated
        public Builder setOptionsContentFrameLayoutId(int i2) {
            this.f709i = i2;
            return this;
        }

        public Builder setOptionsContentViewGroupId(int i2) {
            this.f708h = i2;
            return this;
        }

        public Builder setStarRatingContentViewGroupId(int i2) {
            this.j = i2;
            return this;
        }

        public Builder setTemplateType(String str) {
            this.n = str;
            return this;
        }

        public Builder setTitleTextViewId(int i2) {
            this.c = i2;
            return this;
        }

        public Builder(int i2) {
            this(i2, null);
        }

        public Builder(View view) {
            this(-1, view);
        }
    }
}
