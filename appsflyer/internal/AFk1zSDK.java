package com.appsflyer.internal;

import defpackage.GwHwB5T50IfgSza8;
import defpackage.JNsRY5mNhZu4ZjUS4zdO7kf;
import defpackage.k54pUXAHQuzQLXi1btm;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.MatchGroup;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nStringExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StringExtensions.kt\ncom/appsflyer/internal/util/StringExtensionsKt\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,126:1\n13004#2,3:127\n*S KotlinDebug\n*F\n+ 1 StringExtensions.kt\ncom/appsflyer/internal/util/StringExtensionsKt\n*L\n54#1:127,3\n*E\n"})
/* loaded from: classes.dex */
public final class AFk1zSDK {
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

    public static final int getMediationNetwork(@NotNull String str) {
        String str2;
        Integer intOrNull;
        String str3;
        Integer intOrNull2;
        String str4;
        Integer intOrNull3;
        Intrinsics.checkNotNullParameter(str, "");
        k54pUXAHQuzQLXi1btm k54puxahquzqlxi1btmBOsh5AT0NCg9W7 = new Regex("(\\d+).(\\d+).(\\d+).*").bOsh5AT0NCg9W7(str);
        if (k54puxahquzqlxi1btmBOsh5AT0NCg9W7 == null) {
            return -1;
        }
        JNsRY5mNhZu4ZjUS4zdO7kf jNsRY5mNhZu4ZjUS4zdO7kf = (JNsRY5mNhZu4ZjUS4zdO7kf) k54puxahquzqlxi1btmBOsh5AT0NCg9W7.cI6eXgojI3ZT6ZT0K2Zvm;
        MatchGroup matchGroupEhDeassDyIF3k7m = jNsRY5mNhZu4ZjUS4zdO7kf.EhDeassDyIF3k7m(1);
        int iIntValue = 0;
        int iIntValue2 = ((matchGroupEhDeassDyIF3k7m == null || (str4 = matchGroupEhDeassDyIF3k7m.bOsh5AT0NCg9W7) == null || (intOrNull3 = StringsKt.toIntOrNull(str4)) == null) ? 0 : intOrNull3.intValue()) * 1000000;
        MatchGroup matchGroupEhDeassDyIF3k7m2 = jNsRY5mNhZu4ZjUS4zdO7kf.EhDeassDyIF3k7m(2);
        int iIntValue3 = (((matchGroupEhDeassDyIF3k7m2 == null || (str3 = matchGroupEhDeassDyIF3k7m2.bOsh5AT0NCg9W7) == null || (intOrNull2 = StringsKt.toIntOrNull(str3)) == null) ? 0 : intOrNull2.intValue()) * 1000) + iIntValue2;
        MatchGroup matchGroupEhDeassDyIF3k7m3 = jNsRY5mNhZu4ZjUS4zdO7kf.EhDeassDyIF3k7m(3);
        if (matchGroupEhDeassDyIF3k7m3 != null && (str2 = matchGroupEhDeassDyIF3k7m3.bOsh5AT0NCg9W7) != null && (intOrNull = StringsKt.toIntOrNull(str2)) != null) {
            iIntValue = intOrNull.intValue();
        }
        return iIntValue3 + iIntValue;
    }
}