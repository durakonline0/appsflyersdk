package com.appsflyer.internal;

import defpackage.enk7100YkbhC0TN2YBExdbWdJS;
import defpackage.j5w1xHSFOBi2qWRgT8e12l5;
import defpackage.jmXNLOQrjt9YIjqLV7qIjFKvbNuIy;
import defpackage.rpEbY1O6Mci;
import defpackage.u8YLAEbZmgCIlM;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes.dex */
public final class AFj1gSDK implements AFj1jSDK {
    @Override // com.appsflyer.internal.AFj1jSDK
    @NotNull
    public final String getRevenue() {
        Object objGqAfB3RmclakAxSTU3u3yxtna5h6;
        try {
            u8YLAEbZmgCIlM u8ylaebzmgcilm = rpEbY1O6Mci.cI6eXgojI3ZT6ZT0K2Zvm;
            Field declaredField = j5w1xHSFOBi2qWRgT8e12l5.class.getDeclaredField("bOsh5AT0NCg9W7");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(null);
            Intrinsics.checkNotNull(obj, "");
            objGqAfB3RmclakAxSTU3u3yxtna5h6 = (String) obj;
        } catch (Throwable th) {
            u8YLAEbZmgCIlM u8ylaebzmgcilm2 = rpEbY1O6Mci.cI6eXgojI3ZT6ZT0K2Zvm;
            objGqAfB3RmclakAxSTU3u3yxtna5h6 = jmXNLOQrjt9YIjqLV7qIjFKvbNuIy.GqAfB3RmclakAxSTU3u3yxtna5h6(th);
        }
        return (String) (objGqAfB3RmclakAxSTU3u3yxtna5h6 instanceof enk7100YkbhC0TN2YBExdbWdJS ? "" : objGqAfB3RmclakAxSTU3u3yxtna5h6);
    }
}