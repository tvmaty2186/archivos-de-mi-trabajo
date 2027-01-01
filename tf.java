package defpackage;

import io.bidmachine.EngagedClickTrackingObjectImpl;
import io.bidmachine.protobuf.rendering.Rendering;
import io.bidmachine.protobuf.rendering.RenderingFeature;
import io.bidmachine.protobuf.rendering.WatermarkAlgorithm;
import io.bidmachine.protobuf.rendering.WatermarkConfiguration;
import io.bidmachine.protobuf.rendering.WatermarkLocation;
import io.bidmachine.protobuf.rendering.WatermarkPayloadType;
import io.bidmachine.protobuf.sdk.ViewabilityConfiguration;
import io.bidmachine.rendering.model.CacheType;
import io.bidmachine.rendering.model.EventType;
import io.bidmachine.rendering.model.GradientDirection;
import io.bidmachine.rendering.model.GradientType;
import io.bidmachine.rendering.model.Orientation;
import io.bidmachine.rendering.model.ScaleType;
import io.bidmachine.rendering.model.WatermarkParams$Algorithm;
import io.bidmachine.rendering.model.WatermarkParams$Location;
import io.bidmachine.util.visibilitytracking.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class tf extends d12 {
    public final nd q;
    public final ew1 r;
    public final EngagedClickTrackingObjectImpl s;

    /* JADX WARN: Code duplicated, block: B:154:0x034c  */
    /* JADX WARN: Code duplicated, block: B:158:0x0378  */
    /* JADX WARN: Code duplicated, block: B:167:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:16:0x004a  */
    /* JADX WARN: Code duplicated, block: B:173:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:174:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:179:0x03d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x03c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:182:0x03e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:193:0x036e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x016f  */
    /* JADX WARN: Code duplicated, block: B:89:0x0182  */
    /* JADX WARN: Code duplicated, block: B:92:0x0191  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a1  */
    public tf(ld ldVar, ora oraVar) {
        WatermarkParams$Location watermarkParams$Location;
        wj1 wj1Var;
        Orientation orientation;
        final int i2;
        CacheType cacheType;
        ArrayList arrayList;
        int size;
        od odVar;
        CacheType cacheType2;
        CacheType cacheType3;
        Rendering.Phase phase;
        od odVar2;
        od odVar3;
        HashMap map;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        Iterator it;
        ArrayList arrayList6;
        yc3 yc3Var;
        EventType eventType;
        ldVar.getClass();
        nd ndVar = null;
        Object objK = ldVar.k("creativeProfileInfo", null);
        this.r = objK instanceof ew1 ? (ew1) objK : null;
        this.s = oraVar != null ? new EngagedClickTrackingObjectImpl(oraVar) : null;
        Object objK2 = ldVar.k("rendering_configuration", null);
        if (!(objK2 instanceof Rendering) || objK2 == Rendering.getDefaultInstance()) {
            ndVar = null;
        } else {
            Rendering rendering = (Rendering) objK2;
            a aVar = (a) a.a.getValue();
            WatermarkConfiguration watermarkConfiguration = rendering.getWatermarkConfiguration();
            final int i3 = 1;
            if (watermarkConfiguration != null) {
                WatermarkAlgorithm algorithm = watermarkConfiguration.getAlgorithm();
                if ((algorithm == null ? -1 : sf.$EnumSwitchMapping$1[algorithm.ordinal()]) == 1) {
                    WatermarkParams$Algorithm watermarkParams$Algorithm = WatermarkParams$Algorithm.RGB_STRIP;
                    WatermarkPayloadType payloadType = watermarkConfiguration.getPayloadType();
                    String strP = (payloadType == null ? -1 : sf.$EnumSwitchMapping$2[payloadType.ordinal()]) == 1 ? ldVar.p("bidId") : ldVar.p("creativeId");
                    strP = strP == null ? "" : strP;
                    Integer numF = x20.F(watermarkConfiguration.getBaseColorRgb());
                    int iIntValue = numF != null ? numF.intValue() : -16777216;
                    WatermarkLocation location = watermarkConfiguration.getLocation();
                    switch (location == null ? -1 : sf.$EnumSwitchMapping$3[location.ordinal()]) {
                        case 1:
                            watermarkParams$Location = WatermarkParams$Location.TOP_LEFT;
                            break;
                        case 2:
                            watermarkParams$Location = WatermarkParams$Location.TOP_CENTER;
                            break;
                        case 3:
                            watermarkParams$Location = WatermarkParams$Location.TOP_RIGHT;
                            break;
                        case 4:
                            watermarkParams$Location = WatermarkParams$Location.BOTTOM_LEFT;
                            break;
                        case 5:
                            watermarkParams$Location = WatermarkParams$Location.BOTTOM_CENTER;
                            break;
                        case 6:
                            watermarkParams$Location = WatermarkParams$Location.BOTTOM_RIGHT;
                            break;
                        default:
                            watermarkParams$Location = WatermarkParams$Location.BOTTOM_LEFT;
                            break;
                    }
                    wj1Var = new wj1(watermarkParams$Algorithm, strP, iIntValue, watermarkParams$Location);
                } else {
                    wj1Var = null;
                }
            } else {
                wj1Var = null;
            }
            aVar.getClass();
            ViewabilityConfiguration viewabilityConfiguration = rendering.getViewabilityConfiguration();
            viewabilityConfiguration.getClass();
            fq fqVarD0 = jr0.d0(viewabilityConfiguration);
            if (fqVarD0 == null) {
                az5.e(new de(1));
            } else {
                LinkedList linkedList = new LinkedList();
                HashMap map2 = new HashMap();
                final Rendering.Orientation orientation2 = rendering.getOrientation();
                final int i4 = 0;
                if (orientation2 == null) {
                    orientation = null;
                } else {
                    int i5 = wf.$EnumSwitchMapping$0[orientation2.ordinal()];
                    if (i5 == 1) {
                        orientation = Orientation.Portrait;
                    } else if (i5 != 2) {
                        if (i5 != 3) {
                            if (i5 == 4 || i5 == 5) {
                                az5.a(new kq5() { // from class: vf
                                    @Override // defpackage.kq5
                                    public final Object get() {
                                        int i6 = i3;
                                        Rendering.Orientation orientation3 = orientation2;
                                        switch (i6) {
                                            case 0:
                                                return "Unsupported Orientation - " + orientation3.name();
                                            default:
                                                return "Unsupported Orientation - " + orientation3.name();
                                        }
                                    }
                                });
                            } else {
                                az5.e(new kq5() { // from class: vf
                                    @Override // defpackage.kq5
                                    public final Object get() {
                                        int i6 = i4;
                                        Rendering.Orientation orientation3 = orientation2;
                                        switch (i6) {
                                            case 0:
                                                return "Unsupported Orientation - " + orientation3.name();
                                            default:
                                                return "Unsupported Orientation - " + orientation3.name();
                                        }
                                    }
                                });
                            }
                        }
                        orientation = null;
                    } else {
                        orientation = Orientation.Landscape;
                    }
                }
                ib0 ib0VarV = V(rendering.getBackground());
                Map<String, String> customParamsMap = rendering.getCustomParamsMap();
                map2.clear();
                if (customParamsMap != null) {
                    map2.putAll(customParamsMap);
                }
                final Rendering.CacheType cacheType4 = rendering.getCacheType();
                if (cacheType4 == null) {
                    i2 = 0;
                } else {
                    int i6 = wf.$EnumSwitchMapping$1[cacheType4.ordinal()];
                    if (i6 == 1) {
                        i2 = 0;
                        cacheType = CacheType.FullLoad;
                    } else if (i6 == 2) {
                        i2 = 0;
                        cacheType = CacheType.PartialLoad;
                    } else if (i6 == 3) {
                        i2 = 0;
                        cacheType = CacheType.StreamLoad;
                    } else if (i6 == 4 || i6 == 5) {
                        i2 = 0;
                        az5.a(new kq5() { // from class: uf
                            @Override // defpackage.kq5
                            public final Object get() {
                                int i7 = i3;
                                Rendering.CacheType cacheType5 = cacheType4;
                                switch (i7) {
                                    case 0:
                                        return "Unsupported CacheType - " + cacheType5.name();
                                    default:
                                        return "Unsupported CacheType - " + cacheType5.name();
                                }
                            }
                        });
                    } else {
                        i2 = 0;
                        az5.e(new kq5() { // from class: uf
                            @Override // defpackage.kq5
                            public final Object get() {
                                int i7 = i2;
                                Rendering.CacheType cacheType5 = cacheType4;
                                switch (i7) {
                                    case 0:
                                        return "Unsupported CacheType - " + cacheType5.name();
                                    default:
                                        return "Unsupported CacheType - " + cacheType5.name();
                                }
                            }
                        });
                    }
                    cacheType = cacheType == null ? null : cacheType;
                    List<Rendering.Phase> phasesList = rendering.getPhasesList();
                    phasesList.getClass();
                    arrayList = new ArrayList(phasesList);
                    if (arrayList.size() > 1) {
                        gd1.r(arrayList, new se7(2));
                    }
                    size = arrayList.size();
                    odVar = null;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        phase = (Rendering.Phase) obj;
                        if (phase != null || phase == Rendering.Phase.getDefaultInstance()) {
                            odVar2 = odVar;
                            ib0VarV = ib0VarV;
                            cacheType = cacheType;
                            odVar3 = null;
                        } else {
                            io.bidmachine.rendering.model.a aVar2 = new io.bidmachine.rendering.model.a(phase.getSequence());
                            aVar2.f3267h = V(phase.getBackground());
                            ob8 stateGroupsList = phase.getStateGroupsList();
                            stateGroupsList.getClass();
                            ArrayList arrayList7 = new ArrayList(stateGroupsList);
                            ArrayList arrayList8 = aVar2.g;
                            arrayList8.getClass();
                            arrayList8.clear();
                            arrayList8.addAll(arrayList7);
                            Map<String, String> customParamsMap2 = phase.getCustomParamsMap();
                            HashMap map3 = aVar2.f;
                            map3.getClass();
                            map3.clear();
                            if (customParamsMap2 != null) {
                                map3.putAll(customParamsMap2);
                            }
                            List<RenderingFeature> featuresList = phase.getFeaturesList();
                            featuresList.getClass();
                            List<Rendering.Phase.ViewComponent> adsList = phase.getAdsList();
                            adsList.getClass();
                            Iterator<T> it2 = adsList.iterator();
                            while (true) {
                                boolean zHasNext = it2.hasNext();
                                map = map3;
                                arrayList2 = aVar2.b;
                                if (!zHasNext) {
                                    break;
                                }
                                od odVar4 = odVar;
                                mc mcVarU = U((Rendering.Phase.ViewComponent) it2.next(), featuresList);
                                if (mcVarU != null) {
                                    arrayList2.add(mcVarU);
                                }
                                map3 = map;
                                odVar = odVar4;
                            }
                            odVar2 = odVar;
                            List<Rendering.Phase.ViewComponent> controlsList = phase.getControlsList();
                            controlsList.getClass();
                            Iterator it3 = controlsList.iterator();
                            while (true) {
                                boolean zHasNext2 = it3.hasNext();
                                arrayList3 = arrayList2;
                                arrayList4 = aVar2.c;
                                if (!zHasNext2) {
                                    break;
                                }
                                Iterator it4 = it3;
                                mc mcVarU2 = U((Rendering.Phase.ViewComponent) it3.next(), featuresList);
                                if (mcVarU2 != null) {
                                    arrayList4.add(mcVarU2);
                                }
                                it3 = it4;
                                arrayList2 = arrayList3;
                            }
                            List<Rendering.Phase.Event> eventsList = phase.getEventsList();
                            eventsList.getClass();
                            Iterator it5 = eventsList.iterator();
                            while (it5.hasNext()) {
                                Rendering.Phase.Event event = (Rendering.Phase.Event) it5.next();
                                if (event != null) {
                                    it = it5;
                                    if (event != Rendering.Phase.Event.getDefaultInstance()) {
                                        arrayList6 = arrayList4;
                                        Rendering.Phase.Event.EventName name = event.getName();
                                        if (name != null) {
                                            switch (wf.$EnumSwitchMapping$5[name.ordinal()]) {
                                                case 1:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnImpression;
                                                    break;
                                                case 2:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnBillableImpression;
                                                    break;
                                                case 3:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnClick;
                                                    break;
                                                case 4:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnProgress;
                                                    break;
                                                case 5:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnNavigate;
                                                    break;
                                                case 6:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnMute;
                                                    break;
                                                case 7:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnUnMute;
                                                    break;
                                                case 8:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnPause;
                                                    break;
                                                case 9:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnResume;
                                                    break;
                                                case 10:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnSkip;
                                                    break;
                                                case 11:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnClose;
                                                    break;
                                                case 12:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnStart;
                                                    break;
                                                case 13:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnFirstQuartile;
                                                    break;
                                                case 14:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnMidpoint;
                                                    break;
                                                case 15:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnThirdQuartile;
                                                    break;
                                                case 16:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnComplete;
                                                    break;
                                                case 17:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnUseCustomClose;
                                                    break;
                                                case 18:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnScheduled;
                                                    break;
                                                case 19:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnExpand;
                                                    break;
                                                case 20:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnCollapse;
                                                    break;
                                                case 21:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnClickResolved;
                                                    break;
                                                case 22:
                                                    event = event;
                                                    ib0VarV = ib0VarV;
                                                    eventType = EventType.OnLayoutChanged;
                                                    break;
                                                default:
                                                    az5.e(new zc(name, 6));
                                                    break;
                                            }
                                            if (eventType == null) {
                                                String source = event.getSource();
                                                source.getClass();
                                                String permissionUrl = event.getPermissionUrl();
                                                List<Rendering.Phase.Event.TaskBucket> taskBucketsList = event.getTaskBucketsList();
                                                taskBucketsList.getClass();
                                                yc3Var = new yc3(eventType, source, permissionUrl, bh7.f(taskBucketsList));
                                            }
                                            if (yc3Var == null) {
                                                aVar2.a(yc3Var);
                                            }
                                            it5 = it;
                                            arrayList4 = arrayList6;
                                            ib0VarV = ib0VarV;
                                            cacheType = cacheType;
                                        }
                                        eventType = null;
                                        if (eventType == null) {
                                            String source2 = event.getSource();
                                            source2.getClass();
                                            String permissionUrl2 = event.getPermissionUrl();
                                            List<Rendering.Phase.Event.TaskBucket> taskBucketsList2 = event.getTaskBucketsList();
                                            taskBucketsList2.getClass();
                                            yc3Var = new yc3(eventType, source2, permissionUrl2, bh7.f(taskBucketsList2));
                                        }
                                        if (yc3Var == null) {
                                            aVar2.a(yc3Var);
                                        }
                                        it5 = it;
                                        arrayList4 = arrayList6;
                                        ib0VarV = ib0VarV;
                                        cacheType = cacheType;
                                    }
                                    yc3Var = null;
                                    if (yc3Var == null) {
                                        aVar2.a(yc3Var);
                                    }
                                    it5 = it;
                                    arrayList4 = arrayList6;
                                    ib0VarV = ib0VarV;
                                    cacheType = cacheType;
                                } else {
                                    it = it5;
                                }
                                arrayList6 = arrayList4;
                                ib0VarV = ib0VarV;
                                yc3Var = null;
                                if (yc3Var == null) {
                                    aVar2.a(yc3Var);
                                }
                                it5 = it;
                                arrayList4 = arrayList6;
                                ib0VarV = ib0VarV;
                                cacheType = cacheType;
                            }
                            ArrayList arrayList9 = arrayList4;
                            ib0VarV = ib0VarV;
                            cacheType = cacheType;
                            List<Rendering.Phase.MethodComponent> methodsList = phase.getMethodsList();
                            methodsList.getClass();
                            Iterator<T> it6 = methodsList.iterator();
                            while (true) {
                                boolean zHasNext3 = it6.hasNext();
                                arrayList5 = aVar2.d;
                                if (!zHasNext3) {
                                    break;
                                }
                                String name2 = ((Rendering.Phase.MethodComponent) it6.next()).getName();
                                name2.getClass();
                                arrayList5.add(new kk6(name2));
                            }
                            odVar3 = new od(aVar2.a, aVar2.f3267h, arrayList3, arrayList9, arrayList5, aVar2.e, map, arrayList8);
                        }
                        if (odVar3 != null) {
                            if (phase.getSequence() == -1) {
                                odVar = odVar3;
                            } else {
                                linkedList.add(odVar3);
                            }
                        }
                        odVar = odVar2;
                    }
                    Orientation orientation3 = orientation;
                    od odVar5 = odVar;
                    ib0 ib0Var = ib0VarV;
                    cacheType2 = cacheType;
                    if (cacheType2 == null) {
                        cacheType3 = i5c.a;
                    } else {
                        cacheType3 = cacheType2;
                    }
                    ndVar = new nd(cacheType3, linkedList, fqVarD0, aVar, odVar5, orientation3, ib0Var, wj1Var, map2);
                }
                cacheType = null;
                if (cacheType == null) {
                }
                List<Rendering.Phase> phasesList2 = rendering.getPhasesList();
                phasesList2.getClass();
                arrayList = new ArrayList(phasesList2);
                if (arrayList.size() > 1) {
                    gd1.r(arrayList, new se7(2));
                }
                size = arrayList.size();
                odVar = null;
                while (i2 < size) {
                    Object obj2 = arrayList.get(i2);
                    i2++;
                    phase = (Rendering.Phase) obj2;
                    if (phase != null) {
                        odVar2 = odVar;
                        ib0VarV = ib0VarV;
                        cacheType = cacheType;
                        odVar3 = null;
                    } else {
                        odVar2 = odVar;
                        ib0VarV = ib0VarV;
                        cacheType = cacheType;
                        odVar3 = null;
                    }
                    if (odVar3 != null) {
                        if (phase.getSequence() == -1) {
                            odVar = odVar3;
                        } else {
                            linkedList.add(odVar3);
                        }
                    }
                    odVar = odVar2;
                }
                Orientation orientation4 = orientation;
                od odVar6 = odVar;
                ib0 ib0Var2 = ib0VarV;
                cacheType2 = cacheType;
                if (cacheType2 == null) {
                    cacheType3 = i5c.a;
                } else {
                    cacheType3 = cacheType2;
                }
                ndVar = new nd(cacheType3, linkedList, fqVarD0, aVar, odVar6, orientation4, ib0Var2, wj1Var, map2);
            }
        }
        this.q = ndVar;
    }

    public static ib0 V(Rendering.Background background) {
        ub0 ds4Var;
        Object nt4Var;
        si5 si5Var = null;
        if (background == null || background == Rendering.Background.getDefaultInstance()) {
            return null;
        }
        if (background.hasColor()) {
            eg0 eg0VarW = W(background.getColor());
            if (eg0VarW != null) {
                ds4Var = new md1(eg0VarW);
            } else {
                az5.e(new de(10));
                ds4Var = null;
            }
        } else {
            if (background.hasImage()) {
                j72 j72VarY = Y(background.getImage());
                if (j72VarY != null) {
                    ds4Var = new ds4(j72VarY);
                } else {
                    az5.e(new de(12));
                }
            } else {
                az5.e(new de(13));
            }
            ds4Var = null;
        }
        float opacity = (float) background.getOpacity();
        Rendering.Placeholder placeholder = background.getPlaceholder();
        if (placeholder != null && placeholder != Rendering.Placeholder.getDefaultInstance()) {
            if (placeholder.hasName()) {
                String name = placeholder.getName();
                name.getClass();
                nt4Var = new qu6(name);
            } else if (placeholder.hasColor()) {
                eg0 eg0VarW2 = W(placeholder.getColor());
                if (eg0VarW2 == null) {
                    az5.e(new de(18));
                } else {
                    nt4Var = new vd1(eg0VarW2);
                }
            } else if (placeholder.hasImage()) {
                j72 j72VarY2 = Y(placeholder.getImage());
                if (j72VarY2 == null) {
                    az5.e(new de(2));
                } else {
                    nt4Var = new nt4(j72VarY2);
                }
            } else {
                az5.e(new de(3));
                nt4Var = null;
            }
            if (nt4Var != null) {
                si5Var = new si5(nt4Var, 11);
            }
        }
        return new ib0(opacity, ds4Var, si5Var);
    }

    public static eg0 W(Rendering.Color color) {
        Pair pair;
        if (color == null || color == Rendering.Color.getDefaultInstance()) {
            return null;
        }
        if (color.hasContextColor()) {
            Integer numF = x20.F(color.getContextColor());
            if (numF == null) {
                az5.e(new de(4));
                return null;
            }
            pair = new Pair(new ef7(numF.intValue()), Boolean.TRUE);
        } else if (color.hasContextGradient()) {
            ya4 ya4VarX = X(color.getContextGradient());
            if (ya4VarX == null) {
                az5.e(new de(5));
                return null;
            }
            pair = new Pair(new cb4(ya4VarX), Boolean.TRUE);
        } else if (color.hasColor()) {
            Integer numF2 = x20.F(color.getColor());
            if (numF2 == null) {
                az5.e(new de(6));
                return null;
            }
            pair = new Pair(new ef7(numF2.intValue()), Boolean.FALSE);
        } else if (color.hasGradient()) {
            ya4 ya4VarX2 = X(color.getGradient());
            if (ya4VarX2 == null) {
                az5.e(new de(7));
                return null;
            }
            pair = new Pair(new cb4(ya4VarX2), Boolean.FALSE);
        } else {
            az5.e(new de(8));
            pair = new Pair(null, Boolean.FALSE);
        }
        wd1 wd1Var = (wd1) pair.component1();
        boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
        if (wd1Var == null) {
            return null;
        }
        return new eg0(wd1Var, zBooleanValue);
    }

    public static ya4 X(Rendering.Color.Gradient gradient) {
        if (gradient == null || gradient == Rendering.Color.Gradient.getDefaultInstance()) {
            return null;
        }
        String type = gradient.getType();
        type.getClass();
        GradientType.Companion.getClass();
        GradientType gradientType = (GradientType) x20.l(GradientType.values(), type);
        if (gradientType == null) {
            az5.e(new qf(type, 0));
            return null;
        }
        String direction = gradient.getDirection();
        direction.getClass();
        GradientDirection.Companion.getClass();
        GradientDirection gradientDirection = (GradientDirection) x20.l(GradientDirection.values(), direction);
        if (gradientDirection == null) {
            az5.e(new qf(direction, 1));
            return null;
        }
        ob8 colorsList = gradient.getColorsList();
        colorsList.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = colorsList.iterator();
        while (it.hasNext()) {
            Integer numF = x20.F((String) it.next());
            if (numF != null) {
                arrayList.add(numF);
            }
        }
        if (arrayList.isEmpty()) {
            az5.e(new de(9));
            return null;
        }
        if (arrayList.size() != colorsList.size()) {
            az5.e(new de(11));
        }
        return new ya4(gradientType, gradientDirection, arrayList);
    }

    public static j72 Y(Rendering.Image image) {
        gb6 gb6VarZ;
        ScaleType scaleType = null;
        if (image == null || image == Rendering.Image.getDefaultInstance() || (gb6VarZ = Z(image.getResource())) == null) {
            return null;
        }
        Rendering.Image.ScaleType scale = image.getScale();
        if (scale != null) {
            int i2 = wf.$EnumSwitchMapping$4[scale.ordinal()];
            if (i2 == 1) {
                scaleType = ScaleType.None;
            } else if (i2 == 2) {
                scaleType = ScaleType.ToFill;
            } else if (i2 == 3) {
                scaleType = ScaleType.AspectFill;
            } else if (i2 != 4) {
                az5.e(new zc(scale, 7));
            } else {
                scaleType = ScaleType.AspectFit;
            }
        }
        if (scaleType == null) {
            scaleType = ScaleType.None;
        }
        return new j72(scaleType, gb6VarZ);
    }

    public static gb6 Z(Rendering.Resource resource) {
        Object bs8Var;
        if (resource != null && resource != Rendering.Resource.getDefaultInstance()) {
            if (resource.hasBase64()) {
                String base64 = resource.getBase64();
                base64.getClass();
                bs8Var = new uc0(base64);
            } else if (resource.hasUrls()) {
                ob8 urlsList = resource.getUrls().getUrlsList();
                urlsList.getClass();
                bs8Var = new xwa(urlsList);
            } else if (resource.hasUrl()) {
                String url = resource.getUrl();
                url.getClass();
                bs8Var = new xwa(kotlin.collections.a.b(url));
            } else {
                if (resource.hasPayload()) {
                    Rendering.Resource.Payload payload = resource.getPayload();
                    payload.getClass();
                    if (payload.hasHtml()) {
                        String html = payload.getHtml();
                        html.getClass();
                        bs8Var = new hl4(html);
                    } else if (payload.hasXml()) {
                        payload.getXml().getClass();
                        bs8Var = new bs8(18);
                    } else {
                        az5.e(new de(14));
                    }
                } else {
                    az5.e(new de(15));
                }
                bs8Var = null;
            }
            if (bs8Var != null) {
                return new gb6(bs8Var);
            }
        }
        return null;
    }

    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:43)
        */
    public final defpackage.mc U(
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r48v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:216)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:151)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:415)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */
    /*  JADX ERROR: NullPointerException in pass: ConstructorVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.sameRegAndSVar(jadx.core.dex.instructions.args.InsnArg)" because "resultArg" is null
        	at jadx.core.dex.visitors.MoveInlineVisitor.processMove(MoveInlineVisitor.java:52)
        	at jadx.core.dex.visitors.MoveInlineVisitor.moveInline(MoveInlineVisitor.java:41)
        */
}
