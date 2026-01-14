package com.appsflyer.internal;

import android.content.Intent;
import android.os.Parcelable;
import com.appsflyer.AFLogger;
import defpackage.GwHwB5T50IfgSza8;
import defpackage.jmXNLOQrjt9YIjqLV7qIjFKvbNuIy;
import defpackage.rpEbY1O6Mci;
import defpackage.u8YLAEbZmgCIlM;
import defpackage.vOS0oTcNoq9HqVQdMV23PLpQnBNdR;
import java.util.ConcurrentModificationException;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension({"SMAP\nAFIntentWrapper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AFIntentWrapper.kt\ncom/appsflyer/internal/util/AFIntentWrapper\n+ 2 MultiCatch.kt\ncom/appsflyer/internal/util/MultiCatchKt\n*L\n1#1,111:1\n16#2,7:112\n*S KotlinDebug\n*F\n+ 1 AFIntentWrapper.kt\ncom/appsflyer/internal/util/AFIntentWrapper\n*L\n84#1:112,7\n*E\n"})
/* loaded from: classes.dex */
public final class AFj1kSDK {

    @NotNull
    final Intent getCurrencyIso4217Code;

    public AFj1kSDK(@NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "");
        this.getCurrencyIso4217Code = intent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v3, types: [enk7100YkbhC0TN2YBExdbWdJS] */
    /* JADX WARN: Type inference failed for: r7v6, types: [java.lang.Object] */
    private final <T> T AFAdRevenueData(Function0<? extends T> function0, String str, T t, boolean z) {
        T tInvoke;
        T tGqAfB3RmclakAxSTU3u3yxtna5h6;
        synchronized (this.getCurrencyIso4217Code) {
            try {
                u8YLAEbZmgCIlM u8ylaebzmgcilm = rpEbY1O6Mci.cI6eXgojI3ZT6ZT0K2Zvm;
                tInvoke = function0.invoke();
            } catch (Throwable th) {
                u8YLAEbZmgCIlM u8ylaebzmgcilm2 = rpEbY1O6Mci.cI6eXgojI3ZT6ZT0K2Zvm;
                tInvoke = (T) jmXNLOQrjt9YIjqLV7qIjFKvbNuIy.GqAfB3RmclakAxSTU3u3yxtna5h6(th);
            }
            vOS0oTcNoq9HqVQdMV23PLpQnBNdR[] vos0otcnoq9hqvqdmv23plpqnbndrArr = {Reflection.getOrCreateKotlinClass(ConcurrentModificationException.class), Reflection.getOrCreateKotlinClass(ArrayIndexOutOfBoundsException.class)};
            Throwable thBOsh5AT0NCg9W7 = rpEbY1O6Mci.bOsh5AT0NCg9W7(tInvoke);
            if (thBOsh5AT0NCg9W7 != null) {
                try {
                } catch (Throwable th2) {
                    u8YLAEbZmgCIlM u8ylaebzmgcilm3 = rpEbY1O6Mci.cI6eXgojI3ZT6ZT0K2Zvm;
                    tGqAfB3RmclakAxSTU3u3yxtna5h6 = jmXNLOQrjt9YIjqLV7qIjFKvbNuIy.GqAfB3RmclakAxSTU3u3yxtna5h6(th2);
                }
                if (!ArraysKt.contains(vos0otcnoq9hqvqdmv23plpqnbndrArr, Reflection.getOrCreateKotlinClass(thBOsh5AT0NCg9W7.getClass()))) {
                    throw thBOsh5AT0NCg9W7;
                }
                if (z) {
                    tGqAfB3RmclakAxSTU3u3yxtna5h6 = AFAdRevenueData(function0, str, t, false);
                } else {
                    AFLogger.afErrorLog(str, thBOsh5AT0NCg9W7, false, false);
                    tGqAfB3RmclakAxSTU3u3yxtna5h6 = t;
                }
                tInvoke = tGqAfB3RmclakAxSTU3u3yxtna5h6;
            }
            Throwable thBOsh5AT0NCg9W72 = rpEbY1O6Mci.bOsh5AT0NCg9W7(tInvoke);
            if (thBOsh5AT0NCg9W72 == null) {
                t = tInvoke;
            } else {
                AFLogger.afErrorLog(str, thBOsh5AT0NCg9W72, false, false);
            }
        }
        return t;
    }

    public final <T extends Parcelable> T H_(@NotNull final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return (T) AFAdRevenueData(new Function0<T>() { // from class: com.appsflyer.internal.AFj1kSDK.4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Incorrect return type in method signature: ()TT; */
            @Override // kotlin.jvm.functions.Function0
            /* renamed from: J_, reason: merged with bridge method [inline-methods] */
            public final Parcelable invoke() {
                return AFj1kSDK.this.getCurrencyIso4217Code.getParcelableExtra(str);
            }
        }, GwHwB5T50IfgSza8.jn6WJSPDtnHkT6EXyP6lV("Error while trying to read ", str, " extra from intent"), null, true);
    }

    public final Intent I_(@NotNull final String str, final long j) {
        Intrinsics.checkNotNullParameter(str, "");
        return (Intent) AFAdRevenueData(new Function0<Intent>() { // from class: com.appsflyer.internal.AFj1kSDK.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: K_, reason: merged with bridge method [inline-methods] */
            public final Intent invoke() {
                return AFj1kSDK.this.getCurrencyIso4217Code.putExtra(str, j);
            }
        }, GwHwB5T50IfgSza8.jn6WJSPDtnHkT6EXyP6lV("Error while trying to write ", str, " extra to intent"), null, true);
    }

    public final String getCurrencyIso4217Code(@NotNull final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        return (String) AFAdRevenueData(new Function0<String>() { // from class: com.appsflyer.internal.AFj1kSDK.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* renamed from: getMediationNetwork, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                return AFj1kSDK.this.getCurrencyIso4217Code.getStringExtra(str);
            }
        }, GwHwB5T50IfgSza8.jn6WJSPDtnHkT6EXyP6lV("Error while trying to read ", str, " extra from intent"), null, true);
    }

    public final boolean getRevenue(@NotNull final String str) {
        Intrinsics.checkNotNullParameter(str, "");
        Boolean bool = (Boolean) AFAdRevenueData(new Function0<Boolean>() { // from class: com.appsflyer.internal.AFj1kSDK.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            /* renamed from: getMonetizationNetwork, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke() {
                return Boolean.valueOf(AFj1kSDK.this.getCurrencyIso4217Code.hasExtra(str));
            }
        }, GwHwB5T50IfgSza8.jn6WJSPDtnHkT6EXyP6lV("Error while trying to check presence of ", str, " extra from intent"), Boolean.TRUE, true);
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }
}