package com.appsflyer.internal;

import defpackage.GwHwB5T50IfgSza8;
import defpackage.JNsRY5mNhZu4ZjUS4zdO7kf;
import defpackage.k54pUXAHQuzQLXi1btm;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.MatchGroup;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nStringExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringExtensions.kt\ncom/appsflyer/internal/components/monitorsdk/helpers/StringExtensionsKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,102:1\n13004#2,3:103\n*S KotlinDebug\n*F\n+ 1 StringExtensions.kt\ncom/appsflyer/internal/components/monitorsdk/helpers/StringExtensionsKt\n*L\n44#1:103,3\n*E\n"})
/* loaded from: classes.dex */
public final class AFd1rSDK {
    public static final String AFAdRevenueData(String str, String str2) throws NoSuchAlgorithmException {
        MessageDigest messageDigest = MessageDigest.getInstance(str2);
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "");
        byte[] bArrDigest = messageDigest.digest(bytes);
        Intrinsics.checkNotNullExpressionValue(bArrDigest, "");
        String strNsUHGx5J9PZgs0YjHo9Nau6fx = "";
        for (byte b : bArrDigest) {
            strNsUHGx5J9PZgs0YjHo9Nau6fx = GwHwB5T50IfgSza8.NsUHGx5J9PZgs0YjHo9Nau6fx(strNsUHGx5J9PZgs0YjHo9Nau6fx, cFChqirlTnQ.XDzZMkav9OH2o7CE4T5FW(new Object[]{Byte.valueOf(b)}, 1, "%02x", ""));
        }
        return strNsUHGx5J9PZgs0YjHo9Nau6fx;
    }

    public static final Pair<Integer, Integer> getCurrencyIso4217Code(@NotNull String str) {
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Intrinsics.checkNotNullParameter(str, "");
        k54pUXAHQuzQLXi1btm k54puxahquzqlxi1btmBOsh5AT0NCg9W7 = new Regex("(\\d+).(\\d+).(\\d+)-(\\d+).(\\d+).(\\d+)").bOsh5AT0NCg9W7(str);
        if (k54puxahquzqlxi1btmBOsh5AT0NCg9W7 != null) {
            JNsRY5mNhZu4ZjUS4zdO7kf jNsRY5mNhZu4ZjUS4zdO7kf = (JNsRY5mNhZu4ZjUS4zdO7kf) k54puxahquzqlxi1btmBOsh5AT0NCg9W7.cI6eXgojI3ZT6ZT0K2Zvm;
            MatchGroup matchGroupEhDeassDyIF3k7m = jNsRY5mNhZu4ZjUS4zdO7kf.EhDeassDyIF3k7m(1);
            Integer intOrNull = (matchGroupEhDeassDyIF3k7m == null || (str7 = matchGroupEhDeassDyIF3k7m.bOsh5AT0NCg9W7) == null) ? null : StringsKt.toIntOrNull(str7);
            MatchGroup matchGroupEhDeassDyIF3k7m2 = jNsRY5mNhZu4ZjUS4zdO7kf.EhDeassDyIF3k7m(2);
            Integer intOrNull2 = (matchGroupEhDeassDyIF3k7m2 == null || (str6 = matchGroupEhDeassDyIF3k7m2.bOsh5AT0NCg9W7) == null) ? null : StringsKt.toIntOrNull(str6);
            MatchGroup matchGroupEhDeassDyIF3k7m3 = jNsRY5mNhZu4ZjUS4zdO7kf.EhDeassDyIF3k7m(3);
            Integer intOrNull3 = (matchGroupEhDeassDyIF3k7m3 == null || (str5 = matchGroupEhDeassDyIF3k7m3.bOsh5AT0NCg9W7) == null) ? null : StringsKt.toIntOrNull(str5);
            MatchGroup matchGroupEhDeassDyIF3k7m4 = jNsRY5mNhZu4ZjUS4zdO7kf.EhDeassDyIF3k7m(4);
            Integer intOrNull4 = (matchGroupEhDeassDyIF3k7m4 == null || (str4 = matchGroupEhDeassDyIF3k7m4.bOsh5AT0NCg9W7) == null) ? null : StringsKt.toIntOrNull(str4);
            MatchGroup matchGroupEhDeassDyIF3k7m5 = jNsRY5mNhZu4ZjUS4zdO7kf.EhDeassDyIF3k7m(5);
            Integer intOrNull5 = (matchGroupEhDeassDyIF3k7m5 == null || (str3 = matchGroupEhDeassDyIF3k7m5.bOsh5AT0NCg9W7) == null) ? null : StringsKt.toIntOrNull(str3);
            MatchGroup matchGroupEhDeassDyIF3k7m6 = jNsRY5mNhZu4ZjUS4zdO7kf.EhDeassDyIF3k7m(6);
            Integer intOrNull6 = (matchGroupEhDeassDyIF3k7m6 == null || (str2 = matchGroupEhDeassDyIF3k7m6.bOsh5AT0NCg9W7) == null) ? null : StringsKt.toIntOrNull(str2);
            if (getMonetizationNetwork(intOrNull, intOrNull2, intOrNull3, intOrNull4, intOrNull5, intOrNull6)) {
                Intrinsics.checkNotNull(intOrNull);
                int iIntValue = intOrNull.intValue() * 1000000;
                Intrinsics.checkNotNull(intOrNull2);
                int iIntValue2 = (intOrNull2.intValue() * 1000) + iIntValue;
                Intrinsics.checkNotNull(intOrNull3);
                Integer numValueOf = Integer.valueOf(intOrNull3.intValue() + iIntValue2);
                Intrinsics.checkNotNull(intOrNull4);
                int iIntValue3 = intOrNull4.intValue() * 1000000;
                Intrinsics.checkNotNull(intOrNull5);
                int iIntValue4 = (intOrNull5.intValue() * 1000) + iIntValue3;
                Intrinsics.checkNotNull(intOrNull6);
                return TuplesKt.to(numValueOf, Integer.valueOf(intOrNull6.intValue() + iIntValue4));
            }
        }
        return null;
    }

    public static final Pair<Integer, Integer> getMonetizationNetwork(@NotNull String str) {
        String str2;
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(str, "");
        k54pUXAHQuzQLXi1btm k54puxahquzqlxi1btmBOsh5AT0NCg9W7 = new Regex("^(\\d+).(\\+)$|^(\\d+).(\\d+).(\\+)$").bOsh5AT0NCg9W7(str);
        if (k54puxahquzqlxi1btmBOsh5AT0NCg9W7 != null) {
            JNsRY5mNhZu4ZjUS4zdO7kf jNsRY5mNhZu4ZjUS4zdO7kf = (JNsRY5mNhZu4ZjUS4zdO7kf) k54puxahquzqlxi1btmBOsh5AT0NCg9W7.cI6eXgojI3ZT6ZT0K2Zvm;
            MatchGroup matchGroupEhDeassDyIF3k7m = jNsRY5mNhZu4ZjUS4zdO7kf.EhDeassDyIF3k7m(1);
            Integer intOrNull = (matchGroupEhDeassDyIF3k7m == null || (str4 = matchGroupEhDeassDyIF3k7m.bOsh5AT0NCg9W7) == null) ? null : StringsKt.toIntOrNull(str4);
            MatchGroup matchGroupEhDeassDyIF3k7m2 = jNsRY5mNhZu4ZjUS4zdO7kf.EhDeassDyIF3k7m(3);
            Integer intOrNull2 = (matchGroupEhDeassDyIF3k7m2 == null || (str3 = matchGroupEhDeassDyIF3k7m2.bOsh5AT0NCg9W7) == null) ? null : StringsKt.toIntOrNull(str3);
            MatchGroup matchGroupEhDeassDyIF3k7m3 = jNsRY5mNhZu4ZjUS4zdO7kf.EhDeassDyIF3k7m(4);
            Integer intOrNull3 = (matchGroupEhDeassDyIF3k7m3 == null || (str2 = matchGroupEhDeassDyIF3k7m3.bOsh5AT0NCg9W7) == null) ? null : StringsKt.toIntOrNull(str2);
            if (intOrNull != null) {
                return TuplesKt.to(Integer.valueOf(intOrNull.intValue() * 1000000), Integer.valueOf(((intOrNull.intValue() + 1) * 1000000) - 1));
            }
            if (intOrNull2 != null && intOrNull3 != null) {
                return TuplesKt.to(Integer.valueOf((intOrNull3.intValue() * 1000) + (intOrNull2.intValue() * 1000000)), Integer.valueOf((((intOrNull3.intValue() + 1) * 1000) + (intOrNull2.intValue() * 1000000)) - 1));
            }
        }
        return null;
    }

    @NotNull
    public static final String getRevenue(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return "[Exception Manager]: " + str;
    }

    private static boolean getMonetizationNetwork(@NotNull Object... objArr) {
        Intrinsics.checkNotNullParameter(objArr, "");
        return !ArraysKt.contains(objArr, (Object) null);
    }
}