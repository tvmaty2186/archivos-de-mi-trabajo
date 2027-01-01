package com.facebook.react.internal.featureflags;

import com.facebook.soloader.SoLoader;
import defpackage.ox2;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
@ox2
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\bA\n\u0002\u0010\u0006\n\u0002\b\u0019\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 J\t\u0010\u0006\u001a\u00020\u0005H\u0087 J\t\u0010\u0007\u001a\u00020\u0005H\u0087 J\t\u0010\b\u001a\u00020\u0005H\u0087 J\t\u0010\t\u001a\u00020\u0005H\u0087 J\t\u0010\n\u001a\u00020\u0005H\u0087 J\t\u0010\u000b\u001a\u00020\u0005H\u0087 J\t\u0010\f\u001a\u00020\u0005H\u0087 J\t\u0010\r\u001a\u00020\u0005H\u0087 J\t\u0010\u000e\u001a\u00020\u0005H\u0087 J\t\u0010\u000f\u001a\u00020\u0005H\u0087 J\t\u0010\u0010\u001a\u00020\u0005H\u0087 J\t\u0010\u0011\u001a\u00020\u0005H\u0087 J\t\u0010\u0012\u001a\u00020\u0005H\u0087 J\t\u0010\u0013\u001a\u00020\u0005H\u0087 J\t\u0010\u0014\u001a\u00020\u0005H\u0087 J\t\u0010\u0015\u001a\u00020\u0005H\u0087 J\t\u0010\u0016\u001a\u00020\u0005H\u0087 J\t\u0010\u0017\u001a\u00020\u0005H\u0087 J\t\u0010\u0018\u001a\u00020\u0005H\u0087 J\t\u0010\u0019\u001a\u00020\u0005H\u0087 J\t\u0010\u001a\u001a\u00020\u0005H\u0087 J\t\u0010\u001b\u001a\u00020\u0005H\u0087 J\t\u0010\u001c\u001a\u00020\u0005H\u0087 J\t\u0010\u001d\u001a\u00020\u0005H\u0087 J\t\u0010\u001e\u001a\u00020\u0005H\u0087 J\t\u0010\u001f\u001a\u00020\u0005H\u0087 J\t\u0010 \u001a\u00020\u0005H\u0087 J\t\u0010!\u001a\u00020\u0005H\u0087 J\t\u0010\"\u001a\u00020\u0005H\u0087 J\t\u0010#\u001a\u00020\u0005H\u0087 J\t\u0010$\u001a\u00020\u0005H\u0087 J\t\u0010%\u001a\u00020\u0005H\u0087 J\t\u0010&\u001a\u00020\u0005H\u0087 J\t\u0010'\u001a\u00020\u0005H\u0087 J\t\u0010(\u001a\u00020\u0005H\u0087 J\t\u0010)\u001a\u00020\u0005H\u0087 J\t\u0010*\u001a\u00020\u0005H\u0087 J\t\u0010+\u001a\u00020\u0005H\u0087 J\t\u0010,\u001a\u00020\u0005H\u0087 J\t\u0010-\u001a\u00020\u0005H\u0087 J\t\u0010.\u001a\u00020\u0005H\u0087 J\t\u0010/\u001a\u00020\u0005H\u0087 J\t\u00100\u001a\u00020\u0005H\u0087 J\t\u00101\u001a\u00020\u0005H\u0087 J\t\u00102\u001a\u00020\u0005H\u0087 J\t\u00103\u001a\u00020\u0005H\u0087 J\t\u00104\u001a\u00020\u0005H\u0087 J\t\u00105\u001a\u00020\u0005H\u0087 J\t\u00106\u001a\u00020\u0005H\u0087 J\t\u00107\u001a\u00020\u0005H\u0087 J\t\u00108\u001a\u00020\u0005H\u0087 J\t\u00109\u001a\u00020\u0005H\u0087 J\t\u0010:\u001a\u00020\u0005H\u0087 J\t\u0010;\u001a\u00020\u0005H\u0087 J\t\u0010<\u001a\u00020\u0005H\u0087 J\t\u0010=\u001a\u00020\u0005H\u0087 J\t\u0010>\u001a\u00020\u0005H\u0087 J\t\u0010?\u001a\u00020\u0005H\u0087 J\t\u0010@\u001a\u00020\u0005H\u0087 J\t\u0010A\u001a\u00020\u0005H\u0087 J\t\u0010B\u001a\u00020\u0005H\u0087 J\t\u0010C\u001a\u00020\u0005H\u0087 J\t\u0010D\u001a\u00020\u0005H\u0087 J\t\u0010E\u001a\u00020\u0005H\u0087 J\t\u0010F\u001a\u00020GH\u0087 J\t\u0010H\u001a\u00020\u0005H\u0087 J\t\u0010I\u001a\u00020\u0005H\u0087 J\t\u0010J\u001a\u00020\u0005H\u0087 J\t\u0010K\u001a\u00020\u0005H\u0087 J\t\u0010L\u001a\u00020\u0005H\u0087 J\t\u0010M\u001a\u00020\u0005H\u0087 J\t\u0010N\u001a\u00020\u0005H\u0087 J\t\u0010O\u001a\u00020\u0005H\u0087 J\t\u0010P\u001a\u00020\u0005H\u0087 J\t\u0010Q\u001a\u00020\u0005H\u0087 J\t\u0010R\u001a\u00020\u0005H\u0087 J\t\u0010S\u001a\u00020\u0005H\u0087 J\t\u0010T\u001a\u00020\u0005H\u0087 J\t\u0010U\u001a\u00020\u0005H\u0087 J\t\u0010V\u001a\u00020\u0005H\u0087 J\t\u0010W\u001a\u00020\u0005H\u0087 J\t\u0010X\u001a\u00020\u0005H\u0087 J\t\u0010Y\u001a\u00020\u0005H\u0087 J\t\u0010Z\u001a\u00020\u0005H\u0087 J\t\u0010[\u001a\u00020\u0005H\u0087 J\t\u0010\\\u001a\u00020\u0005H\u0087 J\t\u0010]\u001a\u00020GH\u0087 J\t\u0010^\u001a\u00020GH\u0087 J\t\u0010_\u001a\u00020GH\u0087 J\u0011\u0010`\u001a\u00020a2\u0006\u0010b\u001a\u00020\u0001H\u0087 J\t\u0010c\u001a\u00020aH\u0087 J\u0013\u0010d\u001a\u0004\u0018\u00010e2\u0006\u0010b\u001a\u00020\u0001H\u0087 ¨\u0006f"}, d2 = {"Lcom/facebook/react/internal/featureflags/ReactNativeFeatureFlagsCxxInterop;", "", "<init>", "()V", "commonTestFlag", "", "cdpInteractionMetricsEnabled", "cxxNativeAnimatedEnabled", "cxxNativeAnimatedRemoveJsSync", "disableEarlyViewCommandExecution", "disableFabricCommitInCXXAnimated", "disableMountItemReorderingAndroid", "disableOldAndroidAttachmentMetricsWorkarounds", "disableTextLayoutManagerCacheAndroid", "enableAccessibilityOrder", "enableAccumulatedUpdatesInRawPropsAndroid", "enableAndroidLinearText", "enableAndroidTextMeasurementOptimizations", "enableBridgelessArchitecture", "enableCppPropsIteratorSetter", "enableCustomFocusSearchOnClippedElementsAndroid", "enableDestroyShadowTreeRevisionAsync", "enableDoubleMeasurementFixAndroid", "enableEagerMainQueueModulesOnIOS", "enableEagerRootViewAttachment", "enableFabricLogs", "enableFabricRenderer", "enableFontScaleChangesUpdatingLayout", "enableIOSTextBaselineOffsetPerLine", "enableIOSViewClipToPaddingBox", "enableImagePrefetchingAndroid", "enableImagePrefetchingOnUiThreadAndroid", "enableImmediateUpdateModeForContentOffsetChanges", "enableImperativeFocus", "enableInteropViewManagerClassLookUpOptimizationIOS", "enableIntersectionObserverByDefault", "enableKeyEvents", "enableLayoutAnimationsOnAndroid", "enableLayoutAnimationsOnIOS", "enableMainQueueCoordinatorOnIOS", "enableModuleArgumentNSNullConversionIOS", "enableMutationObserverByDefault", "enableNativeCSSParsing", "enableNetworkEventReporting", "enablePreparedTextLayout", "enablePropsUpdateReconciliationAndroid", "enableResourceTimingAPI", "enableSwiftUIBasedFilters", "enableViewCulling", "enableViewRecycling", "enableViewRecyclingForImage", "enableViewRecyclingForScrollView", "enableViewRecyclingForText", "enableViewRecyclingForView", "enableVirtualViewClippingWithoutScrollViewClipping", "enableVirtualViewContainerStateExperimental", "enableVirtualViewDebugFeatures", "enableVirtualViewRenderState", "enableVirtualViewWindowFocusDetection", "enableWebPerformanceAPIsByDefault", "fixMappingOfEventPrioritiesBetweenFabricAndReact", "fuseboxAssertSingleHostState", "fuseboxEnabledRelease", "fuseboxFrameRecordingEnabled", "fuseboxNetworkInspectionEnabled", "fuseboxScreenshotCaptureEnabled", "hideOffscreenVirtualViewsOnIOS", "overrideBySynchronousMountPropsAtMountingAndroid", "perfIssuesEnabled", "perfMonitorV2Enabled", "preparedTextCacheSize", "", "preventShadowTreeCommitExhaustion", "redBoxV2Android", "redBoxV2IOS", "shouldPressibilityUseW3CPointerEventsForHover", "shouldTriggerResponderTransferOnScrollAndroid", "skipActivityIdentityAssertionOnHostPause", "sweepActiveTouchOnChildNativeGesturesAndroid", "traceTurboModulePromiseRejectionsOnAndroid", "updateRuntimeShadowNodeReferencesOnCommit", "useAlwaysAvailableJSErrorHandling", "useFabricInterop", "useNativeEqualsInNativeReadableArrayAndroid", "useNativeTransformHelperAndroid", "useNativeViewConfigsInBridgelessMode", "useOptimizedEventBatchingOnAndroid", "useRawPropsJsiValue", "useShadowNodeStateOnClone", "useSharedAnimatedBackend", "useTraitHiddenOnAndroid", "useTurboModuleInterop", "useTurboModules", "viewCullingOutsetRatio", "virtualViewHysteresisRatio", "virtualViewPrerenderRatio", "override", "", "provider", "dangerouslyReset", "dangerouslyForceOverride", "", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ReactNativeFeatureFlagsCxxInterop {
    static {
        new ReactNativeFeatureFlagsCxxInterop();
        SoLoader.i("react_featureflagsjni");
    }

    private ReactNativeFeatureFlagsCxxInterop() {
    }

    @ox2
    public static final native boolean cdpInteractionMetricsEnabled();

    @ox2
    public static final native boolean commonTestFlag();

    @ox2
    public static final native boolean cxxNativeAnimatedEnabled();

    @ox2
    public static final native boolean cxxNativeAnimatedRemoveJsSync();

    @ox2
    @Nullable
    public static final native String dangerouslyForceOverride(@NotNull Object provider);

    @ox2
    public static final native void dangerouslyReset();

    @ox2
    public static final native boolean disableEarlyViewCommandExecution();

    @ox2
    public static final native boolean disableFabricCommitInCXXAnimated();

    @ox2
    public static final native boolean disableMountItemReorderingAndroid();

    @ox2
    public static final native boolean disableOldAndroidAttachmentMetricsWorkarounds();

    @ox2
    public static final native boolean disableTextLayoutManagerCacheAndroid();

    @ox2
    public static final native boolean enableAccessibilityOrder();

    @ox2
    public static final native boolean enableAccumulatedUpdatesInRawPropsAndroid();

    @ox2
    public static final native boolean enableAndroidLinearText();

    @ox2
    public static final native boolean enableAndroidTextMeasurementOptimizations();

    @ox2
    public static final native boolean enableBridgelessArchitecture();

    @ox2
    public static final native boolean enableCppPropsIteratorSetter();

    @ox2
    public static final native boolean enableCustomFocusSearchOnClippedElementsAndroid();

    @ox2
    public static final native boolean enableDestroyShadowTreeRevisionAsync();

    @ox2
    public static final native boolean enableDoubleMeasurementFixAndroid();

    @ox2
    public static final native boolean enableEagerMainQueueModulesOnIOS();

    @ox2
    public static final native boolean enableEagerRootViewAttachment();

    @ox2
    public static final native boolean enableFabricLogs();

    @ox2
    public static final native boolean enableFabricRenderer();

    @ox2
    public static final native boolean enableFontScaleChangesUpdatingLayout();

    @ox2
    public static final native boolean enableIOSTextBaselineOffsetPerLine();

    @ox2
    public static final native boolean enableIOSViewClipToPaddingBox();

    @ox2
    public static final native boolean enableImagePrefetchingAndroid();

    @ox2
    public static final native boolean enableImagePrefetchingOnUiThreadAndroid();

    @ox2
    public static final native boolean enableImmediateUpdateModeForContentOffsetChanges();

    @ox2
    public static final native boolean enableImperativeFocus();

    @ox2
    public static final native boolean enableInteropViewManagerClassLookUpOptimizationIOS();

    @ox2
    public static final native boolean enableIntersectionObserverByDefault();

    @ox2
    public static final native boolean enableKeyEvents();

    @ox2
    public static final native boolean enableLayoutAnimationsOnAndroid();

    @ox2
    public static final native boolean enableLayoutAnimationsOnIOS();

    @ox2
    public static final native boolean enableMainQueueCoordinatorOnIOS();

    @ox2
    public static final native boolean enableModuleArgumentNSNullConversionIOS();

    @ox2
    public static final native boolean enableMutationObserverByDefault();

    @ox2
    public static final native boolean enableNativeCSSParsing();

    @ox2
    public static final native boolean enableNetworkEventReporting();

    @ox2
    public static final native boolean enablePreparedTextLayout();

    @ox2
    public static final native boolean enablePropsUpdateReconciliationAndroid();

    @ox2
    public static final native boolean enableResourceTimingAPI();

    @ox2
    public static final native boolean enableSwiftUIBasedFilters();

    @ox2
    public static final native boolean enableViewCulling();

    @ox2
    public static final native boolean enableViewRecycling();

    @ox2
    public static final native boolean enableViewRecyclingForImage();

    @ox2
    public static final native boolean enableViewRecyclingForScrollView();

    @ox2
    public static final native boolean enableViewRecyclingForText();

    @ox2
    public static final native boolean enableViewRecyclingForView();

    @ox2
    public static final native boolean enableVirtualViewClippingWithoutScrollViewClipping();

    @ox2
    public static final native boolean enableVirtualViewContainerStateExperimental();

    @ox2
    public static final native boolean enableVirtualViewDebugFeatures();

    @ox2
    public static final native boolean enableVirtualViewRenderState();

    @ox2
    public static final native boolean enableVirtualViewWindowFocusDetection();

    @ox2
    public static final native boolean enableWebPerformanceAPIsByDefault();

    @ox2
    public static final native boolean fixMappingOfEventPrioritiesBetweenFabricAndReact();

    @ox2
    public static final native boolean fuseboxAssertSingleHostState();

    @ox2
    public static final native boolean fuseboxEnabledRelease();

    @ox2
    public static final native boolean fuseboxFrameRecordingEnabled();

    @ox2
    public static final native boolean fuseboxNetworkInspectionEnabled();

    @ox2
    public static final native boolean fuseboxScreenshotCaptureEnabled();

    @ox2
    public static final native boolean hideOffscreenVirtualViewsOnIOS();

    @ox2
    public static final native void override(@NotNull Object provider);

    @ox2
    public static final native boolean overrideBySynchronousMountPropsAtMountingAndroid();

    @ox2
    public static final native boolean perfIssuesEnabled();

    @ox2
    public static final native boolean perfMonitorV2Enabled();

    @ox2
    public static final native double preparedTextCacheSize();

    @ox2
    public static final native boolean preventShadowTreeCommitExhaustion();

    @ox2
    public static final native boolean redBoxV2Android();

    @ox2
    public static final native boolean redBoxV2IOS();

    @ox2
    public static final native boolean shouldPressibilityUseW3CPointerEventsForHover();

    @ox2
    public static final native boolean shouldTriggerResponderTransferOnScrollAndroid();

    @ox2
    public static final native boolean skipActivityIdentityAssertionOnHostPause();

    @ox2
    public static final native boolean sweepActiveTouchOnChildNativeGesturesAndroid();

    @ox2
    public static final native boolean traceTurboModulePromiseRejectionsOnAndroid();

    @ox2
    public static final native boolean updateRuntimeShadowNodeReferencesOnCommit();

    @ox2
    public static final native boolean useAlwaysAvailableJSErrorHandling();

    @ox2
    public static final native boolean useFabricInterop();

    @ox2
    public static final native boolean useNativeEqualsInNativeReadableArrayAndroid();

    @ox2
    public static final native boolean useNativeTransformHelperAndroid();

    @ox2
    public static final native boolean useNativeViewConfigsInBridgelessMode();

    @ox2
    public static final native boolean useOptimizedEventBatchingOnAndroid();

    @ox2
    public static final native boolean useRawPropsJsiValue();

    @ox2
    public static final native boolean useShadowNodeStateOnClone();

    @ox2
    public static final native boolean useSharedAnimatedBackend();

    @ox2
    public static final native boolean useTraitHiddenOnAndroid();

    @ox2
    public static final native boolean useTurboModuleInterop();

    @ox2
    public static final native boolean useTurboModules();

    @ox2
    public static final native double viewCullingOutsetRatio();

    @ox2
    public static final native double virtualViewHysteresisRatio();

    @ox2
    public static final native double virtualViewPrerenderRatio();
}
