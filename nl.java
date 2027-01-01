package defpackage;

import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.views.debuggingoverlay.DebuggingOverlayManager;
import com.facebook.react.views.drawer.ReactDrawerLayoutManager;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import com.facebook.react.views.swiperefresh.SwipeRefreshLayoutManager;
import com.facebook.react.views.switchview.ReactSwitchManager;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.tapjoy.TJAdUnitConstants;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class nl extends ve {
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ nl(BaseViewManager baseViewManager, int i2) {
        super(baseViewManager);
        this.c = i2;
    }

    @Override // defpackage.ve, defpackage.iab
    /* JADX INFO: renamed from: e */
    public void r(View view, String str, ReadableArray readableArray) {
        switch (this.c) {
            case 0:
                BaseViewManager baseViewManager = (BaseViewManager) this.b;
                str.getClass();
                if (str.equals(ReactDrawerLayoutManager.COMMAND_CLOSE_DRAWER)) {
                    ((ReactDrawerLayoutManager) baseViewManager).closeDrawer(view);
                    break;
                } else if (str.equals(ReactDrawerLayoutManager.COMMAND_OPEN_DRAWER)) {
                    ((ReactDrawerLayoutManager) baseViewManager).openDrawer(view);
                    break;
                }
                break;
            case 1:
            default:
                super.r(view, str, readableArray);
                break;
            case 2:
                str.getClass();
                if (str.equals("setNativeRefreshing")) {
                    ((SwipeRefreshLayoutManager) ((BaseViewManager) this.b)).setNativeRefreshing(view, readableArray.getBoolean(0));
                    break;
                }
                break;
            case 3:
                str.getClass();
                if (str.equals("setNativeValue")) {
                    ((ReactSwitchManager) ((BaseViewManager) this.b)).setNativeValue(view, readableArray.getBoolean(0));
                    break;
                }
                break;
            case 4:
                BaseViewManager baseViewManager2 = (BaseViewManager) this.b;
                str.getClass();
                switch (str) {
                    case "clearElementsHighlights":
                        ((DebuggingOverlayManager) baseViewManager2).clearElementsHighlights(view);
                        break;
                    case "highlightTraceUpdates":
                        ((DebuggingOverlayManager) baseViewManager2).highlightTraceUpdates(view, readableArray.getArray(0));
                        break;
                    case "highlightElements":
                        ((DebuggingOverlayManager) baseViewManager2).highlightElements(view, readableArray.getArray(0));
                        break;
                }
                break;
            case 5:
                BaseViewManager baseViewManager3 = (BaseViewManager) this.b;
                str.getClass();
                switch (str.hashCode()) {
                    case -934426579:
                        if (!str.equals(CampaignEx.JSON_NATIVE_VIDEO_RESUME)) {
                        }
                        break;
                    case 3443508:
                        if (!str.equals("play")) {
                        }
                        break;
                    case 106440182:
                        if (!str.equals(CampaignEx.JSON_NATIVE_VIDEO_PAUSE)) {
                        }
                        break;
                    case 108404047:
                        if (!str.equals("reset")) {
                        }
                        break;
                    default:
                        break;
                }
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Switch insn not found in header
                    	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                    	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:295)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:274)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                    */
                /*
                    Method dump skipped, instruction units count: 340
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: defpackage.nl.r(android.view.View, java.lang.String, com.facebook.react.bridge.ReadableArray):void");
            }

            @Override // defpackage.ve, defpackage.iab
            public void n(View view, String str, Object obj) {
                switch (this.c) {
                    case 0:
                        BaseViewManager baseViewManager = (BaseViewManager) this.b;
                        str.getClass();
                        switch (str) {
                            case "statusBarBackgroundColor":
                                ((ReactDrawerLayoutManager) baseViewManager).setStatusBarBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                                break;
                            case "drawerBackgroundColor":
                                ((ReactDrawerLayoutManager) baseViewManager).setDrawerBackgroundColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                                break;
                            case "keyboardDismissMode":
                                ((ReactDrawerLayoutManager) baseViewManager).setKeyboardDismissMode(view, (String) obj);
                                break;
                            case "drawerWidth":
                                ((ReactDrawerLayoutManager) baseViewManager).setDrawerWidth(view, obj != null ? Float.valueOf(((Double) obj).floatValue()) : null);
                                break;
                            case "drawerPosition":
                                ((ReactDrawerLayoutManager) baseViewManager).setDrawerPosition(view, (String) obj);
                                break;
                            case "drawerLockMode":
                                ((ReactDrawerLayoutManager) baseViewManager).setDrawerLockMode(view, (String) obj);
                                break;
                            default:
                                super.n(view, str, obj);
                                break;
                        }
                        break;
                    case 1:
                        BaseViewManager baseViewManager2 = (BaseViewManager) this.b;
                        str.getClass();
                        switch (str) {
                            case "progress":
                                ((ReactProgressBarViewManager) baseViewManager2).setProgress(view, obj != null ? ((Double) obj).doubleValue() : 0.0d);
                                break;
                            case "testID":
                                ((ReactProgressBarViewManager) baseViewManager2).setTestID(view, obj != null ? (String) obj : "");
                                break;
                            case "typeAttr":
                                ((ReactProgressBarViewManager) baseViewManager2).setTypeAttr(view, obj != null ? (String) obj : null);
                                break;
                            case "color":
                                ((ReactProgressBarViewManager) baseViewManager2).setColor(view, ColorPropConverter.getColor(obj, view.getContext()));
                                break;
                            case "indeterminate":
                                ((ReactProgressBarViewManager) baseViewManager2).setIndeterminate(view, obj != null ? ((Boolean) obj).booleanValue() : false);
                                break;
                            case "animating":
                                ((ReactProgressBarViewManager) baseViewManager2).setAnimating(view, obj != null ? ((Boolean) obj).booleanValue() : true);
                                break;
                            case "styleAttr":
                                ((ReactProgressBarViewManager) baseViewManager2).setStyleAttr(view, obj != null ? (String) obj : null);
                                break;
                            default:
                                super.n(view, str, obj);
                                break;
                        }
                        break;
                    case 2:
                        BaseViewManager baseViewManager3 = (BaseViewManager) this.b;
                        str.getClass();
                        switch (str.hashCode()) {
                            case -1609594047:
                                if (!str.equals(TJAdUnitConstants.String.ENABLED)) {
                                }
                                break;
                            case -1354842768:
                                if (!str.equals("colors")) {
                                }
                                break;
                            case -885150488:
                                if (!str.equals("progressBackgroundColor")) {
                                }
                                break;
                            case -416037467:
                                if (!str.equals("progressViewOffset")) {
                                }
                                break;
                            case -321826009:
                                if (!str.equals("refreshing")) {
                                }
                                break;
                            case 3530753:
                                if (!str.equals(TJAdUnitConstants.String.SIZE)) {
                                }
                                break;
                            default:
                                break;
                        }
                        /*  JADX ERROR: Method code generation error
                            java.lang.NullPointerException: Switch insn not found in header
                            	at java.base/java.util.Objects.requireNonNull(Objects.java:259)
                            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:246)
                            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                            	at jadx.core.codegen.RegionGen.makeSwitch(RegionGen.java:267)
                            	at jadx.core.dex.regions.SwitchRegion.generate(SwitchRegion.java:90)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.dex.regions.Region.generate(Region.java:35)
                            	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                            	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:295)
                            	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:274)
                            	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                            	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                            	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                            	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                            	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
                            	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                            	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                            */
                        /*
                            Method dump skipped, instruction units count: 2192
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: defpackage.nl.n(android.view.View, java.lang.String, java.lang.Object):void");
                    }
                }
