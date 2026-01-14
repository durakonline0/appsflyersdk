package com.appsflyer.internal.models;

import defpackage.vDhWNMzuUqKh7SHNyHZeV72XsIuW;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B+\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0012\u0010\f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000bJ\u0010\u0010\u000f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u000bJ:\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u0002HÆ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001e\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001a\u001a\u0004\b\u001f\u0010\u000b¨\u0006!"}, d2 = {"Lcom/appsflyer/internal/models/SubscriptionItemPriceChangeDetails;", "", "", "expectedNewPriceChargeTime", "Lcom/appsflyer/internal/models/Money;", "newPrice", "priceChangeMode", "priceChangeState", "<init>", "(Ljava/lang/String;Lcom/appsflyer/internal/models/Money;Ljava/lang/String;Ljava/lang/String;)V", "component1", "()Ljava/lang/String;", "component2", "()Lcom/appsflyer/internal/models/Money;", "component3", "component4", "copy", "(Ljava/lang/String;Lcom/appsflyer/internal/models/Money;Ljava/lang/String;Ljava/lang/String;)Lcom/appsflyer/internal/models/SubscriptionItemPriceChangeDetails;", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "toString", "Ljava/lang/String;", "getExpectedNewPriceChargeTime", "Lcom/appsflyer/internal/models/Money;", "getNewPrice", "getPriceChangeMode", "getPriceChangeState", "Companion", "purchase_prodRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes.dex */
public final /* data */ class SubscriptionItemPriceChangeDetails {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String expectedNewPriceChargeTime;
    private final Money newPrice;

    @NotNull
    private final String priceChangeMode;

    @NotNull
    private final String priceChangeState;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/appsflyer/internal/models/SubscriptionItemPriceChangeDetails$Companion;", "Lcom/appsflyer/internal/models/Deserialize;", "Lcom/appsflyer/internal/models/SubscriptionItemPriceChangeDetails;", "<init>", "()V", "Lorg/json/JSONObject;", "json", "fromJson", "(Lorg/json/JSONObject;)Lcom/appsflyer/internal/models/SubscriptionItemPriceChangeDetails;", "purchase_prodRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSubscriptionPurchase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SubscriptionPurchase.kt\ncom/appsflyer/internal/models/SubscriptionItemPriceChangeDetails$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,381:1\n1#2:382\n*E\n"})
    public static final class Companion implements Deserialize<SubscriptionItemPriceChangeDetails> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.appsflyer.internal.models.Deserialize
        @NotNull
        public SubscriptionItemPriceChangeDetails fromJson(@NotNull JSONObject json) {
            Money moneyFromJson;
            Intrinsics.checkNotNullParameter(json, "json");
            String strOptString = json.optString("expectedNewPriceChargeTime");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(\"expectedNewPriceChargeTime\")");
            JSONObject jSONObjectOptJSONObject = json.optJSONObject("newPrice");
            if (jSONObjectOptJSONObject != null) {
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(\"newPrice\")");
                moneyFromJson = Money.INSTANCE.fromJson(jSONObjectOptJSONObject);
            } else {
                moneyFromJson = null;
            }
            String strOptString2 = json.optString("priceChangeMode");
            Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(\"priceChangeMode\")");
            String strOptString3 = json.optString("priceChangeState");
            Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(\"priceChangeState\")");
            return new SubscriptionItemPriceChangeDetails(strOptString, moneyFromJson, strOptString2, strOptString3);
        }
    }

    public SubscriptionItemPriceChangeDetails(@NotNull String expectedNewPriceChargeTime, Money money, @NotNull String priceChangeMode, @NotNull String priceChangeState) {
        Intrinsics.checkNotNullParameter(expectedNewPriceChargeTime, "expectedNewPriceChargeTime");
        Intrinsics.checkNotNullParameter(priceChangeMode, "priceChangeMode");
        Intrinsics.checkNotNullParameter(priceChangeState, "priceChangeState");
        this.expectedNewPriceChargeTime = expectedNewPriceChargeTime;
        this.newPrice = money;
        this.priceChangeMode = priceChangeMode;
        this.priceChangeState = priceChangeState;
    }

    public static /* synthetic */ SubscriptionItemPriceChangeDetails copy$default(SubscriptionItemPriceChangeDetails subscriptionItemPriceChangeDetails, String str, Money money, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = subscriptionItemPriceChangeDetails.expectedNewPriceChargeTime;
        }
        if ((i & 2) != 0) {
            money = subscriptionItemPriceChangeDetails.newPrice;
        }
        if ((i & 4) != 0) {
            str2 = subscriptionItemPriceChangeDetails.priceChangeMode;
        }
        if ((i & 8) != 0) {
            str3 = subscriptionItemPriceChangeDetails.priceChangeState;
        }
        return subscriptionItemPriceChangeDetails.copy(str, money, str2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getExpectedNewPriceChargeTime() {
        return this.expectedNewPriceChargeTime;
    }

    /* renamed from: component2, reason: from getter */
    public final Money getNewPrice() {
        return this.newPrice;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPriceChangeMode() {
        return this.priceChangeMode;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getPriceChangeState() {
        return this.priceChangeState;
    }

    @NotNull
    public final SubscriptionItemPriceChangeDetails copy(@NotNull String expectedNewPriceChargeTime, Money newPrice, @NotNull String priceChangeMode, @NotNull String priceChangeState) {
        Intrinsics.checkNotNullParameter(expectedNewPriceChargeTime, "expectedNewPriceChargeTime");
        Intrinsics.checkNotNullParameter(priceChangeMode, "priceChangeMode");
        Intrinsics.checkNotNullParameter(priceChangeState, "priceChangeState");
        return new SubscriptionItemPriceChangeDetails(expectedNewPriceChargeTime, newPrice, priceChangeMode, priceChangeState);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SubscriptionItemPriceChangeDetails)) {
            return false;
        }
        SubscriptionItemPriceChangeDetails subscriptionItemPriceChangeDetails = (SubscriptionItemPriceChangeDetails) other;
        return Intrinsics.areEqual(this.expectedNewPriceChargeTime, subscriptionItemPriceChangeDetails.expectedNewPriceChargeTime) && Intrinsics.areEqual(this.newPrice, subscriptionItemPriceChangeDetails.newPrice) && Intrinsics.areEqual(this.priceChangeMode, subscriptionItemPriceChangeDetails.priceChangeMode) && Intrinsics.areEqual(this.priceChangeState, subscriptionItemPriceChangeDetails.priceChangeState);
    }

    @NotNull
    public final String getExpectedNewPriceChargeTime() {
        return this.expectedNewPriceChargeTime;
    }

    public final Money getNewPrice() {
        return this.newPrice;
    }

    @NotNull
    public final String getPriceChangeMode() {
        return this.priceChangeMode;
    }

    @NotNull
    public final String getPriceChangeState() {
        return this.priceChangeState;
    }

    public int hashCode() {
        int iHashCode = this.expectedNewPriceChargeTime.hashCode() * 31;
        Money money = this.newPrice;
        return this.priceChangeState.hashCode() + vDhWNMzuUqKh7SHNyHZeV72XsIuW.cI6eXgojI3ZT6ZT0K2Zvm((iHashCode + (money == null ? 0 : money.hashCode())) * 31, 31, this.priceChangeMode);
    }

    @NotNull
    public String toString() {
        String str = this.expectedNewPriceChargeTime;
        Money money = this.newPrice;
        String str2 = this.priceChangeMode;
        String str3 = this.priceChangeState;
        StringBuilder sb = new StringBuilder("SubscriptionItemPriceChangeDetails(expectedNewPriceChargeTime=");
        sb.append(str);
        sb.append(", newPrice=");
        sb.append(money);
        sb.append(", priceChangeMode=");
        return vDhWNMzuUqKh7SHNyHZeV72XsIuW.C8mqkPfNxWUCluZSD9ZwOnxw2rX(sb, str2, ", priceChangeState=", str3, ")");
    }
}