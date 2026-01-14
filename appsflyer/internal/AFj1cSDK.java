package com.appsflyer.internal;

import defpackage.LWflQh8dgeJj1D4AYnrY9WhZLwm;
import defpackage.oDBMUsTUQdU1s4YpjF5aqWE4H;
import defpackage.xz524rsObxG2o8PX0sNzaOgvI000;
import defpackage.y2xpcjzupeglv3H8qFNFje7c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@SourceDebugExtension({"SMAP\nJsonUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 JsonUtils.kt\ncom/appsflyer/internal/util/JsonUtilsKt\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,43:1\n759#2,2:44\n775#2,4:46\n1549#3:50\n1620#3,3:51\n*S KotlinDebug\n*F\n+ 1 JsonUtils.kt\ncom/appsflyer/internal/util/JsonUtilsKt\n*L\n14#1:44,2\n14#1:46,4\n26#1:50\n26#1:51,3\n*E\n"})
/* loaded from: classes.dex */
public final class AFj1cSDK {
    private static final List<Object> AFAdRevenueData(JSONArray jSONArray) throws JSONException {
        IntRange intRangeGUAe5T3rc8Q6k = LWflQh8dgeJj1D4AYnrY9WhZLwm.gUAe5T3rc8Q6k(0, jSONArray.length());
        ArrayList arrayList = new ArrayList(CollectionsKt.cI6eXgojI3ZT6ZT0K2Zvm(intRangeGUAe5T3rc8Q6k));
        Iterator it = intRangeGUAe5T3rc8Q6k.iterator();
        while (((xz524rsObxG2o8PX0sNzaOgvI000) it).SGNXB7iorkdua) {
            Object obj = jSONArray.get(((IntIterator) it).nextInt());
            Intrinsics.checkNotNullExpressionValue(obj, "");
            arrayList.add(AFAdRevenueData(obj));
        }
        return arrayList;
    }

    @NotNull
    public static final Map<String, Object> getRevenue(@NotNull JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "");
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "");
        oDBMUsTUQdU1s4YpjF5aqWE4H odbmustuqdu1s4ypjf5aqwe4hBOsh5AT0NCg9W7 = y2xpcjzupeglv3H8qFNFje7c.bOsh5AT0NCg9W7(itKeys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = odbmustuqdu1s4ypjf5aqwe4hBOsh5AT0NCg9W7.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Object obj = jSONObject.get((String) next);
            Intrinsics.checkNotNullExpressionValue(obj, "");
            linkedHashMap.put(next, AFAdRevenueData(obj));
        }
        return linkedHashMap;
    }

    private static final Object AFAdRevenueData(Object obj) {
        if (obj instanceof JSONArray) {
            return AFAdRevenueData((JSONArray) obj);
        }
        if (obj instanceof JSONObject) {
            return getRevenue((JSONObject) obj);
        }
        if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
            return null;
        }
        return obj;
    }
}