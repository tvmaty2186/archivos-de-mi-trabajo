package com.newleaf.app.android.victor.xbanner;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.xbanner.entity.BaseBannerInfo;
import com.newleaf.app.android.victor.xbanner.holder.HolderCreator;
import com.newleaf.app.android.victor.xbanner.holder.ViewHolder;
import com.newleaf.app.android.victor.xbanner.listener.OnDoubleClickListener;
import com.newleaf.app.android.victor.xbanner.transformers.BasePageTransformer;
import com.newleaf.app.android.victor.xbanner.transformers.Transformer;
import defpackage.j2b;
import defpackage.jcb;
import defpackage.kcb;
import defpackage.qe8;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class XBanner extends RelativeLayout implements XBannerViewPager.AutoPlayDelegate, jcb {
    private static final int BOTTOM = 12;
    private static final int CENTER = 1;
    private static final int LEFT = 0;
    private static final int LWC = -2;
    private static final int MAX_VALUE = Integer.MAX_VALUE;
    private static final int NO_PLACE_HOLDER = -1;
    private static final int RIGHT = 2;
    private static final int RMP = -1;
    private static final int RWC = -2;
    private static final int TOP = 10;
    private static final int VEL_THRESHOLD = 400;
    private static final ImageView.ScaleType[] sScaleTypeArray = {ImageView.ScaleType.MATRIX, ImageView.ScaleType.FIT_XY, ImageView.ScaleType.FIT_START, ImageView.ScaleType.FIT_CENTER, ImageView.ScaleType.FIT_END, ImageView.ScaleType.CENTER, ImageView.ScaleType.CENTER_CROP, ImageView.ScaleType.CENTER_INSIDE};
    private int currentPos;
    private HolderCreator holderCreator;
    private boolean isCanClickSide;
    private boolean isReverseAutoScroll;
    private int layoutResId;
    private XBannerAdapter mAdapter;
    private int mAutoPlayTime;
    private AutoSwitchTask mAutoSwitchTask;
    private int mBannerBottomMargin;
    private int mClipChildrenLeftMargin;
    private int mClipChildrenRightMargin;
    private int mClipChildrenTopBottomMargin;
    private List<?> mData;
    private boolean mIsAllowUserScroll;
    private boolean mIsAutoPlay;
    private boolean mIsClipChildrenMode;
    private boolean mIsClipChildrenModeLessThree;
    private boolean mIsFirstInvisible;
    private boolean mIsHandLoop;
    private boolean mIsNumberIndicator;
    private boolean mIsOneImg;
    private boolean mIsShowIndicatorOnlyOne;
    private boolean mIsShowTips;
    private boolean mIsTipsMarquee;
    private Drawable mNumberIndicatorBackground;
    private TextView mNumberIndicatorTv;
    private OnItemClickListener mOnItemClickListener;
    private jcb mOnPageChangeListener;
    private int mPageChangeDuration;
    private int mPageScrollPosition;
    private float mPageScrollPositionOffset;
    private Bitmap mPlaceholderBitmap;
    private int mPlaceholderDrawableResId;
    private ImageView mPlaceholderImg;
    private Drawable mPointContainerBackgroundDrawable;
    private int mPointContainerLeftRightPadding;
    private RelativeLayout.LayoutParams mPointContainerLp;
    private int mPointContainerPosition;
    private int mPointLeftRightPadding;
    private int mPointNormal;
    private int mPointPosition;
    private LinearLayout mPointRealContainerLl;
    private RelativeLayout.LayoutParams mPointRealContainerLp;
    private int mPointSelected;
    private int mPointTopBottomPadding;
    private boolean mPointsIsVisible;
    private ImageView.ScaleType mScaleType;
    private boolean mShowIndicatorInCenter;
    private int mSlideScrollMode;
    private List<String> mTipData;
    private int mTipTextColor;
    private int mTipTextSize;
    private TextView mTipTv;
    private Transformer mTransformer;
    private XBannerViewPager mViewPager;
    private int mViewPagerMargin;
    private boolean overlapStyle;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface INDICATOR_GRAVITY {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    @Retention(RetentionPolicy.SOURCE)
    public @interface INDICATOR_POSITION {
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface OnItemClickListener {
        void onItemClick(XBanner xBanner, Object obj, View view, int i2);
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public interface XBannerAdapter {
        void loadBanner(XBanner xBanner, Object obj, View view, int i2);
    }

    public XBanner(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.isReverseAutoScroll = false;
        this.mIsOneImg = false;
        this.mIsAutoPlay = true;
        this.mAutoPlayTime = 5000;
        this.mIsAllowUserScroll = true;
        this.mSlideScrollMode = 0;
        this.mPointPosition = 1;
        this.mPointsIsVisible = true;
        this.mPointContainerPosition = 12;
        this.mIsNumberIndicator = false;
        this.mIsShowIndicatorOnlyOne = false;
        this.mPageChangeDuration = 1000;
        this.mIsTipsMarquee = false;
        this.mIsFirstInvisible = true;
        this.mIsHandLoop = false;
        this.mPlaceholderBitmap = null;
        this.mBannerBottomMargin = 0;
        this.currentPos = 0;
        this.layoutResId = -1;
        this.isCanClickSide = true;
        this.overlapStyle = false;
        this.mScaleType = ImageView.ScaleType.FIT_XY;
        init(context);
        initCustomAttrs(context, attributeSet);
        initView();
    }

    private View createView(ViewHolder viewHolder, int i2, ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(viewHolder.getLayoutId(), viewGroup, false);
        List<?> list = this.mData;
        if (list != null && list.size() > 0) {
            setViewListener(viewInflate, i2);
            viewHolder.onBind(viewInflate, this.mData.get(i2), i2);
        }
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRealPosition(int i2) {
        int realCount = getRealCount();
        return realCount != 0 ? i2 % realCount : i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public View getView(ViewGroup viewGroup, int i2) {
        HolderCreator holderCreator = this.holderCreator;
        ViewHolder viewHolderCreateViewHolder = holderCreator.createViewHolder(holderCreator.getViewType(i2));
        if (viewHolderCreateViewHolder != null) {
            return createView(viewHolderCreateViewHolder, i2, viewGroup);
        }
        j2b.o("Can not return a null holder");
        return null;
    }

    private void init(Context context) {
        this.mAutoSwitchTask = new AutoSwitchTask(this, 0);
        this.mPointLeftRightPadding = XBannerUtils.dp2px(context, 3.0f);
        this.mPointTopBottomPadding = XBannerUtils.dp2px(context, 6.0f);
        this.mPointContainerLeftRightPadding = XBannerUtils.dp2px(context, 10.0f);
        this.mClipChildrenLeftMargin = XBannerUtils.dp2px(context, 30.0f);
        this.mClipChildrenRightMargin = XBannerUtils.dp2px(context, 30.0f);
        this.mClipChildrenTopBottomMargin = XBannerUtils.dp2px(context, 10.0f);
        this.mViewPagerMargin = XBannerUtils.dp2px(context, 10.0f);
        this.mTipTextSize = XBannerUtils.sp2px(context, 10.0f);
        this.mTransformer = Transformer.Default;
        this.mTipTextColor = -1;
        this.mPointContainerBackgroundDrawable = new ColorDrawable(Color.parseColor("#44aaaaaa"));
    }

    private void initCustomAttrs(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, qe8.q);
        if (typedArrayObtainStyledAttributes != null) {
            this.mIsAutoPlay = typedArrayObtainStyledAttributes.getBoolean(7, true);
            this.mIsHandLoop = typedArrayObtainStyledAttributes.getBoolean(11, false);
            this.mIsTipsMarquee = typedArrayObtainStyledAttributes.getBoolean(15, false);
            this.mAutoPlayTime = typedArrayObtainStyledAttributes.getInteger(1, 5000);
            this.mPointsIsVisible = typedArrayObtainStyledAttributes.getBoolean(27, true);
            this.mPointPosition = typedArrayObtainStyledAttributes.getInt(26, 1);
            this.mPointContainerLeftRightPadding = typedArrayObtainStyledAttributes.getDimensionPixelSize(19, this.mPointContainerLeftRightPadding);
            this.mPointLeftRightPadding = typedArrayObtainStyledAttributes.getDimensionPixelSize(21, this.mPointLeftRightPadding);
            this.mPointTopBottomPadding = typedArrayObtainStyledAttributes.getDimensionPixelSize(24, this.mPointTopBottomPadding);
            this.mPointContainerPosition = typedArrayObtainStyledAttributes.getInt(20, 12);
            this.mPointContainerBackgroundDrawable = typedArrayObtainStyledAttributes.getDrawable(25);
            this.mPointNormal = typedArrayObtainStyledAttributes.getResourceId(22, R.drawable.shape_point_normal);
            this.mPointSelected = typedArrayObtainStyledAttributes.getResourceId(23, R.drawable.shape_point_select);
            this.mTipTextColor = typedArrayObtainStyledAttributes.getColor(29, this.mTipTextColor);
            this.mTipTextSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(30, this.mTipTextSize);
            this.mIsNumberIndicator = typedArrayObtainStyledAttributes.getBoolean(13, this.mIsNumberIndicator);
            this.mNumberIndicatorBackground = typedArrayObtainStyledAttributes.getDrawable(16);
            this.mIsShowIndicatorOnlyOne = typedArrayObtainStyledAttributes.getBoolean(12, this.mIsShowIndicatorOnlyOne);
            this.mPageChangeDuration = typedArrayObtainStyledAttributes.getInt(17, this.mPageChangeDuration);
            this.mPlaceholderDrawableResId = typedArrayObtainStyledAttributes.getResourceId(18, -1);
            this.mIsClipChildrenMode = typedArrayObtainStyledAttributes.getBoolean(9, false);
            this.mClipChildrenLeftMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, this.mClipChildrenLeftMargin);
            this.mClipChildrenRightMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, this.mClipChildrenRightMargin);
            this.mClipChildrenTopBottomMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, this.mClipChildrenTopBottomMargin);
            this.mViewPagerMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(31, this.mViewPagerMargin);
            this.mIsClipChildrenModeLessThree = typedArrayObtainStyledAttributes.getBoolean(10, false);
            this.mIsShowTips = typedArrayObtainStyledAttributes.getBoolean(14, false);
            this.mBannerBottomMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, this.mBannerBottomMargin);
            this.mShowIndicatorInCenter = typedArrayObtainStyledAttributes.getBoolean(28, true);
            int i2 = typedArrayObtainStyledAttributes.getInt(0, -1);
            if (i2 >= 0) {
                ImageView.ScaleType[] scaleTypeArr = sScaleTypeArray;
                if (i2 < scaleTypeArr.length) {
                    this.mScaleType = scaleTypeArr[i2];
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private void initPoints() {
        LinearLayout linearLayout = this.mPointRealContainerLl;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            if (getRealCount() > 0 && (this.mIsShowIndicatorOnlyOne || !this.mIsOneImg)) {
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 16;
                int i2 = this.mPointLeftRightPadding;
                int i3 = this.mPointTopBottomPadding;
                layoutParams.setMargins(i2, i3, i2, i3);
                for (int i4 = 0; i4 < getRealCount(); i4++) {
                    ImageView imageView = new ImageView(getContext());
                    imageView.setLayoutParams(layoutParams);
                    int i5 = this.mPointNormal;
                    if (i5 != 0 && this.mPointSelected != 0) {
                        imageView.setImageResource(i5);
                    }
                    this.mPointRealContainerLl.addView(imageView);
                }
            }
        }
        if (this.mNumberIndicatorTv != null) {
            if (getRealCount() <= 0 || (!this.mIsShowIndicatorOnlyOne && this.mIsOneImg)) {
                this.mNumberIndicatorTv.setVisibility(8);
            } else {
                this.mNumberIndicatorTv.setVisibility(0);
            }
        }
    }

    private void initView() {
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        relativeLayout.setBackground(this.mPointContainerBackgroundDrawable);
        int i2 = this.mPointContainerLeftRightPadding;
        int i3 = this.mPointTopBottomPadding;
        relativeLayout.setPadding(i2, i3, i2, i3);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        this.mPointContainerLp = layoutParams;
        layoutParams.addRule(this.mPointContainerPosition);
        if (this.mIsClipChildrenMode && this.mShowIndicatorInCenter) {
            boolean z = this.mIsShowTips;
            RelativeLayout.LayoutParams layoutParams2 = this.mPointContainerLp;
            if (z) {
                layoutParams2.setMargins(this.mClipChildrenLeftMargin, 0, this.mClipChildrenRightMargin, 0);
            } else {
                layoutParams2.setMargins(0, 0, 0, 0);
            }
        }
        addView(relativeLayout, this.mPointContainerLp);
        this.mPointRealContainerLp = new RelativeLayout.LayoutParams(-2, -2);
        if (this.mIsNumberIndicator) {
            TextView textView = new TextView(getContext());
            this.mNumberIndicatorTv = textView;
            textView.setId(R.id.xbanner_pointId);
            this.mNumberIndicatorTv.setGravity(17);
            this.mNumberIndicatorTv.setSingleLine(true);
            this.mNumberIndicatorTv.setEllipsize(TextUtils.TruncateAt.END);
            this.mNumberIndicatorTv.setTextColor(this.mTipTextColor);
            this.mNumberIndicatorTv.setTextSize(0, this.mTipTextSize);
            this.mNumberIndicatorTv.setVisibility(4);
            Drawable drawable = this.mNumberIndicatorBackground;
            if (drawable != null) {
                this.mNumberIndicatorTv.setBackground(drawable);
            }
            relativeLayout.addView(this.mNumberIndicatorTv, this.mPointRealContainerLp);
        } else {
            LinearLayout linearLayout = new LinearLayout(getContext());
            this.mPointRealContainerLl = linearLayout;
            linearLayout.setOrientation(0);
            this.mPointRealContainerLl.setId(R.id.xbanner_pointId);
            relativeLayout.addView(this.mPointRealContainerLl, this.mPointRealContainerLp);
        }
        LinearLayout linearLayout2 = this.mPointRealContainerLl;
        if (linearLayout2 != null) {
            if (this.mPointsIsVisible) {
                linearLayout2.setVisibility(0);
            } else {
                linearLayout2.setVisibility(8);
            }
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams3.addRule(15);
        if (this.mIsShowTips) {
            TextView textView2 = new TextView(getContext());
            this.mTipTv = textView2;
            textView2.setGravity(16);
            this.mTipTv.setSingleLine(true);
            boolean z2 = this.mIsTipsMarquee;
            TextView textView3 = this.mTipTv;
            if (z2) {
                textView3.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                this.mTipTv.setMarqueeRepeatLimit(3);
                this.mTipTv.setSelected(true);
            } else {
                textView3.setEllipsize(TextUtils.TruncateAt.END);
            }
            this.mTipTv.setTextColor(this.mTipTextColor);
            this.mTipTv.setTextSize(0, this.mTipTextSize);
            relativeLayout.addView(this.mTipTv, layoutParams3);
        }
        int i4 = this.mPointPosition;
        if (1 == i4) {
            this.mPointRealContainerLp.addRule(14);
            layoutParams3.addRule(0, R.id.xbanner_pointId);
        } else if (i4 == 0) {
            this.mPointRealContainerLp.addRule(9);
            TextView textView4 = this.mTipTv;
            if (textView4 != null) {
                textView4.setGravity(21);
            }
            layoutParams3.addRule(1, R.id.xbanner_pointId);
        } else if (2 == i4) {
            this.mPointRealContainerLp.addRule(11);
            layoutParams3.addRule(0, R.id.xbanner_pointId);
        }
        setBannerPlaceholderDrawable();
    }

    private void initViewPager() {
        XBannerViewPager xBannerViewPager = this.mViewPager;
        if (xBannerViewPager != null && equals(xBannerViewPager.getParent())) {
            removeView(this.mViewPager);
            this.mViewPager = null;
        }
        if (this.mIsClipChildrenMode && !this.overlapStyle) {
            this.mTransformer = Transformer.Scale;
        }
        this.currentPos = 0;
        XBannerViewPager xBannerViewPager2 = new XBannerViewPager(getContext());
        this.mViewPager = xBannerViewPager2;
        xBannerViewPager2.setAdapter(new XBannerPageAdapter(this, 0));
        this.mViewPager.clearOnPageChangeListeners();
        this.mViewPager.addOnPageChangeListener(this);
        this.mViewPager.setOverScrollMode(this.mSlideScrollMode);
        this.mViewPager.setIsAllowUserScroll(this.mIsAllowUserScroll);
        this.mViewPager.setPageTransformer(true, BasePageTransformer.getPageTransformer(this.mTransformer));
        setPageChangeDuration(this.mPageChangeDuration);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.setMargins(0, 0, 0, this.mBannerBottomMargin);
        if (this.mIsClipChildrenMode) {
            setClipChildren(false);
            this.mViewPager.setClipToPadding(false);
            this.mViewPager.setOffscreenPageLimit(2);
            this.mViewPager.setClipChildren(false);
            this.mViewPager.setPadding(this.mClipChildrenLeftMargin, this.mClipChildrenTopBottomMargin, this.mClipChildrenRightMargin, this.mBannerBottomMargin);
            this.mViewPager.setOverlapStyle(this.overlapStyle);
            XBannerViewPager xBannerViewPager3 = this.mViewPager;
            boolean z = this.overlapStyle;
            int i2 = this.mViewPagerMargin;
            if (z) {
                i2 = -i2;
            }
            xBannerViewPager3.setPageMargin(i2);
        }
        addView(this.mViewPager, 0, layoutParams);
        if (this.mIsAutoPlay && getRealCount() != 0) {
            int realCount = 1073741823 - (1073741823 % getRealCount());
            this.currentPos = realCount;
            this.mViewPager.setCurrentItem(realCount);
            this.mViewPager.setAutoPlayDelegate(this);
            startAutoPlay();
            return;
        }
        if (this.mIsHandLoop && getRealCount() != 0) {
            int realCount2 = 1073741823 - (1073741823 % getRealCount());
            this.currentPos = realCount2;
            this.mViewPager.setCurrentItem(realCount2);
        }
        switchToPoint(0);
    }

    private void onInvisibleToUser() {
        stopAutoPlay();
        if (!this.mIsFirstInvisible && this.mIsAutoPlay && this.mViewPager != null && getRealCount() > 0 && this.mPageScrollPositionOffset != 0.0f) {
            XBannerViewPager xBannerViewPager = this.mViewPager;
            xBannerViewPager.setCurrentItem(xBannerViewPager.getCurrentItem() - 1, false);
            XBannerViewPager xBannerViewPager2 = this.mViewPager;
            xBannerViewPager2.setCurrentItem(xBannerViewPager2.getCurrentItem() + 1, false);
        }
        this.mIsFirstInvisible = false;
    }

    private void removeBannerPlaceHolderDrawable() {
        ImageView imageView = this.mPlaceholderImg;
        if (imageView == null || !equals(imageView.getParent())) {
            return;
        }
        removeView(this.mPlaceholderImg);
        this.mPlaceholderImg = null;
    }

    private void setBannerPlaceholderDrawable() {
        if (this.mPlaceholderDrawableResId != -1) {
            this.mPlaceholderBitmap = BitmapFactory.decodeResource(getResources(), this.mPlaceholderDrawableResId);
        }
        if (this.mPlaceholderBitmap == null || this.mPlaceholderImg != null) {
            return;
        }
        ImageView imageView = new ImageView(getContext());
        this.mPlaceholderImg = imageView;
        imageView.setScaleType(this.mScaleType);
        this.mPlaceholderImg.setImageBitmap(this.mPlaceholderBitmap);
        addView(this.mPlaceholderImg, new RelativeLayout.LayoutParams(-1, -1));
    }

    private void setViewListener(View view, final int i2) {
        if (view != null) {
            view.setOnClickListener(new OnDoubleClickListener() { // from class: com.newleaf.app.android.victor.xbanner.XBanner.1
                @Override // com.newleaf.app.android.victor.xbanner.listener.OnDoubleClickListener
                public void onNoDoubleClick(View view2) {
                    if (XBanner.this.mOnItemClickListener != null) {
                        OnItemClickListener onItemClickListener = XBanner.this.mOnItemClickListener;
                        XBanner xBanner = XBanner.this;
                        onItemClickListener.onItemClick(xBanner, xBanner.mData.get(i2), view2, i2);
                    }
                }
            });
        }
    }

    private void switchToPoint(int i2) {
        List<String> list;
        List<?> list2;
        if ((this.mPointRealContainerLl != null) & (this.mData != null)) {
            for (int i3 = 0; i3 < this.mPointRealContainerLl.getChildCount(); i3++) {
                LinearLayout linearLayout = this.mPointRealContainerLl;
                if (i3 == i2) {
                    ((ImageView) linearLayout.getChildAt(i3)).setImageResource(this.mPointSelected);
                } else {
                    ((ImageView) linearLayout.getChildAt(i3)).setImageResource(this.mPointNormal);
                }
                this.mPointRealContainerLl.getChildAt(i3).requestLayout();
            }
        }
        if (this.mTipTv != null && (list2 = this.mData) != null && list2.size() != 0 && (this.mData.get(0) instanceof BaseBannerInfo)) {
            this.mTipTv.setText(((BaseBannerInfo) this.mData.get(i2)).getXBannerTitle());
        } else if (this.mTipTv != null && (list = this.mTipData) != null && !list.isEmpty()) {
            this.mTipTv.setText(this.mTipData.get(i2));
        }
        TextView textView = this.mNumberIndicatorTv;
        if (textView == null || this.mData == null) {
            return;
        }
        if (this.mIsShowIndicatorOnlyOne || !this.mIsOneImg) {
            textView.setText((i2 + 1) + "/" + this.mData.size());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.mViewPager != null) {
            int action = motionEvent.getAction();
            if (action == 0) {
                float rawX = motionEvent.getRawX();
                int left = this.mViewPager.getLeft();
                if (rawX >= left && rawX < XBannerUtils.getScreenWidth(getContext()) - left) {
                    stopAutoPlay();
                }
            } else if (action != 1) {
                if (action == 3) {
                    getParent().requestDisallowInterceptTouchEvent(false);
                } else if (action == 4) {
                }
                startAutoPlay();
            } else {
                startAutoPlay();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public int getBannerCurrentItem() {
        List<?> list;
        if (this.mViewPager == null || (list = this.mData) == null || list.size() == 0) {
            return -1;
        }
        return this.mViewPager.getCurrentItem() % getRealCount();
    }

    public int getRealCount() {
        List<?> list = this.mData;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    public XBannerViewPager getViewPager() {
        return this.mViewPager;
    }

    @Override // com.newleaf.app.android.victor.xbanner.XBannerViewPager.AutoPlayDelegate
    public void handleAutoPlayActionUpOrCancel(float f) {
        XBannerViewPager xBannerViewPager = this.mViewPager;
        if (xBannerViewPager != null) {
            if (this.mPageScrollPosition < xBannerViewPager.getCurrentItem()) {
                if (f > 400.0f || (this.mPageScrollPositionOffset < 0.7f && f > -400.0f)) {
                    this.mViewPager.setBannerCurrentItemInternal(this.mPageScrollPosition, true);
                    return;
                } else {
                    this.mViewPager.setBannerCurrentItemInternal(this.mPageScrollPosition + 1, true);
                    return;
                }
            }
            if (this.mPageScrollPosition != this.mViewPager.getCurrentItem()) {
                if (this.mIsClipChildrenMode) {
                    setBannerCurrentItem(getRealPosition(this.mPageScrollPosition), true);
                    return;
                } else {
                    this.mViewPager.setBannerCurrentItemInternal(this.mPageScrollPosition, true);
                    return;
                }
            }
            if (f < -400.0f || (this.mPageScrollPositionOffset > 0.3f && f < 400.0f)) {
                this.mViewPager.setBannerCurrentItemInternal(this.mPageScrollPosition + 1, true);
            } else {
                this.mViewPager.setBannerCurrentItemInternal(this.mPageScrollPosition, true);
            }
        }
    }

    public boolean isReverseAutoScroll() {
        return this.isReverseAutoScroll;
    }

    public XBanner loadImage(XBannerAdapter xBannerAdapter) {
        this.mAdapter = xBannerAdapter;
        return this;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        startAutoPlay();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        onInvisibleToUser();
    }

    @Override // defpackage.jcb
    public void onPageScrollStateChanged(int i2) {
        jcb jcbVar = this.mOnPageChangeListener;
        if (jcbVar != null) {
            jcbVar.onPageScrollStateChanged(i2);
        }
    }

    @Override // defpackage.jcb
    public void onPageScrolled(int i2, float f, int i3) {
        List<String> list;
        List<?> list2;
        this.mPageScrollPosition = i2;
        this.mPageScrollPositionOffset = f;
        if (this.mTipTv != null && (list2 = this.mData) != null && list2.size() != 0 && (this.mData.get(0) instanceof BaseBannerInfo)) {
            double d = f;
            TextView textView = this.mTipTv;
            if (d > 0.5d) {
                textView.setText(((BaseBannerInfo) this.mData.get(getRealPosition(i2 + 1))).getXBannerTitle());
                this.mTipTv.setAlpha(f);
            } else {
                textView.setText(((BaseBannerInfo) this.mData.get(getRealPosition(i2))).getXBannerTitle());
                this.mTipTv.setAlpha(1.0f - f);
            }
        } else if (this.mTipTv != null && (list = this.mTipData) != null && !list.isEmpty()) {
            double d2 = f;
            TextView textView2 = this.mTipTv;
            if (d2 > 0.5d) {
                textView2.setText(this.mTipData.get(getRealPosition(i2 + 1)));
                this.mTipTv.setAlpha(f);
            } else {
                textView2.setText(this.mTipData.get(getRealPosition(i2)));
                this.mTipTv.setAlpha(1.0f - f);
            }
        }
        if (this.mOnPageChangeListener == null || getRealCount() == 0) {
            return;
        }
        this.mOnPageChangeListener.onPageScrolled(i2 % getRealCount(), f, i3);
    }

    @Override // defpackage.jcb
    public void onPageSelected(int i2) {
        if (getRealCount() == 0) {
            return;
        }
        int realPosition = getRealPosition(i2);
        this.currentPos = realPosition;
        switchToPoint(realPosition);
        jcb jcbVar = this.mOnPageChangeListener;
        if (jcbVar != null) {
            jcbVar.onPageSelected(this.currentPos);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(@NonNull View view, int i2) {
        super.onVisibilityChanged(view, i2);
        if (i2 == 0) {
            startAutoPlay();
        } else if (8 == i2 || 4 == i2) {
            onInvisibleToUser();
        }
    }

    public XBanner setAllowUserScrollable(boolean z) {
        this.mIsAllowUserScroll = z;
        XBannerViewPager xBannerViewPager = this.mViewPager;
        if (xBannerViewPager != null) {
            xBannerViewPager.setIsAllowUserScroll(z);
        }
        return this;
    }

    public XBanner setAutoPlayAble(boolean z) {
        this.mIsAutoPlay = z;
        stopAutoPlay();
        XBannerViewPager xBannerViewPager = this.mViewPager;
        if (xBannerViewPager != null && xBannerViewPager.getAdapter() != null) {
            this.mViewPager.getAdapter().notifyDataSetChanged();
        }
        return this;
    }

    public XBanner setAutoPlayTime(int i2) {
        this.mAutoPlayTime = i2;
        return this;
    }

    public void setBannerCurrentItem(int i2, boolean z) {
        if (this.mViewPager == null || this.mData == null) {
            return;
        }
        if (i2 > getRealCount() - 1) {
            return;
        }
        if (!this.mIsAutoPlay && !this.mIsHandLoop) {
            this.mViewPager.setCurrentItem(i2, z);
            return;
        }
        int currentItem = this.mViewPager.getCurrentItem();
        int realPosition = i2 - getRealPosition(currentItem);
        if (realPosition < 0) {
            for (int i3 = -1; i3 >= realPosition; i3--) {
                this.mViewPager.setCurrentItem(currentItem + i3, z);
            }
        } else if (realPosition > 0) {
            for (int i4 = 1; i4 <= realPosition; i4++) {
                this.mViewPager.setCurrentItem(currentItem + i4, z);
            }
        }
        startAutoPlay();
    }

    public void setBannerData(int i2, @NonNull List<? extends BaseBannerInfo> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        if (list.isEmpty()) {
            this.mIsAutoPlay = false;
            this.mIsClipChildrenMode = false;
        }
        if (!this.mIsClipChildrenModeLessThree && list.size() < 3) {
            this.mIsClipChildrenMode = false;
        }
        this.layoutResId = i2;
        this.mData = list;
        this.mIsOneImg = list.size() == 1;
        initPoints();
        initViewPager();
        if (list.isEmpty()) {
            setBannerPlaceholderDrawable();
        } else {
            removeBannerPlaceHolderDrawable();
        }
    }

    public XBanner setBannerPlaceholderImg(int i2, ImageView.ScaleType scaleType) {
        this.mScaleType = scaleType;
        this.mPlaceholderDrawableResId = i2;
        setBannerPlaceholderDrawable();
        return this;
    }

    public XBanner setCanClickSide(boolean z) {
        this.isCanClickSide = z;
        return this;
    }

    public XBanner setClipChildrenLeftRightMargin(int i2, int i3) {
        this.mClipChildrenLeftMargin = i2;
        this.mClipChildrenRightMargin = i3;
        return this;
    }

    public XBanner setCustomPageTransformer(kcb kcbVar) {
        XBannerViewPager xBannerViewPager;
        if (kcbVar != null && (xBannerViewPager = this.mViewPager) != null) {
            xBannerViewPager.setPageTransformer(true, kcbVar);
        }
        return this;
    }

    @Deprecated
    public void setData(int i2, @NonNull List<?> list, List<String> list2) {
        if (list == null) {
            list = new ArrayList<>();
        }
        if (list.isEmpty()) {
            this.mIsAutoPlay = false;
            this.mIsClipChildrenMode = false;
        }
        if (!this.mIsClipChildrenModeLessThree && list.size() < 3) {
            this.mIsClipChildrenMode = false;
        }
        this.layoutResId = i2;
        this.mData = list;
        this.mTipData = list2;
        this.mIsOneImg = list.size() == 1;
        initPoints();
        initViewPager();
        if (list.isEmpty()) {
            setBannerPlaceholderDrawable();
        } else {
            removeBannerPlaceHolderDrawable();
        }
    }

    public XBanner setHandLoop(boolean z) {
        this.mIsHandLoop = z;
        return this;
    }

    public XBanner setIsClipChildrenMode(boolean z) {
        this.mIsClipChildrenMode = z;
        return this;
    }

    public XBanner setIsClipChildrenModeLessThree(boolean z) {
        this.mIsClipChildrenModeLessThree = z;
        return this;
    }

    public XBanner setIsShowTips(boolean z) {
        this.mIsShowTips = z;
        return this;
    }

    public XBanner setOnItemClickListener(OnItemClickListener onItemClickListener) {
        this.mOnItemClickListener = onItemClickListener;
        return this;
    }

    public XBanner setOnPageChangeListener(jcb jcbVar) {
        this.mOnPageChangeListener = jcbVar;
        return this;
    }

    public XBanner setOverlapStyle(boolean z) {
        this.overlapStyle = z;
        if (z) {
            this.mTransformer = Transformer.OverLap;
        }
        return this;
    }

    public XBanner setPageChangeDuration(int i2) {
        XBannerViewPager xBannerViewPager = this.mViewPager;
        if (xBannerViewPager != null) {
            xBannerViewPager.setScrollDuration(i2);
        }
        return this;
    }

    public XBanner setPageTransformer(Transformer transformer) {
        this.mTransformer = transformer;
        if (this.mViewPager != null && transformer != null) {
            initViewPager();
        }
        return this;
    }

    public XBanner setPointContainerPosition(int i2) {
        if (12 == i2) {
            this.mPointContainerLp.addRule(12);
            return this;
        }
        if (10 == i2) {
            this.mPointContainerLp.addRule(10);
        }
        return this;
    }

    public XBanner setPointPosition(int i2) {
        if (1 == i2) {
            this.mPointRealContainerLp.addRule(14);
            return this;
        }
        if (i2 == 0) {
            this.mPointRealContainerLp.addRule(9);
            return this;
        }
        if (2 == i2) {
            this.mPointRealContainerLp.addRule(11);
        }
        return this;
    }

    public XBanner setPointsIsVisible(boolean z) {
        LinearLayout linearLayout = this.mPointRealContainerLl;
        if (linearLayout != null) {
            if (z) {
                linearLayout.setVisibility(0);
                return this;
            }
            linearLayout.setVisibility(8);
        }
        return this;
    }

    public void setReverseAutoScroll(boolean z) {
        this.isReverseAutoScroll = z;
    }

    public XBanner setShowIndicatorOnlyOne(boolean z) {
        this.mIsShowIndicatorOnlyOne = z;
        return this;
    }

    public XBanner setSlideScrollMode(int i2) {
        this.mSlideScrollMode = i2;
        XBannerViewPager xBannerViewPager = this.mViewPager;
        if (xBannerViewPager != null) {
            xBannerViewPager.setOverScrollMode(i2);
        }
        return this;
    }

    public XBanner setViewPagerMargin(int i2) {
        this.mViewPagerMargin = i2;
        XBannerViewPager xBannerViewPager = this.mViewPager;
        if (xBannerViewPager != null) {
            xBannerViewPager.setPageMargin(XBannerUtils.dp2px(getContext(), i2));
        }
        return this;
    }

    @Deprecated
    public void setmAdapter(XBannerAdapter xBannerAdapter) {
        this.mAdapter = xBannerAdapter;
    }

    public void startAutoPlay() {
        stopAutoPlay();
        if (this.mIsAutoPlay) {
            postDelayed(this.mAutoSwitchTask, this.mAutoPlayTime);
        }
    }

    public void stopAutoPlay() {
        AutoSwitchTask autoSwitchTask = this.mAutoSwitchTask;
        if (autoSwitchTask != null) {
            removeCallbacks(autoSwitchTask);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class XBannerPageAdapter extends PagerAdapter {
        private XBannerPageAdapter() {
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void destroyItem(@NonNull ViewGroup viewGroup, int i2, @NonNull Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public void finishUpdate(@NonNull ViewGroup viewGroup) {
            super.finishUpdate(viewGroup);
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public int getCount() {
            if (XBanner.this.mIsAutoPlay || XBanner.this.mIsHandLoop) {
                return Integer.MAX_VALUE;
            }
            return XBanner.this.getRealCount();
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        @NonNull
        public Object instantiateItem(@NonNull ViewGroup viewGroup, int i2) {
            View view;
            if (XBanner.this.getRealCount() == 0) {
                return null;
            }
            final int realPosition = XBanner.this.getRealPosition(i2);
            HolderCreator holderCreator = XBanner.this.holderCreator;
            XBanner xBanner = XBanner.this;
            if (holderCreator == null) {
                view = LayoutInflater.from(xBanner.getContext()).inflate(XBanner.this.layoutResId, viewGroup, false);
                if (XBanner.this.mOnItemClickListener != null && !XBanner.this.mData.isEmpty()) {
                    view.setOnClickListener(new OnDoubleClickListener() { // from class: com.newleaf.app.android.victor.xbanner.XBanner.XBannerPageAdapter.1
                        @Override // com.newleaf.app.android.victor.xbanner.listener.OnDoubleClickListener
                        public void onNoDoubleClick(View view2) {
                            if (XBanner.this.isCanClickSide) {
                                XBanner.this.setBannerCurrentItem(realPosition, true);
                            }
                            OnItemClickListener onItemClickListener = XBanner.this.mOnItemClickListener;
                            XBanner xBanner2 = XBanner.this;
                            onItemClickListener.onItemClick(xBanner2, xBanner2.mData.get(realPosition), view2, realPosition);
                        }
                    });
                }
                if (XBanner.this.mAdapter != null && !XBanner.this.mData.isEmpty()) {
                    XBannerAdapter xBannerAdapter = XBanner.this.mAdapter;
                    XBanner xBanner2 = XBanner.this;
                    xBannerAdapter.loadBanner(xBanner2, xBanner2.mData.get(realPosition), view, realPosition);
                }
            } else {
                view = xBanner.getView(viewGroup, realPosition);
            }
            viewGroup.addView(view);
            return view;
        }

        @Override // androidx.viewpager.widget.PagerAdapter
        public boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
            return view == obj;
        }

        public /* synthetic */ XBannerPageAdapter(XBanner xBanner, int i2) {
            this();
        }
    }

    public XBanner setBannerPlaceholderImg(Bitmap bitmap, ImageView.ScaleType scaleType) {
        this.mScaleType = scaleType;
        this.mPlaceholderBitmap = bitmap;
        setBannerPlaceholderDrawable();
        return this;
    }

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public static class AutoSwitchTask implements Runnable {
        private final WeakReference<XBanner> mXBanner;

        private AutoSwitchTask(XBanner xBanner) {
            this.mXBanner = new WeakReference<>(xBanner);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                XBanner xBanner = this.mXBanner.get();
                if (xBanner != null) {
                    if (xBanner.mViewPager != null) {
                        int currentItem = xBanner.mViewPager.getCurrentItem();
                        xBanner.mViewPager.setCurrentItem(xBanner.isReverseAutoScroll() ? currentItem - 1 : currentItem + 1);
                    }
                    xBanner.startAutoPlay();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        public /* synthetic */ AutoSwitchTask(XBanner xBanner, int i2) {
            this(xBanner);
        }
    }

    public void setBannerData(@NonNull List<? extends BaseBannerInfo> list, HolderCreator holderCreator) {
        this.holderCreator = holderCreator;
        if (list == null) {
            list = new ArrayList<>();
        }
        if (list.isEmpty()) {
            this.mIsAutoPlay = false;
            this.mIsClipChildrenMode = false;
        }
        if (!this.mIsClipChildrenModeLessThree && list.size() < 3) {
            this.mIsClipChildrenMode = false;
        }
        this.mData = list;
        this.mIsOneImg = list.size() == 1;
        initPoints();
        initViewPager();
        if (!list.isEmpty()) {
            removeBannerPlaceHolderDrawable();
        } else {
            setBannerPlaceholderDrawable();
        }
    }

    public XBanner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public XBanner(Context context) {
        this(context, null);
    }

    public void setBannerCurrentItem(int i2) {
        setBannerCurrentItem(i2, false);
    }
}
