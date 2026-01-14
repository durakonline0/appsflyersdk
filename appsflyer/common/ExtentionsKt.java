package com.appsflyer.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import com.appsflyer.AFLogger;
import com.appsflyer.api.PurchaseClientImplKt;
import com.appsflyer.internal.components.network.http.ResponseNetwork;
import com.appsflyer.internal.models.InAppPurchaseValidationResult;
import com.appsflyer.internal.models.SubscriptionValidationResult;
import java.lang.reflect.InvocationTargetException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000P\n\u0002\u0010\u0012\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\b\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\n*\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0012\u001a\u00020\u0001*\u00020\u0001H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u00020\u000f*\u00020\u000eH\u0000¢\u0006\u0004\b\u0014\u0010\u0011\"*\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00160\n*\b\u0012\u0004\u0012\u00020\u00010\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\" \u0010\u001e\u001a\n \u0002*\u0004\u0018\u00010\u001b0\u001b*\u00020\u001a8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"*\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u001f0\n*\b\u0012\u0004\u0012\u00020\u00010\u00158@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u0018¨\u0006\""}, d2 = {"", "", "kotlin.jvm.PlatformType", "base64", "([B)Ljava/lang/String;", "", "", "delimiter", "join", "(Ljava/util/List;Ljava/lang/CharSequence;)Ljava/lang/String;", "", "", "orEmpty", "(Ljava/util/Map;)Ljava/util/Map;", "", "", "printCause", "(Ljava/lang/Throwable;)V", "sha256AsBase64", "(Ljava/lang/String;)Ljava/lang/String;", "warnIfBillingLibraryWrongVersion", "Lcom/appsflyer/internal/components/network/http/ResponseNetwork;", "Lcom/appsflyer/internal/models/InAppPurchaseValidationResult;", "getInAppValidationResult", "(Lcom/appsflyer/internal/components/network/http/ResponseNetwork;)Ljava/util/Map;", "inAppValidationResult", "Landroid/content/Context;", "Landroid/content/SharedPreferences;", "getSharedPreferences", "(Landroid/content/Context;)Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/appsflyer/internal/models/SubscriptionValidationResult;", "getSubscriptionValidationResult", "subscriptionValidationResult", "purchase_prodRelease"}, k = 2, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nExtentions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Extentions.kt\ncom/appsflyer/common/ExtentionsKt\n+ 2 Iterators.kt\nkotlin/collections/CollectionsKt__IteratorsKt\n*L\n1#1,80:1\n32#2,2:81\n32#2,2:83\n*S KotlinDebug\n*F\n+ 1 Extentions.kt\ncom/appsflyer/common/ExtentionsKt\n*L\n20#1:81,2\n31#1:83,2\n*E\n"})
/* loaded from: classes.dex */
public final class ExtentionsKt {
    private static final String base64(byte[] bArr) {
        return Base64.encodeToString(bArr, 2);
    }

    @NotNull
    public static final Map<String, InAppPurchaseValidationResult> getInAppValidationResult(@NotNull ResponseNetwork<String> responseNetwork) throws JSONException {
        Intrinsics.checkNotNullParameter(responseNetwork, "<this>");
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject(responseNetwork.getBody());
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
        while (itKeys.hasNext()) {
            String it = itKeys.next();
            Intrinsics.checkNotNullExpressionValue(it, "it");
            InAppPurchaseValidationResult.Companion companion = InAppPurchaseValidationResult.INSTANCE;
            JSONObject jSONObject2 = jSONObject.getJSONObject(it);
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(it)");
            map.put(it, companion.fromJson(jSONObject2));
        }
        return map;
    }

    public static final SharedPreferences getSharedPreferences(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return context.getApplicationContext().getSharedPreferences(PurchaseClientImplKt.SP_NAME, 0);
    }

    @NotNull
    public static final Map<String, SubscriptionValidationResult> getSubscriptionValidationResult(@NotNull ResponseNetwork<String> responseNetwork) throws JSONException {
        Intrinsics.checkNotNullParameter(responseNetwork, "<this>");
        HashMap map = new HashMap();
        JSONObject jSONObject = new JSONObject(responseNetwork.getBody());
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys()");
        while (itKeys.hasNext()) {
            String it = itKeys.next();
            Intrinsics.checkNotNullExpressionValue(it, "it");
            SubscriptionValidationResult.Companion companion = SubscriptionValidationResult.INSTANCE;
            JSONObject jSONObject2 = jSONObject.getJSONObject(it);
            Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(it)");
            map.put(it, companion.fromJson(jSONObject2));
        }
        return map;
    }

    @NotNull
    public static final String join(@NotNull List<String> list, @NotNull CharSequence delimiter) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(delimiter, "delimiter");
        return CollectionsKt___CollectionsKt.joinToString$default(list, delimiter, null, null, 0, null, null, 62, null);
    }

    @NotNull
    public static final Map<String, Object> orEmpty(Map<String, ? extends Object> map) {
        return map == null ? MapsKt.emptyMap() : map;
    }

    public static final void printCause(@NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof InvocationTargetException) {
            AFLogger.afErrorLog("[PurchaseConnector]: unexpected InvocationTargetException ", th.getCause(), true);
        }
    }

    @NotNull
    public static final String sha256AsBase64(@NotNull String str) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(str, "<this>");
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "getInstance(\"SHA-256\")\n …   .digest(toByteArray())");
        String strBase64 = base64(bArrDigest);
        Intrinsics.checkNotNullExpressionValue(strBase64, "getInstance(\"SHA-256\")\n …rray())\n        .base64()");
        return strBase64;
    }

    public static final void warnIfBillingLibraryWrongVersion(@NotNull Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        if ((th instanceof NoSuchMethodError) || (th instanceof NoClassDefFoundError)) {
            AFLogger.afWarnLog("[PurchaseConnector]: It seems your app uses different Play Billing library version than the SDK. Please use v.8.0.0");
        }
    }
}