package com.appsflyer.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import com.appsflyer.AFLogger;
import defpackage.BMknps82VaV0jUEQeSSAx2hf6Hqw;
import defpackage.Dw6FXy8QIKFjCMut;
import defpackage.NDCxjw9q64wUjtQ;
import defpackage.SlZONL8JrThlk1Bin5dhWCNwHMu;
import defpackage.uW0xUcwGQgBL61gfdw9Us;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nNetworkDataCollectorApi21.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NetworkDataCollectorApi21.kt\ncom/appsflyer/internal/network/NetworkDataCollectorApi21\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,46:1\n179#2,2:47\n1#3:49\n1#3:60\n11653#4,9:50\n13579#4:59\n13580#4:61\n11662#4:62\n1747#5,3:63\n*S KotlinDebug\n*F\n+ 1 NetworkDataCollectorApi21.kt\ncom/appsflyer/internal/network/NetworkDataCollectorApi21\n*L\n17#1:47,2\n31#1:60\n31#1:50,9\n31#1:59\n31#1:61\n31#1:62\n33#1:63,3\n*E\n"})
/* loaded from: classes.dex */
public final class AFi1qSDK extends AFi1pSDK {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFi1qSDK(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "");
    }

    private static boolean w_(NetworkCapabilities networkCapabilities) {
        return (networkCapabilities == null || !networkCapabilities.hasTransport(4) || networkCapabilities.hasCapability(15)) ? false : true;
    }

    @Override // com.appsflyer.internal.AFi1pSDK
    @NotNull
    public final String getCurrencyIso4217Code() {
        Network[] allNetworks;
        Sequence sequenceAsSequence;
        Object next;
        ConnectivityManager connectivityManager = this.AFAdRevenueData;
        if (connectivityManager != null && (allNetworks = connectivityManager.getAllNetworks()) != null && (sequenceAsSequence = ArraysKt.asSequence(allNetworks)) != null) {
            Function1<Network, NetworkInfo> transform = new Function1<Network, NetworkInfo>() { // from class: com.appsflyer.internal.AFi1qSDK.4
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* renamed from: x_, reason: merged with bridge method [inline-methods] */
                public final NetworkInfo invoke(Network network) {
                    ConnectivityManager connectivityManager2 = AFi1qSDK.this.AFAdRevenueData;
                    Intrinsics.checkNotNull(connectivityManager2);
                    return connectivityManager2.getNetworkInfo(network);
                }
            };
            Intrinsics.checkNotNullParameter(sequenceAsSequence, "<this>");
            Intrinsics.checkNotNullParameter(transform, "transform");
            uW0xUcwGQgBL61gfdw9Us uw0xucwgqgbl61gfdw9us = new uW0xUcwGQgBL61gfdw9Us(sequenceAsSequence, transform);
            Intrinsics.checkNotNullParameter(uw0xucwgqgbl61gfdw9us, "<this>");
            Dw6FXy8QIKFjCMut dw6FXy8QIKFjCMutGUAe5T3rc8Q6k = BMknps82VaV0jUEQeSSAx2hf6Hqw.gUAe5T3rc8Q6k(uw0xucwgqgbl61gfdw9us, new SlZONL8JrThlk1Bin5dhWCNwHMu(7));
            Intrinsics.checkNotNull(dw6FXy8QIKFjCMutGUAe5T3rc8Q6k, "null cannot be cast to non-null type kotlin.sequences.Sequence<T of kotlin.sequences.SequencesKt___SequencesKt.filterNotNull>");
            NDCxjw9q64wUjtQ nDCxjw9q64wUjtQ = new NDCxjw9q64wUjtQ(dw6FXy8QIKFjCMutGUAe5T3rc8Q6k);
            while (true) {
                if (!nDCxjw9q64wUjtQ.hasNext()) {
                    next = null;
                    break;
                }
                next = nDCxjw9q64wUjtQ.next();
                if (AFi1pSDK.v_((NetworkInfo) next)) {
                    break;
                }
            }
            NetworkInfo networkInfo = (NetworkInfo) next;
            if (networkInfo != null) {
                int type = networkInfo.getType();
                return type != 0 ? type != 1 ? "unknown" : "WIFI" : "MOBILE";
            }
        }
        return "unknown";
    }

    @Override // com.appsflyer.internal.AFi1pSDK
    public final boolean getRevenue() {
        Network[] allNetworks;
        try {
            ConnectivityManager connectivityManager = this.AFAdRevenueData;
            if (connectivityManager == null || (allNetworks = connectivityManager.getAllNetworks()) == null) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            for (Network network : allNetworks) {
                ConnectivityManager connectivityManager2 = this.AFAdRevenueData;
                Intrinsics.checkNotNull(connectivityManager2);
                NetworkCapabilities networkCapabilities = connectivityManager2.getNetworkCapabilities(network);
                if (networkCapabilities != null) {
                    arrayList.add(networkCapabilities);
                }
            }
            if (arrayList.isEmpty()) {
                return false;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                if (w_((NetworkCapabilities) it.next())) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            AFLogger.afErrorLog("Failed collecting ivc data", e);
            return false;
        }
    }
}