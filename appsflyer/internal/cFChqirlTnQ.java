package com.appsflyer.internal;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract /* synthetic */ class cFChqirlTnQ {
    public static String XDzZMkav9OH2o7CE4T5FW(Object[] objArr, int i, String str, String str2) {
        String str3 = String.format(str, Arrays.copyOf(objArr, i));
        Intrinsics.checkNotNullExpressionValue(str3, str2);
        return str3;
    }

    public static int bOsh5AT0NCg9W7(int i, int i2, int i3) {
        return (Integer.hashCode(i) + i2) * i3;
    }
}