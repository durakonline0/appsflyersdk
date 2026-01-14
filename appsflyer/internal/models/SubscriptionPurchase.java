package com.appsflyer.internal.models;

import defpackage.vDhWNMzuUqKh7SHNyHZeV72XsIuW;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0019\b\u0086\b\u0018\u0000 K2\u00020\u0001:\u0001KB\u0083\u0001\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0010\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0002\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0012HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0015HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b%\u0010\u001aJ\u0010\u0010&\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b&\u0010\u001aJ\u0016\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003¢\u0006\u0004\b'\u0010(J\u0012\u0010)\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b)\u0010\u001aJ\u0012\u0010*\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b,\u0010\u001aJ¤\u0001\u0010-\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u00022\b\b\u0002\u0010\u0011\u001a\u00020\u00022\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0014\u001a\u00020\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÆ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00101\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b1\u00102J\u0010\u00104\u001a\u000203HÖ\u0001¢\u0006\u0004\b4\u00105J\u0010\u00106\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b6\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00107\u001a\u0004\b8\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00109\u001a\u0004\b:\u0010\"R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010;\u001a\u0004\b<\u0010$R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u00107\u001a\u0004\b=\u0010\u001aR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u00107\u001a\u0004\b>\u0010\u001aR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b\f\u0010?\u001a\u0004\b@\u0010(R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u00107\u001a\u0004\bA\u0010\u001aR\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010B\u001a\u0004\bC\u0010+R\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u00107\u001a\u0004\bD\u0010\u001aR\u0017\u0010\u0011\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u00107\u001a\u0004\bE\u0010\u001aR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010F\u001a\u0004\bG\u0010\u001dR\u0017\u0010\u0014\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u00107\u001a\u0004\bH\u0010\u001aR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b\u0016\u0010I\u001a\u0004\bJ\u0010 ¨\u0006L"}, d2 = {"Lcom/appsflyer/internal/models/SubscriptionPurchase;", "", "", "acknowledgementState", "Lcom/appsflyer/internal/models/CanceledStateContext;", "canceledStateContext", "Lcom/appsflyer/internal/models/ExternalAccountIdentifiers;", "externalAccountIdentifiers", "kind", "latestOrderId", "", "Lcom/appsflyer/internal/models/SubscriptionPurchaseLineItem;", "lineItems", "linkedPurchaseToken", "Lcom/appsflyer/internal/models/PausedStateContext;", "pausedStateContext", "regionCode", "startTime", "Lcom/appsflyer/internal/models/SubscribeWithGoogleInfo;", "subscribeWithGoogleInfo", "subscriptionState", "Lcom/appsflyer/internal/models/TestPurchase;", "testPurchase", "<init>", "(Ljava/lang/String;Lcom/appsflyer/internal/models/CanceledStateContext;Lcom/appsflyer/internal/models/ExternalAccountIdentifiers;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/appsflyer/internal/models/PausedStateContext;Ljava/lang/String;Ljava/lang/String;Lcom/appsflyer/internal/models/SubscribeWithGoogleInfo;Ljava/lang/String;Lcom/appsflyer/internal/models/TestPurchase;)V", "component1", "()Ljava/lang/String;", "component10", "component11", "()Lcom/appsflyer/internal/models/SubscribeWithGoogleInfo;", "component12", "component13", "()Lcom/appsflyer/internal/models/TestPurchase;", "component2", "()Lcom/appsflyer/internal/models/CanceledStateContext;", "component3", "()Lcom/appsflyer/internal/models/ExternalAccountIdentifiers;", "component4", "component5", "component6", "()Ljava/util/List;", "component7", "component8", "()Lcom/appsflyer/internal/models/PausedStateContext;", "component9", "copy", "(Ljava/lang/String;Lcom/appsflyer/internal/models/CanceledStateContext;Lcom/appsflyer/internal/models/ExternalAccountIdentifiers;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/appsflyer/internal/models/PausedStateContext;Ljava/lang/String;Ljava/lang/String;Lcom/appsflyer/internal/models/SubscribeWithGoogleInfo;Ljava/lang/String;Lcom/appsflyer/internal/models/TestPurchase;)Lcom/appsflyer/internal/models/SubscriptionPurchase;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getAcknowledgementState", "Lcom/appsflyer/internal/models/CanceledStateContext;", "getCanceledStateContext", "Lcom/appsflyer/internal/models/ExternalAccountIdentifiers;", "getExternalAccountIdentifiers", "getKind", "getLatestOrderId", "Ljava/util/List;", "getLineItems", "getLinkedPurchaseToken", "Lcom/appsflyer/internal/models/PausedStateContext;", "getPausedStateContext", "getRegionCode", "getStartTime", "Lcom/appsflyer/internal/models/SubscribeWithGoogleInfo;", "getSubscribeWithGoogleInfo", "getSubscriptionState", "Lcom/appsflyer/internal/models/TestPurchase;", "getTestPurchase", "Companion", "purchase_prodRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class SubscriptionPurchase {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String acknowledgementState;
    private final CanceledStateContext canceledStateContext;
    private final ExternalAccountIdentifiers externalAccountIdentifiers;

    @NotNull
    private final String kind;

    @NotNull
    private final String latestOrderId;

    @NotNull
    private final List<SubscriptionPurchaseLineItem> lineItems;
    private final String linkedPurchaseToken;
    private final PausedStateContext pausedStateContext;

    @NotNull
    private final String regionCode;

    @NotNull
    private final String startTime;
    private final SubscribeWithGoogleInfo subscribeWithGoogleInfo;

    @NotNull
    private final String subscriptionState;
    private final TestPurchase testPurchase;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/appsflyer/internal/models/SubscriptionPurchase$Companion;", "Lcom/appsflyer/internal/models/Deserialize;", "Lcom/appsflyer/internal/models/SubscriptionPurchase;", "<init>", "()V", "Lorg/json/JSONObject;", "json", "fromJson", "(Lorg/json/JSONObject;)Lcom/appsflyer/internal/models/SubscriptionPurchase;", "purchase_prodRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSubscriptionPurchase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubscriptionPurchase.kt\ncom/appsflyer/internal/models/SubscriptionPurchase$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,381:1\n1549#2:382\n1620#2,3:383\n*S KotlinDebug\n*F\n+ 1 SubscriptionPurchase.kt\ncom/appsflyer/internal/models/SubscriptionPurchase$Companion\n*L\n28#1:382\n28#1:383,3\n*E\n"})
    public static final class Companion implements Deserialize<SubscriptionPurchase> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.appsflyer.internal.models.Deserialize
        @NotNull
        public SubscriptionPurchase fromJson(@NotNull JSONObject json) throws JSONException {
            Intrinsics.checkNotNullParameter(json, "json");
            JSONArray jSONArray = json.getJSONArray("lineItems");
            Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(\"lineItems\")");
            List list = SubscriptionPurchaseKt.toList(jSONArray);
            ArrayList arrayList = new ArrayList(CollectionsKt.cI6eXgojI3ZT6ZT0K2Zvm(list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(SubscriptionPurchaseLineItem.INSTANCE.fromJson((JSONObject) it.next()));
            }
            String strOptString = json.optString("acknowledgementState");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(\"acknowledgementState\")");
            CanceledStateContext canceledStateContext = (CanceledStateContext) SubscriptionPurchaseKt.toObject(json, "canceledStateContext", CanceledStateContext.INSTANCE);
            ExternalAccountIdentifiers externalAccountIdentifiers = (ExternalAccountIdentifiers) SubscriptionPurchaseKt.toObject(json, "externalAccountIdentifiers", ExternalAccountIdentifiers.INSTANCE);
            String strOptString2 = json.optString("kind");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(\"kind\")");
            String strOptString3 = json.optString("latestOrderId");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(\"latestOrderId\")");
            String str = (String) SubscriptionPurchaseKt.getNullable(json, "linkedPurchaseToken");
            PausedStateContext pausedStateContext = (PausedStateContext) SubscriptionPurchaseKt.toObject(json, "pausedStateContext", PausedStateContext.INSTANCE);
            String strOptString4 = json.optString("regionCode");
            Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(\"regionCode\")");
            String strOptString5 = json.optString("startTime");
            Intrinsics.checkNotNullExpressionValue(strOptString5, "optString(\"startTime\")");
            SubscribeWithGoogleInfo subscribeWithGoogleInfo = (SubscribeWithGoogleInfo) SubscriptionPurchaseKt.toObject(json, "subscribeWithGoogleInfo", SubscribeWithGoogleInfo.INSTANCE);
            String strOptString6 = json.optString("subscriptionState");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(\"subscriptionState\")");
            return new SubscriptionPurchase(strOptString, canceledStateContext, externalAccountIdentifiers, strOptString2, strOptString3, arrayList, str, pausedStateContext, strOptString4, strOptString5, subscribeWithGoogleInfo, strOptString6, (TestPurchase) SubscriptionPurchaseKt.toObject(json, "testPurchase", TestPurchase.INSTANCE));
        }
    }

    public SubscriptionPurchase(@NotNull String acknowledgementState, CanceledStateContext canceledStateContext, ExternalAccountIdentifiers externalAccountIdentifiers, @NotNull String kind, @NotNull String latestOrderId, @NotNull List<SubscriptionPurchaseLineItem> lineItems, String str, PausedStateContext pausedStateContext, @NotNull String regionCode, @NotNull String startTime, SubscribeWithGoogleInfo subscribeWithGoogleInfo, @NotNull String subscriptionState, TestPurchase testPurchase) {
        Intrinsics.checkNotNullParameter(acknowledgementState, "acknowledgementState");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(latestOrderId, "latestOrderId");
        Intrinsics.checkNotNullParameter(lineItems, "lineItems");
        Intrinsics.checkNotNullParameter(regionCode, "regionCode");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(subscriptionState, "subscriptionState");
        this.acknowledgementState = acknowledgementState;
        this.canceledStateContext = canceledStateContext;
        this.externalAccountIdentifiers = externalAccountIdentifiers;
        this.kind = kind;
        this.latestOrderId = latestOrderId;
        this.lineItems = lineItems;
        this.linkedPurchaseToken = str;
        this.pausedStateContext = pausedStateContext;
        this.regionCode = regionCode;
        this.startTime = startTime;
        this.subscribeWithGoogleInfo = subscribeWithGoogleInfo;
        this.subscriptionState = subscriptionState;
        this.testPurchase = testPurchase;
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getAcknowledgementState() {
        return this.acknowledgementState;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getStartTime() {
        return this.startTime;
    }

    /* renamed from: component11, reason: from getter */
    public final SubscribeWithGoogleInfo getSubscribeWithGoogleInfo() {
        return this.subscribeWithGoogleInfo;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final String getSubscriptionState() {
        return this.subscriptionState;
    }

    /* renamed from: component13, reason: from getter */
    public final TestPurchase getTestPurchase() {
        return this.testPurchase;
    }

    /* renamed from: component2, reason: from getter */
    public final CanceledStateContext getCanceledStateContext() {
        return this.canceledStateContext;
    }

    /* renamed from: component3, reason: from getter */
    public final ExternalAccountIdentifiers getExternalAccountIdentifiers() {
        return this.externalAccountIdentifiers;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getKind() {
        return this.kind;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getLatestOrderId() {
        return this.latestOrderId;
    }

    @NotNull
    public final List<SubscriptionPurchaseLineItem> component6() {
        return this.lineItems;
    }

    /* renamed from: component7, reason: from getter */
    public final String getLinkedPurchaseToken() {
        return this.linkedPurchaseToken;
    }

    /* renamed from: component8, reason: from getter */
    public final PausedStateContext getPausedStateContext() {
        return this.pausedStateContext;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getRegionCode() {
        return this.regionCode;
    }

    @NotNull
    public final SubscriptionPurchase copy(@NotNull String acknowledgementState, CanceledStateContext canceledStateContext, ExternalAccountIdentifiers externalAccountIdentifiers, @NotNull String kind, @NotNull String latestOrderId, @NotNull List<SubscriptionPurchaseLineItem> lineItems, String linkedPurchaseToken, PausedStateContext pausedStateContext, @NotNull String regionCode, @NotNull String startTime, SubscribeWithGoogleInfo subscribeWithGoogleInfo, @NotNull String subscriptionState, TestPurchase testPurchase) {
        Intrinsics.checkNotNullParameter(acknowledgementState, "acknowledgementState");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(latestOrderId, "latestOrderId");
        Intrinsics.checkNotNullParameter(lineItems, "lineItems");
        Intrinsics.checkNotNullParameter(regionCode, "regionCode");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(subscriptionState, "subscriptionState");
        return new SubscriptionPurchase(acknowledgementState, canceledStateContext, externalAccountIdentifiers, kind, latestOrderId, lineItems, linkedPurchaseToken, pausedStateContext, regionCode, startTime, subscribeWithGoogleInfo, subscriptionState, testPurchase);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionPurchase)) {
            return false;
        }
        SubscriptionPurchase subscriptionPurchase = (SubscriptionPurchase) other;
        return Intrinsics.areEqual(this.acknowledgementState, subscriptionPurchase.acknowledgementState) && Intrinsics.areEqual(this.canceledStateContext, subscriptionPurchase.canceledStateContext) && Intrinsics.areEqual(this.externalAccountIdentifiers, subscriptionPurchase.externalAccountIdentifiers) && Intrinsics.areEqual(this.kind, subscriptionPurchase.kind) && Intrinsics.areEqual(this.latestOrderId, subscriptionPurchase.latestOrderId) && Intrinsics.areEqual(this.lineItems, subscriptionPurchase.lineItems) && Intrinsics.areEqual(this.linkedPurchaseToken, subscriptionPurchase.linkedPurchaseToken) && Intrinsics.areEqual(this.pausedStateContext, subscriptionPurchase.pausedStateContext) && Intrinsics.areEqual(this.regionCode, subscriptionPurchase.regionCode) && Intrinsics.areEqual(this.startTime, subscriptionPurchase.startTime) && Intrinsics.areEqual(this.subscribeWithGoogleInfo, subscriptionPurchase.subscribeWithGoogleInfo) && Intrinsics.areEqual(this.subscriptionState, subscriptionPurchase.subscriptionState) && Intrinsics.areEqual(this.testPurchase, subscriptionPurchase.testPurchase);
    }

    @NotNull
    public final String getAcknowledgementState() {
        return this.acknowledgementState;
    }

    public final CanceledStateContext getCanceledStateContext() {
        return this.canceledStateContext;
    }

    public final ExternalAccountIdentifiers getExternalAccountIdentifiers() {
        return this.externalAccountIdentifiers;
    }

    @NotNull
    public final String getKind() {
        return this.kind;
    }

    @NotNull
    public final String getLatestOrderId() {
        return this.latestOrderId;
    }

    @NotNull
    public final List<SubscriptionPurchaseLineItem> getLineItems() {
        return this.lineItems;
    }

    public final String getLinkedPurchaseToken() {
        return this.linkedPurchaseToken;
    }

    public final PausedStateContext getPausedStateContext() {
        return this.pausedStateContext;
    }

    @NotNull
    public final String getRegionCode() {
        return this.regionCode;
    }

    @NotNull
    public final String getStartTime() {
        return this.startTime;
    }

    public final SubscribeWithGoogleInfo getSubscribeWithGoogleInfo() {
        return this.subscribeWithGoogleInfo;
    }

    @NotNull
    public final String getSubscriptionState() {
        return this.subscriptionState;
    }

    public final TestPurchase getTestPurchase() {
        return this.testPurchase;
    }

    public int hashCode() {
        int iHashCode = this.acknowledgementState.hashCode() * 31;
        CanceledStateContext canceledStateContext = this.canceledStateContext;
        int iHashCode2 = (iHashCode + (canceledStateContext == null ? 0 : canceledStateContext.hashCode())) * 31;
        ExternalAccountIdentifiers externalAccountIdentifiers = this.externalAccountIdentifiers;
        int iHashCode3 = (this.lineItems.hashCode() + vDhWNMzuUqKh7SHNyHZeV72XsIuW.cI6eXgojI3ZT6ZT0K2Zvm(vDhWNMzuUqKh7SHNyHZeV72XsIuW.cI6eXgojI3ZT6ZT0K2Zvm((iHashCode2 + (externalAccountIdentifiers == null ? 0 : externalAccountIdentifiers.hashCode())) * 31, 31, this.kind), 31, this.latestOrderId)) * 31;
        String str = this.linkedPurchaseToken;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        PausedStateContext pausedStateContext = this.pausedStateContext;
        int iCI6eXgojI3ZT6ZT0K2Zvm = vDhWNMzuUqKh7SHNyHZeV72XsIuW.cI6eXgojI3ZT6ZT0K2Zvm(vDhWNMzuUqKh7SHNyHZeV72XsIuW.cI6eXgojI3ZT6ZT0K2Zvm((iHashCode4 + (pausedStateContext == null ? 0 : pausedStateContext.hashCode())) * 31, 31, this.regionCode), 31, this.startTime);
        SubscribeWithGoogleInfo subscribeWithGoogleInfo = this.subscribeWithGoogleInfo;
        int iCI6eXgojI3ZT6ZT0K2Zvm2 = vDhWNMzuUqKh7SHNyHZeV72XsIuW.cI6eXgojI3ZT6ZT0K2Zvm((iCI6eXgojI3ZT6ZT0K2Zvm + (subscribeWithGoogleInfo == null ? 0 : subscribeWithGoogleInfo.hashCode())) * 31, 31, this.subscriptionState);
        TestPurchase testPurchase = this.testPurchase;
        return iCI6eXgojI3ZT6ZT0K2Zvm2 + (testPurchase != null ? testPurchase.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        String str = this.acknowledgementState;
        CanceledStateContext canceledStateContext = this.canceledStateContext;
        ExternalAccountIdentifiers externalAccountIdentifiers = this.externalAccountIdentifiers;
        String str2 = this.kind;
        String str3 = this.latestOrderId;
        List<SubscriptionPurchaseLineItem> list = this.lineItems;
        String str4 = this.linkedPurchaseToken;
        PausedStateContext pausedStateContext = this.pausedStateContext;
        String str5 = this.regionCode;
        String str6 = this.startTime;
        SubscribeWithGoogleInfo subscribeWithGoogleInfo = this.subscribeWithGoogleInfo;
        String str7 = this.subscriptionState;
        TestPurchase testPurchase = this.testPurchase;
        StringBuilder sb = new StringBuilder("SubscriptionPurchase(acknowledgementState=");
        sb.append(str);
        sb.append(", canceledStateContext=");
        sb.append(canceledStateContext);
        sb.append(", externalAccountIdentifiers=");
        sb.append(externalAccountIdentifiers);
        sb.append(", kind=");
        sb.append(str2);
        sb.append(", latestOrderId=");
        sb.append(str3);
        sb.append(", lineItems=");
        sb.append(list);
        sb.append(", linkedPurchaseToken=");
        sb.append(str4);
        sb.append(", pausedStateContext=");
        sb.append(pausedStateContext);
        sb.append(", regionCode=");
        vDhWNMzuUqKh7SHNyHZeV72XsIuW.zse4etWmWnb5EiORN(sb, str5, ", startTime=", str6, ", subscribeWithGoogleInfo=");
        sb.append(subscribeWithGoogleInfo);
        sb.append(", subscriptionState=");
        sb.append(str7);
        sb.append(", testPurchase=");
        sb.append(testPurchase);
        sb.append(")");
        return sb.toString();
    }
}